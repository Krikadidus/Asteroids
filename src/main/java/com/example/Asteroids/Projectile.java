
package com.example.Asteroids;

import javafx.scene.shape.Polygon;


public class Projectile extends Character {

    public Projectile(int x, int y) {
        super(x, y, new Polygon(2, -2, 2, 2, -2, 2, -2, -2));
    }

}
