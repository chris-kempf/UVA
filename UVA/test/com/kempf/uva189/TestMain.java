package com.kempf.uva189;

import java.util.ArrayList;
import java.util.List;

import junit.framework.TestCase;

import com.kempf.uva189.Main.LexResult;
import com.kempf.uva189.Main.PascalLexer;
import com.kempf.uva189.Main.PascalUnit;

public class TestMain extends TestCase {

	public void testEmptyParse() {
		LexResult result = PascalUnit.lexNext( "         ", 0 );
		assertEquals( 0, result.getUnitCount() );
	}

	public void testCommentAndPlus() {
		LexResult result = PascalUnit.lexNext( "   { fuck off } +    ", 0 );
		assertEquals( 0, result.getUnitCount() );
	}

	public void testParsePast() {
		LexResult result = PascalUnit.lexNext( "   { fuck off } +    ", 25 );
		assertEquals( 0, result.getUnitCount() );
	}

	public void testIdentifierAnsReservedWordParse() {
		String ident = "_HAVE_IDENT ";
		LexResult result = PascalUnit.lexNext( ident, 0 );
		assertEquals( 1, result.getUnitCount() );
		assertEquals( 11, result.getIdx() );

		result = PascalUnit.lexNext( "OU812_ + FUCKER", 0 );
		assertEquals( 1, result.getUnitCount() );
		result = PascalUnit.lexNext( "OU812_ + FUCKER", result.getIdx() );
		assertEquals( 1, result.getUnitCount() );
		result = PascalUnit.lexNext( "OU812_ + FUCKER", result.getIdx() );
		assertEquals( 1, result.getUnitCount() );
		assertEquals( 0, PascalUnit.lexNext( "OU812_ + FUCKER", result.getIdx() ).getUnitCount() );
	}

	public void testDigitParse() {
		LexResult result = PascalUnit.lexNext( "4", 0 );
		assertEquals( 1, result.getUnitCount() );

		result = PascalUnit.lexNext( "4.67", 0 );
		assertEquals( 1, result.getUnitCount() );

		PascalUnit.lexNext( "4.67E-46", 0 );
		assertEquals( 1, result.getUnitCount() );
	}

	public void testAnotherDigit() {
		PascalLexer lex = new PascalLexer();
		List<String> prog = new ArrayList<String>();
		prog.add( "4E-4-78" );

		assertEquals( 3, lex.lex( prog ) );
	}

	public void testHexParse() {
		LexResult result = PascalUnit.lexNext( "$34aF + $ABCDEF", 0 );
		assertEquals( 1, result.getUnitCount() );
		assertEquals( 5, result.getIdx() );
	}

	public void testLexer() {
		PascalLexer lex = new PascalLexer();
		List<String> prog = new ArrayList<String>();
		prog.add( "_FRANK:=$A" );

		assertEquals( 3, lex.lex( prog ) );

		prog.clear();
		prog.add( "_FRANK:=$A+67.32E45 / BOBBIE" );
		assertEquals( 7, lex.lex( prog ) );

		prog.clear();
		prog.add( "ch : array [1..20] of Char;" );
		assertEquals( 7, lex.lex( prog ) );

		prog.clear();
		prog.add( "TEMP.FIRST := 5.0E-2;" );
		assertEquals( 4, lex.lex( prog ) );

		prog.clear();
		prog.add( "TEMP.FIRST :={djdkdk} 5.0E-2;" );
		assertEquals( 4, lex.lex( prog ) );

		prog.clear();
		prog.add( "x := -3" );
		assertEquals( 4, lex.lex( prog ) );
	}

	public void testSample() {
		PascalLexer lex = new PascalLexer();
		List<String> prog = new ArrayList<String>();
		prog.add( "PROGRAM SAMPLEINPUT;" );
		assertEquals( 2, lex.lex( prog ) );

		prog.clear();
		prog.add( "VAR TEMP : RECORD FIRST, SECOND : REAL; END;" );
		assertEquals( 7, lex.lex( prog ) );

		prog.clear();
		prog.add( "BEGIN {Ignore this }" );
		assertEquals( 1, lex.lex( prog ) );

		prog.clear();
		prog.add( "TEMP.FIRST := 5.0E-2;" );
		assertEquals( 4, lex.lex( prog ) );

		prog.clear();
		prog.add( "READLN (TEMP.SECOND); " );
		assertEquals( 4, lex.lex( prog ) );

		prog.clear();
		prog.add( "WRITELN ('THE ANSWER IS', TEMP.FIRST * TEMP.SECOND : 7 : 3)" );
		assertEquals( 10, lex.lex( prog ) );
	}

	public void testLexString() {
		LexResult result = PascalUnit.lexNext( "  ' fhd fjdk' ", 0 );
		assertEquals( 1, result.getUnitCount() );
		assertEquals( 13, result.getIdx() );

		result = PascalUnit.lexNext( "''''", 0 );
		assertEquals( 1, result.getUnitCount() );
		assertEquals( 4, result.getIdx() );

		result = PascalUnit.lexNext( "''", 0 );
		assertEquals( 1, result.getUnitCount() );
	}

	public void testAdHoc() {
		PascalLexer lex = new PascalLexer();
		List<String> prog = new ArrayList<String>();
		prog.add( "A := 'FKLDJ''FDJDL' + 67;" );
		assertEquals( 5, lex.lex( prog ) );

		prog.clear();
		prog.add( "'3''45''' + READY / 2.0E3" );
		assertEquals( 5, lex.lex( prog ) );

		prog.clear();
		prog.add( "ch:array['a' .. 'z'] of Char;" );
		assertEquals( 7, lex.lex( prog ) );

		prog.clear();
		prog.add( "WRITELN ('''a is b''s', TEMP.FIRST <> TEMP.SECOND : 7 : 3);" );
		assertEquals( 10, lex.lex( prog ) );

		prog.clear();
		prog.add( "iden:=($abFe90+1e-90)*2;" );
		assertEquals( 8, lex.lex( prog ) );

		prog.clear();
		prog.add( "@iden:=($abFe90+1e-90)*2;" );
		assertEquals( 9, lex.lex( prog ) );

		prog.clear();
		prog.add( "_ + 2^5 / _;" );
		assertEquals( 7, lex.lex( prog ) );

		prog.clear();
		prog.add( "Boolean array sieve[2:1000];" );
		assertEquals( 6, lex.lex( prog ) );
		
		prog.clear();
		prog.add( "sieve[i] := false");
		assertEquals( 5, lex.lex( prog ) );
		
		prog.clear();
		prog.add( "procedure eliminate(p);");
		assertEquals( 4, lex.lex( prog ) );
		
		prog.clear();
		prog.add( " Boolean array sieve[i];");
		assertEquals( 5, lex.lex( prog ) );
		
		prog.clear();
		prog.add( "p step p");
		assertEquals( 3, lex.lex( prog ) );
		
		prog.clear();
		prog.add( " for i := 2*p step p until 1000 do");
		assertEquals( 11, lex.lex( prog ) );
	}
}
