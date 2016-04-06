package com.kempf.uva821;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.StringTokenizer;

class Main {
	private static final int INF = 100000000;
	private StringBuilder buffer = new StringBuilder( 16384 );
	private int[][][] dists;
	private Set<Integer> V = new HashSet<Integer>();

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int serial = 1;

		while ( true ) {
			int i = reader.nextInt();
			int j = reader.nextInt();

			if ( i == 0 && j == 0 ) {
				break;
			}

			buffer.append( "Case " ).append( serial++ ).append( ": average length between pages = " );
			V.clear();
			dists = clean();
			dists[i][j][0] = 1;
			dists[i][i][0] = 0;
			dists[j][j][0] = 0;

			V.add( i );
			V.add( j );

			while ( true ) {
				i = reader.nextInt();
				j = reader.nextInt();

				if ( i == 0 && j == 0 ) {
					break;
				} else {
					dists[i][j][0] = 1;
					dists[i][i][0] = 0;
					dists[j][j][0] = 0;
					V.add( i );
					V.add( j );
				}
			}

			fw();
		}

		System.out.print( buffer );
	}

	private void fw() {
		List<Integer> SV = new ArrayList<Integer>( V );
		Collections.sort( SV );
		int maxV = SV.get( SV.size() - 1 );

		for ( int k = 1; k <= maxV; ++k ) {
			for ( int i = 1; i <= maxV; ++i ) {
				for ( int j = 1; j <= maxV; ++j ) {
					dists[i][j][k] = Math.min( dists[i][j][k - 1], dists[i][k][k - 1] + dists[k][j][k - 1] );
				}
			}
		}

		dists( SV, maxV );
	}

	private void dists( List<Integer> SV, int maxV ) {
		double paths = 0;
		double len = 0;

		for ( int vidx = 0, lim = SV.size(); vidx < lim; ++vidx ) {
			for ( int widx = 0; widx < lim; ++widx ) {
				int v = SV.get( vidx );
				int w = SV.get( widx );

				if ( v != w ) {
					if ( dists[v][w][maxV] != INF ) {
						paths += 1;
						len += dists[v][w][maxV];
					}
				}
			}
		}

		buffer.append( String.format( "%.3f clicks%n", len / paths ) );
	}

	private int[][][] clean() {
		int[][][] dists = new int[ 101 ][ 101 ][ 101 ];

		for ( int i = 0; i < 101; ++i ) {
			for ( int j = 0; j < 101; ++j ) {
				dists[i][j][0] = INF;
			}
		}

		return dists;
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
