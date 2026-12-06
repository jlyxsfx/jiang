import library.MusicLibrary;

public class Main {
    static int countIdenticals(MusicLibrary lib1, MusicLibrary lib2) {
        String[] songs = lib1.getSongList();
        int counter = 0;
        for (String song : songs) {
            if (song != null && lib2.contains(song)) {
                counter++;
            }
        }
        return counter;
    }

    static String printLibraryNumber() {
        return "Es wurden " + MusicLibrary.getLibraryCount() + " Bibliotheken erstellt.";
    }

    void main(){
        MusicLibrary a = new MusicLibrary("a", 3);
        MusicLibrary b = new MusicLibrary("b");
        a.addSong("1");
        a.addSong("2");
        a.addSong("3");
        b.addSong("1");
        b.addSong("3");
        b.addSong("5");
        IO.println(a.toString());
        IO.println(b.toString());
        IO.println("Gemeinsame Songs: " + countIdenticals(a, b));
        boolean erfolgreich = a.addSong("4");
        if (erfolgreich) {
            IO.println("Hinzufügen war erfolgreich.");
        } else {
            IO.println("Hinzufügen war nicht erfolgreich.");
        }
        IO.println(printLibraryNumber());
    }
}
