package org.example;

// Kreirati novi Java projekt koji će koristiti radne okvire Hibernate i JPA i implementirati primjer veze „M:N”
// s entitetima „Tvrtka” (engl. Company) , „Osoba” (engl. Person) i „Ugovor” (engl. Contract).

// Klasa „Person” mora sadržavati identifikator „Long id” i naziv „String name” te Set objekata klase „Contract”
// te anotacije „@ManyToMany” i „@JoinTable”.

// Klasa „Company” mora sadržavati identifikator „Long id” i naziv „String name” i Set objekata klase „Contract”
// kojem pripada taj sastojak označen s anotacijama „@ManyToMany” i „@JoinColumn”.

// Klasa „Contract” mora sadržavati identifikator „Long id”, varijablu „LocalDate” koji označava datum početka ugovora,
// cjelobrojnu vrijednost koja označava trajanje ugovora, „BigDecimal” vrijednost koja predstavlja iznos plaće te Set
// osoba i Set Company-ja označenih s „@ManyToMany” anotacijama.

// Kreirati i glavnu klasu koja kreira nekoliko entiteta, ažurira jedan od njih i obriše jedan od njih.

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;
import org.example.model.Company;
import org.example.model.Contract;
import org.example.model.Person;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("contracts");
        EntityManager em = emf.createEntityManager();
        EntityTransaction tx = em.getTransaction();

        tx.begin();

        Person person1 = new Person();
        person1.setName("Iva");

        Person person2 = new Person();
        person2.setName("Ivan");

        Company company = new Company();
        company.setName("Algebra");

        Contract contract = new Contract();
        contract.setDuration(12);
        contract.setDate(LocalDate.of(2026, 2, 4));
        contract.setSalary(BigDecimal.valueOf(1800.00));

        person1.addContract(contract);
        person2.addContract(contract);
        company.addContract(contract);

        em.persist(person1);
        em.persist(person2);

        tx.commit();
        System.out.println("Persons, company and contract saved.");

        // Update

        tx.begin();

        Person personToUpdate = em.find(Person.class, person1.getId());
        personToUpdate.setName("Ivana");

        tx.commit();
        System.out.println("Update finished.");


        // Delete

        tx.begin();

        Person personToDelete = em.find(Person.class, person2.getId());
        em.remove(personToDelete);

        tx.commit();
        System.out.println("Delete finished.");


        // List persons
        List<Person> persons =
                em.createQuery("SELECT p FROM Person p", Person.class).getResultList();

        System.out.println("\nPersons:");
        for (Person p : persons) {
            System.out.println("Name: " + p.getName());
        }

        em.close();
        emf.close();

    }
}