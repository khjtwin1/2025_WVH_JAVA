package wvh1303_4;

abstract class MusicPlayer {
    String song, singer;

    MusicPlayer(String song, String singer) {
        this.song = song;
        this.singer = singer;
    }
    void play(){}
}

class MP3Player extends MusicPlayer {
    private int size;

    MP3Player(String song, String singer, int size) {
        super(song, singer);
        this.size = size;
    }
    @Override
    void play() {
        System.out.println("MP3 파일로 '" + song + "(" + size + "MB) - " + singer + "'을 재생합니다.");
    }
}

class StreamingPlayer extends MusicPlayer {
    private double time;

    StreamingPlayer(String song, String singer, double time) {
        super(song, singer);
        this.time = time;
    }
    @Override
    void play() {
        System.out.println("스트리밍으로 '" + song + "(" + time + "분) - " + singer + "'을 재생합니다.");
    }
}

public class Main {
    public static void main(String[] args) {
        MP3Player mp3 = new MP3Player("Blue Valentine", "NMIXX", 30);
        StreamingPlayer stream = new StreamingPlayer("Golden", "케데헌", 3.6);

        mp3.play();
        stream.play();
    }
}
