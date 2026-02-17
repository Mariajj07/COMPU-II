package com.example.icesi.views;

import com.example.icesi.model.User;

import java.util.List;

public class UserView {

    public String listUsers(List<User> users){
        StringBuilder builder = new StringBuilder();
        builder.append("<table>");
        builder.append("<theader>");
        builder.append("<tr>");
            builder.append("<th> ID </th>");
            builder.append("<th> Name </th>");
            builder.append("<th> UserName </th>");
            builder.append("</tr>");
        builder.append("</theader>");
        builder.append("<tbody>");
        for (User user: users){
            builder.append("<tr>");
            builder.append("<td>"+user.getId()+"<td>");
            builder.append("</td>"+user.getName()+"</td>");
            builder.append("</tr>"+user.getUsername()+"</tr>");

        }
        builder.append("</tbody>");
        builder.append("</table>");
        return builder.toString();

    }
}
