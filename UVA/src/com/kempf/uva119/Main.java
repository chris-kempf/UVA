package com.kempf.uva119;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.StringTokenizer;

class Main {

	void solve() {
		String input;
		StringTokenizer data;
		boolean processedOne = false;

		while ( ( input = Main.readln( 255 ) ) != null ) {
			if ( processedOne ) {
				System.out.println( "" );
			}

			data = new StringTokenizer( input );
			int numPeople = Integer.parseInt( data.nextToken() );
			data = new StringTokenizer( Main.readln( 255 ) );
			Map<String, Person> nameToPerson = new HashMap<String, Person>();
			int idx = 0;

			while ( data.hasMoreElements() ) {
				Person person = new Person( idx, data.nextToken() );
				nameToPerson.put( person.getName(), person );
				++idx;
			}

			for ( int i = 0; i < numPeople; ++i ) {
				data = new StringTokenizer( Main.readln( 255 ) );

				String name = data.nextToken();
				Person person = nameToPerson.get( name );
				person.setBudget( Integer.parseInt( data.nextToken() ) );
				int peopleGifted = Integer.parseInt( data.nextToken() );

				for ( int j = 0; j < peopleGifted; ++j ) {
					person.addRecipient( data.nextToken() );
				}
			}

			giveGifts( nameToPerson );
			processedOne = true;
		}
	}

	private void giveGifts( Map<String, Person> nameToPerson ) {
		List<Person> people = new ArrayList<Person>( nameToPerson.values() );
		Collections.sort( people );

		for ( Person person : people ) {
			int giftsGivenPerPerson = person.giftsGivenPerPerson();

			for ( String recipient : person.recipients ) {
				nameToPerson.get( recipient ).gotGift( giftsGivenPerPerson );
			}
		}

		for ( Person person : people ) {
			System.out.println( person.name + " " + person.netChange() );
		}
	}

	private static class Person implements Comparable<Person> {
		private int idx;
		private String name;
		private int budget;
		private List<String> recipients = new ArrayList<String>();
		private int giftsReceived;
		private int giftsGiven;
		private int holdback;

		public Person( int idx, String name ) {
			this.idx = idx;
			this.name = name;
		}

		public String getName() {
			return name;
		}

		public void setBudget( int budget ) {
			this.budget = budget;
		}

		public void addRecipient( String name ) {
			recipients.add( name );
		}

		public int netChange() {
			return giftsReceived - budget + holdback;
		}

		public int giftsGivenPerPerson() {
			if ( recipients.size() == 0 ) {
				holdback = budget;
				return 0;
			}

			int giftsPerPerson = budget / recipients.size();
			giftsGiven = giftsPerPerson * recipients.size();

			if ( giftsGiven == 0 ) {
				holdback = budget;
			} else {
				holdback = budget - giftsGiven;
			}

			return giftsPerPerson;
		}

		public void gotGift( int gift ) {
			giftsReceived += gift;
		}

		@Override
		public int compareTo( Person o ) {
			return idx - o.idx;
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
		Main myWork = new Main();
		myWork.solve();
	}

}
