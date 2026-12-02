package Week6;

/**
 * The purpose of this program is to model a television.
 * Brandon Redden 2/15/2024
 */
public class Television {
    private String MANUFACTURER; // Holds the string value of the manufacturer.
    public String getManufacturer() {
        return MANUFACTURER;
    }

    private int SCREEN_SIZE; // Holds the int value of the screen size.
    public int getScreenSize() {
        return SCREEN_SIZE;
    }

    private boolean powerOn; // Holds the value if the TV is on or off.
     public boolean power () {
         powerOn = !powerOn;
         return powerOn;
     }

    private int channel; // Holds the int value of the channel.
    public int getChannel() {
        return channel;
    }
    public void setChannel(int channel) {
        if (channel > 0 && channel < 1000) {
            this.channel = channel;
        } else {
            this.channel = 1;
        }

    }

    private int volume; // Holds the int value of the volume level.
    public int getVolume() {
        return volume;
    }

    /**
     * This method increases the volume by 1.
     * @return The new int value of the volume.
     */
    public int increaseVolume() {
        if (volume < 25) {
            volume += 1;
        } else {
            return volume;
        }
        return volume;
    }

    /**
     * This method decreases the volume by 1.
     * @return The new int value of the volume.
     */
    public int decreaseVolume() {
        if (volume > 0) {
            volume -= 1;
        } else {
            return volume;
        }
        return volume;
    }

    /**
     * This method constructs the initial values of the TV.
     * @param manufacturer String value of the manufacturer's name.
     * @param screenSize Int value of the screen size.
     */
    public Television (String manufacturer, int screenSize) {
        MANUFACTURER = manufacturer;
        if (screenSize > 10 && screenSize < 70) {
            SCREEN_SIZE = screenSize;
        } else {
            SCREEN_SIZE = 55;
        }
        powerOn = false;
        volume = 20;
        channel = 2;
    }

    public Television() {
        powerOn = false;
        channel = 0;
        volume = 0;
        MANUFACTURER = "NARMAN";
        SCREEN_SIZE = 55;
    }

    public Television (String manufacturer, int screenSize,
                       int volume, int channel, boolean powerOn) {

    }


}
