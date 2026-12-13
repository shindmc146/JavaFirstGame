package main;

import entity.Entity;
import entity.Player;
import object.SuperObject;
import tile.TileManager;

import javax.swing.*;
import java.awt.*;

public class GamePanel extends JPanel implements Runnable{

    // SCREEN SETTINGS
    final int originalTileSize = 16; // 16x16 tiles

    // In modern screens 16x16 is too small so we need to adjust it by scaling it
    final int scale = 3;
    public final int tileSize = originalTileSize * scale; // 48x48 the actual tile size that will be displayed

    // these values are how many tiles we show on the screen vertically and horizontally
    public final int maxScreenCol = 16;
    public final int maxScreenRow = 12;
    // ratio is 4:3 then

    // Size of screen is then gonna be:
    public final int screenWidth = tileSize * maxScreenCol; // 768 pixels
    public final int screenHeight = tileSize * maxScreenRow; // 576 pixels


    // WORLD SETTINGS
    public final int maxWorldCol = 50;
    public final int maxWorldRow = 50;
    public final int worldWidth = tileSize * maxWorldCol;
    public final int worldHeight = tileSize * maxWorldRow;


    // FPS
    final int FPS = 60;




    // SYSTEM
    TileManager tileM = new TileManager(this);
    public KeyHandler keyH = new KeyHandler(this); // KeyHandler
    Sound music = new Sound();
    Sound se = new Sound();
    public AssetSetter aSetter = new AssetSetter(this);
    public UI ui = new UI(this);
    public CollisionChecker cChecker = new CollisionChecker(this);
    Thread gameThread; // To draw the stuff


    // ENTITY AND OBJECTS
    public Player player = new Player(this, keyH);
    public SuperObject objs[] = new SuperObject[10]; // this only means we can display up to 10 objects at the same time
    public Entity npc[] = new Entity[10];
    // GAME STATE
    public int gameState;
    public final int PLAY_STATE = 1;
    public final int PAUSE_STATE = 2;
    public final int DIALOGUE_STATE = 3;
    public GamePanel(){
        // Setting the sizes of this class/Jpanel
        this.setPreferredSize(new Dimension(screenWidth, screenHeight));
        this.setBackground(Color.BLACK);
        this.setDoubleBuffered(true); // Improves the performance by drawing stuff on a different screen or something
        this.addKeyListener(keyH); // Give the listener to the screen
        this.setFocusable(true); // This so it can receive inputs from the listener

    }


    public void setupGame(){
        aSetter.setObject();
        aSetter.setNPC();
        playMusic(0);
        stopMusic();
        gameState = PLAY_STATE;
    }


    public void startGameThread(){
        gameThread = new Thread(this);
        gameThread.start();
    }


    // GAME LOOP

    // THREAD METHOD
//    @Override
//    public void run() {
//
//        double drawInterval = 1000000000/FPS; // 0.01666 seconds
//        double nextDrawTime = System.nanoTime() + drawInterval;
//
//        while(gameThread != null){
//            Long currentTime = System.nanoTime(); // 1000,000,000 nanoseconds = 1 second
//
//            // 1. UPDATE: update information such as the character position
//            update();
//            // 2. DRAW: draw the screen with the updated information
//            // repaint calls paintComponent
//            repaint();
//
//
//
//            try {
//                // Check how much times till the next draw time so to make the thread wait
//                double remainingTime = nextDrawTime - System.nanoTime();
//                remainingTime = remainingTime/1000000; // remainingTime is nanoSeconds so we need to convert it to milis for the sleep method
//
//                if (remainingTime < 0) { // just in case update() and repaint() took such a long time and left no remaining time
//                    remainingTime = 0;  // the thread doesn't need to sleep
//                }
//                Thread.sleep((long) remainingTime);
//
//                // Set the new draw time
//                nextDrawTime += drawInterval;
//            } catch (InterruptedException e) {
//                e.printStackTrace();
//            }
//        }
//
//
//    }


    // DELTA METHOD
    @Override
    public void run(){
        double drawInterval = (double) 1000000000 /FPS;
        double delta = 0;
        long lastTime = System.nanoTime();
        long currentTime;

        // Only for the FPS showing
        long timer = 0;
        int drawCount = 0;
        while (gameThread != null) {

            currentTime = System.nanoTime();
            timer += (currentTime - lastTime);
            delta += (currentTime - lastTime) / drawInterval;

            lastTime = currentTime;
            if (delta >= 1)  {
                update();
                repaint();
                delta--;
                drawCount++;
            }

            if (timer > 1000000000){
                System.out.println("FPS: "+ drawCount);
                drawCount = 0;
                timer = 0;
            }

        }



    }

    public void update(){
        if (gameState == PLAY_STATE) {
            // PLAYER
            player.update();

            // NPC
            for (Entity e: npc){
                if (e != null) {
                    e.update();
                }
            }
        }
        if(gameState == PAUSE_STATE){

        }

    }

    // Built in method
    public void paintComponent(Graphics g){
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;


        //DEBUG
        long drawStart = 0;
        if (keyH.checkDrawTime){
            drawStart = System.nanoTime();
        }


        // Important for the tiles to draw before the player
        //TILE
        tileM.draw(g2);

        // OBJECTS
        for (SuperObject o: objs) {
            if (o != null) {
                o.draw(g2, this);
            }
        }

        //NPC
        for (Entity e: npc) {
            if (e != null) {
                e.draw(g2);
            }
        }

        // PLAYER
        player.draw(g2);
        // UI
        ui.draw(g2);


        //DEBUG
        if (keyH.checkDrawTime) {
            long drawEnd = System.nanoTime();
            long timePassed = drawEnd - drawStart;
            g2.setColor(Color.white);
            g2.drawString("Draw Time: " + timePassed, 10, 100);
            System.out.println("Draw Time: " + timePassed);
        }


        g2.dispose(); // good practice to save memory
    }

    public void playMusic(int i){
        music.setFile(i);
        music.play();
        music.loop();
    }

    public void stopMusic(){
        music.stop();
    }

    public void playSE(int i){
        se.setFile(i);
        se.play();
    }
}
