package academy.lesson11;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import static org.junit.jupiter.api.Assertions.*;

class ArchiveSafetyTest {
 @TempDir
 Path tempDir;

 @Test
 void brokenArchiveDoesNotReplaceCurrentGuild() throws IOException {
 Guild active = new Guild("Рабочая гильдия");
 active.addHero(new Hero("Ада", 2, 30));
 Path file = tempDir.resolve("broken.bin");
 Files.write(file, new byte[]{1, 2, 3, 4});
 assertThrows(IOException.class, () -> GuildArchive.load(file));

 assertEquals("Рабочая гильдия", active.getTitle());
 assertEquals(1, active.countHeroes());
 }

 @Test
 void missingArchiveReportsFileError() {
 Path file = tempDir.resolve("missing.bin");
 assertThrows(NoSuchFileException.class, () -> GuildArchive.load(file));
 }
}