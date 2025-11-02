package program2;
import java.util.regex.Pattern;


public class Palindrome
{
    private String sentence;
    private String[] words;
    private String delimiter;

    public Palindrome()
    {
        sentence = "Every man for himself";
        delimiter = " ";
        this.words = sentence.trim().split("(?:\\Q" + delimiter + "\\E)+");
    }

    public Palindrome(String sentence)
    {
        this.sentence = sentence;
        this.delimiter = " ";
        this.words = sentence.trim().split("(?:\\Q" + delimiter + "\\E)+");
    }

    public Palindrome(String sentence, String delimiter)
    {
        this.sentence = sentence;
        this.delimiter = delimiter;
        this.words = sentence.trim().split("(?:\\Q" + delimiter + "\\E)+");
    }

/*
    private String[] parseDelimiter()
    {
        StringBuilder word = new StringBuilder();
        char c =  delimiter.charAt(0);
        int length = delimiter.length();
        int[] indices = new int[this.sentence.length()];

        if (this.delimiter.length() == 1)
        {
            return this.sentence.split(this.delimiter);
        }
        int j = 0;

        for  (int i = 0; i < this.sentence.length(); i++)
        {
            if  (this.sentence.charAt(i) == c)
            {
                for (int k = 0; k < length; k++)
                {
                    indices[j] = i+k;
                    j++;
                }
            }

        }
        j = 0;
        for  (int i = 0; i < this.sentence.length(); i++)
        {
            if (i > 0 && indices[j] == 0)
            {
                continue;
            }
            if (indices[j] == i) {
                word.append(" ");
                j++;
                continue;
            }

            word.append(this.sentence.charAt(i));
        }
        String[] wordsArray = word.toString().split(" ");

        return wordsArray;


*/




    public String getSentence()
    {
        return sentence;
    }

    public String getDelimiter()
    {
        return delimiter;
    }

    public String getWordAt(int index)
    {
        return words[index];
    }

    public void setSentence(String sentence) {
        this.sentence = sentence;

    }

    public void setDelimiter(String delimiter) {
        this.delimiter = delimiter;
    }

    public String[] getWords()
    {
        return this.words;
    }

    public boolean reversible()
    {
        int o = 0;

        String[] newWords = new String[getNoWords()];
        for (int i = 0; i < words.length; i++)
        {
            if (!getWordAt(i).isEmpty())
            {
                newWords[o] = getWordAt(i);
                o++;
            }
        }

        int j = newWords.length - 1;

        if (newWords.length == 1)
        {
            AePlayWave sound = new AePlayWave("./program2/chord.wav");
            sound.play();
            return true;
        }

        for (int i = 0; i < newWords.length; i++){

            if (!newWords[i].equalsIgnoreCase(newWords[j]))
            {
                AePlayWave sound = new AePlayWave("./program2/WindowsCriticalStop.wav");
                sound.play();
                return false;
            }
            j--;
        }
        AePlayWave sound = new AePlayWave("./program2/tada.wav");
        sound.play();
        return true;

    }

    public int getNoWords()
    {

        int count = 0;
        for (int i = 0; i < this.words.length; i++){

            if (getWordAt(i).equalsIgnoreCase(""))
            {
                continue;
            }
            else
            {
                count++;
            }
        }
        return count;

    }
    public String singleDelimiter()
    {
        StringBuilder sentence = new StringBuilder();
        int count = getNoWords();

        for (int i = 0; i < words.length; i++){
            if (words[i].equalsIgnoreCase("")) continue;

            count--;
            if (count == 0)
            {
                sentence.append(getWordAt(i));
                break;
            }
            sentence.append(getWordAt(i)+getDelimiter());
        }

        return sentence.toString();
    }

    public String reverseDelimiter()
    {
        StringBuilder sentence = new StringBuilder();
        int count = getNoWords();

        for (int i = words.length - 1; i >= 0; i--){
            if (words[i].equalsIgnoreCase(""))
            {
                continue;
            }
            count--;
            if (count == 0)
            {
                sentence.append(words[i]);
                break;
            }
            sentence.append(words[i]+delimiter);
        }

        return sentence.toString();
    }



public static void main(String[] args)
{
    boolean result = false;
    Palindrome palindrome;

    if  (args.length == 0)
    {
        palindrome = new Palindrome();
        result = palindrome.reversible();
    }
    else if (args.length == 1)
    {
        palindrome = new Palindrome(args[0]);
        result = palindrome.reversible();
    }
    else
    {
        palindrome = new Palindrome(args[0],args[1]);
        result = palindrome.reversible();
    }

    if (!result)
    {
        System.out.println("Palindrome Not Found");
        System.out.println("Original Sentence: " + palindrome.getSentence());
        System.out.println("Original String with single delimiter: " + "\""
                + palindrome.delimiter + "\" " + palindrome.singleDelimiter());
        System.out.println("Reverse String with single delimiter: " + "\"" +
                palindrome.delimiter + "\" " + palindrome.reverseDelimiter());
    }

    else
    {
        if (palindrome.getNoWords() == 1){
            System.out.println("Single Word Palindrome Found");
            System.out.println("Word: " + palindrome.getSentence());

        }
        else
        {
            System.out.println("Palindrome Found");
            System.out.println("Original Sentence: " + palindrome.getSentence());
            System.out.println("Original Sentence with single delimiter: " + "\"" +
                    palindrome.delimiter + "\" " + palindrome.singleDelimiter());
        }

    }


}
}
