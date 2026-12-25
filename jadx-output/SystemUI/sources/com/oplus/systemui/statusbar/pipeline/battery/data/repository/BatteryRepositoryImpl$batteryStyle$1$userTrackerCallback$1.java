package com.oplus.systemui.statusbar.pipeline.battery.data.repository;

import android.content.Context;
import android.content.res.Resources;
import android.util.Log;
import com.android.systemui.settings.UserTracker;
import com.oplus.systemui.statusbar.pipeline.battery.data.model.BatteryStyleModel;
import com.oplusos.systemui.common.util.LogUtil;
import java.util.List;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.channels.ProducerScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class BatteryRepositoryImpl$batteryStyle$1$userTrackerCallback$1 implements UserTracker.Callback {
    public /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;
    public /* synthetic */ Ref$ObjectRef $model;
    public /* synthetic */ CoroutineScope $scope;
    public /* synthetic */ BatteryRepositoryImpl this$0;

    @Override // com.android.systemui.settings.UserTracker.Callback
    public /* bridge */ /* synthetic */ void onBeforeUserSwitching(int i, Runnable runnable) {
        super.onBeforeUserSwitching(i, runnable);
    }

    @Override // com.android.systemui.settings.UserTracker.Callback
    public /* bridge */ /* synthetic */ void onProfilesChanged(List list) {
        super.onProfilesChanged(list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [T, com.oplus.systemui.statusbar.pipeline.battery.data.model.BatteryStyleModel] */
    @Override // com.android.systemui.settings.UserTracker.Callback
    public final void onUserChanged(int i, Context context) {
        super.onUserChanged(i, context);
        Ref$ObjectRef ref$ObjectRef = this.$model;
        ref$ObjectRef.element = BatteryStyleModel.copy$default((BatteryStyleModel) ref$ObjectRef.element, 0, 0, null, 0, false, 63);
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_STATUSBAR)) {
            Log.d("SystemUi--Statusbar", "BatteryRepository-->".concat("onUserChanged model: " + ref$ObjectRef.element + " newUser:" + i));
        }
        BuildersKt.launch$default(this.$scope, Dispatchers.getMain(), null, new BatteryRepositoryImpl$batteryStyle$1$userTrackerCallback$1$onUserChanged$2(this.$$this$conflatedCallbackFlow, ref$ObjectRef, null), 2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [T, com.oplus.systemui.statusbar.pipeline.battery.data.model.BatteryStyleModel] */
    @Override // com.android.systemui.settings.UserTracker.Callback
    public final void onUserChanging(int i, Context context) throws Resources.NotFoundException {
        BatteryRepositoryImpl batteryRepositoryImpl = this.this$0;
        int batteryStyle = batteryRepositoryImpl.getBatteryStyle(i);
        int displayPowerPercent = batteryRepositoryImpl.getDisplayPowerPercent(i, batteryStyle);
        Ref$ObjectRef ref$ObjectRef = this.$model;
        ref$ObjectRef.element = BatteryStyleModel.copy$default((BatteryStyleModel) ref$ObjectRef.element, displayPowerPercent, batteryStyle, null, 0, true, 60);
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_STATUSBAR)) {
            Log.d("SystemUi--Statusbar", "BatteryRepository-->".concat("onUserChanging model: " + ref$ObjectRef.element + " newUser:" + i));
        }
        BuildersKt.launch$default(this.$scope, Dispatchers.getMain(), null, new BatteryRepositoryImpl$batteryStyle$1$userTrackerCallback$1$onUserChanging$2(this.$$this$conflatedCallbackFlow, ref$ObjectRef, null), 2);
    }

    @Override // com.android.systemui.settings.UserTracker.Callback
    public /* bridge */ /* synthetic */ void onUserChanging(int i, Context context, Runnable runnable) {
        super.onUserChanging(i, context, runnable);
    }
}
