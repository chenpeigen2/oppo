package com.oplus.systemui.statusbar.pipeline.battery.data.repository;

import android.content.res.Configuration;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.oplus.keyguard.folder.OplusBouncerLocationController$clickListener$1$$ExternalSyntheticOutline0;
import com.oplus.systemui.statusbar.pipeline.battery.data.model.BatteryStyleModel;
import com.oplusos.systemui.common.util.LogUtil;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.channels.ProducerScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class BatteryRepositoryImpl$batteryStyle$1$configurationListener$1 implements ConfigurationController.ConfigurationListener {
    public /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;
    public /* synthetic */ Ref$ObjectRef $model;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v1, types: [T, com.oplus.systemui.statusbar.pipeline.battery.data.model.BatteryStyleModel] */
    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public final void onConfigChanged(Configuration configuration) {
        Ref$ObjectRef ref$ObjectRef = this.$model;
        ref$ObjectRef.element = BatteryStyleModel.copy$default((BatteryStyleModel) ref$ObjectRef.element, 0, 0, configuration.getLocales(), configuration.densityDpi, false, 103);
    }

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public final void onDensityOrFontScaleChanged() {
        Ref$ObjectRef ref$ObjectRef = this.$model;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_STATUSBAR)) {
            OplusBouncerLocationController$clickListener$1$$ExternalSyntheticOutline0.m("onDensityOrFontScaleChanged, model: ", ref$ObjectRef.element, "BatteryRepository-->", "SystemUi--Statusbar");
        }
        this.$$this$conflatedCallbackFlow.mo11133trySendJP2dKIU(ref$ObjectRef.element);
    }

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public final void onLocaleListChanged() {
        Ref$ObjectRef ref$ObjectRef = this.$model;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_STATUSBAR)) {
            OplusBouncerLocationController$clickListener$1$$ExternalSyntheticOutline0.m("onLocaleListChanged, model: ", ref$ObjectRef.element, "BatteryRepository-->", "SystemUi--Statusbar");
        }
        this.$$this$conflatedCallbackFlow.mo11133trySendJP2dKIU(ref$ObjectRef.element);
    }
}
