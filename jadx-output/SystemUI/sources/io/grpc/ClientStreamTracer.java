package io.grpc;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public abstract class ClientStreamTracer {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class Factory {
    }

    public void inboundHeaders() {
    }

    public void inboundMessage(int i) {
    }

    public void inboundMessageRead(int i) {
    }

    public void inboundTrailers(Metadata metadata) {
    }

    public void outboundHeaders() {
    }

    public void outboundMessage(int i) {
    }

    public void outboundMessageSent(int i) {
    }

    public void streamClosed(Status status) {
    }

    public void streamCreated(Attributes attributes, Metadata metadata) {
    }
}
