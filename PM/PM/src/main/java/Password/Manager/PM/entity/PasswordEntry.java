package Password.Manager.PM.entity;
import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "password_entries")
public class PasswordEntry {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    private String website;

    @Column(nullable = false)
    private String encryptedUsername;

    @Column(nullable = false)
    private String encryptedPassword;

    private String category;

    public PasswordEntry() {
    }


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getWebsite() {
        return website;
    }

    public void setWebsite(String website) {
        this.website = website;
    }

    public String Username() {
        return Username;
    }

    public void Username(String Username) {
        this.Username = Username;
    }

    public String Password() {
        return Password;
    }

    public void Password(String Password) {
        this.Password = Password;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }
}
