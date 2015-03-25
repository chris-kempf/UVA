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
				author = line.substring( 2 );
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
			return new PascalLexer().lex( lines );
		}

	}

	protected static class PascalLexer {

		public int lex( List<String> lines ) {
			String program = getProgram( lines );

			int units = 0;
			int idx = 0;
			int len = program.length();

			while ( idx < len ) {
				LexResult res = PascalUnit.lexNext( program, idx );

				units += res.getUnitCount();
				idx = res.getIdx();
			}

			return units;
		}

		private String getProgram( List<String> lines ) {
			StringBuilder buffer = new StringBuilder( lines.size() * 50 );

			for ( String line : lines ) {
				buffer.append( line.trim() ).append( " " );
			}

			return buffer.toString().trim();
		}

	}

	public static class LexResult {
		private final int unitCount;
		private final int idx;

		public LexResult( int unitCount, int idx ) {
			this.unitCount = unitCount;
			this.idx = idx;
		}

		public int getUnitCount() {
			return unitCount;
		}

		public int getIdx() {
			return idx;
		}

	}

	protected static enum PascalUnit {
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

		private static final char HEX[] = "abcdefABCDEF".toCharArray();

		public static LexResult lexNext( String program, int idx ) {
			char cur = charAt( idx, program );

			if ( cur == 0 ) {
				return new LexResult( 0, idx + 1 );
			}

			while ( ( cur = charAt( idx, program ) ) != 0 ) {
				++idx;
				char lookAhead = charAt( idx, program );

				if ( Character.isAlphabetic( cur ) || cur == '_' ) {
					return new LexResult( 1, parseIdentifierOrReserved( idx, program ) );
				}

				if ( Character.isDigit( cur ) ) {
					return new LexResult( 1, parseNumber( idx, program ) );
				}

				if ( cur == '$' ) {
					return new LexResult( 1, parseHex( idx, program ) );
				}

				if ( cur == '\'' ) {
					return new LexResult( 1, parseString( idx, program ) );
				}

				switch ( cur ) {
					case '.' :
						if ( lookAhead == '.' ) {
							return new LexResult( 0, idx + 1 );
						}
					case ' ' :
						break;
					case ':' :
						if ( lookAhead == '=' ) {
							return new LexResult( 1, idx + 1 );
						} else if ( Character.isDigit( charAt( idx - 2, program ) ) && Character.isDigit( lookAhead ) ) {
							return new LexResult( 0, idx + 1 );
						}
						break;
					case '[' :
					case '(' :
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
						return new LexResult( 0, idx );
				}
			}

			return new LexResult( 0, idx );
		}

		private static int parseString( int idx, String program ) {
			while ( true ) {
				char next = charAt( idx, program );

				if ( next == '\'' ) {
					if ( charAt( idx + 1, program ) == '\'' ) {
						++idx;
					} else {
						break;
					}
				}

				++idx;
			}

			return idx + 1;
		}

		private static int parseHex( int idx, String program ) {
			while ( idx < program.length() ) {
				char cur = program.charAt( idx );

				if ( !Character.isDigit( cur ) && !isHexChar( cur ) ) {
					break;
				}

				++idx;
			}

			return idx;
		}

		private static boolean isHexChar( char cur ) {
			for ( char h : HEX ) {
				if ( cur == h ) {
					return true;
				}
			}

			return false;
		}

		private static int parseNumber( int idx, String program ) {
			while ( idx < program.length() ) {
				char cur = program.charAt( idx );

				if ( cur == 'E' || cur == 'e' ) {
					if ( charAt( idx + 1, program ) == '-' || charAt( idx + 1, program ) == '+' ) {
						idx += 2;
					} else {
						++idx;
					}
					continue;
				}

				if ( cur == '.' && charAt( idx + 1, program ) == '.' ) {
					return idx;
				}
				if ( !Character.isDigit( cur ) && !( cur == '.' ) ) {
					break;
				}

				++idx;

				if ( idx == program.length() ) {
					return idx;
				}
			}

			return idx;
		}

		private static int parseIdentifierOrReserved( int idx, String program ) {
			while ( true ) {
				if ( idx >= program.length() ) {
					return idx;
				}
				char cur = program.charAt( idx );

				if ( !Character.isAlphabetic( cur ) && !Character.isDigit( cur ) && cur != '_' ) {
					break;
				}
				
				++idx;
			}

			return idx;
		}

		private static int lexComment( int idx, String program ) {
			while ( charAt( idx, program ) != '}' ) {
				++idx;
			}

			return idx + 1;
		}

		private static char charAt( int idx, String program ) {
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
