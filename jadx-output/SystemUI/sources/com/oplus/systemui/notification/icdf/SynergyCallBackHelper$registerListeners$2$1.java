package com.oplus.systemui.notification.icdf;

import android.os.Handler;
import android.util.Log;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.inflation.BindEventManager;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import kotlin.Function;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class SynergyCallBackHelper$registerListeners$2$1 implements BindEventManager.Listener, FunctionAdapter {
    public /* synthetic */ SynergyCallBackHelper $tmp0;

    public final boolean equals(Object obj) {
        if ((obj instanceof BindEventManager.Listener) && (obj instanceof FunctionAdapter)) {
            return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
        }
        return false;
    }

    @Override // kotlin.jvm.internal.FunctionAdapter
    public final Function getFunctionDelegate() {
        return new FunctionReferenceImpl(1, this.$tmp0, SynergyCallBackHelper.class, "onViewBound", "onViewBound(Lcom/android/systemui/statusbar/notification/collection/NotificationEntry;)V", 0);
    }

    public final int hashCode() {
        return getFunctionDelegate().hashCode();
    }

    @Override // com.android.systemui.statusbar.notification.collection.inflation.BindEventManager.Listener
    public final void onViewBound(NotificationEntry notificationEntry) {
        int i;
        SynergyCallBackHelper synergyCallBackHelper = this.$tmp0;
        Integer entryInflationState = synergyCallBackHelper.getMInflationStatesHelper().getEntryInflationState(notificationEntry);
        if (entryInflationState != null && entryInflationState.intValue() == 0) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                Log.d("SystemUi--Notification", "PC_Synergy-->onAddNotification");
            }
            i = 1;
        } else {
            if (entryInflationState == null || entryInflationState.intValue() != 2) {
                synergyCallBackHelper.getMInflationStatesHelper().removeEntryInflationState(notificationEntry);
                return;
            }
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                Log.d("SystemUi--Notification", "PC_Synergy-->onUpdateNotification");
            }
            i = 2;
        }
        synergyCallBackHelper.getMInflationStatesHelper().removeEntryInflationState(notificationEntry);
        if (synergyCallBackHelper.getIcdfNotificationHelper().canSyncNotification()) {
            boolean zResolvePinnedForIcdf = synergyCallBackHelper.getIcdfBuilder().resolvePinnedForIcdf(notificationEntry, i);
            boolean zResolveOnGoingForIcdf = synergyCallBackHelper.getIcdfBuilder().resolveOnGoingForIcdf(notificationEntry);
            Handler workHandler = synergyCallBackHelper.getWorkHandler();
            SynergyCallBackHelper$onViewBound$1 synergyCallBackHelper$onViewBound$1 = new SynergyCallBackHelper$onViewBound$1();
            synergyCallBackHelper$onViewBound$1.this$0 = synergyCallBackHelper;
            synergyCallBackHelper$onViewBound$1.$entry = notificationEntry;
            synergyCallBackHelper$onViewBound$1.$state = i;
            synergyCallBackHelper$onViewBound$1.$pinned = zResolvePinnedForIcdf;
            synergyCallBackHelper$onViewBound$1.$onGoing = zResolveOnGoingForIcdf;
            VarHandle.storeStoreFence();
            workHandler.post(synergyCallBackHelper$onViewBound$1);
        }
    }
}
