package org.book.DAO;

import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.book.entity.User;

public interface UserMapper {
    @Select("select * from admin where username = #{username} and password = #{password}")
    User getUser(@Param("username") String username, @Param("password") String password);
}
