package com.oplus.pantaconnect.sdk.extensions.internal.networkmgr;

import com.google.protobuf.ByteString;
import com.oplus.pantaconnect.sdk.RequestScope;
import com.oplus.pantaconnect.sdk.ResultCode;
import com.oplus.pantaconnect.sdk.SealedResult;
import com.oplus.pantaconnect.sdk.exception.ServerRemoteException;
import com.oplus.pantaconnect.sdk.extensions.networkmgr.Offset;
import com.oplus.pantaconnect.sdk.extensions.networkmgr.Options;
import com.oplus.pantaconnect.sdk.extensions.networkmgr.SocketOptions;
import com.oplus.pantaconnect.sdk.extensions.networkmgr.TimeSync;
import com.oplus.pantaconnect.sdk.ipc.AppIpc;
import java.lang.invoke.VarHandle;
import java.util.concurrent.CompletableFuture;
import kotlin.collections.ArraysKt___ArraysJvmKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class RealTimeSync implements TimeSync {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Offset calibrate$lambda$2(RealTimeSync realTimeSync, Options options, boolean z) throws ServerRemoteException {
        SealedResult from = SealedResult.parseFrom(AppIpc.remoteRequest$default(RequestScope.NETWORK_MANAGER, "calibrateTimeSync", null, ArraysKt___ArraysJvmKt.plus(new byte[]{z ? (byte) 1 : (byte) 0}, realTimeSync.toByteArray((SocketOptions) options)), 4, null));
        if (from.getResultCode() == ResultCode.SUCCESS) {
            return realTimeSync.toOffset(from.getData());
        }
        throw new ServerRemoteException(from.getResultCode().getNumber(), from.getMessage());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Options start$lambda$0(RealTimeSync realTimeSync, Options options) throws ServerRemoteException {
        SealedResult from = SealedResult.parseFrom(AppIpc.remoteRequest$default(RequestScope.NETWORK_MANAGER, "startTimeSync", null, realTimeSync.toByteArray((SocketOptions) options), 4, null));
        if (from.getResultCode() == ResultCode.SUCCESS) {
            return realTimeSync.toOptions(from.getData());
        }
        throw new ServerRemoteException(from.getResultCode().getNumber(), from.getMessage());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean stop$lambda$1(RealTimeSync realTimeSync, Options options) throws ServerRemoteException {
        SealedResult from = SealedResult.parseFrom(AppIpc.remoteRequest$default(RequestScope.NETWORK_MANAGER, "stopTimeSync", null, realTimeSync.toByteArray((SocketOptions) options), 4, null));
        if (from.getResultCode() == ResultCode.SUCCESS) {
            return Boolean.valueOf(from.getData().toByteArray()[0] == 1);
        }
        throw new ServerRemoteException(from.getResultCode().getNumber(), from.getMessage());
    }

    private final byte[] toByteArray(SocketOptions socketOptions) {
        return com.oplus.pantaconnect.sdk.timesync.Options.newBuilder().setDeviceId(socketOptions.getDeviceId()).setSocketOptions(com.oplus.pantaconnect.sdk.timesync.SocketOptions.newBuilder().setIp(socketOptions.getIp()).setPort(socketOptions.getPort()).build()).build().toByteArray();
    }

    private final Offset toOffset(ByteString byteString) {
        com.oplus.pantaconnect.sdk.timesync.Offset from = com.oplus.pantaconnect.sdk.timesync.Offset.parseFrom(byteString);
        return new Offset(from.getWallTimeOffset(), from.getBootTimeOffset(), from.getRttTime(), from.getDeviation());
    }

    private final SocketOptions toOptions(ByteString byteString) {
        com.oplus.pantaconnect.sdk.timesync.Options from = com.oplus.pantaconnect.sdk.timesync.Options.parseFrom(byteString);
        return new SocketOptions(from.getDeviceId(), from.getSocketOptions().getIp(), from.getSocketOptions().getPort());
    }

    @Override // com.oplus.pantaconnect.sdk.extensions.networkmgr.TimeSync
    public CompletableFuture<Offset> calibrate(Options options, boolean z) {
        RealTimeSync$$ExternalSyntheticLambda2 realTimeSync$$ExternalSyntheticLambda2 = new RealTimeSync$$ExternalSyntheticLambda2();
        realTimeSync$$ExternalSyntheticLambda2.f$0 = this;
        realTimeSync$$ExternalSyntheticLambda2.f$1 = options;
        realTimeSync$$ExternalSyntheticLambda2.f$2 = z;
        VarHandle.storeStoreFence();
        return CompletableFuture.supplyAsync(realTimeSync$$ExternalSyntheticLambda2);
    }

    @Override // com.oplus.pantaconnect.sdk.extensions.networkmgr.TimeSync
    public CompletableFuture<Options> start(Options options) {
        RealTimeSync$$ExternalSyntheticLambda0 realTimeSync$$ExternalSyntheticLambda0 = new RealTimeSync$$ExternalSyntheticLambda0(0);
        realTimeSync$$ExternalSyntheticLambda0.f$0 = this;
        realTimeSync$$ExternalSyntheticLambda0.f$1 = options;
        VarHandle.storeStoreFence();
        return CompletableFuture.supplyAsync(realTimeSync$$ExternalSyntheticLambda0);
    }

    @Override // com.oplus.pantaconnect.sdk.extensions.networkmgr.TimeSync
    public CompletableFuture<Boolean> stop(Options options) {
        RealTimeSync$$ExternalSyntheticLambda0 realTimeSync$$ExternalSyntheticLambda0 = new RealTimeSync$$ExternalSyntheticLambda0(1);
        realTimeSync$$ExternalSyntheticLambda0.f$0 = this;
        realTimeSync$$ExternalSyntheticLambda0.f$1 = options;
        VarHandle.storeStoreFence();
        return CompletableFuture.supplyAsync(realTimeSync$$ExternalSyntheticLambda0);
    }
}
