package com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel;

import androidx.compose.runtime.State;
import com.android.systemui.KairosActivatableKt;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.kairos.KairosNetwork;
import com.android.systemui.lifecycle.ExclusiveActivatable;
import com.android.systemui.statusbar.pipeline.mobile.domain.model.SignalIconModel;
import com.android.systemui.statusbar.pipeline.mobile.ui.model.MobileContentDescription;
import com.android.systemui.util.composable.kairos.HydratedComposeStateOfKt;
import com.android.systemui.util.lifecycle.kairos.KairosBuilder;
import com.android.systemui.util.lifecycle.kairos.KairosBuilderKt;
import com.oplus.flexibleactivity.FlexibleActivityTransitionHandler;
import com.oplus.systemui.statusbar.pipeline.ui.viewmodel.OplusStackedMobileIconViewModelImpl;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class MobileIconStateKairos extends ExclusiveActivatable implements MobileIconState {
    private final State activityContainerVisible$delegate;
    private final State activityInVisible$delegate;
    private final State activityOutVisible$delegate;
    private final KairosBuilder builder;
    private final State contentDescription$delegate;
    private final State icon$delegate;
    private final State isVisible$delegate;
    private final KairosNetwork kairosNetwork;
    private final State networkTypeBackground$delegate;
    private final State networkTypeIcon$delegate;
    private final State roaming$delegate;

    public MobileIconStateKairos(MobileIconViewModelKairos mobileIconViewModelKairos, KairosNetwork kairosNetwork) {
        this.kairosNetwork = kairosNetwork;
        KairosBuilder kairosBuilder = KairosBuilderKt.kairosBuilder();
        this.builder = kairosBuilder;
        com.android.systemui.kairos.State stateIsVisible = mobileIconViewModelKairos.isVisible();
        Boolean bool = Boolean.FALSE;
        this.isVisible$delegate = HydratedComposeStateOfKt.hydratedComposeStateOf(kairosBuilder, FlexibleActivityTransitionHandler.ACTIVITY_VISIBLE, stateIsVisible, bool);
        this.icon$delegate = HydratedComposeStateOfKt.hydratedComposeStateOf(kairosBuilder, "icon", mobileIconViewModelKairos.getIcon(), SignalIconModel.Companion.getDEFAULT());
        this.contentDescription$delegate = HydratedComposeStateOfKt.hydratedComposeStateOf(kairosBuilder, "contentDescriptions", mobileIconViewModelKairos.getContentDescription(), null);
        this.roaming$delegate = HydratedComposeStateOfKt.hydratedComposeStateOf(kairosBuilder, "roaming", mobileIconViewModelKairos.getRoaming(), bool);
        this.networkTypeIcon$delegate = HydratedComposeStateOfKt.hydratedComposeStateOf(kairosBuilder, "networkTypeIcon", mobileIconViewModelKairos.getNetworkTypeIcon(), null);
        this.networkTypeBackground$delegate = HydratedComposeStateOfKt.hydratedComposeStateOf(kairosBuilder, "networkTypeBackground", mobileIconViewModelKairos.getNetworkTypeBackground(), null);
        this.activityInVisible$delegate = HydratedComposeStateOfKt.hydratedComposeStateOf(kairosBuilder, "activityInVisible", mobileIconViewModelKairos.getActivityInVisible(), bool);
        this.activityOutVisible$delegate = HydratedComposeStateOfKt.hydratedComposeStateOf(kairosBuilder, "activityOutVisible", mobileIconViewModelKairos.getActivityOutVisible(), bool);
        this.activityContainerVisible$delegate = HydratedComposeStateOfKt.hydratedComposeStateOf(kairosBuilder, OplusStackedMobileIconViewModelImpl.COL_ACTIVITY_CONTAINER_VISIBLE, mobileIconViewModelKairos.getActivityContainerVisible(), bool);
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.MobileIconState
    public boolean getActivityContainerVisible() {
        return ((Boolean) this.activityContainerVisible$delegate.getValue()).booleanValue();
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.MobileIconState
    public boolean getActivityInVisible() {
        return ((Boolean) this.activityInVisible$delegate.getValue()).booleanValue();
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.MobileIconState
    public boolean getActivityOutVisible() {
        return ((Boolean) this.activityOutVisible$delegate.getValue()).booleanValue();
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.MobileIconState
    public MobileContentDescription getContentDescription() {
        return (MobileContentDescription) this.contentDescription$delegate.getValue();
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.MobileIconState
    public SignalIconModel getIcon() {
        return (SignalIconModel) this.icon$delegate.getValue();
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.MobileIconState
    public Icon.Resource getNetworkTypeBackground() {
        return (Icon.Resource) this.networkTypeBackground$delegate.getValue();
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.MobileIconState
    public Icon.Resource getNetworkTypeIcon() {
        return (Icon.Resource) this.networkTypeIcon$delegate.getValue();
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.MobileIconState
    public boolean getRoaming() {
        return ((Boolean) this.roaming$delegate.getValue()).booleanValue();
    }

    @Override // com.android.systemui.lifecycle.ExclusiveActivatable
    public Object onActivated(Continuation continuation) {
        Object objActivateIn = KairosActivatableKt.activateIn(this.builder, this.kairosNetwork, continuation);
        return objActivateIn == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objActivateIn : Unit.INSTANCE;
    }
}
