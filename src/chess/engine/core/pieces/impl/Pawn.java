package chess.engine.core.pieces.impl;

import java.util.ArrayList;
import java.util.List;

import chess.engine.core.board.Board;
import chess.engine.core.pieces.Colour;
import chess.engine.core.pieces.FightMovePiece;
import chess.engine.core.pieces.FirstMovePiece;
import chess.engine.core.pieces.Piece;
import chess.engine.core.util.history.Move;
import chess.engine.core.util.vector2d.MoveStream;
import chess.engine.core.util.vector2d.Vector2D;

public class Pawn extends Piece implements FirstMovePiece, FightMovePiece {
	
	private static final Vector2D[] DIRECTIONS = { new Vector2D(0,1)};

	public Pawn(Colour colour) {
		super(colour);
	}

	@Override
	public List<Vector2D> calculateLegalMoves(Board board, Vector2D pieceCoordinates) {
		return MoveStream.of(board, pieceCoordinates, DIRECTIONS)
				.calculateFirstMovement(getFirstMoveVectors(board, pieceCoordinates), board.getTileData(pieceCoordinates).isFirstMoveFlag())
				.calculateFightMoves(getFightMoveVectors())
				.multDirection(this.colour.getVector())
				.getVectors();
	}	
	
	// Piece Values
	@Override
	public int getValue() {
		return 1;
	}

	@Override
	public String getPieceNotation() {
		return "P";
	}

	@Override
	public List<Vector2D> getFirstMoveVectors(Board board, Vector2D position) {
		List<Vector2D> moves = new ArrayList<Vector2D>();
		var dir = new Vector2D(0,1);
		if(board.getPiece(position.add(dir)) == null || board.getPiece(position.add(dir.mult(2))) == null){
			moves.add(dir.mult(2));
		}
		return moves;
	}
	
	@Override
	public List<Vector2D> getFightMoveVectors() {
		List<Vector2D> moves = new ArrayList<Vector2D>();
		moves.add(new Vector2D(1,1));
		moves.add(new Vector2D(-1,1));
		return moves;
	}

	@Override
	public void setTileFlags(Board board, Move move) {
		if(Math.abs(move.getFrom().y() - move.getTo().y()) == 2 || Math.abs(move.getFrom().x() - move.getTo().x()) == 2) {
			Vector2D between = new Vector2D((move.getFrom().x() + move.getTo().x()) / 2, (move.getFrom().y() + move.getTo().y()) /2);
			board.getTileData(between).setEnPassantFlag(true);;
		}
	}

}
