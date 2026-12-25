package com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel;

import android.content.Context;
import com.android.systemui.ExpandHelper$$ExternalSyntheticOutline0;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.lifecycle.HydratedActivatable;
import com.android.systemui.lifecycle.Hydrator;
import com.android.systemui.log.table.DiffableExtensionsKt;
import com.android.systemui.log.table.TableLogBuffer;
import com.android.systemui.statusbar.connectivity.ui.MobileContextProvider;
import com.android.systemui.statusbar.pipeline.mobile.ui.model.DualSim;
import com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.StackedMobileIconViewModel;
import com.oplus.systemui.statusbar.pipeline.ui.viewmodel.OplusStackedMobileIconViewModelImpl;
import java.lang.invoke.VarHandle;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class StackedMobileIconViewModelImpl extends HydratedActivatable implements StackedMobileIconViewModel {

    @Deprecated
    public static final String COL_IS_ICON_VISIBLE = "isIconVisible";

    @Deprecated
    public static final String COL_ROAMING = "roam";
    private final Flow _dualSim;
    private final Flow _isIconVisible;
    private final ReadOnlyProperty activityContainerVisible$delegate;
    private final ReadOnlyProperty activityInVisible$delegate;
    private final ReadOnlyProperty activityOutVisible$delegate;
    private final ReadOnlyProperty contentDescription$delegate;
    private final Context context;
    private final ReadOnlyProperty dualSim$delegate;
    private final Flow iconViewModelFlow;
    private final ReadOnlyProperty isIconVisible$delegate;
    private final ReadOnlyProperty mobileContext$delegate;
    private final MobileContextProvider mobileContextProvider;
    private final ReadOnlyProperty networkTypeIcon$delegate;
    private final ReadOnlyProperty roaming$delegate;
    private final TableLogBuffer tableLogger;
    public static final /* synthetic */ KProperty[] $$delegatedProperties = {new PropertyReference1Impl(StackedMobileIconViewModelImpl.class, "dualSim", "getDualSim()Lcom/android/systemui/statusbar/pipeline/mobile/ui/model/DualSim;", 0), ExpandHelper$$ExternalSyntheticOutline0.m(Reflection.factory, StackedMobileIconViewModelImpl.class, "contentDescription", "getContentDescription()Ljava/lang/String;", 0), new PropertyReference1Impl(StackedMobileIconViewModelImpl.class, "networkTypeIcon", "getNetworkTypeIcon()Lcom/android/systemui/common/shared/model/Icon$Resource;", 0), new PropertyReference1Impl(StackedMobileIconViewModelImpl.class, "activityInVisible", "getActivityInVisible()Z", 0), new PropertyReference1Impl(StackedMobileIconViewModelImpl.class, "activityOutVisible", "getActivityOutVisible()Z", 0), new PropertyReference1Impl(StackedMobileIconViewModelImpl.class, OplusStackedMobileIconViewModelImpl.COL_ACTIVITY_CONTAINER_VISIBLE, "getActivityContainerVisible()Z", 0), new PropertyReference1Impl(StackedMobileIconViewModelImpl.class, "mobileContext", "getMobileContext()Landroid/content/Context;", 0), new PropertyReference1Impl(StackedMobileIconViewModelImpl.class, "roaming", "getRoaming()Z", 0), new PropertyReference1Impl(StackedMobileIconViewModelImpl.class, "isIconVisible", "isIconVisible()Z", 0)};
    private static final Companion Companion = new Companion();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory extends StackedMobileIconViewModel.Factory {
        @Override // com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.StackedMobileIconViewModel.Factory
        /* synthetic */ StackedMobileIconViewModel create();

        @Override // com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.StackedMobileIconViewModel.Factory
        StackedMobileIconViewModelImpl create();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public StackedMobileIconViewModelImpl(MobileIconsViewModel mobileIconsViewModel, TableLogBuffer tableLogBuffer, Context context, MobileContextProvider mobileContextProvider) {
        super(3, null, false);
        this.tableLogger = tableLogBuffer;
        this.context = context;
        this.mobileContextProvider = mobileContextProvider;
        StateFlow stackedMobileSubViewModels = mobileIconsViewModel.getStackedMobileSubViewModels();
        this.iconViewModelFlow = stackedMobileSubViewModels;
        Flow flowTransformLatest = FlowKt.transformLatest(stackedMobileSubViewModels, new StackedMobileIconViewModelImpl$special$$inlined$flatMapLatest$1(3, null));
        this._dualSim = flowTransformLatest;
        Flow flowCombine = FlowKt.combine(flowTransformLatest, mobileIconsViewModel.isStackable(), new StackedMobileIconViewModelImpl$_isIconVisible$1(3, null));
        this._isIconVisible = flowCombine;
        Hydrator.StateDelegateProvider stateDelegateProviderHydratedStateOf = hydratedStateOf(com.android.systemui.util.kotlin.FlowKt.pairwiseBy(flowTransformLatest, (Object) null, new StackedMobileIconViewModelImpl$dualSim$2(this, null)), (Flow) null);
        KProperty[] kPropertyArr = $$delegatedProperties;
        this.dualSim$delegate = stateDelegateProviderHydratedStateOf.provideDelegate(this, kPropertyArr[0]);
        this.contentDescription$delegate = hydratedStateOf(flowIfIconIsVisible(FlowKt.transformLatest(stackedMobileSubViewModels, new StackedMobileIconViewModelImpl$special$$inlined$flatMapLatest$2(this, null))), (Flow) null).provideDelegate(this, kPropertyArr[1]);
        this.networkTypeIcon$delegate = hydratedStateOf(flowIfIconIsVisible(FlowKt.transformLatest(stackedMobileSubViewModels, new StackedMobileIconViewModelImpl$special$$inlined$flatMapLatest$3(3, null))), (Flow) null).provideDelegate(this, kPropertyArr[2]);
        Flow flowFlowIfIconIsVisible = flowIfIconIsVisible(FlowKt.transformLatest(stackedMobileSubViewModels, new StackedMobileIconViewModelImpl$special$$inlined$flatMapLatest$4(3, null)));
        StackedMobileIconViewModelImpl$special$$inlined$map$1 stackedMobileIconViewModelImpl$special$$inlined$map$1 = new StackedMobileIconViewModelImpl$special$$inlined$map$1(0 == true ? 1 : 0);
        stackedMobileIconViewModelImpl$special$$inlined$map$1.$this_unsafeTransform$inlined = flowFlowIfIconIsVisible;
        VarHandle.storeStoreFence();
        Boolean bool = Boolean.FALSE;
        this.activityInVisible$delegate = hydratedStateOf((Flow) stackedMobileIconViewModelImpl$special$$inlined$map$1, (StackedMobileIconViewModelImpl$special$$inlined$map$1) bool).provideDelegate(this, kPropertyArr[3]);
        Flow flowFlowIfIconIsVisible2 = flowIfIconIsVisible(FlowKt.transformLatest(stackedMobileSubViewModels, new StackedMobileIconViewModelImpl$special$$inlined$flatMapLatest$5(3, null)));
        StackedMobileIconViewModelImpl$special$$inlined$map$1 stackedMobileIconViewModelImpl$special$$inlined$map$12 = new StackedMobileIconViewModelImpl$special$$inlined$map$1(1);
        stackedMobileIconViewModelImpl$special$$inlined$map$12.$this_unsafeTransform$inlined = flowFlowIfIconIsVisible2;
        VarHandle.storeStoreFence();
        this.activityOutVisible$delegate = hydratedStateOf((Flow) stackedMobileIconViewModelImpl$special$$inlined$map$12, (StackedMobileIconViewModelImpl$special$$inlined$map$1) bool).provideDelegate(this, kPropertyArr[4]);
        Flow flowFlowIfIconIsVisible3 = flowIfIconIsVisible(FlowKt.transformLatest(stackedMobileSubViewModels, new StackedMobileIconViewModelImpl$special$$inlined$flatMapLatest$6(3, null)));
        StackedMobileIconViewModelImpl$special$$inlined$map$1 stackedMobileIconViewModelImpl$special$$inlined$map$13 = new StackedMobileIconViewModelImpl$special$$inlined$map$1(2);
        stackedMobileIconViewModelImpl$special$$inlined$map$13.$this_unsafeTransform$inlined = flowFlowIfIconIsVisible3;
        VarHandle.storeStoreFence();
        this.activityContainerVisible$delegate = hydratedStateOf((Flow) stackedMobileIconViewModelImpl$special$$inlined$map$13, (StackedMobileIconViewModelImpl$special$$inlined$map$1) bool).provideDelegate(this, kPropertyArr[5]);
        StackedMobileIconViewModelImpl$special$$inlined$map$4 stackedMobileIconViewModelImpl$special$$inlined$map$4 = new StackedMobileIconViewModelImpl$special$$inlined$map$4(0 == true ? 1 : 0);
        stackedMobileIconViewModelImpl$special$$inlined$map$4.$this_unsafeTransform$inlined = stackedMobileSubViewModels;
        stackedMobileIconViewModelImpl$special$$inlined$map$4.this$0 = this;
        VarHandle.storeStoreFence();
        this.mobileContext$delegate = hydratedStateOf(flowIfIconIsVisible(stackedMobileIconViewModelImpl$special$$inlined$map$4), (Flow) null).provideDelegate(this, kPropertyArr[6]);
        this.roaming$delegate = hydratedStateOf(FlowKt.transformLatest(flowCombine, new StackedMobileIconViewModelImpl$special$$inlined$flatMapLatest$7(this, null)), (Flow) bool).provideDelegate(this, kPropertyArr[7]);
        this.isIconVisible$delegate = hydratedStateOf(DiffableExtensionsKt.logDiffsForTable(flowCombine, tableLogBuffer, "", "isIconVisible", false), (Flow) bool).provideDelegate(this, kPropertyArr[8]);
    }

    public final Flow flowIfIconIsVisible(Flow flow) {
        return FlowKt.transformLatest(this._isIconVisible, new StackedMobileIconViewModelImpl$flowIfIconIsVisible$$inlined$flatMapLatest$1(flow, null));
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.StackedMobileIconViewModel
    public boolean getActivityContainerVisible() {
        return ((Boolean) this.activityContainerVisible$delegate.getValue(this, $$delegatedProperties[5])).booleanValue();
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.StackedMobileIconViewModel
    public boolean getActivityInVisible() {
        return ((Boolean) this.activityInVisible$delegate.getValue(this, $$delegatedProperties[3])).booleanValue();
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.StackedMobileIconViewModel
    public boolean getActivityOutVisible() {
        return ((Boolean) this.activityOutVisible$delegate.getValue(this, $$delegatedProperties[4])).booleanValue();
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.StackedMobileIconViewModel
    public String getContentDescription() {
        return (String) this.contentDescription$delegate.getValue(this, $$delegatedProperties[1]);
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.StackedMobileIconViewModel
    public DualSim getDualSim() {
        return (DualSim) this.dualSim$delegate.getValue(this, $$delegatedProperties[0]);
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.StackedMobileIconViewModel
    public Context getMobileContext() {
        return (Context) this.mobileContext$delegate.getValue(this, $$delegatedProperties[6]);
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.StackedMobileIconViewModel
    public Icon.Resource getNetworkTypeIcon() {
        return (Icon.Resource) this.networkTypeIcon$delegate.getValue(this, $$delegatedProperties[2]);
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.StackedMobileIconViewModel
    public boolean getRoaming() {
        return ((Boolean) this.roaming$delegate.getValue(this, $$delegatedProperties[7])).booleanValue();
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.StackedMobileIconViewModel
    public final boolean isIconVisible() {
        return ((Boolean) this.isIconVisible$delegate.getValue(this, $$delegatedProperties[8])).booleanValue();
    }
}
