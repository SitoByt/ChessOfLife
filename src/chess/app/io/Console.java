package chess.app.io;

import java.util.stream.IntStream;

import chess.engine.core.board.Board;
import chess.engine.core.util.board.BoardPresets;
import chess.engine.core.util.board.BoardPrinter;

public class Console {
	
	public static void main(String[] args) {
		Board board = Board.newDefaultBoard();
		board = BoardPresets.standardChessBoard();
		System.out.println(BoardPrinter.bigBoardAsString(board));
		System.out.println(BoardPrinter.boardAsString(board));
	}
	

		
	public static void clearScreen() {  
		for(int i : IntStream.range(0, 25).toArray()) {
			System.out.println();
		}
	    System.out.print("\033[H\033[2J");  
	    System.out.flush();  
	}  
}
