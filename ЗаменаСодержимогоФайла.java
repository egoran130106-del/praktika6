import java.io.Console;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;

public class ЗаменаСодержимогоФайла {
    public static void main(String[] args) throws IOException {
        Path file = Paths.get(args.length == 0 ? "text.txt" : args[0]);
        Console console = System.console();
        StringBuilder text = new StringBuilder();

        try (Reader keyboard = console == null
                ? new InputStreamReader(System.in, StandardCharsets.UTF_8)
                : console.reader()) {
            char[] buffer = new char[4096];
            int count;
            while ((count = keyboard.read(buffer)) != -1) {
                text.append(buffer, 0, count);
            }
        }

        Files.write(file, text.toString().getBytes(StandardCharsets.UTF_8),
                StandardOpenOption.WRITE, StandardOpenOption.TRUNCATE_EXISTING);
    }
}
