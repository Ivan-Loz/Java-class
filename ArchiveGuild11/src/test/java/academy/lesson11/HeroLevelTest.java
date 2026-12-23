package academy.lesson11;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.file.Path;
import static org.junit.jupiter.api.Assertions.*;

class HeroLevelTest {

    @TempDir
    Path tempDir;

    @Test
    void LevelUpIsHero() {
        Guild guild = new Guild("Северная гильдия");
        guild.addHero(new Hero("Ада", 2, 30));
        guild.addHero(new Hero("Бор", 4, 70));

        Hero restoredHero = guild.getHeroes().get(0);
        restoredHero.levelUp();
        assertEquals(3, restoredHero.getLevel());
    }
    @Test
    void LevelUpIsHeroSaveAndLoadIsFails() throws IOException, ClassNotFoundException{
        Guild guild = new Guild("Северная гильдия");
        guild.addHero(new Hero("Ада", 2, 30));
        guild.addHero(new Hero("Бор", 4, 70));
        Path file = tempDir.resolve("guildLevel.bin");

        GuildArchive.save(guild, file);

        Hero restoredHero = guild.getHeroes().get(0);

        restoredHero.levelUp();

        Guild restored = GuildArchive.load(file);

        Hero restoredHeroLevel = restored.getHeroes().get(0);

        assertEquals(2, restoredHeroLevel.getLevel());

        GuildArchive.save(guild, file);

        restored = GuildArchive.load(file);

        restoredHeroLevel = restored.getHeroes().get(0);

        assertEquals(3, restoredHeroLevel.getLevel());


    }
}