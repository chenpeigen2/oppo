package com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel;

import androidx.car.app.model.constraints.ActionsConstraints$$ExternalSyntheticOutline0;
import com.android.systemui.ExpandHelper$$ExternalSyntheticOutline0;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.lifecycle.HydratedActivatable;
import com.android.systemui.lifecycle.Hydrator;
import com.android.systemui.statusbar.pipeline.mobile.domain.model.SignalIconModel;
import com.android.systemui.statusbar.pipeline.mobile.ui.model.MobileContentDescription;
import com.oplus.flexibleactivity.FlexibleActivityTransitionHandler;
import com.oplus.systemui.statusbar.pipeline.ui.viewmodel.OplusStackedMobileIconViewModelImpl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class MobileIconStateImpl extends HydratedActivatable implements MobileIconState {
    public static final /* synthetic */ KProperty[] $$delegatedProperties = {new PropertyReference1Impl(MobileIconStateImpl.class, FlexibleActivityTransitionHandler.ACTIVITY_VISIBLE, "isVisible()Z", 0), ExpandHelper$$ExternalSyntheticOutline0.m(Reflection.factory, MobileIconStateImpl.class, "icon", "getIcon()Lcom/android/systemui/statusbar/pipeline/mobile/domain/model/SignalIconModel;", 0), new PropertyReference1Impl(MobileIconStateImpl.class, "contentDescription", "getContentDescription()Lcom/android/systemui/statusbar/pipeline/mobile/ui/model/MobileContentDescription;", 0), new PropertyReference1Impl(MobileIconStateImpl.class, "roaming", "getRoaming()Z", 0), new PropertyReference1Impl(MobileIconStateImpl.class, "networkTypeIcon", "getNetworkTypeIcon()Lcom/android/systemui/common/shared/model/Icon$Resource;", 0), new PropertyReference1Impl(MobileIconStateImpl.class, "networkTypeBackground", "getNetworkTypeBackground()Lcom/android/systemui/common/shared/model/Icon$Resource;", 0), new PropertyReference1Impl(MobileIconStateImpl.class, "activityInVisible", "getActivityInVisible()Z", 0), new PropertyReference1Impl(MobileIconStateImpl.class, "activityOutVisible", "getActivityOutVisible()Z", 0), new PropertyReference1Impl(MobileIconStateImpl.class, OplusStackedMobileIconViewModelImpl.COL_ACTIVITY_CONTAINER_VISIBLE, "getActivityContainerVisible()Z", 0)};
    private final ReadOnlyProperty activityContainerVisible$delegate;
    private final ReadOnlyProperty activityInVisible$delegate;
    private final ReadOnlyProperty activityOutVisible$delegate;
    private final ReadOnlyProperty contentDescription$delegate;
    private final ReadOnlyProperty icon$delegate;
    private final ReadOnlyProperty isVisible$delegate;
    private final ReadOnlyProperty networkTypeBackground$delegate;
    private final ReadOnlyProperty networkTypeIcon$delegate;
    private final ReadOnlyProperty roaming$delegate;

    public MobileIconStateImpl(MobileIconViewModelCommon mobileIconViewModelCommon) {
        super(1, ActionsConstraints$$ExternalSyntheticOutline0.m(mobileIconViewModelCommon.getSubscriptionId(), "MobileIconStateImpl[", "].hydrator"), false);
        Hydrator.StateDelegateProvider stateDelegateProviderHydratedStateOf = hydratedStateOf(mobileIconViewModelCommon.isVisible());
        KProperty[] kPropertyArr = $$delegatedProperties;
        this.isVisible$delegate = stateDelegateProviderHydratedStateOf.provideDelegate(this, kPropertyArr[0]);
        this.icon$delegate = hydratedStateOf(mobileIconViewModelCommon.getIcon(), (Flow) SignalIconModel.Companion.getDEFAULT()).provideDelegate(this, kPropertyArr[1]);
        this.contentDescription$delegate = hydratedStateOf(mobileIconViewModelCommon.getContentDescription(), (Flow) null).provideDelegate(this, kPropertyArr[2]);
        Flow roaming = mobileIconViewModelCommon.getRoaming();
        Boolean bool = Boolean.FALSE;
        this.roaming$delegate = hydratedStateOf(roaming, (Flow) bool).provideDelegate(this, kPropertyArr[3]);
        this.networkTypeIcon$delegate = hydratedStateOf(mobileIconViewModelCommon.getNetworkTypeIcon(), (Flow) null).provideDelegate(this, kPropertyArr[4]);
        this.networkTypeBackground$delegate = hydratedStateOf(mobileIconViewModelCommon.getNetworkTypeBackground()).provideDelegate(this, kPropertyArr[5]);
        this.activityInVisible$delegate = hydratedStateOf(mobileIconViewModelCommon.getActivityInVisible(), (Flow) bool).provideDelegate(this, kPropertyArr[6]);
        this.activityOutVisible$delegate = hydratedStateOf(mobileIconViewModelCommon.getActivityOutVisible(), (Flow) bool).provideDelegate(this, kPropertyArr[7]);
        this.activityContainerVisible$delegate = hydratedStateOf(mobileIconViewModelCommon.getActivityContainerVisible(), (Flow) bool).provideDelegate(this, kPropertyArr[8]);
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.MobileIconState
    public boolean getActivityContainerVisible() {
        return ((Boolean) this.activityContainerVisible$delegate.getValue(this, $$delegatedProperties[8])).booleanValue();
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.MobileIconState
    public boolean getActivityInVisible() {
        return ((Boolean) this.activityInVisible$delegate.getValue(this, $$delegatedProperties[6])).booleanValue();
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.MobileIconState
    public boolean getActivityOutVisible() {
        return ((Boolean) this.activityOutVisible$delegate.getValue(this, $$delegatedProperties[7])).booleanValue();
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.MobileIconState
    public MobileContentDescription getContentDescription() {
        return (MobileContentDescription) this.contentDescription$delegate.getValue(this, $$delegatedProperties[2]);
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.MobileIconState
    public SignalIconModel getIcon() {
        return (SignalIconModel) this.icon$delegate.getValue(this, $$delegatedProperties[1]);
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.MobileIconState
    public Icon.Resource getNetworkTypeBackground() {
        return (Icon.Resource) this.networkTypeBackground$delegate.getValue(this, $$delegatedProperties[5]);
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.MobileIconState
    public Icon.Resource getNetworkTypeIcon() {
        return (Icon.Resource) this.networkTypeIcon$delegate.getValue(this, $$delegatedProperties[4]);
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.MobileIconState
    public boolean getRoaming() {
        return ((Boolean) this.roaming$delegate.getValue(this, $$delegatedProperties[3])).booleanValue();
    }
}
