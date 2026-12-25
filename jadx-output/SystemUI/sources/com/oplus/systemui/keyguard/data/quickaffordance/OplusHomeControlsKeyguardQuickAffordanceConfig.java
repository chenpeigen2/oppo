package com.oplus.systemui.keyguard.data.quickaffordance;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import com.android.systemui.R;
import com.android.systemui.animation.Expandable;
import com.android.systemui.controls.ControlsServiceInfo;
import com.android.systemui.controls.controller.ControlsController;
import com.android.systemui.controls.controller.StructureInfo;
import com.android.systemui.controls.dagger.ControlsComponent;
import com.android.systemui.controls.management.ControlsListingController;
import com.android.systemui.controls.ui.ControlsActivity;
import com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig;
import com.android.systemui.keyguard.domain.interactor.OplusKeyguardQuickAffordanceInteractorEx;
import com.android.systemui.plugins.BcSmartspaceDataPlugin;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import com.oplus.systemui.keyguard.OplusKeyguardBottomAreaController;
import com.oplus.systemui.keyguard.OplusPreviewInflater;
import dagger.Lazy;
import java.util.List;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusHomeControlsKeyguardQuickAffordanceConfig extends OplusStartButtonAffordanceConfig {
    public static final Companion Companion = new Companion();
    private static final String TAG = "OplusHomeControlsKeyguardQuickAffordanceConfig";
    public final Context appContext;
    private final Lazy component;
    private final String key;
    private final Lazy keyguardStateControllerImpl;
    private final Flow lockScreenState;
    private final Lazy oplusKeyguardBottomAreaControllerLazy;
    private final kotlin.Lazy pickerIconResourceId$delegate;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    public OplusHomeControlsKeyguardQuickAffordanceConfig(Context context, Lazy lazy, Lazy lazy2, Lazy lazy3) {
        super(context);
        this.component = lazy;
        this.oplusKeyguardBottomAreaControllerLazy = lazy2;
        this.keyguardStateControllerImpl = lazy3;
        this.appContext = context.getApplicationContext();
        this.key = BcSmartspaceDataPlugin.UI_SURFACE_HOME_SCREEN;
        this.pickerIconResourceId$delegate = LazyKt__LazyJVMKt.lazy(new OplusHomeControlsKeyguardQuickAffordanceConfig$$ExternalSyntheticLambda0());
        Flow flowUpdateQuickAffordanceFlow = ((OplusKeyguardBottomAreaController) lazy2.get()).updateQuickAffordanceFlow();
        StateFlow canShowWhileLockedSetting = ((ControlsComponent) lazy.get()).getCanShowWhileLockedSetting();
        ControlsListingController controlsListingControllerOrElse = ((ControlsComponent) lazy.get()).getControlsListingController().orElse(null);
        this.lockScreenState = FlowKt.combine(flowUpdateQuickAffordanceFlow, canShowWhileLockedSetting, controlsListingControllerOrElse == null ? FlowKt.flowOf(KeyguardQuickAffordanceConfig.LockScreenState.Hidden.INSTANCE) : FlowConflatedKt.conflatedCallbackFlow(new OplusHomeControlsKeyguardQuickAffordanceConfig$stateInternal$1(controlsListingControllerOrElse, this, null)), new OplusHomeControlsKeyguardQuickAffordanceConfig$lockScreenState$1(this, null));
    }

    @Override // com.oplus.systemui.keyguard.data.quickaffordance.OplusStartButtonAffordanceConfig, com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig
    public String getKey() {
        return this.key;
    }

    @Override // com.oplus.systemui.keyguard.data.quickaffordance.OplusStartButtonAffordanceConfig, com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig
    public Flow getLockScreenState() {
        return this.lockScreenState;
    }

    @Override // com.oplus.systemui.keyguard.data.quickaffordance.OplusStartButtonAffordanceConfig, com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig
    public /* bridge */ /* synthetic */ boolean getOnTriggeredWithKeyguardExit() {
        return super.getOnTriggeredWithKeyguardExit();
    }

    @Override // com.oplus.systemui.keyguard.data.quickaffordance.OplusStartButtonAffordanceConfig, com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig
    public int getPickerIconResourceId() {
        return ((Number) this.pickerIconResourceId$delegate.getValue()).intValue();
    }

    @Override // com.oplus.systemui.keyguard.data.quickaffordance.OplusStartButtonAffordanceConfig, com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig
    public Object getPickerScreenState(Continuation continuation) {
        List<StructureInfo> favorites;
        if (!((ControlsComponent) this.component.get()).featureEnabled) {
            return KeyguardQuickAffordanceConfig.PickerScreenState.UnavailableOnDevice.INSTANCE;
        }
        ControlsListingController controlsListingControllerOrElse = ((ControlsComponent) this.component.get()).getControlsListingController().orElse(null);
        List<ControlsServiceInfo> currentServices = controlsListingControllerOrElse != null ? controlsListingControllerOrElse.getCurrentServices() : null;
        ControlsController controlsControllerOrElse = ((ControlsComponent) this.component.get()).getControlsController().orElse(null);
        boolean z = false;
        if (controlsControllerOrElse != null && (favorites = controlsControllerOrElse.getFavorites()) != null && (!favorites.isEmpty())) {
            z = true;
        }
        List<ControlsServiceInfo> list = currentServices;
        return (list == null || list.isEmpty() || !z) ? new KeyguardQuickAffordanceConfig.PickerScreenState.Disabled(getContext().getString(R.string.home_quick_affordance_unavailable_install_the_app), null, null) : new KeyguardQuickAffordanceConfig.PickerScreenState.Default(null);
    }

    @Override // com.oplus.systemui.keyguard.data.quickaffordance.OplusStartButtonAffordanceConfig, com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig
    public View getPreview(Context context) {
        return OplusPreviewInflater.Companion.getInstance(context).inflatePreview(new Intent(this.appContext, (Class<?>) ControlsActivity.class).addFlags(335544320).putExtra("extra_animate", true));
    }

    @Override // com.oplus.systemui.keyguard.data.quickaffordance.OplusStartButtonAffordanceConfig, com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig
    public KeyguardQuickAffordanceConfig.OnTriggeredResult onTriggered(Expandable expandable) {
        return new KeyguardQuickAffordanceConfig.OnTriggeredResult.StartActivity(new Intent(this.appContext, (Class<?>) ControlsActivity.class).addFlags(335544320).putExtra("extra_animate", true).putExtra(OplusKeyguardQuickAffordanceInteractorEx.INTENT_USE_NATIVE_ANIM_LOGIC, ((KeyguardStateControllerImpl) this.keyguardStateControllerImpl.get()).isUnlocked()), ((Boolean) ((ControlsComponent) this.component.get()).getCanShowWhileLockedSetting().getValue()).booleanValue());
    }

    @Override // com.oplus.systemui.keyguard.data.quickaffordance.OplusStartButtonAffordanceConfig, com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig
    public String pickerName() {
        return getContext().getString(R.string.affordance_settings_homecontrol);
    }
}
