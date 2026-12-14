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
		manatee = new Manatee(10,100);
		manatee2 = new Manatee(500,350);

		//Sunfish
		sunfishPic = Toolkit.getDefaultToolkit().getImage("bluegillSunfish.png");
		sunfish = new Sunfish(10,100);
		sunfish2 = new Sunfish(10,100);
		sunfish3 = new Sunfish(((int)Math.random()*1000+1),100);

		//Bubbles
		bubblePic = Toolkit.getDefaultToolkit().getImage("bubble.png");
		bubble = new Bubble(10,700);
		bubble2 = new Bubble(((int)Math.random()*1000+1),700);
		bubble3 = new Bubble(((int)Math.random()*1000+1),700);
		bubble4 = new Bubble(((int)Math.random()*1000+1),700);
		bubble5 = new Bubble(((int)Math.random()*1000+1),700);

		//Kelp
		kelpPic = Toolkit.getDefaultToolkit().getImage("kelp.png");
		kelp = new Kelp(((int)Math.random()*1000+1),700);
		kelp2 = new Kelp(((int)Math.random()*1000+1),700);
		kelp3 = new Kelp(((int)Math.random()*1000+1),700);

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
		}
	}

	private void crashing(){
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
//		if(!manatee.hitbox.intersects(sunfish2.hitbox)){
//			manatee.isCrashingSunfish2 = false;
//		}
//		if(manatee.hitbox.intersects(sunfish2.hitbox) && manatee.isCrashingSunfish2 == false){
//			manatee.dx = -manatee.dx;
//			manatee.dy = -manatee.dy;
//			sunfish2.dx = -sunfish2.dx;
//			sunfish2.dy = -sunfish2.dy;
//
//			manatee.isCrashingSunfish2 = true;
//		}

		//Collision for manatee and sunfish3

		//Collision for manatee and kelp
		if(manatee.hitbox.intersects(kelp.hitbox) && kelp.isAlive == true){
			manatee.height = manatee.height +5;
			manatee.width = manatee.width +10;
			kelp.isAlive = false;
		}

		//Collision for bubbles
//		if(manatee.hitbox.intersects(bubble.hitbox) || manatee2.hitbox.intersects(bubble.hitbox) || sunfish.hitbox.intersects(bubble.hitbox) || sunfish2.hitbox.intersects(bubble.hitbox) || sunfish3.hitbox.intersects(bubble.hitbox)){
//			bubble.isAlive = false;
//		}
//		if(manatee.hitbox.intersects(bubble2.hitbox) || manatee2.hitbox.intersects(bubble2.hitbox) || sunfish.hitbox.intersects(bubble2.hitbox) || sunfish2.hitbox.intersects(bubble2.hitbox) || sunfish3.hitbox.intersects(bubble2.hitbox)){
//			bubble2.isAlive = false;
//		}
//		if(manatee.hitbox.intersects(bubble3.hitbox) || manatee2.hitbox.intersects(bubble3.hitbox) || sunfish.hitbox.intersects(bubble3.hitbox) || sunfish2.hitbox.intersects(bubble3.hitbox) || sunfish3.hitbox.intersects(bubble3.hitbox)){
//			bubble3.isAlive = false;
//		}
//		if(manatee.hitbox.intersects(bubble4.hitbox) || manatee2.hitbox.intersects(bubble4.hitbox) || sunfish.hitbox.intersects(bubble4.hitbox) || sunfish2.hitbox.intersects(bubble4.hitbox) || sunfish3.hitbox.intersects(bubble4.hitbox)){
//			bubble4.isAlive = false;
//		}
//		if(manatee.hitbox.intersects(bubble5.hitbox) || manatee2.hitbox.intersects(bubble5.hitbox) || sunfish.hitbox.intersects(bubble5.hitbox) || sunfish2.hitbox.intersects(bubble5.hitbox) || sunfish3.hitbox.intersects(bubble5.hitbox)){
//			bubble5.isAlive = false;
//		}

	}

	public void moveThings()
	{
      //calls the move( ) code in the objects
		manatee.move(10,5);
		manatee2.move(2,1);
		sunfish.move(5,10);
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