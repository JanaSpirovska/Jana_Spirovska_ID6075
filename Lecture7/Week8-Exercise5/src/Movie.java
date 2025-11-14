public class Movie implements MediaItem, Playable, Downloadable {
private String title;
private String creator;
private int fileSize;
private int duration;

    public Movie(String title, String creator, int fileSize, int duration) {
        this.title = title;
        this.creator = creator;
        this.fileSize = fileSize;
        this.duration = duration;
    }

    @Override
    public String getTitle() {
        return title;
    }

    @Override
    public String getCreator() {
        return creator;
    }

    @Override
    public void play() {
        System.out.println("The movie " + title + " is being played.");
    }

    @Override
    public void pause() {
        System.out.println("The movie has been paused.");
    }

    @Override
    public void stop() {
        System.out.println("The movie has been stopped.");
    }

    @Override
    public void download() {
        System.out.println("The movie " + title + " with " + fileSize + " file size is being downloaded.");
    }
}
