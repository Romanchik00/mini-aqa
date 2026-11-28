package app;

import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.Properties;

public class Main {
    public static void main(String[] args){}

    public String greet(String name) throws Exception{
        if(name == null){
            Properties props = new Properties();
            InputStream is = Main.class.getResourceAsStream("/main.properties");
            try (InputStreamReader reader = new InputStreamReader(is, StandardCharsets.UTF_8)) {
            props.load(reader);
        }
            var _name = props.getProperty("name");
            if(_name != null)
                return "Hello, " + _name;
            else
                throw new Exception("Имя не найдено");
        }
        return "Hello, " + name;
    }
}