package bibliotheque.projet_biblio.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "books")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Book {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private  String title;
    private String author;
    private int  year;

    private boolean available=true;

    // un livre peut etre emprunter plusieurs fois
    @OneToMany(mappedBy = "book")
    private Set<Loan> loans = new HashSet<>();

}
