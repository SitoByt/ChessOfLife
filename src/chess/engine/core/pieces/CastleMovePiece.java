package chess.engine.core.pieces;

import java.util.List;

import chess.engine.core.board.Board;
import chess.engine.core.util.vector2d.Vector2D;

public interface CastleMovePiece {
	List<Vector2D> getCastleMoveVectors(Board board, Vector2D position);
}
