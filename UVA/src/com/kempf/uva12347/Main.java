package com.kempf.uva12347;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );
	private InputReader reader;

	void solve() throws IOException {
		reader = new InputReader( System.in );

		List<Integer> vs = load();
		Node root = new Node( vs.get( 0 ) );
		SplitList split = split( root.val, vs.subList( 1, vs.size() ) );
		root.left = build( root, split.left );
		root.right = build( root, split.right );

		inOrder( root );
		
		System.out.print( buffer );
	}

	private void inOrder( Node root ) {
		if ( root != null ) {
			inOrder( root.left );
		}

		if ( root != null ) {
			inOrder( root.right );
		}

		if ( root != null ) {
			buffer.append( root.val ).append( '\n' );
		}
	}

	private List<Integer> load() {
		List<Integer> vals = new ArrayList<Integer>();
		int N;

		while ( ( N = reader.nextInt() ) != -1 ) {
			vals.add( N );
		}

		return vals;
	}

	private Node build( Node root, List<Integer> vals ) {
		if ( vals.isEmpty() ) {
			return null;
		} else if ( vals.size() == 1 ) {
			Node next = new Node( vals.get( 0 ) );

			if ( next.val > root.val ) {
				root.right = next;
			} else {
				root.left = next;
			}

			return next;
		} else {
			int v = vals.get( 0 );
			SplitList split = split( v, vals.subList( 1, vals.size() ) );
			Node next = new Node( v );

			next.left = build( next, split.left );
			next.right = build( next, split.right );
			return next;
		}
	}

	private SplitList split( int N, List<Integer> list ) {
		int splitIdx = -1;

		for ( int i = 0, lim = list.size(); i < lim; ++i ) {
			if ( list.get( i ) > N ) {
				break;
			} else {
				splitIdx = i;
			}
		}

		if ( splitIdx < 0 ) {
			return new SplitList( new ArrayList<Integer>(), list.subList( 0, list.size() ) );
		} else if ( splitIdx == list.size() - 1 ) {
			return new SplitList( list.subList( 0, list.size() ), new ArrayList<Integer>() );
		} else {
			return new SplitList( list.subList( 0, splitIdx + 1 ), list.subList( splitIdx + 1, list.size() ) );
		}
	}

	private static class SplitList {
		private List<Integer> left;
		private List<Integer> right;

		public SplitList( List<Integer> left, List<Integer> right ) {
			this.left = left;
			this.right = right;
		}

	}

	private static class Node {
		private int val;
		private Node left;
		private Node right;

		public Node( int val ) {
			this.val = val;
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
