import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assumptions.assumeTrue;

import java.io.InputStream;
import java.util.Properties;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import app.Main;

//import ru.itklabs.Main;

public class MainTest {
    @BeforeAll
    public static void checkProperties(){
        var props = new Properties();
        // Пытаемся загрузить файл из папки resources
        InputStream inputStream = Main.class
                .getClassLoader()
                .getResourceAsStream("main.properties");

        // Если файла нет, ВСЕ тесты в этом классе будут немедленно прерваны (Skipped)
        assumeTrue(inputStream != null, "Тесты прерваны: файл application.properties не найден");

        try (inputStream) {
            props.load(inputStream);
        } catch (Exception e) {
            // Прерываем тесты, если файл поврежден и не читается
            assumeTrue(false, "Тесты прерваны: ошибка чтения файла настроек");
        }
    }

    @Test
    public void greetingWithNull(){
        var main = new Main();
        String expected = "Hello, ВанВаныч";
        try{
             assertEquals(expected, main.greet(null));
        }
        catch(Exception e){
            assertTrue(false, e.getMessage());
        }

    }

    @Test
    public void greetingWithName(){
        var main = new Main();
        var name = "Данила";
        var expected = "Hello, " + name;
        try{
             assertEquals(expected, main.greet(name));
        }
        catch(Exception e){
            assertTrue(false, e.getMessage());
        }
    }
    
    @Test
    public void greetingWithEmpty(){
        var main = new Main();
        var name = "";
        var expected = "Hello, " + name;
        try{
             assertEquals(expected, main.greet(name));
        }
        catch(Exception e){
            assertTrue(false, e.getMessage());
        }
    }
}
