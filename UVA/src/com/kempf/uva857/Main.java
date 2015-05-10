package com.kempf.uva857;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.StringTokenizer;
import java.util.TreeMap;

class Main {

	void solve() throws IOException {
		String input;

		while ( ( input = readNextNonEmptyLine() ) != null ) {
			int notes = Integer.parseInt( input.trim() );

			if ( notes == -1 ) {
				System.out.println( -1 );
				break;
			}

			NoteManager maestro = new NoteManager();
			for ( int i = 0; i < notes; ++i ) {
				maestro.addNote( Note.createNote( readNextNonEmptyLine() ) );
			}

			List<Note> music = maestro.getSymphony();
			System.out.println( music.size() );
			for ( Note note : music ) {
				System.out.println( note );
			}
		}
	}

	private static class NoteManager {
		private Map<Time, List<Note>> quantumToNote = new TreeMap<Time, List<Note>>();
		private Set<Integer> indexOfNotesToDelete = new HashSet<Integer>();

		public void addNote( Note note ) {
			getListForQuantum( note.getQuantized() ).add( note );
		}

		public List<Note> getSymphony() {
			List<Note> music = new ArrayList<Note>();

			for ( Time time : quantumToNote.keySet() ) {
				List<Note> notes = filter( quantumToNote.get( time ) );
				Collections.sort( notes );
				music.addAll( notes );
			}

			return music;
		}

		private List<Note> filter( List<Note> notes ) {
			indexOfNotesToDelete.clear();
			int len = notes.size();

			for ( int i = 0; i < len; ++i ) {
				Note iNote = notes.get( i );
				if ( iNote.event == EventType.NoteOff ) {
					continue;
				}

				EventType flipped = EventType.flip( iNote.event );

				for ( int j = i + 1; j < len; ++j ) {
					if ( iNote.id == notes.get( j ).id && notes.get( j ).event == flipped ) {
						indexOfNotesToDelete.add( i );
						indexOfNotesToDelete.add( j );
						break;
					}
				}
			}

			List<Note> filtered = new ArrayList<Note>();
			for ( int i = 0; i < len; ++i ) {
				if ( !indexOfNotesToDelete.contains( i ) ) {
					filtered.add( notes.get( i ) );
				}
			}

			return filtered;
		}

		private List<Note> getListForQuantum( Time quantum ) {
			List<Note> notes = quantumToNote.get( quantum );

			if ( notes == null ) {
				notes = new ArrayList<Note>();
				quantumToNote.put( quantum, notes );
			}

			return notes;
		}
	}

	protected static class Time implements Comparable<Time> {
		private int measure;
		private int beat;
		private int tick;

		public Time( int measure, int beat, int tick ) {
			this.measure = measure;
			this.beat = beat;
			this.tick = tick;
		}

		@Override
		public int hashCode() {
			final int prime = 31;
			int result = 1;
			result = prime * result + beat;
			result = prime * result + measure;
			result = prime * result + tick;
			return result;
		}

		@Override
		public boolean equals( Object obj ) {
			if ( this == obj ) {
				return true;
			}
			if ( obj == null ) {
				return false;
			}
			if ( getClass() != obj.getClass() ) {
				return false;
			}
			Time other = (Time) obj;
			if ( beat != other.beat ) {
				return false;
			}
			if ( measure != other.measure ) {
				return false;
			}
			if ( tick != other.tick ) {
				return false;
			}
			return true;
		}

		@Override
		public int compareTo( Time o ) {
			int mDif = measure - o.measure;
			if ( mDif != 0 ) {
				return mDif;
			}

			int bDif = beat - o.beat;
			if ( bDif != 0 ) {
				return bDif;
			}

			return tick - o.tick;
		}

		@Override
		public String toString() {
			return "Time [measure=" + measure + ", beat=" + beat + ", tick=" + tick + "]";
		}

	}

	protected static class Note implements Comparable<Note> {

		public static Note createNote( String note ) {
			StringTokenizer toke = new StringTokenizer( note );

			EventType noteType = EventType.loadType( toke.nextToken() );
			int noteId = Integer.parseInt( toke.nextToken() );
			Time exact = new Time( Integer.parseInt( toke.nextToken() ), Integer.parseInt( toke.nextToken() ), Integer.parseInt( toke.nextToken() ) );

			return new Note( noteId, noteType, exact );
		}

		private final int id;
		private final EventType event;
		private final Time exact;
		private final Time quantized;

		public Note( int id, EventType event, Time exact ) {
			this.id = id;
			this.event = event;
			this.exact = exact;
			quantized = quantize();
		}

		public int getId() {
			return id;
		}

		public Time getQuantized() {
			return quantized;
		}

		public String toString() {
			StringBuilder buffer = new StringBuilder( 16 );

			buffer.append( event.getDesc() ).append( ' ' ).append( id ).append( ' ' ).append( quantized.measure ).append( ' ' )
					.append( quantized.beat ).append( ' ' ).append( quantized.tick );
			return buffer.toString();
		}

		public EventType getEvent() {
			return event;
		}

		public Time getExact() {
			return exact;
		}

		public Time quantize() {
			int exactTick = exact.tick;
			int quantizedMeasure = exact.measure;
			int quantizedBeat = exact.beat;
			int quantizedTick = 0;

			if ( exactTick < 30 ) {
				quantizedTick = 0;
			} else if ( exactTick >= 30 && exactTick < 90 ) {
				quantizedTick = 60;
			} else if ( exactTick >= 90 && exactTick < 150 ) {
				quantizedTick = 120;
			} else if ( exactTick >= 150 && exactTick < 210 ) {
				quantizedTick = 180;
			} else if ( exactTick >= 210 && exactTick < 270 ) {
				quantizedTick = 240;
			} else if ( exactTick >= 270 && exactTick < 330 ) {
				quantizedTick = 300;
			} else if ( exactTick >= 330 && exactTick < 390 ) {
				quantizedTick = 360;
			} else if ( exactTick >= 390 && exactTick < 450 ) {
				quantizedTick = 420;
			} else {
				quantizedTick = 0;
				++quantizedBeat;

				if ( quantizedBeat == 5 ) {
					quantizedBeat = 1;
					++quantizedMeasure;
				}
			}

			return new Time( quantizedMeasure, quantizedBeat, quantizedTick );
		}

		@Override
		public int compareTo( Note o ) {
			return exact.compareTo( o.exact );
		}

	}

	protected static enum EventType {
		NoteOn( "1" ), NoteOff( "0" );

		public static EventType flip( EventType cur ) {
			if ( cur == NoteOn ) {
				return NoteOff;
			} else {
				return NoteOn;
			}
		}

		public static EventType loadType( String typeStr ) {
			if ( "1".equals( typeStr ) ) {
				return NoteOn;
			} else {
				return NoteOff;
			}
		}

		public String getDesc() {
			return desc;
		}

		private String desc;

		private EventType( String desc ) {
			this.desc = desc;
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

	static class InputReader {
		private BufferedReader reader;
		private StringTokenizer tokenizer;

		public InputReader( InputStream stream ) {
			reader = new BufferedReader( new InputStreamReader( stream ) );
			tokenizer = null;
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

		public int nextInt() {
			String next = next();

			if ( next == null ) {
				return -1;
			}

			return Integer.parseInt( next );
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
