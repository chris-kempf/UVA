package com.kempf.uva489;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.HashSet;
import java.util.Set;

class Main {
	private static final String WIN = "You win.";
	private static final String LOSE = "You lose.";
	private static final String PANSY = "You chickened out.";

	void solve() throws IOException {
		String input;
		Set<Character> answerSet = new HashSet<Character>();

		while ( ( input = Main.readln() ) != null ) {
			int round = Integer.parseInt( input );

			if ( round == -1 ) {
				break;
			}

			String answer = Main.readln().trim();
			String guesses = Main.readln().trim();

			populateCharSet( answer, answerSet );
			playGame( round, guesses, answerSet );
		}
	}

	private void playGame( int round, String guesses, Set<Character> answer ) {
		System.out.println( "Round " + round );
		int wrong = 0;

		for ( char c : guesses.toCharArray() ) {
			if ( !answer.contains( c ) ) {
				++wrong;
			} else {
				answer.remove( c );
			}

			if ( wrong == 7 ) {
				System.out.println( LOSE );
				return;
			}

			if ( answer.isEmpty() ) {
				System.out.println( WIN );
				return;
			}
		}

		System.out.println( PANSY );
	}

	private void populateCharSet( String word, Set<Character> set ) {
		set.clear();

		for ( char c : word.toCharArray() ) {
			set.add( c );
		}
	}

	private String readNextNonEmptyLine() throws IOException {
		String input = Main.readln();

		while ( input.trim().isEmpty() ) {
			input = Main.readln();
		}

		return input;
	}

	private static BufferedReader br = new BufferedReader( new InputStreamReader( System.in ), 65536 );

	static String readln() throws IOException {
		return br.readLine();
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
