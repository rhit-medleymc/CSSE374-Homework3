package main.java.hw3;

public class JsonGuitar {
    public String serialNumber;
    public double price;
    public String builder;
    public String model;
    public String guitarType;
    public int numStrings;
    public String backWood;
    public String topWood;

    public JsonGuitar(){}

    public void setTraitByIndex(int index, String value){
        switch (index) {
            case 0:
                this.serialNumber = value;
                break;
            case 1:
                this.price = Double.parseDouble(value);
                break;
            case 2:
                this.builder = value;
                break;
            case 3:
                this.model = value;
                break;
            case 4:
                this.guitarType = value;
                break;
            case 5:
                this.numStrings = Integer.parseInt(value);
                break;
            case 6:
                this.backWood = value;
                break;
            case 7:
                this.topWood = value;
                break;
            default:
                throw new IndexOutOfBoundsException();
        }
    }

    public String getTraitByIndex(int index){
        switch (index) {
            case 0:
                return this.serialNumber;
            case 1:
                return Double.toString(this.price);
            case 2:
                return this.builder;
            case 3:
                return this.model;
            case 4:
                return this.guitarType;
            case 5:
                return Integer.toString(this.numStrings);
            case 6:
                return this.backWood;
            case 7:
                return this.topWood;
            default:
                throw new IndexOutOfBoundsException();
        }
    }
}
