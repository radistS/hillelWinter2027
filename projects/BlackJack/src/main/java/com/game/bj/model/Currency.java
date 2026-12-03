package com.game.bj.model;

public enum Currency {
    UAH(1),
    USD(46),
    EUR(50),
    POINT(1);

    private int point;

    Currency(int point) {
        this.point = point;
    }

    public int getPoint(){
        return point;
    }
}
