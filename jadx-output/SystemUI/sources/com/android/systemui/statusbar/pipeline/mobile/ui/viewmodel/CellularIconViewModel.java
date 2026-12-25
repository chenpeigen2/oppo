package com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel;

import com.android.systemui.log.table.DiffableExtensionsKt;
import com.android.systemui.statusbar.pipeline.airplane.domain.interactor.AirplaneModeInteractor;
import com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractor;
import com.android.systemui.statusbar.pipeline.shared.ConnectivityConstants;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function4;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class CellularIconViewModel implements MobileIconViewModelCommon {
    private final Flow activity;
    private final Flow activityContainerVisible;
    private final Flow activityInVisible;
    private final Flow activityOutVisible;
    private final Flow contentDescription;
    private final Flow icon;
    private final StateFlow isVisible;
    private final Flow mobileSubIsDefault;
    private final StateFlow networkTypeBackground;
    private final Flow networkTypeIcon;
    private final StateFlow roaming;
    private final Flow showNetworkTypeIcon;
    public final int subscriptionId;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.CellularIconViewModel$isVisible$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function4 {
        /* synthetic */ boolean Z$0;
        /* synthetic */ boolean Z$1;
        /* synthetic */ boolean Z$2;
        int label;

        @Override // kotlin.jvm.functions.Function4
        public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
            boolean zBooleanValue3 = ((Boolean) obj3).booleanValue();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(4, (Continuation) obj4);
            anonymousClass1.Z$0 = zBooleanValue;
            anonymousClass1.Z$1 = zBooleanValue2;
            anonymousClass1.Z$2 = zBooleanValue3;
            return anonymousClass1.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z = this.Z$0;
            boolean z2 = this.Z$1;
            boolean z3 = this.Z$2;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            if (z3) {
                z2 = false;
            } else if (!z) {
                z2 = true;
            }
            return Boxing.boxBoolean(z2);
        }
    }

    public CellularIconViewModel(int i, MobileIconInteractor mobileIconInteractor, AirplaneModeInteractor airplaneModeInteractor, ConnectivityConstants connectivityConstants, CoroutineScope coroutineScope) {
        this.subscriptionId = i;
        Flow flowLogDiffsForTable = DiffableExtensionsKt.logDiffsForTable(FlowKt.distinctUntilChanged(!connectivityConstants.getHasDataCapabilities() ? FlowKt.flowOf(Boolean.FALSE) : FlowKt.combine(airplaneModeInteractor.isAirplaneMode(), mobileIconInteractor.isAllowedDuringAirplaneMode(), mobileIconInteractor.isForceHidden(), new AnonymousClass1(4, null))), mobileIconInteractor.getTableLogBuffer(), "", "visible", false);
        SharingStarted.Companion companion = SharingStarted.Companion;
        int i2 = 3;
        SharingStarted sharingStartedWhileSubscribed$default = SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3);
        Boolean bool = Boolean.FALSE;
        this.isVisible = FlowKt.stateIn(flowLogDiffsForTable, coroutineScope, sharingStartedWhileSubscribed$default, bool);
        this.icon = mobileIconInteractor.getSignalLevelIcon();
        this.contentDescription = FlowKt.stateIn(FlowKt.combine(mobileIconInteractor.getSignalLevelIcon(), mobileIconInteractor.getNetworkName(), new CellularIconViewModel$contentDescription$1(this, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), null);
        StateFlow stateFlowStateIn = FlowKt.stateIn(FlowKt.combine(mobileIconInteractor.getMobileIsDefault(), mobileIconInteractor.getMobileCellularSubId(), new CellularIconViewModel$mobileSubIsDefault$1(this, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), bool);
        this.mobileSubIsDefault = stateFlowStateIn;
        StateFlow stateFlowStateIn2 = FlowKt.stateIn(DiffableExtensionsKt.logDiffsForTable(FlowKt.distinctUntilChanged(FlowKt.combine(mobileIconInteractor.isDataConnected(), mobileIconInteractor.isDataEnabled(), mobileIconInteractor.getAlwaysShowDataRatIcon(), stateFlowStateIn, mobileIconInteractor.getCarrierNetworkChangeActive(), new CellularIconViewModel$showNetworkTypeIcon$1(null))), mobileIconInteractor.getTableLogBuffer(), "", "showNetworkTypeIcon", false), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), bool);
        this.showNetworkTypeIcon = stateFlowStateIn2;
        this.networkTypeIcon = FlowKt.stateIn(FlowKt.distinctUntilChanged(FlowKt.combine(mobileIconInteractor.getNetworkTypeIconGroup(), stateFlowStateIn2, new CellularIconViewModel$networkTypeIcon$1(3, null))), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), null);
        Flow showSliceAttribution = mobileIconInteractor.getShowSliceAttribution();
        CellularIconViewModel$special$$inlined$map$1 cellularIconViewModel$special$$inlined$map$1 = new CellularIconViewModel$special$$inlined$map$1(0);
        cellularIconViewModel$special$$inlined$map$1.$this_unsafeTransform$inlined = showSliceAttribution;
        VarHandle.storeStoreFence();
        this.networkTypeBackground = FlowKt.stateIn(cellularIconViewModel$special$$inlined$map$1, coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), null);
        this.roaming = FlowKt.stateIn(DiffableExtensionsKt.logDiffsForTable(mobileIconInteractor.isRoaming(), mobileIconInteractor.getTableLogBuffer(), "", "roaming", false), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), bool);
        Flow flowFlowOf = !connectivityConstants.getShouldShowActivityConfig() ? FlowKt.flowOf((Object) null) : mobileIconInteractor.getActivity();
        this.activity = flowFlowOf;
        CellularIconViewModel$special$$inlined$map$1 cellularIconViewModel$special$$inlined$map$12 = new CellularIconViewModel$special$$inlined$map$1(1);
        cellularIconViewModel$special$$inlined$map$12.$this_unsafeTransform$inlined = flowFlowOf;
        VarHandle.storeStoreFence();
        this.activityInVisible = FlowKt.stateIn(cellularIconViewModel$special$$inlined$map$12, coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), bool);
        CellularIconViewModel$special$$inlined$map$1 cellularIconViewModel$special$$inlined$map$13 = new CellularIconViewModel$special$$inlined$map$1(2);
        cellularIconViewModel$special$$inlined$map$13.$this_unsafeTransform$inlined = flowFlowOf;
        VarHandle.storeStoreFence();
        this.activityOutVisible = FlowKt.stateIn(cellularIconViewModel$special$$inlined$map$13, coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), bool);
        CellularIconViewModel$special$$inlined$map$1 cellularIconViewModel$special$$inlined$map$14 = new CellularIconViewModel$special$$inlined$map$1(i2);
        cellularIconViewModel$special$$inlined$map$14.$this_unsafeTransform$inlined = flowFlowOf;
        VarHandle.storeStoreFence();
        this.activityContainerVisible = FlowKt.stateIn(cellularIconViewModel$special$$inlined$map$14, coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), bool);
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.MobileIconViewModelCommon
    public Flow getActivityContainerVisible() {
        return this.activityContainerVisible;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.MobileIconViewModelCommon
    public Flow getActivityInVisible() {
        return this.activityInVisible;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.MobileIconViewModelCommon
    public Flow getActivityOutVisible() {
        return this.activityOutVisible;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.MobileIconViewModelCommon
    public Flow getContentDescription() {
        return this.contentDescription;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.MobileIconViewModelCommon
    public Flow getIcon() {
        return this.icon;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.MobileIconViewModelCommon
    public StateFlow getNetworkTypeBackground() {
        return this.networkTypeBackground;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.MobileIconViewModelCommon
    public Flow getNetworkTypeIcon() {
        return this.networkTypeIcon;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.MobileIconViewModelCommon
    public int getSubscriptionId() {
        return this.subscriptionId;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.MobileIconViewModelCommon
    public StateFlow isVisible() {
        return this.isVisible;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.MobileIconViewModelCommon
    public StateFlow getRoaming() {
        return this.roaming;
    }
}
