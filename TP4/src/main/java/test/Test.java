package test;

import entities.Machine;
import entities.Salle;
import services.MachineService;
import services.SalleService;

import java.util.Date;

public class Test {

    public static void main(String[] args) {
        SalleService roomService = new SalleService();
        MachineService machineService = new MachineService();

        // Create and save rooms
        Salle room1 = new Salle("A1");
        Salle room2 = new Salle("B2");
        roomService.create(room1);
        roomService.create(room2);

        // Create and save machines
        Machine machine1 = new Machine("M123", new Date(), roomService.findById(1));
        Machine machine2 = new Machine("M124", new Date(), roomService.findById(2));
        machineService.create(machine1);
        machineService.create(machine2);

        // Display rooms and their machines
        for(Salle room : roomService.findAll()) {
            System.out.println("Room: " + room.getCode());
            for(Machine machine : room.getMachines()) {
                System.out.println("  Machine: " + machine.getRef());
            }
        }

        // Test findBetweenDate method
        Date startDate = new Date(110, 0, 1);
        Date endDate = new Date();
        System.out.println("Machines purchased between " + startDate + " and " + endDate + ":");
        for(Machine m : machineService.findBetweenDate(startDate, endDate)) {
            System.out.println(m.getRef() + " purchased on " + m.getDateAchat());
        }
    }
}