import java.awt.*;

public class Main {
    public static void main (String[] args) {

        System.out.println("June is the peak month for flower blooming");

// Declare flower object //
        Turtle flower = new Turtle();
        flower.down();
// Increase the speed of drawing
        flower.speed(10);

        // The total leaf and angle of the flower
        int numPetals = 8;
        double anglePerPetal = 360.0 / numPetals;
        double minX = 0, maxX = 0, minY = 0, maxY = 0;

        // To track the position of the flower object
        minX = flower.getX();
        minY = flower.getY();
        maxX = flower.getX();
        maxY = flower.getY();

        //-------------------- Drawing flower layer 1 --------------------------------//
        flower.penColor("DarkMagenta");
        for (int p = 0; p < numPetals; p++) {
            int steps = 18;
            int stepDistance = 5;
            int stepAngle = 10;

            for (int i = 0; i < steps; i++) {
                flower.forward(stepDistance);
                flower.right(stepAngle);
            }
            for (int i = 0; i < steps; i++) {
                flower.forward(stepDistance);
                flower.left(stepAngle);
            }

            flower.right(anglePerPetal); // rotate to start the next petal
        }


        //-------------------- Drawing flower layer 2 --------------------------------//
        minX = flower.getX(); // collect the min value of position x and y
        minY = flower.getY();
        flower.penColor("MediumPurple3");
        for (int p = 0; p < numPetals; p++) {
            int steps = 18;
            int stepDistance = 3;
            int stepAngle = 10;

            for (int i = 0; i < steps; i++) {
                flower.forward(stepDistance);
                flower.right(stepAngle);
            }
            for (int i = 0; i < steps; i++) {
                flower.forward(stepDistance);
                flower.left(stepAngle);
            }

                flower.right(anglePerPetal);
                if(p == 3)
                {
                    maxX = flower.getX(); // collect the max value of position x and y
                    maxY = flower.getY();
                }
            }

        double centerX = (minX + maxX) / 2; // collect the middle value of x and y
        double centerY = (minY + maxY) / 2;

        flower.up();
        flower.setPosition(centerX, centerY); // to move draw the new flower layer in the center position of the old one.



        //-------------------- Drawing flower layer 3 --------------------------------//
        flower.down();
        flower.penColor("MediumPurple3");
        for (int p = 0; p < numPetals; p++) {
            int steps = 18;
            int stepDistance = 4;
            int stepAngle = 10;

            for (int i = 0; i < steps; i++) {
                flower.forward(stepDistance);
                flower.right(stepAngle);
            }
            for (int i = 0; i < steps; i++) {
                flower.forward(stepDistance);
                flower.left(stepAngle);
            }

            flower.right(anglePerPetal); // rotate to start the next petal

        }


        //-------------------- Drawing flower layer 4 --------------------------------//
        minX = flower.getX();
        minY = flower.getY();

        flower.penColor("VioletRed4");
        for (int p = 0; p < numPetals; p++) {
            int steps = 18;
            int stepDistance = 2;
            int stepAngle = 10;

            for (int i = 0; i < steps; i++) {
                flower.forward(stepDistance);
                flower.right(stepAngle);
            }
            for (int i = 0; i < steps; i++) {
                flower.forward(stepDistance);
                flower.left(stepAngle);
            }
            if(p == 3){
                maxX = flower.getX();
                maxY = flower.getY();
            }
            flower.right(anglePerPetal); // rotate to start the next petal
        }
        centerX = (minX + maxX) / 2; // collect the middle value of x and y
        centerY = (minY + maxY) / 2;

        flower.up();
        flower.setPosition(centerX, centerY); // to move draw the new flower layer in the center position of the old one.


        //-------------------- Drawing flower layer 5 --------------------------------//
        flower.down();
        flower.penColor("DarkMagenta");
        for (int p = 0; p < numPetals; p++) {
            int steps = 18;
            int stepDistance = 2;
            int stepAngle = 10;

            for (int i = 0; i < steps; i++) {
                flower.forward(stepDistance);
                flower.right(stepAngle);
            }
            for (int i = 0; i < steps; i++) {
                flower.forward(stepDistance);
                flower.left(stepAngle);
            }

            flower.right(anglePerPetal); // rotate to start the next petal
        }

        //-------------------- Drawing flower layer 6 (last layer) --------------------------------//
        flower.dot("DarkMagenta", 25);
        flower.penColor("MediumPurple3");
        for (int p = 0; p < numPetals; p++) {
            int steps = 18;
            int stepDistance = 1;
            int stepAngle = 10;

            for (int i = 0; i < steps; i++) {
                flower.forward(stepDistance);
                flower.right(stepAngle);
            }
            for (int i = 0; i < steps; i++) {
                flower.forward(stepDistance);
                flower.left(stepAngle);
            }

            flower.right(anglePerPetal); // rotate to start the next petal
        }
    }
}

