/**
 * Write out this class.
 * See the "Sprite" section of the README.md for the full spec.
 */
public class Sprite {
    // TODO (Sprites): instance variables, constructor(s), validators, methods, toString()
    public static final String[] DEFAULT_SPRITE = {
        "  ,-'\"\"\"\"\"`-.  ", //change later
        ",'          `. ",
        "/   O      O  \\",
        ":                :",
        "|                |",
        ": ',          ,' :",
        " \\  `-......-'  /",
        "  `.          ,' ",
        "    `-.____.-'   "
    };
    //Columns that need to be moved on each frame when the sprite is hit.
    private static final int[] HIT_OFFSETS = { 2, -2, 1, -1 };
    private static final int FRAME_DELAY_MS = 100; // milliseconds between frames

    private String[] art;
    private int width; 
    private int height;
    private int offsetX;
    private int offsetY;
    private Screen screen; //Create screen object
    
    //Constructors for the Sprite class
    public Sprite() {
        this(DEFAULT_SPRITE);
    }
    
    public Sprite(String[] art) {
        if(art == null || art.length == 0) {
            throw new IllegalArgumentException("Sprite art cannot be null or empty.");
        }

        this.height = art.length;
        this.width = 0;
        for (String line : art) {
            if(line == null) {
                throw new IllegalArgumentException("Sprite art cannot contain a null row.");
            }
            if (line.length() > this.width) {
                this.width = line.length();
            }
        }
        this.offsetX = 0;
        this.offsetY = 0;
        this.art = art;

    }
   
   public static String[] getArt(String name) {
       for (int i = 0; i < CharacterDex.ALL_CHARACTERS.length; i++) {
           if (CharacterDex.ALL_CHARACTERS[i].getName().equals(name)) {
               return CharacterDex.ALL_SPRITES[i];
           }
       }
       return null;
   }


   public static int getWidth(int width) {
       return width;
   }


   public static int getHeight(int height) {
       return height;
   }
   //Setters
   public void setScreen(Screen screen) {
       this.screen = screen;
   }

   public void setOffset(int dx, int dy) {
       this.offsetX = dx;
       this.offsetY = dy;
   }


   public void animateHit() {
    //TODO: animateHit() calls render() and pauses for a short time between each frame to create a "shaking" effect.
    if (screen == null) {
        throw new IllegalStateException("Screen is not set for this sprite.");
    }
    for (int offset : HIT_OFFSETS) {
        setOffset(offset, 0);
        screen.render();
        screen.pause(FRAME_DELAY_MS);

    }



   }
   public String toString() {
    return String.join("\n", art); //puts a new line between each row of the sprite art
    
   }
    //must be able to access screen from sprite
   /*
   MUST ADD NEW FIELD: set Screen
   character will have a sprite --> connect sprite to screen.java
   you need to set sprite (given a sprite), must do a function on sprite.java class
   insted of set screen, should say sprite
   set sprite.screen to an object
   */
}

