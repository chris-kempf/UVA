package com.kempf.uva12195;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		String composition;

		while ( ( composition = Main.readln() ) != null ) {
			composition = composition.trim();

			if ( "*".equals( composition ) ) {
				break;
			}

			int properMeasures = 0;
			Fraction measure = null;
			for ( char c : composition.toCharArray() ) {
				if ( c == '/' ) {
					if ( measure != null ) {
						if ( measure.num == 64 ) {
							++properMeasures;
						}

						measure = null;
					}
				} else {
					Duration duration = Duration.valueOf( c + "" );

					if ( measure == null ) {
						measure = new Fraction( duration.frac.num, duration.frac.denom );
					} else {
						measure = measure.add( duration.frac );
					}
				}
			}

			System.out.println( properMeasures );
		}
	}

	private static class Fraction {
		private int num;
		private int denom;

		public Fraction( int num, int denom ) {
			this.num = num;
			this.denom = denom;

			normalizeDenom();
		}

		public Fraction add( Fraction other ) {
			return new Fraction( num + other.num, denom );
		}

		private void normalizeDenom() {
			int mult = 64 / denom;

			num *= mult;
			denom *= mult;
		}

	}

	private static enum Duration {
		W(
				new Fraction( 1, 1 ) ),
		H(
				new Fraction( 1, 2 ) ),
		Q(
				new Fraction( 1, 4 ) ),
		E(
				new Fraction( 1, 8 ) ),
		S(
				new Fraction( 1, 16 ) ),
		T(
				new Fraction( 1, 32 ) ),
		X(
				new Fraction( 1, 64 ) );

		private Fraction frac;

		private Duration( Fraction frac ) {
			this.frac = frac;
		}
	}

	private static BufferedReader br = new BufferedReader( new InputStreamReader( System.in ), 65536 );

	static String readln() throws IOException {
		return br.readLine();
	}

	static class InputReader {
		private BufferedReader reader;
		private StringTokenizer tokenizer;

		public InputReader( InputStream stream ) {
			reader = new BufferedReader( new InputStreamReader( stream ) );
			tokenizer = null;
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
