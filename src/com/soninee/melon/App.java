package com.soninee.melon;

import com.soninee.melon.models.Artist;
import com.soninee.melon.models.Song;

import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class App {
    private static final String COMMAND_GOOD = "굿";

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        MelonService melonService = new MelonService();
        FavoriteManager favoriteManager = new FavoriteManager();

        System.out.println("멜론 아이디를 입력해 주세요.");
        System.out.print("ID: ");
        String melonId = scanner.nextLine().trim();
        System.out.printf("환영합니다, %s 님!%n", melonId);

        boolean running = true;
        while (running) {
            printMenu();
            String input = scanner.nextLine().trim();

            switch (input) {
                case "1":
                    handleLyricsSearch(scanner, melonService);
                    break;
                case "2":
                    handleSongRequest(scanner, melonService, favoriteManager);
                    break;
                case "3":
                    handleArtistProfile(scanner, melonService);
                    break;
                case "4":
                    showFavorites(favoriteManager);
                    break;
                case "0":
                    running = false;
                    break;
                default:
                    System.out.println("메뉴 번호를 다시 선택해 주세요.");
            }
        }

        System.out.println("프로그램을 종료합니다.");
    }

    private static void printMenu() {
        System.out.println();
        System.out.println("=== 멜론 연동 콘솔 ===");
        System.out.println("1. 가사 검색으로 노래 제목 찾기");
        System.out.println("2. 노래 제목 입력 → 가사 보기 + 재생");
        System.out.println("3. 가수 이름 입력 → 가수 프로필");
        System.out.println("4. 즐겨찾기 목록 확인");
        System.out.println("0. 종료");
        System.out.print("메뉴 선택: ");
    }

    private static void handleLyricsSearch(Scanner scanner, MelonService melonService) {
        System.out.print("검색할 가사 키워드를 입력하세요: ");
        String keyword = scanner.nextLine().trim();
        List<Song> results = melonService.searchByLyrics(keyword);

        if (results.isEmpty()) {
            System.out.println("해당 가사로 검색된 곡이 없습니다.");
            return;
        }

        System.out.println("검색 결과:");
        for (Song song : results) {
            System.out.printf("- %s (%s)%n", song.getTitle(), song.getArtistName());
        }
    }

    private static void handleSongRequest(
            Scanner scanner,
            MelonService melonService,
            FavoriteManager favoriteManager
    ) {
        System.out.print("노래 제목을 입력하세요: ");
        String title = scanner.nextLine().trim();
        Optional<Song> songOptional = melonService.findSongByTitle(title);

        if (!songOptional.isPresent()) {
            System.out.println("해당 제목의 노래를 찾지 못했습니다.");
            return;
        }

        Song song = songOptional.get();
        System.out.printf("제목: %s%n가수: %s%n", song.getTitle(), song.getArtistName());
        System.out.println("가사:");
        System.out.println(song.getLyrics());
        System.out.printf("지금 '%s' 재생 중입니다...%n", song.getTitle());

        System.out.printf("즐겨찾기에 추가하려면 '%s'를 입력하세요: ", COMMAND_GOOD);
        String command = scanner.nextLine().trim();
        if (COMMAND_GOOD.equals(command)) {
            favoriteManager.addFavorite(song);
            System.out.println("즐겨찾기에 추가되었습니다.");
        }
    }

    private static void handleArtistProfile(Scanner scanner, MelonService melonService) {
        System.out.print("가수 이름을 입력하세요: ");
        String name = scanner.nextLine().trim();
        Optional<Artist> artistOptional = melonService.findArtistByName(name);

        if (!artistOptional.isPresent()) {
            System.out.println("해당 가수를 찾지 못했습니다.");
            return;
        }

        Artist artist = artistOptional.get();
        System.out.printf("가수: %s%n프로필: %s%n", artist.getName(), artist.getProfile());
    }

    private static void showFavorites(FavoriteManager favoriteManager) {
        if (favoriteManager.isEmpty()) {
            System.out.println("즐겨찾기 목록이 비어 있습니다.");
            return;
        }

        System.out.println("즐겨찾기 목록:");
        for (Song song : favoriteManager.getFavorites()) {
            System.out.printf("- %s (%s)%n", song.getTitle(), song.getArtistName());
        }
    }
}
