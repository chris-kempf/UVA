package com.kempf.uva10693;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main2 {
	private static final double EPS = 1e-9;
	private static final double HOUR = 60 * 60;
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );

		while ( true ) {
			int L = reader.nextInt();
			int f = reader.nextInt();

			if ( L == 0 && f == 0 ) {
				break;
			}

			findTraffic( L, f );
		}

		System.out.print( buffer );
	}

	private void findTraffic( double L, double f ) {
		double left = 0.0;
		double right = Math.pow( Math.max( L, f ), 2.0 );
		double mid = 0.0;
		double mvol = 0.0;

		while ( true ) {
			mid = ( left + right ) / 2.0;
			mvol = volume( L, ( mid * mid ) / ( 2.0 * f ), mid );

			double leftHalf = ( left + mid ) / 2.0;
			double leftVol = volume( L, ( leftHalf * leftHalf ) / ( 2.0 * f ), leftHalf );

			double rightHalf = ( right + mid ) / 2.0;
			double rightVol = volume( L, ( rightHalf * rightHalf ) / ( 2.0 * f ), rightHalf );

			if ( withinTolerance( mid, leftHalf, rightHalf ) ) {
				break;
			} else {
				if ( rightVol > mvol ) {
					left = mid;
				} else if ( leftVol > mvol ) {
					right = mid;
				} else {
					double dist = rightHalf - mid;
					left = mid - dist / 2.0;
					right = mid + dist / 2.0;
				}
			}
		}

		buffer.append( String.format( "%.8f %.8f%n", mid, mvol ) );
	}

	private boolean withinTolerance( double a, double b, double c ) {
		return Math.abs( a - b ) < EPS && Math.abs( a - c ) < EPS && Math.abs( b - c ) < EPS;
	}

	private double volume( double L, double d, double v ) {
		double dist = v * HOUR;
		double carChunk = L + d;

		double raw = dist / carChunk;
		double whole = Math.floor( raw );

		double lastSegment = raw - whole;
		if ( lastSegment > L ) {
			return whole + 1.0;
		}

		return raw;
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

	public static void main( String args[] ) throws IOException {
		new Main2().solve();
	}

}
