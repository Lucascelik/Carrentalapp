
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class MemberRegistry {
    private List<Member> members = new ArrayList<>();

    public void addMember(Member m) {
         members.add(m);
    }

    public Member findById(int id) {
        return members.stream()
                .filter(m-> m.getId() == id)
                .findFirst()
                .orElse(null);
    }

    public List<Member> getAll() {
        return members;
    }

    public void loadFromFile (String filename) {
        members.clear();
        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
            br.lines()
                    .filter(line -> !line.isEmpty() && !line.trim().startsWith("#"))
                    .forEach(line->{
                        String[] parts = line.split(";");
                        if (parts.length >= 3) {
                            int id = Integer.parseInt(parts[0].trim());
                            String name = parts[1].trim();
                            String type = parts[2].trim();
                            addMember(new Member(id, name, type));
                        }
                    });

        }  catch (IOException e){
            System.out.println("Kunde inte läsa members-fil '" + filename + "': " + e.getMessage());
        }
    }
}
