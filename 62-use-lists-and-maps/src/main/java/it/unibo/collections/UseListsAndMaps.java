package it.unibo.collections;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.HashMap;
import java.util.Random;
import java.util.concurrent.TimeUnit;


/**
 * Example class using {@link List} and {@link Map}.
 *
 */
public final class UseListsAndMaps {

    private static final int ELEMS = 100_000;
    private static final int READS = 1_000;


    private UseListsAndMaps() {
    }

    /**
     * Program entry point.
     */
    public static void main() {

        Random rnd = new Random();
        /*
         * 1) Create a new ArrayList<Integer>, and populate it with the numbers
         * from 1000 (included) to 2000 (excluded).
         */
        List<Integer> list = new ArrayList<>();
        for (int i = 1000; i < 2000; i++) {
            list.add(i);
        }
        /*
         * 2) Create a new LinkedList<Integer> and, in a single line of code
         * without using any looping construct (for, while), populate it with
         * the same contents of the list of point 1.
         */
        List<Integer> list2 = new LinkedList<>();
        list2.addAll(list);
        /*
         * 3) Using "set" and "get" and "size" methods, swap the first and last
         * element of the first list. You can not use any "magic number".
         * (Suggestion: use a temporary variable)
         */
        int temp = list.get(0);
        list.set(0, list.get(list.size() - 1));
        list.set(list.size() - 1, temp);
        /*
         * 4) Using a single for-each, print the contents of the arraylist.
         */
        for(int n : list) {
            IO.print(n + " ");
        }
        IO.println();
        /*
         * 5) Measure the performance of inserting new elements in the head of
         * the collection: measure the time required to add 100.000 elements as
         * first element of the collection for both ArrayList and LinkedList,
         * using the previous lists. In order to measure times, use as example
         * TestPerformance.java.
         */
        long time = System.nanoTime();
        for(int i = 0; i < ELEMS; i++) {
            list.add(0, rnd.nextInt(0, ELEMS));
        }
        time = System.nanoTime() - time;
        IO.println(TimeUnit.NANOSECONDS.toMillis(time) + "ms");

        long time2 = System.nanoTime();
        for(int i = 0; i < ELEMS; i++) {
            list2.add(0, rnd.nextInt(0, ELEMS));
        }
        time2 = System.nanoTime() - time2;
        IO.println(TimeUnit.NANOSECONDS.toMillis(time2) + "ms");
        /*
         * 6) Measure the performance of reading 1000 times an element whose
         * position is in the middle of the collection for both ArrayList and
         * LinkedList, using the collections of point 5. In order to measure
         * times, use as example TestPerformance.java.
         */
        int half = list.size()/2;
        long time3 = System.nanoTime();
        for(int i = 0; i < READS; i++) {
            list.get(half);
        }
        time3 = System.nanoTime() - time3;
        IO.println(TimeUnit.NANOSECONDS.toMillis(time3) + "ms");

        int half2 = list2.size()/2;
        long time4 = System.nanoTime();
        for(int i = 0; i < READS; i++) {
            list2.get(half2);
        }
        time4 = System.nanoTime() - time4;
        IO.println(TimeUnit.NANOSECONDS.toMillis(time4) + "ms");
        /*
         * 7) Build a new Map that associates to each continent's name its
         * population:
         *
         * Africa -> 1,110,635,000
         *
         * Americas -> 972,005,000
         *
         * Antarctica -> 0
         *
         * Asia -> 4,298,723,000
         *
         * Europe -> 742,452,000
         *
         * Oceania -> 38,304,000
         */
        Map<String, Long> world = new HashMap<>();
        world.put("Africa", 1_110_635_000L);
        world.put("Americas", 972_005_000L);
        world.put("Antarctica", 0L);
        world.put("Asia", 4_298_723_000L);
        world.put("Europe", 742_452_000L);
        world.put("Oceania", 38_304_000L);
        /*
         * 8) Compute the population of the world
         */
        long worldPopulation = 0;
        for(long l : world.values()) {
            worldPopulation += l;
        }

        IO.println("World population: " + worldPopulation);
    }
}
