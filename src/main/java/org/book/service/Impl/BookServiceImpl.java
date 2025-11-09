package org.book.service.Impl;

import org.apache.ibatis.session.SqlSession;
import org.book.DAO.BookMapper;
import org.book.DAO.StudentMapper;
import org.book.entity.Book;
import org.book.entity.Borrow;
import org.book.entity.Student;
import org.book.service.BookService;
import org.book.utils.MybatisUtil;

import java.util.*;
import java.util.stream.Collectors;

public class BookServiceImpl implements BookService {
    @Override
    public List<Borrow> getBorrowList() {
        try (SqlSession sqlSession = MybatisUtil.getSqlSession()) {
            BookMapper mapper = sqlSession.getMapper(BookMapper.class);
            mapper.getBorrowList().forEach(System.out::println);
            return mapper.getBorrowList();
        }
    }

    @Override
    public void returnBook(String id) {
        try (SqlSession sqlSession = MybatisUtil.getSqlSession()) {
            BookMapper mapper = sqlSession.getMapper(BookMapper.class);
            mapper.deleteBorrow(id);
            sqlSession.commit();
        }
    }

    @Override
    public List<Book> getActiveBookList() {
        Set<Integer> set = new HashSet<>();
        this.getBorrowList().forEach(borrow -> set.add(borrow.getBook_id()));
        try(SqlSession sqlSession = MybatisUtil.getSqlSession()){
            BookMapper mapper = sqlSession.getMapper(BookMapper.class);
            return mapper.getBookList().stream().filter(book -> !set.contains(book.getBid()))
                    .collect(Collectors.toList());
        }
    }

    @Override
    public List<Student> getStudentList() {
        try(SqlSession sqlSession = MybatisUtil.getSqlSession()){
            StudentMapper mapper = sqlSession.getMapper(StudentMapper.class);
            return mapper.getAllStudent();
        }
    }

    @Override
    public void addBorrow(int sid, int bid) {
        try(SqlSession session = MybatisUtil.getSqlSession()){
            BookMapper mapper = session.getMapper(BookMapper.class);
            mapper.addBorrow(bid, sid);
        }
    }

    @Override
    public Map<Book, Boolean> getBookList() {
        Set<Integer> set = new HashSet<>();
        this.getBorrowList().forEach(borrow -> set.add(borrow.getBook_id()));
        try(SqlSession session = MybatisUtil.getSqlSession()){
            Map<Book, Boolean> map = new LinkedHashMap<>();
            BookMapper mapper = session.getMapper(BookMapper.class);
            mapper.getBookList().forEach(book -> map.put(book, set.contains(book.getBid())));
            return map;
        }
    }

    @Override
    public void deleteBook(int bid) {
        try(SqlSession session = MybatisUtil.getSqlSession()){
            BookMapper mapper = session.getMapper(BookMapper.class);
            mapper.deleteBook(bid);
        }
    }

    @Override
    public void addBook(String title, String desc, double price) {
        try(SqlSession session = MybatisUtil.getSqlSession()){
            BookMapper mapper = session.getMapper(BookMapper.class);
            mapper.addBook(title,desc,price);
        }
    }

}






















