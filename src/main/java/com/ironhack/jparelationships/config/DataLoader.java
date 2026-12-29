package com.ironhack.jparelationships.config;

import com.ironhack.jparelationships.model.Association;
import com.ironhack.jparelationships.model.BillableTask;
import com.ironhack.jparelationships.model.Conference;
import com.ironhack.jparelationships.model.Contact;
import com.ironhack.jparelationships.model.Division;
import com.ironhack.jparelationships.model.Event;
import com.ironhack.jparelationships.model.Exhibition;
import com.ironhack.jparelationships.model.Guest;
import com.ironhack.jparelationships.model.GuestStatus;
import com.ironhack.jparelationships.model.InternalTask;
import com.ironhack.jparelationships.model.Member;
import com.ironhack.jparelationships.model.MemberStatus;
import com.ironhack.jparelationships.model.Name;
import com.ironhack.jparelationships.model.Speaker;
import com.ironhack.jparelationships.repository.AssociationRepository;
import com.ironhack.jparelationships.repository.ContactRepository;
import com.ironhack.jparelationships.repository.DivisionRepository;
import com.ironhack.jparelationships.repository.EventRepository;
import com.ironhack.jparelationships.repository.GuestRepository;
import com.ironhack.jparelationships.repository.TaskRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

/**
 * Creates sample data on startup. It runs in one transaction so the lazy collections
 * can be read when the results are printed.
 */
@Component
public class DataLoader implements CommandLineRunner {

    private final ContactRepository contactRepository;
    private final AssociationRepository associationRepository;
    private final DivisionRepository divisionRepository;
    private final EventRepository eventRepository;
    private final GuestRepository guestRepository;
    private final TaskRepository taskRepository;

    public DataLoader(ContactRepository contactRepository,
                      AssociationRepository associationRepository,
                      DivisionRepository divisionRepository,
                      EventRepository eventRepository,
                      GuestRepository guestRepository,
                      TaskRepository taskRepository) {
        this.contactRepository = contactRepository;
        this.associationRepository = associationRepository;
        this.divisionRepository = divisionRepository;
        this.eventRepository = eventRepository;
        this.guestRepository = guestRepository;
        this.taskRepository = taskRepository;
    }

    @Override
    @Transactional
    public void run(String... args) {
        loadContacts();
        loadAssociation();
        loadEvents();
        loadTasks();
        printQueries();
    }

    // 1. Public Relations Contact System
    private void loadContacts() {
        contactRepository.saveAll(List.of(
                new Contact("Acme PR", "Account Director", new Name("Dr.", "Laura", "Ann", "Vega")),
                new Contact("Bright Media", "Press Officer", new Name("Mr.", "Tom", "James", "Reed")),
                new Contact("Nova Agency", "Event Planner", new Name("Mrs.", "Sofia", "Maria", "Lopez"))));
    }

    // 2. Nurse Association: 1 association, 7 divisions, each with at least one member
    private void loadAssociation() {
        Association association = new Association("Nurse Association of Spain");

        String[] districts = {"North", "South", "East", "West", "Central", "Islands", "Coast"};
        for (int i = 0; i < districts.length; i++) {
            Division division = new Division("Division " + (i + 1), districts[i]);
            division.addMember(new Member("President " + (i + 1), MemberStatus.ACTIVE, LocalDate.of(2027, 1, 15)));
            division.addMember(new Member("Nurse " + (i + 1), i % 2 == 0 ? MemberStatus.ACTIVE : MemberStatus.LAPSED,
                    LocalDate.of(2026, 6, 30)));
            association.addDivision(division);
        }

        // Cascade saves the divisions and their members.
        associationRepository.save(association);

        // The president is one of the division's own members, so it is set after they exist.
        for (Division division : association.getDivisions()) {
            division.setPresident(division.getMembers().get(0));
        }
    }

    // 3. Event Management System: 2 conferences and 1 exhibition, each with guests
    private void loadEvents() {
        Conference conference1 = new Conference("Java Summit", LocalDate.of(2027, 3, 10), 2, "Madrid");
        conference1.addSpeaker(new Speaker("Ana Torres", 45));
        conference1.addSpeaker(new Speaker("Luis Garcia", 60));
        conference1.addGuest(new Guest("Marta", GuestStatus.ATTENDING));
        conference1.addGuest(new Guest("Pablo", GuestStatus.NO_RESPONSE));

        Conference conference2 = new Conference("Data Day", LocalDate.of(2027, 5, 20), 1, "Barcelona");
        conference2.addSpeaker(new Speaker("Eva Ruiz", 30));
        conference2.addGuest(new Guest("Carlos", GuestStatus.NOT_ATTENDING));

        Exhibition exhibition = new Exhibition("Modern Art Expo", LocalDate.of(2027, 9, 1), 14, "Valencia");
        exhibition.addGuest(new Guest("Lucia", GuestStatus.ATTENDING));
        exhibition.addGuest(new Guest("Diego", GuestStatus.ATTENDING));

        // Cascade saves the speakers and guests.
        eventRepository.saveAll(List.of(conference1, conference2, exhibition));
    }

    // Optional challenge: Task Management System
    private void loadTasks() {
        taskRepository.saveAll(List.of(
                new BillableTask("Client website", LocalDate.of(2027, 2, 1), false, new BigDecimal("85.00")),
                new BillableTask("Audit report", LocalDate.of(2027, 2, 15), true, new BigDecimal("120.50")),
                new InternalTask("Update wiki", LocalDate.of(2027, 1, 20), false),
                new InternalTask("Team retrospective", LocalDate.of(2027, 1, 25), true)));
    }

    private void printQueries() {
        System.out.println("--- Divisions in district 'North' ---");
        divisionRepository.findByDistrict("North").forEach(division ->
                System.out.println(division + " president=" + division.getPresident().getName()
                        + ", members=" + division.getMembers().size()));

        System.out.println("--- Guests ATTENDING ---");
        guestRepository.findByStatus(GuestStatus.ATTENDING).forEach(System.out::println);

        System.out.println("--- Association divisions ---");
        associationRepository.findAll().forEach(association ->
                System.out.println(association + " has " + association.getDivisions().size() + " divisions"));

        System.out.println("--- All events (polymorphic query) ---");
        eventRepository.findAll().forEach(event -> System.out.println(event + " guests=" + event.getGuests().size()));

        System.out.println("--- All tasks (polymorphic query) ---");
        taskRepository.findAll().forEach(System.out::println);
    }
}
