package com.wikise.parse;

import com.wikise.util.Classifiers;
import org.xml.sax.SAXException;

import javax.xml.parsers.ParserConfigurationException;
import javax.xml.parsers.SAXParser;
import javax.xml.parsers.SAXParserFactory;
import java.io.IOException;


/**
 * Parses a Wikipedia XML dump using SAX.
 * It uses SAX Parser.
 * {@link "http://www.saxproject.org/"}
 */
public class WikiParse {

    String filePath = null;
    //HashedTrie trie = null;

    /**
     *  This is the constructor for WikiParse
     *  @param filePath This is the path of the XML file to be parsed
     *                  The document needs to be a proper Wikipedia dump.
     */
    public WikiParse( String filePath ) {
        /* Default Constructor */
        this.filePath = filePath;
        //this.trie = new Trie();
    }


    /**
     * Initiation of parsing process.
     * Parsing is done Page By Page.
     * Dumping the data into a file is made thread safe.
     * @param indexFolderPath
     */
    public void parse(String indexFolderPath) {

        Classifiers.initialize();

        try {

            SAXParserFactory saxParserFactory = SAXParserFactory.newInstance();
            SAXParser saxParser = saxParserFactory.newSAXParser();

            //WikiSAXParseHandler wikiSAXParseHandler = new WikiSAXParseHandler(trie , indexFolderPath);
            WikiSAXParseHandler wikiSAXParseHandler = new WikiSAXParseHandler(indexFolderPath);

            saxParser.parse(filePath , wikiSAXParseHandler );

        } catch (ParserConfigurationException e) {
            //e.printStackTrace();
            System.out.println("Parser config exception");
        } catch (SAXException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        }

    }
}
