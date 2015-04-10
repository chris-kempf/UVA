package com.kempf.uva732;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Stack;

class Main {
	private static int[] STACK_OPS;

	static {
		STACK_OPS = new int[ 1000 ];

		for ( int i = 0; i < 1000; ++i ) {
			STACK_OPS[i] = -1;
		}

		STACK_OPS[0] = 0;
	}

	private StringBuilder buffer = new StringBuilder( 32 );
	private List<String> anagrams = new ArrayList<String>();

	void solve() throws IOException {
		String input;
		Stack<Character> anagramStack = new Stack<Character>();
		StringBuilder buffer = new StringBuilder( 64000 );
		int[] stackOps = new int[ 1000 ];

		while ( ( input = Main.readln() ) != null ) {
			anagrams.clear();
			char[] source = input.toCharArray();
			char[] target = readNextNonEmptyLine().toCharArray();

			int limit = source.length * 2;
			if ( source.length != target.length ) {
				addAnagramsToBuffer( buffer );
				continue;
			}

			System.arraycopy( STACK_OPS, 0, stackOps, 0, limit );
			backtrack( anagramStack, source, target, stackOps, 1, limit );

			addAnagramsToBuffer( buffer );
		}

		System.out.print( buffer );
	}

	private void backtrack( Stack<Character> anagramStack, char[] source, char[] target, int[] trans, int nextOpIdx, int limit ) {
		if ( nextOpIdx == limit ) {
			if ( canContinue( anagramStack, source, target, trans, limit ) ) {
				anagrams.add( buildStackOps( trans, limit ) );
			}
		} else if ( possible( trans ) ) {
			if ( canContinue( anagramStack, source, target, trans, nextOpIdx ) ) {
				trans[nextOpIdx] = 0;
				backtrack( anagramStack, source, target, trans, nextOpIdx + 1, limit );
				trans[nextOpIdx] = 1;
				backtrack( anagramStack, source, target, trans, nextOpIdx + 1, limit );
			}
		}
	}

	private boolean canContinue( Stack<Character> anagramStack, char[] source, char[] target, int[] trans, int limit ) {
		anagramStack.clear();
		int sIdx = 0;
		int tIdx = 0;

		boolean isPossible = true;
		for ( int pIdx = 0; pIdx < limit && trans[pIdx] != -1; ++pIdx ) {
			if ( trans[pIdx] == 0 ) {
				if ( sIdx < source.length ) {
					anagramStack.push( source[sIdx++] );
				} else {
					return false;
				}
			} else {
				if ( anagramStack.isEmpty() || anagramStack.pop() != target[tIdx++] ) {
					isPossible = false;
					break;
				}
			}
		}

		return isPossible;
	}

	private void addAnagramsToBuffer( StringBuilder buffer ) {
		Collections.sort( anagrams );
		buffer.append( '[' ).append( '\n' );

		for ( int i = 0, len = anagrams.size(); i < len; ++i ) {
			buffer.append( anagrams.get( i ) ).append( '\n' );
		}

		buffer.append( ']' ).append( '\n' );
	}

	private boolean possible( int[] trans ) {
		int total = 0;

		for ( int i = 0; i < trans.length && trans[i] != -1; ++i ) {
			total += trans[0] == 0 ? 1 : -1;

			if ( total < 0 ) {
				return false;
			}
		}

		return true;
	}

	private String buildStackOps( int[] permIndices, int limit ) {
		buffer.setLength( 0 );

		for ( int i = 0; i < limit; ++i ) {
			buffer.append( permIndices[i] == 0 ? 'i' : 'o' ).append( ' ' );
		}

		return buffer.toString().trim();
	}

	private String readNextNonEmptyLine() throws IOException {
		String input = Main.readln();

		while ( input.length() == 0 ) {
			input = Main.readln();
		}

		return input;
	}

	private static BufferedReader br = new BufferedReader( new InputStreamReader( System.in ), 65536 );

	static String readln() throws IOException {
		return br.readLine();
	}

	public static void main( String args[] ) {
		Main myWork = new Main();

		try {
			myWork.solve();
		} catch ( Throwable t ) {
			t.printStackTrace();
		}
	}

}
