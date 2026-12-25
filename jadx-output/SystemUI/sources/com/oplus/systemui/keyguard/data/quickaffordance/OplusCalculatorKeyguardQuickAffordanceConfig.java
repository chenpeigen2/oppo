package com.oplus.systemui.keyguard.data.quickaffordance;

import android.app.ActivityOptions;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.UserHandle;
import android.view.View;
import com.android.systemui.R;
import com.android.systemui.animation.Expandable;
import com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.oplus.systemui.keyboardshortcuts.utils.OplusKeyBoardUtils;
import com.oplus.systemui.keyguard.OplusKeyguardBottomAreaController;
import com.oplus.systemui.qs.tiles.CalculatorTile;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.feature.FlavorTwoFeatureOption;
import com.oplusos.systemui.common.utils.AppInfoUtil;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusCalculatorKeyguardQuickAffordanceConfig extends OplusStartButtonAffordanceConfig {
    private static final String CALCULATOR_ACTION = "oplus.intent.action.CALCULATOR";
    public static final Companion Companion = new Companion();
    private static final String KEY_ZOOM_LAUNCH_FLAG = "android:activity.mZoomLaunchFlags";
    private static final String PKG_CALCULATOR = "com.coloros.calculator";
    private static final String PKG_CALCULATOR_ONEPLUS = "com.oneplus.calculator";
    private static final String PKG_CLASSNAME = "com.android.calculator2.Calculator";
    private static final String TAG = "OplusCalculatorKeyguardQuickAffordanceConfig";
    private final ActivityStarter activityStarter;
    private final String key;
    private final KeyguardStateController keyguard;
    private final Flow lockScreenState;
    private final Lazy oplusKeyguardBottomAreaControllerLazy;
    public final int pickerIconResourceId;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
        public final boolean isIntentAvailable(Context context, Intent intent) {
            return context.getPackageManager().queryIntentActivities(intent, 1).size() > 0;
        }
    }

    public OplusCalculatorKeyguardQuickAffordanceConfig(Context context, KeyguardStateController keyguardStateController, ActivityStarter activityStarter, Lazy lazy) {
        super(context);
        this.keyguard = keyguardStateController;
        this.activityStarter = activityStarter;
        this.oplusKeyguardBottomAreaControllerLazy = lazy;
        this.key = CalculatorTile.TILE_SPEC;
        this.pickerIconResourceId = R.drawable.affordance_calculator_new;
        Flow[] flowArr = {((OplusKeyguardBottomAreaController) lazy.get()).updateQuickAffordanceFlow()};
        OplusCalculatorKeyguardQuickAffordanceConfig$special$$inlined$combine$1 oplusCalculatorKeyguardQuickAffordanceConfig$special$$inlined$combine$1 = new OplusCalculatorKeyguardQuickAffordanceConfig$special$$inlined$combine$1();
        oplusCalculatorKeyguardQuickAffordanceConfig$special$$inlined$combine$1.$flows$inlined = flowArr;
        oplusCalculatorKeyguardQuickAffordanceConfig$special$$inlined$combine$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.lockScreenState = oplusCalculatorKeyguardQuickAffordanceConfig$special$$inlined$combine$1;
    }

    public final String getClassName() {
        return PKG_CLASSNAME;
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

    public final String getPackageName() {
        FlavorTwoFeatureOption.INSTANCE.getClass();
        return FlavorTwoFeatureOption.isFlavorTwoDeviceExp() ? PKG_CALCULATOR_ONEPLUS : "com.coloros.calculator";
    }

    @Override // com.oplus.systemui.keyguard.data.quickaffordance.OplusStartButtonAffordanceConfig, com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig
    public int getPickerIconResourceId() {
        return this.pickerIconResourceId;
    }

    @Override // com.oplus.systemui.keyguard.data.quickaffordance.OplusStartButtonAffordanceConfig, com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig
    public Object getPickerScreenState(Continuation continuation) {
        KgdLogUtil.i(TAG, "isEnabledForPickerStateOption:" + AppInfoUtil.isPackageExist(getContext(), getPackageName()));
        return !AppInfoUtil.isPackageExist(getContext(), getPackageName()) ? KeyguardQuickAffordanceConfig.PickerScreenState.UnavailableOnDevice.INSTANCE : new KeyguardQuickAffordanceConfig.PickerScreenState.Default(null);
    }

    @Override // com.oplus.systemui.keyguard.data.quickaffordance.OplusStartButtonAffordanceConfig, com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig
    public /* bridge */ /* synthetic */ View getPreview(Context context) {
        return super.getPreview(context);
    }

    @Override // com.oplus.systemui.keyguard.data.quickaffordance.OplusStartButtonAffordanceConfig, com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig
    public KeyguardQuickAffordanceConfig.OnTriggeredResult onTriggered(Expandable expandable) {
        Intent intent = new Intent();
        intent.setAction(CALCULATOR_ACTION);
        if (!Companion.isIntentAvailable(getContext(), intent)) {
            intent.setAction(null);
            intent.setComponent(new ComponentName(getContext(), getPackageName()));
        }
        intent.putExtra(OplusKeyBoardUtils.SOURCE, "from_control_center");
        KeyguardStateControllerImpl keyguardStateControllerImpl = (KeyguardStateControllerImpl) this.keyguard;
        if (!keyguardStateControllerImpl.mShowing) {
            intent.putExtra("start_mode", "start_mode_float_window");
            intent.setFlags(268435456);
        } else {
            if (keyguardStateControllerImpl.mSecure) {
                intent.putExtra("comeFrom", "mFromScreen");
                intent.setFlags(880836608);
                KgdLogUtil.i(TAG, "openCalculator  comeFrom  mFromScreen");
                Bundle bundle = ActivityOptions.makeCustomAnimation(getContext(), 0, 0).toBundle();
                if (bundle != null) {
                    bundle.putInt("android:activity.mZoomLaunchFlags", 8);
                }
                if (((KeyguardStateControllerImpl) this.keyguard).mCanDismissLockScreen) {
                    this.activityStarter.startActivity(intent, false);
                } else {
                    getContext().startActivityAsUser(intent, bundle, UserHandle.CURRENT);
                }
                return new KeyguardQuickAffordanceConfig.OnTriggeredResult.Handled(false);
            }
            intent.addFlags(872415232);
            intent.putExtra("comeFrom", "mFromDesktop").getClass();
        }
        this.activityStarter.postStartActivityDismissingKeyguard(intent, 0);
        return new KeyguardQuickAffordanceConfig.OnTriggeredResult.Handled(false);
    }

    @Override // com.oplus.systemui.keyguard.data.quickaffordance.OplusStartButtonAffordanceConfig, com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig
    public String pickerName() {
        return getContext().getString(R.string.state_button_calculator);
    }
}
