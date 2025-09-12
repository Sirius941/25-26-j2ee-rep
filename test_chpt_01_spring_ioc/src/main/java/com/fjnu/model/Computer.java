package com.fjnu.model;

import java.io.Serializable;
import java.util.List;

/**
 * @desc:
 * @author: Ping
 * @date: 2025/9/11 22:07
 */

public class Computer implements Serializable {
    private CPU cpu ;
    private Screen screen ;

    private List<Disc> discs ;

    public Computer() {

    }
    public Computer(CPU cpu, Screen screen) {
        this.cpu = cpu;
        this.screen = screen;
    }
    public Computer(CPU cpu, Screen screen, List<Disc> discs) {
        this.cpu = cpu;
        this.screen = screen;
        this.discs = discs;
    }

    public static Computer getInstance(CPU cpu, Screen screen) {
        return new Computer(cpu, screen);
    }
    /**
     * setters, getters, toString
     */
    public CPU getCpu() {
        return cpu;
    }
    public void setCpu(CPU cpu) {
        this.cpu = cpu;
    }
    public Screen getScreen() {
        return screen;
    }
    public void setScreen(Screen screen) {
        this.screen = screen;
    }

    public void assemble() {

    }
    @Override
    public String toString() {
        return "Computer{" +
                "cpu=" + cpu +
                ", screen=" + screen +
                ", discs=" + discs +
                '}';
    }

}
