package com.kempf.uva10858;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.Set;
import java.util.StringTokenizer;

class CopyOfMain {
	private StringBuilder buffer = new StringBuilder( 16384 );
	private List<Integer> factors = new ArrayList<Integer>();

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
		Set<UniqueFactors> facts = new HashSet<UniqueFactors>();
		Queue<Integer> factQ = new LinkedList<Integer>();
		int nLimit = (int) Math.ceil( Math.sqrt( N ) );

		for ( int k = 2; k <= nLimit; ++k ) {
			if ( N % k == 0 ) {
				factQ.clear();
				factQ.add( N / k );
				factQ.add( k );
				facts.add( new UniqueFactors( factQ ) );

				boolean factoredOne = true;
				while ( factoredOne ) {
					factoredOne = false;
					factors.clear();

					while ( !factQ.isEmpty() && !factoredOne ) {
						int n = factQ.remove();
						int limit = (int) Math.ceil( Math.sqrt( n ) );

						for ( int i = 2; i <= limit; ++i ) {
							if ( n % i == 0 && n / i > 1 ) {
								factors.add( n / i );
								factors.add( i );
								factoredOne = true;
								break;
							}
						}

						if ( !factoredOne && n != N ) {
							factors.add( n );
						}
					}

					factQ.addAll( factors );

					if ( factoredOne ) {
						facts.add( new UniqueFactors( factQ ) );
					}
				}
			}
		}
		return new ArrayList<UniqueFactors>( facts );
	}

	protected static class UniqueFactors implements Comparable<UniqueFactors> {
		private List<Integer> facts = new ArrayList<Integer>();

		public UniqueFactors( Collection<Integer> factors ) {
			facts.addAll( factors );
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
		CopyOfMain solver = new CopyOfMain();

		try {
			solver.solve();
		} catch ( Throwable t ) {
			t.printStackTrace();
		}
	}

}
