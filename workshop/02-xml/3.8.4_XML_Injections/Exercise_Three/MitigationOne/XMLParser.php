<?php
    //=================================================================================
    // This XMLParser file contains a XML Parser written in PHP language.
    // It also contains four helper functions, which will be called in the process of 
    // parsing the XML file by the XML parser.
    // The four helper functions are: 
    // startElement($parser, $name, $attribs)
    // endElement($parser, $name)
    // char($parser, $data)
    // externalEntityRefHandler($parser, $openEntityNames, $base, $systemId, $publicId)
    //=================================================================================

    // Take an input from the user
    echo "Your input XML file: ";
    $file = trim(fgets(STDIN));

    // create a XML parser
    $parser=xml_parser_create();

    /*
     * This function is called while reaching the starting tag of an element 
     * It will print out the tag name
     */
    function startElement($parser, $name, $attribs)
    {
        echo "<$name";
        if (count($attribs)) {
            foreach ($attribs as $k => $v) {
                echo " $k=$v";
            }
        }
        echo ">";
    }

    /*
     * This function is called while reaching the ending tag of an element
     * It will print out the tag name
     */
    function endElement($parser, $name)
    {
        echo "</$name> ";
    }

    /*
     * This function is called while accessing the content of element,
     * including element referencing the internal entity
     * It will print out the content
     */
    function char($parser, $data)
    {
        echo $data;
    }

    /*
     * This function is called while referencing the external entity, 
     * which is the systemId in the params
     * It will use fopen() function to open the systemId, and print out its content
     * It will open a local file when systemId starts with "file://" protocol
     * It will open a webpage when systemId starts with "http://" or "ftp://" protocol
     * It will execute a cmd when systemId starts with "expect://" protocol if Expect extension is properly installed
     */
    function externalEntityRefHandler($parser, $openEntityNames, $base, $systemId,
                                  $publicId) {
        if ($systemId) {
            // open the systemId and return a pointer to its stream
            // print an error if open fails
            if(!$stream = fopen($systemId, "r")) {
                printf("Could not open entity %s at %s\n", $openEntityNames, 
                    $systemId);
                return false;
            }

            // print out all content in the stream of opening systemId
            while ($line = fgets($stream)) {
                print $line;
            }
            return true;
        }
        return false;
    }

    // Set up start and end element handlers for the parser
    xml_set_element_handler($parser, "startElement", "endElement");
    // Set up character data handler for the parser
    xml_set_character_data_handler($parser,"char");
    // Set up external entity reference handler for the parser
    xml_set_external_entity_ref_handler($parser, "externalEntityRefHandler");

    // Open a xml file and return a pointer to its stream
    // Report error if opening the XML file fails
    if(!$fp=fopen($file,"r")){
        die("Could not open XML input");
    }

    // Recursively read in data from stream of XML file
    // Parse the data and call the above four helper methods in the process
    // Report an error if occurs
    while ($data=fread($fp,4096))
    {
        xml_parse($parser,$data,feof($fp)) or 
        die(sprintf("XML Error: %s at line %d", 
        xml_error_string(xml_get_error_code($parser)),
        xml_get_current_line_number($parser)));
    }

    // free an XML parser
    xml_parser_free($parser);
?>
