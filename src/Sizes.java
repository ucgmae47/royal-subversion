public class Sizes {

    static double tileSize;
    static double knightSize;
    static double wizardSize;
    static double soldierSize;
    static double letterSize;
    static double winSize;
    static double[] starSize;

    static void setSizes(double scale) {

        tileSize = 45 * scale;
        knightSize = 35 * scale;
        wizardSize = 45 * scale;
        soldierSize = 30 * scale;
        letterSize = 35 * scale;
        winSize = 80 * scale;

        starSize = new double[20];
        double s = 0.4;
        starSize[0] = 50 * s * scale;
        starSize[1] = 5 * s * scale;
        starSize[2] = 61 * s * scale;
        starSize[3] = 35 * s * scale;
        starSize[4] = 98 * s * scale;
        starSize[5] = 35 * s * scale;
        starSize[6] = 68 * s * scale;
        starSize[7] = 57 * s * scale;
        starSize[8] = 79 * s * scale;
        starSize[9] = 91 * s * scale;
        starSize[10] = 50 * s * scale;
        starSize[11] = 70 * s * scale;
        starSize[12] = 21 * s * scale;
        starSize[13] = 91 * s * scale;
        starSize[14] = 32 * s * scale;
        starSize[15] = 57 * s * scale;
        starSize[16] = 2 * s * scale;
        starSize[17] = 35 * s * scale;
        starSize[18] = 39 * s * scale;
        starSize[19] = 35 * s * scale;

    }

}
