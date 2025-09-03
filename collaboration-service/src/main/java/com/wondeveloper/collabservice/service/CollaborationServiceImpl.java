package com.wondeveloper.collabservice.service;

import com.common.proto.*;
import com.wondeveloper.collabservice.config.CreateEventProducer;
import com.wondeveloper.collabservice.config.UpdateEventProducer;
import com.wondeveloper.collabservice.mapper.EntityMapper;
import com.wondeveloper.common.dto.SheetCreatedDto;
import com.wondeveloper.common.dto.SheetUpdatedDto;
import com.wondeveloper.common.service.SheetEventListener;
import io.grpc.stub.StreamObserver;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.UUID;

@Service
public class CollaborationServiceImpl extends CollaborationServiceGrpc.CollaborationServiceImplBase{

    @Autowired
    private SheetEventListener sheetEventListener;

    @Autowired
    private CreateEventProducer createEventProducer;

    @Autowired
    private UpdateEventProducer updateEventProducer;


    @Override
    public void createSheet(CreateSheetRequest request, StreamObserver<CreateSheetResponse> responseObserver) {
        String sheetId = UUID.randomUUID().toString();
        SheetCreatedDto sheetCreatedDto = EntityMapper.ToSheetCreatedDto(request, sheetId, request.getUserId());
        createEventProducer.emitEvents(sheetCreatedDto);
        CreateSheetResponse createSheetResponse = CreateSheetResponse.newBuilder()
                .setSheetId(sheetId)
                .setSheetName(request.getSheetName())
                .setOwnerId(request.getUserId())
                .setCreatedAt(Instant.ofEpochSecond(Instant.MAX.getEpochSecond()).toString())
                .build();
        responseObserver.onNext(createSheetResponse);
    }

    @Override
    public void updateCell(UpdateCellRequest request, StreamObserver<UpdateCellResponse> responseObserver) {
        SheetUpdatedDto sheetUpdatedDto = EntityMapper.ToSheetUpdatedDto(request, request.getSheetId(), request.getUserId());
        updateEventProducer.emitEvents(sheetUpdatedDto);
        super.updateCell(request, responseObserver);
    }

    @Override
    public StreamObserver<UpdateCellRequest> steamUpdates(StreamObserver<UpdateEvent> responseObserver) {
        return super.steamUpdates(responseObserver);
    }
}
