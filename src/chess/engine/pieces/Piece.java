package chess.engine.pieces;

import java.util.List;

import chess.engine.board.Board;
import chess.engine.util.Vector2D;
import chess.engine.util.history.Move;

public abstract class Piece {
	
	protected Colour colour;
	
	protected Piece(Colour colour) {
		this.colour = colour;
	}
	
	public abstract List<Vector2D> calculateLegalMoves(Board board, Vector2D pieceCoordinates);
	public abstract void setTileFlags(Board board, Move move);
	public abstract int getValue();
	public abstract String getPieceNotation();
	public Colour getColour() {return colour;}
}
