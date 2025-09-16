package chess;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Objects;

/**
 * Represents a single chess piece
 * <p>
 * Note: You can add to this class, but you may not alter
 * signature of the existing methods.
 */
public class ChessPiece {

    private final ChessGame.TeamColor pieceColor;
    private final PieceType type;

    public ChessPiece(ChessGame.TeamColor pieceColor, ChessPiece.PieceType type) {
        this.pieceColor = pieceColor;
        this.type = type;
    }

    /**
     * The various different chess piece options
     */
    public enum PieceType {
        KING,
        QUEEN,
        BISHOP,
        KNIGHT,
        ROOK,
        PAWN
    }

    /**
     * @return Which team this chess piece belongs to
     */
    public ChessGame.TeamColor getTeamColor() {
        return pieceColor;
    }

    /**
     * @return which type of chess piece this piece is
     */
    public PieceType getPieceType() {
        return type;
    }

    /**
     * Calculates all the positions a chess piece can move to
     * Does not take into account moves that are illegal due to leaving the king in
     * danger
     *
     * @return Collection of valid moves
     */
    public Collection<ChessMove> pieceMoves(ChessBoard board, ChessPosition myPosition) {
        ChessPiece piece = board.getPiece(myPosition);
        if (piece.getPieceType() == PieceType.ROOK){
            return rookHelper(board, myPosition);
        }

        else if (piece.getPieceType() == PieceType.BISHOP){
            return bishopHelper(board, myPosition);
        }

        else if (piece.getPieceType() == PieceType.QUEEN){
            return queenHelper(board, myPosition);
        }

        else if (piece.getPieceType() == PieceType.KNIGHT){
            return knightHelper(board, myPosition);
        }

        else if (piece.getPieceType()== PieceType.PAWN){
            return pawnHelper(board, myPosition);
        }

        else if (piece.getPieceType()== PieceType.KING){
            return kingHelper(board, myPosition);
        }


        return List.of();

    }

    public Collection<ChessMove> rookHelper(ChessBoard board, ChessPosition myPosition) {
        List<ChessMove> moves = new ArrayList<>();
        int[][] possiblesteps = {
                {0, 1},
                {1, 0},
                {-1, 0},
                {0, -1}
        };
        for(int[] step : possiblesteps) {
            int rowStep = step[0];
            int colStep = step[1];
            int newRow = myPosition.getRow()+rowStep;
            int newCol = myPosition.getColumn()+colStep;

            while (newRow>=1 && newRow<=8 && newCol>=1 && newCol<=8){
                ChessPosition newPosition = new ChessPosition(newRow, newCol);
                ChessPiece enemyPiece = board.getPiece(newPosition);

                if (enemyPiece != null && enemyPiece.getTeamColor()!=this.getTeamColor()){
                    moves.add(new ChessMove(myPosition, newPosition, null));
                    break;
                }
                else if(enemyPiece!= null && enemyPiece.getTeamColor()==this.getTeamColor()){
                    break;
                }
                else{
                    moves.add(new ChessMove(myPosition, newPosition, null));
                }

                newRow+=rowStep;
                newCol+=colStep;
            }
        }

        return moves;
    }

    public Collection<ChessMove> bishopHelper(ChessBoard board, ChessPosition myPosition) {
        List<ChessMove> moves = new ArrayList<>();
        int[][] possiblesteps = {
                {1, 1},
                {1, -1},
                {-1, -1},
                {-1, 1}
        };
        for(int[] step : possiblesteps) {
            int rowStep = step[0];
            int colStep = step[1];
            int newRow = myPosition.getRow()+rowStep;
            int newCol = myPosition.getColumn()+colStep;

            while (newRow>=1 && newRow<=8 && newCol>=1 && newCol<=8){
                ChessPosition newPosition = new ChessPosition(newRow, newCol);
                ChessPiece enemyPiece = board.getPiece(newPosition);

                if (enemyPiece != null && enemyPiece.getTeamColor()!=this.getTeamColor()){
                    moves.add(new ChessMove(myPosition, newPosition, null));
                    break;
                }
                else if(enemyPiece!= null && enemyPiece.getTeamColor()==this.getTeamColor()){
                    break;
                }
                else{
                    moves.add(new ChessMove(myPosition, newPosition, null));
                }

                newRow+=rowStep;
                newCol+=colStep;
            }
        }

        return moves;
    }

    public Collection<ChessMove> queenHelper(ChessBoard board, ChessPosition myPosition) {
        List<ChessMove> moves = new ArrayList<>();
        int[][] possiblesteps = {
                {1, 1},
                {1, -1},
                {-1, -1},
                {-1, 1},
                {0, 1},
                {1, 0},
                {-1, 0},
                {0, -1}

        };
        for(int[] step : possiblesteps) {
            int rowStep = step[0];
            int colStep = step[1];
            int newRow = myPosition.getRow()+rowStep;
            int newCol = myPosition.getColumn()+colStep;

            while (newRow>=1 && newRow<=8 && newCol>=1 && newCol<=8){
                ChessPosition newPosition = new ChessPosition(newRow, newCol);
                ChessPiece enemyPiece = board.getPiece(newPosition);

                if (enemyPiece != null && enemyPiece.getTeamColor()!=this.getTeamColor()){
                    moves.add(new ChessMove(myPosition, newPosition, null));
                    break;
                }
                else if(enemyPiece!= null && enemyPiece.getTeamColor()==this.getTeamColor()){
                    break;
                }
                else{
                    moves.add(new ChessMove(myPosition, newPosition, null));
                }

                newRow+=rowStep;
                newCol+=colStep;
            }
        }

        return moves;
    }

    public Collection<ChessMove> knightHelper(ChessBoard board, ChessPosition myPosition) {
        List<ChessMove> moves = new ArrayList<>();
        int[][] possiblejumps = {
                {2, 1},
                {1, 2},
                {2, -1},
                {1, -2},
                {-2, 1},
                {-1, 2},
                {-2, -1},
                {-1, -2}

        };
        for(int[] jump : possiblejumps) {
            int newRow = myPosition.getRow()+jump[0];
            int newCol = myPosition.getColumn()+jump[1];

            if (newRow <= 8 && newRow >=1 && newCol <=8 && newCol >=1) {
                ChessPosition newPosition = new ChessPosition(newRow, newCol);
                ChessPiece otherPiece = board.getPiece(newPosition);

                if (otherPiece != null && otherPiece.getTeamColor() != this.getTeamColor()) {
                    moves.add(new ChessMove(myPosition, newPosition, null));
                }

                else if (otherPiece != null && otherPiece.getTeamColor() == this.getTeamColor()) {
                    continue;
                }

                else {
                    moves.add(new ChessMove(myPosition, newPosition, null));
                }

            }
        }

        return moves;
    }

    public Collection<ChessMove> pawnHelper(ChessBoard board, ChessPosition myPosition) {
        List<ChessMove> moves = new ArrayList<>();
        if(this.getTeamColor() == ChessGame.TeamColor.BLACK){//black piece moves
            ChessPosition newPositionSingleStep = new ChessPosition(myPosition.getRow()-1, myPosition.getColumn());
            ChessPiece otherPieceSingleStep = board.getPiece(newPositionSingleStep);
            if(otherPieceSingleStep == null){
                if(newPositionSingleStep.getRow()==1){
                    moves.add(new ChessMove(myPosition, newPositionSingleStep,PieceType.KNIGHT));
                    moves.add(new ChessMove(myPosition, newPositionSingleStep,PieceType.QUEEN));
                    moves.add(new ChessMove(myPosition, newPositionSingleStep,PieceType.ROOK));
                    moves.add(new ChessMove(myPosition, newPositionSingleStep,PieceType.BISHOP));
                }
                else{
                    moves.add(new ChessMove(myPosition, newPositionSingleStep,null));
                }
            }
            if(myPosition.getRow()==7){
                ChessPosition newPositionDoubleStep = new ChessPosition(myPosition.getRow()-2, myPosition.getColumn());
                ChessPiece otherPieceDoubleStep = board.getPiece(newPositionDoubleStep);
                if(otherPieceDoubleStep == null && otherPieceSingleStep== null){
                    moves.add(new ChessMove(myPosition, newPositionDoubleStep,null));
                }
            }
            int[] capturableColumns = {myPosition.getColumn()-1, myPosition.getColumn()+1};
            for(int column : capturableColumns){
                if(column>=1 && column <=8) {
                    ChessPosition diagonalCapture = new ChessPosition(myPosition.getRow() - 1, column);
                    ChessPiece diagonalEnemy = board.getPiece(diagonalCapture);
                    if(diagonalEnemy!=null && diagonalEnemy.getTeamColor()!= ChessGame.TeamColor.BLACK){
                        if(diagonalCapture.getRow()==1){
                            moves.add(new ChessMove(myPosition, diagonalCapture,PieceType.KNIGHT));
                            moves.add(new ChessMove(myPosition, diagonalCapture,PieceType.QUEEN));
                            moves.add(new ChessMove(myPosition, diagonalCapture,PieceType.ROOK));
                            moves.add(new ChessMove(myPosition, diagonalCapture,PieceType.BISHOP));
                        }
                        else{
                            moves.add(new ChessMove(myPosition, diagonalCapture, null));
                        }
                    }
                }
            }
        }

        if(this.getTeamColor() == ChessGame.TeamColor.WHITE){//white piece moves
            ChessPosition newPositionSingleStep = new ChessPosition(myPosition.getRow()+1, myPosition.getColumn());
            ChessPiece otherPieceSingleStep = board.getPiece(newPositionSingleStep);
            if(otherPieceSingleStep == null){
                if(newPositionSingleStep.getRow()==8){
                    moves.add(new ChessMove(myPosition, newPositionSingleStep,PieceType.KNIGHT));
                    moves.add(new ChessMove(myPosition, newPositionSingleStep,PieceType.QUEEN));
                    moves.add(new ChessMove(myPosition, newPositionSingleStep,PieceType.ROOK));
                    moves.add(new ChessMove(myPosition, newPositionSingleStep,PieceType.BISHOP));
                }
                else{
                    moves.add(new ChessMove(myPosition, newPositionSingleStep,null));
                }
            }
            if(myPosition.getRow()==2){
                ChessPosition newPositionDoubleStep = new ChessPosition(myPosition.getRow()+2, myPosition.getColumn());
                ChessPiece otherPieceDoubleStep = board.getPiece(newPositionDoubleStep);
                if(otherPieceDoubleStep == null && otherPieceSingleStep == null){
                    moves.add(new ChessMove(myPosition, newPositionDoubleStep,null));
                }
            }
            int[] capturableColumns = {myPosition.getColumn()-1, myPosition.getColumn()+1};
            for(int column : capturableColumns){
                if(column>=1 && column <=8) {
                    ChessPosition diagonalCapture = new ChessPosition(myPosition.getRow()+1, column);
                    ChessPiece diagonalEnemy = board.getPiece(diagonalCapture);
                    if(diagonalEnemy!=null && diagonalEnemy.getTeamColor()!= ChessGame.TeamColor.WHITE){
                        if(diagonalCapture.getRow()==8){
                            moves.add(new ChessMove(myPosition, diagonalCapture,PieceType.KNIGHT));
                            moves.add(new ChessMove(myPosition, diagonalCapture,PieceType.QUEEN));
                            moves.add(new ChessMove(myPosition, diagonalCapture,PieceType.ROOK));
                            moves.add(new ChessMove(myPosition, diagonalCapture,PieceType.BISHOP));
                        }
                        else{
                            moves.add(new ChessMove(myPosition, diagonalCapture, null));
                        }
                    }
                }
            }
        }

        return moves;
    }

    public Collection<ChessMove> kingHelper(ChessBoard board, ChessPosition myPosition) {
        List<ChessMove> moves = new ArrayList<>();
        int[][] possiblejumps = {
                {0, 1},
                {1, 0},
                {1, -1},
                {-1, 0},
                {0, -1},
                {-1, 1},
                {1, 1},
                {-1, -1}

        };
        for(int[] jump : possiblejumps) {
            int newRow = myPosition.getRow()+jump[0];
            int newCol = myPosition.getColumn()+jump[1];

            if (newRow <= 8 && newRow >=1 && newCol <=8 && newCol >=1) {
                ChessPosition newPosition = new ChessPosition(newRow, newCol);
                ChessPiece otherPiece = board.getPiece(newPosition);

                if (otherPiece != null && otherPiece.getTeamColor() != this.getTeamColor()) {
                    moves.add(new ChessMove(myPosition, newPosition, null));
                }

                else if (otherPiece != null && otherPiece.getTeamColor() == this.getTeamColor()) {
                    continue;
                }

                else {
                    moves.add(new ChessMove(myPosition, newPosition, null));
                }

            }
        }

        return moves;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        ChessPiece that = (ChessPiece) o;
        return pieceColor == that.pieceColor && type == that.type;
    }

    @Override
    public int hashCode() {
        return Objects.hash(pieceColor, type);
    }
}
