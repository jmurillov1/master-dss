import org.xml.sax.helpers.XMLReaderFactory;
import java.lang.Exception;
import org.xml.sax.InputSource;
import org.xml.sax.*;
import java.io.IOException;
import javax.xml.parsers.*;
import javax.xml.XMLConstants;

/*
 * This xmlParser class uses Java XMLReader interface to parse an XML file.
 * It first uses XMLReaderFactory to create an instance of XMLReader interface.
 * It then uses the xmlReader to register a user-defined content handler to the XML parser.
 * Finally, it parses the XML file while calling the user-defined content handler to print
 * out the content of the XML file.
 * The whole process only processes the content of the XML file without creating an object
 * to store it.
 *
 * MITIGACION (Taller 2 - XML Injection bomb attacks):
 * Las propiedades jdk.xml.* deben fijarse ANTES de crear el XMLReader: la
 * implementacion de Xerces las lee una sola vez al construirse. Fijarlas
 * despues de SAXParserFactory.newSAXParser()/getXMLReader() no tiene efecto.
 */
public class xmlParser{

    private static final int TIMEOUT_MS = 10000;

    public static void main(String[] args) {
        if (args.length != 1) {
            new IOException("Need a valid xml file name.").printStackTrace();
            return;
        }

        // Hardening: limites de procesamiento JAXP, antes de construir el parser.
        System.setProperty("jdk.xml.maxElementDepth", "64");
        System.setProperty("jdk.xml.entityExpansionLimit", "100");
        System.setProperty("jdk.xml.totalEntitySizeLimit", "100000");
        System.setProperty("jdk.xml.elementAttributeLimit", "50");

        System.out.println("[mitigacion] limites JAXP configurados (maxElementDepth=64, "
                + "entityExpansionLimit=100, totalEntitySizeLimit=100000, elementAttributeLimit=50)");

        Thread parseThread = new Thread(() -> runParser(args[0]));
        parseThread.setDaemon(true);

        System.out.println("[mitigacion] iniciando hilo de parsing con timeout de "
                + TIMEOUT_MS + " ms");
        parseThread.start();

        try {
            parseThread.join(TIMEOUT_MS);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        if (parseThread.isAlive()) {
            System.out.println("[mitigacion] TIMEOUT: el parsing supero " + TIMEOUT_MS
                    + " ms, se aborta el proceso (posible archivo malicioso).");
            System.exit(1);
        } else {
            System.out.println("[mitigacion] hilo de parsing finalizado dentro del tiempo limite");
        }
    }

    private static void runParser(String fileName) {
        try {
            SAXParserFactory parserFactory = SAXParserFactory.newInstance();

            // Hardening: procesamiento seguro, sin DOCTYPE ni entidades externas.
            parserFactory.setFeature(XMLConstants.FEATURE_SECURE_PROCESSING, true);
            parserFactory.setFeature("http://apache.org/xml/features/disallow-doctype-decl", true);
            parserFactory.setFeature("http://xml.org/sax/features/external-general-entities", false);
            parserFactory.setFeature("http://xml.org/sax/features/external-parameter-entities", false);

            SAXParser parser = parserFactory.newSAXParser();

            XMLReader xmlReader = parser.getXMLReader();

            xmlReader.setContentHandler(new MyContentHandler());

            System.out.println("[mitigacion] parsing iniciado: " + fileName);
            xmlReader.parse(new InputSource(fileName));
            System.out.println("[mitigacion] parsing completado: " + fileName);
        } catch (Exception e) {
            System.out.println("[mitigacion] parsing rechazado: " + e.getMessage());
        }
    }
}

/*
 * MyContentHandler class inherits the built-in DefaultHandler class. 
 * It is registered to the XML Parser and will be called during the parsing. 
 */
final class MyContentHandler extends org.xml.sax.helpers.DefaultHandler
        implements org.xml.sax.ContentHandler{

    // This method will be called during parsing the content of each element
    final private static void print(final String context, final String text){
        java.lang.System.out.println(context + ":\"" + text + "\".");
    }

    // This method will be called during parsing the starting tag of each element
    final public void startElement(final String namespace, final String localname,
            final String type, final org.xml.sax.Attributes attributes)
            throws org.xml.sax.SAXException{
        print("startElement", type);
    }

    // This method will be called during parsing the ending tag of each element
    final public void endElement(final String namespace, final String localname,
            final String type) throws org.xml.sax.SAXException{
        print("endElement", type);
    }

    // This method will be called during parsing the content of each element
    final public void characters(final char[] ch, final int start, final int len){
        final String text = new String(ch, start, len);
        final String text1 = text.trim();
        if(text1.length() > 0) print("characters ", text1);
    }
}
