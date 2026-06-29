package chess.engine.pieces;

import java.util.List;

import chess.engine.board.Board;
import chess.engine.util.Vector2D;

public interface FirstMovePiece {
	List<Vector2D> getFirstMoveVectors(Board board, Vector2D position);
}
