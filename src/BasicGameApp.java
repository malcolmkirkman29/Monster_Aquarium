//Basic Game Application
//Version 2
// Basic Object, Image, Movement
// Astronaut moves to the right.
// Threaded

//K. Chun 8/2018

//*******************************************************************************
//Import Section
//Add Java libraries needed for the game
//import java.awt.Canvas;

//Graphics Libraries
import java.awt.Graphics2D;
import java.awt.image.BufferStrategy;
import java.awt.*;
import javax.swing.JFrame;
import javax.swing.JPanel;


//*******************************************************************************
// Class Definition Section

public class BasicGameApp implements Runnable {

   //Variable Definition Section
   //Declare the variables used in the program 
   //You can set their initial values too
   
   //Sets the width and height of the program window
	final int WIDTH = 1000;
	final int HEIGHT = 700;

   //Declare the variables needed for the graphics
	public JFrame frame;
	public Canvas canvas;
   public JPanel panel;
   
	public BufferStrategy bufferStrategy;
	public Image manateePic;
	public Image sunfishPic;
	public Image bubblePic;
	public Image kelpPic;

	public Image seaBackgroundPic;

   //Declare the objects used in the program
   //These are things that are made up of more than one variable type
	//Declare manatees
	public Manatee manatee;
	public Manatee manatee2;

	//Declare sunfish
	public Sunfish sunfish;
	public Sunfish sunfish2;
	public Sunfish sunfish3;

	//Declare bubbles
	public Bubble bubble;
	public Bubble bubble2;
	public Bubble bubble3;
	public Bubble bubble4;
	public Bubble bubble5;

	//Declare kelp
	public Kelp kelp;
	public Kelp kelp2;
	public Kelp kelp3;

	public int randomX;
	public int randomY;


   // Main method definition
   // This is the code that runs first and automatically
	public static void main(String[] args) {
		BasicGameApp ex = new BasicGameApp();   //creates a new instance of the game
		new Thread(ex).start();                 //creates a threads & starts up the code in the run( ) method  
	}


   // Constructor Method
   // This has the same name as the class
   // This section is the setup portion of the program
   // Initialize your variables and construct your program objects here.
	public BasicGameApp() {
      
      setUpGraphics();
       
      //variable and objects
      //create (construct) the objects needed for the game and load up 
		//Manatee objects
		manateePic = Toolkit.getDefaultToolkit().getImage("manatee.png"); //load the picture

		manatee = new Manatee(0,0);
		randomX = (int)(Math.random()*(1000-manatee.width))+1;
		randomY = (int)(Math.random()*(700-manatee.height))+1;
		manatee.xpos = randomX;
		manatee.ypos = randomY;

		manatee2 = new Manatee(0,0);
		randomX = (int)(Math.random()*(1000-manatee2.width))+1;
		randomY = (int)(Math.random()*(700-manatee2.height))+1;
		manatee.xpos = randomX;
		manatee.ypos = randomY;

		//Sunfish
		sunfishPic = Toolkit.getDefaultToolkit().getImage("bluegillSunfish.png");

		sunfish = new Sunfish(randomX,randomY);
		randomX = (int)(Math.random()*(1000-sunfish.width))+1;
		randomY = (int)(Math.random()*(700-sunfish.height))+1;
		sunfish.xpos = randomX;
		sunfish.ypos = randomY;

		sunfish2 = new Sunfish(randomX,randomY);
		randomX = (int)(Math.random()*(1000-sunfish2.width))+1;
		randomY = (int)(Math.random()*(700-sunfish2.height))+1;
		sunfish2.xpos = randomX;
		sunfish2.ypos = randomY;

		sunfish3 = new Sunfish(randomX,randomY);
		randomX = (int)(Math.random()*(1000-sunfish3.width))+1;
		randomY = (int)(Math.random()*(700-sunfish3.height))+1;
		sunfish3.xpos = randomX;
		sunfish3.ypos = randomY;

		//Bubbles
		bubblePic = Toolkit.getDefaultToolkit().getImage("bubble.png");

		bubble = new Bubble(0,700);
		randomX = (int)(Math.random()*(1000-bubble.width))+1;
		bubble.xpos = randomX;

		bubble2 = new Bubble(0,700);
		randomX = (int)(Math.random()*(1000-bubble2.width))+1;
		bubble2.xpos = randomX;

		bubble3 = new Bubble(0,700);
		randomX = (int)(Math.random()*(1000-bubble3.width))+1;
		bubble3.xpos = randomX;

		bubble4 = new Bubble(0,700);
		randomX = (int)(Math.random()*(1000-bubble4.width))+1;
		bubble4.xpos = randomX;

		bubble5 = new Bubble(0,700);
		randomX = (int)(Math.random()*(1000-bubble5.width))+1;
		bubble5.xpos = randomX;

		//Kelp
		kelpPic = Toolkit.getDefaultToolkit().getImage("kelp.png");

		kelp = new Kelp(0,700);
		randomX = (int)(Math.random()*(1000-kelp.width))+1;
		kelp.xpos = randomX;

		kelp2 = new Kelp(0,700);
		randomX = (int)(Math.random()*(1000-kelp2.width))+1;
		kelp2.xpos = randomX;

		kelp3 = new Kelp(0,700);
		randomX = (int)(Math.random()*(1000-kelp3.width))+1;
		kelp3.xpos = randomX;

		seaBackgroundPic = Toolkit.getDefaultToolkit().getImage("seaBackground.png");



	}// BasicGameApp()

   
//*******************************************************************************
//User Method Section
//
// put your code to do things here.

   // main thread
   // this is the code that plays the game after you set things up
	public void run() {

      //for the moment we will loop things forever.
		while (true) {

         	moveThings();  //move all the game objects
         	render();  // paint the graphics
         	pause(20); // sleep for 10 ms
			crashing();
			timeBasedActions();
		}
	}

	private void crashing(){
		//Collision for manatee and manatee2
		if(!manatee.hitbox.intersects(manatee2.hitbox)){
			manatee.isCrashingManatee2 = false;
		}
		if(manatee.hitbox.intersects(manatee2.hitbox) && manatee.isCrashingManatee2 == false){
			manatee.dx = -manatee.dx;
			manatee.dy = -manatee.dy;
			manatee2.dx = -manatee2.dx;
			manatee2.dy = -manatee2.dy;

			manatee.isCrashingManatee2 = true;
		}

		//Collision for manatee and sunfish
		if(!manatee.hitbox.intersects(sunfish.hitbox)){
			manatee.isCrashingSunfish = false;
		}
		if(manatee.hitbox.intersects(sunfish.hitbox) && manatee.isCrashingSunfish == false){
			System.out.println("Crash");

			manatee.dx = -manatee.dx;
			manatee.dy = -manatee.dy;
			sunfish.dx = -sunfish.dx;
			sunfish.dy = -sunfish.dy;

			manatee.isCrashingSunfish = true;
		}

		//Collision for manatee and sunfish2
		if(!manatee.hitbox.intersects(sunfish2.hitbox)){
			manatee.isCrashingSunfish2 = false;
		}
		if(manatee.hitbox.intersects(sunfish2.hitbox) && manatee.isCrashingSunfish2 == false){
			manatee.dx = -manatee.dx;
			manatee.dy = -manatee.dy;
			sunfish2.dx = -sunfish2.dx;
			sunfish2.dy = -sunfish2.dy;

			manatee.isCrashingSunfish2 = true;
		}

		//Collision for manatee and sunfish3
		if(!manatee.hitbox.intersects(sunfish3.hitbox)){
			manatee.isCrashingSunfish3 = false;
		}
		if(manatee.hitbox.intersects(sunfish3.hitbox) && manatee.isCrashingSunfish3 == false){
			manatee.dx = -manatee.dx;
			manatee.dy = -manatee.dy;
			sunfish3.dx = -sunfish3.dx;
			sunfish3.dy = -sunfish3.dy;

			manatee.isCrashingSunfish3 = true;
		}

		//Collision for manatee2 and sunfish
		if(!manatee2.hitbox.intersects(sunfish.hitbox)){
			manatee2.isCrashingSunfish = false;
		}
		if(manatee2.hitbox.intersects(sunfish.hitbox) && manatee2.isCrashingSunfish == false){
			System.out.println("Crash");

			manatee2.dx = -manatee2.dx;
			manatee2.dy = -manatee2.dy;
			sunfish.dx = -sunfish.dx;
			sunfish.dy = -sunfish.dy;

			manatee2.isCrashingSunfish = true;
		}

		//Collision for manatee and sunfish2
		if(!manatee2.hitbox.intersects(sunfish2.hitbox)){
			manatee2.isCrashingSunfish2 = false;
		}
		if(manatee2.hitbox.intersects(sunfish2.hitbox) && manatee2.isCrashingSunfish2 == false){
			manatee2.dx = -manatee2.dx;
			manatee2.dy = -manatee2.dy;
			sunfish2.dx = -sunfish2.dx;
			sunfish2.dy = -sunfish2.dy;

			manatee2.isCrashingSunfish2 = true;
		}

		//Collision for manatee and sunfish3
		if(!manatee2.hitbox.intersects(sunfish3.hitbox)){
			manatee2.isCrashingSunfish3 = false;
		}
		if(manatee2.hitbox.intersects(sunfish3.hitbox) && manatee2.isCrashingSunfish3 == false){
			manatee2.dx = -manatee2.dx;
			manatee2.dy = -manatee2.dy;
			sunfish3.dx = -sunfish3.dx;
			sunfish3.dy = -sunfish3.dy;

			manatee2.isCrashingSunfish3 = true;
		}

		//Collision for manatee and kelp
		if(manatee.hitbox.intersects(kelp.hitbox) && kelp.isAlive == true && manatee.width < 352){
			manatee.height = manatee.height +5;
			manatee.width = manatee.width +10;
			kelp.isAlive = false;
			kelp.respawnTimer = 50;
		}

		//Collision for manatee and kelp2
		if(manatee.hitbox.intersects(kelp2.hitbox) && kelp2.isAlive == true && manatee.width < 352){
			manatee.height = manatee.height +5;
			manatee.width = manatee.width +10;
			kelp2.isAlive = false;
			kelp2.respawnTimer = 50;

		}

		//Collision for manatee and kelp3
		if(manatee.hitbox.intersects(kelp3.hitbox) && kelp3.isAlive == true && manatee.width < 352){
			manatee.height = manatee.height +5;
			manatee.width = manatee.width +10;
			kelp3.isAlive = false;
			kelp3.respawnTimer = 50;
		}

		//Collision for manatee2 and kelp
		if(manatee2.hitbox.intersects(kelp.hitbox) && kelp.isAlive == true && manatee2.width < 352){
			manatee2.height = manatee2.height +10;
			manatee2.width = manatee2.width +20;
			kelp.isAlive = false;
			kelp.respawnTimer = 50;
		}

		//Collision for manatee2 and kelp2
		if(manatee2.hitbox.intersects(kelp2.hitbox) && kelp2.isAlive == true && manatee2.width < 352){
			manatee2.height = manatee2.height +10;
			manatee2.width = manatee2.width +20;
			kelp2.isAlive = false;
			kelp2.respawnTimer = 50;
		}

		//Collision for manatee2 and kelp3
		if(manatee2.hitbox.intersects(kelp3.hitbox) && kelp3.isAlive == true && manatee2.width < 352){
			manatee2.height = manatee2.height +10;
			manatee2.width = manatee2.width +20;
			kelp3.isAlive = false;
			kelp3.respawnTimer = 50;
		}

		//Collision for bubbles
		if(manatee.hitbox.intersects(bubble.hitbox) || manatee2.hitbox.intersects(bubble.hitbox) || sunfish.hitbox.intersects(bubble.hitbox) || sunfish2.hitbox.intersects(bubble.hitbox) || sunfish3.hitbox.intersects(bubble.hitbox)){
			bubble.isAlive = false;
		}
		if(manatee.hitbox.intersects(bubble2.hitbox) || manatee2.hitbox.intersects(bubble2.hitbox) || sunfish.hitbox.intersects(bubble2.hitbox) || sunfish2.hitbox.intersects(bubble2.hitbox) || sunfish3.hitbox.intersects(bubble2.hitbox)){
			bubble2.isAlive = false;
		}
		if(manatee.hitbox.intersects(bubble3.hitbox) || manatee2.hitbox.intersects(bubble3.hitbox) || sunfish.hitbox.intersects(bubble3.hitbox) || sunfish2.hitbox.intersects(bubble3.hitbox) || sunfish3.hitbox.intersects(bubble3.hitbox)){
			bubble3.isAlive = false;
		}
		if(manatee.hitbox.intersects(bubble4.hitbox) || manatee2.hitbox.intersects(bubble4.hitbox) || sunfish.hitbox.intersects(bubble4.hitbox) || sunfish2.hitbox.intersects(bubble4.hitbox) || sunfish3.hitbox.intersects(bubble4.hitbox)){
			bubble4.isAlive = false;
		}
		if(manatee.hitbox.intersects(bubble5.hitbox) || manatee2.hitbox.intersects(bubble5.hitbox) || sunfish.hitbox.intersects(bubble5.hitbox) || sunfish2.hitbox.intersects(bubble5.hitbox) || sunfish3.hitbox.intersects(bubble5.hitbox)){
			bubble5.isAlive = false;
		}

	}

	public void moveThings()
	{
      //calls the move( ) code in the objects
		manatee.move(3,2);
		manatee2.move(3,2);

		sunfish.move(2,4);
		sunfish2.move(2,4);
		sunfish3.move(2,4);

		bubble.move(1,-10);
		bubble2.move(1,-10);
		bubble3.move(1,-10);
		bubble4.move(1,-10);
		bubble5.move(1,-10);

		kelp.move(2,-5);
		kelp2.move(2,-5);
		kelp3.move(2,-5);
	}

	public void timeBasedActions(){
		if(kelp.isAlive == false){
			kelp.respawnTimer--;
		}
		if(kelp.respawnTimer == 0){
			kelp.isAlive = true;
		}

		if(kelp2.isAlive == false){
			kelp2.respawnTimer--;
		}
		if(kelp2.respawnTimer == 0){
			kelp2.isAlive = true;
		}

		if(kelp3.isAlive == false){
			kelp3.respawnTimer--;
		}
		if(kelp3.respawnTimer == 0){
			kelp3.isAlive = true;
		}

		if(manatee.width > 351){
			manatee.wait = 500;
		}
		if(manatee.wait > 0){
			manatee.wait--;
		}
		if(manatee.wait < 1 && manatee.width > 176){
			manatee.width = manatee.width - 2;
			manatee.height--;
		}

		if(manatee2.width > 351){
			manatee2.wait = 500;
		}
		if(manatee2.wait > 0){
			manatee2.wait--;
		}
		if(manatee2.wait < 1 && manatee2.width > 176){
			manatee2.width = manatee2.width - 2;
			manatee2.height--;
		}
	}
	
   //Pauses or sleeps the computer for the amount specified in milliseconds
   public void pause(int time ){
   		//sleep
			try {
				Thread.sleep(time);
			} catch (InterruptedException e) {

			}
   }

   //Graphics setup method
   private void setUpGraphics() {
      frame = new JFrame("Application Template");   //Create the program window or frame.  Names it.
   
      panel = (JPanel) frame.getContentPane();  //sets up a JPanel which is what goes in the frame
      panel.setPreferredSize(new Dimension(WIDTH, HEIGHT));  //sizes the JPanel
      panel.setLayout(null);   //set the layout
   
      // creates a canvas which is a blank rectangular area of the screen onto which the application can draw
      // and trap input events (Mouse and Keyboard events)
      canvas = new Canvas();  
      canvas.setBounds(0, 0, WIDTH, HEIGHT);
      canvas.setIgnoreRepaint(true);
   
      panel.add(canvas);  // adds the canvas to the panel.
   
      // frame operations
      frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);  //makes the frame close and exit nicely
      frame.pack();  //adjusts the frame and its contents so the sizes are at their default or larger
      frame.setResizable(false);   //makes it so the frame cannot be resized
      frame.setVisible(true);      //IMPORTANT!!!  if the frame is not set to visible it will not appear on the screen!
      
      // sets up things so the screen displays images nicely.
      canvas.createBufferStrategy(2);
      bufferStrategy = canvas.getBufferStrategy();
      canvas.requestFocus();
      System.out.println("DONE graphic setup");
   
   }


	//paints things on the screen using bufferStrategy
	private void render() {
		Graphics2D g = (Graphics2D) bufferStrategy.getDrawGraphics();
		g.clearRect(0, 0, WIDTH, HEIGHT);

      //draw the image of the characters
		//Draw background
		g.drawImage(seaBackgroundPic, 0, 0, WIDTH, HEIGHT, null);

		//Draw manatees
		g.drawImage(manateePic, manatee.xpos, manatee.ypos, manatee.width, manatee.height, null);
		g.drawImage(manateePic, manatee2.xpos, manatee2.ypos, manatee2.width, manatee2.height, null);

		//Draw sunfish
		g.drawImage(sunfishPic, sunfish.xpos, sunfish.ypos, sunfish.width, sunfish.height, null);
		g.drawImage(sunfishPic, sunfish2.xpos, sunfish2.ypos, sunfish2.width, sunfish2.height, null);
		g.drawImage(sunfishPic, sunfish3.xpos, sunfish3.ypos, sunfish3.width, sunfish3.height, null);

		//Draw bubbles
		if(bubble.isAlive == true){
			g.drawImage(bubblePic, bubble.xpos, bubble.ypos, bubble.width, bubble.height, null);
		}
		if(bubble2.isAlive == true){
			g.drawImage(bubblePic, bubble2.xpos, bubble2.ypos, bubble2.width, bubble2.height, null);
		}
		if(bubble3.isAlive == true){
			g.drawImage(bubblePic, bubble3.xpos, bubble3.ypos, bubble3.width, bubble3.height, null);
		}
		if(bubble4.isAlive == true){
			g.drawImage(bubblePic, bubble4.xpos, bubble4.ypos, bubble4.width, bubble4.height, null);
		}
		if(bubble5.isAlive == true){
			g.drawImage(bubblePic, bubble5.xpos, bubble5.ypos, bubble5.width, bubble5.height, null);
		}

		//Draw kelp
		if(kelp.isAlive == true){
			g.drawImage(kelpPic, kelp.xpos, kelp.ypos, kelp.width, kelp.height, null);
		}
		if(kelp2.isAlive == true){
			g.drawImage(kelpPic, kelp2.xpos, kelp2.ypos, kelp2.width, kelp2.height, null);
		}
		if(kelp3.isAlive == true){
			g.drawImage(kelpPic, kelp3.xpos, kelp3.ypos, kelp3.width, kelp3.height, null);
		}

		g.dispose();

		bufferStrategy.show();
	}
}