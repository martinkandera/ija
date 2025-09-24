/*
 * IJA 2022/23: Úloha 2
 * Spuštění presentéru (vizualizace) implementace modelu bludiště.
 */
package ija.ija2023.homework2;

import ija.ija2023.homework2.room.ControlledRobot;
import ija.ija2023.homework2.room.Room;
import ija.ija2023.homework2.tool.EnvPresenter;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.logging.Level;
import java.util.logging.Logger;

//--- Importy z implementovaneho reseni ukolu

//---

//--- Importy z baliku dodaneho nastroje

import ija.ija2023.homework2.tool.common.Position;
import ija.ija2023.homework2.common.Robot;
import ija.ija2023.homework2.common.Environment;
/**
 * Třída spustí vizualizaci implementace modelu bludiště.
 * Prezentér je implementován třídou {@link EnvPresenter}, dále využívá prostředky definované
 * v balíku ija.ija2022.homework2.common, který je součástí dodaného nástroje.
 * @author Radek Kočí
 */
public class Main {

    public static void main(String... args) {
        Environment room = Room.create(5, 8);

        room.createObstacleAt(1, 2);
        room.createObstacleAt(1, 4);
        room.createObstacleAt(1, 5);
        room.createObstacleAt(2, 5);

        Position p1 = new Position(4,2);
        Robot r1 = ControlledRobot.create(room, p1);
        assert r1 != null;

        MyEnvPresenter presenter = new MyEnvPresenter(room);
        presenter.open();
        presenter.frame.addKeyListener(new KeyListener() {
            @Override
            public void keyTyped(KeyEvent e) {

            }

            @Override
            public void keyPressed(KeyEvent e) {
                switch (e.getKeyChar()) {
                    case 'w':
                        r1.move();
                        break;
                    case 'a':
                        r1.turn(-1);
                        break;
                    case 'd':
                        r1.turn(1);
                        break;
                    default:
                        break;
                }
            }

            @Override
            public void keyReleased(KeyEvent e) {

            }
        });
    }
}
