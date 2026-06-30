package chess.engine.core.pieces;

import java.util.List;

import chess.engine.core.util.vector2d.Vector2D;

public interface FightMovePiece {
	List<Vector2D> getFightMoveVectors();
}
