package main.java.hw3;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

/*
 * This is the text file Saver, used by InventorySaver, which is supposed 
 * to be the same for this or any other Savers used.
 */
public interface Saver {	
	public boolean writeNext(String data);
	
	public boolean closeSaver();
}
