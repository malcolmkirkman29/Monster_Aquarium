import java.awt.*;


public class Sunfish {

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

    public Rectangle hitbox;


    // METHOD DEFINITION SECTION

    // Constructor Definition
    // A constructor builds the object when called and sets variable values.


    //This is a SECOND constructor that takes 3 parameters.  This allows us to specify the hero's name and position when we build it.
    // if you put in a String, an int and an int the program will use this constructor instead of the one above.
    public Sunfish(int pXpos, int pYpos) {
        xpos = pXpos;
        ypos = pYpos;
        dx =1;
        dy =1;
        width = 80;
        height = 56;
        isAlive = true;

    } // constructor

    //The move method.  Everytime this is run (or "called") the hero's x position and y position change by dx and dy
    public void move(int pdx, int pdy) {
        bounce();
        xpos = xpos + (dx*pdx);
        ypos = ypos + (dy*pdy);

        hitbox = new Rectangle(xpos, ypos, width, height);

    }

    public void bounce() {
        if(xpos>1000-width){ //Right wall
            dx=-dx;
        }
        if(xpos<0){ //Left wall
            dx=-dx;
        }
        if(ypos>700-height){ //Bottom wall
            dy=-dy;
        }
        if(ypos<0){ //Top wall
            dy=-dy;
        }
    }
}
