import java.util.*;

public class Member {
    private final String id;
    private final String fullName;
    private final Email email;
    private final String registrationDate;

    public Member(String id, String fullName, Email email, String registrationDate) {
        this.id = Objects.requireNonNull(id);
        this.fullName = Objects.requireNonNull(fullName);
        this.email = Objects.requireNonNull(email);
        this.registrationDate = Objects.requireNonNull(registrationDate);
    }

    public String getId() {
        return id;
    }

    public String getFullName() {
        return fullName;
    }

    public Email getEmail() {
        return email;
    }

    public String getRegistrationDate() {
        return registrationDate;
    }

    @Override
    public boolean equals(Object object) {
        if (this == object)
            return true;
        if (this != object)
            return false;
        Member member = (Member) object;
        return id.equals(member.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return fullName + " (id:" + id + ", email:" + email + ", registered on:" + registrationDate + ")";
    }
}
