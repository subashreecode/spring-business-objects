package org.example;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) throws SQLException {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        System.out.printf("Hello and welcome!Spring business objects");
        ApplicationContext ctx= new AnnotationConfigApplicationContext(AppConfig.class);



        UserDao dao = ctx.getBean(UserDao.class);
        for(User user:dao.getUsers())
        {
            System.out.println(user);
        }
        /*Connection conn = ctx.getBean(Connection.class);



        Statement stmt = conn.createStatement();
        String sql = "select * from users";
        ResultSet rs = stmt.executeQuery(sql);
        while(rs.next())
        {
            System.out.println(rs.getString("name"));
        }
*/

    }
}