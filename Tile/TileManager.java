package Tile;

import Main.GamePanel;
import java.awt.Graphics2D;
import java.awt.Image;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import javax.imageio.ImageIO;

public class TileManager {
    GamePanel gp;
    public Tile[] tile;
    public int mapTileNum[][];
    
    public TileManager(GamePanel gp) {
        this.gp = gp;
        
        tile = new Tile[10];
        mapTileNum = new int[gp.maxWorldCol][gp.maxWorldRow];
        
        getTileImage();
        loadMap("/res/maps/world01.txt");
    }
    
    public void getTileImage() {
        
        try {
            
            //Grama
            tile[0] = new Tile();
            tile[0].image = ImageIO.read(getClass().getResourceAsStream("/res/tiles/grass.png"));
            
            //Parede de pedra
            tile[1] = new Tile();
            tile[1].image = ImageIO.read(getClass().getResourceAsStream("/res/tiles/wall.png"));
            tile[1].collision = true;
            
            //Awa :3
            tile[2] = new Tile();
            tile[2].image = ImageIO.read(getClass().getResourceAsStream("/res/tiles/water.png"));
            tile[2].collision = true;
            
            //Terra
            tile[3] = new Tile();
            tile[3].image = ImageIO.read(getClass().getResourceAsStream("/res/tiles/dirt.png"));
            
            //Areia
            tile[4] = new Tile();
            tile[4].image = ImageIO.read(getClass().getResourceAsStream("/res/tiles/sand.png/"));
            
            //Arvore - Basica
            tile[5] = new Tile();
            tile[5].image = ImageIO.read(getClass().getResourceAsStream("/res/tiles/tree.png"));
            tile[5].collision = true;
            
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
    //Lembrete de comentar esse processo aqui! Super importante!!!!
    public void loadMap(String mapPath) {
        
        try {
            InputStream is = getClass().getResourceAsStream(mapPath);
            BufferedReader br = new BufferedReader(new InputStreamReader(is));
            
            int col = 0, row = 0;
            
            while (col < gp.maxWorldCol && row < gp.maxWorldRow) {
                
                String line = br.readLine();
                
                while (col < gp.maxWorldCol) {
                    
                    String numbers[] = line.split(" ");
                    
                    int num = Integer.parseInt(numbers[col]);
                    
                    mapTileNum[col][row] = num;
                    col++;
                }
                
                if (col == gp.maxWorldCol) {
                    col = 0;
                    row++;
                    
                }
            }
            //Aqui eu finalizo o leitor, porque ele CONSOME RECURSOS!!!
            br.close();
            
        } catch (Exception e) {
            e.printStackTrace();
        }
        
    }
    
    public void draw(Graphics2D g2){
        
        /* PRIMEIROS TILES DESENHADOS!!!
        g2.drawImage(tile[0].image, 0, 0, gp.tileSize, gp.tileSize, null);
        g2.drawImage(tile[1].image, 48, 0, gp.tileSize, gp.tileSize, null);
        g2.drawImage(tile[2].image, 96, 0, gp.tileSize, gp.tileSize, null);
        */
        
        int worldCol = 0, worldRow = 0;
        
        while (worldCol < gp.maxWorldCol && worldRow < gp.maxWorldRow) {
            
            int tileNum = mapTileNum[worldCol][worldRow];
            
            int worldX = worldCol * gp.tileSize;
            int worldY = worldRow * gp.tileSize;
            int screenX = worldX - gp.player.worldX + gp.player.screenX;
            int screenY = worldY - gp.player.worldY + gp.player.screenY;
            
            //Outra coisa intrigante sobre nosso sistema de renderização de mapas!
            /*
                Nosso sistema tem uma condicional com trocentos casos diferentes e como isso funciona??
            Enfim, aqui nós criamos uma espécie de "caixa" ao longo da tela, e ao redor do player.
            Como já temos as coordenadas do player na TELA na var - screenX, screenY - nós podemos pegar um retangulo
            usando as coordenadas do player no mundo - worldX, worldY - para criarmos uma "zona-segura" para que
            somente tiles vísiveis sejam desenhados pela maquina. 
            "Ah! Mas quando um jogo desses vai travar? É tão basiquinho!"
            Imagine a situação, ao invés do nosso mundo ter em tamanho 50x25, ele poderia ter 250x600
            isso são no total 150.000 TILES SIMULTANEAMENTE DESENHADOS, A CADA, FRAME... SIM, A CADA ATUALIZAÇÃO DO JOGO
            OU SEJA, é uma ótima forma de otimizar o desempenho do nosso joguinho, e fazer com que ele tenha mais cara
            de um projeto _"bem feito"_, se é que me entende.
            */
            if (worldX + gp.tileSize > gp.player.worldX - gp.player.screenX && worldX - gp.tileSize < gp.player.worldX + gp.player.screenX 
                    && worldY + gp.tileSize > gp.player.worldY - gp.player.screenY && worldY - gp.tileSize < gp.player.worldY + gp.player.screenY) {
                
                g2.drawImage(tile[tileNum].image, screenX, screenY  , gp.tileSize, gp.tileSize, null);
            }
            worldCol++;
            
            if (worldCol == gp.maxWorldCol) {
                worldCol = 0;
                worldRow++;
            }
        }
    }
}
