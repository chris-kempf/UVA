package com.kempf.uva11111;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );

		while ( true ) {
			String mat = reader.readln();

			if ( mat == null || mat.equals( "d" ) ) {
				break;
			}

			if ( mat.isEmpty() ) {
				buffer.append( ":-) Matrioshka!\n" );
			} else {
				buffer.append( isDoll( mat ) ? ":-) Matrioshka!" : ":-( Try again." ).append( '\n' );
			}
		}

		System.out.print( buffer );
	}

	private boolean isDoll( String line ) {
		Node root = new Node( Integer.MAX_VALUE, null );
		Node cur = root;
		String[] chunks = line.trim().split( "\\s+" );

		for ( String toy : chunks ) {
			int val = Integer.parseInt( toy );

			if ( val < 0 ) {
				Node next = new Node( -val, cur );
				cur.children.add( next );
				cur = next;
			} else {
				if ( val != cur.size ) {
					return false;
				}

				Node parent = cur.parent;

				//backed all the way up past the root
				if ( parent == null ) {
					return false;
				}
				if ( parent.valueOfChildren() >= parent.size ) {
					return false;
				} else {
					cur = parent;
				}
			}
		}

		return cur.equals( root );
	}

	private static class Node {
		private int size;
		private List<Node> children = new ArrayList<Node>();
		private Node parent;

		public Node( int size, Node parent ) {
			this.size = size;
			this.parent = parent;
		}

		public int valueOfChildren() {
			int sz = 0;

			for ( Node node : children ) {
				sz += node.size;
			}

			return sz;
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
