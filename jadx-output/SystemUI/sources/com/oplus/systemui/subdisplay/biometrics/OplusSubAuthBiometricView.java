package com.oplus.systemui.subdisplay.biometrics;

import android.content.Context;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.View;
import com.android.systemui.R;
import com.android.systemui.biometrics.ParentAuthBiometricView;
import com.oplus.systemui.subdisplay.security.AutoConfigCOUIButton;
import com.oplus.systemui.subdisplay.security.AutoConfigTextView;
import com.oplus.systemui.subdisplay.security.SubAnimationUtils;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusSubAuthBiometricView extends ParentAuthBiometricView {
    public static final Companion Companion = new Companion();
    private static final String TAG = "OplusSubAuthBiometricView";
    private AutoConfigCOUIButton inputPasswordButton;
    private ParentAuthBiometricView.Callback mCallback;
    private final Runnable runnable;
    private OplusSubAuthLockViewHelper subAuthLockViewHelper;
    private AutoConfigTextView tvDescription;
    private AutoConfigTextView tvInfo;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.subdisplay.biometrics.OplusSubAuthBiometricView$onFinishInflate$1, reason: invalid class name */
    public final class AnonymousClass1 implements View.OnClickListener {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ OplusSubAuthBiometricView this$0;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        private final void onClick$com$oplus$systemui$subdisplay$biometrics$OplusSubAuthBiometricView$onFinishInflate$1(View view) {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            switch (this.$r8$classId) {
                case 0:
                    break;
                default:
                    OplusSubAuthBiometricView oplusSubAuthBiometricView = this.this$0;
                    Companion companion = OplusSubAuthBiometricView.Companion;
                    oplusSubAuthBiometricView.getMCallback();
                    break;
            }
        }
    }

    public OplusSubAuthBiometricView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        OplusSubAuthBiometricView$runnable$1 oplusSubAuthBiometricView$runnable$1 = new OplusSubAuthBiometricView$runnable$1();
        oplusSubAuthBiometricView$runnable$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.runnable = oplusSubAuthBiometricView$runnable$1;
    }

    public final ParentAuthBiometricView.Callback getMCallback() {
        return null;
    }

    public final Runnable getRunnable() {
        return this.runnable;
    }

    @Override // com.android.systemui.biometrics.ParentAuthBiometricView, com.android.systemui.biometrics.AuthBiometricViewAdapter
    public void onAuthenticationFailed(int i, String str) {
        if (i == 2) {
            OplusSubAuthLockViewHelper oplusSubAuthLockViewHelper = this.subAuthLockViewHelper;
            if (oplusSubAuthLockViewHelper != null) {
                oplusSubAuthLockViewHelper.updateState(8);
                return;
            }
            return;
        }
        OplusSubAuthLockViewHelper oplusSubAuthLockViewHelper2 = this.subAuthLockViewHelper;
        if (i != 8) {
            if (oplusSubAuthLockViewHelper2 != null) {
                oplusSubAuthLockViewHelper2.updateState(9);
            }
        } else if (oplusSubAuthLockViewHelper2 != null) {
            oplusSubAuthLockViewHelper2.updateState(6);
        }
    }

    @Override // com.android.systemui.biometrics.ParentAuthBiometricView, com.android.systemui.biometrics.AuthBiometricViewAdapter
    public void onError(int i, String str) {
        if (i == 2) {
            OplusSubAuthLockViewHelper oplusSubAuthLockViewHelper = this.subAuthLockViewHelper;
            if (oplusSubAuthLockViewHelper != null) {
                oplusSubAuthLockViewHelper.updateState(8);
                return;
            }
            return;
        }
        OplusSubAuthLockViewHelper oplusSubAuthLockViewHelper2 = this.subAuthLockViewHelper;
        if (i != 8) {
            if (oplusSubAuthLockViewHelper2 != null) {
                oplusSubAuthLockViewHelper2.updateState(9);
            }
        } else if (oplusSubAuthLockViewHelper2 != null) {
            oplusSubAuthLockViewHelper2.updateState(7);
        }
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        this.tvInfo = (AutoConfigTextView) findViewById(R.id.tv_info);
        this.tvDescription = (AutoConfigTextView) findViewById(R.id.tv_description);
        AutoConfigCOUIButton autoConfigCOUIButton = (AutoConfigCOUIButton) findViewById(R.id.input_password_button);
        this.inputPasswordButton = autoConfigCOUIButton;
        int i = 0;
        if (autoConfigCOUIButton != null) {
            autoConfigCOUIButton.setTextSize(0, getContext().getResources().getDimension(R.dimen.keyguard_privacy_input_password_button_text_size));
        }
        AutoConfigTextView autoConfigTextView = this.tvInfo;
        if (autoConfigTextView != null) {
            autoConfigTextView.setText(getContext().getString(R.string.sub_biometric_title));
        }
        AutoConfigTextView autoConfigTextView2 = this.tvDescription;
        if (autoConfigTextView2 != null) {
            autoConfigTextView2.setVisibility(4);
        }
        AutoConfigCOUIButton autoConfigCOUIButton2 = this.inputPasswordButton;
        if (autoConfigCOUIButton2 != null) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(i);
            anonymousClass1.this$0 = this;
            VarHandle.storeStoreFence();
            autoConfigCOUIButton2.setOnClickListener(anonymousClass1);
        }
        AnonymousClass1 anonymousClass12 = new AnonymousClass1(1);
        anonymousClass12.this$0 = this;
        VarHandle.storeStoreFence();
        setOnClickListener(anonymousClass12);
    }

    @Override // com.android.systemui.biometrics.ParentAuthBiometricView, com.android.systemui.biometrics.AuthBiometricViewAdapter
    public void onHelp(int i, String str) {
    }

    @Override // com.android.systemui.biometrics.ParentAuthBiometricView, com.android.systemui.biometrics.AuthBiometricViewAdapter
    public void onSaveState(Bundle bundle) {
    }

    @Override // com.android.systemui.biometrics.ParentAuthBiometricView, com.android.systemui.biometrics.AuthBiometricViewAdapter
    public void restoreState(Bundle bundle) {
    }

    @Override // com.android.systemui.biometrics.ParentAuthBiometricView
    public void setCallback(ParentAuthBiometricView.Callback callback) {
    }

    public final void setMCallback(ParentAuthBiometricView.Callback callback) {
    }

    public final void setSubAuthLockViewHelper(OplusSubAuthLockViewHelper oplusSubAuthLockViewHelper) {
        this.subAuthLockViewHelper = oplusSubAuthLockViewHelper;
    }

    @Override // com.android.systemui.biometrics.ParentAuthBiometricView
    public void subAnimationEnter(Runnable runnable) {
        OplusSubAuthBiometricView$$ExternalSyntheticLambda1 oplusSubAuthBiometricView$$ExternalSyntheticLambda1 = new OplusSubAuthBiometricView$$ExternalSyntheticLambda1(1);
        oplusSubAuthBiometricView$$ExternalSyntheticLambda1.f$0 = runnable;
        VarHandle.storeStoreFence();
        SubAnimationUtils.keyguardTipViewEnterAnim(this, oplusSubAuthBiometricView$$ExternalSyntheticLambda1).start();
    }

    @Override // com.android.systemui.biometrics.ParentAuthBiometricView
    public void subAnimationExit(boolean z, boolean z2, Runnable runnable) {
        if (!z) {
            OplusSubAuthBiometricView$$ExternalSyntheticLambda1 oplusSubAuthBiometricView$$ExternalSyntheticLambda1 = new OplusSubAuthBiometricView$$ExternalSyntheticLambda1(0);
            oplusSubAuthBiometricView$$ExternalSyntheticLambda1.f$0 = runnable;
            VarHandle.storeStoreFence();
            SubAnimationUtils.keyguardTipViewExitAnim(z2, this, oplusSubAuthBiometricView$$ExternalSyntheticLambda1).start();
            return;
        }
        OplusSubAuthBiometricView$$ExternalSyntheticLambda0 oplusSubAuthBiometricView$$ExternalSyntheticLambda0 = new OplusSubAuthBiometricView$$ExternalSyntheticLambda0();
        oplusSubAuthBiometricView$$ExternalSyntheticLambda0.f$0 = this;
        oplusSubAuthBiometricView$$ExternalSyntheticLambda0.f$1 = runnable;
        VarHandle.storeStoreFence();
        SubAnimationUtils.animatorAlpha(this, 1.0f, 0.0f, 300L, oplusSubAuthBiometricView$$ExternalSyntheticLambda0).start();
    }
}
