package com.wondeveloper.collabservice.service;

import com.common.proto.UpdateCellRequest;
import com.common.proto.UpdateEvent;
import io.grpc.stub.StreamObserver;
import org.springframework.stereotype.Component;

@Component
public class UpdateCellStreamObserver implements StreamObserver<UpdateCellRequest> {

    private final StreamObserver<UpdateEvent> streamObserver;

    public UpdateCellStreamObserver(StreamObserver<UpdateEvent> streamObserver) {
        this.streamObserver = streamObserver;
    }

    @Override
    public void onNext(UpdateCellRequest updateCellRequest) {
        UpdateEvent updateEvent = UpdateEvent.newBuilder().setSheetId("sheet-1").build();
        this.streamObserver.onNext(updateEvent);
        this.streamObserver.onCompleted();
    }

    @Override
    public void onError(Throwable throwable) {
        this.streamObserver.onError(throwable);
    }

    @Override
    public void onCompleted() {
        this.streamObserver.onCompleted();
    }
}
