package academy.lesson11;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.nio.file.Files;
import java.nio.file.Path;

public class GuildArchive {
 public static void save(Guild guild, Path file) throws IOException {
 try (ObjectOutputStream output =
 new ObjectOutputStream(Files.newOutputStream(file))) {
 output.writeObject(guild);
 }
 }

 public static Guild load(Path file)
 throws IOException, ClassNotFoundException {
 try (ObjectInputStream input = new ObjectInputStream(Files.newInputStream(file))) {
 Object object = input.readObject();
 if (!(object instanceof Guild loaded)) {
 throw new IOException("В файле нет архива гильдии");
 }
return loaded;
 }
 }
}