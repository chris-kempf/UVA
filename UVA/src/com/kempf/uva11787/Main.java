package com.kempf.uva11787;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {
	private static final String ERROR = "error";

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();

		for ( int i = 0; i < cases; ++i ) {
			NumericHieroglyph hiero = new NumericHieroglyph( reader.next() );

			if ( hiero.isValid() ) {
				System.out.println( hiero.getValue() );
			} else {
				System.out.println( ERROR );
			}
		}
	}

	public static class NumericHieroglyph {
		private boolean valid;
		private int value;

		public NumericHieroglyph( String hiero ) {
			init( hiero.toCharArray() );
		}

		public boolean isValid() {
			return valid;
		}

		public int getValue() {
			return value;
		}

		private void init( char[] hiero ) {
			Hieroglyph[] glyph = parse( hiero );

			if ( !meetsMaxNumeralOccRequirement( glyph ) ) {
				return;
			}

			if ( isNonIncreasing( glyph ) || isNonDecreasing( glyph ) ) {
				calc( glyph );
				valid = true;
			}
		}

		private void calc( Hieroglyph[] glyph ) {
			for ( Hieroglyph hiero : glyph ) {
				value += hiero.getValue();
			}
		}

		private boolean isNonIncreasing( Hieroglyph[] glyph ) {
			for ( int i = 0; i < glyph.length - 1; ++i ) {
				if ( glyph[i + 1].getValue() > glyph[i].getValue() ) {
					return false;
				}
			}

			return true;
		}

		private boolean isNonDecreasing( Hieroglyph[] glyph ) {
			for ( int i = 0; i < glyph.length - 1; ++i ) {
				if ( glyph[i + 1].getValue() < glyph[i].getValue() ) {
					return false;
				}
			}

			return true;
		}

		private Hieroglyph[] parse( char[] hiero ) {
			Hieroglyph[] glyph = new Hieroglyph[ hiero.length ];

			for ( int i = 0; i < hiero.length; ++i ) {
				glyph[i] = Hieroglyph.fromNumeral( hiero[i] );
			}

			return glyph;
		}

		private boolean meetsMaxNumeralOccRequirement( Hieroglyph[] glyph ) {
			int[] occs = new int[ Hieroglyph.values().length ];

			for ( Hieroglyph hiero : glyph ) {
				++occs[hiero.ordinal()];

				if ( occs[hiero.ordinal()] > 9 ) {
					return false;
				}
			}

			return true;
		}

	}

	public static enum Hieroglyph {
		B(
				1 ),
		U(
				10 ),
		S(
				100 ),
		P(
				1000 ),
		F(
				10000 ),
		T(
				100000 ),
		M(
				1000000 );

		public static Hieroglyph fromNumeral( char num ) {
			switch ( num ) {
				case 'B' :
					return B;
				case 'U' :
					return U;
				case 'S' :
					return S;
				case 'P' :
					return P;
				case 'F' :
					return F;
				case 'T' :
					return T;
				default:
					return M;
			}
		}

		public int getValue() {
			return value;
		}

		private int value;

		private Hieroglyph( int value ) {
			this.value = value;
		}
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

		public int nextInt() {
			String next = next();

			if ( next == null ) {
				return -1;
			}

			return Integer.parseInt( next );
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
