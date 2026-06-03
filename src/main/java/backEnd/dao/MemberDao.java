package backEnd.dao;

import java.sql.SQLException;
import java.util.List;
import backEnd.entity.Member;

public interface MemberDao {
    void addMember(Member member) throws SQLException;
    void updateMember(Member member) throws SQLException;
    void deleteMember(int id) throws SQLException;
    Member findById(int id) throws SQLException;
    List<Member> findAll() throws SQLException;
    Member login(String username, String passwordHash) throws SQLException;
    boolean checkUsername(String username) throws SQLException;
    boolean checkUsernameExceptId(String username, int id) throws SQLException;
}
