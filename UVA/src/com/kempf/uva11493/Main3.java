package com.kempf.uva11493;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.StringTokenizer;

class Main3 {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		while ( true ) {
			int N = reader.nextInt();
			int M = reader.nextInt();

			if ( N == 0 && M == 0 ) {
				break;
			}

			List<Integer> planks = new ArrayList<Integer>();
			int W = reader.nextInt();
			int P = reader.nextInt();

			for ( int p = 0; p < P; ++p ) {
				planks.add( reader.nextInt() );
			}

			Collections.sort( planks );
			Collections.reverse( planks );
			int hw = baller( N, M, W, planks );
			int wh = baller( M, N, W, planks );

			if ( hw == -1 && wh == -1 ) {
				buffer.append( "impossivel" );
			} else if ( hw == -1 && wh != -1 ) {
				buffer.append( wh );
			} else if ( hw != -1 && wh == -1 ) {
				buffer.append( hw );
			} else {
				buffer.append( Math.min( wh, hw ) );
			}

			buffer.append( '\n' );
		}

		System.out.print( buffer );
	}

	private int baller( int height, int width, int W, List<Integer> ps ) {
		if ( 100 % W != 0 ) {
			return -1;
		}

		int tilingsNeeded = ( 100 / W ) * width;
		Map<Integer, Integer> pmap = plumpkin( ps );
		int used = 0;
		int tilingsMade = 0;

		for ( int t = 0, lim = ps.size(); t < lim && tilingsMade < tilingsNeeded; ++t ) {
			int top = ps.get( t );
			int tocc = pmap.get( top );

			if ( tocc > 0 ) {
				pmap.put( top, --tocc );

				if ( top != height ) {
					int bottom = height - top;

					Integer bocc = pmap.get( bottom );
					if ( bocc != null && bocc > 0 ) {
						pmap.put( bottom, --bocc );
						used += 2;
						++tilingsMade;
					}
				} else {
					++used;
					++tilingsMade;
				}
			}
		}

		return tilingsMade >= tilingsNeeded ? used : -1;
	}

	private Map<Integer, Integer> plumpkin( List<Integer> ps ) {
		Map<Integer, Integer> pmap = new HashMap<Integer, Integer>();

		for ( int p : ps ) {
			Integer c = pmap.get( p );

			if ( c == null ) {
				c = 0;
			}

			pmap.put( p, ++c );
		}

		return pmap;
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
		new Main3().solve();
	}

}
