package com.kh.homework0902.book;

import com.kh.homework0902.book.dto.req.ReqBookInsertDto;
import com.kh.homework0902.book.dto.req.ReqBookUpdateDto;
import com.kh.homework0902.book.dto.resp.RespBookSelectDto;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Transactional
@RequiredArgsConstructor
public class BookService {

    private final BookRepository repository;

    public Long insert(ReqBookInsertDto reqDto) {
        BookEntity entity = BookEntity.from(reqDto);
        repository.insert(entity);
        return entity.getNo();
    }

    public RespBookSelectDto selectOne(Long no) {
        BookEntity bookEntity = repository.selectOne(no);
        return RespBookSelectDto.from(bookEntity);
    }

    public List<RespBookSelectDto> selectList() {
        List<BookEntity> bookEntityList = repository.selectList();
        return bookEntityList.stream().map(RespBookSelectDto::from).toList();
    }

    public Long update(Long no, ReqBookUpdateDto reqDto) {
        BookEntity entity = repository.selectOne(no);
        entity.update(reqDto);
        return entity.getNo();
    }

    public Long delete(Long no) {
        BookEntity entity = repository.selectOne(no);
        entity.delete();
        return entity.getNo();
    }
}
