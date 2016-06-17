package com.kempf.uva1215;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );
	private int[] locs = new int[ 1001 ];
	private int score;

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();

		for ( int i = 1; i <= cases; ++i ) {
			int K = reader.nextInt();

			for ( int k = 0; k < K; ++k ) {
				locs[k] = reader.nextInt();
			}

			score = 0;
			String s = reader.next();
			CutNode root = new CutNode( new Cut( s, 0, s.length() ), 0 );

			for ( int k = 0; k < K; ++k ) {
				root.cut( locs[k] );
			}

			buffer.append( score ).append( '\n' );
		}

		System.out.print( buffer );
	}

	protected class CutNode {
		private Cut cut;
		private int cidx;
		private CutNode left;
		private CutNode right;

		public CutNode( Cut cut, int cidx ) {
			this.cut = cut;
			this.cidx = cidx;
		}

		public void cut( int idx ) {
			cut( this, idx );
		}

		private void cut( CutNode root, int idx ) {
			if ( idx < root.cidx ) {
				if ( root.left == null ) {
					root.left = nextChild( root, idx );
				} else {
					cut( root.left, idx );
				}
			} else {
				if ( root.right == null ) {
					root.right = nextChild( root, idx );
				} else {
					cut( root.right, idx );
				}
			}
		}

		private CutNode nextChild( CutNode root, int idx ) {
			CutResults results = CutResults.cut( root.cut, idx );
			score += results.score();

			CutNode child = new CutNode( root.cut, idx );
			child.left = new CutNode( results.left, results.left.eidx );
			child.right = new CutNode( results.right, results.right.sidx );

			return child;
		}

	}

	protected static class Cut {

		public static Cut imputedCut( Cut parent, Cut half ) {
			int[] halfCt = new int[ 26 ];
			System.arraycopy( parent.ct, 0, halfCt, 0, 26 );

			for ( int idx = half.sidx; idx < half.eidx; ++idx ) {
				--halfCt[half.str.charAt( idx ) - 'a'];
			}

			if ( parent.sidx == half.sidx ) {
				return new Cut( half.str, half.eidx, parent.eidx, halfCt );
			} else {
				return new Cut( half.str, parent.sidx, half.sidx, halfCt );
			}
		}

		private String str;
		private CutCounter counter;
		private int[] ct = new int[ 0 ];
		private int sidx;
		private int eidx;

		public Cut( String str, int sidx, int eidx ) {
			this( str, sidx, eidx, count( str, sidx, eidx ) );
		}

		public Cut( String str, int sidx, int eidx, int[] ct ) {
			this.str = str;
			this.sidx = sidx;
			this.eidx = eidx;
			this.ct = ct;
			counter = new CutCounter( ct );
		}

		public boolean overlaps( int idx ) {
			return idx >= sidx && idx <= eidx;
		}

		public int len() {
			return eidx - sidx;
		}

		private static int[] count( String str, int sidx, int eidx ) {
			int[] ct = new int[ 26 ];

			for ( int i = sidx; i < eidx; ++i ) {
				++ct[str.charAt( i ) - 'a'];
			}

			return ct;
		}
	}

	protected static class CutResults {

		public static CutResults cut( Cut parent, int idx ) {
			int fromStart = idx - parent.sidx;

			if ( fromStart >= parent.len() / 2 ) {
				Cut right = new Cut( parent.str, idx, parent.eidx );
				return new CutResults( Cut.imputedCut( parent, right ), right );
			} else {
				Cut left = new Cut( parent.str, parent.sidx, idx );
				return new CutResults( left, Cut.imputedCut( parent, left ) );
			}
		}

		private final Cut left;
		private final Cut right;

		public CutResults( Cut left, Cut right ) {
			this.left = left;
			this.right = right;
		}

		public Cut getLeft() {
			return left;
		}

		public Cut getRight() {
			return right;
		}

		public int score() {
			return left.counter.cost( right.counter );
		}
	}

	protected static class CutCounter {
		private static final int[] masks;
		static {
			masks = new int[ 26 ];
			masks[0] = 1;

			for ( int i = 1; i < masks.length; ++i ) {
				masks[i] = masks[i - 1] << 1;
			}
		}

		private int bits;

		public CutCounter() {

		}

		public CutCounter( int[] ct ) {
			for ( int i = 0; i < ct.length; ++i ) {
				if ( ct[i] > 0 ) {
					mark( (char) ( i + 'a' ) );
				}
			}
		}

		public void mark( char a ) {
			bits |= masks[a - 'a'];
		}

		public int cost( CutCounter o ) {
			int xor = bits ^ o.bits;
			int cost = 0;

			for ( int i = 0; i < 26; ++i ) {
				if ( ( masks[i] & xor ) == masks[i] ) {
					++cost;
				}
			}

			return cost;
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
