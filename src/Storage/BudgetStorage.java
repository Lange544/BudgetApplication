package Storage;

import Data.Budget;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonSyntaxException;
import com.google.gson.TypeAdapter;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.lang.reflect.Type;
import java.time.LocalDate;
import java.util.ArrayList;

public class BudgetStorage {
    private static final String FILE_NAME = "resources/budgets.json";

    // Create a single configured Gson instance with pretty printing and LocalDate support
    private static final Gson gson = new GsonBuilder()
            .setPrettyPrinting()
            .registerTypeAdapter(LocalDate.class, new TypeAdapter<LocalDate>() {
                @Override
                public void write(JsonWriter out, LocalDate value) throws IOException {
                    out.value(value != null ? value.toString() : null);
                }

                @Override
                public LocalDate read(JsonReader in) throws IOException {
                    return LocalDate.parse(in.nextString());
                }
            })
            .create();

    // SAVE METHOD
    public static void saveBudgets(ArrayList<Budget> list) {
        try (FileWriter writer = new FileWriter(FILE_NAME)) {
            gson.toJson(list, writer);
            System.out.println("Successfully saved budgets to " + FILE_NAME);
        } catch (IOException e) {
            System.out.println("Error saving budgets: " + e.getMessage());
        }
    }

    // LOAD METHOD
    public static ArrayList<Budget> loadBudgets() {
        File file = new File(FILE_NAME);

        if (!file.exists()) {
            System.out.println("No saved budgets found. Creating a new database...");
            return new ArrayList<>();
        }

        try (FileReader reader = new FileReader(file)) {
            Type budgetListType = new TypeToken<ArrayList<Budget>>() {}.getType();
            ArrayList<Budget> list = gson.fromJson(reader, budgetListType);

            if (list == null) {
                return new ArrayList<>();
            }

            System.out.println("Successfully loaded saved budgets!");
            return list;

        } catch (IOException | JsonSyntaxException e) {
            System.out.println("Error reading JSON file, starting with an empty list.");
            return new ArrayList<>();
        }
    }
}
