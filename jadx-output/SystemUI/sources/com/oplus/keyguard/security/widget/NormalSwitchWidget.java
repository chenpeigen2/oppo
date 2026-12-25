package com.oplus.keyguard.security.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import com.android.systemui.R;
import com.android.systemui.statusbar.OlockStateUtil;
import com.coui.appcompat.tooltips.COUIToolTips;
import com.oplus.keyguard.security.SecurityButtonTouchListener;
import com.oplus.keyguard.security.anim.OplusKsState;
import com.oplus.systemui.biometrics.finger.KeyguardFingerprintUtils;
import com.oplus.systemui.keyguard.customize.KeyguardCustomizeManager;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.feature.KeyguardFeatureOption;
import com.oplusos.systemui.common.util.BrandUtils;
import com.oplusos.systemui.navigationbar.devicestate.DeviceStateController;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class NormalSwitchWidget extends FrameLayout {
    public static final Companion Companion = new Companion();
    private static final String TAG = "NormalSwitchWidget";
    public Button forgetPasswordButton;
    private COUIToolTips forgetTipsView;
    private Button olockForgetPasswordButton;
    public Button showPasswordButton;
    private final Runnable whiteSwanForgetButtonRunnable;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.keyguard.security.widget.NormalSwitchWidget$onFinishInflate$1, reason: invalid class name */
    public final class AnonymousClass1 implements View.OnClickListener {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ NormalSwitchWidget this$0;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            switch (this.$r8$classId) {
                case 0:
                    COUIToolTips forgetTipsView = this.this$0.getForgetTipsView();
                    if (forgetTipsView != null) {
                        Button button = this.this$0.forgetPasswordButton;
                        if (button == null) {
                            button = null;
                        }
                        forgetTipsView.showWithDirection(button, 4, true);
                        break;
                    }
                    break;
                default:
                    OlockStateUtil.startOlockAppealActivity(this.this$0.getContext());
                    break;
            }
        }
    }

    public NormalSwitchWidget(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        NormalSwitchWidget$whiteSwanForgetButtonRunnable$1 normalSwitchWidget$whiteSwanForgetButtonRunnable$1 = new NormalSwitchWidget$whiteSwanForgetButtonRunnable$1();
        normalSwitchWidget$whiteSwanForgetButtonRunnable$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.whiteSwanForgetButtonRunnable = normalSwitchWidget$whiteSwanForgetButtonRunnable$1;
    }

    public final void dismissTipsViewSafely() {
        COUIToolTips cOUIToolTips = this.forgetTipsView;
        if (cOUIToolTips == null || !cOUIToolTips.isShowing()) {
            return;
        }
        KgdLogUtil.i(TAG, "dismissTipsViewSafely()");
        COUIToolTips cOUIToolTips2 = this.forgetTipsView;
        if (cOUIToolTips2 != null) {
            cOUIToolTips2.dismiss();
        }
    }

    public final COUIToolTips getForgetTipsView() {
        return this.forgetTipsView;
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        removeCallbacks(this.whiteSwanForgetButtonRunnable);
        post(this.whiteSwanForgetButtonRunnable);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        removeCallbacks(this.whiteSwanForgetButtonRunnable);
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onFinishInflate() throws Resources.NotFoundException {
        super.onFinishInflate();
        this.forgetPasswordButton = (Button) requireViewById(R.id.forgetPasswordButton);
        this.olockForgetPasswordButton = (Button) requireViewById(R.id.olockForgetPasswordButton);
        Button button = this.forgetPasswordButton;
        if (button == null) {
            button = null;
        }
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(0);
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        button.setOnClickListener(anonymousClass1);
        Button button2 = this.forgetPasswordButton;
        if (button2 == null) {
            button2 = null;
        }
        button2.setOnTouchListener(new SecurityButtonTouchListener(null));
        int i = 1;
        COUIToolTips cOUIToolTips = new COUIToolTips(getContext(), 1);
        cOUIToolTips.setDismissOnTouchOutside(true);
        FeatureOption.INSTANCE.getClass();
        if (FeatureOption.isExpRegion()) {
            cOUIToolTips.setContent(getContext().getString(R.string.kgd_forget_password_resume_tip));
        } else {
            BrandUtils.INSTANCE.getClass();
            if (BrandUtils.isRealme) {
                cOUIToolTips.setContent(getContext().getString(R.string.kgd_forget_password_resume_tip_flavor_one));
            } else {
                cOUIToolTips.setContent(getContext().getString(R.string.kgd_forget_password_resume_tip_oplus));
            }
        }
        this.forgetTipsView = cOUIToolTips;
        Button button3 = this.olockForgetPasswordButton;
        if (button3 != null) {
            AnonymousClass1 anonymousClass12 = new AnonymousClass1(i);
            anonymousClass12.this$0 = this;
            VarHandle.storeStoreFence();
            button3.setOnClickListener(anonymousClass12);
        }
        Button button4 = (Button) requireViewById(R.id.showPasswordButton);
        this.showPasswordButton = button4;
        if (button4 == null) {
            button4 = null;
        }
        button4.setTextSize(0, getResources().getDimension(R.dimen.kgd_security_forget_btn_text_size));
        KeyguardFeatureOption.INSTANCE.getClass();
        if (KeyguardFeatureOption.isSupportUdfps()) {
            KeyguardFingerprintUtils keyguardFingerprintUtils = KeyguardFingerprintUtils.INSTANCE;
            int iconMarginBottomProp = keyguardFingerprintUtils.getIconMarginBottomProp();
            int pressedIconSize = keyguardFingerprintUtils.getPressedIconSize();
            int dimensionPixelOffset = getResources().getDimensionPixelOffset(R.dimen.kgd_security_show_pwd_btn_margin_bottom);
            if (iconMarginBottomProp > 0) {
                Button button5 = this.showPasswordButton;
                if (button5 == null) {
                    button5 = null;
                }
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) button5.getLayoutParams();
                int i2 = (pressedIconSize / 2) + iconMarginBottomProp + dimensionPixelOffset;
                if (i2 != layoutParams.bottomMargin) {
                    layoutParams.bottomMargin = i2;
                    Button button6 = this.showPasswordButton;
                    (button6 != null ? button6 : null).setLayoutParams(layoutParams);
                }
            }
        }
        updateWhiteSwanForgetPasswordButtonBottomMargin();
        COUIToolTips cOUIToolTips2 = this.forgetTipsView;
        if (cOUIToolTips2 != null) {
            cOUIToolTips2.setFocusable(false);
        }
    }

    public final void onWrapperStateChangeFinish(OplusKsState oplusKsState, OplusKsState oplusKsState2) {
        dismissTipsViewSafely();
        if (oplusKsState2 == OplusKsState.STATE_LOCKOUT) {
            Button button = this.forgetPasswordButton;
            if (button == null) {
                button = null;
            }
            button.setVisibility((KeyguardCustomizeManager.Companion.getInstance().needDisableForgetPassword() || OlockStateUtil.INSTANCE.getSafeModeEnable()) ? 4 : 0);
        }
    }

    public final void onWrapperStateChangeStart(OplusKsState oplusKsState, OplusKsState oplusKsState2) {
        dismissTipsViewSafely();
    }

    public final void setForgetTipsView(COUIToolTips cOUIToolTips) {
        this.forgetTipsView = cOUIToolTips;
    }

    public final void updateWhiteSwanForgetPasswordButtonBottomMargin() {
        Button button;
        FeatureOption.INSTANCE.getClass();
        if (!FeatureOption.isWhiteSwanFoldDevice() || (button = this.forgetPasswordButton) == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = button.getLayoutParams();
        FrameLayout.LayoutParams layoutParams2 = layoutParams instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams : null;
        if (layoutParams2 == null) {
            KgdLogUtil.w(TAG, "forgetPasswordButton LayoutParams is not FrameLayout.LayoutParams");
            return;
        }
        layoutParams2.bottomMargin = getResources().getDimensionPixelSize(DeviceStateController.getInstance().isOpenOrHalfOpen() ? R.dimen.kgd_security_forget_btn_margin_bottom_WhiteSwanFolding : R.dimen.kgd_security_forget_btn_margin_bottom);
        Button button2 = this.forgetPasswordButton;
        (button2 != null ? button2 : null).setLayoutParams(layoutParams2);
    }
}
