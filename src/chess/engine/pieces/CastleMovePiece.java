package chess.engine.pieces;

import java.util.List;

import chess.engine.board.Board;
import chess.engine.util.Vector2D;

public interface CastleMovePiece {
	List<Vector2D> getCastleMoveVectors(Board board, Vector2D position);
}
