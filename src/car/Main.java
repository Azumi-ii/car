package car;

import java.util.Scanner;

public class Main {
	public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        Bicycle bicycle = new Bicycle("ビアンキ", "緑");
        System.out.println("【自転車の情報】");
        System.out.println("名前：" + bicycle.getName());
        System.out.println("色：" + bicycle.getColor());
        System.out.println("現在地：" + bicycle.getX());
        System.out.println("-----------------");

        bicycle.setVelocity(10); // 速度10に設定
        System.out.print("前進する時間を入力してください：");
        int inputTime = scanner.nextInt();
        bicycle.go(inputTime);
        System.out.println("現在地：" + bicycle.getX());

        System.out.println("=================");
        Car car = new Car("フェラーリ", "赤");
        car.setVelocity(50); // 速度50に設定
        car.go(2);           // 50 * 2 = 100 移動

        System.out.println("【車の情報】");
        System.out.println("名前：" + car.getName());
        System.out.println("色：" + car.getColor());
        System.out.println("現在地：" + car.getX());

        System.out.println("-----------------");
        // 2つの乗物の現在地の差を計算
        int difference = Vehicle.diff(bicycle, car);
        System.out.println("自転車と車の現在地の差：" + difference);
    }

}
