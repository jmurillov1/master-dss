import org.xml.sax.helpers.XMLReaderFactory;
import java.lang.Exception;
import org.xml.sax.InputSource;
import org.xml.sax.*;
import java.io.IOException;
import javax.xml.parsers.*;

/*
 * This xmlParser class uses Java XMLReader interface to parse an XML file.
 * It first uses XMLReaderFactory to create an instance of XMLReader interface.
 * It then uses the xmlReader to register a user-defined content handler to the XML parser.
 * Finally, it parses the XML file while calling the user-defined content handler to print 
 * out the content of the XML file.
 * The whole process only processes the content of the XML file without creating an object 
 * to store it.  
 */
public class xmlParser{

    public static void main(String[] args) {
	try{

            if(args.length != 1) throw new IOException("Need a valid xml file name.");

            SAXParserFactory parserFactory = SAXParserFactory.newInstance();

            SAXParser parser = parserFactory.newSAXParser();

            XMLReader xmlReader = parser.getXMLReader();

            xmlReader.setContentHandler(new MyContentHandler());

            xmlReader.parse(new InputSource(args[0]));
	} catch(Exception e){
            e.printStackTrace();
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
