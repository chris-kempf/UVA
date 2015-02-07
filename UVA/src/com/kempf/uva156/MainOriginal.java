package com.kempf.uva156;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.StringTokenizer;

class MainOriginal {

	void solve() {
		String input;
		StringTokenizer data;

		List<String> words = new ArrayList<String>();
		while ( ( input = MainOriginal.readln( 255 ) ) != null ) {
			if ( input.trim().startsWith( "#" ) ) {
				break;
			}

			data = new StringTokenizer( input );
			while ( data.hasMoreTokens() ) {
				words.add( data.nextToken() );
			}
		}

		findRelativeAnagrams( words );
	}

	private void findRelativeAnagrams( List<String> words ) {
		List<String> ananagrams = new ArrayList<String>();
		List<Anagrams> anagrams = getAnagrams( words );

		for ( Anagrams anagram : anagrams ) {
			Set<String> domain = getDomain( anagrams );
			domain.remove( anagram.lowerCaseWord );
			boolean relative = true;

			for ( String possible : anagram.anagrams ) {
				if ( domain.contains( possible ) ) {
					relative = false;
					break;
				}
			}

			if ( relative ) {
				ananagrams.add( anagram.original );
			}
		}

		Collections.sort( ananagrams );
		for ( String ananagram : ananagrams ) {
			System.out.println( ananagram );
		}
	}

	private Set<String> getDomain( List<Anagrams> anagrams ) {
		Set<String> domain = new HashSet<String>();

		for ( Anagrams anagram : anagrams ) {
			domain.add( anagram.lowerCaseWord );
		}

		return domain;
	}

	private List<Anagrams> getAnagrams( List<String> words ) {
		List<Anagrams> anagrams = new ArrayList<Anagrams>();

		for ( String word : words ) {
			anagrams.add( new Anagrams( word ) );
		}

		return anagrams;
	}

	private static class Anagrams {
		private String original;
		private String lowerCaseWord;
		private Set<String> anagrams = new HashSet<String>();

		public Anagrams( String original ) {
			this.original = original;
			lowerCaseWord = original.toLowerCase();

			init();
		}

		private void init() {
			StringPermutationGenerator generator = new StringPermutationGenerator();
			anagrams.addAll( generator.getPermutations( lowerCaseWord ) );
		}
	}

	private static interface PermutationGenerator {

		public boolean hasNextPermutation();

		public Permutation nextPermutation();

	}

	private static class StringPermutationGenerator {

		public List<String> getPermutations( String stringToPermute ) {
			List<String> perms = new ArrayList<String>();
			String initialPermutation = getStartingString( stringToPermute );
			perms.add( initialPermutation );

			StringPermuationHelper permHelper = new StringPermuationHelper( initialPermutation );
			PermutationGenerator generator = new DijkstrasPermutationGenerator( permHelper.getInitialPermIndexArray() );
			while ( generator.hasNextPermutation() ) {
				perms.add( permHelper.getPermutation( generator.nextPermutation() ) );
			}

			return perms;
		}

		private String getStartingString( String stringToPermute ) {
			char[] cs = stringToPermute.toCharArray();
			Arrays.sort( cs );
			return new String( cs );
		}

		private static class StringPermuationHelper {
			private Map<Integer, Character> idxToChar = new HashMap<Integer, Character>();
			private Map<Character, Integer> charToIdx = new HashMap<Character, Integer>();
			private String startString;

			public StringPermuationHelper( String startString ) {
				this.startString = startString;

				init();
			}

			public int[] getInitialPermIndexArray() {
				int[] idx = new int[ startString.length() ];

				for ( int i = 0; i < idx.length; ++i ) {
					idx[i] = charToIdx.get( startString.charAt( i ) );
				}

				return idx;
			}

			public String getPermutation( Permutation permutation ) {
				StringBuilder buffer = new StringBuilder( 32 );

				for ( int idx : permutation.getPermIndices() ) {
					buffer.append( idxToChar.get( idx ) );
				}

				return buffer.toString();
			}

			private void init() {
				int nextIdx = 0;

				for ( char c : startString.toCharArray() ) {
					Integer idx = charToIdx.get( c );

					if ( idx == null ) {
						idx = nextIdx;
						++nextIdx;
						charToIdx.put( c, idx );
						idxToChar.put( idx, c );
					}
				}
			}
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

	static String readln( int maxLg ) {
		byte lin[] = new byte[ maxLg ];
		int lg = 0, car = -1;

		try {
			while ( lg < maxLg ) {
				car = System.in.read();
				if ( ( car < 0 ) || ( car == '\n' ) )
					break;
				lin[lg++] += car;
			}
		} catch ( IOException e ) {
			return ( null );
		}

		if ( ( car < 0 ) && ( lg == 0 ) )
			return ( null );
		return ( new String( lin, 0, lg ) );
	}

	public static void main( String args[] ) {
		MainOriginal myWork = new MainOriginal();
		myWork.solve();
	}

}
