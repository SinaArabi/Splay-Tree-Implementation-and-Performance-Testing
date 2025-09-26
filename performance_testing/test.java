import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintStream;
import java.util.Random;

public class Distribution {

    static int gaussianRandom(){
        Random random = new Random();
        int average = 50;
        int variance = 25;
        return  (int) (random.nextGaussian() * Math.sqrt(variance) + average);
    }

    static long gaussianTest(int number){
        long startTime = System.currentTimeMillis();
        if(number == 0)
            return 0;
        Bst tree = new Bst();
        int gaussRanNum = gaussianRandom();
        tree.root = tree.add(gaussRanNum);
        int[] randomNumbers = new int[number];
        randomNumbers[0] = gaussRanNum;
        for (int i = 1; i < number; i++) {
            int ranNum = gaussianRandom();
            if(!tree.find(ranNum)){
                tree.add(ranNum);
                randomNumbers[i] = ranNum;
            }
            else tree.find(ranNum);
        }
        long endTime = System.currentTimeMillis();
        return endTime - startTime;
    }

    static int uniformRandom(){
        Random random = new Random();
        return random.nextInt(100) + 1;
    }

    static long uniformTest(int number){
        long startTime = System.currentTimeMillis();
        if(number == 0)
            return 0;
        Bst tree = new Bst();

        int uniformRandomNum = uniformRandom();
        tree.root = tree.add(uniformRandomNum);
        int[] randomNumbers = new int[number];
        randomNumbers[0] = uniformRandomNum;
        for (int i = 1; i < number; i++) {
            int randomNum = uniformRandom();
            if(tree.find(randomNum)==null){
                tree.add(randomNum);
                randomNumbers[i] = randomNum;
            }

            Random random = new Random();
            int ran = random.nextInt(randomNumbers.length);
            tree.find(ran);
        }
        long endTime = System.currentTimeMillis();
        return endTime - startTime;
    }

    public static void main(String[] args) throws IOException {
        FileWriter fileWriter1 = new FileWriter("gaussian.txt",false );
        FileWriter fileWriter2 = new FileWriter("uniform.txt",false );
        for (int i = 1000; i > 0 ; i-=100) {
            int num = i*1000;
            int sumOfUniform = 0;
            int sumOfGaussian = 0;
            for (int j = 0; j < 1000; j++) {
                sumOfUniform += uniformTest(num);
                sumOfGaussian += gaussianTest(num);
            }
            int avgUniform = sumOfUniform / 1000;
            int avgGaussian = sumOfGaussian / 1000;
            System.out.println("Gaus : "  + " " + num + " " + avgGaussian + "\n");
            System.out.println("uniform : "  + " " + num + " " + avgUniform + "\n");
            fileWriter1.write(num + " " + avgGaussian + "\n");
            fileWriter2.write(num + " " + avgUniform  + "\n");
        }
        fileWriter1.close();
        fileWriter2.close();
    }
}
