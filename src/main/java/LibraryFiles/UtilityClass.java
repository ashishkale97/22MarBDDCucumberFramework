package LibraryFiles;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class UtilityClass {

    public static String getPFData(String key) throws IOException {
        FileInputStream file=new FileInputStream("C:\\Users\\Admin\\IdeaProjects\\22ndMarBDDCucumberFramework\\src\\main\\java\\LibraryFiles\\PropertyFile\\PropertyFile.properties");
        Properties p = new Properties();
        p.load(file);
        String value = p.getProperty(key);
        return value;
    }
}