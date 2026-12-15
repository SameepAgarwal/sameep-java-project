package org.project.common;

import java.util.List;

public interface TablePrintable {
    String printInTableFormatHeader(List<Integer> widths);
    String printInTableFormatRow(List<Integer> widths);
}
