package entity;

import main.GamePanel;
import main.KeyHandler;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;

public class Player extends Entity{
    GamePanel gp;
    KeyHandler keyH;

    public final int screenX;
    public final int screenY;

    public Player(GamePanel gp, KeyHandler keyH){
        this.gp = gp;
        this.keyH = keyH;

        screenX = gp.screenWidth/2 - (gp.tileSize/2);
        screenY = gp.screenHeight/2 - (gp.tileSize/2);

        solidArea = new Rectangle();
        solidArea.x = 12*2 + 12;
        solidArea.y = (16*2) + 22;
        solidArea.width = 10*2 + 5;
        solidArea.height = 9*2 + 5;

        setDefaultValues();
        getPlayerImage();
    }

    public void setDefaultValues(){
        worldX = gp.tileSize * 23;
        worldY = gp.tileSize * 21;
        speed = 4;
        direction = "down";
    }

    public void getPlayerImage(){
        try {
            up1 = ImageIO.read(getClass().getResourceAsStream("/player/red_up_1.png"));
            up2 = ImageIO.read(getClass().getResourceAsStream("/player/red_up_2.png"));
            up3 = ImageIO.read(getClass().getResourceAsStream("/player/red_up_3.png"));

            down1 = ImageIO.read(getClass().getResourceAsStream("/player/red_down_1.png"));
            down2 = ImageIO.read(getClass().getResourceAsStream("/player/red_down_2.png"));
            down3 = ImageIO.read(getClass().getResourceAsStream("/player/red_down_3.png"));

            left1 = ImageIO.read(getClass().getResourceAsStream("/player/red_left_1.png"));
            left2 = ImageIO.read(getClass().getResourceAsStream("/player/red_left_2.png"));
            left3 = ImageIO.read(getClass().getResourceAsStream("/player/red_left_3.png"));

            right1 = ImageIO.read(getClass().getResourceAsStream("/player/red_right_1.png"));
            right2 = ImageIO.read(getClass().getResourceAsStream("/player/red_right_2.png"));
            right3 = ImageIO.read(getClass().getResourceAsStream("/player/red_right_3.png"));


        }catch (IOException e){
            e.printStackTrace();
        }
    }

    public void update(){

        // So that the player's sprite doesn't change unless u press a key
        if (keyH.upPressed || keyH.downPressed || keyH.leftPressed || keyH.rightPressed){
            if (keyH.upPressed){
                direction = "up";
            }
            else if (keyH.downPressed){
                direction = "down";
            }
            else if (keyH.leftPressed){
                direction = "left";

            }
            else if (keyH.rightPressed){
                direction = "right";
            }


            // CHECK TILE COLLISION
            collisionOn = false;
            gp.cChecker.checkTile(this);

            // IF COLLISION IS FALSE THE PLAYER CAN MOVE
            if (collisionOn == false) {
                switch (direction) {
                    case "up":
                        worldY -= speed;
                        break;
                    case "down":
                        worldY += speed;
                        break;
                    case "left":
                        worldX -= speed;
                        break;
                    case "right":
                        worldX += speed;
                        break;
                };
            }


            spriteCounter++;
            int frameAmount = 12;
            if (spriteCounter > frameAmount) {
                if (spriteNum == 1) {
                    spriteNum = 2;
                }else if (spriteNum == 2) {
                    spriteNum = 3;
                }else if (spriteNum == 3){
                    spriteNum = 1;
                }
                spriteCounter = 0;
            }

        }
        // In Java the upper left corner is X=0 Y=0


        // Basically the player moves the amount of pixels that its speed is equal to

        // this update method is called 60 per seconds so we change the sprite every frameAmount

    }

    public void draw(Graphics2D g2){
//        g2.setColor(Color.WHITE);
//        g2.fillRect(x,y,gp.tileSize,gp.tileSize);

        BufferedImage image = null;

        switch (direction) {
            case "up":
                if (spriteNum == 1) {
                    image = up1;
                }
                if (spriteNum == 2){
                    image = up2;
                }
                if (spriteNum == 3){
                    image = up3;
                }
                break;
            case "down":
                if (spriteNum == 1) {
                    image = down1;
                }
                if (spriteNum == 2){
                    image = down2;
                }
                if (spriteNum == 3){
                    image = down3;
                }
                break;
            case "left":
                if (spriteNum == 1) {
                    image = left1;
                }
                if (spriteNum == 2){
                    image = left2;
                }
                if (spriteNum == 3){
                    image = left3;
                }
                break;

            case "right":
                if (spriteNum == 1) {
                    image = right1;
                }
                if (spriteNum == 2){
                    image = right2;
                }
                if (spriteNum == 3){
                    image = right3;
                }
                break;
        };

        g2.drawImage(image,screenX,screenY,gp.tileSize*2,gp.tileSize*2,null);
        //g2.fillRect(screenX + solidArea.x,screenY + solidArea.y,solidArea.width,solidArea.height);
    }
}
