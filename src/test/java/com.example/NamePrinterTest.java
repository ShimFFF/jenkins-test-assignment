package com.example;

import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.assertEquals;

class NamePrinterTest {

    @Test
    void testPrintName() {
        // given
        NamePrinter printer = new NamePrinter();
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outputStream));

        // when
        printer.printName("Alice");

        // then
        String printed = outputStream.toString().trim();
        assertEquals("Name: Alice", printed);
    }

    @Test
    void testPrintMyName() {
        // given
        NamePrinter printer = new NamePrinter();
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outputStream));

        // when
        printer.printMyName();

        // then
        String printed = outputStream.toString().trim();
        assertEquals("Name: 202235069 shimsewon", printed);
    }
}
