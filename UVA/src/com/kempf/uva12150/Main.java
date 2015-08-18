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
		boolean[] occupied = new boolean[ N ];
		int left = 0;
		int right = cars.length - 1;
		boolean setPole = true;

		for ( Car car : cars ) {
			int gl = car.delta;

			if ( gl > 0 ) {
				if ( gl >= N ) {
					setPole = false;
					break;
				} else {
					boolean foundSpot = false;

					for ( int idx = N - 1; idx - gl >= 0; --idx ) {
						if ( pole[idx] == 0 && !occupied[idx - gl] ) {
							foundSpot = true;
							pole[idx] = car.num;
							occupied[idx - gl] = true;
							break;
						}
					}

					if ( !foundSpot ) {
						setPole = false;
						break;
					}
				}
			} else if ( gl < 0 ) {
				if ( Math.abs( gl ) >= N ) {
					setPole = false;
					break;
				} else {
					boolean foundSpot = false;

					for ( int idx = 0; idx < N + gl; ++idx ) {
						if ( pole[idx] == 0 && !occupied[idx + Math.abs( gl )] ) {
							foundSpot = true;
							pole[idx] = car.num;
							occupied[idx + Math.abs( gl )] = true;
							break;
						}
					}

					if ( !foundSpot ) {
						setPole = false;
						break;
					}
				}
			} else {
				for ( int idx = 0; idx < N; ++idx ) {
					if ( pole[idx] == 0 ) {
						pole[idx] = car.num;
						break;
					}
				}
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
