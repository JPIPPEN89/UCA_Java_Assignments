package program3;

public class MP3 extends MP3Player implements Sounds
{
    protected String title;
    protected String match;

    public void print()
    {
        System.out.println("Title: " + title);
        System.out.println("File Name: " + getFileName());
    }

    public void setTitle(String title)
    {
        this.title = title;
    }

    public String getTitle()
    {
        return title;
    }


    // Put this inside your program3.MP3 class
    public static void main(String[] args)
    {
        // 1) Allocate SoundMgr
        SoundMgr soundMgr = new SoundMgr();

        // 2) Set the mp3Files of SoundMgr (use setMP3FileAt)
        String[] mp3Files = {
                "baboon", "badger", "bear", "bees", "bison", "blackbird", "bluejay", "bobcat",
                "camel", "dog", "donkey", "eagle", "elephant", "goat", "pig", "robin", "sheep",
                "bark", "drip", "glass", "hammer", "phone", "toy"
        };


        String[] mp3Titles = {
                "Baboon Making Noise", "Honey Badger", "A Black Bear", "A Hive of Bees", "Bison Grunting",
                "Blackbirds at night", "A Bluejay squaking", "A bobcat", "A camel making noise", "A dog",
                "A donkey Hee-Haw", "An eagle soaring", "An elephant doing things", "A goat", "A pig",
                "A singing Robin", "A Wooly Sheep", "A dog barking", "A dripping faucet", "A glass half full",
                "A hammer and nail", "A ringing phone", "A toy"
        };

        for (int i = 0; i < mp3Files.length; i++)
        {
            soundMgr.setMP3FileAt(mp3Files[i], i);
            soundMgr.setMP3TitleAt(mp3Titles[i], i);
        }


        String[] waveFiles = {
                "airplane", "alarm", "applause", "baby", "bomb", "chicken", "chimes", "cow", "coyote",
                "crickets", "ding", "electric", "notify", "recycle", "ringout", "saw", "drill"
        };


        String[] waveTitles = {
                "A flying airplane", "An alarm ringing", "Applause! Applause!", "A baby - A baby",
                "Dropping Bomb", "A chicken crowing", "Wind chimes", "A hungry cow", "A howling coyote",
                "Hear the crickets", "Ding Dong", "Electrical Current", "Notify Me Now", "Recycle Now",
                "Phone Ringing", "Saw Sounds", "An elecric drill"
        };

        for (int i = 0; i < waveFiles.length; i++)
        {
            soundMgr.setWaveFileAt(waveFiles[i], i);
            soundMgr.setWaveTitleAt(waveTitles[i], i);
        }


        String paragraph = (args != null && args.length > 0)
                ? args[0]
                : "\"Airplane flying over was alarmed and bombed out nearby. " +
                "An electricity filled the air as we were notify and recycled the cans created  with a phone toy.\""
                ;
        soundMgr.setParagraph(paragraph);


        Sounds[] sounds = soundMgr.findSounds();

        String context;
        for (int i = 0; i < sounds.length; i++)
        {
            System.out.println("----------------------------------------------------------------------------------------\n");
            context = soundMgr.getContext(sounds[i]);
            System.out.println("Match Found: " + context);
            sounds[i].print(); // prints Title:... and FileName:...
            sounds[i].play();  // plays the sound
        }
    }

}