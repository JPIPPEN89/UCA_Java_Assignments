package program3;


public class SoundMgr
{
    private String paragraph; //Command line argument
    private String[] mp3Files = new String[100];  //Array of mp3 file names as shown on page 2
    private String[] waveFiles = new String[100]; //Array of wave file names as shown on page 2
    private String[] waveTitles = new String[100]; //Array of wave titles as shown on page 2
    private String[] mp3Titles = new String[100]; //Array of mp3 titles as shown on page 2
    private String[] prevContext;
    private String[] nextContext;
    private String[] currentContext;


    public void setParagraph(String paragraph)
    {
        this.paragraph = paragraph;
    }

    public String getParagraph()
    {
        return paragraph;
    }

    public void setMP3FileAt(String fileName, int pos)
    {
        this.mp3Files[pos] = fileName;
    }

    public void setMP3TitleAt(String title, int pos)
    {
        this.mp3Titles[pos] = title;
    }

    public void setWaveFileAt(String fileName, int pos)
    {
        this.waveFiles[pos] = fileName;
    }

    public void setWaveTitleAt(String title, int pos)
    {
        this.waveTitles[pos] = title;
    }

    public String getWaveFileAt(int pos)
    {
        return waveFiles[pos];
    }

    public String getWaveTitleAt(int pos)
    {
        return waveTitles[pos];
    }

    public String setPrevContext(int pos)
    {
        return prevContext[pos];
    }

    public String getPrevContext(int pos)
    {
        return prevContext[pos];
    }

    public String setNextContext(int pos)
    {
        return nextContext[pos];
    }

    public String getNextContext(int pos)
    {
        return nextContext[pos];
    }

    public String[] reallocateArray(String[] arr) {
        int count = 0;
        String[] temp;

        for  (String vr : arr) {
            if (vr != null) {count++;}
        }

        temp = new String[count];

        for (int i = 0; i < count; i++) {temp[i] = arr[i];}
        arr = new String[count];
        for (int i = 0; i < count; i++) {arr[i] = temp[i];}
        return arr;
    }

    public Sounds[] findSounds()
    {
        String[] paragraphArray = this.paragraph.split("\\s+");
        boolean match = false;
        Sounds[] tempArray = new Sounds[paragraphArray.length];
        Sounds[] soundsArray;
        String tempString;
        String[] tempNextContext = new String[paragraphArray.length];
        String[] tempPrevContext = new String[paragraphArray.length];
        String[] tempCurrentContext = new String[paragraphArray.length];

        this.mp3Files = reallocateArray(mp3Files);
        this.waveFiles = reallocateArray(waveFiles);
        this.mp3Titles = reallocateArray(mp3Titles);
        this.waveTitles = reallocateArray(waveTitles);


        int k = 0;

        for(int i = 0; i < paragraphArray.length; i++)
        {

            for (int j = 0; j < mp3Files.length; j++)
            {
                if ((paragraphArray[i].toLowerCase().contains(mp3Files[j].toLowerCase())))
                {
                    //tempString = paragraphArray[i-1] + " " + paragraphArray[i] + " " + paragraphArray[i+1];
                    MP3 tempMp3 =  new MP3();
                    tempMp3.setTitle(mp3Titles[j]);
                    tempMp3.setFileName("./program3/" + mp3Files[j] + ".mp3");
                    if ((i+1) < paragraphArray.length)
                    {
                        tempNextContext[k] = paragraphArray[i + 1];
                    }
                    else {tempNextContext[k] = " ";}
                    if ((i-1) > 0)
                    {
                        tempPrevContext[k] = paragraphArray[i - 1];
                    }
                    else {tempPrevContext[k] = " ";}
                    tempCurrentContext[k] = paragraphArray[i];

                    tempArray[k] = tempMp3;
                    k++;
                    break;
                }

                if (j<17)
                {
                if (paragraphArray[i].toLowerCase().contains(waveFiles[j].toLowerCase()))
                {
                    //tempString = paragraphArray[i-1] + " " + paragraphArray[i] + " " + paragraphArray[i+1];
                    Wave tempWav = new Wave();
                    tempWav.setTitle(waveTitles[j]);
                    tempWav.setFileName("./program3/" + waveFiles[j] + ".wav");

                    tempArray[k] = tempWav;
                    if ((i+1) < paragraphArray.length)
                    {
                        tempNextContext[k] = paragraphArray[i + 1];
                    }
                    else {tempNextContext[k] = " ";}
                    if ((i-1) > 0)
                    {
                        tempPrevContext[k] = paragraphArray[i - 1];
                    }
                    else {tempPrevContext[k] = " ";}
                    tempCurrentContext[k] = paragraphArray[i];

                    k++;
                    break;
                }
                }
            }
        }
        // get count for words to create array of correct size
        int count = 0;
        for (Sounds sound : tempArray) {
            if (sound != null) {
                count++;
            }
        }

        this.nextContext = new String[count];
        this.prevContext = new String[count];
        this.currentContext = new String[count];

        //instantiate soundsArray and fill
        soundsArray = new Sounds[count];
        for (int i = 0; i < count; i++) {
            if (tempArray[i] != null || tempNextContext[i] != null || tempPrevContext[i] != null) {
                soundsArray[i] = tempArray[i];
                this.nextContext[i] = tempNextContext[i];
                this.prevContext[i] = tempPrevContext[i];
                this.currentContext[i] = tempCurrentContext[i];

            }
        }
        return soundsArray;
    }



    public String getContext(Sounds sound)
    {
        String tempString = "";
        Sounds[] tempArray = this.findSounds();
        for (int i = 0; i < tempArray.length; i++) {
            if (tempArray[i].getTitle().equals(sound.getTitle()) ) {
                tempString = this.prevContext[i] + " " + this.currentContext[i] + " " + this.nextContext[i];
                return tempString;
            }
        }
        return null;
    }
}
