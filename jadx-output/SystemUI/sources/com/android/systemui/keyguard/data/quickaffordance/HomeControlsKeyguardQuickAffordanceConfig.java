package com.android.systemui.keyguard.data.quickaffordance;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.view.View;
import com.android.systemui.R;
import com.android.systemui.animation.Expandable;
import com.android.systemui.common.shared.model.ContentDescription;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.controls.ControlsServiceInfo;
import com.android.systemui.controls.controller.ControlsController;
import com.android.systemui.controls.controller.StructureInfo;
import com.android.systemui.controls.dagger.ControlsComponent;
import com.android.systemui.controls.management.ControlsListingController;
import com.android.systemui.controls.ui.ControlsActivity;
import com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig;
import com.android.systemui.plugins.BcSmartspaceDataPlugin;
import java.lang.invoke.VarHandle;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class HomeControlsKeyguardQuickAffordanceConfig implements KeyguardQuickAffordanceConfig {
    public static final Companion Companion = new Companion();
    private static final String TAG = "HomeControlsKeyguardQuickAffordanceConfig";
    public final Context appContext;
    private final ControlsComponent component;
    private final Context context;
    private final String key = BcSmartspaceDataPlugin.UI_SURFACE_HOME_SCREEN;
    private final Flow lockScreenState;
    private final Lazy pickerIconResourceId$delegate;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public HomeControlsKeyguardQuickAffordanceConfig(Context context, ControlsComponent controlsComponent) {
        this.context = context;
        this.component = controlsComponent;
        this.appContext = context.getApplicationContext();
        HomeControlsKeyguardQuickAffordanceConfig$$ExternalSyntheticLambda0 homeControlsKeyguardQuickAffordanceConfig$$ExternalSyntheticLambda0 = new HomeControlsKeyguardQuickAffordanceConfig$$ExternalSyntheticLambda0();
        homeControlsKeyguardQuickAffordanceConfig$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.pickerIconResourceId$delegate = LazyKt__LazyJVMKt.lazy(homeControlsKeyguardQuickAffordanceConfig$$ExternalSyntheticLambda0);
        this.lockScreenState = FlowKt.transformLatest(controlsComponent.getCanShowWhileLockedSetting(), new HomeControlsKeyguardQuickAffordanceConfig$special$$inlined$flatMapLatest$1(null, this));
    }

    public static final KeyguardQuickAffordanceConfig.LockScreenState access$state(HomeControlsKeyguardQuickAffordanceConfig homeControlsKeyguardQuickAffordanceConfig, boolean z, boolean z2, boolean z3, boolean z4, ControlsComponent.Visibility visibility, Integer num) {
        homeControlsKeyguardQuickAffordanceConfig.getClass();
        return (z && (z2 || z3) && z4 && visibility == ControlsComponent.Visibility.AVAILABLE) ? new KeyguardQuickAffordanceConfig.LockScreenState.Visible(new Icon.Resource(num.intValue(), new ContentDescription.Resource(homeControlsKeyguardQuickAffordanceConfig.component.getTileTitleId()))) : KeyguardQuickAffordanceConfig.LockScreenState.Hidden.INSTANCE;
    }

    public static KeyguardQuickAffordanceConfig.PickerScreenState.Disabled disabledPickerState(String str, String str2, Intent intent) {
        if (intent == null || str2 != null) {
            return new KeyguardQuickAffordanceConfig.PickerScreenState.Disabled(str, str2, intent);
        }
        Path$$ExternalSyntheticBUOutline0.m$1("Check failed.");
        return null;
    }

    @Override // com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig
    public String getKey() {
        return this.key;
    }

    @Override // com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig
    public Flow getLockScreenState() {
        return this.lockScreenState;
    }

    @Override // com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig
    public /* bridge */ /* synthetic */ boolean getOnTriggeredWithKeyguardExit() {
        return super.getOnTriggeredWithKeyguardExit();
    }

    @Override // com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig
    public int getPickerIconResourceId() {
        return ((Number) this.pickerIconResourceId$delegate.getValue()).intValue();
    }

    @Override // com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig
    public Object getPickerScreenState(Continuation continuation) {
        List<StructureInfo> favorites;
        ControlsComponent controlsComponent = this.component;
        if (!controlsComponent.featureEnabled) {
            return KeyguardQuickAffordanceConfig.PickerScreenState.UnavailableOnDevice.INSTANCE;
        }
        ControlsListingController controlsListingControllerOrElse = controlsComponent.getControlsListingController().orElse(null);
        List<ControlsServiceInfo> currentServices = controlsListingControllerOrElse != null ? controlsListingControllerOrElse.getCurrentServices() : null;
        ControlsController controlsControllerOrElse = this.component.getControlsController().orElse(null);
        boolean z = false;
        boolean z2 = (controlsControllerOrElse == null || (favorites = controlsControllerOrElse.getFavorites()) == null || !(favorites.isEmpty() ^ true)) ? false : true;
        if (currentServices != null) {
            List<ControlsServiceInfo> list = currentServices;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator<T> it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    if (((ControlsServiceInfo) it.next()).getPanelActivity() != null) {
                        z = true;
                        break;
                    }
                }
            }
        }
        String packageName = this.component.getPackageName();
        List<ControlsServiceInfo> list2 = currentServices;
        if ((list2 == null || list2.isEmpty()) && packageName != null && packageName.length() != 0) {
            return disabledPickerState(this.context.getString(R.string.home_quick_affordance_unavailable_install_the_app), this.context.getString(R.string.install_app), KeyguardQuickAffordanceConfig.Companion.appStoreIntent(this.context, packageName));
        }
        if ((list2 == null || list2.isEmpty()) && (packageName == null || packageName.length() == 0)) {
            return disabledPickerState(this.context.getString(R.string.home_quick_affordance_unavailable_install_the_app), null, null);
        }
        if (z2 || z) {
            return new KeyguardQuickAffordanceConfig.PickerScreenState.Default(null);
        }
        Class<?> clsResolveActivity = this.component.getControlsUiController().get().resolveActivity();
        String string = this.context.getString(R.string.home_quick_affordance_unavailable_configure_the_app);
        String string2 = this.context.getString(R.string.controls_open_app);
        Intent intent = new Intent();
        intent.setComponent(new ComponentName(this.context, clsResolveActivity));
        intent.putExtra("extra_animate", true);
        return disabledPickerState(string, string2, intent);
    }

    @Override // com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig
    public /* bridge */ /* synthetic */ View getPreview(Context context) {
        return super.getPreview(context);
    }

    @Override // com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig
    public KeyguardQuickAffordanceConfig.OnTriggeredResult onTriggered(Expandable expandable) {
        return new KeyguardQuickAffordanceConfig.OnTriggeredResult.StartActivity(new Intent(this.appContext, (Class<?>) ControlsActivity.class).addFlags(335544320).putExtra("extra_animate", true), ((Boolean) this.component.getCanShowWhileLockedSetting().getValue()).booleanValue());
    }

    @Override // com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig
    public String pickerName() {
        return this.context.getString(this.component.getTileTitleId());
    }
}
