package com.android.systemui.statusbar.pipeline.mobile.data.model;

import android.os.PersistableBundle;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class SystemUiCarrierConfig {
    private final StateFlow allowNetworkSliceIndicator;
    private final BooleanCarrierConfig inflateSignalStrength;
    public boolean isUsingDefault = true;
    private final StateFlow shouldInflateSignalStrength;
    private final BooleanCarrierConfig showNetworkSlice;
    private final BooleanCarrierConfig showOperatorName;
    private final StateFlow showOperatorNameInStatusBar;
    public final int subId;
    private final List<BooleanCarrierConfig> trackedConfigs;

    public SystemUiCarrierConfig(int i, PersistableBundle persistableBundle) {
        this.subId = i;
        BooleanCarrierConfig booleanCarrierConfig = new BooleanCarrierConfig("inflate_signal_strength_bool", persistableBundle);
        this.inflateSignalStrength = booleanCarrierConfig;
        this.shouldInflateSignalStrength = booleanCarrierConfig.getConfig();
        BooleanCarrierConfig booleanCarrierConfig2 = new BooleanCarrierConfig("show_operator_name_in_statusbar_bool", persistableBundle);
        this.showOperatorName = booleanCarrierConfig2;
        this.showOperatorNameInStatusBar = booleanCarrierConfig2.getConfig();
        BooleanCarrierConfig booleanCarrierConfig3 = new BooleanCarrierConfig("show_5g_slice_icon_bool", persistableBundle);
        this.showNetworkSlice = booleanCarrierConfig3;
        this.allowNetworkSliceIndicator = booleanCarrierConfig3.getConfig();
        this.trackedConfigs = CollectionsKt__CollectionsKt.listOf((Object[]) new BooleanCarrierConfig[]{booleanCarrierConfig, booleanCarrierConfig2, booleanCarrierConfig3});
    }

    public static /* synthetic */ void isUsingDefault$annotations() {
    }

    public final StateFlow getAllowNetworkSliceIndicator() {
        return this.allowNetworkSliceIndicator;
    }

    public final StateFlow getShouldInflateSignalStrength() {
        return this.shouldInflateSignalStrength;
    }

    public final StateFlow getShowOperatorNameInStatusBar() {
        return this.showOperatorNameInStatusBar;
    }

    public final int getSubId() {
        return this.subId;
    }

    public final void processNewCarrierConfig(PersistableBundle persistableBundle) {
        this.isUsingDefault = false;
        Iterator<T> it = this.trackedConfigs.iterator();
        while (it.hasNext()) {
            ((BooleanCarrierConfig) it.next()).update(persistableBundle);
        }
    }

    public String toString() {
        return CollectionsKt___CollectionsKt.joinToString$default(this.trackedConfigs, null, null, null, new SystemUiCarrierConfig$$ExternalSyntheticLambda0(0), 31);
    }

    public final String toStringConsideringDefaults() {
        return this.isUsingDefault ? "using defaults" : CollectionsKt___CollectionsKt.joinToString$default(this.trackedConfigs, null, null, null, new SystemUiCarrierConfig$$ExternalSyntheticLambda0(1), 31);
    }
}
