import org.junit.Assert;
import org.junit.Test;

public class MainTest {

    Main main = new Main();


    //2 ТЕСТИ ДЛЯ КАЛЬКУЛЯТОРА

    @Test
    public void testSum() {
        int result = main.sum(5, 3);
        Assert.assertEquals(8, result);
    }

    @Test
    public void testDiv() {
        int result = main.div(10, 2);
        Assert.assertEquals(5, result);
    }

    //ТЕСТИ ДЛЯ МЕТОДА З МАТРИЦЯМИ


    //МНОЖЕННЯ МАТРИЦЬ 2x2 НА 2x2
    @Test
    public void testMultiply2x2() {
        int[][] a = {{1, 2}, {3, 4}};
        int[][] b = {{5, 6}, {7, 8}};
        int[][] expected = {{19, 22}, {43, 50}};

        int[][] result = main.multiplyMatrices(a, b);

        Assert.assertArrayEquals(expected, result);
    }

    //Множення матриць 2x3 на 3x2
    @Test
    public void testMultiply2x3And3x2() {
        int[][] a = {{1, 2, 3}, {4, 5, 6}};
        int[][] b = {{7, 8}, {9, 10}, {11, 12}};
        int[][] expected = {{58, 64}, {139, 154}};

        int[][] result = main.multiplyMatrices(a, b);

        Assert.assertArrayEquals(expected, result);
    }

    //Множення матриць на одиничну
    @Test
    public void testMultiplyWithIdentityMatrix() {
        int[][] a = {{5, 6, 7}, {8, 9, 10}};
        int[][] identity = {{1, 0, 0}, {0, 1, 0}, {0, 0, 1}};
        int[][] expected = {{5, 6, 7}, {8, 9, 10}};

        int[][] result = main.multiplyMatrices(a, identity);

        Assert.assertArrayEquals(expected, result);
    }

    //Множення матриць з отрицательными числами
    @Test
    public void testMultiplyWithNegativeNumbers() {
        int[][] a = {{-1, 2}, {3, -4}};
        int[][] b = {{-5, 6}, {7, -8}};
        int[][] expected = {{(-1)*(-5) + 2*7, (-1)*6 + 2*(-8)},
                {3*(-5) + (-4)*7, 3*6 + (-4)*(-8)}};
        // Рассчитываем: {{5+14=19, -6-16=-22}, {-15-28=-43, 18+32=50}}
        int[][] expectedManual = {{19, -22}, {-43, 50}};

        int[][] result = main.multiplyMatrices(a, b);

        Assert.assertArrayEquals(expectedManual, result);
    }
}