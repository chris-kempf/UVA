package com.kempf.algo.worldcode.week24.D;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.StringTokenizer;

public class SolutionTest {

	private static final char[] alpha = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz1234567890-=!@#$%^&*()_+<>?:{}[];',./'".toCharArray();
	private static Map<Integer, Character> idxToChar = new HashMap<Integer, Character>();
	private static Map<Character, Integer> charToIdx = new HashMap<Character, Integer>();
	private static Set<Long> pow = new HashSet<Long>();

	static {
		long p2 = 2;
		for ( int i = 0; i < 60; ++i ) {
			pow.add( p2 );
			p2 *= 2;
		}
	}

	static {
		for ( int i = 0; i < alpha.length; ++i ) {
			idxToChar.put( i, alpha[i] );
			charToIdx.put( alpha[i], i );
		}
	}

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );

		int cols = reader.nextInt();
		long rows = reader.nextLong();

		String[] ns = new String[ cols ];
		for ( int i = 0; i < cols; ++i ) {
			ns[i] = String.valueOf( alpha[i] );
		}

		for ( int r = 1; r < rows; ++r ) {
			String[] temp = new String[ cols ];
			for ( int c = 0; c < cols; ++c ) {
				if ( c == cols - 1 ) {
					temp[c] = ns[c] + ns[0];
				} else {
					temp[c] = ns[c] + ns[c + 1];
				}
			}

			ns = removeEvens( temp );
			print( ns );
		}
	}

	private String[] removeEvens( String[] s ) {
		String[] evs = new String[ s.length ];
		StringBuilder buffer = new StringBuilder( 26 );

		for ( int j = 0; j < s.length; ++j ) {
			buffer.setLength( 0 );
			int[] cts = count( s[j] );

			for ( int i = 0; i < cts.length; ++i ) {
				if ( cts[i] > 0 && cts[i] % 2 != 0 ) {
					buffer.append( idxToChar.get( i ) );
				}
			}

			evs[j] = buffer.toString();
		}

		return evs;
	}

	private int[] count( String s ) {
		int[] cts = new int[ 130 ];

		for ( int i = 0; i < s.length(); ++i ) {
			++cts[charToIdx.get( s.charAt( i ) )];
		}

		return cts;
		//		for ( int i = 0; i < cts.length; ++i ) {
		//			if ( cts[i] > 0 ) {
		//				System.out.print( "" + (char) ( i + 'A' ) + cts[i] );
		//			}
		//		}
	}

	private void print( String[] ns ) {
		for ( int i = 0; i < ns.length; ++i ) {
			if ( i > 0 ) {
				System.out.print( " " );
			}
			System.out.print( ns[i] );
		}

		System.out.println();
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
		new SolutionTest().solve();
	}

}
