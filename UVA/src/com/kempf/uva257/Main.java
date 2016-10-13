package com.kempf.uva257;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );

		while ( true ) {
			String line = reader.readln();

			if ( line == null || "-1".equals( line ) ) {
				break;
			}

			String[] pals = line.split( "\\s+" );

			for ( String pal : pals ) {
				if ( isPalin( pal ) ) {
					buffer.append( pal ).append( '\n' );
				}
			}
		}

		System.out.print( buffer );
	}

	private boolean isPalin( String s ) {
		int len = s.length();
		List<Pal> pals = new ArrayList<Pal>();
		Set<Pal> set = new HashSet<Pal>();

		for ( int i = 1; i <= len / 2; ++i ) {
			getPals( i - 1, i + 1, s, set, len );
			getPals( i, i + 1, s, set, len );

			int right = len - i - 1;

			getPals( right - 1, right + 1, s, set, len );
			getPals( right, right + 1, s, set, len );

			pals.clear();
			pals.addAll( set );
			Collections.sort( pals );
			for ( int k = 0, lim = pals.size(); k < lim; ++k ) {
				for ( int j = lim - 1; j > k; --j ) {
					if ( pals.get( k ).nonoverlapping( pals.get( j ) ) ) {
						return true;
					}
				}
			}
		}

		return false;
	}

	private void getPals( int left, int right, String s, Collection<Pal> pals, int len ) {
		while ( left >= 0 && right < len && s.charAt( right ) == s.charAt( left ) ) {
			if ( right - left > 1 ) {
				pals.add( new Pal( left, s.substring( left, right + 1 ) ) );
			}
			--left;
			++right;
		}
	}

	private static class Pal implements Comparable<Pal> {
		private int start;
		private String pal;
		private int end;

		public Pal( int start, String pal ) {
			this.start = start;
			this.pal = pal;
			end = start + pal.length() - 1;
		}

		public boolean nonoverlapping( Pal o ) {
			if ( pal.contains( o.pal ) || o.pal.contains( pal ) ) {
				return false;
			}

			if ( isContained( o ) ) {
				return false;
			}

			return true;
		}

		private boolean isContained( Pal other ) {
			return start >= other.start && end <= other.end || other.start >= start && other.end <= end;
		}

		@Override
		public int compareTo( Pal o ) {
			return start - o.start;
		}

		@Override
		public int hashCode() {
			final int prime = 31;
			int result = 1;
			result = prime * result + ( ( pal == null ) ? 0 : pal.hashCode() );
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
			Pal other = (Pal) obj;
			if ( pal == null ) {
				if ( other.pal != null )
					return false;
			} else if ( !pal.equals( other.pal ) )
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
