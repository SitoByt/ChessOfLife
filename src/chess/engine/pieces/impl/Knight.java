package chess.engine.pieces.impl;

import java.util.List;

import chess.engine.board.Board;
import chess.engine.pieces.Colour;
import chess.engine.pieces.Piece;
import chess.engine.util.MoveStream;
import chess.engine.util.Vector2D;
import chess.engine.util.history.Move;

public class Knight extends Piece {
	
	private static final Vector2D[] DIRECTIONS = Vector2D.of(2,1, 1,2, -1,2, -2,1, -1,-2, -2, -1, 1,-2, 2,-1);

	public Knight(Colour colour) {
		super(colour);
	}

	@Override
	public List<Vector2D> calculateLegalMoves(Board board, Vector2D pieceCoordinates) {
		return MoveStream.of(board, pieceCoordinates, DIRECTIONS)
				.calculateMovement()
				.getVectors();
	}

	@Override
	public int getValue() {
		return 3;
	}

	@Override
	public String getPieceNotation() {
		return "N";
	}

	@Override
	public void setTileFlags(Board board, Move move) {
		return;
	}

}
