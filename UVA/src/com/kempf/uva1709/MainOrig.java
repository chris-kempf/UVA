package com.kempf.uva1709;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class MainOrig {
	private StringBuilder buffer = new StringBuilder( 8096 );
	private double ak;
	private double ck;

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );

		while ( true ) {
			int p = reader.nextInt();

			if ( p == -1 ) {
				break;
			}

			simulate( p, reader.nextInt(), reader.nextInt(), reader.nextInt(), reader.nextInt(), reader.nextInt() );
		}

		System.out.print( buffer );
	}

	private void simulate( double p, double a, double b, double c, double d, int n ) {
		ak = a + b;
		ck = c + d;
		double p1 = calcPriceAtK( p, a, c );
		double maxLoss = 0.0;
		double maxHigh = p1;
		double maxLow = p1;

		for ( int k = 2; k <= n; ++k ) {
			double next = calcPriceAtK( p, a, c );

			if ( next > maxHigh ) {
				maxHigh = next;
				maxLow = Double.NaN;
			} else if ( !Double.isNaN( maxLow ) && next < maxLow ) {
				maxLow = next;
				double gap = maxHigh - maxLow;

				if ( gap > maxLoss ) {
					maxLoss = gap;
				}
			} else if ( Double.isNaN( maxLow ) ) {
				maxLow = next;
			}
		}

		buffer.append( String.format( "%.6f\n", maxLoss ) );
	}

	private double calcPriceAtK( double p, double a, double c ) {
		ak += a;
		ck += c;
		return p * ( Math.sin( ak ) + Math.cos( ck ) + 2.0 );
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
		MainOrig solver = new MainOrig();

		try {
			solver.solve();
		} catch ( Throwable t ) {
			t.printStackTrace();
		}
	}

}
