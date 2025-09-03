package com.wondeveloper.common.service;

import com.wondeveloper.common.dto.SheetCreatedDto;

public interface SheetEventListener {

    void emitSheetCreated(SheetCreatedDto dto);
}
