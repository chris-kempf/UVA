package com.kempf.uva11234;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Stack;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int T = reader.nextInt();

		for ( int t = 0; t < T; ++t ) {
			parse( reader.readln().trim() );
			buffer.append( '\n' );
		}

		System.out.print( buffer );
	}

	private void parse( String exp ) {
		Stack<Node> stack = new Stack<Node>();

		for ( char c : exp.toCharArray() ) {
			if ( c >= 'a' && c <= 'z' ) {
				stack.push( new Node( c ) );
			} else {
				Node op = new Node( c );
				op.right = stack.pop();
				op.left = stack.pop();

				stack.push( op );
			}
		}

		TraversalManager manager = new TraversalManager();
		List<TreeOrder> order = new ArrayList<TreeOrder>();
		traverse( stack.pop(), manager, order, 0 );

		Collections.sort( order );
		for ( TreeOrder ord : order ) {
			buffer.append( ord.v );
		}
	}

	private void traverse( Node node, TraversalManager manager, List<TreeOrder> order, int level ) {
		if ( node != null ) {
			order.add( new TreeOrder( node.v, level, manager.next( level ) ) );
		}

		if ( node != null ) {
			traverse( node.left, manager, order, level + 1 );
		}

		if ( node != null ) {
			traverse( node.right, manager, order, level + 1 );
		}
	}

	private static class TraversalManager {
		private Map<Integer, Integer> levelToIdx = new HashMap<Integer, Integer>();

		public int next( int level ) {
			Integer idx = levelToIdx.get( level );

			if ( idx == null ) {
				idx = 0;
			}

			++idx;
			levelToIdx.put( level, idx );
			return idx;
		}
	}

	private static class TreeOrder implements Comparable<TreeOrder> {
		private char v;
		private int level;
		private int idx;

		public TreeOrder( char v, int level, int idx ) {
			this.v = v;
			this.level = level;
			this.idx = idx;
		}

		@Override
		public int compareTo( TreeOrder o ) {
			int ldif = o.level - level;

			if ( ldif != 0 ) {
				return ldif;
			}

			return o.idx - idx;
		}
	}

	private static class Node {
		private char v;
		private Node left;
		private Node right;

		public Node( char v ) {
			this.v = v;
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
