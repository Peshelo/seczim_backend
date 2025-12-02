package tech.stabnashiamunashe.risk.notifications.model;

import jakarta.persistence.*;
import lombok.*;
import tech.stabnashiamunashe.risk.configs.models.User;

import java.util.HashSet;
import java.util.Set;

@Getter
@Setter
@RequiredArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "notifications")
public class Notifications {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
            name = "user_notifications",
            joinColumns = @JoinColumn(name = "notification_id"),
            inverseJoinColumns = @JoinColumn(name = "user_id")
    )
    private Set<User> users = new HashSet<>();

    private String title;

    private String subTitle;

    private String message;

    public void addUser(User user) {
        this.users.add(user);
        user.getNotifications().add(this);
    }

    public void removeUser(User user) {
        this.users.remove(user);
        user.getNotifications().remove(this);
    }

}
