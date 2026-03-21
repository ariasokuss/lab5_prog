import core.CollectionService;
import domain.Coordinates;
import domain.MusicBand;
import domain.MusicGenre;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Тесты коллекции.
 */
public class CollectionServiceTest {

    private MusicBand createBand(int participants) {
        return new MusicBand(
                "Test",
                new Coordinates(1, 1),
                participants,
                null,
                MusicGenre.RAP,
                null
        );
    }

    @Test
    void addElementTest() {
        CollectionService service = new CollectionService();
        MusicBand band = createBand(5);

        service.add(band);

        assertEquals(1, service.size());
    }

    @Test
    void clearTest() {
        CollectionService service = new CollectionService();
        service.add(createBand(5));
        service.add(createBand(10));

        service.clear();

        assertEquals(0, service.size());
    }

    @Test
    void removeByIdTest() {
        CollectionService service = new CollectionService();
        MusicBand band = createBand(5);
        service.add(band);

        boolean removed = service.removeById(band.getId());

        assertTrue(removed);
        assertEquals(0, service.size());
    }

    @Test
    void findByIdTest() {
        CollectionService service = new CollectionService();
        MusicBand band = createBand(5);
        service.add(band);

        MusicBand found = service.findById(band.getId());

        assertNotNull(found);
        assertEquals(band.getId(), found.getId());
    }

    @Test
    void getMaxTest() {
        CollectionService service = new CollectionService();
        service.add(createBand(5));
        service.add(createBand(10));

        MusicBand max = service.getMax();

        assertNotNull(max);
        assertEquals(10, max.getNumberOfParticipants());
    }

    @Test
    void getMinTest() {
        CollectionService service = new CollectionService();
        service.add(createBand(5));
        service.add(createBand(2));

        MusicBand min = service.getMin();

        assertNotNull(min);
        assertEquals(2, min.getNumberOfParticipants());
    }
}