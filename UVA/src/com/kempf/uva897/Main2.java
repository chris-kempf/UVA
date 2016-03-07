package com.kempf.uva897;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.StringTokenizer;

class Main2 {
	private static final int MAX = 8000000;
	private Set<Integer> ps;
	private List<Integer> anagramatics;
	private Set<Integer> cands = new HashSet<Integer>();
	private StringBuilder aux = new StringBuilder( 16 );

	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		primes();
		int N;

		while ( ( N = reader.nextInt() ) != 0 ) {
			System.out.println( "done" );
		}

		System.out.print( buffer );
	}

	private void primes() {
		long start = System.currentTimeMillis();
		int[] sieve = new int[ MAX ];

		for ( int inc = 2; inc < MAX; ++inc ) {
			if ( inc % 2 == 0 && inc != 2 ) {
				continue;
			}

			for ( int j = inc + inc; j < MAX; j += inc ) {
				sieve[j] = 1;
			}
		}

		ps = new HashSet<Integer>( 100000 );
		for ( int i = 2; i < MAX; ++i ) {
			if ( sieve[i] == 0 ) {
				ps.add( i );
			}
		}

		anagramatic();
		System.out.println( System.currentTimeMillis() - start );
		System.out.println( anagramatics.size() );
		for ( int a : anagramatics ) {
			System.out.print( a + " " );
		}
	}

	private void anagramatic() {
		Set<Integer> ans = new HashSet<Integer>();
		for ( int p : ps ) {
			if ( ans.contains( p ) ) {
				continue;
			}

			permute( String.valueOf( p ) );
			ans.addAll( cands );
		}

		anagramatics = new ArrayList<Integer>( ans );
		Collections.sort( anagramatics );
	}

	private void permute( String p ) {
		cands.clear();
		int[] inds = new int[ p.length() ];
		for ( int i = 0; i < inds.length; ++i ) {
			inds[i] = i;
		}

		char[] cs = p.toCharArray();
		DijkstrasPermutationGenerator gen = new DijkstrasPermutationGenerator( inds );
		while ( gen.hasNextPermutation() ) {
			gen.nextPermutation();
			aux.setLength( 0 );

			for ( int j = 0; j < inds.length; ++j ) {
				aux.append( cs[inds[j]] );
			}

			int np = Integer.parseInt( aux.toString() );
			if ( ps.contains( np ) ) {
				cands.add( np );
			} else {
				cands.clear();
				return;
			}
		}
	}

	private static class DijkstrasPermutationGenerator implements PermutationGenerator {
		private int[] indices;
		private int i;
		private int j;

		public DijkstrasPermutationGenerator( int[] indices ) {
			this.indices = indices;
		}

		@Override
		public boolean hasNextPermutation() {
			int N = indices.length;
			i = N - 1;
			while ( i > 0 && indices[i - 1] >= indices[i] ) {
				--i;
			}

			j = N;

			while ( i > 0 && j > 0 && indices[j - 1] <= indices[i - 1] ) {
				--j;
			}

			return i > 0 && j > 0;
		}

		@Override
		public Permutation nextPermutation() {
			swap( i - 1, j - 1 );

			i++;
			j = indices.length;
			while ( i < j ) {
				swap( i - 1, j - 1 );
				i++;
				j--;
			}

			return new Permutation( indices );
		}

		private void swap( int i, int j ) {
			int temp = indices[i];
			indices[i] = indices[j];
			indices[j] = temp;
		}

	}

	private static class Permutation {
		private final int[] permIndices;

		public Permutation( int[] permIndices ) {
			this.permIndices = permIndices;
		}

		public int[] getPermIndices() {
			return permIndices;
		}

		@Override
		public String toString() {
			return "Permutation [permIndices=" + Arrays.toString( permIndices ) + "]";
		}

		@Override
		public int hashCode() {
			final int prime = 31;
			int result = 1;
			result = prime * result + Arrays.hashCode( permIndices );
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
			Permutation other = (Permutation) obj;
			if ( !Arrays.equals( permIndices, other.permIndices ) )
				return false;
			return true;
		}

	}

	private static interface PermutationGenerator {

		public boolean hasNextPermutation();

		public Permutation nextPermutation();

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

	public static void main( String args[] ) throws IOException {
		new Main2().solve();
	}

}
