package com.android.systemui.keyguard.data.quickaffordance;

import android.content.Context;
import android.view.View;
import com.android.systemui.R;
import com.android.systemui.animation.Expandable;
import com.android.systemui.common.shared.model.ContentDescription;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig;
import com.android.systemui.keyguard.shared.quickaffordance.ActivationState;
import com.android.systemui.statusbar.policy.FlashlightController;
import com.android.systemui.statusbar.policy.FlashlightControllerImpl;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class FlashlightQuickAffordanceConfig implements KeyguardQuickAffordanceConfig {
    public static final Companion Companion = new Companion();
    private static final String TAG = "FlashlightQuickAffordanceConfig";
    private final Context context;
    private final FlashlightController flashlightController;
    private final Flow lockScreenState = FlowConflatedKt.conflatedCallbackFlow(new FlashlightQuickAffordanceConfig$lockScreenState$1(this, null));

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class FlashlightState {

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class OffAvailable extends FlashlightState {
            public static final OffAvailable INSTANCE = new OffAvailable();

            @Override // com.android.systemui.keyguard.data.quickaffordance.FlashlightQuickAffordanceConfig.FlashlightState
            public KeyguardQuickAffordanceConfig.LockScreenState toLockScreenState() {
                return new KeyguardQuickAffordanceConfig.LockScreenState.Visible(new Icon.Resource(R.drawable.qs_flashlight_icon_off, new ContentDescription.Resource(R.string.quick_settings_flashlight_label)), ActivationState.Inactive.INSTANCE);
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class On extends FlashlightState {
            public static final On INSTANCE = new On();

            @Override // com.android.systemui.keyguard.data.quickaffordance.FlashlightQuickAffordanceConfig.FlashlightState
            public KeyguardQuickAffordanceConfig.LockScreenState toLockScreenState() {
                return new KeyguardQuickAffordanceConfig.LockScreenState.Visible(new Icon.Resource(R.drawable.qs_flashlight_icon_on, new ContentDescription.Resource(R.string.quick_settings_flashlight_label)), ActivationState.Active.INSTANCE);
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Unavailable extends FlashlightState {
            public static final Unavailable INSTANCE = new Unavailable();

            @Override // com.android.systemui.keyguard.data.quickaffordance.FlashlightQuickAffordanceConfig.FlashlightState
            public KeyguardQuickAffordanceConfig.LockScreenState toLockScreenState() {
                return KeyguardQuickAffordanceConfig.LockScreenState.Hidden.INSTANCE;
            }
        }

        public abstract KeyguardQuickAffordanceConfig.LockScreenState toLockScreenState();
    }

    public FlashlightQuickAffordanceConfig(Context context, FlashlightController flashlightController) {
        this.context = context;
        this.flashlightController = flashlightController;
    }

    @Override // com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig
    public String getKey() {
        return "flashlight";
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
        return R.drawable.ic_flashlight_off;
    }

    @Override // com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig
    public Object getPickerScreenState(Continuation continuation) {
        return ((FlashlightControllerImpl) this.flashlightController).isAvailable() ? new KeyguardQuickAffordanceConfig.PickerScreenState.Default(null) : KeyguardQuickAffordanceConfig.PickerScreenState.UnavailableOnDevice.INSTANCE;
    }

    @Override // com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig
    public /* bridge */ /* synthetic */ View getPreview(Context context) {
        return super.getPreview(context);
    }

    @Override // com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig
    public KeyguardQuickAffordanceConfig.OnTriggeredResult onTriggered(Expandable expandable) {
        FlashlightController flashlightController = this.flashlightController;
        flashlightController.setFlashlight(((FlashlightControllerImpl) flashlightController).isAvailable() && !((FlashlightControllerImpl) this.flashlightController).isEnabled());
        return new KeyguardQuickAffordanceConfig.OnTriggeredResult.Handled(false);
    }

    @Override // com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig
    public String pickerName() {
        return this.context.getString(R.string.quick_settings_flashlight_label);
    }
}
