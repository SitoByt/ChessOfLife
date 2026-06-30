package chess.engine.core.util.vector2d;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

import chess.engine.core.board.Board;
import chess.engine.core.pieces.Piece;

public class MoveStream {
	private final Board board;
	private final Vector2D start;
	private final List<Vector2D> vectors;
	private final Piece piece;
	
	public MoveStream(Board board, Vector2D start, List<Vector2D> vectors, Piece piece) {
		this.board = board;
		this.start = start;
		this.vectors = vectors;
		this.piece = piece;
	}
	
	public MoveStream(Board board, Vector2D start, List<Vector2D> vectors) {
		this.board = board;
		this.start = start;
		this.vectors = vectors;
		this.piece = board.getPiece(start);
	}
	
	public static MoveStream of(Board board, Vector2D start, List<Vector2D> vectors, Piece piece) {
		return new MoveStream(board, start, vectors, piece);
	}
	
	public static MoveStream of(Board board, Vector2D start, List<Vector2D> vectors) {
		return new MoveStream(board, start, vectors);
	}
	
	public static MoveStream of(Board board, Vector2D start, Vector2D[] vectors) {
		return new MoveStream(board, start, new ArrayList<>(Arrays.asList(vectors)));
	}
	
	

	
	public List<Vector2D> getVectors() {
		return vectors;
	};
	
	// Calculates if the movements of each vector is possible
	public MoveStream calculateMovement() {
		List<Vector2D> moves = new ArrayList<>();
		for(Vector2D dir : vectors) {
			Vector2D cur = dir.add(start);
			if(board.isInBound(cur)) {
				Piece pieceOnTile = board.getPiece(cur);
				if(pieceOnTile == null || pieceOnTile.getColour() != piece.getColour()) {
					moves.add(cur);
				}
			}
		}		
		return new MoveStream(board, start, moves, piece);
	}
	
	// Calculates all possible movements for a the direction of the vector
	public MoveStream calculateSlidingMovement() {
		List<Vector2D> moves = new ArrayList<>();
		for(Vector2D dir : vectors) {
			Vector2D cur = dir.add(start);
			while(board.isInBound(cur)){
				Piece pieceOnTile = board.getPiece(cur);
				if(pieceOnTile == null) {
					moves.add(cur);
				} else if(pieceOnTile.getColour() != piece.getColour()) {
					moves.add(cur);
				} else {
					break;
				}
				cur = cur.add(dir);
			}
		}		
		return new MoveStream(board, start, moves, piece);
	}
	
	// add the first moves if it's the first move of the piece.
	public MoveStream calculateFirstMovement(List<Vector2D> vectors, boolean isFirstMove) {
		List<Vector2D> moves = this.vectors;
		if(isFirstMove) {
			for(Vector2D v : vectors) {
				Vector2D target = v.add(start);
				if (board.isInBound(target)) {
					moves.add(target);
				}
			}
		}
		return new MoveStream(board, start, moves, piece);
	}
	
	// checks for each move if they would taget an enemy, and adds it.
	public MoveStream calculateFightMoves(List<Vector2D> vectors) {
		List<Vector2D> moves = this.vectors;
		for(Vector2D v : vectors) {
			Vector2D target = v.add(start);
			if (board.isInBound(target)) {
				Piece targetPiece = board.getPiece(target);
				if(targetPiece != null && targetPiece.getColour() != piece.getColour()) {
					moves.add(target);
				}
			}
		}
		return new MoveStream(board, start, moves, piece);
	}
	
	// multiply the direction of the piece by the provided Vector2D -> used to reverse the direction
	public MoveStream multDirection(Vector2D direction) {
		List<Vector2D> multiplied = this.vectors.stream()
				.map(v -> v.mult(direction))
				.collect(Collectors.toList());
		return new MoveStream(board, start, multiplied, piece);
	}
	
	// TODO: Add a function that rotates the vectors around the clock. 
	// for now we will use the "multDirection" to mirror Pawns.
	// for this we require a helper in Vector2D and we just shift it x times
	

}
