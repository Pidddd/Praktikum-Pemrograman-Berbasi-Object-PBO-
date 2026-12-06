/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.polinema.repository;

import id.ac.polinema.PasswordHasher;
import id.ac.polinema.model.User;
import java.sql.ResultSet;
import java.sql.SQLException;
import org.apache.commons.dbutils.QueryRunner;
import org.apache.commons.dbutils.ResultSetHandler;
import org.sqlite.SQLiteDataSource;

public class JdbcUserRepository implements UserRepository {

    private QueryRunner run;

    public JdbcUserRepository(String databasePath) {
        SQLiteDataSource dataSource = new SQLiteDataSource();
        dataSource.setUrl("jdbc:sqlite:" + databasePath);
        this.run = new QueryRunner(dataSource);
        createTableIfNotExists();
        seedDefaultUsers();
    }

    private void createTableIfNotExists() {
        String sql = "create table if not exists users ("
                + "username text primary key, "
                + "password_hash text not null)";
        try {
            run.update(sql);
        } catch (SQLException e) {
            throw new IllegalStateException("Failed to initialize users table", e);
        }
    }

    private void seedDefaultUsers() {
        addUserIfMissing("teller1", "teller123");
        addUserIfMissing("teller2", "teller456");
    }

    private void addUserIfMissing(String username, String password) {
        if (findByUsername(username) == null) {
            save(new User(username, PasswordHasher.hash(password)));
        }
    }

    private void save(User user) {
        String sql = "insert or replace into users (username, password_hash) values (?, ?)";
        try {
            run.update(sql, user.getUsername(), user.getPasswordHash());
        } catch (SQLException e) {
            throw new IllegalStateException("Failed to save user " + user.getUsername(), e);
        }
    }

    @Override
    public User findByUsername(String username) {
        String sql = "select * from users where username = ?";
        try {
            return run.query(sql, new UserHandler(), username);
        } catch (SQLException e) {
            throw new IllegalStateException("Failed to find user " + username, e);
        }
    }

    private static class UserHandler implements ResultSetHandler<User> {

        @Override
        public User handle(ResultSet rs) throws SQLException {
            return rs.next() ? new User(rs.getString("username"), rs.getString("password_hash")) : null;
        }
    }
}
