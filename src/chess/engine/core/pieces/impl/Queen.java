package chess.engine.core.pieces.impl;

import java.util.List;

import chess.engine.core.board.Board;
import chess.engine.core.pieces.Colour;
import chess.engine.core.pieces.Piece;
import chess.engine.core.util.history.Move;
import chess.engine.core.util.vector2d.MoveStream;
import chess.engine.core.util.vector2d.Vector2D;

public class Queen extends Piece {
	
	private static final Vector2D[] DIRECTIONS = Vector2D.of(
			-1, 1, 	1, 0,	1, 1,
			-1, 0,  	 	0, 1,	
			-1, -1, 0, -1, 	1, -1
		);

	public Queen(Colour colour) {
		super(colour);
	}
	
	@Override
	public List<Vector2D> calculateLegalMoves(Board board, Vector2D pieceCoordinates) {
		return MoveStream.of(board, pieceCoordinates, DIRECTIONS)
				.calculateSlidingMovement()
				.getVectors();
	}

	@Override
	public int getValue() {
		return 9;
	}

	@Override
	public String getPieceNotation() {
		return "Q";
	}

	@Override
	public void setTileFlags(Board board, Move move) {
		return;
	}

}
