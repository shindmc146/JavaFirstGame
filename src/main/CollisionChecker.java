package main;

import entity.Entity;
import object.SuperObject;

public class CollisionChecker {
    GamePanel gp;

    public CollisionChecker(GamePanel gp){
        this.gp = gp;
    }

    public void checkTile(Entity entity){
        int entityLeftWorldX = entity.worldX + entity.solidArea.x;
        int entityRightWorldX = entity.worldX + entity.solidArea.x + entity.solidArea.width;
        int entityTopWorldY = entity.worldY + entity.solidArea.y;
        int entityBottomWorldY =  entity.worldY + entity.solidArea.y + entity.solidArea.height;

        int entityLeftCol = entityLeftWorldX/gp.tileSize;
        int entityRightCol = entityRightWorldX/gp.tileSize;
        int entityTopRow = entityTopWorldY/gp.tileSize;
        int entityBottomRow = entityBottomWorldY/gp.tileSize;

        int tileNum1, tileNum2;
        switch (entity.direction){
            case "up":
                entityTopRow = (entityTopWorldY - entity.speed)/gp.tileSize;
                tileNum1 = gp.tileM.mapTileNum[entityTopRow][entityLeftCol];
                tileNum2 = gp.tileM.mapTileNum[entityTopRow][entityRightCol];

                if (gp.tileM.tiles[tileNum1].solid == true || gp.tileM.tiles[tileNum2].solid == true){
                    entity.collisionOn = true;
                }
                break;
            case "down":
                entityBottomRow = (entityBottomWorldY + entity.speed)/gp.tileSize;
                tileNum1 = gp.tileM.mapTileNum[entityBottomRow][entityLeftCol];
                tileNum2 = gp.tileM.mapTileNum[entityBottomRow][entityRightCol];
                if (gp.tileM.tiles[tileNum1].solid == true || gp.tileM.tiles[tileNum2].solid == true){
                    entity.collisionOn = true;
                }
                break;
            case "left":
                entityLeftCol = (entityLeftWorldX - entity.speed)/gp.tileSize;
                tileNum1 = gp.tileM.mapTileNum[entityTopRow][entityLeftCol];
                tileNum2 = gp.tileM.mapTileNum[entityBottomRow][entityLeftCol];
                if (gp.tileM.tiles[tileNum1].solid == true || gp.tileM.tiles[tileNum2].solid == true){
                    entity.collisionOn = true;
                }
                break;
            case "right":
                entityRightCol = (entityRightWorldX + entity.speed)/gp.tileSize;
                tileNum1 = gp.tileM.mapTileNum[entityTopRow][entityRightCol];
                tileNum2 = gp.tileM.mapTileNum[entityBottomRow][entityRightCol];
                if (gp.tileM.tiles[tileNum1].solid == true || gp.tileM.tiles[tileNum2].solid == true){
                    entity.collisionOn = true;
                }
                break;
        }
    }

    public int checkObject(Entity entity, boolean player){
        int index = -1;

        for (int i = 0; i < gp.objs.length; i++) {
            SuperObject cObject = gp.objs[i];
            if (cObject != null) {
                // Get entity's solid area position
                entity.solidArea.x = entity.worldX + entity.solidArea.x;
                entity.solidArea.y = entity.worldY + entity.solidArea.y;

                // Get the object's solid area position

                cObject.solidArea.x = cObject.worldX + cObject.solidArea.x;
                cObject.solidArea.y = cObject.worldY + cObject.solidArea.y;

                switch (entity.direction){
                    case "up":
                        entity.solidArea.y -= entity.speed;
                        if (entity.solidArea.intersects(cObject.solidArea)){
                            if (cObject.solid == true){
                                entity.collisionOn = true;
                            }
                            if (player == true){
                                index = i;
                            }
                        }
                        break;
                    case "down":
                        entity.solidArea.y += entity.speed;
                        if (entity.solidArea.intersects(cObject.solidArea)){
                            if (cObject.solid == true){
                                entity.collisionOn = true;
                            }
                            if (player == true){
                                index = i;
                            }
                        }
                        break;
                    case "left":
                        entity.solidArea.x -= entity.speed;
                        if (entity.solidArea.intersects(cObject.solidArea)){
                            if (cObject.solid == true){
                                entity.collisionOn = true;
                            }
                            if (player == true){
                                index = i;
                            }
                        }
                        break;
                    case "right":
                        entity.solidArea.x += entity.speed;
                        if (entity.solidArea.intersects(cObject.solidArea)){
                            if (cObject.solid == true){
                                entity.collisionOn = true;
                            }
                            if (player == true){
                                index = i;
                            }
                        }
                        break;

                }
                entity.solidArea.x = entity.solidAreaDefaultX;
                entity.solidArea.y = entity.solidAreaDefaultY;
                cObject.solidArea.x = cObject.solidAreaDefaultX;
                cObject.solidArea.y = cObject.solidAreaDefaultY;
            }
        }

        return index;
    }

    // NPC OR MONSTER
    public int checkEntity(Entity entity, Entity[] target){
        int index = -1;

        for (int i = 0; i < target.length; i++) {
            Entity tar = target[i];
            if (tar != null) {
                // Get entity's solid area position
                entity.solidArea.x = entity.worldX + entity.solidArea.x;
                entity.solidArea.y = entity.worldY + entity.solidArea.y;

                // Get the object's solid area position

                tar.solidArea.x = tar.worldX + tar.solidArea.x;
                tar.solidArea.y = tar.worldY + tar.solidArea.y;

                switch (entity.direction) {
                    case "up":
                        entity.solidArea.y -= entity.speed;
                        if (entity.solidArea.intersects(tar.solidArea)) {
                           entity.collisionOn = true;
                            index = i;

                        }
                        break;
                    case "down":
                        entity.solidArea.y += entity.speed;
                        if (entity.solidArea.intersects(tar.solidArea)) {
                            entity.collisionOn = true;
                            index = i;
                        }

                        break;
                    case "left":
                        entity.solidArea.x -= entity.speed;
                        if (entity.solidArea.intersects(tar.solidArea)) {
                            entity.collisionOn = true;
                            index = i;
                        }

                        break;
                    case "right":
                        entity.solidArea.x += entity.speed;
                        if (entity.solidArea.intersects(tar.solidArea)) {
                            entity.collisionOn = true;
                            index = i;
                        }
                        break;

                };

                entity.solidArea.x = entity.solidAreaDefaultX;
                entity.solidArea.y = entity.solidAreaDefaultY;
                tar.solidArea.x = tar.solidAreaDefaultX;
                tar.solidArea.y = tar.solidAreaDefaultY;
            }
        }

        return index;
    }

    public void checkPlayer(Entity entity){
        entity.solidArea.x = entity.worldX + entity.solidArea.x;
        entity.solidArea.y = entity.worldY + entity.solidArea.y;

        // Get the object's solid area position

        Entity tar = gp.player;

        tar.solidArea.x = tar.worldX + tar.solidArea.x;
        tar.solidArea.y = tar.worldY + tar.solidArea.y;

        switch (entity.direction) {
            case "up":
                entity.solidArea.y -= entity.speed;
                if (entity.solidArea.intersects(tar.solidArea)) {
                    entity.collisionOn = true;

                }
                break;
            case "down":
                entity.solidArea.y += entity.speed;
                if (entity.solidArea.intersects(tar.solidArea)) {
                    entity.collisionOn = true;
                }

                break;
            case "left":
                entity.solidArea.x -= entity.speed;
                if (entity.solidArea.intersects(tar.solidArea)) {
                    entity.collisionOn = true;
                }

                break;
            case "right":
                entity.solidArea.x += entity.speed;
                if (entity.solidArea.intersects(tar.solidArea)) {
                    entity.collisionOn = true;
                }
                break;

        };

        entity.solidArea.x = entity.solidAreaDefaultX;
        entity.solidArea.y = entity.solidAreaDefaultY;
        tar.solidArea.x = tar.solidAreaDefaultX;
        tar.solidArea.y = tar.solidAreaDefaultY;
    }

}
