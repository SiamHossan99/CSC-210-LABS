package com.example.arcadegame;

import java.util.Random;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * The two pieces of ArcadeGame that need no window: the square-overlap test
 * behind every collision in the game, and the conversion of a random.org
 * reply into a carrot position.  When step 15 moves these helpers into
 * their own classes (Ecosystem, or a spawner class), move these tests with
 * them.  Nothing here constructs the game itself — that would start the
 * timer and the network thread.
 */
class ArcadeGameTest {

    // ── collides: the rule behind "wolf eats rabbit" and "rabbit eats carrot" ──

    @Test void overlappingSquaresCollideEitherWayRound() {
        // wolf at (100,100) size 30; a rabbit at (120,110) size 20 overlaps its lower-right
        assertTrue(ArcadeGame.collides(100, 100, 30, 120, 110, 20));
        assertTrue(ArcadeGame.collides(120, 110, 20, 100, 100, 30));
    }

    @Test void aSmallSquareInsideABigOneCollides() {
        assertTrue(ArcadeGame.collides(0, 0, 30, 10, 10, 10));
    }

    @Test void squaresThatOnlyTouchAlongAnEdgeDoNotCollide() {
        // the rabbit starts exactly where the wolf ends: no positive overlap
        assertFalse(ArcadeGame.collides(0, 0, 30, 30, 0, 20), "touching on the right");
        assertFalse(ArcadeGame.collides(0, 0, 30, 0, 30, 20), "touching below");
    }

    @Test void farApartSquaresDoNotCollide() {
        assertFalse(ArcadeGame.collides(0, 0, 30, 400, 300, 20));
    }

    // ── spawnPosition: random.org's "xx xx xx xx" line → a carrot inside the field ──

    @Test void fourZeroBytesSpawnInTheTopLeftCorner() {
        assertArrayEquals(new int[] {0, 0}, ArcadeGame.spawnPosition("00 00 00 00", 800, 600));
    }

    @Test void firstTwoBytesAreXAndLastTwoAreY() {
        // 0x0321 = 801 wraps to 801 % 790 = 11; 0x012c = 300 stays 300
        assertArrayEquals(new int[] {11, 300}, ArcadeGame.spawnPosition("03 21 01 2c", 800, 600));
    }

    @Test void whitespaceInTheReplyIsIgnored() {
        int[] expected = ArcadeGame.spawnPosition("0321012c", 800, 600);
        assertArrayEquals(expected, ArcadeGame.spawnPosition("03 21 01 2c", 800, 600));
        assertArrayEquals(expected, ArcadeGame.spawnPosition("  03\t21   01 2c  ", 800, 600));
    }

    @Test void theLargestReplyStillLeavesRoomForTheCarrot() {
        int[] p = ArcadeGame.spawnPosition("ff ff ff ff", 800, 600);
        assertArrayEquals(new int[] {65535 % 790, 65535 % 590}, p);   // {755, 45}
        assertTrue(p[0] + 10 <= 800 && p[1] + 10 <= 600, "the 10 px carrot fits");
    }

    @Test void everyPossibleReplyLandsInsideTheField() {
        Random rng = new Random(7);
        for (int i = 0; i < 1000; i++) {
            String line = String.format("%02x %02x %02x %02x",
                    rng.nextInt(256), rng.nextInt(256), rng.nextInt(256), rng.nextInt(256));
            int[] p = ArcadeGame.spawnPosition(line, 800, 600);
            assertTrue(p[0] >= 0 && p[0] < 800 - 10, line);
            assertTrue(p[1] >= 0 && p[1] < 600 - 10, line);
        }
    }

    @Test void aBadReplyThrowsSoTheSpawnerFallsBackToLocalRandom() {
        // the spawner's catch (Exception e) turns each of these into a java.util.Random position
        assertThrows(NullPointerException.class,      () -> ArcadeGame.spawnPosition(null, 800, 600));
        assertThrows(NumberFormatException.class,     () -> ArcadeGame.spawnPosition("zz zz zz zz", 800, 600));
        assertThrows(IndexOutOfBoundsException.class, () -> ArcadeGame.spawnPosition("ff", 800, 600));
    }
}
