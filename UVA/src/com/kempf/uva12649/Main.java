package com.kempf.uva12649;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.Set;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );
	private int N;
	private int M;
	private Fold Mf;
	private InputReader reader;
	private boolean matches;
	private Set<Fold> seen = new HashSet<Fold>();

	void solve() throws IOException {
		reader = new InputReader( System.in );

		while ( ( N = reader.nextInt() ) != -1 ) {
			Fold Nf = new Fold( N, ns( N ) );
			M = reader.nextInt();
			Mf = new Fold( M, ns( M ) );

			matches = false;
			seen.clear();
			fold( Nf );

			buffer.append( matches ? 'S' : 'N' ).append( '\n' );
		}

		System.out.print( buffer );
	}

	private void fold( Fold cur ) {
		if ( !matches ) {
			if ( Mf.matches( cur ) ) {
				matches = true;
			} else {
				for ( Fold f : cur.foldAll() ) {
					if ( f.N >= M && !seen.contains( f ) ) {
						seen.add( f );
						fold( f );
					}
				}
			}
		}
	}

	private int[] ns( int N ) {
		int[] ns = new int[ N ];

		for ( int n = 0; n < N; ++n ) {
			ns[n] = reader.nextInt();
		}

		return ns;
	}

	private static class Fold {
		private int N;
		private int[] ns;

		public Fold( int N, int[] ns ) {
			this.N = N;
			this.ns = ns;
		}

		public Collection<Fold> foldAll() {
			Collection<Fold> all = new ArrayList<Fold>();
			int mid = N / 2;

			int[] flipped = new int[ N ];
			int eidx = N - 1;
			for ( int i = 0; i < N; ++i ) {
				flipped[i] = ns[eidx--];
			}

			all.add( new Fold( N, flipped ) );

			for ( int fidx = 1; fidx <= N; ++fidx ) {
				int fsz = N - fidx + ( fidx > mid ? fidx - mid : 0 );
				int leftIdx = fidx - 1;
				int rightIdx = fidx;

				int[] ns = new int[ fsz ];
				for ( int i = fsz - 1; i >= 0; --i ) {
					ns[i] = val( leftIdx-- ) + val( rightIdx++ );
				}

				all.add( new Fold( fsz, ns ) );
			}

			return all;
		}

		public boolean matches( Fold other ) {
			if ( N != other.N ) {
				return false;
			}

			return matchForward( other );
		}

		@Override
		public int hashCode() {
			final int prime = 31;
			int result = 1;
			result = prime * result + N;
			result = prime * result + Arrays.hashCode( ns );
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
			Fold other = (Fold) obj;
			if ( N != other.N )
				return false;
			if ( !Arrays.equals( ns, other.ns ) )
				return false;
			return true;
		}

		private int val( int idx ) {
			if ( idx >= 0 && idx < N ) {
				return ns[idx];
			}

			return 0;
		}

		private boolean matchBackward( Fold other ) {
			int on = N - 1;
			for ( int n = 0; n < N; ++n ) {
				if ( ns[n] != other.ns[on--] ) {
					return false;
				}
			}

			return true;
		}

		private boolean matchForward( Fold other ) {
			for ( int n = 0; n < N; ++n ) {
				if ( ns[n] != other.ns[n] ) {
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
		new Main().solve();
	}

}
