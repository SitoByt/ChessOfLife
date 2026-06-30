package chess.engine.core.util.vector2d;

public record Vector2D(int x, int y) {

	public static Vector2D[] of(int... coordinates) {
		Vector2D[] vectors = new Vector2D[coordinates.length/2];
		for(int i = 0; i < vectors.length; i++) {
			vectors[i] = new Vector2D(coordinates[i*2], coordinates[i*2 + 1]);
		}
		return vectors;
	}
	
	public Vector2D add(Vector2D vector) {
		return new Vector2D(this.x() + vector.x(), this.y() + vector.y());
	}
	
	public Vector2D mult(Vector2D transposedVector) {
		return new Vector2D(this.x() * transposedVector.x(), this.y() * transposedVector.y());
	}
	
	public Vector2D mult(int m) {
		return new Vector2D(this.x() * m, this.y() * m);
	}
	
}
