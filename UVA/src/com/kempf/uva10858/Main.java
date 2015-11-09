package com.kempf.uva10858;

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
		int N;

		while ( ( N = reader.nextInt() ) != 0 ) {
			List<UniqueFactors> facts = factor( N );
			Collections.sort( facts );
			buffer.append( facts.size() ).append( '\n' );

			for ( UniqueFactors fact : facts ) {
				fact.append( buffer );
			}
		}

		System.out.print( buffer );
	}

	protected List<UniqueFactors> factor( int N ) {
		List<Integer> primeFact = prime( N );

		if ( primeFact.size() < 2 ) {
			return Collections.emptyList();
		}

		Set<UniqueFactors> uf = new HashSet<UniqueFactors>();
		UniqueFactors full = new UniqueFactors( primeFact );
		full.sort();
		uf.add( full );
		Set<UniqueFactors> holdingFactors = new HashSet<UniqueFactors>();

		while ( true ) {
			int sz = uf.size();
			holdingFactors.clear();

			for ( UniqueFactors fact : uf ) {
				int fctcnt = fact.facts.size();
				if ( fctcnt <= 2 ) {
					continue;
				}

				for ( int j = 0; j < fctcnt; ++j ) {
					for ( int k = j + 1; k < fctcnt; ++k ) {
						UniqueFactors nuf = new UniqueFactors( fact.facts );

						int kint = nuf.facts.remove( k );
						int jint = nuf.facts.remove( j );
						nuf.facts.add( jint * kint );
						nuf.sort();
						holdingFactors.add( nuf );
					}
				}
			}

			uf.addAll( holdingFactors );
			if ( uf.size() == sz ) {
				break;
			}
		}

		return new ArrayList<UniqueFactors>( uf );
	}

	private List<Integer> prime( int N ) {
		List<Integer> facts = new ArrayList<Integer>();

		while ( N > 1 ) {
			int limit = (int) Math.ceil( Math.sqrt( N ) );
			boolean foundFactor = false;

			for ( int i = 2; i <= limit; ++i ) {
				if ( N % i == 0 ) {
					facts.add( i );
					N /= i;
					foundFactor = true;
					break;
				}
			}

			if ( !foundFactor ) {
				facts.add( N );
				N = 1;
			}
		}

		return facts;
	}

	protected static class UniqueFactors implements Comparable<UniqueFactors> {
		private List<Integer> facts = new ArrayList<Integer>();

		public UniqueFactors( Collection<Integer> factors ) {
			facts.addAll( factors );
		}

		public void sort() {
			Collections.sort( facts );
		}

		public void append( StringBuilder buffer ) {
			boolean appended = false;

			for ( int n : facts ) {
				if ( appended ) {
					buffer.append( ' ' );
				}

				buffer.append( n );
				appended = true;
			}

			buffer.append( '\n' );
		}

		@Override
		public int hashCode() {
			final int prime = 31;
			int result = 1;
			result = prime * result + ( ( facts == null ) ? 0 : facts.hashCode() );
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
			UniqueFactors other = (UniqueFactors) obj;
			if ( facts == null ) {
				if ( other.facts != null )
					return false;
			} else if ( !facts.equals( other.facts ) )
				return false;
			return true;
		}

		@Override
		public int compareTo( UniqueFactors o ) {
			for ( int i = 0, lim = facts.size(); i < lim; ++i ) {
				int a = facts.get( i );
				int b = o.facts.get( i );

				int dif = a - b;

				if ( dif != 0 ) {
					return dif;
				}
			}

			return 0;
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
