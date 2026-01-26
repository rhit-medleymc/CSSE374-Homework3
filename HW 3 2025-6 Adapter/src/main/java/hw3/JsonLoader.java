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
import java.io.File;
import java.util.Scanner;
import java.util.stream.Stream;
import com.fasterxml.jackson.databind.ObjectMapper;

/*
 * This is the text file Loader, used by InventoryLoader, which is supposed 
 * to be the same for this or any other Loaders used.
 */
public class JsonLoader implements Loader {
	String dataFileName;
	String directoryName;
	JsonInventory inv;
	int inv_index;
	int guitar_index;
	int num_fields_in_guitar = 8;

    public JsonLoader(String dataFileName, String directoryName) throws IOException {
		this.dataFileName = dataFileName;
		this.directoryName = directoryName;
		this.inv_index = 0;
		this.guitar_index = 0;
		ObjectMapper objectMapper = new ObjectMapper();
		System.out.println(directoryName + dataFileName);
		this.inv = objectMapper.readValue(new File(directoryName + dataFileName), JsonInventory.class);
		// for(int i = 0; i < num_fields_in_guitar; i++){
		// 	System.out.println(inv.inventory.get(1).getTraitByIndex(i));
		// }
		// throw new IndexOutOfBoundsException();
    }

    public boolean hasNext() {
		return inv_index < inv.inventory.size() - 1 || (inv_index == inv.inventory.size() - 1 && guitar_index < num_fields_in_guitar);
    }

    public String next() {
		if(guitar_index < num_fields_in_guitar){
			return inv.inventory.get(inv_index).getTraitByIndex(guitar_index++);
		}else if(inv_index < inv.inventory.size() - 1){
			inv_index++;
			guitar_index = 0;
			return inv.inventory.get(inv_index).getTraitByIndex(guitar_index++);
		}
		return null;
    }

    // Common read-next-line routine - detects end of file,
    // skips blank lines, returns true for non-file-errors
    public boolean getNextLine() {
		return true;
    }

}