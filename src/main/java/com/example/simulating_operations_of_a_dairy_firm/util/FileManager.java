package com.example.simulating_operations_of_a_dairy_firm.util;
import java.io.*;
import java.util.ArrayList;

public class FileManager {
    private static final String FOLDER_PATH = "data_dairy-farmer_milk-collection-officer_mst-sharia-khoda-jui/";
    public static File getBinFile(String fileName){
        File dir = new File(FOLDER_PATH);
        if (!dir.exists()){
            dir.mkdirs();
        }
        return new File(FOLDER_PATH + fileName);
    }
    public static <T> void appendObject(String fileName, T obj) throws IOException{
        File file = getBinFile(fileName);
        FileOutputStream fos;
        ObjectOutputStream oos;
        if (file.exists()){
            fos = new FileOutputStream(file,true);
            oos = new AppendableObjectOutputStream(fos);
        } else {
            fos = new FileOutputStream(file);
            oos = new ObjectOutputStream(fos);
        }
        oos.writeObject(obj);
        oos.close();
    }
    @SuppressWarnings("unchecked")
    public static <T> ArrayList<T> readAllObjects(String fileName){
        ArrayList<T> list = new ArrayList<>();
        File file = getBinFile(fileName);
        if (!file.exists()){
            return list;
        }
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))){
            while (true){
                list.add((T) ois.readObject());
            }
        } catch (EOFException e){
        } catch (Exception e){
            e.printStackTrace();
        }
        return list;
    }
    public static <T> void overwriteAllObjects(String fileName, ArrayList<T> list) throws IOException{
        File file = getBinFile(fileName);
        if (file.exists()){
            file.delete();
        }
        for (T item : list){
            appendObject(fileName, item);
        }
    }
}
