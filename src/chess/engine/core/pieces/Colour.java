package chess.engine.core.pieces;

import chess.engine.core.util.vector2d.Vector2D;

public enum Colour {
	WHITE(new Vector2D(1,1)), 
	BLACK(new Vector2D(1,-1));
	
	private Vector2D vector;
	
	private Colour() {this.vector = new Vector2D(0,0);}
	private Colour(Vector2D vector) {this.vector = vector;}
	
	public void setVector(Vector2D vector) {this.vector = vector;}
	public Vector2D getVector() {return vector;}
}
