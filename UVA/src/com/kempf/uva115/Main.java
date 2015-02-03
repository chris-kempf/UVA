package com.kempf.uva115;

import java.io.IOException;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.StringTokenizer;

class Main {
	private int stepCount;
	private static final int UNSET = 1000;
	private Person closestCommonAncestor;
	private int nearestAncestorDiff = UNSET;

	void solve() {
		String input;
		StringTokenizer data;

		Map<String, Person> personMap = loadPersonMap();
		while ( ( input = Main.readln( 255 ) ) != null ) {
			data = new StringTokenizer( input );

			Person personA = personMap.get( data.nextToken() );
			Person personB = personMap.get( data.nextToken() );
			findRelation( personA, personB );
		}
	}

	private void findRelation( Person one, Person two ) {
		if ( one == null || two == null ) {
			System.out.println( "no relation" );
			return;
		}

		if ( !printDirectIfRelationExists( one, two ) ) {
			closestCommonAncestor = null;
			nearestAncestorDiff = UNSET;
			findClosestCommonAncestor( one, two );

			if ( closestCommonAncestor != null ) {
				printFromCommon( one, two );
			} else {
				System.out.println( "no relation" );
			}
		}
	}

	private void printFromCommon( Person one, Person two ) {
		int m = checkDirect( closestCommonAncestor, one );
		int n = checkDirect( closestCommonAncestor, two );

		if ( m == 1 && n == 1 ) {
			System.out.println( "sibling" );
		} else {
			m--;
			n--;
			int kCousin = Math.min( m, n );
			int removed = Math.abs( m - n );
			StringBuilder buffer = new StringBuilder( 128 );
			buffer.append( kCousin ).append( " cousin" );

			if ( removed > 0 ) {
				buffer.append( " removed " ).append( removed );
			}

			System.out.println( buffer );
		}
	}

	private void findClosestCommonAncestor( Person one, Person two ) {
		for ( Person parent : one.parents ) {
			int dist = checkDirect( parent, two );

			if ( dist != UNSET ) {
				if ( nearestAncestorDiff == UNSET || dist < nearestAncestorDiff ) {
					closestCommonAncestor = parent;
					nearestAncestorDiff = dist;
				}
			}

			findClosestCommonAncestor( parent, two );
		}
	}

	private boolean printDirectIfRelationExists( Person one, Person two ) {
		int directRelationFromA = checkDirect( one, two );

		if ( directRelationFromA != UNSET ) {
			if ( directRelationFromA > 0 ) {
				String greatString = getGreatString( directRelationFromA );

				if ( greatString.length() > 0 ) {
					System.out.println( greatString + " parent" );
				} else {
					System.out.println( "parent" );
				}
			} else {
				String greatString = getGreatString( -directRelationFromA );

				if ( greatString.length() > 0 ) {
					System.out.println( greatString + " child" );
				} else {
					System.out.println( "child" );
				}
			}
			return true;
		} else {
			return false;
		}
	}

	private String getGreatString( int distance ) {
		StringBuilder buffer = new StringBuilder( 128 );

		while ( distance > 1 ) {
			if ( distance > 2 ) {
				buffer.append( "great" );
			}
			--distance;

			if ( distance > 1 ) {
				buffer.append( " " );
			}

			if ( distance == 1 ) {
				buffer.append( "grand" );
			}
		}

		return buffer.toString();
	}

	private int checkDirect( Person one, Person two ) {
		stepCount = UNSET;
		down( one, two, 0 );

		if ( stepCount != UNSET ) {
			return stepCount;
		}

		up( one, two, 0 );
		return stepCount;
	}

	private void up( Person one, Person two, int steps ) {
		if ( stepCount != UNSET ) {
			return;
		}

		for ( Person parent : one.parents ) {
			if ( two.equals( parent ) ) {
				stepCount = steps - 1;
			} else {
				up( parent, two, steps - 1 );
			}
		}
	}

	private void down( Person one, Person two, int steps ) {
		if ( stepCount != UNSET ) {
			return;
		}

		for ( Person child : one.children ) {
			if ( two.equals( child ) ) {
				stepCount = steps + 1;
			} else {
				down( child, two, steps + 1 );
			}
		}
	}

	private Map<String, Person> loadPersonMap() {
		Map<String, Person> nameToPerson = new HashMap<String, Person>();
		String input;
		StringTokenizer data;
		String parentName = null;
		String childName = null;

		while ( ( input = Main.readln( 255 ) ) != null ) {
			data = new StringTokenizer( input );
			if ( data.hasMoreElements() && childName == null ) {
				childName = data.nextToken();
			}

			if ( "no.child".equalsIgnoreCase( childName ) ) {
				break;
			}

			if ( data.hasMoreElements() ) {
				parentName = data.nextToken();
			}

			if ( childName != null && parentName != null ) {
				Person parent = getPerson( parentName, nameToPerson );
				Person child = getPerson( childName, nameToPerson );
				parent.addChild( child );
				child.addParent( parent );
				childName = null;
				parentName = null;
			}
		}

		return nameToPerson;
	}

	private Person getPerson( String name, Map<String, Person> nameToPerson ) {
		Person person = nameToPerson.get( name );

		if ( person == null ) {
			person = new Person( name );
			nameToPerson.put( name, person );
		}

		return person;
	}

	private static class Person {
		private String name;
		private List<Person> parents = new LinkedList<Person>();
		private List<Person> children = new LinkedList<Person>();

		public Person( String name ) {
			this.name = name;
		}

		public void addParent( Person parent ) {
			parents.add( parent );
		}

		public void addChild( Person child ) {
			children.add( child );
		}

		@Override
		public int hashCode() {
			final int prime = 31;
			int result = 1;
			result = prime * result + ( ( name == null ) ? 0 : name.hashCode() );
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
			Person other = (Person) obj;
			if ( name == null ) {
				if ( other.name != null )
					return false;
			} else if ( !name.equals( other.name ) )
				return false;
			return true;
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
