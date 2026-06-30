package chess.engine.core.pieces.impl;

import java.util.ArrayList;
import java.util.List;

import chess.engine.core.board.Board;
import chess.engine.core.pieces.Colour;
import chess.engine.core.pieces.FirstMovePiece;
import chess.engine.core.pieces.Piece;
import chess.engine.core.util.history.Move;
import chess.engine.core.util.vector2d.MoveStream;
import chess.engine.core.util.vector2d.Vector2D;

public class King extends Piece implements FirstMovePiece {
	
	private static final Vector2D[] DIRECTIONS = Vector2D.of(
			-1, 1, 	1, 0,	1, 1,
			-1, 0,  	 	0, 1,	
			-1, -1, 0, -1, 	1, -1
		);

	public King(Colour colour) {
		super(colour);
	}

	@Override
	public List<Vector2D> calculateLegalMoves(Board board, Vector2D pieceCoordinates) {
		return MoveStream.of(board, pieceCoordinates, DIRECTIONS)
				.calculateFirstMovement(getFirstMoveVectors(board, pieceCoordinates), board.getTileData(pieceCoordinates).isFirstMoveFlag())
				.getVectors();
	}

	@Override
	public int getValue() {
		return -1;
	}

	@Override
	public String getPieceNotation() {
		return "K";
	}

	@Override
	public List<Vector2D> getFirstMoveVectors(Board board, Vector2D position) {		
		List<Vector2D> moves = new ArrayList<>();
		if(!board.getTileData(position).isFirstMoveFlag()) {return moves;}
		Vector2D[] directions = Vector2D.of(
				1, 0,	-1, 0, 	0, 1,	0, -1 
			);
		for(Vector2D v : directions) {
			int d = 1;
			Vector2D cur = position.add(v);
			Piece curPiece = board.getPiece(cur);
			// TODO: check also if the King can traverse the path (!) 
			// => Check the two tiles next to the king in the direction before the calculation (!)
			// For this we might have to add a new array for each Player in the board.
			while(board.isInBound(cur)) {
				curPiece = board.getPiece(cur);
				if (curPiece instanceof Rook 
					&& curPiece.getColour() == this.getColour() 
					&& board.getTileData(cur).isFirstMoveFlag()) {
					moves.add(cur);
				} else if(curPiece != null) { 
					break;
				}
				cur = cur.add(v);
			}
		}
		return moves;
	}

	@Override
	public void setTileFlags(Board board, Move move) {
		if(true ) {
			
		}
	}
}
