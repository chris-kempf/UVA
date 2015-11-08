package com.kempf.uva11715;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );
	private double[] args = new double[ 3 ];

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int caseid = 1;
		int N;

		while ( ( N = reader.nextInt() ) != 0 ) {
			for ( int i = 0; i < args.length; ++i ) {
				args[i] = reader.nextDouble();
			}

			buffer.append( "Case " ).append( caseid++ ).append( ": " );
			switch ( N ) {
				case 1 :
					solve1();
					break;
				case 2 :
					solve2();
					break;
				case 3 :
					solve3();
					break;
				case 4 :
					solve4();
					break;
			}
		}

		System.out.print( buffer );
	}

	private double quadratic( double a, double b, double c ) {
		double descriminant = Math.sqrt( b * b - 4.0 * a * c );
		return ( -b + descriminant ) / ( 2.0 * a );
	}

	private void solve4() {
		double u = Math.sqrt( ( args[0] * args[0] ) - 2.0 * args[1] * args[2] );
		double t = ( args[0] - u ) / args[1];
		buffer.append( String.format( "%.3f %.3f\n", u, t ) );
	}

	private void solve3() {
		double a = 0.5 * args[1];
		double b = args[0];
		double c = -args[2];

		double t = quadratic( a, b, c );
		double v = args[0] + args[1] * t;
		buffer.append( String.format( "%.3f %.3f\n", v, t ) );
	}

	private void solve2() {
		double t = ( args[1] - args[0] ) / args[2];
		double ds = args[0] * t + 0.5 * args[2] * t * t;
		buffer.append( String.format( "%.3f %.3f\n", ds, t ) );
	}

	private void solve1() {
		double a = ( args[1] - args[0] ) / args[2];
		double ds = args[0] * args[2] + 0.5 * a * args[2] * args[2];
		buffer.append( String.format( "%.3f %.3f\n", ds, a ) );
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
