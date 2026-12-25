package com.oplus.systemui.keyguard.data.quickaffordance;

import android.content.Context;
import android.os.UserHandle;
import android.view.View;
import com.android.systemui.R;
import com.android.systemui.animation.Expandable;
import com.android.systemui.common.shared.model.ContentDescription;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig;
import com.android.systemui.keyguard.shared.quickaffordance.ActivationState;
import com.android.systemui.shared.customization.data.content.CustomizationProviderContract;
import com.android.systemui.statusbar.policy.FlashlightController;
import com.android.systemui.statusbar.policy.FlashlightControllerImpl;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import com.oplusos.systemui.common.util.ScrimUtil;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusFlashlightQuickAffordanceConfig extends OplusStartButtonAffordanceConfig {
    public static final Companion Companion = new Companion();
    private static final String TAG = "FlashlightQuickAffordanceConfig";
    public FlashlightController.FlashlightListener callback;
    private final Lazy flashlightController;
    private final Flow lockScreenState;
    public final boolean onTriggeredWithKeyguardExit;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyguard.data.quickaffordance.OplusFlashlightQuickAffordanceConfig$1, reason: invalid class name */
    /* loaded from: classes8.dex */
    public final class AnonymousClass1 implements FlashlightController.FlashlightListener {
        public /* synthetic */ Context $context;

        @Override // com.android.systemui.statusbar.policy.FlashlightController.FlashlightListener
        public final void onFlashlightAvailabilityChanged(boolean z) {
            this.$context.getContentResolver().notifyChange(CustomizationProviderContract.LockScreenQuickAffordances.SelectionTable.INSTANCE.getURI(), null);
        }

        @Override // com.android.systemui.statusbar.policy.FlashlightController.FlashlightListener
        public final void onFlashlightChanged(boolean z) {
        }

        @Override // com.android.systemui.statusbar.policy.FlashlightController.FlashlightListener
        public final void onFlashlightError() {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public abstract class FlashlightState {

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* loaded from: classes2.dex */
        public final class OffAvailable extends FlashlightState {
            public static final OffAvailable INSTANCE = new OffAvailable();

            @Override // com.oplus.systemui.keyguard.data.quickaffordance.OplusFlashlightQuickAffordanceConfig.FlashlightState
            public KeyguardQuickAffordanceConfig.LockScreenState toLockScreenState() {
                return new KeyguardQuickAffordanceConfig.LockScreenState.Visible(new Icon.Resource(R.drawable.affordance_flashlight_new, new ContentDescription.Resource(R.string.quick_settings_flashlight_label)), ActivationState.Inactive.INSTANCE);
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* loaded from: classes2.dex */
        public final class On extends FlashlightState {
            public static final On INSTANCE = new On();

            @Override // com.oplus.systemui.keyguard.data.quickaffordance.OplusFlashlightQuickAffordanceConfig.FlashlightState
            public KeyguardQuickAffordanceConfig.LockScreenState toLockScreenState() {
                return new KeyguardQuickAffordanceConfig.LockScreenState.Visible(ScrimUtil.getAnimLevel() <= 2 ? new Icon.Resource(R.drawable.affordance_flashlight_on_new, new ContentDescription.Resource(R.string.quick_settings_flashlight_label)) : new Icon.Resource(R.drawable.affordance_flashlight_on_new_low, new ContentDescription.Resource(R.string.quick_settings_flashlight_label)), ActivationState.Active.INSTANCE);
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* loaded from: classes2.dex */
        public final class Unavailable extends FlashlightState {
            public static final Unavailable INSTANCE = new Unavailable();

            @Override // com.oplus.systemui.keyguard.data.quickaffordance.OplusFlashlightQuickAffordanceConfig.FlashlightState
            public KeyguardQuickAffordanceConfig.LockScreenState toLockScreenState() {
                return KeyguardQuickAffordanceConfig.LockScreenState.Hidden.INSTANCE;
            }
        }

        public abstract KeyguardQuickAffordanceConfig.LockScreenState toLockScreenState();
    }

    public OplusFlashlightQuickAffordanceConfig(Context context, Lazy lazy, UserHandle userHandle) {
        super(context);
        this.flashlightController = lazy;
        if (!userHandle.isSystem()) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.$context = context;
            VarHandle.storeStoreFence();
            this.callback = anonymousClass1;
            FlashlightController flashlightController = (FlashlightController) lazy.get();
            FlashlightController.FlashlightListener flashlightListener = this.callback;
            ((FlashlightControllerImpl) flashlightController).addCallback(flashlightListener == null ? null : flashlightListener);
        }
        this.lockScreenState = FlowConflatedKt.conflatedCallbackFlow(new OplusFlashlightQuickAffordanceConfig$lockScreenState$1(this, null));
        this.onTriggeredWithKeyguardExit = true;
    }

    @Override // com.oplus.systemui.keyguard.data.quickaffordance.OplusStartButtonAffordanceConfig, com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig
    public String getKey() {
        return "flashlight";
    }

    @Override // com.oplus.systemui.keyguard.data.quickaffordance.OplusStartButtonAffordanceConfig, com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig
    public Flow getLockScreenState() {
        return this.lockScreenState;
    }

    @Override // com.oplus.systemui.keyguard.data.quickaffordance.OplusStartButtonAffordanceConfig, com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig
    public boolean getOnTriggeredWithKeyguardExit() {
        return this.onTriggeredWithKeyguardExit;
    }

    @Override // com.oplus.systemui.keyguard.data.quickaffordance.OplusStartButtonAffordanceConfig, com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig
    public int getPickerIconResourceId() {
        return R.drawable.affordance_flashlight_new;
    }

    @Override // com.oplus.systemui.keyguard.data.quickaffordance.OplusStartButtonAffordanceConfig, com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig
    public Object getPickerScreenState(Continuation continuation) {
        return ((FlashlightControllerImpl) ((FlashlightController) this.flashlightController.get())).isAvailable() ? new KeyguardQuickAffordanceConfig.PickerScreenState.Default(null) : KeyguardQuickAffordanceConfig.PickerScreenState.UnavailableOnDevice.INSTANCE;
    }

    @Override // com.oplus.systemui.keyguard.data.quickaffordance.OplusStartButtonAffordanceConfig, com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig
    public /* bridge */ /* synthetic */ View getPreview(Context context) {
        return super.getPreview(context);
    }

    @Override // com.oplus.systemui.keyguard.data.quickaffordance.OplusStartButtonAffordanceConfig, com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig
    public KeyguardQuickAffordanceConfig.OnTriggeredResult onTriggered(Expandable expandable) {
        onTriggeredWithKeyguardExist();
        ((FlashlightController) this.flashlightController.get()).setFlashlightWithUsageTrack(((FlashlightControllerImpl) ((FlashlightController) this.flashlightController.get())).isAvailable() && !((FlashlightControllerImpl) ((FlashlightController) this.flashlightController.get())).isEnabled());
        return new KeyguardQuickAffordanceConfig.OnTriggeredResult.Handled(false);
    }

    @Override // com.oplus.systemui.keyguard.data.quickaffordance.OplusStartButtonAffordanceConfig, com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig
    public String pickerName() {
        return getContext().getString(R.string.quick_settings_flashlight_label);
    }
}
