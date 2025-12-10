import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.io.FileWriter;
import java.io.FileReader;
import java.io.IOException;
import java.lang.reflect.Type;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;

public class JsonUtils {
    private static final String FILE_NAME = "books.json";
    private static final Gson gson = new Gson();

    public static void saveBooks(ArrayList<Books> books) {
        try (FileWriter writer = new FileWriter(FILE_NAME)) {
            gson.toJson(books, writer);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static ArrayList<Books> loadBooks() {
        try (FileReader reader = new FileReader(FILE_NAME)) {
            Type listType = new TypeToken<ArrayList<Books>>(){}.getType();
            return gson.fromJson(reader, listType);
        } catch (IOException e) {
            return new ArrayList<>();
        }
    }

    public static void reset(){
        try{
            Files.deleteIfExists(Paths.get(FILE_NAME));
        }catch(IOException e){
            e.printStackTrace();
        }
    }
}
