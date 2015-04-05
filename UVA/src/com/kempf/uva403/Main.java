package com.kempf.uva403;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {
	private static final char[] BAR = "*****.".toCharArray();
	private static final char[] CORNERS = "*...*.".toCharArray();
	private static final char[] BAR_3 = ".***..".toCharArray();
	private static final char[] BAR_4L = "****..".toCharArray();
	private static final char[] BAR_4M = ".****.".toCharArray();
	private static final char[] SINGLE_L = "*.....".toCharArray();
	private static final char[] BAR_3L = "***...".toCharArray();
	private static final char[] ONE_2 = "*..**.".toCharArray();
	private static final char[] SINGLE_M = "..*...".toCharArray();
	private static final char[] BAR_3R = "..***.".toCharArray();
	private static final char[] SINGLE_R = "...*..".toCharArray();
	private static final char[] SPACED_2 = "*..*..".toCharArray();
	private static final char[] BAR_2L = ".**...".toCharArray();
	private static final char[] FOUR_SPLIT = "**.**.".toCharArray();
	private static final char[] SPLIT_3 = "*.*.*.".toCharArray();
	private static final char[] OFF_2 = ".*.*..".toCharArray();
	private static final char[] NONE = "......".toCharArray();

	void solve() throws IOException {
		String input;
		StringTokenizer data;

		char[][] sheet = getSheet();
		while ( ( input = Main.readln() ) != null ) {
			data = new StringTokenizer( input );

			String commandTok = data.nextToken();
			if ( commandTok.equals( ".EOP" ) ) {
				flush( sheet );
				sheet = getSheet();
			} else {
				process( PrintCommand.create( commandTok, data, input ), sheet );
			}
		}
	}

	private void process( PrintCommand command, char[][] sheet ) {
		if ( command.command == Command.Right ) {
			processFromRight( command, sheet );
		} else {
			processFromLeft( command, sheet );
		}
	}

	private void processFromLeft( PrintCommand command, char[][] sheet ) {
		int row = command.row;
		int col = command.getStartCol();
		int messageLength = command.message.length();

		for ( int i = 0; i < messageLength; ++i ) {
			if ( command.font == Font.C1 ) {
				placeC1( row, col, command.message.charAt( i ), sheet );
				++col;
			} else {
				placeC5( row, col, command.message.charAt( i ), sheet );
				col += 6;
			}
		}
	}

	private void processFromRight( PrintCommand command, char[][] sheet ) {
		int row = command.row;
		int col = command.getStartCol();
		int messageLength = command.message.length();

		for ( int i = messageLength - 1; i >= 0; --i ) {
			if ( command.font == Font.C1 ) {
				placeC1( row, col, command.message.charAt( i ), sheet );
				++col;
			} else {
				placeC5( row, col - 5, command.message.charAt( i ), sheet );
				col -= 6;
			}
		}
	}

	private void placeC1( int row, int col, char ch, char[][] sheet ) {
		if ( ch == ' ' ) {
			ch = '.';
		}

		if ( row >= 0 && row < 60 && col >= 0 && col < 60 ) {
			sheet[row][col] = ch;
		}
	}

	private void placeC5( int row, int col, char ch, char[][] sheet ) {
		Courier5Letter c5 = Courier5Letter.blank;

		if ( ch != ' ' ) {
			c5 = Courier5Letter.valueOf( "" + ch );
		}

		for ( int c5r = 0; c5r < 5; ++c5r ) {
			for ( int c5c = 0; c5c < 6; ++c5c ) {
				placeC1( row + c5r, col + c5c, c5.letterGrid[c5r][c5c], sheet );
			}
		}
	}

	private void flush( char[][] sheet ) {
		for ( int r = 0; r < sheet.length; ++r ) {
			System.out.println( new String( sheet[r] ) );
		}

		System.out.println( get60( ' ' ) );
		System.out.println( get60( '-' ) );
		System.out.println( get60( ' ' ) );
	}

	private char[][] getSheet() {
		char[][] sheet = new char[ 60 ][];
		String p60 = get60( '.' );

		for ( int i = 0; i < 60; ++i ) {
			sheet[i] = p60.toCharArray();
		}

		return sheet;
	}

	private String get60( char c ) {
		StringBuilder buffer = new StringBuilder( 60 );

		for ( int i = 0; i < 60; ++i ) {
			buffer.append( c );
		}

		return buffer.toString();
	}

	private static class PrintCommand {
		private Command command;
		private Font font;
		private int row;
		private int col;
		private String message;

		public static PrintCommand create( String commandTok, StringTokenizer data, String rawCommand ) {
			Command command = Command.fromStr( commandTok );
			Font font = Font.valueOf( data.nextToken() );
			int row = Integer.parseInt( data.nextToken() );
			int col = -1;

			if ( command == Command.Position ) {
				col = Integer.parseInt( data.nextToken() );
			}

			String[] message = rawCommand.split( "\\|" );
			return new PrintCommand( command, font, row, col, message[1] );
		}

		public PrintCommand( Command command, Font font, int row, int col, String message ) {
			this.command = command;
			this.font = font;
			this.row = row - 1;
			this.col = col;
			this.message = message;
		}

		public int getStartCol() {
			switch ( command ) {
				case Position :
					return col - 1;
				case Center :
					return getStartColForCenter();
				case Left :
					return 0;
				case Right :
					return 59;
				default:
					return 0;
			}
		}

		private int getStartColForCenter() {
			int len = font == Font.C1 ? message.length() : message.length() * 6;
			int leftCol = 30 - len / 2;
			return leftCol;
		}

	}

	private static enum Font {
		C1, C5
	}

	private static enum Command {
		Position, Left, Right, Center;

		public static Command fromStr( String command ) {
			if ( ".P".equals( command ) ) {
				return Position;
			} else if ( ".L".equals( command ) ) {
				return Left;
			} else if ( ".R".equals( command ) ) {
				return Right;
			} else {
				return Center;
			}
		}
	}

	private static enum Courier5Letter {
		A( new char[][] { BAR_3, CORNERS, BAR, CORNERS, CORNERS } ), B( new char[][] { BAR_4L, CORNERS, BAR_4L, CORNERS, BAR_4L } ), C( new char[][] {
				BAR_4M, CORNERS, SINGLE_L, SINGLE_L, BAR_4M } ), D( new char[][] { BAR_4L, CORNERS, CORNERS, CORNERS, BAR_4L } ), E( new char[][] {
				BAR, SINGLE_L, BAR_3L, SINGLE_L, BAR } ), F( new char[][] { BAR, SINGLE_L, BAR_3L, SINGLE_L, SINGLE_L } ), G( new char[][] { BAR_4M,
				SINGLE_L, ONE_2, CORNERS, BAR_3 } ), H( new char[][] { CORNERS, CORNERS, BAR, CORNERS, CORNERS } ), I( new char[][] { BAR, SINGLE_M,
				SINGLE_M, SINGLE_M, BAR } ), J( new char[][] { BAR_3R, SINGLE_R, SINGLE_R, SPACED_2, BAR_2L } ), K( new char[][] { CORNERS, SPACED_2,
				BAR_3L, SPACED_2, CORNERS } ), L( new char[][] { SINGLE_L, SINGLE_L, SINGLE_L, SINGLE_L, BAR } ), M( new char[][] { CORNERS,
				FOUR_SPLIT, SPLIT_3, CORNERS, CORNERS } ), N( new char[][] { CORNERS, FOUR_SPLIT, SPLIT_3, CORNERS, CORNERS } ), O( new char[][] {
				BAR_3, CORNERS, CORNERS, CORNERS, BAR_3 } ), P( new char[][] { BAR_4L, CORNERS, BAR_4L, SINGLE_L, SINGLE_L } ), Q( new char[][] {
				BAR_3, CORNERS, CORNERS, "*..**.".toCharArray(), BAR_4M } ), R( new char[][] { BAR_4L, CORNERS, BAR_4L, SPACED_2, CORNERS } ), S(
				new char[][] { BAR_4M, SINGLE_L, BAR_3, "....*.".toCharArray(), BAR_4L } ), T(
				new char[][] { BAR, SPLIT_3, SINGLE_M, SINGLE_M, BAR_3 } ), U( new char[][] { CORNERS, CORNERS, CORNERS, CORNERS, BAR_3 } ), V(
				new char[][] { CORNERS, CORNERS, OFF_2, OFF_2, SINGLE_M } ), W( new char[][] { CORNERS, CORNERS, SPLIT_3, FOUR_SPLIT, CORNERS } ), X(
				new char[][] { CORNERS, OFF_2, SINGLE_M, OFF_2, CORNERS } ), Y( new char[][] { CORNERS, OFF_2, SINGLE_M, SINGLE_M, SINGLE_M } ), Z(
				new char[][] { BAR, "...*..".toCharArray(), SINGLE_M, ".*....".toCharArray(), BAR } ), blank( new char[][] { NONE, NONE, NONE, NONE,
				NONE } );

		private char[][] letterGrid;

		private Courier5Letter( char[][] letterGrid ) {
			this.letterGrid = letterGrid;
		}

	}

	private String readNextNonEmptyLine() throws IOException {
		String input = Main.readln();

		while ( input.trim().isEmpty() ) {
			input = Main.readln();
		}

		return input;
	}

	private static BufferedReader br = new BufferedReader( new InputStreamReader( System.in ), 65536 );

	static String readln() throws IOException {
		return br.readLine();
	}

	public static void main( String args[] ) {
		Main solver = new Main();

		try {
			solver.solve();
		} catch ( Throwable t ) {
			t.printStackTrace();
		}
	}

}
