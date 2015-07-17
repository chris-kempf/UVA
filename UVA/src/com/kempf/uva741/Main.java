package com.kempf.uva741;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.Comparator;
import java.util.StringTokenizer;

class Main {
	private static final Comparator<StringBuilder> comp = new BufComp();

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		boolean printed = false;

		while ( true ) {
			String lastCol = reader.readln();
			int idxOfOrig = reader.nextInt();

			if ( lastCol == null || idxOfOrig == 0 && lastCol.equals( "END" ) ) {
				break;
			}

			if ( printed ) {
				System.out.println();
			}

			burrowsWheeler( lastCol, idxOfOrig );
			printed = true;
		}
	}

	private void burrowsWheeler( String lastCol, int idx ) {
		int len = lastCol.length();
		char[] last = lastCol.toCharArray();
		StringBuilder[] bufs = getBufs( len );

		for ( int i = 0; i < len; ++i ) {
			for ( int j = 0; j < last.length; ++j ) {
				bufs[j].insert( 0, last[j] );
			}

			Arrays.sort( bufs, comp );
		}

		System.out.println( bufs[idx - 1].toString() );
	}

	private StringBuilder[] getBufs( int N ) {
		StringBuilder[] bufs = new StringBuilder[ N ];

		for ( int i = 0; i < bufs.length; ++i ) {
			bufs[i] = new StringBuilder( N );
		}

		return bufs;
	}

	private static class BufComp implements Comparator<StringBuilder> {

		@Override
		public int compare( StringBuilder o1, StringBuilder o2 ) {
			return o1.toString().compareTo( o2.toString() );
		}

	}

	// quicksort the subarray from a[lo] to a[hi]
	private static void sort( Comparable[] a, int lo, int hi ) {
		if ( hi <= lo ) {
			return;
		}

		int j = partition( a, lo, hi );
		sort( a, lo, j - 1 );
		sort( a, j + 1, hi );
	}

	// partition the subarray a[lo..hi] so that a[lo..j-1] <= a[j] <= a[j+1..hi]
	// and return the index j.
	@SuppressWarnings("rawtypes")
	private static int partition( Comparable[] a, int lo, int hi ) {
		int i = lo;
		int j = hi + 1;
		Comparable v = a[lo];
		while ( true ) {

			// find item on lo to swap
			while ( less( a[++i], v ) ) {
				if ( i == hi ) {
					break;
				}
			}

			// find item on hi to swap
			while ( less( v, a[--j] ) ) {
				if ( j == lo ) {
					break; // redundant since a[lo] acts as sentinel
				}
			}

			// check if pointers cross
			if ( i >= j ) {
				break;
			}

			exch( a, i, j );
		}

		// put partitioning item v at a[j]
		exch( a, lo, j );

		// now, a[lo .. j-1] <= a[j] <= a[j+1 .. hi]
		return j;
	}

	// is v < w ?
	@SuppressWarnings({ "rawtypes", "unchecked" })
	private static boolean less( Comparable v, Comparable w ) {
		return ( v.compareTo( w ) < 0 );
	}

	// exchange a[i] and a[j]
	private static void exch( Object[] a, int i, int j ) {
		Object swap = a[i];
		a[i] = a[j];
		a[j] = swap;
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
