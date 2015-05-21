package com.kempf.uva256;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.StringTokenizer;

class Main {

	@SuppressWarnings("rawtypes")
	void solve() throws IOException {
		List[] qs = seed();

		String input;
		while ( ( input = Main.readln() ) != null ) {
			int len = Integer.parseInt( input.trim() );

			for ( int i = 0; i < qs[len].size(); ++i ) {
				System.out.println( qs[len].get( i ) );
			}
		}
	}

	@SuppressWarnings({ "rawtypes", "unchecked" })
	private List[] seed() {
		List[] qs = getLists();

		for ( int left = 0; left <= 9999; ++left ) {
			for ( int right = 0; right <= 9999; ++right ) {
				int mag = Math.max( getMag( left ), getMag( right ) );
				int num = mag * left + right;

				int len = -1;
				if ( ( left + right ) * ( left + right ) == num ) {
					if ( mag == 10 ) {
						len = 1;
					} else if ( mag == 100 ) {
						len = 2;
					} else if ( mag == 1000 ) {
						len = 3;
					} else if ( mag == 10000 ) {
						len = 4;
					}

					if ( len != -1 ) {
						Quirky next = new Quirky( left, right, len );
						if ( !qs[len * 2].contains( next ) ) {
							qs[len * 2].add( next );
						}
					}
				}
			}
		}

		for ( int i = 2; i < 9; i += 2 ) {
			Collections.sort( qs[i] );
		}

		return qs;
	}

	private int getMag( int num ) {
		if ( num < 10 ) {
			return 10;
		} else if ( num < 100 ) {
			return 100;
		} else if ( num < 1000 ) {
			return 1000;
		}

		return 10000;
	}

	@SuppressWarnings({ "rawtypes", "unchecked" })
	private List[] getLists() {
		List[] qs = new List[ 9 ];

		for ( int i = 0; i < qs.length; ++i ) {
			qs[i] = new ArrayList<Quirky>();
		}

		qs[2].add( new Quirky( 0, 0, 1 ) );
		qs[4].add( new Quirky( 0, 0, 2 ) );
		qs[6].add( new Quirky( 0, 0, 3 ) );
		qs[8].add( new Quirky( 0, 0, 4 ) );

		qs[2].add( new Quirky( 0, 1, 1 ) );
		qs[4].add( new Quirky( 0, 1, 2 ) );
		qs[6].add( new Quirky( 0, 1, 3 ) );
		qs[8].add( new Quirky( 0, 1, 4 ) );

		return qs;
	}

	private static class Quirky implements Comparable<Quirky> {
		private int a;
		private int b;
		private int len;

		public Quirky( int a, int b, int len ) {
			this.a = a;
			this.b = b;
			this.len = len;
		}

		@Override
		public int hashCode() {
			final int prime = 31;
			int result = 1;
			result = prime * result + a;
			result = prime * result + b;
			result = prime * result + len;
			return result;
		}

		@Override
		public boolean equals( Object obj ) {
			if ( this == obj ) {
				return true;
			}
			if ( obj == null ) {
				return false;
			}
			if ( getClass() != obj.getClass() ) {
				return false;
			}
			Quirky other = (Quirky) obj;
			if ( a != other.a ) {
				return false;
			}
			if ( b != other.b ) {
				return false;
			}
			if ( len != other.len ) {
				return false;
			}
			return true;
		}

		@Override
		public String toString() {
			return String.format( "%s%s", packZeros( a ), packZeros( b ) );
		}

		private String packZeros( int num ) {
			String numStr = String.valueOf( num );

			while ( numStr.length() < len ) {
				numStr = '0' + numStr;
			}

			return numStr;
		}

		@Override
		public int compareTo( Quirky o ) {
			int dif = a - o.a;

			if ( dif != 0 ) {
				return dif;
			}

			return b - o.b;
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
