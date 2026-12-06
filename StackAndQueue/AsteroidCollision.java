package StackAndQueue;

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

public class AsteroidCollision {
    List<Integer> finalAsteroids (int[]asteroids) {
        List<Integer> list = new ArrayList<>();

        if (asteroids == null || asteroids.length == 0) return list;

        int n = asteroids.length;

        for (int i=0; i<n; i++) {
            if (asteroids[i] > 0) {
                list.add(asteroids[i]);
            }
            else {
                // IF LIST IS NOT EMPTY && LAST OF LIST IS POSITIVE && LAST OF LIST IS SMALLER THAN ABS() OF CURRENT ELEMENT
                while (!list.isEmpty() && list.getLast() > 0 && list.getLast() < Math.abs(asteroids[i])) {
                    list.removeLast();
                }

                // IF LIST IS NOT EMPTY && LAST ELEMENT OF LIST IS SAME AS ABS OF CURRENT ELEMENT
                if (!list.isEmpty() && list.getLast() == Math.abs(asteroids[i])) {
                    list.removeLast();
                }
                // IF LIST IS EMPTY OR LAST ELEMENT OF LIST IS NEGATIVE
                else if (list.isEmpty() || list.getLast() < 0) {
                    list.add(asteroids[i]);
                }
            }
        }
        return list;
    }


    List<Integer> optimal (int[] asteroids) {
        List<Integer> list = new ArrayList<>();

        if (asteroids == null || asteroids.length == 0) return list;

        for (int aster: asteroids) {
            if (aster > 0) {
                list.add(aster);
            }
            else {
                while (!list.isEmpty() && list.getLast() > 0 && list.getLast() < Math.abs(aster)) {
                    list.removeLast();
                }

                if (!list.isEmpty() && list.getLast() == Math.abs(aster)) {
                    list.removeLast();
                }
                else if (list.isEmpty() || list.getLast() < 0) {
                    list.add(aster);
                }
            }
        }

        return list;
    }
}
