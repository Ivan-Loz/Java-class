package academy.lesson11;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import java.io.IOException;
import java.nio.file.Path;
import static org.junit.jupiter.api.Assertions.*;

class ArchiveTransientTest {
 @TempDir
 Path tempDir;

 @Test
 void temporaryNoteIsNotStored() throws IOException, ClassNotFoundException {
 Hero hero = new Hero("Ада", 2, 30);
 hero.setSessionNote("Ожидает задание сегодня");
 Guild guild = new Guild("Стражи");
 guild.addHero(hero);
 Path file = tempDir.resolve("guild.bin");

 GuildArchive.save(guild, file);
 Guild restored = GuildArchive.load(file);
 Hero restoredHero = restored.getHeroes().get(0);

 assertEquals("Ада", restoredHero.getName());
 assertEquals(30, restoredHero.getGold());
 assertNull(restoredHero.getSessionNote());
 assertEquals("Ожидает задание сегодня", hero.getSessionNote());
  }
}