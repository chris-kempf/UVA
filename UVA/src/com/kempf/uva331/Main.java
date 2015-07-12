package com.kempf.uva331;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import java.util.StringTokenizer;

class Main {
	private Set<SwapMap> maps = new HashSet<SwapMap>();

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int set = 1;
		int n;

		while ( ( n = reader.nextInt() ) != 0 ) {
			int maxInv = ( n * ( n - 1 ) ) / 2;
			int[] ns = new int[ n ];

			for ( int i = 0; i < n; ++i ) {
				ns[i] = reader.nextInt();
			}

			maps.clear();
			backtrack( ns, new int[ maxInv ], n, 1, 0 );
			System.out.println( String.format( "There are %d swap maps for input data set %d.", maps.size(), set++ ) );
		}

	}

	private void backtrack( int[] ns, int[] swaps, int n, int startIdx, int swapIdx ) {
		if ( sorted( n, ns ) && swapIdx > 0 ) {
			maps.add( new SwapMap( swaps ) );
		} else {
			for ( int i = startIdx; i < n; ++i ) {
				if ( ns[i] < ns[i - 1] ) {
					exch( i, i - 1, ns );
					swaps[swapIdx] = i + 1;
					backtrack( ns, swaps, n, startIdx, swapIdx + 1 );
					exch( i, i - 1, ns );
				} else {
					backtrack( ns, swaps, n, startIdx + 1, swapIdx );
				}
			}
		}
	}

	private void exch( int i, int j, int[] ns ) {
		int temp = ns[i];
		ns[i] = ns[j];
		ns[j] = temp;
	}

	private boolean sorted( int n, int[] ns ) {
		for ( int i = 1; i < n; ++i ) {
			if ( ns[i] < ns[i - 1] ) {
				return false;
			}
		}

		return true;
	}

	private static class SwapMap {
		private int[] invs;

		public SwapMap( int[] invs ) {
			this.invs = new int[ invs.length ];
			System.arraycopy( invs, 0, this.invs, 0, invs.length );
		}

		@Override
		public int hashCode() {
			final int prime = 31;
			int result = 1;
			result = prime * result + Arrays.hashCode( invs );
			return result;
		}

		@Override
		public boolean equals( Object obj ) {
			if ( this == obj )
				return true;
			if ( obj == null )
				return false;
			if ( getClass() != obj.getClass() )
				return false;
			SwapMap other = (SwapMap) obj;
			if ( !Arrays.equals( invs, other.invs ) )
				return false;
			return true;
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

	public static void main( String args[] ) {
		Main solver = new Main();

		try {
			solver.solve();
		} catch ( Throwable t ) {
			t.printStackTrace();
		}
	}

}
