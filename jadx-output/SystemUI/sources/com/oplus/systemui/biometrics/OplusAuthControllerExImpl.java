package com.oplus.systemui.biometrics;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.hardware.face.FaceSensorPropertiesInternal;
import android.hardware.fingerprint.FingerprintSensorPropertiesInternal;
import android.os.Handler;
import android.os.UserHandle;
import android.util.SparseBooleanArray;
import android.view.ContextThemeWrapper;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.View;
import android.view.WindowManager;
import android.widget.TextView;
import com.android.systemui.R;
import com.android.systemui.biometrics.AuthContainerView;
import com.android.systemui.biometrics.OplusAuthControllerEx;
import com.android.systemui.biometrics.Utils;
import com.android.systemui.settings.UserTracker;
import com.coui.appcompat.theme.COUIThemeOverlay;
import com.heytap.accessory.constant.AFConstants;
import com.oplus.keyguard.OplusKeyguardVibratorHelper;
import com.oplus.systemui.common.flavor.OplusFlavorManager;
import com.oplus.systemui.common.helper.ResponsiveUIModelHelper;
import com.oplus.systemui.subdisplay.OplusSubDisplayUtils;
import com.oplus.systemui.toast.OplusSystemUIToast;
import com.oplus.systemui.toast.OplusToastFactory;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import kotlin.text.StringsKt__StringsJVMKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusAuthControllerExImpl extends OplusAuthControllerEx {
    public static final Companion Companion = new Companion();
    private static final String SYSTEM_UI_PACKAGE_NAME = "com.android.systemui";
    private final Lazy flavorManagerLazy;
    private Runnable mStateRunnable;
    private final Lazy oplusKeyguardVibratorHelperLazy;
    private final OplusToastFactory toastFactory;
    private final UserTracker userTracker;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.biometrics.OplusAuthControllerExImpl$onStateChanged$2, reason: invalid class name */
    /* loaded from: classes8.dex */
    public final class AnonymousClass2 implements Runnable {
        public /* synthetic */ OplusAuthControllerExImpl this$0;

        @Override // java.lang.Runnable
        public final void run() {
        }
    }

    public OplusAuthControllerExImpl(Lazy lazy, OplusToastFactory oplusToastFactory, UserTracker userTracker, Lazy lazy2) {
        this.oplusKeyguardVibratorHelperLazy = lazy;
        this.toastFactory = oplusToastFactory;
        this.userTracker = userTracker;
        this.flavorManagerLazy = lazy2;
    }

    @Override // com.android.systemui.biometrics.OplusAuthControllerEx
    public Context createDialogContext(Context context) {
        ContextThemeWrapper contextThemeWrapper;
        OplusSubDisplayUtils.Companion companion = OplusSubDisplayUtils.Companion;
        if (companion.getInstance(context).getSubDisplayShow()) {
            Context subDisplayContext = companion.getInstance(context).getSubDisplayContext();
            if (subDisplayContext != null) {
                context = subDisplayContext;
            }
            contextThemeWrapper = new ContextThemeWrapper(context, R.style.Oplus_Theme_SubBiometricDialog);
        } else {
            contextThemeWrapper = new ContextThemeWrapper(context, R.style.Oplus_Theme_BiometricDialog);
        }
        COUIThemeOverlay.getInstance().applyThemeOverlays(contextThemeWrapper);
        return contextThemeWrapper;
    }

    @Override // com.android.systemui.biometrics.OplusAuthControllerEx
    public void handleFaceEnrollmentsChanged(int i, int i2, SparseBooleanArray sparseBooleanArray) {
        ((OplusFlavorManager) this.flavorManagerLazy.get()).getPalmUnlockController().handleFaceEnrollmentsChanged(i, sparseBooleanArray);
    }

    @Override // com.android.systemui.biometrics.OplusAuthControllerEx
    public boolean handleOnBiometricError(AuthContainerView authContainerView, int i, String str, boolean z) {
        boolean z2 = false;
        if ("com.android.systemui".equals(authContainerView.getOpPackageName()) && i == 17) {
            FingerprintSensorPropertiesInternal fingerprintSensorPropertiesInternalFindFirstSensorProperties = Utils.findFirstSensorProperties(authContainerView.mFpProps, authContainerView.mConfig.mSensorIds);
            int i2 = fingerprintSensorPropertiesInternalFindFirstSensorProperties != null ? fingerprintSensorPropertiesInternalFindFirstSensorProperties.sensorId : -1;
            FaceSensorPropertiesInternal faceSensorPropertiesInternalFindFirstSensorProperties = Utils.findFirstSensorProperties(authContainerView.mFaceProps, authContainerView.mConfig.mSensorIds);
            int[] iArr = {faceSensorPropertiesInternalFindFirstSensorProperties != null ? faceSensorPropertiesInternalFindFirstSensorProperties.sensorId : -1, i2};
            if (z) {
                z2 = true;
                if (iArr[0] != -1 && iArr[1] == -1) {
                    authContainerView.animateToCredentialUI();
                    return true;
                }
                authContainerView.onAuthenticationFailed(8, str);
            }
        }
        return z2;
    }

    @Override // com.android.systemui.biometrics.OplusAuthControllerEx
    public void handleSystemKey(KeyEvent keyEvent, AuthContainerView authContainerView, Context context, Handler handler) {
        Configuration configuration;
        Context contextCreateWindowContext;
        if (keyEvent.getKeyCode() != 26 || authContainerView == null) {
            return;
        }
        OplusSubDisplayUtils.Companion companion = OplusSubDisplayUtils.Companion;
        if (companion.getInstance(context).getSubDisplayShow()) {
            Resources resources = context.getResources();
            Context subDisplayContext = companion.getInstance(context).getSubDisplayContext();
            Object systemService = (subDisplayContext == null || (contextCreateWindowContext = subDisplayContext.createWindowContext(2020, null)) == null) ? null : contextCreateWindowContext.getSystemService("window");
            WindowManager windowManager = systemService instanceof WindowManager ? (WindowManager) systemService : null;
            String string = resources != null ? resources.getString(R.string.biometric_fingerprint_power_hit_tip) : null;
            if (resources == null || (configuration = resources.getConfiguration()) == null) {
                return;
            }
            OplusSystemUIToast oplusSystemUIToastCreateToast = this.toastFactory.createToast(subDisplayContext, string, context.getPackageName(), UserHandle.myUserId(), configuration.orientation, new ResponsiveUIModelHelper());
            View view = oplusSystemUIToastCreateToast.getView();
            TextView textView = (TextView) view.findViewById(R.id.text);
            if (textView != null) {
                textView.setMaxLines(3);
            }
            WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
            layoutParams.height = -2;
            layoutParams.width = -2;
            layoutParams.format = -3;
            layoutParams.type = 2020;
            layoutParams.flags = 152;
            layoutParams.y = oplusSystemUIToastCreateToast.getYOffset().intValue();
            int absoluteGravity = Gravity.getAbsoluteGravity(oplusSystemUIToastCreateToast.getGravity().intValue(), resources.getConfiguration().getLayoutDirection());
            layoutParams.gravity = absoluteGravity;
            if ((absoluteGravity & 7) == 7) {
                layoutParams.horizontalWeight = 1.0f;
            }
            if ((absoluteGravity & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT) == 112) {
                layoutParams.verticalWeight = 1.0f;
            }
            oplusSystemUIToastCreateToast.startInAnimation();
            if (windowManager != null) {
                windowManager.addView(view, layoutParams);
            }
            OplusAuthControllerExImpl$showSubToast$1 oplusAuthControllerExImpl$showSubToast$1 = new OplusAuthControllerExImpl$showSubToast$1();
            oplusAuthControllerExImpl$showSubToast$1.$systemUIToast = oplusSystemUIToastCreateToast;
            oplusAuthControllerExImpl$showSubToast$1.$wm = windowManager;
            oplusAuthControllerExImpl$showSubToast$1.$toastView = view;
            VarHandle.storeStoreFence();
            handler.postDelayed(oplusAuthControllerExImpl$showSubToast$1, 3500L);
        }
    }

    @Override // com.android.systemui.biometrics.OplusAuthControllerEx
    public boolean handleVibrateError(String str) {
        if (!StringsKt__StringsJVMKt.contentEquals("com.android.systemui", str)) {
            return true;
        }
        ((OplusKeyguardVibratorHelper) this.oplusKeyguardVibratorHelperLazy.get()).vibrateLongWhenVerifyFail();
        return true;
    }

    @Override // com.android.systemui.biometrics.OplusAuthControllerEx
    public boolean handleVibrateSuccess(String str) {
        if (!StringsKt__StringsJVMKt.contentEquals("com.android.systemui", str)) {
            return true;
        }
        ((OplusKeyguardVibratorHelper) this.oplusKeyguardVibratorHelperLazy.get()).vibrateShortWhenVerify();
        return true;
    }

    @Override // com.android.systemui.biometrics.OplusAuthControllerEx
    public final boolean isPalmEnrolled(int i) {
        return ((OplusFlavorManager) this.flavorManagerLazy.get()).getPalmUnlockController().isPalmEnrolled(i);
    }

    @Override // com.android.systemui.biometrics.OplusAuthControllerEx
    public void onFaceStateChanged(int i, SparseBooleanArray sparseBooleanArray) {
        ((OplusFlavorManager) this.flavorManagerLazy.get()).getPalmUnlockController().handleFaceEnrollmentsChanged(this.userTracker.getUserId(), sparseBooleanArray);
    }

    @Override // com.android.systemui.biometrics.OplusAuthControllerEx
    public void onStateChanged(int i, Handler handler) {
        Runnable runnable = this.mStateRunnable;
        if (runnable != null) {
            handler.removeCallbacks(runnable);
            this.mStateRunnable = null;
        }
        if (i == 0) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2();
            anonymousClass2.this$0 = this;
            VarHandle.storeStoreFence();
            this.mStateRunnable = anonymousClass2;
            handler.postDelayed(anonymousClass2, 500L);
        }
    }
}
