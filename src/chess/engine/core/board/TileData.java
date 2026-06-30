package chess.engine.core.board;

public class TileData  {
	private boolean firstMoveFlag = false;
	private boolean enPassantFlag = false;
	private boolean isCastelingBlocked = false;
	
	public TileData() {}
	
	public TileData(TileData copy) {
		this.firstMoveFlag = copy.firstMoveFlag;
		this.enPassantFlag = copy.enPassantFlag;
		this.isCastelingBlocked = copy.isCastelingBlocked;
	}

	public boolean isFirstMoveFlag() {
		return firstMoveFlag;
	}
	public void setFirstMoveFlag(boolean firstMoveFlag) {
		this.firstMoveFlag = firstMoveFlag;
	}

	public boolean isEnPassantFlag() {
		return enPassantFlag;
	}
	public void setEnPassantFlag(boolean enPassantFlag) {
		this.enPassantFlag = enPassantFlag;
	}

	public boolean isCastelingBlocked() { 
		return isCastelingBlocked;
		}
	public void setCastelingBlocked(boolean isCastelingBlocked) {
		this.isCastelingBlocked = isCastelingBlocked;
	}
	
	
	
	
}
