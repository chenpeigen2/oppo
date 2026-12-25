package com.oplus.systemui.subdisplay.biometrics;

import android.content.Context;
import android.hardware.face.FaceSensorPropertiesInternal;
import android.hardware.fingerprint.FingerprintSensorPropertiesInternal;
import android.os.SystemClock;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.android.internal.widget.LockPatternUtils;
import com.android.systemui.R;
import com.android.systemui.biometrics.AuthContainerView;
import com.android.systemui.biometrics.ParentAuthBiometricView;
import com.android.systemui.biometrics.Utils;
import com.android.systemui.biometrics.shared.model.PromptKind;
import com.android.systemui.biometrics.ui.CredentialView;
import com.android.systemui.biometrics.ui.viewmodel.CredentialViewModel;
import com.android.systemui.biometrics.ui.viewmodel.SubCredentialViewAnimatorStyle;
import com.android.systemui.subdisplay.OplusSubAuthContainerViewEx;
import com.oplus.anim.EffectiveAnimationView;
import com.oplus.systemui.qs.observer.SuperPowerSaveSettingsObserver;
import com.oplus.systemui.subdisplay.OplusSubDisplayUtils;
import com.oplus.systemui.subdisplay.security.SubAnimationUtils;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusSubAuthContainerViewExImpl extends OplusSubAuthContainerViewEx {
    public static final Companion Companion = new Companion();
    private static final String TAG = "OplusSubAuthContainerViewExImpl";
    private final Context context;
    private PromptKind credentialType = PromptKind.Pin.INSTANCE;
    public boolean isShowInSub;
    private EffectiveAnimationView lockView;
    private OplusSubAuthLockViewHelper subAuthLockViewHelper;
    private CredentialViewModel viewModel;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.subdisplay.biometrics.OplusSubAuthContainerViewExImpl$onAttachedToWindow$1, reason: invalid class name */
    public final class AnonymousClass1 implements ViewTreeObserver.OnPreDrawListener {
        public /* synthetic */ AuthContainerView $authContainerView;
        public /* synthetic */ OplusSubAuthContainerViewExImpl this$0;

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public final boolean onPreDraw() {
            this.$authContainerView.getViewTreeObserver().removeOnPreDrawListener(this);
            this.$authContainerView.setBackgroundColor(this.this$0.getBackgroundColor());
            EffectiveAnimationView effectiveAnimationView = this.this$0.lockView;
            if (effectiveAnimationView == null) {
                return true;
            }
            SubAnimationUtils.bgAndLockViewAnimationEnter(this.$authContainerView, effectiveAnimationView).start();
            return true;
        }
    }

    public OplusSubAuthContainerViewExImpl(Context context) {
        this.context = context;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int getBackgroundColor() {
        if (SuperPowerSaveSettingsObserver.Companion.getInstance().isSuperPowerSaveState) {
            return -16777216;
        }
        return this.context.getColor(R.color.sub_keyguard_bg_color);
    }

    public static boolean isLockOrPasswordMode(LockPatternUtils lockPatternUtils, int i) {
        if (Intrinsics.areEqual(Utils.getCredentialType(lockPatternUtils, i), PromptKind.Password.INSTANCE)) {
            return true;
        }
        return lockPatternUtils.getLockoutEndTime(i).toMillis() - SystemClock.elapsedRealtime() > 0;
    }

    @Override // com.android.systemui.subdisplay.OplusSubAuthContainerViewEx
    public boolean actionUseDeviceCredential(ParentAuthBiometricView parentAuthBiometricView, View view, LockPatternUtils lockPatternUtils, int i, Function0 function0) {
        if (!this.isShowInSub) {
            return false;
        }
        if (function0 != null) {
            function0.invoke();
        }
        if ((parentAuthBiometricView != null && parentAuthBiometricView.isAttachedToWindow()) || this.isShowInSub) {
            updateLockIconTintForCredential();
            if (parentAuthBiometricView != null) {
                parentAuthBiometricView.subAnimationExit(true, false, null);
            }
            boolean zIsLockOrPasswordMode = isLockOrPasswordMode(lockPatternUtils, i);
            CredentialViewModel credentialViewModel = this.viewModel;
            if (credentialViewModel != null) {
                credentialViewModel.setSubCredentialViewAnimateStyle(new SubCredentialViewAnimatorStyle(true, false, zIsLockOrPasswordMode, zIsLockOrPasswordMode, null));
            }
        }
        return true;
    }

    @Override // com.android.systemui.subdisplay.OplusSubAuthContainerViewEx
    public boolean addBiometricView(FrameLayout frameLayout, ParentAuthBiometricView parentAuthBiometricView) {
        if (!this.isShowInSub) {
            return false;
        }
        if (parentAuthBiometricView == null) {
            return true;
        }
        frameLayout.addView(parentAuthBiometricView);
        return true;
    }

    @Override // com.android.systemui.subdisplay.OplusSubAuthContainerViewEx
    public void addCredentialView(CredentialView credentialView, CredentialViewModel credentialViewModel, List<? extends FingerprintSensorPropertiesInternal> list, List<? extends FaceSensorPropertiesInternal> list2, int[] iArr) {
        this.viewModel = credentialViewModel;
        credentialView.setSensorProperties((FingerprintSensorPropertiesInternal) Utils.findFirstSensorProperties(list, iArr), (FaceSensorPropertiesInternal) Utils.findFirstSensorProperties(list2, iArr));
        updateLockIconTintForCredential();
    }

    @Override // com.android.systemui.subdisplay.OplusSubAuthContainerViewEx
    public ParentAuthBiometricView createSubAuthBiometricView(LayoutInflater layoutInflater, FingerprintSensorPropertiesInternal fingerprintSensorPropertiesInternal, FaceSensorPropertiesInternal faceSensorPropertiesInternal) {
        if (!this.isShowInSub || (fingerprintSensorPropertiesInternal == null && faceSensorPropertiesInternal == null)) {
            return null;
        }
        if (Intrinsics.areEqual(this.credentialType, PromptKind.Password.INSTANCE)) {
            OplusSubAuthBiometricContinueView oplusSubAuthBiometricContinueView = (OplusSubAuthBiometricContinueView) layoutInflater.inflate(R.layout.oplus_sub_auth_biometric_continue_view, (ViewGroup) null, false);
            oplusSubAuthBiometricContinueView.setSubAuthLockViewHelper(this.subAuthLockViewHelper);
            return oplusSubAuthBiometricContinueView;
        }
        OplusSubAuthBiometricView oplusSubAuthBiometricView = (OplusSubAuthBiometricView) layoutInflater.inflate(R.layout.oplus_sub_auth_biometric_contents, (ViewGroup) null, false);
        oplusSubAuthBiometricView.setSubAuthLockViewHelper(this.subAuthLockViewHelper);
        return oplusSubAuthBiometricView;
    }

    @Override // com.android.systemui.subdisplay.OplusSubAuthContainerViewEx
    public View createSubCredentialView(PromptKind promptKind, LayoutInflater layoutInflater) {
        Log.d(TAG, "createSubCredentialView, isShowInSub=" + this.isShowInSub + ",credentialType=" + promptKind);
        if (!this.isShowInSub) {
            return null;
        }
        if (promptKind instanceof PromptKind.Pin) {
            return layoutInflater.inflate(R.layout.oplus_sub_auth_credential_password_view, (ViewGroup) null, false);
        }
        if (promptKind instanceof PromptKind.Password) {
            return layoutInflater.inflate(R.layout.oplus_sub_auth_credential_continue_view, (ViewGroup) null, false);
        }
        if (promptKind instanceof PromptKind.Pattern) {
            return layoutInflater.inflate(R.layout.oplus_sub_auth_credential_pattern_view, (ViewGroup) null, false);
        }
        return null;
    }

    @Override // com.android.systemui.subdisplay.OplusSubAuthContainerViewEx
    public WindowManager createSubWindowManager(WindowManager windowManager, String str) {
        Context contextCreateWindowContext;
        if (this.isShowInSub) {
            Context subDisplayContext = OplusSubDisplayUtils.Companion.getInstance(this.context).getSubDisplayContext();
            Object systemService = null;
            if (subDisplayContext != null && (contextCreateWindowContext = subDisplayContext.createWindowContext(getWindowType(str), null)) != null) {
                systemService = contextCreateWindowContext.getSystemService("window");
            }
            if (systemService != null) {
                return (WindowManager) systemService;
            }
        }
        return windowManager;
    }

    @Override // com.android.systemui.subdisplay.OplusSubAuthContainerViewEx
    public int getWindowType(String str) {
        if (Intrinsics.areEqual(str, "com.android.systemui")) {
            return 2020;
        }
        return this.isShowInSub ? 2038 : 2009;
    }

    @Override // com.android.systemui.subdisplay.OplusSubAuthContainerViewEx
    public final boolean isShowInSub() {
        return OplusSubDisplayUtils.Companion.getInstance(this.context).getSubDisplayShow();
    }

    @Override // com.android.systemui.subdisplay.OplusSubAuthContainerViewEx
    public void onAttachedToWindow(AuthContainerView authContainerView) {
        if (this.isShowInSub) {
            ViewTreeObserver viewTreeObserver = authContainerView.getViewTreeObserver();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.$authContainerView = authContainerView;
            anonymousClass1.this$0 = this;
            VarHandle.storeStoreFence();
            viewTreeObserver.addOnPreDrawListener(anonymousClass1);
        }
    }

    @Override // com.android.systemui.subdisplay.OplusSubAuthContainerViewEx
    public void onCreate(View view, ImageView imageView, ViewGroup viewGroup, LockPatternUtils lockPatternUtils, int i) {
        boolean subDisplayShow = OplusSubDisplayUtils.Companion.getInstance(this.context).getSubDisplayShow();
        this.isShowInSub = subDisplayShow;
        if (subDisplayShow) {
            view.setVisibility(0);
            imageView.setVisibility(0);
            EffectiveAnimationView effectiveAnimationView = (EffectiveAnimationView) viewGroup.findViewById(R.id.lav_lock_view);
            this.lockView = effectiveAnimationView;
            if (effectiveAnimationView != null) {
                effectiveAnimationView.setVisibility(0);
                this.subAuthLockViewHelper = new OplusSubAuthLockViewHelper(effectiveAnimationView);
            }
            this.credentialType = Utils.getCredentialType(lockPatternUtils, i);
        }
    }

    @Override // com.android.systemui.subdisplay.OplusSubAuthContainerViewEx
    public boolean startSubEnterAnimation(ParentAuthBiometricView parentAuthBiometricView, View view, LockPatternUtils lockPatternUtils, int i, Runnable runnable) {
        if (!this.isShowInSub) {
            return false;
        }
        if (parentAuthBiometricView != null) {
            OplusSubAuthLockViewHelper oplusSubAuthLockViewHelper = this.subAuthLockViewHelper;
            if (oplusSubAuthLockViewHelper != null) {
                oplusSubAuthLockViewHelper.applyTint(-1);
            }
            parentAuthBiometricView.subAnimationEnter(runnable);
            return true;
        }
        if (view == null) {
            return true;
        }
        updateLockIconTintForCredential();
        CredentialViewModel credentialViewModel = this.viewModel;
        if (credentialViewModel == null) {
            return true;
        }
        credentialViewModel.setSubCredentialViewAnimateStyle(new SubCredentialViewAnimatorStyle(true, false, false, isLockOrPasswordMode(lockPatternUtils, i), runnable));
        return true;
    }

    @Override // com.android.systemui.subdisplay.OplusSubAuthContainerViewEx
    public boolean subAnimateAway(ParentAuthBiometricView parentAuthBiometricView, View view, int i, LockPatternUtils lockPatternUtils, int i2, AuthContainerView authContainerView, Runnable runnable) {
        long j;
        if (!this.isShowInSub) {
            return false;
        }
        boolean z = i == 4 || i == 7;
        if (view == null || !view.isAttachedToWindow()) {
            j = 0;
        } else {
            CredentialViewModel credentialViewModel = this.viewModel;
            if (credentialViewModel != null) {
                credentialViewModel.setSubCredentialViewAnimateStyle(new SubCredentialViewAnimatorStyle(false, z, false, isLockOrPasswordMode(lockPatternUtils, i2), runnable));
            }
            j = 100;
        }
        EffectiveAnimationView effectiveAnimationView = this.lockView;
        if (effectiveAnimationView != null) {
            SubAnimationUtils.bgAndLockViewAnimationExit(authContainerView, effectiveAnimationView, j, null).start();
        }
        if (parentAuthBiometricView != null && parentAuthBiometricView.isAttachedToWindow()) {
            parentAuthBiometricView.subAnimationExit(false, z, runnable);
        }
        return true;
    }

    public final void updateLockIconTintForCredential() {
        OplusSubAuthLockViewHelper oplusSubAuthLockViewHelper = this.subAuthLockViewHelper;
        if (oplusSubAuthLockViewHelper != null) {
            oplusSubAuthLockViewHelper.applyTintForCredentialBackground();
        }
        OplusSubAuthLockViewHelper oplusSubAuthLockViewHelper2 = this.subAuthLockViewHelper;
        if (oplusSubAuthLockViewHelper2 != null) {
            oplusSubAuthLockViewHelper2.updateState(9);
        }
    }
}
