package com.kempf.uva699;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.StringTokenizer;

class Main2 {
	private StringBuilder buffer = new StringBuilder( 16384 );
	private InputReader reader;
	private int maxLeft;
	private int maxRight;

	void solve() throws IOException {
		reader = new InputReader( System.in );
		int id = 1;

		while ( true ) {
			int rootVal = reader.nextInt();

			if ( rootVal == -1 ) {
				break;
			}

			if ( id != 1 ) {
				buffer.append( '\n' );
			}

			buffer.append( "Case " ).append( id++ ).append( ":\n" );
			maxLeft = 0;
			maxRight = 0;
			Node root = new Node( rootVal, 0 );
			load( root );

			Map<Integer, Integer> idxToCt = new HashMap<Integer, Integer>();
			traverse( root, idxToCt );
			List<Integer> keys = new ArrayList<Integer>( idxToCt.keySet() );
			Collections.sort( keys );

			for ( int i = 0, lim = keys.size(); i < lim; ++i ) {
				if ( i != 0 ) {
					buffer.append( ' ' );
				}

				buffer.append( idxToCt.get( keys.get( i ) ) );
			}

			buffer.append( '\n' );
		}

		System.out.print( buffer );
	}

	private void traverse( Node root, Map<Integer, Integer> idxToCt ) {
		if ( root != null ) {
			add( root.idx, root.val, idxToCt );
			
			traverse( root.left, idxToCt );
			traverse( root.right, idxToCt );
		}
	}

	private void add( int key, int val, Map<Integer, Integer> idxToCt ) {
		Integer v = idxToCt.get( key );

		if ( v == null ) {
			v = 0;
		}

		idxToCt.put( key, v + val );
	}

	private void load( Node root ) {
		if ( root.idx < maxLeft ) {
			maxLeft = root.idx;
		}

		if ( root.idx > maxRight ) {
			maxRight = root.idx;
		}

		int left = reader.nextInt();
		int right = reader.nextInt();

		if ( left != -1 ) {
			Node ln = new Node( left, root.idx - 1 );
			root.left = ln;
			load( ln );
		}

		if ( right != -1 ) {
			Node rn = new Node( right, root.idx + 1 );
			root.right = rn;
			load( rn );
		}
	}

	private static class Node {
		private int val;
		private int idx;
		private Node left;
		private Node right;

		public Node( int val, int idx ) {
			this.val = val;
			this.idx = idx;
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
		new Main2().solve();
	}

}
