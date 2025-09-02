package com.kh.homework0902.book.dto.resp;

import com.kh.homework0902.book.BookEntity;
import lombok.Getter;

import java.time.LocalDateTime;

@Getter
public class RespBookSelectDto {

    private Long no;
    private String title;
    private String author;
    private Long price;
    private String delYn;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public static RespBookSelectDto from(BookEntity bookEntity) {
        RespBookSelectDto respDto = new RespBookSelectDto();
        respDto.no = bookEntity.getNo();
        respDto.title = bookEntity.getTitle();
        respDto.author = bookEntity.getAuthor();
        respDto.price = bookEntity.getPrice();
        respDto.delYn = bookEntity.getDelYn();
        respDto.createdAt = bookEntity.getCreatedAt();
        respDto.updatedAt = bookEntity.getUpdatedAt();
        return respDto;
    }
}
