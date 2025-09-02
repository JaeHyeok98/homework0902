package com.kh.homework0902.book;

import com.kh.homework0902.book.dto.req.ReqBookInsertDto;
import com.kh.homework0902.book.dto.req.ReqBookUpdateDto;
import com.kh.homework0902.book.dto.resp.RespBookSelectDto;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/book")
@RequiredArgsConstructor
public class BookApiController {

    private final BookService service;

    @PostMapping
    public ResponseEntity<String> insert(@RequestBody ReqBookInsertDto reqDto){
        Long insertNo = service.insert(reqDto);
        String result = insertNo + "번 도서 등록 성공!";
        return ResponseEntity.ok().body(result);
    }

    @GetMapping("/{no}")
    public ResponseEntity<RespBookSelectDto> selectOne(@PathVariable Long no){
        RespBookSelectDto respDto = service.selectOne(no);
        return ResponseEntity.ok().body(respDto);
    }

    @GetMapping
    public ResponseEntity<List<RespBookSelectDto>> selectList(){
        List<RespBookSelectDto> resultList = service.selectList();
        return ResponseEntity.ok().body(resultList);
    }

    @PutMapping("/{no}")
    public ResponseEntity<String> update(@PathVariable Long no, @RequestBody ReqBookUpdateDto reqDto){
        Long updateNo = service.update(no, reqDto);
        String result = updateNo + "번 도서 정보 수정 성공!";
        return ResponseEntity.ok().body(result);
    }

    @DeleteMapping("/{no}")
    public ResponseEntity<String> delete(@PathVariable Long no){
        Long deleteNo = service.delete(no);
        String result = deleteNo + "번 도서 정보 삭제 성공!";
        return ResponseEntity.ok().body(result);
    }

}
