package com.kempf.uva433;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {
	private StringBuilder aux = new StringBuilder( 128 );
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();

		for ( int i = 0; i < cases; ++i ) {
			byte[][] grid = loadGrid( reader );
			AcctParseResult result = classify( grid );

			if ( result.failure() ) {
				buffer.append( "failure\n" );
			} else if ( result.clean() ) {
				if ( valid( result.acct ) ) {
					appendNum( result.acct, buffer );
				} else {
					morph( result );
				}
			} else {
				replaceBadNum( result, grid );
			}
		}

		System.out.print( buffer );
	}

	private void replaceBadNum( AcctParseResult result, byte[][] grid ) {
		int possibles = 0;
		int adjIdx = result.rawGarbledResult / 3;

		for ( Digit pos : Digit.values() ) {
			if ( Digit.consistentWith( pos, grid, result.rawGarbledResult ) ) {
				result.acct[adjIdx] = pos;

				if ( valid( result.acct ) ) {
					++possibles;

					if ( possibles == 1 ) {
						aux.setLength( 0 );
						appendNum( result.acct, aux );
					}
				}
			}
		}

		processPossibles( possibles );
	}

	private void processPossibles( int possibles ) {
		if ( possibles == 0 ) {
			buffer.append( "failure\n" );
		} else if ( possibles > 1 ) {
			buffer.append( "ambiguous\n" );
		} else {
			buffer.append( aux.toString() );
		}
	}

	private void morph( AcctParseResult result ) {
		int possibles = 0;

		for ( int j = 0; j < result.acct.length; ++j ) {
			Digit copy = result.acct[j];

			for ( Digit morph : Digit.morphables( copy ) ) {
				result.acct[j] = morph;

				if ( valid( result.acct ) ) {
					++possibles;

					if ( possibles == 1 ) {
						aux.setLength( 0 );
						appendNum( result.acct, aux );
					}
				}
			}

			result.acct[j] = copy;
		}

		processPossibles( possibles );
	}

	private void appendNum( Digit[] digs, StringBuilder buffer ) {
		for ( int i = 0; i < digs.length; ++i ) {
			buffer.append( digs[i].val );
		}

		buffer.append( '\n' );
	}

	private boolean valid( Digit[] digs ) {
		int num = digs[0].val * 9;
		int mult = 8;

		for ( int i = 1; i < digs.length; ++i ) {
			num += mult * digs[i].val;
			--mult;
		}

		return num % 11 == 0;
	}

	private AcctParseResult classify( byte[][] grid ) {
		AcctParseResult parseResult = new AcctParseResult();

		for ( int c = 0; c < 27; c += 3 ) {
			Digit next = Digit.classify( grid, c );

			if ( next == null ) {
				++parseResult.garbledCount;
				parseResult.rawGarbledResult = c;
			} else {
				parseResult.acct[c / 3] = next;
			}
		}

		return parseResult;
	}

	private byte[][] loadGrid( InputReader reader ) throws IOException {
		byte[][] grid = new byte[ 3 ][ 27 ];

		for ( int i = 0; i < 3; ++i ) {
			char[] line = reader.readln().toCharArray();

			for ( int j = 0; j < 27; ++j ) {
				if ( j < line.length ) {
					grid[i][j] = (byte) ( line[j] != ' ' ? 1 : 0 );
				} else {
					grid[i][j] = 0;
				}
			}
		}

		return grid;
	}

	protected static class AcctParseResult {
		private int garbledCount;
		private Digit[] acct = new Digit[ 9 ];
		private int rawGarbledResult;

		public boolean clean() {
			return garbledCount == 0;
		}

		public boolean failure() {
			return garbledCount > 1;
		}

	}

	protected static enum Digit {
		One(
				new byte[][] { new byte[] { 0, 0, 0 }, new byte[] { 0, 0, 1 }, new byte[] { 0, 0, 1 } },
				1 ),
		Two(
				new byte[][] { new byte[] { 0, 1, 0 }, new byte[] { 0, 1, 1 }, new byte[] { 1, 1, 0 } },
				2 ),
		Three(
				new byte[][] { new byte[] { 0, 1, 0 }, new byte[] { 0, 1, 1 }, new byte[] { 0, 1, 1 } },
				3 ),
		Four(
				new byte[][] { new byte[] { 0, 0, 0 }, new byte[] { 1, 1, 1 }, new byte[] { 0, 0, 1 } },
				4 ),
		Five(
				new byte[][] { new byte[] { 0, 1, 0 }, new byte[] { 1, 1, 0 }, new byte[] { 0, 1, 1 } },
				5 ),
		Six(
				new byte[][] { new byte[] { 0, 1, 0 }, new byte[] { 1, 1, 0 }, new byte[] { 1, 1, 1 } },
				6 ),
		Seven(
				new byte[][] { new byte[] { 0, 1, 0 }, new byte[] { 0, 0, 1 }, new byte[] { 0, 0, 1 } },
				7 ),
		Eight(
				new byte[][] { new byte[] { 0, 1, 0 }, new byte[] { 1, 1, 1 }, new byte[] { 1, 1, 1 } },
				8 ),
		Nine(
				new byte[][] { new byte[] { 0, 1, 0 }, new byte[] { 1, 1, 1 }, new byte[] { 0, 1, 1 } },
				9 ),
		Zero(
				new byte[][] { new byte[] { 0, 1, 0 }, new byte[] { 1, 0, 1 }, new byte[] { 1, 1, 1 } },
				0 );

		public static boolean consistentWith( Digit dig, byte[][] grid, int startCol ) {
			for ( int r = 0; r < 3; ++r ) {
				for ( int c = 0; c < 3; ++c ) {
					if ( dig.grid[r][c] == 0 && grid[r][startCol + c] == 1 ) {
						return false;
					}
				}
			}

			return true;
		}

		public static Digit classify( byte[][] grid, int startCol ) {
			for ( Digit candidate : Digit.values() ) {
				if ( matchingGrid( candidate, grid, startCol ) ) {
					return candidate;
				}
			}

			return null;
		}

		private static boolean matchingGrid( Digit digit, byte[][] grid, int startCol ) {
			for ( int r = 0; r < 3; ++r ) {
				for ( int c = 0; c < 3; ++c ) {
					if ( digit.grid[r][c] != grid[r][startCol + c] ) {
						return false;
					}
				}
			}

			return true;
		}

		public static Digit[] morphables( Digit dig ) {
			return MORPHABLES[dig.ordinal()];
		}

		public byte[][] getGrid() {
			return grid;
		}

		public int getVal() {
			return val;
		}

		private byte[][] grid;
		private int val;

		private Digit( byte[][] grid, int val ) {
			this.grid = grid;
			this.val = val;
		}

		private static final Digit[][] MORPHABLES = new Digit[][] { new Digit[] { One, Three, Four, Seven, Eight, Nine, Zero },
				new Digit[] { Two, Eight }, new Digit[] { Three, Eight, Nine }, new Digit[] { Four, Eight, Nine },
				new Digit[] { Five, Six, Eight, Nine }, new Digit[] { Six, Eight }, new Digit[] { Seven, Three, Eight, Nine, Zero },
				new Digit[] { Eight }, new Digit[] { Nine, Eight }, new Digit[] { Zero, Eight } };
	}

	static class InputReader {
		private BufferedReader reader;
		private StringTokenizer tokenizer;

		public InputReader( InputStream stream ) {
			reader = new BufferedReader( new InputStreamReader( stream ) );
			tokenizer = null;
		}

		public String readln() throws IOException {
			return reader.readLine();
		}

		public String next() {
			while ( tokenizer == null || !tokenizer.hasMoreTokens() ) {
				try {
					tokenizer = new StringTokenizer( reader.readLine() );
				} catch ( Throwable e ) {
					return null;
				}

			}

			return tokenizer.nextToken();
		}

		public double nextDouble() {
			String next = next();

			if ( next == null ) {
				return -1;
			}

			return Double.parseDouble( next );
		}

		public int nextInt() {
			String next = next();

			if ( next == null ) {
				return -1;
			}

			return Integer.parseInt( next );
		}
	}

	static class FastIntInputReader {
		private BufferedReader reader;
		private int idx;
		private String next;
		private int len;

		public FastIntInputReader( InputStream stream ) {
			reader = new BufferedReader( new InputStreamReader( stream ) );
		}

		public void next() throws IOException {
			next = reader.readLine().trim();
			idx = 0;
			len = next.length();
		}

		public int nextInt() throws IOException {
			if ( next == null || idx >= len ) {
				next();
			}

			while ( idx < len && next.charAt( idx ) == ' ' ) {
				++idx;
			}

			int num = 0;
			char ch;
			boolean neg = false;
			while ( idx < len && ( ch = next.charAt( idx ) ) != ' ' ) {
				if ( ch == '-' ) {
					neg = true;
				} else {
					num *= 10;
					num += ch - 48;
				}

				++idx;
			}

			return neg ? -num : num;
		}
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
