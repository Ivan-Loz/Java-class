package academy.lesson11;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class GuildModelTest {
@Test
 void guildContainsTwoHeroes() {
 Guild guild = new Guild("Северная гильдия");
 guild.addHero(new Hero("Ада", 2, 30));
 guild.addHero(new Hero("Бор", 4, 70));

 assertEquals("Северная гильдия", guild.getTitle());
 assertEquals(2, guild.countHeroes());
 assertEquals("Ада", guild.getHeroes().get(0).getName());
 }

 @Test
 void returnedHeroListCannotBeEdited() {
 Guild guild = new Guild("Стражи");
 assertThrows(UnsupportedOperationException.class,
                 () -> guild.getHeroes().clear());
 }
}