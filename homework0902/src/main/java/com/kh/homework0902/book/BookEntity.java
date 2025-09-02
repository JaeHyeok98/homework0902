package com.kh.homework0902.book;

import com.kh.homework0902.book.dto.req.ReqBookInsertDto;
import com.kh.homework0902.book.dto.req.ReqBookUpdateDto;
import jakarta.persistence.*;
import lombok.Getter;

import java.time.LocalDateTime;

@Entity
@Table(name = "BOOK")
@Getter
public class BookEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long no;
    @Column(nullable = false, unique = true, length = 100)
    private String title;
    @Column(nullable = false, length = 50)
    private String author;
    @Column(nullable = false)
    private Long price;

    private String delYn;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public BookEntity(){
        delYn = "N";
        createdAt = LocalDateTime.now();
    }

    public static BookEntity from(ReqBookInsertDto reqDto) {
        BookEntity bookEntity = new BookEntity();
        bookEntity.title = reqDto.getTitle();
        bookEntity.author = reqDto.getAuthor();
        bookEntity.price = reqDto.getPrice();
        return bookEntity;
    }

    public void update(ReqBookUpdateDto reqDto) {
        String dtoTitle = reqDto.getTitle();
        String dtoAuthor = reqDto.getAuthor();
        Long dtoPrice = reqDto.getPrice();

        if(dtoTitle!=null && !dtoTitle.isBlank()){
            this.title = dtoTitle;
        }
        if(dtoAuthor!=null && !dtoAuthor.isBlank()){
            this.author = dtoAuthor;
        }
        if(dtoPrice!=null && dtoPrice > 0L){
            this.price = dtoPrice;
        }
        this.updatedAt = LocalDateTime.now();
    }

    public void delete(){
        this.delYn = "Y";
        this.updatedAt = LocalDateTime.now();
    }
}
