package com.kempf.uva10701;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );
	private int preidx;

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();

		for ( int i = 0; i < cases; ++i ) {
			reader.nextInt();
			preidx = 0;
			Node root = new Node();
			order( root, reader.next(), reader.next() );
			postorder( root );
			buffer.append( '\n' );
		}

		System.out.print( buffer );
	}

	private void postorder( Node root ) {
		if ( root.left != null ) {
			postorder( root.left );
		}

		if ( root.right != null ) {
			postorder( root.right );
		}

		buffer.append( root.c );
	}

	private void order( Node root, String preorder, String inorder ) {
		if ( preidx < preorder.length() ) {
			root.c = preorder.charAt( preidx++ );
			int ridx = inorder.indexOf( root.c );

			if ( ridx > 0 ) {
				root.left = new Node();
				order( root.left, preorder, inorder.substring( 0, ridx ) );
			}

			if ( ridx + 1 < inorder.length() ) {
				root.right = new Node();
				order( root.right, preorder, inorder.substring( ridx + 1 ) );
			}
		}
	}

	private static class Node {
		private char c;
		private Node left;
		private Node right;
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
		new Main().solve();
	}

}
