package car;

public class Vehicle {
	private String name;
	private String color;
	private int distance; // 累計走行距離
	private int x; // 現在地 (初期値 0)
	private int velocity; // 速度 (初期値 0)

	public Vehicle(String name, String color) {
		this.name = name;
		this.color = color;
		this.distance = 0;
		this.x = 0;
		this.velocity = 0;
	}

	// ゲッター・セッター
	public String getName() {
		return this.name;
	}

	public String getColor() {
		return this.color;
	}

	public int getDistance() {
		return this.distance;
	}

	public int getX() {
		return this.x;
	}

	public int getVelocity() {
		return this.velocity;
	}

	public void setVelocity(int velocity) {
		this.velocity = velocity;
	}

	// 前進メソッド: velocity * time 分、x を増やし、累計走行距離も加算
	public void go(int time) {
		int moved = this.velocity * time;
		this.x += moved;
		this.distance += Math.abs(moved); // 距離は絶対値で加算
	}

	// 後退メソッド: velocity * time 分、x を減少させ、累計走行距離は加算
	public void back(int time) {
		int moved = this.velocity * time;
		this.x -= moved;
		this.distance += Math.abs(moved);
	}

	// 2つの Vehicle の現在地 (x) の差の絶対値を計算する static メソッド
	public static int diff(Vehicle v1, Vehicle v2) {
		return Math.abs(v1.getX() - v2.getX());
	}

}
