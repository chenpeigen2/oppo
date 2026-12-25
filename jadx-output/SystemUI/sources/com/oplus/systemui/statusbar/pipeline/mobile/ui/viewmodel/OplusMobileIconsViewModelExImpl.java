package com.oplus.systemui.statusbar.pipeline.mobile.ui.viewmodel;

import com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.OplusMobileIconsViewModelEx;
import com.oplus.systemui.statusbar.pipeline.mobile.data.OplusMobileConnectionsRepository;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusMobileIconsViewModelExImpl extends OplusMobileIconsViewModelEx {
    public static final /* synthetic */ int $r8$clinit = 0;
    public StateFlow activeDataSubId;
    public StateFlow icons;
    private final Lazy isStackedIconsEnable$delegate;
    public StateFlow mobileSubViewModels;
    private final OplusMobileConnectionsRepository oplusMobileConnectionsRepository;
    private final CoroutineScope scope;
    private final Lazy sidecarSubscriptionIds$delegate;
    private final Lazy stackedMobileSubViewModels$delegate;
    private final Lazy stackedSubscriptionIds$delegate;
    private final Lazy visibleOrderedSubIds$delegate;

    public static StateFlow $r8$lambda$361m55kHpFYyufhE5MunB2k98qU(OplusMobileIconsViewModelExImpl oplusMobileIconsViewModelExImpl) {
        StateFlow visibleOrderedSubIds = oplusMobileIconsViewModelExImpl.getVisibleOrderedSubIds();
        StateFlow stateFlow = oplusMobileIconsViewModelExImpl.activeDataSubId;
        if (stateFlow == null) {
            stateFlow = null;
        }
        return FlowKt.stateIn(FlowKt.distinctUntilChanged(FlowKt.combine(visibleOrderedSubIds, stateFlow, oplusMobileIconsViewModelExImpl.oplusMobileConnectionsRepository.getPriorityCardEffectiveSubId(), new OplusMobileIconsViewModelExImpl$stackedSubscriptionIds$2$1(oplusMobileIconsViewModelExImpl, null))), oplusMobileIconsViewModelExImpl.scope, SharingStarted.Companion.WhileSubscribed$default(SharingStarted.Companion, 0L, 3), CollectionsKt__CollectionsKt.emptyList());
    }

    public static StateFlow $r8$lambda$7PlrvDv7zpNCnhMmoknp5CpToGo(OplusMobileIconsViewModelExImpl oplusMobileIconsViewModelExImpl) {
        StateFlow stateFlow = oplusMobileIconsViewModelExImpl.mobileSubViewModels;
        if (stateFlow == null) {
            stateFlow = null;
        }
        return FlowKt.stateIn(FlowKt.distinctUntilChanged(FlowKt.transformLatest(stateFlow, new OplusMobileIconsViewModelExImpl$visibleOrderedSubIds_delegate$lambda$5$$inlined$flatMapLatest$1(3, null))), oplusMobileIconsViewModelExImpl.scope, SharingStarted.Companion.WhileSubscribed$default(SharingStarted.Companion, 0L, 3), CollectionsKt__CollectionsKt.emptyList());
    }

    public static StateFlow $r8$lambda$BUiRSZ2sFHYuBkm1jl7JMWXy7qw(OplusMobileIconsViewModelExImpl oplusMobileIconsViewModelExImpl) {
        StateFlow visibleOrderedSubIds = oplusMobileIconsViewModelExImpl.getVisibleOrderedSubIds();
        OplusMobileIconsViewModelExImpl$sidecarSubscriptionIds_delegate$lambda$8$$inlined$map$1 oplusMobileIconsViewModelExImpl$sidecarSubscriptionIds_delegate$lambda$8$$inlined$map$1 = new OplusMobileIconsViewModelExImpl$sidecarSubscriptionIds_delegate$lambda$8$$inlined$map$1(0);
        oplusMobileIconsViewModelExImpl$sidecarSubscriptionIds_delegate$lambda$8$$inlined$map$1.$this_unsafeTransform$inlined = visibleOrderedSubIds;
        VarHandle.storeStoreFence();
        return FlowKt.stateIn(FlowKt.distinctUntilChanged(oplusMobileIconsViewModelExImpl$sidecarSubscriptionIds_delegate$lambda$8$$inlined$map$1), oplusMobileIconsViewModelExImpl.scope, SharingStarted.Companion.WhileSubscribed$default(SharingStarted.Companion, 0L, 3), CollectionsKt__CollectionsKt.emptyList());
    }

    public static StateFlow $r8$lambda$vVtpdO_i8TiTuYHazyFh1P5JVUY(OplusMobileIconsViewModelExImpl oplusMobileIconsViewModelExImpl) {
        StateFlow stateFlow = oplusMobileIconsViewModelExImpl.mobileSubViewModels;
        if (stateFlow == null) {
            stateFlow = null;
        }
        return FlowKt.stateIn(FlowKt.combine(stateFlow, oplusMobileIconsViewModelExImpl.getStackedSubscriptionIds(), new OplusMobileIconsViewModelExImpl$stackedMobileSubViewModels$2$1(3, null)), oplusMobileIconsViewModelExImpl.scope, SharingStarted.Companion.WhileSubscribed$default(SharingStarted.Companion, 0L, 3), CollectionsKt__CollectionsKt.emptyList());
    }

    public OplusMobileIconsViewModelExImpl(CoroutineScope coroutineScope, OplusMobileConnectionsRepository oplusMobileConnectionsRepository) {
        this.scope = coroutineScope;
        this.oplusMobileConnectionsRepository = oplusMobileConnectionsRepository;
        OplusMobileIconsViewModelExImpl$$ExternalSyntheticLambda4 oplusMobileIconsViewModelExImpl$$ExternalSyntheticLambda4 = new OplusMobileIconsViewModelExImpl$$ExternalSyntheticLambda4(1);
        oplusMobileIconsViewModelExImpl$$ExternalSyntheticLambda4.f$0 = this;
        VarHandle.storeStoreFence();
        this.visibleOrderedSubIds$delegate = LazyKt__LazyJVMKt.lazy(oplusMobileIconsViewModelExImpl$$ExternalSyntheticLambda4);
        OplusMobileIconsViewModelExImpl$$ExternalSyntheticLambda4 oplusMobileIconsViewModelExImpl$$ExternalSyntheticLambda42 = new OplusMobileIconsViewModelExImpl$$ExternalSyntheticLambda4(2);
        oplusMobileIconsViewModelExImpl$$ExternalSyntheticLambda42.f$0 = this;
        VarHandle.storeStoreFence();
        this.stackedSubscriptionIds$delegate = LazyKt__LazyJVMKt.lazy(oplusMobileIconsViewModelExImpl$$ExternalSyntheticLambda42);
        OplusMobileIconsViewModelExImpl$$ExternalSyntheticLambda4 oplusMobileIconsViewModelExImpl$$ExternalSyntheticLambda43 = new OplusMobileIconsViewModelExImpl$$ExternalSyntheticLambda4(3);
        oplusMobileIconsViewModelExImpl$$ExternalSyntheticLambda43.f$0 = this;
        VarHandle.storeStoreFence();
        this.sidecarSubscriptionIds$delegate = LazyKt__LazyJVMKt.lazy(oplusMobileIconsViewModelExImpl$$ExternalSyntheticLambda43);
        OplusMobileIconsViewModelExImpl$$ExternalSyntheticLambda4 oplusMobileIconsViewModelExImpl$$ExternalSyntheticLambda44 = new OplusMobileIconsViewModelExImpl$$ExternalSyntheticLambda4(4);
        oplusMobileIconsViewModelExImpl$$ExternalSyntheticLambda44.f$0 = this;
        VarHandle.storeStoreFence();
        this.stackedMobileSubViewModels$delegate = LazyKt__LazyJVMKt.lazy(oplusMobileIconsViewModelExImpl$$ExternalSyntheticLambda44);
        OplusMobileIconsViewModelExImpl$$ExternalSyntheticLambda4 oplusMobileIconsViewModelExImpl$$ExternalSyntheticLambda45 = new OplusMobileIconsViewModelExImpl$$ExternalSyntheticLambda4(0);
        oplusMobileIconsViewModelExImpl$$ExternalSyntheticLambda45.f$0 = this;
        VarHandle.storeStoreFence();
        this.isStackedIconsEnable$delegate = LazyKt__LazyJVMKt.lazy(oplusMobileIconsViewModelExImpl$$ExternalSyntheticLambda45);
    }

    private final StateFlow getVisibleOrderedSubIds() {
        return (StateFlow) this.visibleOrderedSubIds$delegate.getValue();
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.OplusMobileIconsViewModelEx
    public void bind(StateFlow stateFlow, StateFlow stateFlow2, StateFlow stateFlow3) {
        if (this.mobileSubViewModels != null) {
            return;
        }
        this.mobileSubViewModels = stateFlow;
        this.activeDataSubId = stateFlow2;
        this.icons = stateFlow3;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.OplusMobileIconsViewModelEx
    public StateFlow getSidecarSubscriptionIds() {
        return (StateFlow) this.sidecarSubscriptionIds$delegate.getValue();
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.OplusMobileIconsViewModelEx
    public StateFlow getStackedMobileSubViewModels() {
        return (StateFlow) this.stackedMobileSubViewModels$delegate.getValue();
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.OplusMobileIconsViewModelEx
    public StateFlow getStackedSubscriptionIds() {
        return (StateFlow) this.stackedSubscriptionIds$delegate.getValue();
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.OplusMobileIconsViewModelEx
    public Flow isStackedIconsEnable() {
        return (Flow) this.isStackedIconsEnable$delegate.getValue();
    }
}
