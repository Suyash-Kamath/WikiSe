package com.wikise.index;

import com.wikise.parse.WikiParse;

/**
 * Created by Arpit Bhayani on 11/1/14.
 */
public class Index {
    public static void main(String[] args) {

        if (args.length != 2) {
            System.out.println("Usage: java -cp out com.wikise.index.Index <wikipedia-xml-file> <index-output-folder>");
            System.out.println("Example: java -cp out com.wikise.index.Index /data/enwiki-pages-articles.xml /data/wikise-index");
            return;
        }

        String filePath = args[0];
        String indexFolderPath = args[1];

        long startTime = System.currentTimeMillis();

        WikiParse wikiParse = new WikiParse(filePath);
        wikiParse.parse(indexFolderPath);

        long stopTime = System.currentTimeMillis();
        long elapsedTime = stopTime - startTime;
        System.out.println(elapsedTime);

    }
}
