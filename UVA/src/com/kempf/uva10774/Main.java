package com.kempf.uva10774;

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
			int n = reader.nextInt();

			int round = 0;
			while ( true ) {
				++round;

				CircularList ring = new CircularList( n );
				while ( ring.size() > 1 ) {
					ring.advance();
				}

				if ( ring.walker.n == n ) {
					break;
				} else {
					n = ring.walker.n;
				}
			}

			buffer.append( "Case " ).append( i ).append( ": " ).append( round - 1 == 0 ? 1 : round - 1 ).append( ' ' ).append( n ).append( '\n' );
		}

		System.out.print( buffer );
	}

	private static class CircularList {
		private Node root;
		private Node walker;
		private int size;
		private Node temp;

		public CircularList( int N ) {
			init( N );

			size = N;
			walker = root;
		}

		public int size() {
			return size;
		}

		public void advance() {
			temp = walker.next.next;
			walker.next = temp;
			walker = walker.next;
			--size;
		}

		private void init( int N ) {
			root = new Node( 1 );
			Node cur = root;

			for ( int i = 2; i <= N; ++i ) {
				Node next = new Node( i );
				cur.next = next;
				cur = next;
			}

			cur.next = root;
		}

		private class Node {
			private int n;
			private Node next;

			public Node( int n ) {
				this.n = n;
			}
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

		public int nextInt() {
			String next = next();

			if ( next == null ) {
				return -1;
			}

			return Integer.parseInt( next );
		}

		public long nextLong() {
			String next = next();

			if ( next == null ) {
				return 0;
			}

			return Long.parseLong( next );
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
		new Main().solve();
	}

}
