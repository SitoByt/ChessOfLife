package chess.engine.pieces.impl;

import java.util.List;

import chess.engine.board.Board;
import chess.engine.pieces.Colour;
import chess.engine.pieces.Piece;
import chess.engine.util.MoveStream;
import chess.engine.util.Vector2D;
import chess.engine.util.history.Move;

public class Bishop extends Piece {
	
	private static final Vector2D[] DIRECTIONS = Vector2D.of(
			-1, 1, 	1, 1,	-1, -1,  1, -1
		);

	public Bishop(Colour colour) {
		super(colour);
	}
	
	@Override
	public List<Vector2D> calculateLegalMoves(Board board, Vector2D pieceCoordinates) {
		return MoveStream.of(board, pieceCoordinates, DIRECTIONS)
				.calculateSlidingMovement()
				.getVectors();
	}

	
	// Piece Values

	@Override
	public int getValue() {
		return 3;
	}

	@Override
	public String getPieceNotation() {
		return "B";
	}

	@Override
	public void setTileFlags(Board board, Move move) {
		return;
	}


}
