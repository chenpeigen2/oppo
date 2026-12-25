package com.oplus.systemui.keyguard.helper;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.util.Log;
import android.util.MathUtils;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import com.android.keyguard.base.OplusKeyguardCtrl$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.android.systemui.keyguard.helper.ColorChangeCallback;
import com.oplus.keyguard.KeyguardVFXController$$ExternalSyntheticOutline0;
import com.oplus.keyguard.utils.KeyguardUtils;
import com.oplus.systemui.biometrics.OplusBiometricAuthController;
import com.oplus.systemui.biometrics.finger.FingerSwitchHelper;
import com.oplus.systemui.keyguard.KeyguardAffordanceHelper;
import com.oplus.systemui.keyguard.OplusKeyguardBottomAreaController;
import com.oplus.systemui.keyguard.clockstyle.OplusKeyguardStyleBaseUIControllerImpl;
import com.oplus.systemui.keyguard.wallpaper.OplusWallpaperColorManager;
import com.oplus.systemui.keyguard.wallpaper.OplusWallpaperColorManagerCallback;
import com.oplus.systemui.notification.lockscreen.ILockScreenExtStateController;
import com.oplus.systemui.notification.lockscreen.statemanager.LockScreenNotificationExtStateManager;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.feature.KeyguardFeatureOption;
import com.oplusos.systemui.common.util.LogUtil;
import dagger.Lazy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class OplusKeyguardBottomAreaColorHelper implements OplusWallpaperColorManagerCallback {
    public static final Companion Companion = new Companion();
    private static final String TAG = "OplusKeyguardBottomAreaColorHelper";
    private final Lazy bottomAreaController;
    private final Context context;
    public boolean isColorChangeRegister;
    public volatile boolean isLightScene;
    private final Lazy lockScreenNotificationExtStateManager;
    private Job notificationExtStateEventJob;
    private final Lazy oplusBiometricAuthController;
    private final Lazy oplusKeyguardStyleBaseUIController;
    public int currChangeColor = -1;
    private final List<ColorChangeCallback> callBacks = new ArrayList();
    private final CoroutineScope extStateEventScope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob(null).plus(Dispatchers.getMain().getImmediate()));

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    public OplusKeyguardBottomAreaColorHelper(Context context, Lazy lazy, Lazy lazy2, Lazy lazy3, Lazy lazy4) {
        this.context = context;
        this.bottomAreaController = lazy;
        this.oplusKeyguardStyleBaseUIController = lazy2;
        this.oplusBiometricAuthController = lazy3;
        this.lockScreenNotificationExtStateManager = lazy4;
    }

    public static final void access$handleExtStateEvent(OplusKeyguardBottomAreaColorHelper oplusKeyguardBottomAreaColorHelper, ILockScreenExtStateController.ExtStateEvent extStateEvent) {
        if (((OplusKeyguardStyleBaseUIControllerImpl) oplusKeyguardBottomAreaColorHelper.oplusKeyguardStyleBaseUIController.get()).mDebugAffordanceLog) {
            OplusKeyguardCtrl$$ExternalSyntheticOutline0.m(extStateEvent.getReason(), TAG, FloatList$$ExternalSyntheticOutline0.m("handleExtStateEvent: oldState=", extStateEvent.getOldState(), extStateEvent.getNewState(), ", newState=", ", reason="));
        }
        int newState = extStateEvent.getNewState();
        if (newState != 0 && newState != 1) {
            if (newState != 2) {
                return;
            }
            Iterator<T> it = oplusKeyguardBottomAreaColorHelper.callBacks.iterator();
            while (it.hasNext()) {
                ((ColorChangeCallback) it.next()).onColorChanged(-1, false);
            }
            return;
        }
        if (extStateEvent.getOldState() == 2) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Log.d("SystemUi--Keyguard", KeyguardVFXController$$ExternalSyntheticOutline0.m("handleExtStateEvent isLight: ", oplusKeyguardBottomAreaColorHelper.currChangeColor, " currChangeColor: ", "OplusKeyguardBottomAreaColorHelper-->", oplusKeyguardBottomAreaColorHelper.isLightScene));
            }
            Iterator<T> it2 = oplusKeyguardBottomAreaColorHelper.callBacks.iterator();
            while (it2.hasNext()) {
                ((ColorChangeCallback) it2.next()).onColorChanged(oplusKeyguardBottomAreaColorHelper.currChangeColor, oplusKeyguardBottomAreaColorHelper.isLightScene);
            }
        }
    }

    public static float getAlphaAffectedByQS(float f, float f2, boolean z) {
        if (z) {
            if (f > 0.0f) {
                return 1.0f;
            }
        } else if (f > 0.0f) {
            float fSaturate = MathUtils.saturate(f / 0.5f);
            if (!Float.isNaN(fSaturate)) {
                return (1.0f - fSaturate) * f2;
            }
            KgdLogUtil.w(TAG, "qsExpansions is nan!");
            return 1.0f;
        }
        return f2;
    }

    private final Rect getBottomAreaRect() {
        int affordancePaddingBottom;
        Resources resources = this.context.getResources();
        int i = resources.getDisplayMetrics().widthPixels;
        int i2 = resources.getDisplayMetrics().heightPixels;
        KeyguardFeatureOption.INSTANCE.getClass();
        if (KeyguardFeatureOption.isSupportUdfps() && FingerSwitchHelper.Companion.getInstance(this.context).isFingerprintUnlockEnable() && ((OplusBiometricAuthController) this.oplusBiometricAuthController.get()).getUdfpsIconBottomPaddingStatic() <= getHighFingerprintThreshold()) {
            affordancePaddingBottom = (int) (((OplusBiometricAuthController) this.oplusBiometricAuthController.get()).getUdfpsIconPaddingStatic() + ((OplusKeyguardStyleBaseUIControllerImpl) this.oplusKeyguardStyleBaseUIController.get()).getCapsuleFingerprintInterval() + this.context.getResources().getDimensionPixelSize(R.dimen.capsule_item_height));
        } else {
            KeyguardAffordanceHelper keyguardAffordanceHelper = ((OplusKeyguardBottomAreaController) this.bottomAreaController.get()).getKeyguardAffordanceHelper();
            affordancePaddingBottom = keyguardAffordanceHelper != null ? keyguardAffordanceHelper.getAffordancePaddingBottom(((OplusKeyguardStyleBaseUIControllerImpl) this.oplusKeyguardStyleBaseUIController.get()).getAffordanceContainer()) : KeyguardUtils.Companion.dp2px(this.context, 86.0f);
        }
        Rect rect = new Rect(0, i2 - affordancePaddingBottom, i, i2);
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", "OplusKeyguardBottomAreaColorHelper-->".concat("rect = " + rect));
        }
        return rect;
    }

    private final int getHighFingerprintThreshold() {
        return this.context.getResources().getDimensionPixelSize(R.dimen.base_ui_fp_height_threshold_high);
    }

    public final void addCallback(ColorChangeCallback colorChangeCallback) {
        if (!this.isColorChangeRegister) {
            OplusWallpaperColorManager.INSTANCE.addCallback(this.context, this);
            this.isColorChangeRegister = true;
        }
        if (!this.callBacks.contains(colorChangeCallback)) {
            this.callBacks.add(colorChangeCallback);
            colorChangeCallback.onColorChanged(this.currChangeColor, this.isLightScene);
        }
        if (this.notificationExtStateEventJob == null) {
            this.notificationExtStateEventJob = FlowKt.launchIn(FlowKt.onEach(((LockScreenNotificationExtStateManager) this.lockScreenNotificationExtStateManager.get()).getExtStateEvent(), new OplusKeyguardBottomAreaColorHelper$startNotificationExtStateEventObserver$1(this, null)), this.extStateEventScope);
        }
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.OplusWallpaperColorManagerCallback
    public Rect getColorRect() {
        return getBottomAreaRect();
    }

    public final boolean getIsLightScene() {
        return this.isLightScene;
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.OplusWallpaperColorManagerCallback
    public /* bridge */ /* synthetic */ int getWallpaperColorScene() {
        return super.getWallpaperColorScene();
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.OplusWallpaperColorManagerCallback
    public /* bridge */ /* synthetic */ void onColorBitmapChanged(boolean z, Bitmap bitmap) {
        super.onColorBitmapChanged(z, bitmap);
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.OplusWallpaperColorManagerCallback
    public final void onColorChanged(int i, boolean z) {
        this.isLightScene = z;
        this.currChangeColor = i;
        if (!((LockScreenNotificationExtStateManager) this.lockScreenNotificationExtStateManager.get()).isImmersiveState()) {
            Iterator<T> it = this.callBacks.iterator();
            while (it.hasNext()) {
                ((ColorChangeCallback) it.next()).onColorChanged(i, z);
            }
        } else if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", "OplusKeyguardBottomAreaColorHelper-->".concat("onColorChanged isLight: " + this.isLightScene + " currChangeColor: " + this.currChangeColor + " immersive state, return"));
        }
    }

    public final void removeCallback(ColorChangeCallback colorChangeCallback) {
        if (this.callBacks.contains(colorChangeCallback)) {
            this.callBacks.remove(colorChangeCallback);
            if (this.callBacks.isEmpty()) {
                OplusWallpaperColorManager.INSTANCE.removeCallback(this);
                this.isColorChangeRegister = false;
                Job job = this.notificationExtStateEventJob;
                if (job != null) {
                    Job.Key key = Job.Key;
                    job.cancel(null);
                }
                this.notificationExtStateEventJob = null;
            }
        }
    }
}
