package com.kempf.uva857;

import junit.framework.TestCase;

import com.kempf.uva857.Main.EventType;
import com.kempf.uva857.Main.Note;
import com.kempf.uva857.Main.Time;

public class TestMain extends TestCase {

	public void testNote() {
		Note note = Note.createNote( "1 35 23 1 6" );

		assertEquals( EventType.NoteOn, note.getEvent() );
		assertEquals( 35, note.getId() );

		Time qu = new Time( 23, 1, 0 );
		assertEquals( qu, note.quantize() );
	}

	public void testBunchaQuanta() {
		Note note = Note.createNote( "1 52 23 1 17" );
		Time qu = new Time( 23, 1, 0 );
		assertEquals( qu, note.quantize() );

		note = Note.createNote( "1 43 23 2 10" );
		qu = new Time( 23, 2, 0 );
		assertEquals( qu, note.quantize() );

		note = Note.createNote( "0 52 23 3 15" );
		qu = new Time( 23, 3, 0 );
		assertEquals( qu, note.quantize() );

		note = Note.createNote( "0 35 23 3 252" );
		qu = new Time( 23, 3, 240 );
		assertEquals( qu, note.quantize() );

		note = Note.createNote( "1 35 23 4 473" );
		qu = new Time( 24, 1, 0 );
		assertEquals( qu, note.quantize() );

		note = Note.createNote( "1 33 23 4 478" );
		qu = new Time( 24, 1, 0 );
		assertEquals( qu, note.quantize() );

		note = Note.createNote( "0 43 24 1 11" );
		qu = new Time( 24, 1, 0 );
		assertEquals( qu, note.quantize() );

		note = Note.createNote( "0 33 24 1 12" );
		qu = new Time( 24, 1, 0 );
		assertEquals( qu, note.quantize() );

		note = Note.createNote( "0 35 24 2 3" );
		qu = new Time( 24, 2, 0 );
		assertEquals( qu, note.quantize() );
	}
}
