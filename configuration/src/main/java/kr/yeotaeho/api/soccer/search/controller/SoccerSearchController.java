package kr.yeotaeho.api.soccer.search.controller;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import kr.yeotaeho.api.soccer.search.facade.SoccerSearchFacade;
import lombok.Data;
import lombok.RequiredArgsConstructor;

/**
 * 축구 통합 검색 컨트롤러
 * 
 * React에서 호출 예시:
 * axios.post('/api/soccer/search', { keyword: '손흥민' })
 */
@RestController
@RequestMapping("/api/soccer/search")
@CrossOrigin(origins = { "http://localhost:3000",
        "http://localhost:8080" }, allowedHeaders = "*", allowCredentials = "true")
@RequiredArgsConstructor
public class SoccerSearchController {

    private final SoccerSearchFacade soccerSearchFacade;

    /**
     * 통합 검색 API
     * Player, Schedule, Stadium, Team 모든 도메인에서 검색
     * 
     * @param request 검색 요청 (keyword 포함)
     * @return 검색 완료 메시지
     */
    @PostMapping
    public String findByKeyword(@RequestBody SearchRequest request) {
        soccerSearchFacade.findByKeyword(request.getMessage());
        return "검색 완료: " + request.getMessage();
    }

    /**
     * 검색 요청 DTO
     */
    @Data
    public static class SearchRequest {
        private String message;
    }
}
