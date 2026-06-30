package chess.engine.core.board;

import java.util.List;

import chess.engine.core.pieces.Colour;
import chess.engine.core.pieces.Piece;
import chess.engine.core.util.vector2d.Vector2D;

public class Board {
	private final String name;
	private final int height;
	private final int width;
	
	private final Piece[][] board;
	private final TileData[][] tileDataMatrix;
	
	private int[][] controllMatrix;
	
	// construct Board
	
	private Board(String name, int height, int width) {
		this.name = name;
		this.height = height;
		this.width = width;
		this.board = new Piece[width][height];
		this.controllMatrix = new int[width][height];
		
		this.tileDataMatrix = new TileData[width][height];
		populateTileDataMatrix(height, width);
	}
	
	public static Board newDefaultBoard() {
		return newCustomBoard("default", 8, 8);
	}

	public static Board newCustomBoard(int height, int width) {
		return newCustomBoard(height + "x" + width + "-board", height, width);
	}
	
	public static Board newCustomBoard(String name, int height, int width) {
		return new Board(name, height, width);
	}
	
	// Pieces & TileData
	
	public Piece getPiece(Vector2D vector) {
		return board[vector.x()][vector.y()];
	}
	
	// Do not call this for the game-flow (!) it will ignore setting/resetting flags.
	public void setPiece(Piece piece, Vector2D vector) {
		this.board[vector.x()][vector.y()] = piece;
	}
	
	// Will place a new Piece on the Tile
	public void placePiece(Piece piece, Vector2D vector) {
		var data = getTileData(vector);
		data.setFirstMoveFlag(true);
		setPiece(piece, vector);
	}
	
	// Will move a Piece from one Tile to another
	public void movePiece(Vector2D from, Vector2D to) {
		var data = getTileData(from);
		data.setFirstMoveFlag(false);
		// TODO: Coming soon - putting captured pieces on a "Bank".
		setPiece(getPiece(from), to);
		setPiece(null, from);
	}
	
	public void updateControll() {
		int[][] matrix = new int[width][height];
		int x = 0;
		for(Piece[] pieces : board) {
			int y = 0;
			for(Piece piece : pieces) {
				if(piece == null) {continue;}
				List<Vector2D> moves = (piece.calculateLegalMoves(this, new Vector2D(x, y)));
				int weight = piece.getColour() == Colour.WHITE ? 1 : -1;
				for(Vector2D v : moves) {
					matrix[v.x()][v.y()] += weight;
				}
				y++;
			}
			x++;
		}
		this.controllMatrix = matrix;
	}
	
	public int getControll(Vector2D vector) {
		return controllMatrix[vector.x()][vector.y()];
	}
	
	public boolean isInBound(Vector2D vector) {
		int x = vector.x();
		int y = vector.y();
		return (x < width && x >= 0 && y < height && y >= 0);
	}
		

	// simple getters
	
	public TileData getTileData(Vector2D vector) {
		return tileDataMatrix[vector.x()][vector.y()];
	}
	
	public String getName() {
		return name;
	}

	public int getHeight() {
		return height;
	}

	public int getWidth() {
		return width;
	}	
	
	// simple setters
	private void populateTileDataMatrix(int height, int width) {
		for(int w = 0; w < width; w++) {
			for(int h = 0; h < height; h++) {
				tileDataMatrix[w][h] = new TileData();
			}
		}
	}
	
}
