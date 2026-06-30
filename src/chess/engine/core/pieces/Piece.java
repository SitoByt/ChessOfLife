package chess.engine.core.pieces;

import java.util.List;

import chess.engine.core.board.Board;
import chess.engine.core.util.history.Move;
import chess.engine.core.util.vector2d.Vector2D;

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
