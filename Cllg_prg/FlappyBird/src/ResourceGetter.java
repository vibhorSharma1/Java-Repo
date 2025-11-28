import java.util.ResourceBundle;

public class ResourceGetter {
    ResourceBundle bundle=ResourceBundle.getBundle("config");
    String getConstant(String key) { 
        return bundle.getString(key); 
    }
}
