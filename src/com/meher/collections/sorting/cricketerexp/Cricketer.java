package com.meher.collections.sorting.cricketerexp;

public class Cricketer {

    int cricketerJerseyNum;
    String cricketerName;
    int cricketerScore;

    public int getCricketerJerseyNum() {
        return cricketerJerseyNum;
    }

    public void setCricketerJerseyNum(int cricketerJerseyNum) {
        this.cricketerJerseyNum = cricketerJerseyNum;
    }

    public String getCricketerName() {
        return cricketerName;
    }

    public void setCricketerName(String cricketerName) {
        this.cricketerName = cricketerName;
    }

    public int getCricketerScore() {
        return cricketerScore;
    }

    public void setCricketerScore(int cricketerScore) {
        this.cricketerScore = cricketerScore;
    }

    public Cricketer(int cricketerJerseyNum, String cricketerName, int cricketerScore) {
        this.cricketerJerseyNum = cricketerJerseyNum;
        this.cricketerName = cricketerName;
        this.cricketerScore = cricketerScore;
    }

    @Override
    public String toString() {
        return "Cricketer{" +
                "cricketerJerseyNum=" + cricketerJerseyNum +
                ", cricketerName='" + cricketerName + '\'' +
                ", cricketerScore=" + cricketerScore +
                '}';
    }
}
