import java.awt.*;

public class Kelp {

    //VARIABLE DECLARATION SECTION
    //Here's where you state which variables you are going to use.
    public String name;                //holds the name of the hero
    public int xpos;                //the x position
    public int ypos;                //the y position
    public int dx;                    //the speed of the hero in the x direction
    public int dy;                    //the speed of the hero in the y direction
    public int width;
    public int height;
    public boolean isAlive;            //a boolean to denote if the hero is alive or dead.

    public int respawnTimer;


    public Rectangle hitbox;
    // METHOD DEFINITION SECTION

    // Constructor Definition
    // A constructor builds the object when called and sets variable values.


    //This is a SECOND constructor that takes 3 parameters.  This allows us to specify the hero's name and position when we build it.
    // if you put in a String, an int and an int the program will use this constructor instead of the one above.
    public Kelp(int pXpos, int pYpos) {
        xpos = pXpos;
        ypos = pYpos;
        dx =1;
        dy =1;
        width = 32;
        height = 32;
        isAlive = true;
        respawnTimer = 100;

    } // constructor

    //The move method.  Everytime this is run (or "called") the hero's x position and y position change by dx and dy
    public void move(int pdx, int pdy) {
        wrap();
        xpos = xpos + (pdx * dx);
        ypos = ypos + (pdy * dy);

        hitbox = new Rectangle(xpos, ypos, width, height);
    }

    public void wrap() {
        if(xpos>1000){ //Right wall
            xpos = 0;
        }
        if(xpos<0){ //Left wall
            xpos = 1000;
        }
        if(ypos>700){ //Bottom wall
            ypos = 0;
        }
        if(ypos<0){ //Top wall
            ypos = 700;
        }
    }
}