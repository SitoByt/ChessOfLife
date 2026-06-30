package chess.engine.core.util.board;

import java.util.Random;

import chess.engine.core.board.Board;
import chess.engine.core.pieces.Colour;
import chess.engine.core.pieces.Piece;
import chess.engine.core.pieces.impl.Bishop;
import chess.engine.core.pieces.impl.King;
import chess.engine.core.pieces.impl.Knight;
import chess.engine.core.pieces.impl.Pawn;
import chess.engine.core.pieces.impl.Queen;
import chess.engine.core.pieces.impl.Rook;
import chess.engine.core.util.vector2d.Vector2D;

public class BoardPresets {
	
	private static Class<?>[] standardBackline = {
			Rook.class, Knight.class, Bishop.class, Queen.class, 
			King.class, Bishop.class, Knight.class, Rook.class
	};
	
	private static Class<?>[] fisherRandomBackline() {
		Class<?>[] arr = new Class<?>[8];
		Random r = new Random();
		int kingsIdx = r.nextInt(1, arr.length - 1);
		arr[kingsIdx] = King.class;
		arr[r.nextInt(0, kingsIdx)] = Rook.class;
		arr[r.nextInt(kingsIdx+1, arr.length)] = Rook.class;
		int nxt;
		for(int i = 0; i < 2; i++) {
			do {
				nxt = r.nextInt(0, arr.length/2);
			} while(arr[nxt] != null);
			 arr[nxt*2 + i] = Bishop.class;
		}
		do {
			nxt = r.nextInt(0, kingsIdx);
		} while(arr[nxt] != null);
		arr[nxt] = Queen.class;
		for(int i = 0; i < arr.length; i++) {
			if(arr[nxt] == null) {
				arr[nxt] = Knight.class;
			}
		}
		return arr;
	}
	
	private static Class<?>[] fisherShuffledBackline(Class<?>[] original) {
		int len = original.length;
		 Class<?>[] arr = new Class<?>[len];
		 Random r = new Random();
		 for(int i = 0; i < len; i++) {
			 if(original[i] == Bishop.class) {
				 int m = i % 2;
				 int j = r.nextInt(0, len/2);
				 arr[j*2 + m] = Bishop.class;
			 }
		 }
		 for(int i = 0; i < len; i++){	
			 if(original[i] == Rook.class || original[i] == Bishop.class) { continue;}
			 int j = r.nextInt(0, len);
			 if(original[i] == King.class) {j = r.nextInt(1, len - 1);}
			 arr[j] = arr[i];
		 }
		 for(int i = 0; arr[i] != King.class; i++) {
			 
		 }
		 return arr;
	}
	
	public static Board standardChessBoard() {
		Board board = Board.newDefaultBoard();
		for(int x = 0; x < 8; x++){
			board.placePiece(new Pawn(Colour.WHITE), new Vector2D(x, 1));
			board.placePiece(new Pawn(Colour.BLACK), new Vector2D(x, 6));
			
			try {
				Piece white = (Piece) standardBackline[x].getConstructor(Colour.class).newInstance(Colour.WHITE);
				Piece black = (Piece) standardBackline[x].getConstructor(Colour.class).newInstance(Colour.BLACK);
			
				board.placePiece(white, new Vector2D(x, 0));
				board.placePiece(black, new Vector2D(x, 7));
			} catch (Exception e) {
				throw new RuntimeException("Failed to dynamically instantiate the StandardChessBoard");
			}
			
		}
		return board;
	}
	
	public static Board FisherRandomChessBoard() {
		
		Board board = Board.newDefaultBoard();
		for(int x = 0; x < 8; x++){
			board.placePiece(new Pawn(Colour.WHITE), new Vector2D(x, 1));
			board.placePiece(new Pawn(Colour.BLACK), new Vector2D(x, 6));
			
			var backline = fisherRandomBackline();
			try {
				Piece white = (Piece) backline[x].getConstructor(Colour.class).newInstance(Colour.WHITE);
				Piece black = (Piece) backline[x].getConstructor(Colour.class).newInstance(Colour.BLACK);
			
				board.placePiece(white, new Vector2D(x, 0));
				board.placePiece(black, new Vector2D(x, 7));
			} catch (Exception e) {
				throw new RuntimeException("Failed to dynamically instantiate the FisherRandomChessBoard");
			}
			
		}
		
		
		return board;
	}

}
