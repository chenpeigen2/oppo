package com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel;

import android.content.Context;
import androidx.compose.runtime.State;
import com.android.systemui.KairosActivatableKt;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.kairos.CombineKt;
import com.android.systemui.kairos.KairosNetwork;
import com.android.systemui.kairos.StateKt;
import com.android.systemui.lifecycle.ExclusiveActivatable;
import com.android.systemui.statusbar.connectivity.ui.MobileContextProvider;
import com.android.systemui.statusbar.pipeline.mobile.ui.model.DualSim;
import com.android.systemui.statusbar.pipeline.mobile.ui.model.MobileContentDescription;
import com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.StackedMobileIconViewModel;
import com.android.systemui.util.composable.kairos.HydratedComposeStateOfKt;
import com.android.systemui.util.lifecycle.kairos.KairosBuilder;
import com.android.systemui.util.lifecycle.kairos.KairosBuilderKt;
import com.oplus.systemui.statusbar.pipeline.ui.viewmodel.OplusStackedMobileIconViewModelImpl;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class StackedMobileIconViewModelKairos extends ExclusiveActivatable implements StackedMobileIconViewModel {
    private final State activityContainerVisible$delegate;
    private final State activityInVisible$delegate;
    private final State activityOutVisible$delegate;
    private final KairosBuilder builder;
    private final State contentDescription$delegate;
    private final Context context;
    private final State dualSim$delegate;
    private final com.android.systemui.kairos.State iconList;
    private final State isStackable$delegate;
    private final KairosNetwork kairosNetwork;
    private final State mobileContext$delegate;
    private final MobileContextProvider mobileContextProvider;
    private final State networkTypeIcon$delegate;
    private final State roaming$delegate;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface Factory extends StackedMobileIconViewModel.Factory {
        @Override // com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.StackedMobileIconViewModel.Factory
        /* synthetic */ StackedMobileIconViewModel create();

        @Override // com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.StackedMobileIconViewModel.Factory
        StackedMobileIconViewModelKairos create();
    }

    public static CharSequence $r8$lambda$erllGvihcU2jkI0c8vdT_oqfjm8(StackedMobileIconViewModelKairos stackedMobileIconViewModelKairos, MobileContentDescription mobileContentDescription) {
        String strLoadContentDescription;
        return (mobileContentDescription == null || (strLoadContentDescription = mobileContentDescription.loadContentDescription(stackedMobileIconViewModelKairos.context)) == null) ? "" : strLoadContentDescription;
    }

    public static Context $r8$lambda$kc2IZyWNMyB1k3CdNdKxcxpQS5I(StackedMobileIconViewModelKairos stackedMobileIconViewModelKairos, List list) {
        MobileIconViewModelKairos mobileIconViewModelKairos = (MobileIconViewModelKairos) CollectionsKt___CollectionsKt.firstOrNull(list);
        if (mobileIconViewModelKairos != null) {
            return stackedMobileIconViewModelKairos.mobileContextProvider.getMobileContextForSub(mobileIconViewModelKairos.getSubscriptionId(), stackedMobileIconViewModelKairos.context);
        }
        return null;
    }

    public StackedMobileIconViewModelKairos(MobileIconsViewModelKairos mobileIconsViewModelKairos, Context context, MobileContextProvider mobileContextProvider, KairosNetwork kairosNetwork) {
        this.context = context;
        this.mobileContextProvider = mobileContextProvider;
        this.kairosNetwork = kairosNetwork;
        KairosBuilder kairosBuilder = KairosBuilderKt.kairosBuilder();
        this.builder = kairosBuilder;
        com.android.systemui.kairos.State stateIsStackable = mobileIconsViewModelKairos.isStackable();
        Boolean bool = Boolean.FALSE;
        this.isStackable$delegate = HydratedComposeStateOfKt.hydratedComposeStateOf(kairosBuilder, "StackedMobileIconViewModelKairos.isStackable", stateIsStackable, bool);
        com.android.systemui.kairos.State stateCombine = CombineKt.combine(mobileIconsViewModelKairos.getIcons(), mobileIconsViewModelKairos.getActiveSubscriptionId(), new StackedMobileIconViewModelKairos$$ExternalSyntheticLambda0());
        this.iconList = stateCombine;
        int i = 0;
        this.dualSim$delegate = HydratedComposeStateOfKt.hydratedComposeStateOf(kairosBuilder, "StackedMobileIconViewModelKairos.dualSim", StateKt.flatMap(stateCombine, new StackedMobileIconViewModelKairos$$ExternalSyntheticLambda1(i)), null);
        StackedMobileIconViewModelKairos$$ExternalSyntheticLambda2 stackedMobileIconViewModelKairos$$ExternalSyntheticLambda2 = new StackedMobileIconViewModelKairos$$ExternalSyntheticLambda2(i);
        stackedMobileIconViewModelKairos$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        this.contentDescription$delegate = HydratedComposeStateOfKt.hydratedComposeStateOf(kairosBuilder, "StackedMobileIconViewModelKairos.contentDescription", StateKt.flatMap(stateCombine, stackedMobileIconViewModelKairos$$ExternalSyntheticLambda2), null);
        this.networkTypeIcon$delegate = HydratedComposeStateOfKt.hydratedComposeStateOf(kairosBuilder, "StackedMobileIconViewModelKairos.networkTypeIcon", StateKt.flatMap(stateCombine, new StackedMobileIconViewModelKairos$$ExternalSyntheticLambda1(2)), null);
        this.activityInVisible$delegate = HydratedComposeStateOfKt.hydratedComposeStateOf(kairosBuilder, "activityInVisible", StateKt.flatMap(stateCombine, new StackedMobileIconViewModelKairos$$ExternalSyntheticLambda1(3)), bool);
        this.activityOutVisible$delegate = HydratedComposeStateOfKt.hydratedComposeStateOf(kairosBuilder, "activityOutVisible", StateKt.flatMap(stateCombine, new StackedMobileIconViewModelKairos$$ExternalSyntheticLambda1(4)), bool);
        this.activityContainerVisible$delegate = HydratedComposeStateOfKt.hydratedComposeStateOf(kairosBuilder, OplusStackedMobileIconViewModelImpl.COL_ACTIVITY_CONTAINER_VISIBLE, StateKt.flatMap(stateCombine, new StackedMobileIconViewModelKairos$$ExternalSyntheticLambda1(5)), bool);
        StackedMobileIconViewModelKairos$$ExternalSyntheticLambda2 stackedMobileIconViewModelKairos$$ExternalSyntheticLambda22 = new StackedMobileIconViewModelKairos$$ExternalSyntheticLambda2(1);
        stackedMobileIconViewModelKairos$$ExternalSyntheticLambda22.f$0 = this;
        VarHandle.storeStoreFence();
        this.mobileContext$delegate = HydratedComposeStateOfKt.hydratedComposeStateOf(kairosBuilder, "StackedMobileIconViewModelKairos.mobileContext", StateKt.map(stateCombine, stackedMobileIconViewModelKairos$$ExternalSyntheticLambda22), null);
        this.roaming$delegate = HydratedComposeStateOfKt.hydratedComposeStateOf(kairosBuilder, "roaming", StateKt.flatMap(stateCombine, new StackedMobileIconViewModelKairos$$ExternalSyntheticLambda1(6)), bool);
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.StackedMobileIconViewModel
    public boolean getActivityContainerVisible() {
        return ((Boolean) this.activityContainerVisible$delegate.getValue()).booleanValue();
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.StackedMobileIconViewModel
    public boolean getActivityInVisible() {
        return ((Boolean) this.activityInVisible$delegate.getValue()).booleanValue();
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.StackedMobileIconViewModel
    public boolean getActivityOutVisible() {
        return ((Boolean) this.activityOutVisible$delegate.getValue()).booleanValue();
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.StackedMobileIconViewModel
    public String getContentDescription() {
        return (String) this.contentDescription$delegate.getValue();
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.StackedMobileIconViewModel
    public DualSim getDualSim() {
        return (DualSim) this.dualSim$delegate.getValue();
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.StackedMobileIconViewModel
    public Context getMobileContext() {
        return (Context) this.mobileContext$delegate.getValue();
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.StackedMobileIconViewModel
    public Icon.Resource getNetworkTypeIcon() {
        return (Icon.Resource) this.networkTypeIcon$delegate.getValue();
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.StackedMobileIconViewModel
    public boolean getRoaming() {
        return ((Boolean) this.roaming$delegate.getValue()).booleanValue();
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.StackedMobileIconViewModel
    public final boolean isIconVisible() {
        return ((Boolean) this.isStackable$delegate.getValue()).booleanValue() && getDualSim() != null;
    }

    @Override // com.android.systemui.lifecycle.ExclusiveActivatable
    public Object onActivated(Continuation continuation) {
        Object objActivateIn = KairosActivatableKt.activateIn(this.builder, this.kairosNetwork, continuation);
        return objActivateIn == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objActivateIn : Unit.INSTANCE;
    }
}
