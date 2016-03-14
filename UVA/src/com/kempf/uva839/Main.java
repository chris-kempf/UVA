package com.kempf.uva839;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {
	private InputReader reader;
	private StringBuilder buffer = new StringBuilder( 16384 );
	private boolean balanced;

	void solve() throws IOException {
		reader = new InputReader( System.in );
		int cases = Integer.parseInt( reader.readln().trim() );
		reader.readln();

		for ( int i = 0; i < cases; ++i ) {
			if ( i > 0 ) {
				buffer.append( '\n' );
			}

			MobileNode root = new MobileNode();
			build( root );

			balanced = true;
			checkBalance( root );

			buffer.append( balanced ? "YES" : "NO" ).append( '\n' );
			reader.readln();
		}

		System.out.print( buffer );
	}

	private void checkBalance( MobileNode root ) {
		if ( root.balanced() ) {
			if ( root.left != null ) {
				checkBalance( root.left );
			}

			if ( root.right != null ) {
				checkBalance( root.right );
			}
		} else {
			balanced = false;
		}
	}

	private void build( MobileNode root ) throws IOException {
		int[] desc = next();

		if ( MobileConst.isTerminal( desc ) ) {
			root.distLeft = MobileConst.get( MobileConst.DLeft, desc );
			root.weightLeft = MobileConst.get( MobileConst.WLeft, desc );
			root.distRight = MobileConst.get( MobileConst.DRight, desc );
			root.weightRight = MobileConst.get( MobileConst.WRight, desc );
		}

		if ( MobileConst.get( MobileConst.WLeft, desc ) == 0 ) {
			root.distRight = MobileConst.get( MobileConst.DRight, desc );
			root.distLeft = MobileConst.get( MobileConst.DLeft, desc );
			root.weightRight = MobileConst.get( MobileConst.WRight, desc );

			MobileNode left = new MobileNode();
			root.left = left;
			build( left );
		}
		
		if ( MobileConst.get( MobileConst.WRight, desc ) == 0 ) {
			root.distLeft = MobileConst.get( MobileConst.DLeft, desc );
			root.weightLeft = MobileConst.get( MobileConst.WLeft, desc );
			root.distRight = MobileConst.get( MobileConst.DRight, desc );

			MobileNode right = new MobileNode();
			root.right = right;
			build( right );
		}
	}

	private int[] next() throws IOException {
		String line = reader.readln();

		if ( line == null || line.isEmpty() ) {
			return null;
		}

		int[] mob = new int[ 4 ];
		int idx = 0;
		for ( String s : line.split( "\\s+" ) ) {
			mob[idx++] = Integer.parseInt( s );
		}

		return mob;
	}

	private static class MobileNode {
		private int distLeft;
		private MobileNode left;
		private int weightLeft;
		private int distRight;
		private MobileNode right;
		private int weightRight;

		public boolean balanced() {
			int wl = weightLeft();
			int wr = weightRight();
			return wl * distLeft == wr * distRight;
		}

		public int weightRight() {
			if ( right == null ) {
				return weightRight;
			} else {
				return right.weight();
			}
		}

		public int weightLeft() {
			if ( left == null ) {
				return weightLeft;
			} else {
				return left.weight();
			}
		}

		public int weight() {
			int weight = 0;

			if ( left == null ) {
				weight += weightLeft;
			} else {
				weight += left.weight();
			}

			if ( right == null ) {
				weight += weightRight;
			} else {
				weight += right.weight();
			}

			return weight;
		}

	}

	private static enum MobileConst {
		WLeft, DLeft, WRight, DRight;

		public static int get( MobileConst con, int[] desc ) {
			return desc[con.ordinal()];
		}

		public static boolean isTerminal( int[] desc ) {
			return get( WLeft, desc ) != 0 && get( WRight, desc ) != 0;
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
