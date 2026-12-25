package com.oplus.systemui.biometrics.finger.udfps;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.hardware.biometrics.BiometricSourceType;
import android.os.Handler;
import android.os.SystemClock;
import android.util.Property;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintSet$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.notification.OplusPhysicsPropertyAnimator$$ExternalSyntheticOutline0;
import com.android.wm.shell.transition.Transitions;
import com.oplus.keyguard.security.view.OplusKeyguardSimInputViewController;
import com.oplus.keyguard.utils.KeyguardRapidUnlockUtils;
import com.oplus.systemui.aod.display.AODDisplayUtil;
import com.oplus.systemui.biometrics.OplusBiometricAuthController;
import com.oplus.systemui.biometrics.finger.KeyguardFingerprintUtils;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.feature.KeyguardFeatureOption;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OnScreenFingerprintIcon extends ImageView {
    private static final String ACTION_UPDATE_UI = "com.oplus.systemui.osfp.updateui";
    public static final Companion Companion = new Companion();
    private static final String TAG = "OnScreenFingerprintIcon";
    private AlarmManager alarmManager;
    public float brightnessAlpha;
    public int logCount;
    private final StringBuffer logString;
    private final OnScreenBrightnessUtils onScreenBrightnessUtils;
    private OnScreenFingerprintUiMech onScreenFingerprintUiMech;
    private OplusBiometricAuthController oplusBiometricAuthController;
    private FrameLayout parent;
    public boolean preventionShow;
    public long startTime;
    private Animator switchAnim;
    public float targetScaleRate;
    private PendingIntent uiUpdatePendingIntent;
    private final BroadcastReceiver uiUpdateReceiver;
    private KeyguardUpdateMonitor updateMonitor;
    public int visibility;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.biometrics.finger.udfps.OnScreenFingerprintIcon$saveLog$1, reason: invalid class name */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ Object $log;
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ OnScreenFingerprintIcon this$0;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            switch (this.$r8$classId) {
                case 0:
                    StringBuffer stringBuffer = this.this$0.logString;
                    stringBuffer.append((String) this.$log);
                    stringBuffer.append(", time:");
                    stringBuffer.append(System.currentTimeMillis());
                    stringBuffer.append(OplusKeyguardSimInputViewController.LINE_BREAKS);
                    OnScreenFingerprintIcon onScreenFingerprintIcon = this.this$0;
                    int i = onScreenFingerprintIcon.logCount + 1;
                    onScreenFingerprintIcon.logCount = i;
                    if (i > 20) {
                        onScreenFingerprintIcon.logString.delete(0, this.this$0.logString.indexOf(OplusKeyguardSimInputViewController.LINE_BREAKS) + 1);
                        OnScreenFingerprintIcon onScreenFingerprintIcon2 = this.this$0;
                        onScreenFingerprintIcon2.logCount--;
                        break;
                    }
                    break;
                case 1:
                    AlarmManager alarmManager = this.this$0.alarmManager;
                    if (alarmManager != null) {
                        alarmManager.cancel((PendingIntent) this.$log);
                        break;
                    }
                    break;
                default:
                    AlarmManager alarmManager2 = this.this$0.alarmManager;
                    if (alarmManager2 != null) {
                        alarmManager2.setExactAndAllowWhileIdle(2, SystemClock.elapsedRealtime() + 120000, (PendingIntent) this.$log);
                        break;
                    }
                    break;
            }
        }
    }

    public OnScreenFingerprintIcon(Context context, OnScreenFingerprintUiMech onScreenFingerprintUiMech, KeyguardUpdateMonitor keyguardUpdateMonitor, OplusBiometricAuthController oplusBiometricAuthController, FrameLayout frameLayout) {
        super(context);
        this.logString = new StringBuffer();
        this.visibility = -1;
        this.targetScaleRate = 1.0f;
        this.brightnessAlpha = 1.0f;
        BroadcastReceiver broadcastReceiver = new BroadcastReceiver() { // from class: com.oplus.systemui.biometrics.finger.udfps.OnScreenFingerprintIcon$uiUpdateReceiver$1
            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context2, Intent intent) {
                AlarmManager alarmManager;
                if (this.this$0.isShown()) {
                    OplusLockIconView$$ExternalSyntheticOutline0.m5137m("UI update, mPreventionShow=", KeyguardRapidUnlockUtils.FP_LAYER_NAME, this.this$0.preventionShow);
                    OnScreenFingerprintIcon onScreenFingerprintIcon = this.this$0;
                    onScreenFingerprintIcon.preventionShow = !onScreenFingerprintIcon.preventionShow;
                    OnScreenFingerprintIcon$uiUpdateReceiver$1$onReceive$1 onScreenFingerprintIcon$uiUpdateReceiver$1$onReceive$1 = new OnScreenFingerprintIcon$uiUpdateReceiver$1$onReceive$1();
                    onScreenFingerprintIcon$uiUpdateReceiver$1$onReceive$1.this$0 = onScreenFingerprintIcon;
                    VarHandle.storeStoreFence();
                    KeyguardFingerprintUtils.updateOpticalUI(onScreenFingerprintIcon$uiUpdateReceiver$1$onReceive$1);
                    PendingIntent pendingIntent = this.this$0.uiUpdatePendingIntent;
                    if (pendingIntent == null || (alarmManager = this.this$0.alarmManager) == null) {
                        return;
                    }
                    alarmManager.setExactAndAllowWhileIdle(2, SystemClock.elapsedRealtime() + 120000, pendingIntent);
                }
            }
        };
        this.uiUpdateReceiver = broadcastReceiver;
        this.onScreenFingerprintUiMech = onScreenFingerprintUiMech;
        this.alarmManager = (AlarmManager) context.getSystemService("alarm");
        Intent intent = new Intent(ACTION_UPDATE_UI);
        intent.setPackage(context.getPackageName());
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(intent.getAction());
        context.registerReceiver(broadcastReceiver, intentFilter, 2);
        this.uiUpdatePendingIntent = PendingIntent.getBroadcast(context, 0, intent, 335544320);
        setScaleType(ImageView.ScaleType.CENTER);
        OnScreenBrightnessUtils companion = OnScreenBrightnessUtils.Companion.getInstance(context);
        this.onScreenBrightnessUtils = companion;
        if (companion != null) {
            companion.setOnScreenFingerprintIcon(this);
        }
        this.parent = frameLayout;
        setLayerType(0, null);
        this.updateMonitor = keyguardUpdateMonitor;
        this.oplusBiometricAuthController = oplusBiometricAuthController;
    }

    public static final void access$startSwitchAnim(OnScreenFingerprintIcon onScreenFingerprintIcon) {
        onScreenFingerprintIcon.stopSwitchAnim();
        float scaleX = onScreenFingerprintIcon.getScaleX();
        float f = 1.0416667f * scaleX;
        float f2 = 0.96f * scaleX;
        if (onScreenFingerprintIcon.preventionShow) {
            f = f2;
        }
        onScreenFingerprintIcon.targetScaleRate = f;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(onScreenFingerprintIcon, (Property<OnScreenFingerprintIcon, Float>) ImageView.SCALE_X, scaleX, f);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(onScreenFingerprintIcon, (Property<OnScreenFingerprintIcon, Float>) ImageView.SCALE_Y, scaleX, onScreenFingerprintIcon.targetScaleRate);
        OnScreenFingerprintIcon$startSwitchAnim$1 onScreenFingerprintIcon$startSwitchAnim$1 = new OnScreenFingerprintIcon$startSwitchAnim$1();
        onScreenFingerprintIcon$startSwitchAnim$1.this$0 = onScreenFingerprintIcon;
        VarHandle.storeStoreFence();
        objectAnimatorOfFloat.addUpdateListener(onScreenFingerprintIcon$startSwitchAnim$1);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
        animatorSet.setDuration(800L);
        animatorSet.addListener(new OnScreenFingerprintIcon$startSwitchAnim$2());
        onScreenFingerprintIcon.switchAnim = animatorSet;
        animatorSet.start();
    }

    public final float getBrightnessAlpha() {
        return this.brightnessAlpha;
    }

    public final String getLogStr() {
        return this.logString.toString();
    }

    @Override // android.widget.ImageView, android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        AODDisplayUtil.getInstance(getContext()).requestScreenState((View) this, 3, true);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return true;
    }

    @Override // android.view.View
    public void onVisibilityChanged(View view, int i) {
        OnScreenFingerprintUiMech onScreenFingerprintUiMech;
        super.onVisibilityChanged(view, i);
        if (view != this || (onScreenFingerprintUiMech = this.onScreenFingerprintUiMech) == null) {
            return;
        }
        onScreenFingerprintUiMech.notifyFpVisibilityChange(i == 0);
    }

    public final void saveLog(String str) {
        Handler workHandler;
        if (LogUtil.getNormalDebug() && (workHandler = KeyguardFingerprintUtils.INSTANCE.getWorkHandler()) != null) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(0);
            anonymousClass1.this$0 = this;
            anonymousClass1.$log = str;
            VarHandle.storeStoreFence();
            workHandler.post(anonymousClass1);
        }
    }

    public final void sendFpCmdIfNeed() {
        KeyguardFeatureOption.INSTANCE.getClass();
        if (KeyguardFeatureOption.isFpBlindUnlockEnabled) {
            KeyguardUpdateMonitor keyguardUpdateMonitor = this.updateMonitor;
            boolean z = keyguardUpdateMonitor != null && keyguardUpdateMonitor.isUnlockingWithBiometricAllowed(BiometricSourceType.FINGERPRINT);
            KeyguardUpdateMonitor keyguardUpdateMonitor2 = this.updateMonitor;
            int i = (keyguardUpdateMonitor2 == null || !keyguardUpdateMonitor2.isFingerprintDetectionRunning() || this.visibility == 0) ? 0 : 1;
            if (z) {
                ExifInterface$$ExternalSyntheticOutline1.m(i, "hideAodIcon =", "OnScreenFingerprintIcon");
                byte[] bArr = {(byte) i};
                OplusBiometricAuthController oplusBiometricAuthController = this.oplusBiometricAuthController;
                if (oplusBiometricAuthController != null) {
                    oplusBiometricAuthController.sendFingerprintCmd(-1, Transitions.TRANSIT_SPLIT_PASSTHROUGH, bArr);
                }
            }
        }
    }

    public final void setBrightnessAlpha(float f) {
        this.brightnessAlpha = f;
    }

    public final void setMaxBrightnessToAlpha(float f) {
        this.brightnessAlpha = f;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            OplusPhysicsPropertyAnimator$$ExternalSyntheticOutline0.m("setMaxBrightnessToAlpha: ", this.brightnessAlpha, "OnScreenFingerprintIcon-->", "SystemUi--Keyguard");
        }
        setAlpha(f);
    }

    @Override // android.widget.ImageView, android.view.View
    public void setVisibility(int i) {
        OnScreenFingerprintUiMech onScreenFingerprintUiMech;
        Handler workHandler;
        Handler workHandler2;
        int i2 = 0;
        int i3 = 1;
        if (this.visibility != i) {
            this.visibility = i;
            String str = i == 0 ? "VISIBLE" : "INVISIBLE";
            float alpha = getAlpha();
            float f = this.brightnessAlpha;
            StringBuilder sbM = ConstraintSet$$ExternalSyntheticOutline0.m("setVisibility ", str, " ,IconAlpha = ", alpha, "==>");
            sbM.append(f);
            KgdLogUtil.i("OnScreenFingerprintIcon", sbM.toString());
            PendingIntent pendingIntent = this.uiUpdatePendingIntent;
            if (pendingIntent != null && (workHandler2 = KeyguardFingerprintUtils.INSTANCE.getWorkHandler()) != null) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(i3);
                anonymousClass1.this$0 = this;
                anonymousClass1.$log = pendingIntent;
                VarHandle.storeStoreFence();
                workHandler2.post(anonymousClass1);
            }
            if (i == 0) {
                PendingIntent pendingIntent2 = this.uiUpdatePendingIntent;
                if (pendingIntent2 != null && (workHandler = KeyguardFingerprintUtils.INSTANCE.getWorkHandler()) != null) {
                    AnonymousClass1 anonymousClass12 = new AnonymousClass1(2);
                    anonymousClass12.this$0 = this;
                    anonymousClass12.$log = pendingIntent2;
                    VarHandle.storeStoreFence();
                    workHandler.post(anonymousClass12);
                }
                setAlpha(this.brightnessAlpha);
                KeyguardFeatureOption.INSTANCE.getClass();
                if (!KeyguardFeatureOption.isSupportOpticalFps() || (onScreenFingerprintUiMech = this.onScreenFingerprintUiMech) == null || !onScreenFingerprintUiMech.isTouchDownNow) {
                    AODDisplayUtil.getInstance(getContext()).requestScreenState((View) this, 3, true);
                }
            } else {
                stopSwitchAnim();
                AODDisplayUtil.getInstance(getContext()).requestScreenState((View) this, 1, true);
            }
            super.setVisibility(i);
            FrameLayout frameLayout = this.parent;
            if (frameLayout != null) {
                frameLayout.setVisibility(i);
            }
            sendFpCmdIfNeed();
            OnScreenFingerprintUiMech onScreenFingerprintUiMech2 = this.onScreenFingerprintUiMech;
            boolean z = onScreenFingerprintUiMech2 != null && onScreenFingerprintUiMech2.getScreenTurnedOff();
            if (!z && this.startTime != 0) {
                long jElapsedRealtime = SystemClock.elapsedRealtime() - this.startTime;
                this.startTime = 0L;
                OnScreenFpStatistic.INSTANCE.writeFpScreenOffShowTotalTime(getContext(), jElapsedRealtime);
            }
            if (z && this.startTime != 0 && this.visibility != 0) {
                long jElapsedRealtime2 = SystemClock.elapsedRealtime() - this.startTime;
                this.startTime = 0L;
                OnScreenFpStatistic.INSTANCE.writeFpScreenOffShowTotalTime(getContext(), jElapsedRealtime2);
            }
            if (z && this.visibility == 0 && this.startTime == 0) {
                this.startTime = SystemClock.elapsedRealtime();
            }
        } else if (i == 0) {
            float alpha2 = getAlpha();
            float f2 = this.brightnessAlpha;
            if (alpha2 != f2) {
                setAlpha(f2);
            }
        }
        OnScreenFingerprintUiMech onScreenFingerprintUiMech3 = this.onScreenFingerprintUiMech;
        if (onScreenFingerprintUiMech3 != null) {
            OnScreenFingerprintUiMech$updateFpIconAlpha$1 onScreenFingerprintUiMech$updateFpIconAlpha$1 = new OnScreenFingerprintUiMech$updateFpIconAlpha$1(i2);
            onScreenFingerprintUiMech$updateFpIconAlpha$1.this$0 = onScreenFingerprintUiMech3;
            onScreenFingerprintUiMech$updateFpIconAlpha$1.$focus = true;
            VarHandle.storeStoreFence();
            KeyguardFingerprintUtils.updateOpticalUI(onScreenFingerprintUiMech$updateFpIconAlpha$1);
        }
    }

    public final void stopSwitchAnim() {
        Animator animator = this.switchAnim;
        if (animator != null) {
            animator.getClass();
            if (animator.isRunning()) {
                setScaleX(this.targetScaleRate);
                setScaleY(this.targetScaleRate);
            }
            Animator animator2 = this.switchAnim;
            animator2.getClass();
            animator2.cancel();
        }
    }

    public final void setVisibility(int i, String str) {
        if (this.visibility != i) {
            saveLog("setVisibility visibilityChanged:" + (i == 0 ? "VISIBLE" : "INVISIBLE") + ",reason:" + str);
        }
        setVisibility(i);
    }
}
