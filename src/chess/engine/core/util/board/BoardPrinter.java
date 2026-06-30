package chess.engine.core.util.board;

import chess.engine.core.board.Board;
import chess.engine.core.pieces.Colour;
import chess.engine.core.pieces.Piece;
import chess.engine.core.util.vector2d.Vector2D;

public class BoardPrinter {
	// Display Board as String
	public static String bigBoardAsString(Board board) {
		int height = board.getHeight();
		int width = board.getWidth();
		StringBuilder sb = new StringBuilder("\n");
		for(int y = height - 1; y >= 0; y--) {				
			sb.append(" ").repeat("+---", width).append("+\n");
			for(int x = 0; x < width; x++) {
				Piece entry = board.getPiece(new Vector2D(x,y));
				sb.append(" | " + (entry != null  
							? entry.getColour() == Colour.WHITE 
								? 	entry.getPieceNotation()  
								:	entry.getPieceNotation().toLowerCase() 
							: " "));
			}
			sb.append(" |\n");
		}
		sb.append(" ").repeat("+---", width).append("+\n");
		return sb.toString();
	}
	
	public static String boardAsString(Board board) {
		int height = board.getHeight();
		int width = board.getWidth();
		StringBuilder sb = new StringBuilder("\n");
		for(int y = height - 1; y >= 0; y--) {
			sb.append(y + 1).append(" | ");
			for(int x = 0; x < width; x++) {
				Piece entry = board.getPiece(new Vector2D(x,y));
				sb.append(" " + (entry != null  
							? entry.getColour() == Colour.WHITE 
								? 	entry.getPieceNotation()  
								:	entry.getPieceNotation().toLowerCase() 
							: "."));
			}
			sb.append("\n");
		}
		sb.append("    ").repeat("--", width).append("-\n");
		sb.append("     a b c d e f g h\n");
		return sb.toString();
	}
}
