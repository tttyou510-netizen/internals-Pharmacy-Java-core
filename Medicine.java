package my;

public class Medicine {
    private String medicineName;
    private double medicinePrice;
    private int medicineQuantity;
    public Medicine(String medicineName, double medicinePrice, int medicineQuantity) {
        this.medicineName = medicineName;
        this.medicinePrice = medicinePrice;
        this.medicineQuantity = medicineQuantity;
    }
    public void displayMedicineDetails() {
        System.out.println("Medicine Name: " + this.medicineName);
        System.out.println("Medicine Price: " + this.medicinePrice);
        System.out.println("Medicine Quantity: " + this.medicineQuantity);
    }

    public void setMedicinePrice(double medicinePrice) {
        this.medicinePrice = medicinePrice;
    }

    public double getMedicinePrice() {
        return  medicinePrice;
    }




}
