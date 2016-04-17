package com.kempf.uva912;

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
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int len;
		boolean first = true;

		while ( ( len = reader.nextInt() ) != -1 ) {
			if ( !first ) {
				buffer.append( '\n' );
			}

			char[] a = new char[ len ];
			for ( int i = 0; i < len; ++i ) {
				a[i] = reader.next().charAt( 0 );
			}

			char[] b = new char[ len ];
			for ( int i = 0; i < len; ++i ) {
				b[i] = reader.next().charAt( 0 );
			}

			mutate( a, b );
			first = false;
		}

		System.out.print( buffer );
	}

	private void mutate( char[] m, char[] n ) {
		MutationManager manager = new MutationManager();
		boolean possible = true;

		for ( int i = 0; i < m.length; ++i ) {
			if ( m[i] == n[i] && Character.isDigit( m[i] ) && Character.isDigit( n[i] ) ) {
				manager.setEqs( m[i] - '0', n[i] - '0' );
			} else if ( m[i] != n[i] ) {
				if ( Character.isAlphabetic( m[i] ) && Character.isAlphabetic( n[i] ) ) {
					possible = false;
					break;
				} else if ( Character.isAlphabetic( m[i] ) ) {
					int subIdx = n[i] - '0';

					if ( manager.haveSub( subIdx ) ) {
						if ( manager.getSub( subIdx ) != m[i] ) {
							possible = false;
							break;
						}
					} else {
						manager.setSub( subIdx, m[i] );
					}
				} else if ( Character.isAlphabetic( n[i] ) ) {
					int subIdx = m[i] - '0';

					if ( manager.haveSub( subIdx ) ) {
						if ( manager.getSub( subIdx ) != n[i] ) {
							possible = false;
							break;
						}
					} else {
						manager.setSub( subIdx, n[i] );
					}
				} else {
					int mSubIdx = m[i] - '0';
					int nSubIdx = n[i] - '0';

					if ( manager.haveSub( mSubIdx ) && manager.haveSub( nSubIdx ) ) {
						if ( manager.getSub( mSubIdx ) != manager.getSub( nSubIdx ) ) {
							possible = false;
							break;
						}
					} else if ( manager.haveSub( mSubIdx ) ) {
						manager.setSub( nSubIdx, manager.getSub( mSubIdx ) );
					} else if ( manager.haveSub( nSubIdx ) ) {
						manager.setSub( mSubIdx, manager.getSub( nSubIdx ) );
					} else {
						manager.setEqs( mSubIdx, nSubIdx );
					}
				}
			}
		}

		if ( !possible ) {
			buffer.append( "NO\n" );
		} else {
			buffer.append( "YES\n" );
			for ( int sub : manager.neededSubs() ) {
				if ( manager.haveSub( sub ) ) {
					buffer.append( sub ).append( ' ' ).append( manager.getFinalSub( sub ) ).append( '\n' );
				}
			}
		}
	}

	private static class MutationManager {
		private char[] subs = new char[ 11 ];
		@SuppressWarnings( "rawtypes" )
		private Set[] eqs;
		private Set<Integer> neededSubs = new HashSet<Integer>();

		public MutationManager() {
			eqs = new Set[ 11 ];

			for ( int i = 1; i < 11; ++i ) {
				eqs[i] = new HashSet<Integer>();
			}
		}

		public List<Integer> neededSubs() {
			List<Integer> subs = new ArrayList<Integer>( neededSubs );
			Collections.sort( subs );
			return subs;
		}

		public char getFinalSub( int subIdx ) {
			if ( haveSub( subIdx ) ) {
				return subs[subIdx];
			} else {
				return 'A';
			}
		}

		public void setEqs( int mIdx, int nIdx ) {
			getEqSet( mIdx ).add( nIdx );
			getEqSet( nIdx ).add( mIdx );
			neededSubs.add( mIdx );
			neededSubs.add( nIdx );
		}

		public boolean haveSub( int subIdx ) {
			neededSubs.add( subIdx );
			return subs[subIdx] != 0;
		}

		public char getSub( int subIdx ) {
			return subs[subIdx];
		}

		public void setSub( int subIdx, char sub ) {
			subs[subIdx] = sub;

			for ( int eqs : getEqSet( subIdx ) ) {
				subs[eqs] = sub;
				getEqSet( eqs ).remove( subIdx );
			}
		}

		@SuppressWarnings( "unchecked" )
		private Set<Integer> getEqSet( int idx ) {
			return eqs[idx];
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
