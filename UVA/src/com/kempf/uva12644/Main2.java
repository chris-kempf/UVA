package com.kempf.uva12644;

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

class Main2 {
	private StringBuilder buffer = new StringBuilder( 16384 );
	private int best;
	private int C;

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );

		while ( true ) {
			int V = reader.nextInt();
			if ( V == -1 ) {
				break;
			}

			C = reader.nextInt();
			Dictionary d = new Dictionary( V );
			for ( int v = 0; v < V; ++v ) {
				d.add( reader.next() );
			}

			List<Match> matches = new ArrayList<Match>();
			for ( int c = 0; c < C; ++c ) {
				matches.add( new Match( d.matches( new Word( reader.readln().trim() ) ) ) );
			}

			Collections.sort( matches );

			best = 0;
			backtrack( new boolean[ V ], 0, matches, 0 );

			buffer.append( best ).append( '\n' );
		}

		System.out.print( buffer );
	}

	private void backtrack( boolean[] used, int idx, List<Match> matches, int ct ) {
		if ( ct > best ) {
			best = ct;
		}

		if ( idx == C ) {
			return;
		}

		Match match = matches.get( idx );
		for ( int m : match.matches ) {
			if ( !used[m] ) {
				used[m] = true;
				backtrack( used, idx + 1, matches, ct + 1 );
				used[m] = false;
			} else {
				backtrack( used, idx + 1, matches, ct );
			}
		}
	}

	private static class Match implements Comparable<Match> {
		private Set<Integer> matches = new HashSet<Integer>();

		public Match( Set<Integer> matches ) {
			this.matches = matches;
		}

		@Override
		public int compareTo( Match o ) {
			return matches.size() - o.matches.size();
		}

	}

	private static class Dictionary {
		private Word[] words;
		private int idx;

		public Dictionary( int N ) {
			words = new Word[ N ];
		}

		public Set<Integer> matches( Word w ) {
			Set<Integer> ms = new HashSet<Integer>();
			int len = Integer.MAX_VALUE;
			
			for ( int i = 0; i < words.length; ++i ) {
				if ( w.matches( words[i] ) ) {
					if ( w.len < len ) {
						ms.clear();
						len = w.len;
					}
					
					ms.add( i );
				}
			}

			return ms;
		}

		public void add( String w ) {
			words[idx++] = new Word( w );
		}
	}

	private static class Word {
		private byte[] ct = new byte[ 26 ];
		private int len;

		public Word( String w ) {
			len = w.length();
			for ( int i = 0, lim = w.length(); i < lim; ++i ) {
				++ct[w.charAt( i ) - 'a'];
			}
		}

		public boolean matches( Word w ) {
			for ( int i = 0; i < 26; ++i ) {
				if ( ct[i] > w.ct[i] ) {
					return false;
				}
			}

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
