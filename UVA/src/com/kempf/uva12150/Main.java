package com.kempf.uva12150;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		StringBuilder buffer = new StringBuilder( 8096 );
		FastIntInputReader reader = new FastIntInputReader( System.in );
		int N;

		while ( ( N = reader.nextInt() ) != 0 ) {
			Car[] cars = new Car[ N ];

			for ( int i = 0; i < N; ++i ) {
				cars[i] = new Car( reader );
			}

			Arrays.sort( cars );
			calcPole( cars, N, buffer );
		}

		System.out.print( buffer );
	}

	private void calcPole( Car[] cars, int N, StringBuilder buffer ) {
		int[] pole = new int[ N ];
		int left = 0;
		int right = cars.length - 1;
		boolean setPole = true;

		for ( Car car : cars ) {
			int gl = car.delta;

			if ( gl > 0 ) {
				if ( right >= gl ) {
					pole[right--] = car.num;
				} else {
					setPole = false;
					break;
				}
			} else if ( gl < 0 ) {
				int dif = N - left;

				if ( dif >= Math.abs( gl ) ) {
					pole[left++] = car.num;
				} else {
					setPole = false;
					break;
				}
			} else {
				pole[left++] = car.num;
			}
		}

		if ( setPole ) {
			for ( int i = 0; i < N; ++i ) {
				if ( i > 0 ) {
					buffer.append( ' ' );
				}

				buffer.append( pole[i] );
			}
		} else {
			buffer.append( -1 );
		}

		buffer.append( '\n' );
	}

	private static class Car implements Comparable<Car> {
		private int num;
		private int delta;

		public Car( FastIntInputReader reader ) throws IOException {
			this( reader.nextInt(), reader.nextInt() );
		}

		public Car( int num, int delta ) {
			this.num = num;
			this.delta = delta;
		}

		@Override
		public int compareTo( Car o ) {
			return Math.abs( o.delta ) - Math.abs( delta );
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
