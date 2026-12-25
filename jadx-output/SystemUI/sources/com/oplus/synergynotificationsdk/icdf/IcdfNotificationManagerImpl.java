package com.oplus.synergynotificationsdk.icdf;

import android.os.Handler;
import android.util.Log;
import com.google.protobuf.Empty;
import com.google.protobuf.Int32Value;
import com.google.protobuf.StringValue;
import com.oplus.systemui.notification.icdf.SynergyCallBackHelper;
import com.oplus.systemui.notification.icdf.SynergyCallBackHelper$implCallBack$1;
import com.oplus.systemui.notification.icdf.SynergyCallBackHelper$updateRanking$1;
import com.oplus.systemui.statusbar.notification.icdf.IcdfNotificationManagerGrpc;
import com.oplus.systemui.statusbar.notification.icdf.IcdfNotificationManagerOuterClass$IcdfAction;
import com.oplus.systemui.statusbar.notification.icdf.IcdfNotificationManagerOuterClass$IcdfNotification;
import com.oplus.systemui.statusbar.notification.icdf.IcdfNotificationManagerOuterClass$ReplyMsg;
import io.grpc.stub.ServerCallStreamObserver;
import io.grpc.stub.ServerCalls;
import io.grpc.stub.StreamObserver;
import java.lang.invoke.VarHandle;
import java.util.Map;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class IcdfNotificationManagerImpl extends IcdfNotificationManagerGrpc.IcdfNotificationManagerImplBase {
    public static final Companion Companion = new Companion();
    private static final String TAG = "IcdfNotificationManagerImpl-SDK";
    private static CallBack callBack;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface CallBack {
        void onActionClicked(String str, int i);

        void onAddNotification(Invoker invoker);

        void onConnectCanceled(int i, Invoker invoker);

        void onConsumerDelete(String str);

        void onDeleteNotification(Invoker invoker);

        void onError(Invoker invoker);

        void onHeadsUpUnpinned(String str);

        void onNotificationClicked(String str);

        void onReplyMessage(String str, String str2, int i);

        void onUpdateRanking(Invoker invoker);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final CallBack getCallBack() {
            return IcdfNotificationManagerImpl.callBack;
        }

        public final void setCallBack(CallBack callBack) {
            IcdfNotificationManagerImpl.callBack = callBack;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Invoker {

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* loaded from: classes8.dex */
        public abstract class DefaultImpls {
            public static boolean addNotification(Invoker invoker, IcdfNotificationManagerOuterClass$IcdfNotification icdfNotificationManagerOuterClass$IcdfNotification) {
                return false;
            }

            public static boolean deleteNotification(Invoker invoker, String str) {
                return false;
            }

            public static boolean error(Invoker invoker, int i) {
                return false;
            }

            public static boolean updateRanking(Invoker invoker, Map<String, Integer> map) {
                return false;
            }
        }

        boolean addNotification(IcdfNotificationManagerOuterClass$IcdfNotification icdfNotificationManagerOuterClass$IcdfNotification);

        boolean deleteNotification(String str);

        boolean error(int i);

        boolean updateRanking(Map<String, Integer> map);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void icdfAddNotification$lambda$6$lambda$5(CallBack callBack2, IcdfNotificationManagerImpl$icdfAddNotification$1$iv$1 icdfNotificationManagerImpl$icdfAddNotification$1$iv$1) {
        ((SynergyCallBackHelper$implCallBack$1) callBack2).onConnectCanceled(0, icdfNotificationManagerImpl$icdfAddNotification$1$iv$1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void icdfDeleteNotification$lambda$4$lambda$3(CallBack callBack2, IcdfNotificationManagerImpl$icdfDeleteNotification$1$iv$1 icdfNotificationManagerImpl$icdfDeleteNotification$1$iv$1) {
        ((SynergyCallBackHelper$implCallBack$1) callBack2).onConnectCanceled(1, icdfNotificationManagerImpl$icdfDeleteNotification$1$iv$1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void icdfError$lambda$8$lambda$7(CallBack callBack2, IcdfNotificationManagerImpl$icdfError$1$iv$1 icdfNotificationManagerImpl$icdfError$1$iv$1) {
        ((SynergyCallBackHelper$implCallBack$1) callBack2).onConnectCanceled(3, icdfNotificationManagerImpl$icdfError$1$iv$1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void icdfUpdateRankingMap$lambda$2$lambda$1(CallBack callBack2, IcdfNotificationManagerImpl$icdfUpdateRankingMap$1$iv$1 icdfNotificationManagerImpl$icdfUpdateRankingMap$1$iv$1) {
        ((SynergyCallBackHelper$implCallBack$1) callBack2).onConnectCanceled(2, icdfNotificationManagerImpl$icdfUpdateRankingMap$1$iv$1);
    }

    @Override // com.oplus.systemui.statusbar.notification.icdf.IcdfNotificationManagerGrpc.IcdfNotificationManagerImplBase
    public void icdfActionClicked(IcdfNotificationManagerOuterClass$IcdfAction icdfNotificationManagerOuterClass$IcdfAction, StreamObserver streamObserver) {
        Log.d(TAG, "icdfActionClicked");
        CallBack callBack2 = callBack;
        if (callBack2 != null) {
            ((SynergyCallBackHelper$implCallBack$1) callBack2).onActionClicked(icdfNotificationManagerOuterClass$IcdfAction.getNotificationKey().getValue(), icdfNotificationManagerOuterClass$IcdfAction.getActionId().getValue());
        }
        ServerCalls.ServerCallStreamObserverImpl serverCallStreamObserverImpl = (ServerCalls.ServerCallStreamObserverImpl) streamObserver;
        serverCallStreamObserverImpl.onNext(null);
        serverCallStreamObserverImpl.onCompleted();
    }

    @Override // com.oplus.systemui.statusbar.notification.icdf.IcdfNotificationManagerGrpc.IcdfNotificationManagerImplBase
    public void icdfAddNotification(Empty empty, StreamObserver streamObserver) {
        Log.d(TAG, "icdfAddNotification");
        CallBack callBack2 = callBack;
        if (callBack2 != null) {
            IcdfNotificationManagerImpl$icdfAddNotification$1$iv$1 icdfNotificationManagerImpl$icdfAddNotification$1$iv$1 = new IcdfNotificationManagerImpl$icdfAddNotification$1$iv$1();
            icdfNotificationManagerImpl$icdfAddNotification$1$iv$1.$responseObserver = streamObserver;
            VarHandle.storeStoreFence();
            ((SynergyCallBackHelper$implCallBack$1) callBack2).onAddNotification(icdfNotificationManagerImpl$icdfAddNotification$1$iv$1);
            IcdfNotificationManagerImpl$$ExternalSyntheticLambda0 icdfNotificationManagerImpl$$ExternalSyntheticLambda0 = new IcdfNotificationManagerImpl$$ExternalSyntheticLambda0(2);
            icdfNotificationManagerImpl$$ExternalSyntheticLambda0.f$0 = callBack2;
            icdfNotificationManagerImpl$$ExternalSyntheticLambda0.f$1 = icdfNotificationManagerImpl$icdfAddNotification$1$iv$1;
            VarHandle.storeStoreFence();
            ((ServerCallStreamObserver) streamObserver).setOnCancelHandler(icdfNotificationManagerImpl$$ExternalSyntheticLambda0);
        }
    }

    @Override // com.oplus.systemui.statusbar.notification.icdf.IcdfNotificationManagerGrpc.IcdfNotificationManagerImplBase
    public void icdfConsumerDelete(StringValue stringValue, StreamObserver streamObserver) {
        Log.d(TAG, "icdfConsumerDelete");
        CallBack callBack2 = callBack;
        if (callBack2 != null) {
            ((SynergyCallBackHelper$implCallBack$1) callBack2).onConsumerDelete(stringValue.getValue());
        }
        ServerCalls.ServerCallStreamObserverImpl serverCallStreamObserverImpl = (ServerCalls.ServerCallStreamObserverImpl) streamObserver;
        serverCallStreamObserverImpl.onNext(null);
        serverCallStreamObserverImpl.onCompleted();
    }

    @Override // com.oplus.systemui.statusbar.notification.icdf.IcdfNotificationManagerGrpc.IcdfNotificationManagerImplBase
    public void icdfConsumerDeleteAll(Empty empty, StreamObserver streamObserver) {
        Log.d(TAG, "icdfConsumerDeleteAll");
        CallBack callBack2 = callBack;
        if (callBack2 != null) {
            SynergyCallBackHelper synergyCallBackHelper = ((SynergyCallBackHelper$implCallBack$1) callBack2).this$0;
            Handler mainHandler = synergyCallBackHelper.getMainHandler();
            SynergyCallBackHelper$updateRanking$1 synergyCallBackHelper$updateRanking$1 = new SynergyCallBackHelper$updateRanking$1(2);
            synergyCallBackHelper$updateRanking$1.this$0 = synergyCallBackHelper;
            VarHandle.storeStoreFence();
            mainHandler.post(synergyCallBackHelper$updateRanking$1);
        }
        ServerCalls.ServerCallStreamObserverImpl serverCallStreamObserverImpl = (ServerCalls.ServerCallStreamObserverImpl) streamObserver;
        serverCallStreamObserverImpl.onNext(null);
        serverCallStreamObserverImpl.onCompleted();
    }

    @Override // com.oplus.systemui.statusbar.notification.icdf.IcdfNotificationManagerGrpc.IcdfNotificationManagerImplBase
    public void icdfDeleteNotification(Empty empty, StreamObserver streamObserver) {
        Log.d(TAG, "icdfDeleteNotification");
        CallBack callBack2 = callBack;
        if (callBack2 != null) {
            IcdfNotificationManagerImpl$icdfDeleteNotification$1$iv$1 icdfNotificationManagerImpl$icdfDeleteNotification$1$iv$1 = new IcdfNotificationManagerImpl$icdfDeleteNotification$1$iv$1();
            icdfNotificationManagerImpl$icdfDeleteNotification$1$iv$1.$responseObserver = streamObserver;
            VarHandle.storeStoreFence();
            ((SynergyCallBackHelper$implCallBack$1) callBack2).onDeleteNotification(icdfNotificationManagerImpl$icdfDeleteNotification$1$iv$1);
            IcdfNotificationManagerImpl$$ExternalSyntheticLambda0 icdfNotificationManagerImpl$$ExternalSyntheticLambda0 = new IcdfNotificationManagerImpl$$ExternalSyntheticLambda0(0);
            icdfNotificationManagerImpl$$ExternalSyntheticLambda0.f$0 = callBack2;
            icdfNotificationManagerImpl$$ExternalSyntheticLambda0.f$1 = icdfNotificationManagerImpl$icdfDeleteNotification$1$iv$1;
            VarHandle.storeStoreFence();
            ((ServerCallStreamObserver) streamObserver).setOnCancelHandler(icdfNotificationManagerImpl$$ExternalSyntheticLambda0);
        }
    }

    @Override // com.oplus.systemui.statusbar.notification.icdf.IcdfNotificationManagerGrpc.IcdfNotificationManagerImplBase
    public void icdfError(Empty empty, StreamObserver streamObserver) {
        Log.d(TAG, "icdfError");
        CallBack callBack2 = callBack;
        if (callBack2 != null) {
            IcdfNotificationManagerImpl$icdfError$1$iv$1 icdfNotificationManagerImpl$icdfError$1$iv$1 = new IcdfNotificationManagerImpl$icdfError$1$iv$1();
            icdfNotificationManagerImpl$icdfError$1$iv$1.$responseObserver = streamObserver;
            VarHandle.storeStoreFence();
            ((SynergyCallBackHelper$implCallBack$1) callBack2).onError(icdfNotificationManagerImpl$icdfError$1$iv$1);
            IcdfNotificationManagerImpl$$ExternalSyntheticLambda0 icdfNotificationManagerImpl$$ExternalSyntheticLambda0 = new IcdfNotificationManagerImpl$$ExternalSyntheticLambda0(3);
            icdfNotificationManagerImpl$$ExternalSyntheticLambda0.f$0 = callBack2;
            icdfNotificationManagerImpl$$ExternalSyntheticLambda0.f$1 = icdfNotificationManagerImpl$icdfError$1$iv$1;
            VarHandle.storeStoreFence();
            ((ServerCallStreamObserver) streamObserver).setOnCancelHandler(icdfNotificationManagerImpl$$ExternalSyntheticLambda0);
        }
    }

    @Override // com.oplus.systemui.statusbar.notification.icdf.IcdfNotificationManagerGrpc.IcdfNotificationManagerImplBase
    public void icdfHeadsUpUnpinned(StringValue stringValue, StreamObserver streamObserver) {
        Log.d(TAG, "icdfHeadsUpUnpinned");
        CallBack callBack2 = callBack;
        if (callBack2 != null) {
            ((SynergyCallBackHelper$implCallBack$1) callBack2).onHeadsUpUnpinned(stringValue.getValue());
        }
        ServerCalls.ServerCallStreamObserverImpl serverCallStreamObserverImpl = (ServerCalls.ServerCallStreamObserverImpl) streamObserver;
        serverCallStreamObserverImpl.onNext(null);
        serverCallStreamObserverImpl.onCompleted();
    }

    @Override // com.oplus.systemui.statusbar.notification.icdf.IcdfNotificationManagerGrpc.IcdfNotificationManagerImplBase
    public void icdfNotificationClicked(StringValue stringValue, StreamObserver streamObserver) {
        Log.d(TAG, "icdfNotificationClicked");
        CallBack callBack2 = callBack;
        if (callBack2 != null) {
            ((SynergyCallBackHelper$implCallBack$1) callBack2).onNotificationClicked(stringValue.getValue());
        }
        ServerCalls.ServerCallStreamObserverImpl serverCallStreamObserverImpl = (ServerCalls.ServerCallStreamObserverImpl) streamObserver;
        serverCallStreamObserverImpl.onNext(null);
        serverCallStreamObserverImpl.onCompleted();
    }

    @Override // com.oplus.systemui.statusbar.notification.icdf.IcdfNotificationManagerGrpc.IcdfNotificationManagerImplBase
    public void icdfNotifyAlive(Empty empty, StreamObserver streamObserver) {
        Log.d(TAG, "icdfNotifyAlive");
        ServerCalls.ServerCallStreamObserverImpl serverCallStreamObserverImpl = (ServerCalls.ServerCallStreamObserverImpl) streamObserver;
        serverCallStreamObserverImpl.onNext(Int32Value.newBuilder().setValue(0).build());
        serverCallStreamObserverImpl.onCompleted();
    }

    @Override // com.oplus.systemui.statusbar.notification.icdf.IcdfNotificationManagerGrpc.IcdfNotificationManagerImplBase
    public void icdfReplyMessage(IcdfNotificationManagerOuterClass$ReplyMsg icdfNotificationManagerOuterClass$ReplyMsg, StreamObserver streamObserver) {
        Log.d(TAG, "icdfReplyMessage");
        CallBack callBack2 = callBack;
        if (callBack2 != null) {
            ((SynergyCallBackHelper$implCallBack$1) callBack2).onReplyMessage(icdfNotificationManagerOuterClass$ReplyMsg.getNotificationKey().getValue(), icdfNotificationManagerOuterClass$ReplyMsg.getReplyText().getValue(), icdfNotificationManagerOuterClass$ReplyMsg.getActionId().getValue());
        }
        ServerCalls.ServerCallStreamObserverImpl serverCallStreamObserverImpl = (ServerCalls.ServerCallStreamObserverImpl) streamObserver;
        serverCallStreamObserverImpl.onNext(null);
        serverCallStreamObserverImpl.onCompleted();
    }

    @Override // com.oplus.systemui.statusbar.notification.icdf.IcdfNotificationManagerGrpc.IcdfNotificationManagerImplBase
    public void icdfUpdateRankingMap(Empty empty, StreamObserver streamObserver) {
        Log.d(TAG, "icdfUpdateRankingMap");
        CallBack callBack2 = callBack;
        if (callBack2 != null) {
            IcdfNotificationManagerImpl$icdfUpdateRankingMap$1$iv$1 icdfNotificationManagerImpl$icdfUpdateRankingMap$1$iv$1 = new IcdfNotificationManagerImpl$icdfUpdateRankingMap$1$iv$1();
            icdfNotificationManagerImpl$icdfUpdateRankingMap$1$iv$1.$responseObserver = streamObserver;
            VarHandle.storeStoreFence();
            ((SynergyCallBackHelper$implCallBack$1) callBack2).onUpdateRanking(icdfNotificationManagerImpl$icdfUpdateRankingMap$1$iv$1);
            IcdfNotificationManagerImpl$$ExternalSyntheticLambda0 icdfNotificationManagerImpl$$ExternalSyntheticLambda0 = new IcdfNotificationManagerImpl$$ExternalSyntheticLambda0(1);
            icdfNotificationManagerImpl$$ExternalSyntheticLambda0.f$0 = callBack2;
            icdfNotificationManagerImpl$$ExternalSyntheticLambda0.f$1 = icdfNotificationManagerImpl$icdfUpdateRankingMap$1$iv$1;
            VarHandle.storeStoreFence();
            ((ServerCallStreamObserver) streamObserver).setOnCancelHandler(icdfNotificationManagerImpl$$ExternalSyntheticLambda0);
        }
    }
}
