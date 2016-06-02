package com.kempf.uva12725;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();

		for ( int i = 1; i <= cases; ++i ) {
			buffer.append( "Case #" ).append( i ).append( ": " );
			double current = reader.nextDouble();
			double desired = reader.nextDouble();
			int taken = reader.nextInt();
			int left = reader.nextInt();

			int totalClasses = taken + left;
			double currentPoints = current * taken;
			double neededPoints = desired * totalClasses;

			double gap = neededPoints - currentPoints;
			double remainingAverage = gap / left;

			if ( remainingAverage > -0.0001 && remainingAverage < 10.0001 ) {
				remainingAverage *= 100.0;
				remainingAverage = Math.round( remainingAverage );
				remainingAverage /= 100.0;
				String av = String.valueOf( remainingAverage );
				if ( av.length() == 1 ) {
					av += ".00";
				} else if ( av.length() == 3 ) {
					av += "0";
				} else if ( av.length() > 4 ) {
					av = av.substring( 0, 4 );
				}

				buffer.append( av );
			} else {
				buffer.append( "Impossible" );
			}

			buffer.append( '\n' );
		}
		System.out.print( buffer );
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

		public long nextLong() {
			String next = next();

			if ( next == null ) {
				return -1;
			}

			return Long.parseLong( next );
		}

		public int nextInt() {
			String next = next();

			if ( next == null ) {
				return -1;
			}

			return Integer.parseInt( next );
		}
	}

	public static void main( String args[] ) throws IOException {
		new Main().solve();
	}

}
