package org.example.dao;


import org.apache.ibatis.annotations.*;
import org.example.entity.Book;

import java.util.List;

@Mapper
public interface BookDao {


    @Insert("INSERT INTO book(title,author,price,book_desc,book_release,created_at,updated_at,create_by,update_by)" +
            "VALUES (#{title},#{author},#{price},#{bookDesc},#{bookRelease},NOW(),NOW(),#{createdBy},#{updatedBy})")
    @Options(useGeneratedKeys = true,keyProperty = "id")
    int insert(Book book);

    @Delete("DELETE FROM book WHERE id = #{id}")
    int deleteById(Integer id);

    @Update("UPDATE book SET title = #{title},author = #{author} ,price = #{price},book_desc = #{bookDesc}," +
            "book_release = #{bookRelease} ,updated_at = NOW(),update_by = #{updatedBy} WHERE id = #{id}")
    int update(Book book);

    @Select("SELECT id,title,author,price,book_desc,book_release,created_at,updated_at,create_by,update_by FROM book WHERE id = #{id}")
    Book selectById(Integer id);

    @Select(" SELECT id,title,author,price,book_desc,book_release,created_at,updated_at,create_by,update_by FROM book ORDER BY id")
    List<Book> selectAll();
}
