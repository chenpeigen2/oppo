package com.oplus.synergynotificationsdk.icdf;

import com.oplus.synergynotificationsdk.icdf.IcdfNotificationManagerImpl;
import com.oplus.systemui.statusbar.notification.icdf.IcdfNotificationManagerOuterClass$IcdfNotification;
import com.oplus.systemui.statusbar.notification.icdf.IcdfNotificationManagerOuterClass$IcdfRankingMap;
import io.grpc.stub.ServerCalls;
import io.grpc.stub.StreamObserver;
import java.util.Map;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class IcdfNotificationManagerImpl$icdfUpdateRankingMap$1$iv$1 implements IcdfNotificationManagerImpl.Invoker {
    public /* synthetic */ StreamObserver $responseObserver;

    @Override // com.oplus.synergynotificationsdk.icdf.IcdfNotificationManagerImpl.Invoker
    public final boolean addNotification(IcdfNotificationManagerOuterClass$IcdfNotification icdfNotificationManagerOuterClass$IcdfNotification) {
        return IcdfNotificationManagerImpl.Invoker.DefaultImpls.addNotification(this, icdfNotificationManagerOuterClass$IcdfNotification);
    }

    @Override // com.oplus.synergynotificationsdk.icdf.IcdfNotificationManagerImpl.Invoker
    public final boolean deleteNotification(String str) {
        return IcdfNotificationManagerImpl.Invoker.DefaultImpls.deleteNotification(this, str);
    }

    @Override // com.oplus.synergynotificationsdk.icdf.IcdfNotificationManagerImpl.Invoker
    public final boolean error(int i) {
        return IcdfNotificationManagerImpl.Invoker.DefaultImpls.error(this, i);
    }

    @Override // com.oplus.synergynotificationsdk.icdf.IcdfNotificationManagerImpl.Invoker
    public final boolean updateRanking(Map map) {
        try {
            IcdfNotificationManagerOuterClass$IcdfRankingMap.Builder builderNewBuilder = IcdfNotificationManagerOuterClass$IcdfRankingMap.newBuilder();
            builderNewBuilder.putAllRankingMap(map);
            ((ServerCalls.ServerCallStreamObserverImpl) this.$responseObserver).onNext((IcdfNotificationManagerOuterClass$IcdfRankingMap) builderNewBuilder.build());
            return true;
        } catch (Exception unused) {
            return false;
        }
    }
}
