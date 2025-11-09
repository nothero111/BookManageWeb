package org.book.DAO;

import org.apache.ibatis.annotations.*;
import org.book.entity.Book;
import org.book.entity.Borrow;

import java.util.List;

public interface BookMapper {
    @Results({
            @Result(column = "id", property = "id"),
            @Result(column = "bid", property = "book_id"),
            @Result(column = "sid", property = "student_id"),
            @Result(column = "title", property = "book_name"),
            @Result(column = "username", property = "student_name"),
            @Result(column = "time", property = "time")
    })
    @Select("select * from borrow,student, book where borrow.bid = book.bid and student.sid = borrow.sid")
    List<Borrow> getBorrowList();
    @Delete("delete from borrow where id = #{id}")
    void deleteBorrow(@Param("id") String id);
    @Select("select * from book")
    List<Book> getBookList();

    @Insert("insert into borrow(bid, sid, time) values(#{book_id}, #{student_id}, NOW())")
    void addBorrow(@Param("book_id") int book_id, @Param("student_id") int student_id);

    @Delete("delete from book where bid = #{bid}")
    void deleteBook(@Param("bid") int bid);

    @Insert("insert into book(title, `desc`, price) values(#{title}, #{desc}, #{price})")
    void addBook(@Param("title") String title, @Param("desc") String desc, @Param("price") double price);
}
