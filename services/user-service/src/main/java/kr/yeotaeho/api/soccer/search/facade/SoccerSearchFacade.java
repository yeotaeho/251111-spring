package kr.yeotaeho.api.soccer.search.facade;

import org.springframework.stereotype.Component;

import kr.yeotaeho.api.soccer.player.service.PlayerService;
import kr.yeotaeho.api.soccer.schedule.service.ScheduleService;
import kr.yeotaeho.api.soccer.stadium.service.StadiumService;
import kr.yeotaeho.api.soccer.team.service.TeamService;
import lombok.RequiredArgsConstructor;

/**
 * 축구 관련 통합 검색 퍼사드
 * Player, Schedule, Stadium, Team 모든 도메인에서 검색
 */
@Component
@RequiredArgsConstructor
public class SoccerSearchFacade {
    
    private final PlayerService playerService;
    private final ScheduleService scheduleService;
    private final StadiumService stadiumService;
    private final TeamService teamService;
    
    /**
     * 통합 검색 - 모든 도메인에서 keyword로 검색
     * @param message 검색어
     */
    public void findByKeyword(String message) {
        System.out.println("========================================");
        System.out.println("🔍 통합 검색 시작");
        System.out.println("📝 검색어: " + message);
        System.out.println("========================================");
        
        // Player 검색
        System.out.println("\n[Player 검색]");
        System.out.println("검색어: " + message);
        // TODO: playerService.findByKeyword(keyword);
        
        // Schedule 검색
        System.out.println("\n[Schedule 검색]");
        System.out.println("검색어: " + message);
        // TODO: scheduleService.findByKeyword(keyword);
        
        // Stadium 검색
        System.out.println("\n[Stadium 검색]");
        System.out.println("검색어: " + message);
        // TODO: stadiumService.findByKeyword(keyword);
        
        // Team 검색
        System.out.println("\n[Team 검색]");
        System.out.println("검색어: " + message);
        // TODO: teamService.findByKeyword(keyword);
        
        System.out.println("\n========================================");
        System.out.println("✅ 통합 검색 완료");
        System.out.println("========================================");
    }
}

