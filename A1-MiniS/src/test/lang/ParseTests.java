package lang;

import org.junit.Test;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.PrintStream;

import static org.junit.Assert.fail;

public class ParseTests {
    /** Directory where the test input files are stored. */
    private static final File TEST_DIRECTORY = new File("testfiles");

    @Test public void minis_all() {
        Util.testValidSyntax(TEST_DIRECTORY, "minis_all.in");
    }

    @Test public void minis_short() {
        Util.testValidSyntax(TEST_DIRECTORY, "minis_short.in");
    }

    @Test public void numeral() {
        Util.testValidSyntax(TEST_DIRECTORY, "numeral.in");
    }

    @Test public void error1() {
        Util.testSyntaxError(TEST_DIRECTORY, "error1.in");
    }

    @Test public void error2() {
        Util.testSyntaxError(TEST_DIRECTORY, "error2.in");
    }
}
