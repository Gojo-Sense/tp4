package services;

import entities.Salle;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import services.SalleService;

import java.util.List;

import static org.junit.Assert.*;

public class SalleServiceTest {

    private SalleService salleService;
    private Salle testRoom;

    @Before
    public void setUp() {
        salleService = new SalleService();
        testRoom = new Salle();
        testRoom.setCode("A101");

        salleService.create(testRoom);
    }

    @After
    public void tearDown() {
        Salle foundSalle = salleService.findById(testRoom.getId());
        if (foundSalle != null) {
            salleService.delete(foundSalle);
        }
    }

    @Test
    public void testCreate() {
        assertNotNull("Salle should have been created with an ID", testRoom.getId());
    }

    @Test
    public void testFindById() {
        Salle foundSalle = salleService.findById(testRoom.getId());
        assertNotNull("Salle should be found", foundSalle);
        assertEquals("Found salle should match", testRoom.getCode(), foundSalle.getCode());
    }

    @Test
    public void testUpdate() {
        testRoom.setCode("B202");
        boolean result = salleService.update(testRoom);
        assertTrue("Salle should be updated successfully", result);

        Salle updatedSalle = salleService.findById(testRoom.getId());
        assertEquals("Updated salle code should match", "B202", updatedSalle.getCode());
    }

    @Test
    public void testDelete() {
        boolean result = salleService.delete(testRoom);
        assertTrue("Salle should be deleted successfully", result);

        Salle foundSalle = salleService.findById(testRoom.getId());
        assertNull("Salle should not be found after deletion", foundSalle);
    }

    @Test
    public void testFindAll() {
        List<Salle> salles = salleService.findAll();
        assertNotNull("Salles list should not be null", salles);
        assertTrue("Salles list should contain at least one salle", salles.size() > 0);
    }
}