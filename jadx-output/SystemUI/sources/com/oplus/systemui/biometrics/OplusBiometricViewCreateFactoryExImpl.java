package com.oplus.systemui.biometrics;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Outline;
import android.hardware.face.FaceSensorPropertiesInternal;
import android.hardware.fingerprint.FingerprintSensorPropertiesInternal;
import android.os.UserHandle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LifecycleOwner;
import com.android.internal.policy.SystemBarUtils;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.android.systemui.biometrics.AuthContainerView;
import com.android.systemui.biometrics.OplusBiometricViewCreateFactoryEx;
import com.android.systemui.biometrics.ParentAuthBiometricView;
import com.android.systemui.biometrics.shared.model.PromptKind;
import com.android.systemui.biometrics.ui.binder.Spaghetti;
import com.android.systemui.biometrics.ui.viewmodel.PromptViewModel;
import com.android.systemui.lifecycle.RepeatWhenAttachedKt;
import com.android.systemui.subdisplay.OplusSubAuthContainerViewEx;
import com.coui.appcompat.edittext.COUIEditText;
import com.coui.appcompat.input.COUILockScreenPwdInputLayout;
import com.coui.appcompat.input.COUILockScreenPwdInputView;
import com.oplus.systemui.biometrics.material.OplusBiometricMaterialManager;
import com.oplus.systemui.biometrics.ui.OplusCredentialPasswordView;
import com.oplus.systemui.biometrics.ui.OplusCredentialPatternView;
import com.oplus.systemui.biometrics.ui.binder.OplusBiometricPromptFallbackListBinder;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.feature.KeyguardFeatureOption;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusBiometricViewCreateFactoryExImpl extends OplusBiometricViewCreateFactoryEx {
    public static final Companion Companion = new Companion();
    public static final String TAG = "OplusBiometricViewCreateFactoryExImpl";
    public float cachedSubAuthPanelCornerRadius;
    private final Context context;
    private OplusAuthContainerView oplusAuthContainerView;
    private ConstraintLayout oplusAuthView;
    private ConstraintLayout oplusSubAuthBiometricView;
    public volatile boolean upgradeUxFlag;
    private final Runnable uxFlagUpdateRunnable;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.biometrics.OplusBiometricViewCreateFactoryExImpl$createBiometricFallbackView$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function3 {
        final /* synthetic */ Spaghetti.Callback $legacyCallback;
        final /* synthetic */ ViewGroup $view;
        final /* synthetic */ PromptViewModel $viewModel;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(ViewGroup viewGroup, PromptViewModel promptViewModel, Spaghetti.Callback callback, Continuation continuation) {
            super(3, continuation);
            this.$view = viewGroup;
            this.$viewModel = promptViewModel;
            this.$legacyCallback = callback;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$view, this.$viewModel, this.$legacyCallback, (Continuation) obj3);
            anonymousClass1.L$0 = (LifecycleOwner) obj;
            return anonymousClass1.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Resources.NotFoundException {
            LifecycleOwner lifecycleOwner = (LifecycleOwner) this.L$0;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            OplusBiometricPromptFallbackListBinder.INSTANCE.attach(this.$view, lifecycleOwner, this.$viewModel, this.$legacyCallback);
            return Unit.INSTANCE;
        }
    }

    public OplusBiometricViewCreateFactoryExImpl(Context context) {
        super(context);
        this.context = context;
        OplusBiometricViewCreateFactoryExImpl$uxFlagUpdateRunnable$1 oplusBiometricViewCreateFactoryExImpl$uxFlagUpdateRunnable$1 = new OplusBiometricViewCreateFactoryExImpl$uxFlagUpdateRunnable$1();
        oplusBiometricViewCreateFactoryExImpl$uxFlagUpdateRunnable$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.uxFlagUpdateRunnable = oplusBiometricViewCreateFactoryExImpl$uxFlagUpdateRunnable$1;
    }

    @Override // com.android.systemui.biometrics.OplusBiometricViewCreateFactoryEx
    public void adjustUxFlag(Context context, boolean z) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            OplusLockIconView$$ExternalSyntheticOutline0.m("upgrading: ", "OplusBiometricViewCreateFactoryExImpl-->", "SystemUi--Keyguard", z);
        }
        this.upgradeUxFlag = z;
        context.getMainThreadHandler().removeCallbacks(this.uxFlagUpdateRunnable);
        if (z) {
            this.uxFlagUpdateRunnable.run();
        } else {
            context.getMainThreadHandler().postDelayed(this.uxFlagUpdateRunnable, 1500L);
        }
    }

    @Override // com.android.systemui.biometrics.OplusBiometricViewCreateFactoryEx
    public ConstraintLayout createAuthContainerView(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        OplusBiometricMaterialManager.Companion.getInstance().ensureInitialized(this.context);
        ConstraintLayout constraintLayout = (ConstraintLayout) layoutInflater.inflate(R.layout.oplus_biometric_prompt_constraint_layout, viewGroup, false);
        this.oplusAuthView = constraintLayout;
        return constraintLayout == null ? super.createAuthContainerView(layoutInflater, viewGroup) : constraintLayout;
    }

    @Override // com.android.systemui.biometrics.OplusBiometricViewCreateFactoryEx
    public ParentAuthBiometricView createBiometricFaceView(LayoutInflater layoutInflater, FaceSensorPropertiesInternal faceSensorPropertiesInternal, OplusSubAuthContainerViewEx oplusSubAuthContainerViewEx) {
        ParentAuthBiometricView parentAuthBiometricViewCreateSubAuthBiometricView = oplusSubAuthContainerViewEx.createSubAuthBiometricView(layoutInflater, null, faceSensorPropertiesInternal);
        return parentAuthBiometricViewCreateSubAuthBiometricView != null ? parentAuthBiometricViewCreateSubAuthBiometricView : (OplusAuthBiometricFaceView) layoutInflater.inflate(R.layout.oplus_auth_biometric_face_view, (ViewGroup) null, false);
    }

    @Override // com.android.systemui.biometrics.OplusBiometricViewCreateFactoryEx
    public void createBiometricFallbackView(LayoutInflater layoutInflater, ViewGroup viewGroup, PromptViewModel promptViewModel, Spaghetti.Callback callback) {
        layoutInflater.inflate(R.layout.oplus_biometric_fallback_list_content, viewGroup, true);
        RepeatWhenAttachedKt.repeatWhenAttached$default(viewGroup, null, new AnonymousClass1(viewGroup, promptViewModel, callback, null), 3);
    }

    @Override // com.android.systemui.biometrics.OplusBiometricViewCreateFactoryEx
    public ParentAuthBiometricView createBiometricFingerAndFaceView(LayoutInflater layoutInflater, FingerprintSensorPropertiesInternal fingerprintSensorPropertiesInternal, FaceSensorPropertiesInternal faceSensorPropertiesInternal, AuthContainerView.Config config, OplusSubAuthContainerViewEx oplusSubAuthContainerViewEx) {
        ParentAuthBiometricView parentAuthBiometricViewCreateSubAuthBiometricView = oplusSubAuthContainerViewEx.createSubAuthBiometricView(layoutInflater, fingerprintSensorPropertiesInternal, faceSensorPropertiesInternal);
        if (parentAuthBiometricViewCreateSubAuthBiometricView != null) {
            return parentAuthBiometricViewCreateSubAuthBiometricView;
        }
        OplusAuthBiometricFingerprintAndFaceView oplusAuthBiometricFingerprintAndFaceView = (OplusAuthBiometricFingerprintAndFaceView) layoutInflater.inflate(R.layout.oplus_auth_biometric_fingerprint_and_face_view, (ViewGroup) null, false);
        showSideFpTipView();
        return oplusAuthBiometricFingerprintAndFaceView;
    }

    @Override // com.android.systemui.biometrics.OplusBiometricViewCreateFactoryEx
    public ParentAuthBiometricView createBiometricFingerprintView(LayoutInflater layoutInflater, FingerprintSensorPropertiesInternal fingerprintSensorPropertiesInternal, AuthContainerView.Config config, OplusSubAuthContainerViewEx oplusSubAuthContainerViewEx) {
        ParentAuthBiometricView parentAuthBiometricViewCreateSubAuthBiometricView = oplusSubAuthContainerViewEx.createSubAuthBiometricView(layoutInflater, fingerprintSensorPropertiesInternal, null);
        if (parentAuthBiometricViewCreateSubAuthBiometricView != null) {
            return parentAuthBiometricViewCreateSubAuthBiometricView;
        }
        OplusAuthBiometricFingerprintView oplusAuthBiometricFingerprintView = (OplusAuthBiometricFingerprintView) layoutInflater.inflate(R.layout.oplus_auth_biometric_fingerprint_view, (ViewGroup) null, false);
        showSideFpTipView();
        return oplusAuthBiometricFingerprintView;
    }

    @Override // com.android.systemui.biometrics.OplusBiometricViewCreateFactoryEx
    public LinearLayout createContentViewWithMoreOptionsButton(LayoutInflater layoutInflater) {
        return (LinearLayout) layoutInflater.inflate(R.layout.oplus_biometric_prompt_content_with_button_layout, (ViewGroup) null, false);
    }

    @Override // com.android.systemui.biometrics.OplusBiometricViewCreateFactoryEx
    public View createCredentialPasswordView(LayoutInflater layoutInflater, PromptKind promptKind, OplusSubAuthContainerViewEx oplusSubAuthContainerViewEx, int i) {
        COUILockScreenPwdInputView inputView;
        COUIEditText editText;
        COUILockScreenPwdInputView inputView2;
        COUIEditText editText2;
        COUILockScreenPwdInputView inputView3;
        COUIEditText editText3;
        View viewCreateSubCredentialView = oplusSubAuthContainerViewEx.createSubCredentialView(promptKind, layoutInflater);
        if (viewCreateSubCredentialView != null) {
            return viewCreateSubCredentialView;
        }
        OplusCredentialPasswordView oplusCredentialPasswordView = (OplusCredentialPasswordView) layoutInflater.inflate(R.layout.oplus_auth_credential_password_view, (ViewGroup) null, false);
        COUILockScreenPwdInputLayout cOUILockScreenPwdInputLayout = (COUILockScreenPwdInputLayout) oplusCredentialPasswordView.findViewById(R.id.input_layout);
        if (cOUILockScreenPwdInputLayout != null && (inputView3 = cOUILockScreenPwdInputLayout.getInputView()) != null && (editText3 = inputView3.getEditText()) != null) {
            editText3.setId(R.id.lockPassword);
        }
        if (cOUILockScreenPwdInputLayout != null && (inputView2 = cOUILockScreenPwdInputLayout.getInputView()) != null && (editText2 = inputView2.getEditText()) != null) {
            editText2.setTextOperationUser(UserHandle.of(i));
        }
        if (cOUILockScreenPwdInputLayout != null && (inputView = cOUILockScreenPwdInputLayout.getInputView()) != null && (editText = inputView.getEditText()) != null) {
            editText.requestFocus();
        }
        return oplusCredentialPasswordView;
    }

    @Override // com.android.systemui.biometrics.OplusBiometricViewCreateFactoryEx
    public View createCredentialPatternView(LayoutInflater layoutInflater, OplusSubAuthContainerViewEx oplusSubAuthContainerViewEx) {
        View viewCreateSubCredentialView = oplusSubAuthContainerViewEx.createSubCredentialView(PromptKind.Pattern.INSTANCE, layoutInflater);
        if (viewCreateSubCredentialView != null) {
            return viewCreateSubCredentialView;
        }
        OplusCredentialPatternView oplusCredentialPatternView = (OplusCredentialPatternView) layoutInflater.inflate(R.layout.oplus_auth_credential_pattern_view, (ViewGroup) null, false);
        View viewFindViewById = oplusCredentialPatternView.findViewById(R.id.cancel);
        if (viewFindViewById != null) {
            int statusBarHeight = SystemBarUtils.getStatusBarHeight(this.context);
            ViewGroup.LayoutParams layoutParams = viewFindViewById.getLayoutParams();
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = statusBarHeight;
                viewFindViewById.setLayoutParams(layoutParams);
            }
        }
        return oplusCredentialPatternView;
    }

    @Override // com.android.systemui.biometrics.OplusBiometricViewCreateFactoryEx
    public FrameLayout createSubAuthContainerView(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        OplusAuthContainerView oplusAuthContainerView = (OplusAuthContainerView) layoutInflater.inflate(R.layout.oplus_auth_container_view, viewGroup, false);
        this.oplusAuthContainerView = oplusAuthContainerView;
        return oplusAuthContainerView != null ? oplusAuthContainerView : super.createSubAuthContainerView(layoutInflater, viewGroup);
    }

    @Override // com.android.systemui.biometrics.OplusBiometricViewCreateFactoryEx
    public ViewGroup createSubBiometricAuthContainerView(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        ConstraintLayout constraintLayout = (ConstraintLayout) layoutInflater.inflate(R.layout.oplus_sub_auth_biometric_contents, viewGroup, false);
        this.oplusSubAuthBiometricView = constraintLayout;
        return constraintLayout != null ? constraintLayout : super.createSubBiometricAuthContainerView(layoutInflater, viewGroup);
    }

    @Override // com.android.systemui.biometrics.OplusBiometricViewCreateFactoryEx
    public LinearLayout createVerticalListContentView(LayoutInflater layoutInflater) {
        return (LinearLayout) layoutInflater.inflate(R.layout.oplus_biometric_prompt_vertical_list_content_layout, (ViewGroup) null, false);
    }

    @Override // com.android.systemui.biometrics.OplusBiometricViewCreateFactoryEx
    public boolean getOplusAuthPanelOutline(Outline outline, int i, int i2, int i3, int i4, int i5, float f) {
        int i6 = (i + i2) / 2;
        if (this.oplusSubAuthBiometricView != null) {
            if (this.cachedSubAuthPanelCornerRadius == 0.0f) {
                this.cachedSubAuthPanelCornerRadius = this.context.getResources().getDimension(R.dimen.oplus_sub_auth_panel_corner_radius);
            }
            f = this.cachedSubAuthPanelCornerRadius;
        }
        outline.setRoundRect(i3, i4 / 2, i5, i6, f);
        return true;
    }

    @Override // com.android.systemui.biometrics.OplusBiometricViewCreateFactoryEx
    public void setAuthContainerViewLayout(WindowManager.LayoutParams layoutParams) {
        layoutParams.setTitle("OplusBiometricPrompt");
        layoutParams.softInputMode = 5;
        KeyguardFeatureOption.INSTANCE.getClass();
        if (!KeyguardFeatureOption.isSupportUdfps()) {
            FeatureOption.INSTANCE.getClass();
            if (!FeatureOption.isFoldRemapDisabled()) {
                layoutParams.screenOrientation = 3;
                return;
            }
        }
        layoutParams.screenOrientation = 1;
    }

    public final void showSideFpTipView() {
        OplusAuthContainerView oplusAuthContainerView;
        KeyguardFeatureOption.INSTANCE.getClass();
        if (KeyguardFeatureOption.isSupportSidefps()) {
            FeatureOption.INSTANCE.getClass();
            if (!FeatureOption.isFoldDevice() || FeatureOption.isFoldRemapDisabled() || (oplusAuthContainerView = this.oplusAuthContainerView) == null) {
                return;
            }
            oplusAuthContainerView.showSideFpTipView();
        }
    }

    @Override // com.android.systemui.biometrics.OplusBiometricViewCreateFactoryEx
    public void startScaleAnimate(View view, long j, Runnable runnable, TimeInterpolator timeInterpolator) {
        view.setScaleX(0.8f);
        view.setScaleY(0.8f);
        view.animate().scaleY(1.0f).scaleX(1.0f).setDuration(j).setInterpolator(timeInterpolator).withEndAction(runnable).withLayer().start();
    }
}
