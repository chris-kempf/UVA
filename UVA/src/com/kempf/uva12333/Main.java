package com.kempf.uva12333;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.math.BigInteger;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		FiboTrie fib = fib();
		int cases = reader.nextInt();

		for ( int i = 1; i <= cases; ++i ) {
			buffer.append( "Case #" ).append( i ).append( ": " ).append( fib.firstFib( reader.readln().trim() ) ).append( '\n' );
		}

		System.out.print( buffer );
	}

	private FiboTrie fib() {
		FiboTrie fibbie = new FiboTrie();
		fibbie.addFib( "1", 0 );

		BigInteger f_1 = BigInteger.ONE;
		BigInteger f_2 = BigInteger.ONE;

		System.out.print( "\"1\"" + "," + "\"1\"" );
		int chars = 2;
		for ( int fidx = 2; fidx <= 100000; ++fidx ) {
			BigInteger fib = f_1.add( f_2 );
			String fibs = fib.toString();

			if ( fibs.length() > 40 ) {
				fibs = fibs.substring( 0, 40 );
			}

			chars += fibs.length();
			System.out.print( ",\"" + fibs + "\"" );
			if ( chars >= 300 ) {
				System.out.println();
				chars = 0;
			}
			//			fibbie.addFib( fibs, fidx );
			f_1 = f_2;
			f_2 = fib;
		}

		return fibbie;
	}

	private static class FiboTrie {
		private TrieNode root = new TrieNode();

		public void addFib( String fibo, int fidx ) {
			add( root, fibo.length(), fibo, 0, fidx );
		}

		public int firstFib( String fibo ) {
			int idx = -1;
			TrieNode next = root.nodes[fibo.charAt( 0 ) - '0'];

			for ( int i = 1, len = fibo.length(); i < len; ++i ) {
				next = next.nodes[fibo.charAt( i ) - '0'];

				if ( next == null ) {
					break;
				} else {
					idx = next.idx;
				}
			}

			return idx;
		}

		private void add( TrieNode root, int len, String fibo, int idx, int fidx ) {
			while ( idx < len ) {
				TrieNode nextRoot = null;
				int tidx = fibo.charAt( idx ) - '0';

				if ( root.nodes[tidx] == null ) {
					nextRoot = root.nodes[tidx] = new TrieNode();
					nextRoot.idx = fidx;
				} else {
					nextRoot = root.nodes[tidx];
				}

				root = nextRoot;
				++idx;
			}
		}

		private static class TrieNode {
			private int idx;
			private TrieNode[] nodes = new TrieNode[ 10 ];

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
		new Main().solve();
	}

}
