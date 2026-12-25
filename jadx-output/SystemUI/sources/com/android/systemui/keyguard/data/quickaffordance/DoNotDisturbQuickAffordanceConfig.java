package com.android.systemui.keyguard.data.quickaffordance;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.service.notification.ZenModeConfig;
import android.util.Log;
import android.view.View;
import com.android.settingslib.notification.modes.EnableDndDialogFactory;
import com.android.settingslib.notification.modes.EnableDndDialogMetricsLogger;
import com.android.settingslib.notification.modes.ZenMode;
import com.android.systemui.R;
import com.android.systemui.animation.Expandable;
import com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.statusbar.policy.domain.interactor.ZenModeInteractor;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class DoNotDisturbQuickAffordanceConfig implements KeyguardQuickAffordanceConfig {
    public static final Companion Companion = new Companion();
    public static final String TAG = "DoNotDisturbQuickAffordanceConfig";
    private final CoroutineScope backgroundScope;
    private final Context context;
    private final Lazy dialogFactory$delegate;
    private final ZenModeInteractor interactor;
    private final Lazy isAvailable$delegate;
    private final String key;
    private final Flow lockScreenState;
    public final int pickerIconResourceId;
    private final Uri testConditionId;
    private final UserTracker userTracker;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* renamed from: $r8$lambda$cJ_-sLSj77Ofkq_-zpfYWIX_K_Y, reason: not valid java name */
    public static EnableDndDialogFactory m5954$r8$lambda$cJ_sLSj77Ofkq_zpfYWIX_K_Y(EnableDndDialogFactory enableDndDialogFactory, DoNotDisturbQuickAffordanceConfig doNotDisturbQuickAffordanceConfig) {
        if (enableDndDialogFactory != null) {
            return enableDndDialogFactory;
        }
        Context context = doNotDisturbQuickAffordanceConfig.context;
        return new EnableDndDialogFactory(context, R.style.Theme_SystemUI_Dialog, true, new EnableDndDialogMetricsLogger(context));
    }

    public DoNotDisturbQuickAffordanceConfig(Context context, ZenModeInteractor zenModeInteractor, UserTracker userTracker, CoroutineScope coroutineScope, Uri uri, EnableDndDialogFactory enableDndDialogFactory) {
        this.context = context;
        this.interactor = zenModeInteractor;
        this.userTracker = userTracker;
        this.backgroundScope = coroutineScope;
        this.testConditionId = uri;
        DoNotDisturbQuickAffordanceConfig$$ExternalSyntheticLambda0 doNotDisturbQuickAffordanceConfig$$ExternalSyntheticLambda0 = new DoNotDisturbQuickAffordanceConfig$$ExternalSyntheticLambda0();
        doNotDisturbQuickAffordanceConfig$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        Lazy lazy = LazyKt__LazyJVMKt.lazy(doNotDisturbQuickAffordanceConfig$$ExternalSyntheticLambda0);
        this.isAvailable$delegate = lazy;
        DoNotDisturbQuickAffordanceConfig$$ExternalSyntheticLambda1 doNotDisturbQuickAffordanceConfig$$ExternalSyntheticLambda1 = new DoNotDisturbQuickAffordanceConfig$$ExternalSyntheticLambda1();
        doNotDisturbQuickAffordanceConfig$$ExternalSyntheticLambda1.f$0 = enableDndDialogFactory;
        doNotDisturbQuickAffordanceConfig$$ExternalSyntheticLambda1.f$1 = this;
        VarHandle.storeStoreFence();
        this.dialogFactory$delegate = LazyKt__LazyJVMKt.lazy(doNotDisturbQuickAffordanceConfig$$ExternalSyntheticLambda1);
        this.key = "do_not_disturb";
        this.pickerIconResourceId = R.drawable.ic_do_not_disturb;
        this.lockScreenState = FlowKt.combine((StateFlow) lazy.getValue(), zenModeInteractor.m6863getDndMode(), new DoNotDisturbQuickAffordanceConfig$lockScreenState$1(3, null));
    }

    private final Uri getConditionUri() {
        Uri uri = this.testConditionId;
        return uri == null ? ZenModeConfig.toTimeCondition(this.context, 0, this.userTracker.getUserId(), true).id : uri;
    }

    private final EnableDndDialogFactory getDialogFactory() {
        return (EnableDndDialogFactory) this.dialogFactory$delegate.getValue();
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
        return this.pickerIconResourceId;
    }

    @Override // com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig
    public Object getPickerScreenState(Continuation continuation) {
        return ((Boolean) ((StateFlow) this.isAvailable$delegate.getValue()).getValue()).booleanValue() ? new KeyguardQuickAffordanceConfig.PickerScreenState.Default(new Intent("android.settings.ZEN_MODE_SETTINGS")) : KeyguardQuickAffordanceConfig.PickerScreenState.UnavailableOnDevice.INSTANCE;
    }

    @Override // com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig
    public /* bridge */ /* synthetic */ View getPreview(Context context) {
        return super.getPreview(context);
    }

    @Override // com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig
    public KeyguardQuickAffordanceConfig.OnTriggeredResult onTriggered(Expandable expandable) {
        if (!((Boolean) ((StateFlow) this.isAvailable$delegate.getValue()).getValue()).booleanValue()) {
            return new KeyguardQuickAffordanceConfig.OnTriggeredResult.Handled(false);
        }
        ZenMode zenMode = (ZenMode) this.interactor.m6863getDndMode().getValue();
        if (zenMode == null) {
            Log.wtf(TAG, "Triggered DND but it's null!?");
            return new KeyguardQuickAffordanceConfig.OnTriggeredResult.Handled(false);
        }
        boolean zIsActive = zenMode.isActive();
        ZenModeInteractor zenModeInteractor = this.interactor;
        if (zIsActive) {
            zenModeInteractor.deactivateMode(zenMode);
            return new KeyguardQuickAffordanceConfig.OnTriggeredResult.Handled(false);
        }
        if (zenModeInteractor.shouldAskForZenDuration(zenMode)) {
            return new KeyguardQuickAffordanceConfig.OnTriggeredResult.ShowDialog(getDialogFactory().createDialog(), expandable);
        }
        this.interactor.activateMode(zenMode);
        return new KeyguardQuickAffordanceConfig.OnTriggeredResult.Handled(false);
    }

    @Override // com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig
    public String pickerName() {
        return this.context.getString(R.string.quick_settings_dnd_label);
    }

    public DoNotDisturbQuickAffordanceConfig(Context context, ZenModeInteractor zenModeInteractor, UserTracker userTracker, CoroutineScope coroutineScope) {
        this(context, zenModeInteractor, userTracker, coroutineScope, null, null);
    }
}
