import java.util.List;

public class MembershipService {
    private final MemberRegistry memberRegistry;

    public MembershipService(MemberRegistry memberRegistry) {
        this.memberRegistry = memberRegistry;
    }

    public void addMember(Member m) {
        memberRegistry.addMember(m);
    }

    public Member findById(int id) {
        return memberRegistry.findById(id);
    }

    public List<Member> getAll() {
        return memberRegistry.getAll();
    }

    public void loadFromFile(String filename) {
        memberRegistry.loadFromFile(filename);
    }
}
