package com.kempf.uva12720;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Stack;
import java.util.StringTokenizer;

class Main {
	private static final long MOD = 1000000007;
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();
		StringBuilder binBuffer = new StringBuilder( 10000 );

		for ( int i = 1; i <= cases; ++i ) {
			Binary bin = new Binary( reader.readln().trim() );
			binBuffer.setLength( 0 );

			while ( bin.hasNext() ) {
				binBuffer.append( bin.next() );
			}

			buffer.append( "Case #" ).append( i ).append( ": " ).append( getDecimalRep( binBuffer.toString().toCharArray() ) ).append( '\n' );
		}

		System.out.print( buffer );
	}

	private long getDecimalRep( char[] n ) {
		long val = 0;
		long mult = 1;

		for ( int i = n.length - 1; i >= 0; --i ) {
			if ( n[i] == '1' ) {
				val += mult;
				val %= MOD;
			}

			mult <<= 1;
			mult %= MOD;
		}

		return val;
	}

	private static class Binary {
		private Stack<Character> left = new Stack<Character>();
		private Stack<Character> right = new Stack<Character>();

		public Binary( String s ) {
			int mid = s.length() / 2;
			Stack<Character> temp = new Stack<Character>();

			for ( int i = 0, lim = s.length(); i < lim; ++i ) {
				if ( i < mid ) {
					left.push( s.charAt( i ) );
				} else {
					temp.push( s.charAt( i ) );
				}
			}

			while ( !temp.isEmpty() ) {
				right.push( temp.pop() );
			}
		}

		public boolean hasNext() {
			return !( left.isEmpty() && right.isEmpty() );
		}

		public char next() {
			int lsz = left.size();
			int rsz = right.size();

			if ( lsz > rsz ) {
				return left.pop();
			} else if ( rsz > lsz ) {
				return right.pop();
			} else {
				char l = left.peek();
				char r = right.peek();

				if ( l > r ) {
					return left.pop();
				} else if ( r > l ) {
					return right.pop();
				} else {
					return left.pop();
				}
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
