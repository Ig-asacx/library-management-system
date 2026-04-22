import java.sql.*;

public class MemberDAO {
    private Connection conn;

    public MemberDAO() {
        this.conn = DBConnection.getConnection();
    }

    // ✅ Add a member to database
    public void addMember(Member member) {
        String sql = "INSERT INTO members (member_id, name) VALUES (?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, member.memberId);
            ps.setString(2, member.name);
            ps.executeUpdate();
            System.out.println("Member added to database: " + member.name);
        } catch (SQLException e) {
            System.out.println("Error adding member: " + e.getMessage());
        }
    }

    // 📋 Display all members from database
    public void displayAllMembers() {
        String sql = "SELECT * FROM members";
        try (Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            System.out.println("\n--- All Members ---");
            while (rs.next()) {
                System.out.println("Member ID: " + rs.getInt("member_id")
                    + " | Name: " + rs.getString("name"));
            }
        } catch (SQLException e) {
            System.out.println("Error fetching members: " + e.getMessage());
        }
    }
    // Get all members as a string for GUI
    public String getAllMembersAsString() {
        StringBuilder sb = new StringBuilder();
        String sql = "SELECT * FROM members";
        try (Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                sb.append("Member ID: ").append(rs.getInt("member_id"))
                  .append(" | Name: ").append(rs.getString("name"))
                  .append("\n");
            }
        } catch (SQLException e) {
            sb.append("Error: ").append(e.getMessage());
        }
        return sb.length() > 0 ? sb.toString() : "No members found!";
    }
}