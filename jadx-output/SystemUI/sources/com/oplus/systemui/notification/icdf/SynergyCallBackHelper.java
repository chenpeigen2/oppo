package com.oplus.systemui.notification.icdf;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.os.Handler;
import android.util.Log;
import com.android.systemui.statusbar.notification.collection.NotifCollection;
import com.android.systemui.statusbar.notification.collection.NotifPipeline;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.inflation.BindEventManager;
import com.android.systemui.statusbar.notification.helper.InflationStatesHelper;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.oplus.synergynotificationsdk.SynergyNotificationManager;
import com.oplus.synergynotificationsdk.callback.INotificationIntentCallback;
import com.oplus.synergynotificationsdk.icdf.IcdfNotificationManagerImpl;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class SynergyCallBackHelper {
    public static final Companion Companion = new Companion();
    public static final String TAG = "PC_Synergy";
    public BindEventManager bindEventManager;
    private final SynergyCallBackHelper$entryListener$1 entryListener;
    public IcdfBuilder icdfBuilder;
    public IcdfHeadsUpDecisionRecorder icdfHeadsUpDecisionRecorder;
    public IcdfNotificationHelper icdfNotificationHelper;
    private final IcdfNotificationManagerImpl.CallBack implCallBack;
    private final INotificationIntentCallback mINotificationIntentCallback;
    public InflationStatesHelper mInflationStatesHelper;
    public NotifPipeline mNotifPipeline;
    public Handler mainHandler;
    public NotifCollection notifCollection;
    public Handler workHandler;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.notification.icdf.SynergyCallBackHelper$fetchData$2, reason: invalid class name */
    /* loaded from: classes8.dex */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ String $key;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(String str, Continuation continuation) {
            super(2, continuation);
            this.$key = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return SynergyCallBackHelper.this.new AnonymousClass2(this.$key, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            NotificationEntry notificationEntryAccess$findNotificationEntryWithKey = SynergyCallBackHelper.access$findNotificationEntryWithKey(SynergyCallBackHelper.this, this.$key);
            if (notificationEntryAccess$findNotificationEntryWithKey == null) {
                LogUtil.w$default(LogUtil.TAG_NOTIFICATION, SynergyCallBackHelper.TAG, "notification intent null", null, 8);
                return null;
            }
            Notification notification = notificationEntryAccess$findNotificationEntryWithKey.getSbn().getNotification();
            PendingIntent pendingIntent = notification.contentIntent;
            if (pendingIntent != null) {
                return pendingIntent.getIntent();
            }
            PendingIntent pendingIntent2 = notification.fullScreenIntent;
            if (pendingIntent2 != null) {
                return pendingIntent2.getIntent();
            }
            return null;
        }
    }

    public SynergyCallBackHelper() {
        SynergyCallBackHelper$implCallBack$1 synergyCallBackHelper$implCallBack$1 = new SynergyCallBackHelper$implCallBack$1();
        synergyCallBackHelper$implCallBack$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mINotificationIntentCallback = synergyCallBackHelper$implCallBack$1;
        SynergyCallBackHelper$implCallBack$1 synergyCallBackHelper$implCallBack$12 = new SynergyCallBackHelper$implCallBack$1();
        synergyCallBackHelper$implCallBack$12.this$0 = this;
        VarHandle.storeStoreFence();
        this.implCallBack = synergyCallBackHelper$implCallBack$12;
        SynergyCallBackHelper$entryListener$1 synergyCallBackHelper$entryListener$1 = new SynergyCallBackHelper$entryListener$1();
        synergyCallBackHelper$entryListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.entryListener = synergyCallBackHelper$entryListener$1;
    }

    public static final void access$alert(SynergyCallBackHelper synergyCallBackHelper, int i) {
        Handler workHandler = synergyCallBackHelper.getWorkHandler();
        SynergyCallBackHelper$alert$1 synergyCallBackHelper$alert$1 = new SynergyCallBackHelper$alert$1();
        synergyCallBackHelper$alert$1.this$0 = synergyCallBackHelper;
        synergyCallBackHelper$alert$1.$errorId = i;
        VarHandle.storeStoreFence();
        workHandler.post(synergyCallBackHelper$alert$1);
    }

    public static final NotificationEntry access$findNotificationEntryWithKey(SynergyCallBackHelper synergyCallBackHelper, String str) {
        for (NotificationEntry notificationEntry : synergyCallBackHelper.getNotifCollection().getAllNotifs()) {
            if (Intrinsics.areEqual(str, notificationEntry.getKey())) {
                return notificationEntry;
            }
        }
        return null;
    }

    public static final void access$updateRanking(SynergyCallBackHelper synergyCallBackHelper) {
        Handler mainHandler = synergyCallBackHelper.getMainHandler();
        SynergyCallBackHelper$updateRanking$1 synergyCallBackHelper$updateRanking$1 = new SynergyCallBackHelper$updateRanking$1(0);
        synergyCallBackHelper$updateRanking$1.this$0 = synergyCallBackHelper;
        VarHandle.storeStoreFence();
        mainHandler.post(synergyCallBackHelper$updateRanking$1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Map<String, Integer> getIcdfRankingMap() {
        HashMap map = new HashMap();
        List list = CollectionsKt___CollectionsKt.toList(getNotifCollection().getAllNotifs());
        int size = 0;
        for (int i = 0; i < list.size(); i++) {
            NotificationEntry notificationEntry = (NotificationEntry) list.get(i);
            if (notificationEntry.rowExists() && notificationEntry.getRow().isChildInGroup()) {
                size--;
            } else if (notificationEntry.rowExists() && notificationEntry.getRow().mIsSummaryWithChildren) {
                List<ExpandableNotificationRow> attachedChildren = notificationEntry.getRow().getAttachedChildren();
                int i2 = i + size;
                map.put(notificationEntry.getKey(), Integer.valueOf(i2));
                int size2 = attachedChildren.size();
                for (int i3 = 0; i3 < size2; i3++) {
                    map.put(attachedChildren.get(i3).getEntry().getKey(), Integer.valueOf(i2 + i3 + 1));
                }
                size += attachedChildren.size();
            } else {
                map.put(notificationEntry.getKey(), Integer.valueOf(i + size));
            }
        }
        return map;
    }

    public static /* synthetic */ void getMainHandler$annotations() {
    }

    public static /* synthetic */ void getWorkHandler$annotations() {
    }

    public final Object fetchData(String str, Continuation continuation) {
        return BuildersKt.withContext(Dispatchers.getMain(), new AnonymousClass2(str, null), continuation);
    }

    public final BindEventManager getBindEventManager() {
        BindEventManager bindEventManager = this.bindEventManager;
        if (bindEventManager != null) {
            return bindEventManager;
        }
        return null;
    }

    public final IcdfBuilder getIcdfBuilder() {
        IcdfBuilder icdfBuilder = this.icdfBuilder;
        if (icdfBuilder != null) {
            return icdfBuilder;
        }
        return null;
    }

    public final IcdfHeadsUpDecisionRecorder getIcdfHeadsUpDecisionRecorder() {
        IcdfHeadsUpDecisionRecorder icdfHeadsUpDecisionRecorder = this.icdfHeadsUpDecisionRecorder;
        if (icdfHeadsUpDecisionRecorder != null) {
            return icdfHeadsUpDecisionRecorder;
        }
        return null;
    }

    public final IcdfNotificationHelper getIcdfNotificationHelper() {
        IcdfNotificationHelper icdfNotificationHelper = this.icdfNotificationHelper;
        if (icdfNotificationHelper != null) {
            return icdfNotificationHelper;
        }
        return null;
    }

    public final InflationStatesHelper getMInflationStatesHelper() {
        InflationStatesHelper inflationStatesHelper = this.mInflationStatesHelper;
        if (inflationStatesHelper != null) {
            return inflationStatesHelper;
        }
        return null;
    }

    public final NotifPipeline getMNotifPipeline() {
        NotifPipeline notifPipeline = this.mNotifPipeline;
        if (notifPipeline != null) {
            return notifPipeline;
        }
        return null;
    }

    public final Handler getMainHandler() {
        Handler handler = this.mainHandler;
        if (handler != null) {
            return handler;
        }
        return null;
    }

    public final NotifCollection getNotifCollection() {
        NotifCollection notifCollection = this.notifCollection;
        if (notifCollection != null) {
            return notifCollection;
        }
        return null;
    }

    public final Handler getWorkHandler() {
        Handler handler = this.workHandler;
        if (handler != null) {
            return handler;
        }
        return null;
    }

    public final void registerListeners() {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            Log.d("SystemUi--Notification", "PC_Synergy-->registerListeners");
        }
        IcdfNotificationManagerImpl.Companion.setCallBack(this.implCallBack);
        SynergyNotificationManager.Companion companion = SynergyNotificationManager.Companion;
        companion.setCallBack(this.implCallBack);
        companion.setNotificationIntentCallback(this.mINotificationIntentCallback);
        Handler mainHandler = getMainHandler();
        SynergyCallBackHelper$updateRanking$1 synergyCallBackHelper$updateRanking$1 = new SynergyCallBackHelper$updateRanking$1(3);
        synergyCallBackHelper$updateRanking$1.this$0 = this;
        VarHandle.storeStoreFence();
        mainHandler.post(synergyCallBackHelper$updateRanking$1);
    }

    public final void setBindEventManager(BindEventManager bindEventManager) {
        this.bindEventManager = bindEventManager;
    }

    public final void setIcdfBuilder(IcdfBuilder icdfBuilder) {
        this.icdfBuilder = icdfBuilder;
    }

    public final void setIcdfHeadsUpDecisionRecorder(IcdfHeadsUpDecisionRecorder icdfHeadsUpDecisionRecorder) {
        this.icdfHeadsUpDecisionRecorder = icdfHeadsUpDecisionRecorder;
    }

    public final void setIcdfNotificationHelper(IcdfNotificationHelper icdfNotificationHelper) {
        this.icdfNotificationHelper = icdfNotificationHelper;
    }

    public final void setMInflationStatesHelper(InflationStatesHelper inflationStatesHelper) {
        this.mInflationStatesHelper = inflationStatesHelper;
    }

    public final void setMNotifPipeline(NotifPipeline notifPipeline) {
        this.mNotifPipeline = notifPipeline;
    }

    public final void setMainHandler(Handler handler) {
        this.mainHandler = handler;
    }

    public final void setNotifCollection(NotifCollection notifCollection) {
        this.notifCollection = notifCollection;
    }

    public final void setWorkHandler(Handler handler) {
        this.workHandler = handler;
    }

    public final void synergyNotificationSDKInit(Context context) {
        SynergyNotificationManager.Companion.getInstance().init(context);
    }
}
