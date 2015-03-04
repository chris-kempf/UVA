package com.kempf.uva124;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		String variables;
		String constraints;
		boolean printedOne = false;

		while ( ( variables = Main.readln() ) != null ) {
			constraints = Main.readln();

			if ( printedOne ) {
				System.out.println();
			}

			processInputs( variables, constraints );
			printedOne = true;
		}
	}

	private void processInputs( String variables, String constraints ) {
		VariableManager varManager = getVariableManager( variables );
		ConstraintManager conManager = getConstraintManager( constraints );
		List<String> validOrderings = new ArrayList<String>();

		backtrackButNotReallyBacktracking( varManager, conManager, new Ordering(), validOrderings );

		Collections.sort( validOrderings );
		for ( String ordering : validOrderings ) {
			System.out.println( ordering );
		}
	}

	private void backtrackButNotReallyBacktracking( VariableManager varManager, ConstraintManager conManager, Ordering ordering,
			List<String> validOrderings ) {

		if ( ordering.isValid( conManager ) ) {
			Set<Character> unused = varManager.getUnusedVariables( ordering );

			if ( unused.isEmpty() ) {
				validOrderings.add( ordering.getOrdering() );
			} else {
				for ( char var : unused ) {
					Ordering copy = new Ordering( ordering );
					copy.addVariable( var );
					backtrackButNotReallyBacktracking( varManager, conManager, copy, validOrderings );
				}
			}
		}
	}

	private ConstraintManager getConstraintManager( String constraints ) {
		ConstraintManager conManager = new ConstraintManager();
		StringTokenizer tokenizer = new StringTokenizer( constraints );

		while ( tokenizer.hasMoreElements() ) {
			conManager.addConstraint( new Constraint( tokenizer.nextToken().charAt( 0 ), tokenizer.nextToken().charAt( 0 ) ) );
		}

		return conManager;
	}

	private VariableManager getVariableManager( String variables ) {
		VariableManager manager = new VariableManager();
		StringTokenizer tokenizer = new StringTokenizer( variables );

		while ( tokenizer.hasMoreElements() ) {
			manager.addVariable( tokenizer.nextToken().charAt( 0 ) );
		}

		return manager;
	}

	private static class VariableManager {
		private Set<Character> variables = new HashSet<Character>();

		public void addVariable( char var ) {
			variables.add( var );
		}

		public Set<Character> getUnusedVariables( Ordering ordering ) {
			return getSetDifference( ordering.charToIdx.keySet() );
		}

		private Set<Character> getSetDifference( Collection<Character> used ) {
			Set<Character> universe = new HashSet<Character>( variables );
			universe.removeAll( used );
			return universe;
		}
	}

	private static class Ordering {
		private int nextIdx;
		private Map<Character, Integer> charToIdx = new HashMap<Character, Integer>();

		public Ordering() {

		}

		public Ordering( Ordering original ) {
			this.nextIdx = original.nextIdx;
			this.charToIdx = new HashMap<Character, Integer>( original.charToIdx );
		}

		public String getOrdering() {
			char[] ord = new char[ charToIdx.size() ];

			for ( Entry<Character, Integer> entry : charToIdx.entrySet() ) {
				ord[entry.getValue()] = entry.getKey();
			}

			return new String( ord );
		}

		public boolean isValid( ConstraintManager constraintManager ) {
			for ( Constraint constraint : constraintManager.constraints ) {
				if ( charToIdx.containsKey( constraint.beforeVar ) ) {
					if ( charToIdx.containsKey( constraint.afterVar ) && charToIdx.get( constraint.beforeVar ) > charToIdx.get( constraint.afterVar ) ) {
						return false;
					}
				}

				if ( charToIdx.containsKey( constraint.afterVar ) && !charToIdx.containsKey( constraint.beforeVar ) ) {
					return false;
				}
			}

			return true;
		}

		public void addVariable( char var ) {
			charToIdx.put( var, nextIdx++ );
		}
	}

	public static class ConstraintManager {
		private List<Constraint> constraints = new ArrayList<Constraint>();

		public void addConstraint( Constraint constraint ) {
			constraints.add( constraint );
		}
	}

	private static class Constraint {
		private char beforeVar;
		private char afterVar;

		public Constraint( char beforeVar, char afterVar ) {
			this.beforeVar = beforeVar;
			this.afterVar = afterVar;
		}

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
