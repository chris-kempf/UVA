package com.kempf.algo.worldcode.sears.D;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.StringTokenizer;

public class Solution2 {
	private Map<Key, Integer> ans = new HashMap<Key, Integer>();
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int N = reader.nextInt();
		int Q = reader.nextInt();

		int[] ns = new int[ N ];
		for ( int n = 0; n < N; ++n ) {
			ns[n] = reader.nextInt();
		}

		Key k = new Key( 0, 0 );
		for ( int q = 0; q < Q; ++q ) {
			int left = reader.nextInt() - 1;
			int right = reader.nextInt() - 1;

			if ( right - left == 0 ) {
				buffer.append( 1 ).append( '\n' );
			} else {
				k.s = left;
				k.e = right;
				Integer a = ans.get( k );

				if ( a != null ) {
					buffer.append( a ).append( '\n' );
				} else {
					int[] aux = new int[ right - left + 1 ];
					for ( int i = left; i <= right; ++i ) {
						aux[i - left] = ns[i];
					}

					Arrays.sort( aux );
					int comps = 1;
					for ( int i = 0; i < aux.length - 1; ++i ) {
						if ( aux[i + 1] != aux[i] + 1 ) {
							++comps;
						}
					}
					
					ans.put( new Key( left, right ), comps );
					buffer.append( comps ).append( '\n' );
				}
			}
		}

		System.out.print( buffer );
	}

	private static class Key {
		private int s;
		private int e;

		public Key( int s, int e ) {
			this.s = s;
			this.e = e;
		}

		@Override
		public int hashCode() {
			final int prime = 31;
			int result = 1;
			result = prime * result + e;
			result = prime * result + s;
			return result;
		}

		@Override
		public boolean equals( Object obj ) {
			if ( this == obj )
				return true;
			if ( obj == null )
				return false;
			if ( getClass() != obj.getClass() )
				return false;
			Key other = (Key) obj;
			if ( e != other.e )
				return false;
			if ( s != other.s )
				return false;
			return true;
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
		new Solution2().solve();
	}

}
