package com.kempf.uva10982;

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

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();

		for ( int i = 1; i <= cases; ++i ) {
			buffer.append( "Case #" ).append( i ).append( ": " );
			int kids = reader.nextInt();
			int pairs = reader.nextInt();

			Principal p = new Principal( kids );
			for ( int j = 0; j < pairs; ++j ) {
				p.add( reader.nextInt(), reader.nextInt() );
			}

			int max = pairs / 2;
			int moves = 0;
			List<Integer> ids = new ArrayList<Integer>();

			if ( kids > 0 ) {
				if ( pairs == 1 ) {
					moves = 1;
					ids.add( p.t.get( 0 ).id );
				} else {
					while ( max > 0 && p.pairs >= max ) {
						ids.add( p.m() );
						++moves;
					}
				}
			}

			buffer.append( moves ).append( '\n' );
			Collections.sort( ids );
			for ( int j = 0, lim = ids.size(); j < lim; ++j ) {
				buffer.append( ids.get( j ) );

				if ( j < lim - 1 ) {
					buffer.append( ' ' );
				}
			}

			buffer.append( '\n' );
		}
		System.out.print( buffer );
	}

	private static class TroubleMaker implements Comparable<TroubleMaker> {
		private int id;
		private Set<Integer> partners = new HashSet<Integer>();

		public TroubleMaker( int id ) {
			this.id = id;
		}

		@Override
		public int compareTo( TroubleMaker o ) {
			return o.partners.size() - partners.size();
		}
	}

	private static class Principal {
		private List<TroubleMaker> t;
		private Map<Integer, TroubleMaker> idToT = new HashMap<Integer, TroubleMaker>();
		private int pairs;

		public Principal( int kids ) {
			t = new ArrayList<TroubleMaker>( kids );

			for ( int i = 0; i < kids; ++i ) {
				t.add( new TroubleMaker( i + 1 ) );
				idToT.put( i + 1, t.get( i ) );
			}
		}

		public void add( int i, int j ) {
			++pairs;
			t.get( i - 1 ).partners.add( j );
			t.get( j - 1 ).partners.add( i );
		}

		public int m() {
			Collections.sort( t );
			TroubleMaker top = t.get( t.size() - 1 );

			for ( int p : top.partners ) {
				idToT.get( p ).partners.remove( top.id );
				--pairs;
			}

			t.remove( t.size() - 1 );
			return top.id;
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
