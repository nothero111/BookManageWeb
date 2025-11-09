package org.book.DAO;

import org.apache.ibatis.annotations.Result;
import org.apache.ibatis.annotations.Results;
import org.apache.ibatis.annotations.Select;
import org.book.entity.Student;

import java.util.List;

public interface StudentMapper {
    @Select("select * from student")
    List<Student> getAllStudent();
}
