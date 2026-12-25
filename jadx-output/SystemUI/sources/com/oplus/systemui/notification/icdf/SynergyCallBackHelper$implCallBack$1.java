package com.oplus.systemui.notification.icdf;

import android.content.Intent;
import android.os.Handler;
import com.android.systemui.media.controls.domain.pipeline.MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0;
import com.oplus.synergynotificationsdk.callback.INotificationIntentCallback;
import com.oplus.synergynotificationsdk.icdf.IcdfNotificationManagerImpl;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.BuildersKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class SynergyCallBackHelper$implCallBack$1 implements INotificationIntentCallback, IcdfNotificationManagerImpl.CallBack {
    public /* synthetic */ SynergyCallBackHelper this$0;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.oplus.synergynotificationsdk.callback.INotificationIntentCallback
    public Intent getNotificationIntent(String str) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0.m("getNotificationIntent, key", str, "PC_Synergy-->", "SystemUi--Notification");
        }
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        BuildersKt.runBlocking(EmptyCoroutineContext.INSTANCE, new SynergyCallBackHelper$mINotificationIntentCallback$1$getNotificationIntent$2(ref$ObjectRef, this.this$0, str, null));
        return (Intent) ref$ObjectRef.element;
    }

    @Override // com.oplus.synergynotificationsdk.icdf.IcdfNotificationManagerImpl.CallBack
    public void onActionClicked(String str, int i) {
        SynergyCallBackHelper synergyCallBackHelper = this.this$0;
        Handler mainHandler = synergyCallBackHelper.getMainHandler();
        SynergyCallBackHelper$implCallBack$1$onActionClicked$1 synergyCallBackHelper$implCallBack$1$onActionClicked$1 = new SynergyCallBackHelper$implCallBack$1$onActionClicked$1(0);
        synergyCallBackHelper$implCallBack$1$onActionClicked$1.this$0 = synergyCallBackHelper;
        synergyCallBackHelper$implCallBack$1$onActionClicked$1.$key = str;
        synergyCallBackHelper$implCallBack$1$onActionClicked$1.$actionId = i;
        VarHandle.storeStoreFence();
        mainHandler.post(synergyCallBackHelper$implCallBack$1$onActionClicked$1);
    }

    @Override // com.oplus.synergynotificationsdk.icdf.IcdfNotificationManagerImpl.CallBack
    public void onAddNotification(IcdfNotificationManagerImpl.Invoker invoker) {
        SynergyCallBackHelper synergyCallBackHelper = this.this$0;
        Handler mainHandler = synergyCallBackHelper.getMainHandler();
        SynergyCallBackHelper$implCallBack$1$onError$1 synergyCallBackHelper$implCallBack$1$onError$1 = new SynergyCallBackHelper$implCallBack$1$onError$1(1);
        synergyCallBackHelper$implCallBack$1$onError$1.this$0 = synergyCallBackHelper;
        synergyCallBackHelper$implCallBack$1$onError$1.$iv = invoker;
        VarHandle.storeStoreFence();
        mainHandler.post(synergyCallBackHelper$implCallBack$1$onError$1);
    }

    @Override // com.oplus.synergynotificationsdk.icdf.IcdfNotificationManagerImpl.CallBack
    public void onConnectCanceled(int i, IcdfNotificationManagerImpl.Invoker invoker) {
        LogUtil.w$default(LogUtil.TAG_NOTIFICATION, SynergyCallBackHelper.TAG, "onConnectCanceled", null, 8);
        SynergyCallBackHelper synergyCallBackHelper = this.this$0;
        Handler mainHandler = synergyCallBackHelper.getMainHandler();
        int i2 = 1;
        SynergyCallBackHelper$updateRanking$1 synergyCallBackHelper$updateRanking$1 = new SynergyCallBackHelper$updateRanking$1(i2);
        synergyCallBackHelper$updateRanking$1.this$0 = synergyCallBackHelper;
        VarHandle.storeStoreFence();
        mainHandler.post(synergyCallBackHelper$updateRanking$1);
        Handler workHandler = synergyCallBackHelper.getWorkHandler();
        SynergyCallBackHelper$implCallBack$1$onActionClicked$1 synergyCallBackHelper$implCallBack$1$onActionClicked$1 = new SynergyCallBackHelper$implCallBack$1$onActionClicked$1(i2);
        synergyCallBackHelper$implCallBack$1$onActionClicked$1.this$0 = synergyCallBackHelper;
        synergyCallBackHelper$implCallBack$1$onActionClicked$1.$actionId = i;
        synergyCallBackHelper$implCallBack$1$onActionClicked$1.$key = invoker;
        VarHandle.storeStoreFence();
        workHandler.post(synergyCallBackHelper$implCallBack$1$onActionClicked$1);
    }

    @Override // com.oplus.synergynotificationsdk.icdf.IcdfNotificationManagerImpl.CallBack
    public void onConsumerDelete(String str) {
        SynergyCallBackHelper synergyCallBackHelper = this.this$0;
        Handler mainHandler = synergyCallBackHelper.getMainHandler();
        SynergyCallBackHelper$implCallBack$1$onConsumerDelete$1 synergyCallBackHelper$implCallBack$1$onConsumerDelete$1 = new SynergyCallBackHelper$implCallBack$1$onConsumerDelete$1(0);
        synergyCallBackHelper$implCallBack$1$onConsumerDelete$1.this$0 = synergyCallBackHelper;
        synergyCallBackHelper$implCallBack$1$onConsumerDelete$1.$key = str;
        VarHandle.storeStoreFence();
        mainHandler.post(synergyCallBackHelper$implCallBack$1$onConsumerDelete$1);
    }

    @Override // com.oplus.synergynotificationsdk.icdf.IcdfNotificationManagerImpl.CallBack
    public void onDeleteNotification(IcdfNotificationManagerImpl.Invoker invoker) {
        SynergyCallBackHelper synergyCallBackHelper = this.this$0;
        Handler workHandler = synergyCallBackHelper.getWorkHandler();
        SynergyCallBackHelper$implCallBack$1$onError$1 synergyCallBackHelper$implCallBack$1$onError$1 = new SynergyCallBackHelper$implCallBack$1$onError$1(2);
        synergyCallBackHelper$implCallBack$1$onError$1.this$0 = synergyCallBackHelper;
        synergyCallBackHelper$implCallBack$1$onError$1.$iv = invoker;
        VarHandle.storeStoreFence();
        workHandler.post(synergyCallBackHelper$implCallBack$1$onError$1);
    }

    @Override // com.oplus.synergynotificationsdk.icdf.IcdfNotificationManagerImpl.CallBack
    public void onError(IcdfNotificationManagerImpl.Invoker invoker) {
        SynergyCallBackHelper synergyCallBackHelper = this.this$0;
        Handler workHandler = synergyCallBackHelper.getWorkHandler();
        SynergyCallBackHelper$implCallBack$1$onError$1 synergyCallBackHelper$implCallBack$1$onError$1 = new SynergyCallBackHelper$implCallBack$1$onError$1(0);
        synergyCallBackHelper$implCallBack$1$onError$1.this$0 = synergyCallBackHelper;
        synergyCallBackHelper$implCallBack$1$onError$1.$iv = invoker;
        VarHandle.storeStoreFence();
        workHandler.post(synergyCallBackHelper$implCallBack$1$onError$1);
    }

    @Override // com.oplus.synergynotificationsdk.icdf.IcdfNotificationManagerImpl.CallBack
    public void onHeadsUpUnpinned(String str) {
        SynergyCallBackHelper synergyCallBackHelper = this.this$0;
        Handler mainHandler = synergyCallBackHelper.getMainHandler();
        SynergyCallBackHelper$implCallBack$1$onConsumerDelete$1 synergyCallBackHelper$implCallBack$1$onConsumerDelete$1 = new SynergyCallBackHelper$implCallBack$1$onConsumerDelete$1(1);
        synergyCallBackHelper$implCallBack$1$onConsumerDelete$1.this$0 = synergyCallBackHelper;
        synergyCallBackHelper$implCallBack$1$onConsumerDelete$1.$key = str;
        VarHandle.storeStoreFence();
        mainHandler.post(synergyCallBackHelper$implCallBack$1$onConsumerDelete$1);
    }

    @Override // com.oplus.synergynotificationsdk.icdf.IcdfNotificationManagerImpl.CallBack
    public void onNotificationClicked(String str) {
        SynergyCallBackHelper synergyCallBackHelper = this.this$0;
        Handler mainHandler = synergyCallBackHelper.getMainHandler();
        SynergyCallBackHelper$implCallBack$1$onConsumerDelete$1 synergyCallBackHelper$implCallBack$1$onConsumerDelete$1 = new SynergyCallBackHelper$implCallBack$1$onConsumerDelete$1(2);
        synergyCallBackHelper$implCallBack$1$onConsumerDelete$1.this$0 = synergyCallBackHelper;
        synergyCallBackHelper$implCallBack$1$onConsumerDelete$1.$key = str;
        VarHandle.storeStoreFence();
        mainHandler.post(synergyCallBackHelper$implCallBack$1$onConsumerDelete$1);
    }

    @Override // com.oplus.synergynotificationsdk.icdf.IcdfNotificationManagerImpl.CallBack
    public void onReplyMessage(String str, String str2, int i) {
        SynergyCallBackHelper synergyCallBackHelper = this.this$0;
        Handler mainHandler = synergyCallBackHelper.getMainHandler();
        SynergyCallBackHelper$implCallBack$1$onReplyMessage$1 synergyCallBackHelper$implCallBack$1$onReplyMessage$1 = new SynergyCallBackHelper$implCallBack$1$onReplyMessage$1();
        synergyCallBackHelper$implCallBack$1$onReplyMessage$1.this$0 = synergyCallBackHelper;
        synergyCallBackHelper$implCallBack$1$onReplyMessage$1.$key = str;
        synergyCallBackHelper$implCallBack$1$onReplyMessage$1.$replyMsg = str2;
        synergyCallBackHelper$implCallBack$1$onReplyMessage$1.$actionId = i;
        VarHandle.storeStoreFence();
        mainHandler.post(synergyCallBackHelper$implCallBack$1$onReplyMessage$1);
    }

    @Override // com.oplus.synergynotificationsdk.icdf.IcdfNotificationManagerImpl.CallBack
    public void onUpdateRanking(IcdfNotificationManagerImpl.Invoker invoker) {
        SynergyCallBackHelper synergyCallBackHelper = this.this$0;
        Handler workHandler = synergyCallBackHelper.getWorkHandler();
        SynergyCallBackHelper$implCallBack$1$onError$1 synergyCallBackHelper$implCallBack$1$onError$1 = new SynergyCallBackHelper$implCallBack$1$onError$1(3);
        synergyCallBackHelper$implCallBack$1$onError$1.this$0 = synergyCallBackHelper;
        synergyCallBackHelper$implCallBack$1$onError$1.$iv = invoker;
        VarHandle.storeStoreFence();
        workHandler.post(synergyCallBackHelper$implCallBack$1$onError$1);
    }
}
