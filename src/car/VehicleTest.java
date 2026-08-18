package car;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class VehicleTest {

    private Bicycle bicycle;
    private Car car;

    @BeforeEach
    void setUp() {
        // 各テスト実行前に初期化
        bicycle = new Bicycle("ビアンキ", "緑");
        car = new Car("フェラーリ", "赤");
    }

    @Test
    @DisplayName("初期値の検証：xとvelocityが0であること")
    void testInitialValues() {
        assertEquals(0, bicycle.getX(), "初期位置xは0であるべきです");
        assertEquals(0, bicycle.getVelocity(), "初期速度velocityは0であるべきです");
    }

    @Test
    @DisplayName("goメソッドのテスト：速度×時間でxが増加すること")
    void testGo() {
        bicycle.setVelocity(15);
        bicycle.go(3); // 15 * 3 = 45 前進

        assertEquals(45, bicycle.getX(), "速度15で3時間前進した場合、xは45になるべきです");
    }

    @Test
    @DisplayName("backメソッドのテスト：速度×時間でxが減少すること")
    void testBack() {
        car.setVelocity(20);
        car.back(2); // 20 * 2 = 40 後退

        assertEquals(-40, car.getX(), "速度20で2時間後退した場合、xは-40になるべきです");
    }

    @Test
    @DisplayName("diffメソッドのテスト：二つのVehicleのxの差が正しく計算されること")
    void testDiff() {
        bicycle.setVelocity(10);
        bicycle.go(5); // x = 50

        car.setVelocity(30);
        car.go(1); // x = 30

        int result = Vehicle.diff(bicycle, car); // |50 - 30| = 20
        assertEquals(20, result, "x=50とx=30の差は20であるべきです");
    }

    @Test
    @DisplayName("diffメソッドのテスト：位置関係が逆でも正の差が返ること")
    void testDiffReverse() {
        bicycle.setVelocity(10);
        bicycle.go(2); // x = 20

        car.setVelocity(50);
        car.go(2); // x = 100

        int result = Vehicle.diff(bicycle, car); // |20 - 100| = 80
        assertEquals(80, result, "差は常に絶対値（正の値）で算出されるべきです");
    }
}