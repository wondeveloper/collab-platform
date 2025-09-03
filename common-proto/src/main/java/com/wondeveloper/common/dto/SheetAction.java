package com.wondeveloper.common.dto;

import java.time.Instant;

public interface SheetAction {

    Instant timestamp();
    String sheetName();
    String sheetId();
}
