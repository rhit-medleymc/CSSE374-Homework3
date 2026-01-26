package main.java.hw3;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.File;
import java.io.IOException;

/*
 * This is the text file Saver, used by InventorySaver, which is supposed 
 * to be the same for this or any other Savers used.
 */
public class JsonSaver implements Saver {

	private File file;
    private JsonInventory inv;	
    int inv_index;
	int guitar_index;
	int num_fields_in_guitar = 8;

	
	public JsonSaver(String dataFileName, String directoryName) {
		this.file = new File(directoryName + dataFileName);
        this.inv = new JsonInventory();
        this.inv_index = 0;
        this.guitar_index = 0;
        inv.inventory.add(new JsonGuitar());
	}
	
	public boolean writeNext(String data) {
		if(guitar_index == num_fields_in_guitar){
            guitar_index = 0;
            JsonGuitar newGuitar = new JsonGuitar();
            inv_index++;
            inv.inventory.add(newGuitar);
        }
        inv.inventory.get(inv_index).setTraitByIndex(guitar_index++, data);
        return true;
	}
	
	public boolean closeSaver() {
        try{
            ObjectMapper objectMapper = new ObjectMapper();
            objectMapper.writeValue(file, inv);
            return true;
        }catch(IOException e){
            return false;
        }
	}
}
