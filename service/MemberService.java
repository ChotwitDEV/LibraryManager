package service;
import model.Member;
import util.FileManager;
import java.util.ArrayList;
import java.util.List;

public class MemberService {
    private ArrayList<Member> members = new ArrayList<>();
    private String filePath;

    public MemberService(String filePath) {
        this.filePath = filePath;
        loadMembers();
    }

    public void addMember(Member m) { members.add(m); }
    public ArrayList<Member> getAllMembers() { return members; }

    public Member findMemberById(String id) {
        return members.stream().filter(m -> m.getId().equals(id)).findFirst().orElse(null);
    }
    
    public boolean removeMemberById(String id) {return members.removeIf(member -> member.getId().equals(id)); }

    private void loadMembers() {
        List<String> lines = FileManager.readFromFile(filePath);
        for (String line : lines) {
            String[] parts = line.split(",");
            if (parts.length >= 2) {
                members.add(new Member(parts[0], parts[1]));
            }
        }
    }

    public void saveMembers() {
        List<String> lines = new ArrayList<>();
        for (Member m : members) {
            lines.add(m.getId() + "," + m.getName());
        }
        FileManager.writeToFile(filePath, lines);
    }
}
