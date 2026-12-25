package com.oplus.keyguard.security.view;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.SystemProperties;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import androidx.asynclayoutinflater.view.AsyncLayoutInflater;
import com.android.internal.widget.LockPatternUtils;
import com.android.keyguard.EmergencyButton;
import com.android.keyguard.EmergencyButtonController;
import com.android.keyguard.KeyguardInputView;
import com.android.keyguard.KeyguardInputViewController;
import com.android.keyguard.KeyguardMessageAreaController;
import com.android.keyguard.KeyguardSecurityCallback;
import com.android.keyguard.KeyguardSecurityModel;
import com.android.keyguard.KeyguardSecurityViewFlipper;
import com.android.keyguard.KeyguardSecurityViewFlipperController;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.KeyguardViewController;
import com.android.keyguard.OplusKeyguardSecurityViewFlipperControllerEx;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.android.systemui.bouncer.ui.helper.BouncerHapticPlayer;
import com.android.systemui.classifier.FalsingCollector;
import com.android.systemui.flags.FeatureFlags;
import com.android.systemui.keyguard.KeyguardUnlockAnimationController;
import com.android.systemui.user.domain.interactor.SelectedUserInteractor;
import com.android.systemui.util.concurrency.DelayableExecutor;
import com.oplus.keyguard.security.OplusKeyguardSecurityModel;
import com.oplus.keyguard.security.view.OplusKgdLockdeadMsgViewController;
import com.oplus.keyguard.utils.KeyguardUtils;
import com.oplus.systemui.keyguard.OplusExtPromptController;
import com.oplus.systemui.keyguard.telephony.SimStateHelper;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.feature.KeyguardFeatureOption;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public class OplusKeyguardSecurityViewFlipperControllerExImpl extends OplusKeyguardSecurityViewFlipperControllerEx {
    public static final Companion Companion = new Companion();
    private static final String PASSWORD_DIAL_ENABLED_PROPERTY = "enable.systemui.passworddial";
    public static final String TAG = "OplusKeyguardSecurityViewFlipperControllerExImpl";
    private AsyncLayoutInflater asyncLayoutInflater;
    private final BouncerHapticPlayer bouncerHapticPlayer;
    private final Context context;
    private final Lazy keyguardSecurityViewControllerFactory;
    private final Lazy keyguardUnlockAnimationController;
    private final Lazy keyguardUpdateMonitor;
    private final Lazy keyguardVerifyManagerLazy;
    private final LockPatternUtils lockPatternUtils;
    private final Lazy oplusBiometricAuthControllerLazy;
    private final OplusExtPromptController oplusExtPromptController;
    private final Lazy oplusKeyguardVibratorHelperLazy;
    private final Map<KeyguardSecurityModel.SecurityMode, List<KeyguardSecurityViewFlipperController.OnViewInflatedCallback>> securityViewPendingInflatedCallbackMap = new LinkedHashMap();
    private final SelectedUserInteractor selectedUserInteractor;
    private final Lazy statusBarKeyguardViewManagerLazy;
    private final Lazy switchUserUtilLazy;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    /* renamed from: $r8$lambda$nLpLiXiqrvlSb3SGWw2pnMi-3m8, reason: not valid java name */
    public static Unit m10078$r8$lambda$nLpLiXiqrvlSb3SGWw2pnMi3m8(OplusKeyguardSecurityViewFlipperControllerExImpl oplusKeyguardSecurityViewFlipperControllerExImpl, KeyguardSecurityModel.SecurityMode securityMode, KeyguardSecurityViewFlipperController keyguardSecurityViewFlipperController, KeyguardSecurityCallback keyguardSecurityCallback, View view) {
        KeyguardSecurityModel.SecurityMode securityMode2;
        KeyguardUnlockAnimationController keyguardUnlockAnimationController;
        List<KeyguardSecurityViewFlipperController.OnViewInflatedCallback> listRemove = oplusKeyguardSecurityViewFlipperControllerExImpl.securityViewPendingInflatedCallbackMap.remove(securityMode);
        if (listRemove == null) {
            KgdLogUtil.e(TAG, "onInflateFinished: Pending inflated data remove failed");
            listRemove = null;
        }
        if (!(view instanceof KeyguardInputView)) {
            KgdLogUtil.e(TAG, "onInflateFinished: Inflate security view error");
            return Unit.INSTANCE;
        }
        KeyguardSecurityModel.SecurityMode securityMode3 = KeyguardSecurityModel.SecurityMode.SimPuk;
        KeyguardSecurityModel.SecurityMode securityMode4 = KeyguardSecurityModel.SecurityMode.SimPin;
        if ((securityMode == securityMode4 || securityMode == securityMode3) && (securityMode2 = SimStateHelper.Companion.getInstance(oplusKeyguardSecurityViewFlipperControllerExImpl.context).getSecurityMode()) != securityMode4 && securityMode2 != securityMode3) {
            KgdLogUtil.w(TAG, "onInflateFinished: discard stale " + securityMode + " view, currentSimSecurityMode=" + securityMode2);
            return Unit.INSTANCE;
        }
        KeyguardUpdateMonitor keyguardUpdateMonitor = (KeyguardUpdateMonitor) oplusKeyguardSecurityViewFlipperControllerExImpl.keyguardUpdateMonitor.get();
        if (keyguardUpdateMonitor != null && keyguardUpdateMonitor.getIsFaceAuthenticated() && (keyguardUnlockAnimationController = (KeyguardUnlockAnimationController) oplusKeyguardSecurityViewFlipperControllerExImpl.keyguardUnlockAnimationController.get()) != null && keyguardUnlockAnimationController.getPlayingCannedUnlockAnimation()) {
            KgdLogUtil.w(TAG, "onInflateFinished, face is authenticated and is unlocking");
            return Unit.INSTANCE;
        }
        OplusKgdLockdeadMsgViewController.Companion companion = OplusKgdLockdeadMsgViewController.Companion;
        if (companion.shouldShowLockDeadMsgView(securityMode, oplusKeyguardSecurityViewFlipperControllerExImpl.context)) {
            KgdLogUtil.i(TAG, "show customized lock remote view");
            companion.getInstance(oplusKeyguardSecurityViewFlipperControllerExImpl.context).attachLockDeadView((ViewGroup) view);
        }
        keyguardSecurityViewFlipperController.getView().addView(view);
        KeyguardInputViewController keyguardInputViewControllerCreate = ((KeyguardInputViewController.Factory) oplusKeyguardSecurityViewFlipperControllerExImpl.keyguardSecurityViewControllerFactory.get()).create((KeyguardInputView) view, securityMode, keyguardSecurityCallback, oplusKeyguardSecurityViewFlipperControllerExImpl);
        keyguardInputViewControllerCreate.init();
        keyguardSecurityViewFlipperController.mChildren.add(keyguardInputViewControllerCreate);
        if (listRemove != null) {
            Iterator<T> it = listRemove.iterator();
            while (it.hasNext()) {
                ((KeyguardSecurityViewFlipperController.OnViewInflatedCallback) it.next()).onViewInflated(keyguardInputViewControllerCreate);
            }
        }
        return Unit.INSTANCE;
    }

    public OplusKeyguardSecurityViewFlipperControllerExImpl(Context context, LockPatternUtils lockPatternUtils, Lazy lazy, Lazy lazy2, Lazy lazy3, Lazy lazy4, Lazy lazy5, OplusExtPromptController oplusExtPromptController, SelectedUserInteractor selectedUserInteractor, BouncerHapticPlayer bouncerHapticPlayer, Lazy lazy6, Lazy lazy7, Lazy lazy8) {
        this.context = context;
        this.lockPatternUtils = lockPatternUtils;
        this.keyguardVerifyManagerLazy = lazy;
        this.oplusBiometricAuthControllerLazy = lazy2;
        this.switchUserUtilLazy = lazy3;
        this.oplusKeyguardVibratorHelperLazy = lazy4;
        this.statusBarKeyguardViewManagerLazy = lazy5;
        this.oplusExtPromptController = oplusExtPromptController;
        this.selectedUserInteractor = selectedUserInteractor;
        this.bouncerHapticPlayer = bouncerHapticPlayer;
        this.keyguardSecurityViewControllerFactory = lazy6;
        this.keyguardUpdateMonitor = lazy7;
        this.keyguardUnlockAnimationController = lazy8;
    }

    private final ContextThemeWrapper getLayoutInflaterWrapper() {
        Configuration configuration = new Configuration(this.context.getResources().getConfiguration());
        configuration.densityDpi = KeyguardUtils.Companion.getInitialDisplayDensity();
        return new ContextThemeWrapper(this.context.createConfigurationContext(configuration), R.style.keyguard_security_view);
    }

    public static boolean isPasswordDialEnabled() {
        if (!SystemProperties.getBoolean(PASSWORD_DIAL_ENABLED_PROPERTY, true)) {
            KgdLogUtil.i(TAG, "propertiesEnable=false");
            return false;
        }
        KeyguardFeatureOption.INSTANCE.getClass();
        boolean z = KeyguardFeatureOption.isPasswordDialEnabled;
        OplusLockIconView$$ExternalSyntheticOutline0.m5137m("KeyguardFeatureOption.isPasswordDialEnabled=", TAG, z);
        return z;
    }

    @Override // com.android.keyguard.OplusKeyguardSecurityViewFlipperControllerEx
    public final void clear() {
        this.asyncLayoutInflater = null;
    }

    @Override // com.android.keyguard.OplusKeyguardSecurityViewFlipperControllerEx
    public KeyguardInputViewController createKeyguardInputViewController(KeyguardInputView keyguardInputView, KeyguardUpdateMonitor keyguardUpdateMonitor, KeyguardSecurityModel.SecurityMode securityMode, LockPatternUtils lockPatternUtils, KeyguardSecurityCallback keyguardSecurityCallback, InputMethodManager inputMethodManager, DelayableExecutor delayableExecutor, Resources resources, FalsingCollector falsingCollector, KeyguardViewController keyguardViewController, EmergencyButtonController.Factory factory, KeyguardMessageAreaController.Factory factory2, KeyguardInputViewController.Factory factory3, FeatureFlags featureFlags) {
        EmergencyButton emergencyButton = securityMode != KeyguardSecurityModel.SecurityMode.LOCK_DEAD ? (EmergencyButton) keyguardInputView.findViewById(R.id.kgd_security_emergency_button) : null;
        EmergencyButtonController emergencyButtonControllerCreate = factory.create(emergencyButton);
        KgdLogUtil.i(TAG, "createKeyguardInputViewController emergencyButtonController: " + emergencyButtonControllerCreate + ", emergencyButton: " + emergencyButton + ", keyguardInputView: " + keyguardInputView);
        if (keyguardInputView instanceof OplusKeyguardLockDeadPasswordView) {
            return new OplusKeyguardLockDeadPasswordViewController((OplusKeyguardLockDeadPasswordView) keyguardInputView, securityMode, keyguardSecurityCallback, lockPatternUtils, keyguardUpdateMonitor, falsingCollector, emergencyButtonControllerCreate, factory2, this.keyguardVerifyManagerLazy, this.oplusBiometricAuthControllerLazy, this.switchUserUtilLazy, this.oplusKeyguardVibratorHelperLazy, this.statusBarKeyguardViewManagerLazy, featureFlags, this.selectedUserInteractor, this.bouncerHapticPlayer);
        }
        if (keyguardInputView instanceof OplusKeyguardLockDeadPatternView) {
            return new OplusKeyguardLockDeadPatternViewController((OplusKeyguardLockDeadPatternView) keyguardInputView, securityMode, keyguardSecurityCallback, lockPatternUtils, keyguardUpdateMonitor, falsingCollector, emergencyButtonControllerCreate, factory2, this.keyguardVerifyManagerLazy, this.oplusBiometricAuthControllerLazy, this.switchUserUtilLazy, this.oplusKeyguardVibratorHelperLazy, this.statusBarKeyguardViewManagerLazy, featureFlags, this.selectedUserInteractor, this.bouncerHapticPlayer);
        }
        if (keyguardInputView instanceof OplusKeyguardPatternView) {
            OplusKeyguardPatternViewController oplusKeyguardPatternViewController = new OplusKeyguardPatternViewController((OplusKeyguardPatternView) keyguardInputView, securityMode, keyguardSecurityCallback, lockPatternUtils, keyguardUpdateMonitor, falsingCollector, emergencyButtonControllerCreate, factory2, this.keyguardVerifyManagerLazy, this.oplusBiometricAuthControllerLazy, this.switchUserUtilLazy, this.oplusKeyguardVibratorHelperLazy, this.statusBarKeyguardViewManagerLazy, featureFlags, this.selectedUserInteractor, this.bouncerHapticPlayer);
            oplusKeyguardPatternViewController.setExtPromptController(this.oplusExtPromptController);
            return oplusKeyguardPatternViewController;
        }
        if (keyguardInputView instanceof OplusKeyguardPasswordView) {
            OplusKeyguardPasswordViewController oplusKeyguardPasswordViewController = new OplusKeyguardPasswordViewController((OplusKeyguardPasswordView) keyguardInputView, securityMode, keyguardSecurityCallback, lockPatternUtils, keyguardUpdateMonitor, falsingCollector, emergencyButtonControllerCreate, factory.create((EmergencyButton) keyguardInputView.findViewById(R.id.password_navigation_emergency_button)), factory2, this.keyguardVerifyManagerLazy, this.oplusBiometricAuthControllerLazy, this.switchUserUtilLazy, this.oplusKeyguardVibratorHelperLazy, this.statusBarKeyguardViewManagerLazy, featureFlags, this.selectedUserInteractor, this.bouncerHapticPlayer);
            oplusKeyguardPasswordViewController.setExtPromptController(this.oplusExtPromptController);
            return oplusKeyguardPasswordViewController;
        }
        if (keyguardInputView instanceof OplusKeyguardPinView) {
            OplusKeyguardPinViewController oplusKeyguardPinViewController = new OplusKeyguardPinViewController((OplusKeyguardPinView) keyguardInputView, securityMode, keyguardSecurityCallback, lockPatternUtils, keyguardUpdateMonitor, falsingCollector, emergencyButtonControllerCreate, factory2, this.keyguardVerifyManagerLazy, this.oplusBiometricAuthControllerLazy, this.switchUserUtilLazy, this.oplusKeyguardVibratorHelperLazy, this.statusBarKeyguardViewManagerLazy, featureFlags, this.selectedUserInteractor, this.bouncerHapticPlayer);
            oplusKeyguardPinViewController.setExtPromptController(this.oplusExtPromptController);
            return oplusKeyguardPinViewController;
        }
        if (keyguardInputView instanceof OplusKeyguardSimPinView) {
            return new OplusKeyguardSimPinViewController((OplusKeyguardSimPinView) keyguardInputView, securityMode, keyguardSecurityCallback, lockPatternUtils, keyguardUpdateMonitor, falsingCollector, emergencyButtonControllerCreate, factory2, this.keyguardVerifyManagerLazy, this.oplusBiometricAuthControllerLazy, this.switchUserUtilLazy, this.oplusKeyguardVibratorHelperLazy, this.statusBarKeyguardViewManagerLazy, featureFlags, this.selectedUserInteractor, this.bouncerHapticPlayer);
        }
        if (keyguardInputView instanceof OplusKeyguardSimPukView) {
            return new OplusKeyguardSimPukViewController((OplusKeyguardSimPukView) keyguardInputView, securityMode, keyguardSecurityCallback, lockPatternUtils, keyguardUpdateMonitor, falsingCollector, emergencyButtonControllerCreate, factory2, this.keyguardVerifyManagerLazy, this.oplusBiometricAuthControllerLazy, this.switchUserUtilLazy, this.oplusKeyguardVibratorHelperLazy, this.statusBarKeyguardViewManagerLazy, featureFlags, this.selectedUserInteractor, this.bouncerHapticPlayer);
        }
        if (keyguardInputView instanceof OplusKeyguardStudyPinView) {
            return new OplusKeyguardStudyPinViewController((OplusKeyguardStudyPinView) keyguardInputView, securityMode, keyguardSecurityCallback, lockPatternUtils, keyguardUpdateMonitor, falsingCollector, emergencyButtonControllerCreate, factory2, this.keyguardVerifyManagerLazy, this.oplusBiometricAuthControllerLazy, this.switchUserUtilLazy, this.oplusKeyguardVibratorHelperLazy, this.statusBarKeyguardViewManagerLazy, featureFlags, this.selectedUserInteractor, this.bouncerHapticPlayer);
        }
        if (keyguardInputView instanceof OplusKeyguardFixedPinView) {
            OplusKeyguardFixedPinViewController oplusKeyguardFixedPinViewController = new OplusKeyguardFixedPinViewController((OplusKeyguardFixedPinView) keyguardInputView, securityMode, keyguardSecurityCallback, lockPatternUtils, keyguardUpdateMonitor, falsingCollector, emergencyButtonControllerCreate, factory2, this.keyguardVerifyManagerLazy, this.oplusBiometricAuthControllerLazy, this.switchUserUtilLazy, this.oplusKeyguardVibratorHelperLazy, this.statusBarKeyguardViewManagerLazy, featureFlags, this.selectedUserInteractor, this.bouncerHapticPlayer);
            oplusKeyguardFixedPinViewController.setExtPromptController(this.oplusExtPromptController);
            return oplusKeyguardFixedPinViewController;
        }
        if (!(keyguardInputView instanceof OplusKeyguardSecureLockDeviceView)) {
            return null;
        }
        OplusKeyguardSecureLockDeviceViewController oplusKeyguardSecureLockDeviceViewController = new OplusKeyguardSecureLockDeviceViewController((OplusKeyguardSecureLockDeviceView) keyguardInputView, securityMode, keyguardSecurityCallback, lockPatternUtils, keyguardUpdateMonitor, falsingCollector, emergencyButtonControllerCreate, factory2, this.keyguardVerifyManagerLazy, this.oplusBiometricAuthControllerLazy, this.switchUserUtilLazy, this.oplusKeyguardVibratorHelperLazy, this.statusBarKeyguardViewManagerLazy, featureFlags, this.selectedUserInteractor, this.bouncerHapticPlayer);
        oplusKeyguardSecureLockDeviceViewController.setExtPromptController(this.oplusExtPromptController);
        return oplusKeyguardSecureLockDeviceViewController;
    }

    @Override // com.android.keyguard.OplusKeyguardSecurityViewFlipperControllerEx
    public boolean getOrAsyncInflateSecurityView(KeyguardSecurityModel.SecurityMode securityMode, KeyguardSecurityCallback keyguardSecurityCallback, KeyguardSecurityViewFlipperController.OnViewInflatedCallback onViewInflatedCallback) throws InterruptedException {
        int i;
        Object next;
        KeyguardSecurityViewFlipperController base = getBase();
        if (base != null) {
            switch (securityMode.ordinal()) {
                case 2:
                    i = R.layout.kgd_security_pattern_view_layout;
                    break;
                case 3:
                    i = R.layout.kgd_security_password_view_layout;
                    break;
                case 4:
                    if (!isPasswordDialEnabled()) {
                        i = R.layout.kgd_security_numeric_lockview_layout;
                        break;
                    } else {
                        i = R.layout.kgd_security_numeric_view_layout;
                        break;
                    }
                case 5:
                    if (!isPasswordDialEnabled()) {
                        i = R.layout.kgd_security_sim_pin_view_layout;
                        break;
                    } else {
                        i = R.layout.kgd_security_sim_pin_password_dial_view_layout;
                        break;
                    }
                case 6:
                    if (!isPasswordDialEnabled()) {
                        i = R.layout.kgd_security_sim_puk_view_layout;
                        break;
                    } else {
                        i = R.layout.kgd_security_sim_puk_password_dial_view_layout;
                        break;
                    }
                case 7:
                    if (!isPasswordDialEnabled()) {
                        i = R.layout.kgd_security_pin_lockview_layout;
                        break;
                    } else {
                        i = R.layout.kgd_security_pin_view_layout;
                        break;
                    }
                case 8:
                    if (!isPasswordDialEnabled()) {
                        i = R.layout.kgd_security_pin_six_lockview_layout;
                        break;
                    } else {
                        i = R.layout.kgd_security_pin_six_view_layout;
                        break;
                    }
                case 9:
                    if (OplusKeyguardSecurityModel.INSTANCE.getDeviceSecurityMode(this.context, this.lockPatternUtils) != KeyguardSecurityModel.SecurityMode.Pattern) {
                        i = R.layout.kgd_security_lockdead_password_view_layout;
                        break;
                    } else {
                        i = R.layout.kgd_security_lockdead_pattern_view_layout;
                        break;
                    }
                case 10:
                    if (!isPasswordDialEnabled()) {
                        i = R.layout.kgd_study_security_pin_six_view_layout;
                        break;
                    } else {
                        i = R.layout.kgd_study_security_pin_six_password_dial_view_layout;
                        break;
                    }
                case 11:
                    i = R.layout.kgd_security_secure_lock_device_biometric_auth_view;
                    break;
                default:
                    i = 0;
                    break;
            }
            if (i != 0) {
                List<KeyguardSecurityViewFlipperController.OnViewInflatedCallback> list = this.securityViewPendingInflatedCallbackMap.get(securityMode);
                if (list == null) {
                    Iterator it = base.mChildren.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            if (((KeyguardInputViewController) next).getSecurityMode() == securityMode) {
                            }
                        } else {
                            next = null;
                        }
                    }
                    KeyguardInputViewController keyguardInputViewController = (KeyguardInputViewController) next;
                    if (keyguardInputViewController == null) {
                        ArrayList arrayList = new ArrayList();
                        if (onViewInflatedCallback != null) {
                            arrayList.add(onViewInflatedCallback);
                        }
                        this.securityViewPendingInflatedCallbackMap.put(securityMode, arrayList);
                        OplusKeyguardSecurityViewFlipperControllerExImpl$$ExternalSyntheticLambda0 oplusKeyguardSecurityViewFlipperControllerExImpl$$ExternalSyntheticLambda0 = new OplusKeyguardSecurityViewFlipperControllerExImpl$$ExternalSyntheticLambda0();
                        oplusKeyguardSecurityViewFlipperControllerExImpl$$ExternalSyntheticLambda0.f$0 = this;
                        oplusKeyguardSecurityViewFlipperControllerExImpl$$ExternalSyntheticLambda0.f$1 = securityMode;
                        oplusKeyguardSecurityViewFlipperControllerExImpl$$ExternalSyntheticLambda0.f$2 = base;
                        oplusKeyguardSecurityViewFlipperControllerExImpl$$ExternalSyntheticLambda0.f$3 = keyguardSecurityCallback;
                        VarHandle.storeStoreFence();
                        AsyncLayoutInflater asyncLayoutInflaterMakeNewAsyncLayoutInflater = this.asyncLayoutInflater;
                        if (asyncLayoutInflaterMakeNewAsyncLayoutInflater == null) {
                            asyncLayoutInflaterMakeNewAsyncLayoutInflater = makeNewAsyncLayoutInflater();
                            this.asyncLayoutInflater = asyncLayoutInflaterMakeNewAsyncLayoutInflater;
                        }
                        if (asyncLayoutInflaterMakeNewAsyncLayoutInflater != null) {
                            KeyguardSecurityViewFlipper view = base.getView();
                            OplusKeyguardSecurityViewFlipperControllerExImpl$getOrAsyncInflateSecurityView$1$3 oplusKeyguardSecurityViewFlipperControllerExImpl$getOrAsyncInflateSecurityView$1$3 = new OplusKeyguardSecurityViewFlipperControllerExImpl$getOrAsyncInflateSecurityView$1$3();
                            oplusKeyguardSecurityViewFlipperControllerExImpl$getOrAsyncInflateSecurityView$1$3.$onInflateFinished = oplusKeyguardSecurityViewFlipperControllerExImpl$$ExternalSyntheticLambda0;
                            VarHandle.storeStoreFence();
                            asyncLayoutInflaterMakeNewAsyncLayoutInflater.inflate(i, view, oplusKeyguardSecurityViewFlipperControllerExImpl$getOrAsyncInflateSecurityView$1$3);
                        }
                    } else if (onViewInflatedCallback != null) {
                        onViewInflatedCallback.onViewInflated(keyguardInputViewController);
                        return true;
                    }
                } else if (onViewInflatedCallback != null) {
                    list.add(onViewInflatedCallback);
                    return true;
                }
            }
        }
        return true;
    }

    @Override // com.android.keyguard.OplusKeyguardSecurityViewFlipperControllerEx
    public AsyncLayoutInflater makeNewAsyncLayoutInflater() {
        return new AsyncLayoutInflater(getLayoutInflaterWrapper());
    }
}
