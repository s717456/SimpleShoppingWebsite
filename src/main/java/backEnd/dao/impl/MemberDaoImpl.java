package backEnd.dao.impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import backEnd.dao.MemberDao;
import backEnd.entity.Member;
import backEnd.util.DbConnection;

public class MemberDaoImpl implements MemberDao {

    @Override
    public void addMember(Member member) throws SQLException {
        String sql = "INSERT INTO member(name, username, password, address, phone) VALUES(?,?,?,?,?)";
        try (Connection conn = DbConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, member.getName());
            ps.setString(2, member.getUsername());
            ps.setString(3, member.getPassword());
            ps.setString(4, member.getAddress());
            ps.setString(5, member.getPhone());
            ps.executeUpdate();
        }
    }

    @Override
    public void updateMember(Member member) throws SQLException {
        String sql = "UPDATE member SET name=?, username=?, password=?, address=?, phone=? WHERE id=?";
        try (Connection conn = DbConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, member.getName());
            ps.setString(2, member.getUsername());
            ps.setString(3, member.getPassword());
            ps.setString(4, member.getAddress());
            ps.setString(5, member.getPhone());
            ps.setInt(6, member.getId());
            ps.executeUpdate();
        }
    }

    @Override
    public void deleteMember(int id) throws SQLException {
        String sql = "DELETE FROM member WHERE id=?";
        try (Connection conn = DbConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }

    @Override
    public Member findById(int id) throws SQLException {
        String sql = "SELECT * FROM member WHERE id=?";
        try (Connection conn = DbConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return mapRow(rs);
            }
        }
        return null;
    }

    @Override
    public List<Member> findAll() throws SQLException {
        List<Member> list = new ArrayList<>();
        String sql = "SELECT * FROM member ORDER BY id DESC";
        try (Connection conn = DbConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(mapRow(rs));
            }
        }
        return list;
    }

    @Override
    public Member login(String username, String passwordHash) throws SQLException {
        String sql = "SELECT * FROM member WHERE username=? AND password=?";
        try (Connection conn = DbConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, username);
            ps.setString(2, passwordHash);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return mapRow(rs);
            }
        }
        return null;
    }

    @Override
    public boolean checkUsername(String username) throws SQLException {
        String sql = "SELECT id FROM member WHERE username=?";
        try (Connection conn = DbConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, username);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        }
    }

    @Override
    public boolean checkUsernameExceptId(String username, int id) throws SQLException {
        String sql = "SELECT id FROM member WHERE username=? AND id<>?";
        try (Connection conn = DbConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, username);
            ps.setInt(2, id);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        }
    }

    private Member mapRow(ResultSet rs) throws SQLException {
        Member member = new Member();
        member.setId(rs.getInt("id"));
        member.setName(rs.getString("name"));
        member.setUsername(rs.getString("username"));
        member.setPassword(rs.getString("password"));
        member.setAddress(rs.getString("address"));
        member.setPhone(rs.getString("phone"));
        return member;
    }
}
