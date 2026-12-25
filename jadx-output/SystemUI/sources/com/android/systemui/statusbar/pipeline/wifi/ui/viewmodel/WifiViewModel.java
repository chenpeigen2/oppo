package com.android.systemui.statusbar.pipeline.wifi.ui.viewmodel;

import android.content.Context;
import com.android.systemui.log.table.DiffableExtensionsKt;
import com.android.systemui.log.table.TableLogBuffer;
import com.android.systemui.statusbar.OplusStatusBarDependencyInstance;
import com.android.systemui.statusbar.pipeline.shared.ConnectivityConstants;
import com.android.systemui.statusbar.pipeline.wifi.domain.interactor.WifiInteractor;
import com.android.systemui.statusbar.pipeline.wifi.shared.WifiConstants;
import com.android.systemui.statusbar.pipeline.wifi.ui.model.WifiIcon;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class WifiViewModel implements WifiViewModelCommon {
    public static final Companion Companion = new Companion();
    private static final String TAG = "WifiViewModel";
    private final Flow activity;
    private final Context context;
    private final Flow isActivityContainerVisible;
    private final Flow isActivityInViewVisible;
    private final Flow isActivityOutViewVisible;
    private final StateFlow wifiIcon;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    public WifiViewModel(ConnectivityConstants connectivityConstants, Context context, TableLogBuffer tableLogBuffer, WifiInteractor wifiInteractor, CoroutineScope coroutineScope, WifiConstants wifiConstants) {
        this.context = context;
        Flow flowCombine = FlowKt.combine(wifiInteractor.isEnabled(), wifiInteractor.isDefault(), wifiInteractor.isForceHidden(), wifiInteractor.getWifiNetwork(), OplusStatusBarDependencyInstance.INSTANCE.getOplusStatusBarDependencyEx().getOplusWifiSignalEx().isUseWifiStyle17Flow(), new WifiViewModel$wifiIcon$1(this, wifiConstants, connectivityConstants, null));
        WifiIcon.Hidden hidden = WifiIcon.Hidden.INSTANCE;
        Flow flowLogDiffsForTable = DiffableExtensionsKt.logDiffsForTable(flowCombine, tableLogBuffer, "", hidden);
        SharingStarted.Companion companion = SharingStarted.Companion;
        this.wifiIcon = FlowKt.stateIn(flowLogDiffsForTable, coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), hidden);
        StateFlow stateFlowStateIn = FlowKt.stateIn(!connectivityConstants.getShouldShowActivityConfig() ? FlowKt.flowOf((Object) null) : FlowKt.combine(wifiInteractor.getActivity(), wifiInteractor.getSsid(), new WifiViewModel$activity$1(3, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), null);
        this.activity = stateFlowStateIn;
        WifiViewModel$special$$inlined$map$1 wifiViewModel$special$$inlined$map$1 = new WifiViewModel$special$$inlined$map$1(0);
        wifiViewModel$special$$inlined$map$1.$this_unsafeTransform$inlined = stateFlowStateIn;
        VarHandle.storeStoreFence();
        SharingStarted sharingStartedWhileSubscribed$default = SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3);
        Boolean bool = Boolean.FALSE;
        this.isActivityInViewVisible = FlowKt.stateIn(wifiViewModel$special$$inlined$map$1, coroutineScope, sharingStartedWhileSubscribed$default, bool);
        WifiViewModel$special$$inlined$map$1 wifiViewModel$special$$inlined$map$12 = new WifiViewModel$special$$inlined$map$1(1);
        wifiViewModel$special$$inlined$map$12.$this_unsafeTransform$inlined = stateFlowStateIn;
        VarHandle.storeStoreFence();
        this.isActivityOutViewVisible = FlowKt.stateIn(wifiViewModel$special$$inlined$map$12, coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), bool);
        WifiViewModel$special$$inlined$map$1 wifiViewModel$special$$inlined$map$13 = new WifiViewModel$special$$inlined$map$1(2);
        wifiViewModel$special$$inlined$map$13.$this_unsafeTransform$inlined = stateFlowStateIn;
        VarHandle.storeStoreFence();
        this.isActivityContainerVisible = FlowKt.stateIn(wifiViewModel$special$$inlined$map$13, coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), bool);
    }

    @Override // com.android.systemui.statusbar.pipeline.wifi.ui.viewmodel.WifiViewModelCommon
    public StateFlow getWifiIcon() {
        return this.wifiIcon;
    }

    @Override // com.android.systemui.statusbar.pipeline.wifi.ui.viewmodel.WifiViewModelCommon
    public Flow isActivityContainerVisible() {
        return this.isActivityContainerVisible;
    }

    @Override // com.android.systemui.statusbar.pipeline.wifi.ui.viewmodel.WifiViewModelCommon
    public Flow isActivityInViewVisible() {
        return this.isActivityInViewVisible;
    }

    @Override // com.android.systemui.statusbar.pipeline.wifi.ui.viewmodel.WifiViewModelCommon
    public Flow isActivityOutViewVisible() {
        return this.isActivityOutViewVisible;
    }
}
