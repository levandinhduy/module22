package quan_ly_sach.util;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class ReadAndWriteFile {

    public static void writeStringListToCSVFile(String filePath, List<String> stringList, boolean append) {
        File file = new File(filePath);

        try (
                FileWriter fileWriter = new FileWriter(file, append);
                BufferedWriter bufferedWriter = new BufferedWriter(fileWriter);
        ) {
            for (String line : stringList) {
                bufferedWriter.write(line);
                bufferedWriter.newLine();
            }
        } catch (IOException e) {
            System.out.println("Loi ghi file!");
        }
    }

    public static List<String> readFileCSVToStringList(String filePath) {
        List<String> stringList = new ArrayList<>();
        File file = new File(filePath);

        if (!file.exists()) {
            return stringList;
        }

        try (
                FileReader fileReader = new FileReader(file);
                BufferedReader bufferedReader = new BufferedReader(fileReader);
        ) {
            String line;

            while ((line = bufferedReader.readLine()) != null) {
                stringList.add(line);
            }
        } catch (IOException e) {
            System.out.println("Loi doc file!");
        }

        return stringList;
    }
}