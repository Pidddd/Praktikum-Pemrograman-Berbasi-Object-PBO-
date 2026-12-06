/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.polinema.repository;

import id.ac.polinema.model.Account;
import id.ac.polinema.model.CheckingAccount;
import id.ac.polinema.model.Customer;
import id.ac.polinema.model.SavingsAccount;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collection;
import org.apache.commons.dbutils.QueryRunner;
import org.apache.commons.dbutils.ResultSetHandler;
import org.sqlite.SQLiteDataSource;

public class JdbcAccountRepository implements AccountRepository {

    private final QueryRunner run;

    public JdbcAccountRepository(String databasePath) {
        SQLiteDataSource dataSource = new SQLiteDataSource();
        dataSource.setUrl("jdbc:sqlite:" + databasePath);
        this.run = new QueryRunner(dataSource);
        createTableIfNotExists();
    }

    private void createTableIfNotExists() {
        String sql = "create table if not exists accounts ("
                + "account_number text primary key, "
                + "owner_name text not null, "
                + "owner_phone text, "
                + "account_type text not null, "
                + "balance real not null, "
                + "extra_param real not null)";
        try {
            run.update(sql);
        } catch (SQLException e) {
            throw new IllegalStateException("Failed to initialize accounts table", e);
        }
    }

    @Override
    public void save(Account account) {
        String sql = "insert or replace into accounts "
                + "(account_number, owner_name, owner_phone, account_type, balance, extra_param) "
                + "values (?, ?, ?, ?, ?, ?)";
        String type;
        double extraParam;
        if (account instanceof SavingsAccount savings) {
            type = "SAVINGS";
            extraParam = savings.getInterestRate();
        } else {
            CheckingAccount checking = (CheckingAccount) account;
            type = "CHECKING";
            extraParam = checking.getOverdraftLimit();
        }
        try {
            run.update(sql, account.getAccountNumber(), account.getOwner().getName(),
                    account.getOwner().getPhone(), type, account.getBalance(), extraParam);
        } catch (SQLException e) {
            throw new IllegalStateException("Failed to save account " + account.getAccountNumber(), e);
        }
    }

    @Override
    public Account findByNumber(String accountNumber) {
        String sql = "select * from accounts where account_number = ?";
        try {
            return run.query(sql, new AccountHandler(), accountNumber);
        } catch (SQLException e) {
            throw new IllegalStateException("Failed to find account " + accountNumber, e);
        }
    }

    @Override
    public Collection<Account> findAll() {
        String sql = "select * from accounts";
        try {
            return run.query(sql, new AccountListHandler());
        } catch (SQLException e) {
            throw new IllegalStateException("Failed to load accounts", e);
        }
    }

    private static Account mapRow(ResultSet rs) throws SQLException {
        Customer owner = new Customer(rs.getString("owner_name"), rs.getString("owner_phone"));
        String accountNumber = rs.getString("account_number");
        double balance = rs.getDouble("balance");
        double extraParam = rs.getDouble("extra_param");
        if ("SAVINGS".equals(rs.getString("account_type"))) {
            return new SavingsAccount(accountNumber, owner, balance, extraParam);
        }
        return new CheckingAccount(accountNumber, owner, balance, extraParam);
    }

    private static class AccountHandler implements ResultSetHandler<Account> {

        @Override
        public Account handle(ResultSet rs) throws SQLException {
            return rs.next() ? mapRow(rs) : null;
        }
    }

    private static class AccountListHandler implements ResultSetHandler<Collection<Account>> {

        @Override
        public Collection<Account> handle(ResultSet rs) throws SQLException {
            Collection<Account> accounts = new ArrayList<>();
            while (rs.next()) {
                accounts.add(mapRow(rs));
            }
            return accounts;
        }
    }
}
