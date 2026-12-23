package academy.lesson11;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import java.io.IOException;
import java.nio.file.Path;
import static org.junit.jupiter.api.Assertions.*;

class ArchiveRoundTripTest {
 @TempDir
 Path tempDir;

 @Test
 void restoresGuildAndAllHeroes() throws IOException, ClassNotFoundException {
 Guild original = new Guild("Стражи Севера");
 original.addHero(new Hero("Ада", 2, 30));
 original.addHero(new Hero("Бор", 4, 70));
 Path file = tempDir.resolve("guild.bin");

 GuildArchive.save(original, file);
 Guild restored = GuildArchive.load(file);

 assertNotSame(original, restored);
 assertEquals("Стражи Севера", restored.getTitle());
 assertEquals(2, restored.countHeroes());
 assertEquals("Ада", restored.getHeroes().get(0).getName());
 assertEquals(70, restored.getHeroes().get(1).getGold());
 assertNotSame(original.getHeroes().get(0), restored.getHeroes().get(0));
 }
}