package example;

public class WriteToFile {


    public void writeToFile(int toFile) {
        String path = System.getProperty("user.dir");
        String writeTo = String.valueOf(toFile);
        try {
//            FileWriter fileWriter = new FileWriter()


        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
