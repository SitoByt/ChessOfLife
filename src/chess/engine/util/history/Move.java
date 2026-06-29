package chess.engine.util.history;

import chess.engine.board.Board;
import chess.engine.pieces.Piece;
import chess.engine.pieces.impl.King;
import chess.engine.util.MovementType;
import chess.engine.util.Vector2D;

public class Move {
	private final Vector2D from;
	private final Vector2D to;
	private final Piece movedPiece;
	private final Piece capturedPiece;
	
	private MovementType movementType = null;
	private MatchOverType matchOverType = null;
	private Piece piecePromotedTo = null;
	private boolean givesCheck = false;
	
	public Move(Vector2D from, Vector2D to, Piece movedPiece, Piece capturedPiece) {
		this.from = from;
		this.to = to;
		this.movedPiece = movedPiece;
		this.capturedPiece = capturedPiece;
	}
	
	
	public void undo(Board board) {
		board.setPiece(capturedPiece, to);
		board.setPiece(movedPiece, from);
	}


	public String getMoveNotation() {
		StringBuilder sb = new StringBuilder();
		if(movementType == MovementType.FIRST_MOVE && movedPiece instanceof King) {
			sb.append("O");
			int distance = Math.abs(from.x() - to.x() + from.y() - to.y());
			for(int i = 0; i < distance ; i++) {
				sb.append("-O");
			}
		} else {
			sb.append(movedPiece.getPieceNotation())
			.append((from.x() + 1) + "" + (char) (from.y() + 'a'));
			if(!to.equals(from)) {
				sb.append((capturedPiece != null ? "x" : " "))
				.append((to.x() + 1) + "" + (char) (to.y() + 'a'));
			}
			if(movementType == MovementType.PROMOTION) {
				sb.append("=" + piecePromotedTo.getPieceNotation());
			}
		}
		if (matchOverType == MatchOverType.Checkmate) {
			sb.append("‡");
			return sb.toString();
		} else if(givesCheck) {
			sb.append("†");
		} 
		return sb.toString();
	}

	public void setMovementType(MovementType movementType) {
		this.movementType = movementType;
	}

	public void setMatchOverType(MatchOverType matchOverType) {
		this.matchOverType = matchOverType;
	}

	public void setGivesCheck(boolean givesCheck) {
		this.givesCheck = givesCheck;
	}	
	
	public void setPiecePromotedTo(Piece piecePromotedTo) {
		this.piecePromotedTo = piecePromotedTo;
	}
	
	public Vector2D getFrom() {
		return from;
	}


	public Vector2D getTo() {
		return to;
	}


	public Piece getMovedPiece() {
		return movedPiece;
	}


	public Piece getCapturedPiece() {
		return capturedPiece;
	}


	public MovementType getMovementType() {
		return movementType;
	}


	public MatchOverType getMatchOverType() {
		return matchOverType;
	}


	public Piece getPiecePromotedTo() {
		return piecePromotedTo;
	}


	public boolean isGivesCheck() {
		return givesCheck;
	}
}
