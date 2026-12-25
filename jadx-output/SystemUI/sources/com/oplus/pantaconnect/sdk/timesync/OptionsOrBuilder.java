package com.oplus.pantaconnect.sdk.timesync;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageLiteOrBuilder;
import com.oplus.pantaconnect.sdk.timesync.Options;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public interface OptionsOrBuilder extends MessageLiteOrBuilder {
    Options.DetailsCase getDetailsCase();

    String getDeviceId();

    ByteString getDeviceIdBytes();

    SocketOptions getSocketOptions();

    boolean hasSocketOptions();
}
