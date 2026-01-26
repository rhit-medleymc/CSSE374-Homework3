package main.java.hw3;

import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Scanner;
import java.util.stream.Stream;

/*
 * This is the text file Loader, used by InventoryLoader, which is supposed 
 * to be the same for this or any other Loaders used.
 */
public interface Loader {
    //public Loader(String dataFileName, String directoryName) throws IOException;

    public boolean hasNext();

    public String next();

    // Common read-next-line routine - detects end of file,
    // skips blank lines, returns true for non-file-errors
    public boolean getNextLine();
}
