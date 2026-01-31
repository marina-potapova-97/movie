import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

public class MoviesManagerTest {

    @Test
    public void testAddMovie() {
        MoviesManager manager = new MoviesManager();
        manager.add("Bloodshot");
        manager.add("Forward");
        manager.add("The Belgrade Hotel");
        manager.add("Gentlemen");
        manager.add("The Invisible Man");
        manager.add("The trolls. World Tour");
        manager.add("Number one");
        String[] actual = manager.findAll();
        String[] expected = {"Bloodshot", "Forward", "The Belgrade Hotel", "Gentlemen", "The Invisible Man", "The trolls. World Tour", "Number one"};
        Assertions.assertArrayEquals(expected, actual);
    }

    @Test
    public void testFindAllEmpty() {
        MoviesManager manager = new MoviesManager();
        String[] actual = manager.findAll();
        String[] expected = {};
        Assertions.assertArrayEquals(expected, actual);
    }

    @Test
    public void testFindAll() {
        MoviesManager manager = new MoviesManager();
        manager.add("The Invisible Man");
        manager.add("The trolls. World Tour");
        manager.add("Number one");
        String[] expected = {"The Invisible Man", "The trolls. World Tour", "Number one"};
        String[] actual = manager.findAll();
        Assertions.assertArrayEquals(expected, actual);
    }

    @Test
    void testFindLastDefaultLimit() {
        MoviesManager manager = new MoviesManager();
        manager.add("Bloodshot");
        manager.add("Forward");
        manager.add("The Belgrade Hotel");
        manager.add("Gentlemen");
        manager.add("The Invisible Man");
        manager.add("The trolls. World Tour");
        manager.add("Number one");
        String[] expected = {"Number one", "The trolls. World Tour", "The Invisible Man", "Gentlemen", "The Belgrade Hotel"};
        String[] actual = manager.findLast();
        Assertions.assertArrayEquals(expected, actual);
    }

    @Test
    void testFindLastCustomtLimit() {
        MoviesManager manager = new MoviesManager(4);
        manager.add("Bloodshot");
        manager.add("Forward");
        manager.add("The Belgrade Hotel");
        manager.add("Gentlemen");
        manager.add("The Invisible Man");
        String[] expected = {"The Invisible Man", "Gentlemen", "The Belgrade Hotel", "Forward"};
        String[] actual = manager.findLast();
        Assertions.assertArrayEquals(expected, actual);
    }

}

