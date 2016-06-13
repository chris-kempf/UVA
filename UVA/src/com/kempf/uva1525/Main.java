package com.kempf.uva1525;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Stack;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		String next;
		boolean done = false;

		while ( !done ) {
			Stack<String> tree = new Stack<String>();

			while ( !( next = reader.next() ).equals( "*" ) ) {
				if ( "$".equals( next ) ) {
					done = true;
					break;
				}

				tree.push( next );
			}

			recoverTree( tree );
		}

		System.out.print( buffer );
	}

	private void recoverTree( Stack<String> tree ) {
		BT bt = new BT( tree.pop().charAt( 0 ) );

		while ( !tree.isEmpty() ) {
			for ( char c : tree.pop().toCharArray() ) {
				bt.add( c );
			}
		}

		bt.preorder( buffer );
		buffer.append( '\n' );
	}

	private static class BT {
		private Node root;

		public BT( char root ) {
			this.root = new Node( root );
		}

		public void add( char c ) {
			add( root, c );
		}

		private void add( Node root, char c ) {
			if ( c < root.c ) {
				if ( root.left == null ) {
					Node cnode = new Node( c );
					root.left = cnode;
				} else {
					add( root.left, c );
				}
			} else {
				if ( root.right == null ) {
					Node cnode = new Node( c );
					root.right = cnode;
				} else {
					add( root.right, c );
				}
			}
		}

		public void preorder( StringBuilder buffer ) {
			preorder( root, buffer );
		}

		private void preorder( Node root, StringBuilder buffer ) {
			if ( root != null ) {
				buffer.append( root.c );
				preorder( root.left, buffer );
				preorder( root.right, buffer );
			}
		}

		private static class Node {
			private char c;
			private Node left;
			private Node right;

			public Node( char c ) {
				this.c = c;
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
