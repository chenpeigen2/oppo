package com.oplus.systemui.keyguard.data.quickaffordance;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.media.AudioManager;
import android.view.View;
import com.android.systemui.R;
import com.android.systemui.animation.Expandable;
import com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.statusbar.phone.StatusBarKeyguardViewManager;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import com.oplus.content.OplusIntent;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.utils.FpQLHelper;
import com.oplus.systemui.keyguard.OplusKeyguardBottomAreaController;
import com.oplus.systemui.keyguard.data.quickaffordance.utils.AffordanceUtils;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.feature.FlavorTwoFeatureOption;
import com.oplusos.systemui.common.utils.AppInfoUtil;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusSoundRecorderQuickAffordanceConfig extends OplusLinkAffordanceConfig {
    public static final Companion Companion = new Companion();
    private static final String PKG_CLASSNAME = "com.soundrecorder.record.RecorderActivity";
    private static final String PKG_SOUND_RECORDER = "com.coloros.soundrecorder";
    private static final String PKG_SOUND_RECORDER_ONEPLUS = "com.oneplus.soundrecorder";
    private static final String SOUND_RECORDER_ACTION = "com.oplus.soundrecorder.LOCK_SCREEN";
    private static final String TAG = "OplusSoundRecorderQuickAffordanceConfig";
    private final Lazy activityStarter;
    private final AudioManager audioManager;
    private final ActivityStarter.Callback launchCallback;
    private final Flow lockScreenState;
    public final boolean onTriggeredWithKeyguardExit;
    private final Lazy oplusKeyguardBottomAreaControllerLazy;
    private final StatusBarKeyguardViewManager statusBarKeyguardViewManager;
    private final UserTracker userTracker;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    public OplusSoundRecorderQuickAffordanceConfig(Context context, Lazy lazy, UserTracker userTracker, Lazy lazy2, StatusBarKeyguardViewManager statusBarKeyguardViewManager, AudioManager audioManager) {
        super(context);
        this.activityStarter = lazy;
        this.userTracker = userTracker;
        this.oplusKeyguardBottomAreaControllerLazy = lazy2;
        this.statusBarKeyguardViewManager = statusBarKeyguardViewManager;
        this.audioManager = audioManager;
        this.lockScreenState = FlowKt.combine(childrenModeFlow(), FlowConflatedKt.conflatedCallbackFlow(new OplusSoundRecorderQuickAffordanceConfig$recordState$1(this, null)), ((OplusKeyguardBottomAreaController) lazy2.get()).updateQuickAffordanceFlow(), new OplusSoundRecorderQuickAffordanceConfig$lockScreenState$1(this, null));
        this.onTriggeredWithKeyguardExit = true;
        OplusSoundRecorderQuickAffordanceConfig$launchCallback$1 oplusSoundRecorderQuickAffordanceConfig$launchCallback$1 = new OplusSoundRecorderQuickAffordanceConfig$launchCallback$1();
        oplusSoundRecorderQuickAffordanceConfig$launchCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.launchCallback = oplusSoundRecorderQuickAffordanceConfig$launchCallback$1;
    }

    @Override // com.oplus.systemui.keyguard.data.quickaffordance.OplusLinkAffordanceConfig
    public String getClassName() {
        return PKG_CLASSNAME;
    }

    @Override // com.oplus.systemui.keyguard.data.quickaffordance.OplusLinkAffordanceConfig
    public ComponentName getComponentName() {
        return new ComponentName(getPackageName(), PKG_CLASSNAME);
    }

    @Override // com.oplus.systemui.keyguard.data.quickaffordance.OplusLinkAffordanceConfig
    public Intent getHandleStartIntent() {
        Intent intent = new Intent();
        intent.setAction(SOUND_RECORDER_ACTION);
        intent.setPackage(getPackageName());
        intent.addFlags(335544320);
        OplusIntent.setOplusFlags(intent, 2048);
        return intent;
    }

    @Override // com.oplus.systemui.keyguard.data.quickaffordance.OplusLinkAffordanceConfig
    public Drawable getIcon() {
        return FpQLHelper.Companion.getInstance(getContext()).getAppIcon(getPackageName());
    }

    @Override // com.oplus.systemui.keyguard.data.quickaffordance.OplusLinkAffordanceConfig, com.oplus.systemui.keyguard.data.quickaffordance.OplusStartButtonAffordanceConfig, com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig
    public String getKey() {
        return "voice_record";
    }

    @Override // com.oplus.systemui.keyguard.data.quickaffordance.OplusLinkAffordanceConfig, com.oplus.systemui.keyguard.data.quickaffordance.OplusStartButtonAffordanceConfig, com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig
    public Flow getLockScreenState() {
        return this.lockScreenState;
    }

    @Override // com.oplus.systemui.keyguard.data.quickaffordance.OplusLinkAffordanceConfig, com.oplus.systemui.keyguard.data.quickaffordance.OplusStartButtonAffordanceConfig, com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig
    public boolean getOnTriggeredWithKeyguardExit() {
        return this.onTriggeredWithKeyguardExit;
    }

    @Override // com.oplus.systemui.keyguard.data.quickaffordance.OplusLinkAffordanceConfig
    public String getPackageName() {
        FlavorTwoFeatureOption.INSTANCE.getClass();
        return FlavorTwoFeatureOption.isFlavorTwoDeviceExp() ? PKG_SOUND_RECORDER_ONEPLUS : PKG_SOUND_RECORDER;
    }

    @Override // com.oplus.systemui.keyguard.data.quickaffordance.OplusLinkAffordanceConfig, com.oplus.systemui.keyguard.data.quickaffordance.OplusStartButtonAffordanceConfig, com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig
    public int getPickerIconResourceId() {
        return R.drawable.affordance_sound_recorder_new;
    }

    @Override // com.oplus.systemui.keyguard.data.quickaffordance.OplusLinkAffordanceConfig, com.oplus.systemui.keyguard.data.quickaffordance.OplusStartButtonAffordanceConfig, com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig
    public Object getPickerScreenState(Continuation continuation) {
        return !isEnabledForPickerStateOption$10() ? KeyguardQuickAffordanceConfig.PickerScreenState.UnavailableOnDevice.INSTANCE : new KeyguardQuickAffordanceConfig.PickerScreenState.Default(null);
    }

    @Override // com.oplus.systemui.keyguard.data.quickaffordance.OplusLinkAffordanceConfig, com.oplus.systemui.keyguard.data.quickaffordance.OplusStartButtonAffordanceConfig, com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig
    public /* bridge */ /* synthetic */ View getPreview(Context context) {
        return super.getPreview(context);
    }

    @Override // com.oplus.systemui.keyguard.data.quickaffordance.OplusLinkAffordanceConfig
    public String getTitle() {
        return pickerName();
    }

    public final boolean isEnabledForPickerStateOption$10() {
        Intent intent = new Intent();
        intent.setAction(SOUND_RECORDER_ACTION);
        KgdLogUtil.i(TAG, "isEnabledForPickerStateOption:" + AppInfoUtil.isPackageExist(getContext(), getPackageName()));
        return isAvailable() && AffordanceUtils.isIntentAvailable(getContext(), intent);
    }

    @Override // com.oplus.systemui.keyguard.data.quickaffordance.OplusLinkAffordanceConfig, com.oplus.systemui.keyguard.data.quickaffordance.OplusStartButtonAffordanceConfig, com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig
    public KeyguardQuickAffordanceConfig.OnTriggeredResult onTriggered(Expandable expandable) {
        onTriggeredWithKeyguardExist();
        AffordanceUtils.startActivityDirectly(getContext(), getHandleStartIntent(), this.userTracker.getUserId(), true, getKey());
        return new KeyguardQuickAffordanceConfig.OnTriggeredResult.Handled(false);
    }

    @Override // com.oplus.systemui.keyguard.data.quickaffordance.OplusLinkAffordanceConfig, com.oplus.systemui.keyguard.data.quickaffordance.OplusStartButtonAffordanceConfig, com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig
    public String pickerName() {
        return AffordanceUtils.getApplicationLabel(getContext(), getPackageName(), this.userTracker.getUserId()).toString();
    }
}
