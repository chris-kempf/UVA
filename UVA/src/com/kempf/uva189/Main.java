package com.kempf.uva189;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

class Main {

	void solve() throws IOException {
		String input;

		PascalProgram program = new PascalProgram();
		while ( ( input = Main.readln() ) != null ) {
			program.addLine( input );

			if ( program.isCompleteProgram() ) {
				System.out.println( String.format( "Program by %s contains %d units.", program.getAuthor(), program.countTokens() ) );
				program.clear();
			}
		}
	}

	private static class PascalProgram {
		private List<String> lines = new ArrayList<String>();
		private boolean completeProgram;
		private String author;

		public void addLine( String line ) {
			if ( line.startsWith( "~~" ) ) {
				author = line.substring( 2 ).trim();
				completeProgram = true;
			} else {
				lines.add( line );
			}
		}

		public void clear() {
			completeProgram = false;
			lines.clear();
		}

		public String getAuthor() {
			return author;
		}

		public boolean isCompleteProgram() {
			return completeProgram;
		}

		public int countTokens() {

			return 0;
		}

	}

	private static class PascalLexer {

		public int count( List<String> lines ) {
			String program = getProgram( lines );

			return 0;
		}

		private String getProgram( List<String> lines ) {
			StringBuilder buffer = new StringBuilder( lines.size() * 50 );

			for ( String line : lines ) {
				buffer.append( line.trim() ).append( " " );
			}

			return buffer.toString().trim();
		}

	}

	private static class LexResult {
		private int unit;
		private int idx;

		public LexResult( int unit, int idx ) {
			this.unit = unit;
			this.idx = idx;
		}

	}

	private static enum PascalUnit {
		ReservedWord,
		Identifier,
		LeftParen,
		LeftBracket,
		Plus,
		Minus,
		Star,
		Slash,
		Equals,
		Less,
		Greater,
		LesEq,
		GreaterEq,
		NotEqual,
		At,
		Carat,
		Ass,
		HexConstant,
		NumericConstant,
		StringLiteral;

		public LexResult lexNext( String program, int idx ) {
			char cur = charAt( idx, program );

			if ( cur == 0 ) {
				return new LexResult( 0, idx + 1 );
			}

			while ( ( cur = charAt( idx, program ) ) != 0 ) {
				++idx;
				char lookAhead = charAt( idx, program );

				switch ( cur ) {
					case ':' :
						if ( lookAhead == '=' ) {
							return new LexResult( 1, idx + 1 );
						}
					case '(' :
					case '[' :
					case '+' :
					case '-' :
					case '*' :
					case '/' :
					case '=' :
					case '@' :
					case '^' :
						return new LexResult( 1, idx );
					case '<' :
						if ( lookAhead == '=' || lookAhead == '>' ) {
							return new LexResult( 1, idx + 1 );
						} else {
							return new LexResult( 1, idx );
						}
					case '>' :
						if ( lookAhead == '=' ) {
							return new LexResult( 1, idx + 1 );
						} else {
							return new LexResult( 1, idx );
						}
					case '{' :
						idx = lexComment( idx, program );
				}
			}

			return new LexResult( 0, idx );
		}

		private int lexComment( int idx, String program ) {
			while ( charAt( idx, program ) != '}' ) {
				++idx;
			}

			return idx + 1;
		}

		private char charAt( int idx, String program ) {
			if ( idx < program.length() ) {
				return program.charAt( idx );
			}

			return 0;
		}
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
