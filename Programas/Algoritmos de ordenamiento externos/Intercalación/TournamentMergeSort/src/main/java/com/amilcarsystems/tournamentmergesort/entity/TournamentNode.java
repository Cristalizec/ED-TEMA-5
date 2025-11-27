package com.amilcarsystems.tournamentmergesort.entity;

public class TournamentNode {
    public int value;
    public int fileIndex;
    public TournamentNode left;
    public TournamentNode right;

    public TournamentNode(int value, int fileIndex) {
        this.value = value;
        this.fileIndex = fileIndex;
    }

}
