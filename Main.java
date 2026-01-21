package my;

import com.sun.source.tree.ContinueTree;

import java.io.FileWriter;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.*;

public abstract class Main {
    static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
                List<Medicine> medicines = new ArrayList<>();
              medicines.add(new Medicine("Panadol",50.0,100));
              medicines.add(new Medicine("Vitamin",100.0,20));
              medicines.add(new Medicine("Antinal",120.0,50));
        medicines.add(new Medicine("setal",30.9,10));
              System.out.println("--- Pharmacy Information ---");
              for (Medicine medicine : medicines) {
                  medicine.displayMedicineDetails();
      }
       System.out.println("\n---Filtering Medicines ---(price>40)");
              medicines .stream().filter(Medicine -> Medicine.getMedicinePrice()<40).forEach(Medicine -> Medicine.displayMedicineDetails());

              System.out.println("\n--- Emergency Stock Update (Reflection)---");
              try {
                  Medicine medicine = medicines.get(0);
                  Class<?> clazz = medicine.getClass();
                  java.lang.reflect.Field fields = clazz.getDeclaredField("medicineQuantity");
                  fields.setAccessible(true);
                  fields.set(medicine,500);
                  System.out.print(" |Update Done! New Quantity: ");
                  medicine.displayMedicineDetails();
              }
              catch (Exception e) {
                  e.printStackTrace();

              }
    }
}