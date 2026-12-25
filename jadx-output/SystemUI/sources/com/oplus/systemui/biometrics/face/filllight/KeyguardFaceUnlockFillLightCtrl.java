package com.oplus.systemui.biometrics.face.filllight;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.ContentResolver;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.graphics.Point;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.hardware.face.OplusFaceManager;
import android.os.Handler;
import android.os.SystemProperties;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.KeyguardUpdateMonitorCallback;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.android.systemui.application.impl.SystemUIApplicationImpl$$ExternalSyntheticOutline0;
import com.android.systemui.deviceentry.shared.FaceAuthUiEvent;
import com.android.systemui.keyguard.KeyguardService$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.systemui.statusbar.policy.FlashlightControllerImpl$2$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.oplus.keyguard.security.view.OplusKeyguardSimInputViewController$$ExternalSyntheticOutline0;
import com.oplus.systemui.biometrics.face.FaceSwitchHelper;
import com.oplus.systemui.biometrics.face.FaceThreadUtil;
import com.oplus.systemui.biometrics.face.KeyguardFaceUnlockHelper;
import com.oplus.systemui.biometrics.finger.FingerSwitchHelper;
import com.oplus.systemui.common.flavor.OplusFlavorManager;
import com.oplus.systemui.utils.Util;
import com.oplusos.systemui.common.concurrency.OplusUiOffloadThread;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.feature.FlavorOneFeatureOption;
import com.oplusos.systemui.common.feature.KeyguardFeatureOption;
import com.oplusos.systemui.common.multiuser.MultiUserContentHelper;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.SystemUIThreadUtil;
import com.oplusos.systemui.qs.util.QsSettingsValueProxy;
import com.oplusos.systemui.util.OpUtils;
import java.lang.invoke.VarHandle;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class KeyguardFaceUnlockFillLightCtrl {
    public static final Companion Companion = new Companion();
    public static final String FACE_FILL_SCREEN_BRIGHTNESS = "face_fill_screen_brightness";
    private static final String TAG = "KeyguardFaceUnlockFillLightCtrl";
    public static final boolean isEnableGammaCurve;
    private final ConfigurationController configurationController;
    private final KeyguardFaceUnlockHelper keyguardFaceUnlockHelper;
    private final KeyguardStateController keyguardStateController;
    private final KeyguardUpdateMonitor keyguardUpdateMonitor;
    private ImageView mBlackMask;
    private ValueAnimator mBrightnessAnim;
    private final ConfigurationController.ConfigurationListener mConfigurationListener;
    private final Context mContext;
    public int mCurrentOrientation;
    private FaceSwitchHelper mFaceSwitchHelper;
    private ImageView mFacialImageView;
    private TextView mFillLightContent;
    public int mFillLightState;
    private TextView mFillLightTitle;
    public boolean mHasProximitySensor;
    private final Runnable mHideFillLightTask;
    private Method mMethodCustomizedFlags;
    private OplusFaceManager mOplusFaceManager;
    private WindowManager.LayoutParams mParams;
    private final Runnable mRecheckTask;
    private final Runnable mResolutionChangedRunnable;
    private final SensorEventListener mSensorListener;
    public boolean mShowFillLight;
    public final boolean mSupportRotation;
    public float mTargetBrightness;
    private final Runnable mUpdateRunnable;
    private KeyguardFaceFillLightView mView;
    private final OplusFlavorManager oplusFlavorManager;
    private final SensorManager sensorManager;
    private final WindowManager windowManager;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.biometrics.face.filllight.KeyguardFaceUnlockFillLightCtrl$2, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass2 implements Runnable {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ KeyguardFaceUnlockFillLightCtrl this$0;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.oplus.systemui.biometrics.face.filllight.KeyguardFaceUnlockFillLightCtrl$2$1, reason: invalid class name */
        public final class AnonymousClass1 extends KeyguardUpdateMonitorCallback {
            public /* synthetic */ KeyguardFaceUnlockFillLightCtrl this$0;

            @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
            public final void onResolutionChanged() {
                KeyguardFaceUnlockFillLightCtrl keyguardFaceUnlockFillLightCtrl = this.this$0;
                keyguardFaceUnlockFillLightCtrl.stopFillLightControl();
                if (keyguardFaceUnlockFillLightCtrl.mParams != null) {
                    keyguardFaceUnlockFillLightCtrl.updateParamSizeWithDisplaySize();
                }
            }
        }

        public /* synthetic */ AnonymousClass2(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
            switch (this.$r8$classId) {
                case 0:
                    KeyguardUpdateMonitor keyguardUpdateMonitor = this.this$0.keyguardUpdateMonitor;
                    KeyguardFaceUnlockFillLightCtrl keyguardFaceUnlockFillLightCtrl = this.this$0;
                    AnonymousClass1 anonymousClass1 = new AnonymousClass1();
                    anonymousClass1.this$0 = keyguardFaceUnlockFillLightCtrl;
                    VarHandle.storeStoreFence();
                    keyguardUpdateMonitor.registerCallback(anonymousClass1);
                    break;
                case 1:
                    KeyguardFaceUnlockFillLightCtrl.access$hideFillLight(this.this$0);
                    break;
                case 2:
                    this.this$0.stopFillLightControl();
                    break;
                case 3:
                    if (this.this$0.isShow()) {
                        this.this$0.updateParamSizeWithDisplaySize();
                        KeyguardFaceUnlockFillLightCtrl keyguardFaceUnlockFillLightCtrl2 = this.this$0;
                        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                            WindowManager.LayoutParams layoutParams = keyguardFaceUnlockFillLightCtrl2.mParams;
                            Integer numValueOf = layoutParams != null ? Integer.valueOf(layoutParams.width) : null;
                            WindowManager.LayoutParams layoutParams2 = keyguardFaceUnlockFillLightCtrl2.mParams;
                            Log.d("SystemUi--Keyguard", "KeyguardFaceUnlockFillLightCtrl-->".concat("onResolutionChanged, update params as width=" + numValueOf + ", height=" + (layoutParams2 != null ? Integer.valueOf(layoutParams2.height) : null)));
                        }
                        this.this$0.windowManager.updateViewLayout(this.this$0.mView, this.this$0.mParams);
                        break;
                    }
                    break;
                case 4:
                    Handler mainHandler = SystemUIThreadUtil.getMainHandler();
                    mainHandler.removeCallbacks(this.this$0.mRecheckTask);
                    KeyguardFaceUnlockFillLightCtrl keyguardFaceUnlockFillLightCtrl3 = this.this$0;
                    if (keyguardFaceUnlockFillLightCtrl3.mFillLightState != 1) {
                        KeyguardFaceUnlockFillLightCtrl.access$hideFillLight(keyguardFaceUnlockFillLightCtrl3);
                        break;
                    } else {
                        mainHandler.removeCallbacks(keyguardFaceUnlockFillLightCtrl3.mHideFillLightTask);
                        mainHandler.postDelayed(this.this$0.mRecheckTask, 10000L);
                        KeyguardFaceUnlockFillLightCtrl.access$showFillLight(this.this$0);
                        break;
                    }
                case 5:
                    this.this$0.sensorManager.unregisterListener(this.this$0.mSensorListener);
                    if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                        Log.d("SystemUi--Keyguard", "KeyguardFaceUnlockFillLightCtrl-->registerSensorListener");
                    }
                    if (this.this$0.sensorManager.getDefaultSensor(8) == null) {
                        this.this$0.mHasProximitySensor = false;
                        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                            Log.d("SystemUi--Keyguard", "KeyguardFaceUnlockFillLightCtrl-->phone don't have proximity sensor");
                        }
                    }
                    this.this$0.sensorManager.registerListener(this.this$0.mSensorListener, this.this$0.sensorManager.getDefaultSensor(8), 3, FaceThreadUtil.getWorkerHandler());
                    this.this$0.sensorManager.registerListener(this.this$0.mSensorListener, this.this$0.sensorManager.getDefaultSensor(5), 3, FaceThreadUtil.getWorkerHandler());
                    break;
                default:
                    if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                        Log.d("SystemUi--Keyguard", "KeyguardFaceUnlockFillLightCtrl-->unregisterSensorListener");
                    }
                    this.this$0.sensorManager.unregisterListener(this.this$0.mSensorListener);
                    break;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.biometrics.face.filllight.KeyguardFaceUnlockFillLightCtrl$getBrightnessAnim$1, reason: invalid class name */
    /* loaded from: classes8.dex */
    public final class AnonymousClass1 implements ValueAnimator.AnimatorUpdateListener {
        public /* synthetic */ KeyguardFaceUnlockFillLightCtrl this$0;

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            if (this.this$0.mView == null || !this.this$0.mShowFillLight) {
                return;
            }
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            WindowManager.LayoutParams layoutParams = this.this$0.mParams;
            layoutParams.getClass();
            layoutParams.screenBrightness = fFloatValue;
            try {
                this.this$0.windowManager.updateViewLayout(this.this$0.mView, this.this$0.mParams);
            } catch (IllegalStateException unused) {
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                    Log.d("SystemUi--Keyguard", "KeyguardFaceUnlockFillLightCtrl-->brightness anim, update view fails");
                }
            }
        }
    }

    static {
        isEnableGammaCurve = SystemProperties.getInt("ro.display.brightness.gamma.curve", 0) == 1;
    }

    public KeyguardFaceUnlockFillLightCtrl(Context context, SensorManager sensorManager, WindowManager windowManager, KeyguardUpdateMonitor keyguardUpdateMonitor, KeyguardStateController keyguardStateController, ConfigurationController configurationController, KeyguardFaceUnlockHelper keyguardFaceUnlockHelper, OplusFlavorManager oplusFlavorManager) throws NoSuchMethodException, SecurityException {
        this.mContext = context;
        this.sensorManager = sensorManager;
        this.windowManager = windowManager;
        this.keyguardUpdateMonitor = keyguardUpdateMonitor;
        this.keyguardStateController = keyguardStateController;
        this.configurationController = configurationController;
        this.keyguardFaceUnlockHelper = keyguardFaceUnlockHelper;
        this.oplusFlavorManager = oplusFlavorManager;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2(2);
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        this.mRecheckTask = anonymousClass2;
        AnonymousClass2 anonymousClass22 = new AnonymousClass2(1);
        anonymousClass22.this$0 = this;
        VarHandle.storeStoreFence();
        this.mHideFillLightTask = anonymousClass22;
        this.mTargetBrightness = 0.1f;
        this.mHasProximitySensor = true;
        this.mFaceSwitchHelper = FaceSwitchHelper.getInstance(context);
        KeyguardFaceUnlockFillLightCtrl$mSensorListener$1 keyguardFaceUnlockFillLightCtrl$mSensorListener$1 = new KeyguardFaceUnlockFillLightCtrl$mSensorListener$1();
        keyguardFaceUnlockFillLightCtrl$mSensorListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mSensorListener = keyguardFaceUnlockFillLightCtrl$mSensorListener$1;
        AnonymousClass2 anonymousClass23 = new AnonymousClass2(3);
        anonymousClass23.this$0 = this;
        VarHandle.storeStoreFence();
        this.mResolutionChangedRunnable = anonymousClass23;
        AnonymousClass2 anonymousClass24 = new AnonymousClass2(4);
        anonymousClass24.this$0 = this;
        VarHandle.storeStoreFence();
        this.mUpdateRunnable = anonymousClass24;
        KeyguardFaceUnlockFillLightCtrl$mConfigurationListener$1 keyguardFaceUnlockFillLightCtrl$mConfigurationListener$1 = new KeyguardFaceUnlockFillLightCtrl$mConfigurationListener$1();
        keyguardFaceUnlockFillLightCtrl$mConfigurationListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mConfigurationListener = keyguardFaceUnlockFillLightCtrl$mConfigurationListener$1;
        FeatureOption.INSTANCE.getClass();
        this.mSupportRotation = FeatureOption.isTablet();
        int i = 0;
        try {
            Class<?> cls = sensorManager.getClass();
            Class<?> cls2 = Integer.TYPE;
            Method method = cls.getMethod("setCustomizedFlags", cls2, cls2);
            this.mMethodCustomizedFlags = method;
            if (method != null) {
                method.setAccessible(true);
            }
        } catch (Exception unused) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Log.d("SystemUi--Keyguard", "KeyguardFaceUnlockFillLightCtrl-->Can not get setCustomizedFlags for SensorManager");
            }
        }
        this.mParams = new WindowManager.LayoutParams();
        View viewInflate = LayoutInflater.from(this.mContext).inflate(R.layout.kgd_faceunlock_fill_light_view, (ViewGroup) null);
        KeyguardFaceFillLightView keyguardFaceFillLightView = viewInflate instanceof KeyguardFaceFillLightView ? (KeyguardFaceFillLightView) viewInflate : null;
        this.mView = keyguardFaceFillLightView;
        if (keyguardFaceFillLightView != null) {
            keyguardFaceFillLightView.setVisibility(0);
            updateParamSizeWithDisplaySize();
            WindowManager.LayoutParams layoutParams = this.mParams;
            if (layoutParams != null) {
                layoutParams.gravity = 49;
                layoutParams.format = -2;
                layoutParams.type = 2310;
                layoutParams.setTitle("FaceUnlockFillLightView");
                layoutParams.flags |= 1280;
                layoutParams.privateFlags |= 16;
                layoutParams.windowAnimations = -1;
                layoutParams.screenBrightness = -1.0f;
                layoutParams.screenOrientation = this.mSupportRotation ? 2 : 5;
            }
            KeyguardFaceFillLightView keyguardFaceFillLightView2 = this.mView;
            keyguardFaceFillLightView2.getClass();
            View viewFindViewById = keyguardFaceFillLightView2.findViewById(R.id.keyguard_fill_light_dismiss);
            if (viewFindViewById != null) {
                KeyguardFaceUnlockFillLightCtrl$initView$2 keyguardFaceUnlockFillLightCtrl$initView$2 = new KeyguardFaceUnlockFillLightCtrl$initView$2();
                keyguardFaceUnlockFillLightCtrl$initView$2.this$0 = this;
                VarHandle.storeStoreFence();
                viewFindViewById.setOnClickListener(keyguardFaceUnlockFillLightCtrl$initView$2);
            }
            KeyguardFaceFillLightView keyguardFaceFillLightView3 = this.mView;
            keyguardFaceFillLightView3.getClass();
            ImageView imageView = (ImageView) keyguardFaceFillLightView3.findViewById(R.id.Keyguard_fill_light_black_mask);
            this.mBlackMask = imageView;
            if (imageView != null) {
                imageView.setAlpha(0.6f);
            }
            ImageView imageView2 = this.mBlackMask;
            if (imageView2 != null) {
                imageView2.setVisibility(4);
            }
            KeyguardFaceFillLightView keyguardFaceFillLightView4 = this.mView;
            keyguardFaceFillLightView4.getClass();
            this.mFillLightTitle = (TextView) keyguardFaceFillLightView4.findViewById(R.id.keyguard_fill_light_title);
            KeyguardFaceFillLightView keyguardFaceFillLightView5 = this.mView;
            keyguardFaceFillLightView5.getClass();
            this.mFillLightContent = (TextView) keyguardFaceFillLightView5.findViewById(R.id.keyguard_fill_light_content);
            KeyguardFeatureOption.INSTANCE.getClass();
            if (KeyguardFeatureOption.isExponentialBrightnessMode() || KeyguardFeatureOption.isExtendBrightnessMode() || KeyguardFeatureOption.isDisplayBrightnessMode()) {
                this.mTargetBrightness = isEnableGammaCurve ? 0.425f : 0.4f;
            }
            KeyguardFaceFillLightView keyguardFaceFillLightView6 = this.mView;
            keyguardFaceFillLightView6.getClass();
            this.mFacialImageView = (ImageView) keyguardFaceFillLightView6.findViewById(R.id.keyguard_fill_light_face);
        }
        AnonymousClass2 anonymousClass25 = new AnonymousClass2(i);
        anonymousClass25.this$0 = this;
        VarHandle.storeStoreFence();
        SystemUIThreadUtil.runOnUiThreadAtFront(anonymousClass25);
    }

    public static final void access$hideFillLight(KeyguardFaceUnlockFillLightCtrl keyguardFaceUnlockFillLightCtrl) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        KeyguardFaceFillLightView keyguardFaceFillLightView;
        ValueAnimator valueAnimator = keyguardFaceUnlockFillLightCtrl.mBrightnessAnim;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            ValueAnimator valueAnimator2 = keyguardFaceUnlockFillLightCtrl.mBrightnessAnim;
            valueAnimator2.getClass();
            valueAnimator2.cancel();
        }
        if (keyguardFaceUnlockFillLightCtrl.mShowFillLight || ((keyguardFaceFillLightView = keyguardFaceUnlockFillLightCtrl.mView) != null && keyguardFaceFillLightView.isAttachedToWindow())) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Log.d("SystemUi--Keyguard", "KeyguardFaceUnlockFillLightCtrl-->hideFillLight");
            }
            try {
                KeyguardFaceFillLightView keyguardFaceFillLightView2 = keyguardFaceUnlockFillLightCtrl.mView;
                keyguardFaceFillLightView2.getClass();
                keyguardFaceFillLightView2.setVisibility(4);
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                    Log.d("SystemUi--Keyguard", "KeyguardFaceUnlockFillLightCtrl-->hideFillLight(), set view to invisible before remove from WM");
                }
                keyguardFaceUnlockFillLightCtrl.windowManager.removeViewImmediate(keyguardFaceUnlockFillLightCtrl.mView);
            } catch (IllegalStateException unused) {
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                    Log.d("SystemUi--Keyguard", "KeyguardFaceUnlockFillLightCtrl-->remove view fails");
                }
            }
            keyguardFaceUnlockFillLightCtrl.keyguardFaceUnlockHelper.getOplusBiometricAuthController().updateFpColor(-1);
            ImageView imageView = keyguardFaceUnlockFillLightCtrl.mFacialImageView;
            imageView.getClass();
            imageView.setImageDrawable(null);
            keyguardFaceUnlockFillLightCtrl.setFaceFillLightState(false);
            keyguardFaceUnlockFillLightCtrl.mShowFillLight = false;
        }
    }

    public static final void access$showFillLight(KeyguardFaceUnlockFillLightCtrl keyguardFaceUnlockFillLightCtrl) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (keyguardFaceUnlockFillLightCtrl.mShowFillLight) {
            return;
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            boolean z = keyguardFaceUnlockFillLightCtrl.keyguardUpdateMonitor.isFaceEnrolled() && keyguardFaceUnlockFillLightCtrl.mFaceSwitchHelper.mFaceUnlockEnable;
            boolean zIsPalmUnlockValid = keyguardFaceUnlockFillLightCtrl.oplusFlavorManager.getPalmUnlockController().isPalmUnlockValid();
            boolean zIsFaceFillLightPossible = keyguardFaceUnlockFillLightCtrl.isFaceFillLightPossible();
            boolean zIsPalmFillLightPossible = keyguardFaceUnlockFillLightCtrl.isPalmFillLightPossible();
            boolean zIsRequestPalmUnlockOnly = keyguardFaceUnlockFillLightCtrl.oplusFlavorManager.getPalmUnlockController().isRequestPalmUnlockOnly();
            StringBuilder sbM = TextFieldImplKt$$ExternalSyntheticOutline0.m("showFillLight() called, isFaceUnlockPossible = [", "], isPalmUnlockPossible = [", "], isFaceFillLightPossible = [", z, zIsPalmUnlockValid);
            KeyguardLogger$$ExternalSyntheticOutline0.m("], isPalmFillLightPossible = [", "], isRequestPalmUnlockOnly = [", sbM, zIsFaceFillLightPossible, zIsPalmFillLightPossible);
            sbM.append(zIsRequestPalmUnlockOnly);
            sbM.append("]");
            Log.d("SystemUi--Keyguard", "KeyguardFaceUnlockFillLightCtrl-->".concat(sbM.toString()));
        }
        keyguardFaceUnlockFillLightCtrl.updateParamSizeWithDisplaySize();
        keyguardFaceUnlockFillLightCtrl.updateFillLightTargetBrightness(false);
        boolean zIsPalmUnlockValid2 = keyguardFaceUnlockFillLightCtrl.oplusFlavorManager.getPalmUnlockController().isPalmUnlockValid();
        int i = R.drawable.palmunlock_palm_light;
        if (zIsPalmUnlockValid2 && keyguardFaceUnlockFillLightCtrl.isPalmFillLightPossible() && keyguardFaceUnlockFillLightCtrl.oplusFlavorManager.getPalmUnlockController().isRequestPalmUnlockOnly()) {
            keyguardFaceUnlockFillLightCtrl.updateFillLightTargetBrightness(true);
        } else if (keyguardFaceUnlockFillLightCtrl.keyguardUpdateMonitor.isFaceEnrolled() && keyguardFaceUnlockFillLightCtrl.mFaceSwitchHelper.mFaceUnlockEnable && keyguardFaceUnlockFillLightCtrl.oplusFlavorManager.getPalmUnlockController().isPalmUnlockValid() && (keyguardFaceUnlockFillLightCtrl.isFaceFillLightPossible() || keyguardFaceUnlockFillLightCtrl.isPalmFillLightPossible())) {
            i = R.drawable.commonunlock_common_light;
        } else if (keyguardFaceUnlockFillLightCtrl.oplusFlavorManager.getPalmUnlockController().isPalmUnlockValid() && keyguardFaceUnlockFillLightCtrl.isPalmFillLightPossible()) {
            keyguardFaceUnlockFillLightCtrl.updateFillLightTargetBrightness(true);
        } else {
            i = R.drawable.faceunlock_facial_light;
        }
        ImageView imageView = keyguardFaceUnlockFillLightCtrl.mFacialImageView;
        if (imageView != null) {
            imageView.setImageResource(i);
        }
        try {
            KeyguardFaceFillLightView keyguardFaceFillLightView = keyguardFaceUnlockFillLightCtrl.mView;
            keyguardFaceFillLightView.getClass();
            keyguardFaceFillLightView.setVisibility(0);
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Log.d("SystemUi--Keyguard", "KeyguardFaceUnlockFillLightCtrl-->showFillLight(), set view to visible before add to WM");
            }
            keyguardFaceUnlockFillLightCtrl.windowManager.addView(keyguardFaceUnlockFillLightCtrl.mView, keyguardFaceUnlockFillLightCtrl.mParams);
            keyguardFaceUnlockFillLightCtrl.keyguardFaceUnlockHelper.getOplusBiometricAuthController().updateFpColor(-16777216);
        } catch (IllegalStateException unused) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Log.d("SystemUi--Keyguard", "KeyguardFaceUnlockFillLightCtrl-->add view fails");
            }
        }
        float screenBrightness = keyguardFaceUnlockFillLightCtrl.getScreenBrightness();
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", FlashlightControllerImpl$2$$ExternalSyntheticOutline0.m("get the actualBrightness = ", screenBrightness, ", targetBrightness=", keyguardFaceUnlockFillLightCtrl.mTargetBrightness, "KeyguardFaceUnlockFillLightCtrl-->"));
        }
        if (screenBrightness <= keyguardFaceUnlockFillLightCtrl.mTargetBrightness) {
            KeyguardFeatureOption.INSTANCE.getClass();
            if (KeyguardFeatureOption.isDisableFillLightAnim()) {
                WindowManager.LayoutParams layoutParams = keyguardFaceUnlockFillLightCtrl.mParams;
                if (layoutParams != null) {
                    layoutParams.screenBrightness = keyguardFaceUnlockFillLightCtrl.mTargetBrightness;
                }
            } else {
                keyguardFaceUnlockFillLightCtrl.mBrightnessAnim = keyguardFaceUnlockFillLightCtrl.getBrightnessAnim(screenBrightness, keyguardFaceUnlockFillLightCtrl.mTargetBrightness);
            }
            ImageView imageView2 = keyguardFaceUnlockFillLightCtrl.mBlackMask;
            imageView2.getClass();
            imageView2.setVisibility(4);
        } else {
            ImageView imageView3 = keyguardFaceUnlockFillLightCtrl.mBlackMask;
            imageView3.getClass();
            imageView3.setVisibility(0);
            ImageView imageView4 = keyguardFaceUnlockFillLightCtrl.mBlackMask;
            imageView4.getClass();
            imageView4.setAlpha(((float) ((screenBrightness - r7) * (0.35000002f / (1.0f - r7)))) + 0.25f);
            KeyguardFeatureOption.INSTANCE.getClass();
            if (KeyguardFeatureOption.isDisableFillLightAnim()) {
                WindowManager.LayoutParams layoutParams2 = keyguardFaceUnlockFillLightCtrl.mParams;
                if (layoutParams2 != null) {
                    layoutParams2.screenBrightness = screenBrightness;
                }
            } else {
                keyguardFaceUnlockFillLightCtrl.mBrightnessAnim = keyguardFaceUnlockFillLightCtrl.getBrightnessAnim(screenBrightness, screenBrightness);
            }
        }
        KeyguardFeatureOption.INSTANCE.getClass();
        if (KeyguardFeatureOption.isDisableFillLightAnim()) {
            keyguardFaceUnlockFillLightCtrl.windowManager.updateViewLayout(keyguardFaceUnlockFillLightCtrl.mView, keyguardFaceUnlockFillLightCtrl.mParams);
        } else {
            ValueAnimator valueAnimator = keyguardFaceUnlockFillLightCtrl.mBrightnessAnim;
            if (valueAnimator != null) {
                valueAnimator.start();
            }
        }
        boolean z2 = MultiUserContentHelper.Companion.getSecureIntValue(keyguardFaceUnlockFillLightCtrl.mContext, "accessibility_display_inversion_enabled", 0, -2) == 1;
        boolean zIsFingerprintUnlockEnable = FingerSwitchHelper.Companion.getInstance(keyguardFaceUnlockFillLightCtrl.mContext).isFingerprintUnlockEnable();
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", SystemUIApplicationImpl$$ExternalSyntheticOutline0.m("displayInversinEnabled = ", ", fingerprintUnlockEnable = ", "KeyguardFaceUnlockFillLightCtrl-->", z2, zIsFingerprintUnlockEnable));
        }
        float f = keyguardFaceUnlockFillLightCtrl.mContext.getResources().getFloat(R.dimen.keyguard_fill_light_content_alpha);
        if (!(KeyguardFeatureOption.isSupportUdfps() && zIsFingerprintUnlockEnable) && z2) {
            KeyguardFaceFillLightView keyguardFaceFillLightView2 = keyguardFaceUnlockFillLightCtrl.mView;
            if (keyguardFaceFillLightView2 != null) {
                keyguardFaceFillLightView2.setBackgroundColor(-16777216);
                TextView textView = keyguardFaceUnlockFillLightCtrl.mFillLightTitle;
                textView.getClass();
                textView.setTextColor(-1);
                TextView textView2 = keyguardFaceUnlockFillLightCtrl.mFillLightContent;
                textView2.getClass();
                textView2.setTextColor(-1);
                TextView textView3 = keyguardFaceUnlockFillLightCtrl.mFillLightContent;
                textView3.getClass();
                textView3.setAlpha(1.0f - f);
                ImageView imageView5 = keyguardFaceUnlockFillLightCtrl.mFacialImageView;
                imageView5.getClass();
                imageView5.setImageTintList(ColorStateList.valueOf(-1));
            }
        } else {
            KeyguardFaceFillLightView keyguardFaceFillLightView3 = keyguardFaceUnlockFillLightCtrl.mView;
            if (keyguardFaceFillLightView3 != null) {
                keyguardFaceFillLightView3.setBackgroundColor(-1);
                TextView textView4 = keyguardFaceUnlockFillLightCtrl.mFillLightTitle;
                textView4.getClass();
                textView4.setTextColor(-16777216);
                TextView textView5 = keyguardFaceUnlockFillLightCtrl.mFillLightContent;
                textView5.getClass();
                textView5.setTextColor(-16777216);
                TextView textView6 = keyguardFaceUnlockFillLightCtrl.mFillLightContent;
                textView6.getClass();
                textView6.setAlpha(f);
                ImageView imageView6 = keyguardFaceUnlockFillLightCtrl.mFacialImageView;
                imageView6.getClass();
                imageView6.setImageTintList(ColorStateList.valueOf(-16777216));
            }
        }
        keyguardFaceUnlockFillLightCtrl.setFaceFillLightState(true);
        keyguardFaceUnlockFillLightCtrl.mShowFillLight = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0039  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void access$startFillLightControl(com.oplus.systemui.biometrics.face.filllight.KeyguardFaceUnlockFillLightCtrl r6) {
        /*
            Method dump skipped, instructions count: 299
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.biometrics.face.filllight.KeyguardFaceUnlockFillLightCtrl.access$startFillLightControl(com.oplus.systemui.biometrics.face.filllight.KeyguardFaceUnlockFillLightCtrl):void");
    }

    private final float getAutoBrightness() throws NumberFormatException {
        int systemIntValue = MultiUserContentHelper.Companion.getSystemIntValue(this.mContext, FACE_FILL_SCREEN_BRIGHTNESS, -2);
        if (systemIntValue != 0) {
            try {
                float f = Float.parseFloat(KeyguardFeatureOption.INSTANCE.getMultiBrightness());
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                    Log.d("SystemUi--Keyguard", "KeyguardFaceUnlockFillLightCtrl-->".concat("getScreenBrightness, faceFillScreenBrightness=" + systemIntValue + ", maxBrightnessValue=" + f));
                }
                float f2 = systemIntValue / f;
                if (f2 < 0.0f || f2 > 1.0f) {
                    return 0.0f;
                }
                return f2;
            } catch (Exception e) {
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                    Log.d("SystemUi--Keyguard", "KeyguardFaceUnlockFillLightCtrl-->".concat("faceFillScreenBrightness fails, " + e));
                }
            }
        } else if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            KeyguardService$$ExternalSyntheticOutline0.m(systemIntValue, "getAutoBrightness, ai brightness length is incorrect, faceFillScreenBrightness=", "KeyguardFaceUnlockFillLightCtrl-->", "SystemUi--Keyguard");
        }
        return 0.0f;
    }

    private final float getScreenBrightness() {
        int brightnessMode = QsSettingsValueProxy.Companion.getBrightnessMode(this.mContext);
        FaceAuthUiEvent faceStartType = this.keyguardFaceUnlockHelper.getFaceStartType();
        if (brightnessMode == 1 && (faceStartType == FaceAuthUiEvent.FACE_AUTH_TRIGGERED_SCREEN_ON || faceStartType == FaceAuthUiEvent.FACE_AUTH_TRIGGERED_GESTURE_DOUBLE_TAP_SCREEN || faceStartType == FaceAuthUiEvent.FACE_AUTH_TRIGGERED_GESTURE_HAND_UP || faceStartType == FaceAuthUiEvent.FACE_AUTH_TRIGGERED_GESTURE_LIFT_HAND)) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Log.d("SystemUi--Keyguard", "KeyguardFaceUnlockFillLightCtrl-->getScreenBrightness, auto screen brightness");
            }
            return getAutoBrightness();
        }
        float systemIntValue = MultiUserContentHelper.Companion.getSystemIntValue(this.mContext, "screen_brightness", 0, -2) / 255.0f;
        if (systemIntValue > 1.0f) {
            return 1.0f;
        }
        return systemIntValue;
    }

    private final boolean getSupportFaceUnlock() {
        KeyguardFeatureOption.INSTANCE.getClass();
        return KeyguardFeatureOption.isSupportFaceUnlock() || OpUtils.isUseOpFacelock();
    }

    private final void setFaceFillLightState(boolean z) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        try {
            Method method = this.mMethodCustomizedFlags;
            if (method != null) {
                method.invoke(this.sensorManager, 0, Integer.valueOf(z ? 1 : 0));
            }
        } catch (Exception unused) {
        }
    }

    public final ValueAnimator getBrightnessAnim(float f, float f2) {
        final ContentResolver contentResolver;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f, f2);
        valueAnimatorOfFloat.setDuration(1000L);
        valueAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat.addUpdateListener(anonymousClass1);
        FlavorOneFeatureOption flavorOneFeatureOption = FlavorOneFeatureOption.INSTANCE;
        flavorOneFeatureOption.getClass();
        if (FlavorOneFeatureOption.isFlavorOneDevice() && flavorOneFeatureOption.getSIsBrightnessUxSupport() && (contentResolver = this.mContext.getContentResolver()) != null) {
            valueAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.oplus.systemui.biometrics.face.filllight.KeyguardFaceUnlockFillLightCtrl$getBrightnessAnim$2$1
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    super.onAnimationEnd(animator);
                    Util.setBrightnessUx(contentResolver, false);
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animator) {
                    super.onAnimationStart(animator);
                    Util.setBrightnessUx(contentResolver, true);
                }
            });
        }
        return valueAnimatorOfFloat;
    }

    public final boolean isFaceFillLightPossible() {
        if (!this.keyguardUpdateMonitor.isFaceEnrolled()) {
            return false;
        }
        FaceSwitchHelper faceSwitchHelper = this.mFaceSwitchHelper;
        return faceSwitchHelper.mFaceUnlockEnable && faceSwitchHelper.mFaceUnlockFillLightEnable;
    }

    public final boolean isPalmFillLightPossible() {
        return this.oplusFlavorManager.getPalmUnlockController().isPalmUnlockFillLightValid();
    }

    public final boolean isShow() {
        if (getSupportFaceUnlock() && this.mView != null) {
            return this.mShowFillLight;
        }
        return false;
    }

    public final void onScreenTurnedOff() {
        if (this.keyguardFaceUnlockHelper.getPowerOn()) {
            return;
        }
        unregisterSensorListener();
        if (isShow()) {
            stopFillLightControl();
        }
    }

    public final void startListeningFillLight() {
        if (this.mView != null && getSupportFaceUnlock()) {
            if (isFaceFillLightPossible() || isPalmFillLightPossible()) {
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                    Log.d("SystemUi--Keyguard", "KeyguardFaceUnlockFillLightCtrl-->start listening fill light");
                }
                OplusUiOffloadThread companion = OplusUiOffloadThread.Companion.getInstance();
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(5);
                anonymousClass2.this$0 = this;
                VarHandle.storeStoreFence();
                companion.runOnSubThread(anonymousClass2);
                this.configurationController.addCallback(this.mConfigurationListener);
                Configuration configuration = this.mContext.getResources().getConfiguration();
                if (configuration != null) {
                    this.mCurrentOrientation = configuration.orientation;
                }
            }
        }
    }

    public final void stopFillLightControl() {
        if (this.mView != null && getSupportFaceUnlock()) {
            if (isFaceFillLightPossible() || isPalmFillLightPossible() || this.mFillLightState == 1) {
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                    Log.d("SystemUi--Keyguard", "KeyguardFaceUnlockFillLightCtrl-->stopFillLightControl");
                }
                this.mFillLightState = 0;
                unregisterSensorListener();
                this.configurationController.removeCallback(this.mConfigurationListener);
                if (SystemUIThreadUtil.getMainHandler().hasCallbacks(this.mUpdateRunnable)) {
                    return;
                }
                SystemUIThreadUtil.runOnUiThreadAtFront(this.mUpdateRunnable);
            }
        }
    }

    public final void unregisterSensorListener() {
        OplusUiOffloadThread companion = OplusUiOffloadThread.Companion.getInstance();
        AnonymousClass2 anonymousClass2 = new AnonymousClass2(6);
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        companion.runOnSubThread(anonymousClass2);
    }

    public final void updateFillLightTargetBrightness(boolean z) {
        KeyguardFeatureOption.INSTANCE.getClass();
        if (KeyguardFeatureOption.isExponentialBrightnessMode() || KeyguardFeatureOption.isExtendBrightnessMode() || KeyguardFeatureOption.isDisplayBrightnessMode()) {
            this.mTargetBrightness = z ? 0.345f : isEnableGammaCurve ? 0.425f : 0.4f;
        }
    }

    public final void updateParamSizeWithDisplaySize() {
        Point point = new Point();
        this.mContext.getDisplay().getRealSize(point);
        int i = point.x;
        int i2 = point.y;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", OplusKeyguardSimInputViewController$$ExternalSyntheticOutline0.m("updateParamSizeWithDisplaySize getRealSize, displayWidth:", i, i2, ", displayHeight:", "KeyguardFaceUnlockFillLightCtrl-->"));
        }
        if (!this.mSupportRotation) {
            FeatureOption.INSTANCE.getClass();
            if (!FeatureOption.isFoldDevice() && i > i2) {
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                    Log.d("SystemUi--Keyguard", "KeyguardFaceUnlockFillLightCtrl-->updateParamSizeWithDisplaySize correct width/heihgt when not support rotation");
                }
                WindowManager.LayoutParams layoutParams = this.mParams;
                if (layoutParams != null) {
                    layoutParams.width = i2;
                }
                if (layoutParams != null) {
                    layoutParams.height = i;
                    return;
                }
                return;
            }
        }
        WindowManager.LayoutParams layoutParams2 = this.mParams;
        if (layoutParams2 != null) {
            layoutParams2.width = i;
        }
        if (layoutParams2 != null) {
            layoutParams2.height = i2;
        }
    }
}
