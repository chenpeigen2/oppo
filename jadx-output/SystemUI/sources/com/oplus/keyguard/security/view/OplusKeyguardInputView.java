package com.oplus.keyguard.security.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.android.keyguard.KeyguardInputView;
import com.android.keyguard.KeyguardSecurityContainer;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.Dependency;
import com.android.systemui.R;
import com.android.systemui.statusbar.OlockStateUtil;
import com.oplus.keyguard.security.anim.OplusKsState;
import com.oplus.keyguard.security.widget.NormalSwitchWidget;
import com.oplusos.keyguard.utils.KeyguardThreadUtil;
import com.oplusos.keyguard.utils.KgdLogUtil;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class OplusKeyguardInputView extends KeyguardInputView {
    public static final Companion Companion = new Companion();
    private static final String TAG = "OplusKeyguardInputView";
    private View backView;
    private Button olockForgetHelpButton;
    private TextView olockHelperView;
    private View olockHelperViewContainer;
    private View olockInputTpisView;
    private final OplusKeyguardInputView$olockStateCallback$1 olockStateCallback;
    private OplusKeyguardOlockView olockView;
    private View olockhelperBackButton;
    private TextView secureLockDeviceTipsView;
    private View showPwdButton;
    private NormalSwitchWidget switchWidget;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.keyguard.security.view.OplusKeyguardInputView$onFinishInflate$1, reason: invalid class name */
    /* loaded from: classes2.dex */
    public final class AnonymousClass1 implements Runnable {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ OplusKeyguardInputView this$0;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.oplus.keyguard.security.view.OplusKeyguardInputView$onFinishInflate$1$1, reason: invalid class name and collision with other inner class name */
        /* loaded from: classes8.dex */
        public final class RunnableC06571 implements Runnable {
            public /* synthetic */ boolean $isSupported;
            public /* synthetic */ OplusKeyguardInputView this$0;

            @Override // java.lang.Runnable
            public final void run() {
                boolean z = this.$isSupported;
                OplusKeyguardInputView oplusKeyguardInputView = this.this$0;
                if (z) {
                    Button olockForgetHelpButton = oplusKeyguardInputView.getOlockForgetHelpButton();
                    if (olockForgetHelpButton != null) {
                        olockForgetHelpButton.setText(R.string.keyguard_olock_button_personal_information);
                    }
                    TextView textView = this.this$0.olockHelperView;
                    if (textView != null) {
                        textView.setText(R.string.keyguard_olock_button_personal_information);
                    }
                } else {
                    Button olockForgetHelpButton2 = oplusKeyguardInputView.getOlockForgetHelpButton();
                    if (olockForgetHelpButton2 != null) {
                        olockForgetHelpButton2.setText(R.string.keyguard_olock_button_forget_appeal);
                    }
                    TextView textView2 = this.this$0.olockHelperView;
                    if (textView2 != null) {
                        textView2.setText(R.string.keyguard_olock_button_appeal);
                    }
                }
                Button olockForgetHelpButton3 = this.this$0.getOlockForgetHelpButton();
                if (olockForgetHelpButton3 != null) {
                    olockForgetHelpButton3.setVisibility(0);
                }
                TextView textView3 = this.this$0.olockHelperView;
                if (textView3 != null) {
                    textView3.setVisibility(0);
                }
            }
        }

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            switch (this.$r8$classId) {
                case 0:
                    OlockStateUtil olockStateUtil = OlockStateUtil.INSTANCE;
                    if (olockStateUtil.getOlockTriggerMode() != 2 && olockStateUtil.getOlockTriggerMode() == 1) {
                        boolean zFirstGetIsSafeSupportPersonVerifyIntent = OlockStateUtil.firstGetIsSafeSupportPersonVerifyIntent(this.this$0.getContext());
                        olockStateUtil.setSafeSupportPersonVerifyIntent(zFirstGetIsSafeSupportPersonVerifyIntent);
                        OplusLockIconView$$ExternalSyntheticOutline0.m5137m("isSupported=", OplusKeyguardInputView.TAG, zFirstGetIsSafeSupportPersonVerifyIntent);
                        KeyguardThreadUtil.Companion companion = KeyguardThreadUtil.Companion;
                        OplusKeyguardInputView oplusKeyguardInputView = this.this$0;
                        RunnableC06571 runnableC06571 = new RunnableC06571();
                        runnableC06571.$isSupported = zFirstGetIsSafeSupportPersonVerifyIntent;
                        runnableC06571.this$0 = oplusKeyguardInputView;
                        VarHandle.storeStoreFence();
                        companion.postOnMainThread(runnableC06571);
                        break;
                    }
                    break;
                default:
                    View backView = this.this$0.getBackView();
                    if (backView != null) {
                        backView.setVisibility(8);
                        break;
                    }
                    break;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.keyguard.security.view.OplusKeyguardInputView$setOnShowPwdClickListener$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes4.dex */
    public final class ViewOnClickListenerC19821 implements View.OnClickListener {
        public /* synthetic */ Function0 $listener;

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.$listener.invoke();
        }
    }

    public OplusKeyguardInputView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        OplusKeyguardInputView$olockStateCallback$1 oplusKeyguardInputView$olockStateCallback$1 = new OplusKeyguardInputView$olockStateCallback$1();
        oplusKeyguardInputView$olockStateCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.olockStateCallback = oplusKeyguardInputView$olockStateCallback$1;
    }

    public final View getBackView() {
        return this.backView;
    }

    public final Button getOlockForgetHelpButton() {
        return this.olockForgetHelpButton;
    }

    public final View getOlockHelperViewContainer() {
        return this.olockHelperViewContainer;
    }

    public final View getOlockInputTpisView() {
        return this.olockInputTpisView;
    }

    public final OplusKeyguardOlockView getOlockView() {
        return this.olockView;
    }

    public final TextView getSecureLockDeviceTipsView() {
        return this.secureLockDeviceTipsView;
    }

    @Override // com.android.keyguard.KeyguardInputView
    public CharSequence getTitle() {
        return "";
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        OlockStateUtil.registerCallback(this.olockStateCallback);
        ViewParent parent = getParent();
        ViewParent parent2 = parent != null ? parent.getParent() : null;
        KeyguardSecurityContainer keyguardSecurityContainer = parent2 instanceof KeyguardSecurityContainer ? (KeyguardSecurityContainer) parent2 : null;
        if (keyguardSecurityContainer == null) {
            KgdLogUtil.w(TAG, "Container is null, cannot create back button");
            return;
        }
        View viewFindViewById = keyguardSecurityContainer.findViewById(R.id.olock_back_button);
        View view = viewFindViewById;
        if (viewFindViewById == null) {
            ImageButton imageButton = new ImageButton(getContext());
            imageButton.setId(R.id.olock_back_button);
            imageButton.setImageResource(R.drawable.olock_back_button);
            imageButton.setBackgroundColor(imageButton.getContext().getColor(R.color.transparent));
            imageButton.setVisibility(8);
            imageButton.setContentDescription(imageButton.getContext().getString(R.string.accessibility_back));
            ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(getResources().getDimensionPixelSize(R.dimen.keyguard_olock_back_button_size), getResources().getDimensionPixelSize(R.dimen.keyguard_olock_back_button_size));
            layoutParams.startToStart = 0;
            layoutParams.topToTop = 0;
            layoutParams.setMarginStart(getResources().getDimensionPixelSize(R.dimen.keyguard_olock_back_from_start));
            ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = getResources().getDimensionPixelSize(R.dimen.keyguard_olock_forget_button_from_top);
            keyguardSecurityContainer.addView(imageButton, layoutParams);
            view = imageButton;
        }
        this.backView = view;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        OlockStateUtil.unRegisterCallback(this.olockStateCallback);
    }

    @Override // com.android.keyguard.KeyguardInputView, android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        this.showPwdButton = findViewById(R.id.showPasswordButton);
        this.switchWidget = (NormalSwitchWidget) findViewById(R.id.kgd_security_switch_widget);
        this.olockView = (OplusKeyguardOlockView) findViewById(R.id.oplusos_kgd_olock_view);
        this.olockHelperView = (TextView) findViewById(R.id.olock_appeal_button);
        this.olockInputTpisView = findViewById(R.id.olock_input_tips_text);
        Button button = (Button) findViewById(R.id.olockForgetPasswordButton);
        this.olockForgetHelpButton = button;
        int i = 8;
        if (button != null) {
            button.setVisibility(8);
        }
        TextView textView = this.olockHelperView;
        if (textView != null) {
            textView.setVisibility(8);
        }
        TextView textView2 = (TextView) findViewById(R.id.secure_lock_device_tips);
        this.secureLockDeviceTipsView = textView2;
        int i2 = 0;
        if (textView2 != null) {
            if (((KeyguardUpdateMonitor) Dependency.sDependency.getDependencyInner(KeyguardUpdateMonitor.class)).getIsSecureLockDeviceEnabled() && !OlockStateUtil.INSTANCE.getSafeModeEnable()) {
                i = 0;
            }
            textView2.setVisibility(i);
        }
        KeyguardThreadUtil.Companion companion = KeyguardThreadUtil.Companion;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(i2);
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        companion.runOnWorkThread(anonymousClass1);
    }

    public final void onPause() {
        NormalSwitchWidget normalSwitchWidget = this.switchWidget;
        if (normalSwitchWidget != null) {
            normalSwitchWidget.dismissTipsViewSafely();
        }
    }

    public void onStateChangeFinish(OplusKsState oplusKsState, OplusKsState oplusKsState2) {
        NormalSwitchWidget normalSwitchWidget = this.switchWidget;
        if (normalSwitchWidget != null) {
            normalSwitchWidget.onWrapperStateChangeFinish(oplusKsState, oplusKsState2);
        }
    }

    public void onStateChangedStart(OplusKsState oplusKsState, OplusKsState oplusKsState2) {
        NormalSwitchWidget normalSwitchWidget = this.switchWidget;
        if (normalSwitchWidget != null) {
            normalSwitchWidget.onWrapperStateChangeStart(oplusKsState, oplusKsState2);
        }
    }

    public final void setBackClick(View.OnClickListener onClickListener) {
        View view = this.backView;
        if (view != null) {
            view.setOnClickListener(onClickListener);
        }
    }

    public final void setBackView(View view) {
        this.backView = view;
    }

    public final void setOlockForgetHelpButton(Button button) {
        this.olockForgetHelpButton = button;
    }

    public final void setOlockHelperViewListener(View.OnClickListener onClickListener) {
        TextView textView = this.olockHelperView;
        if (textView != null) {
            textView.setOnClickListener(onClickListener);
        }
    }

    public final void setOlockInputTpisView(View view) {
        this.olockInputTpisView = view;
    }

    public final void setOlockUnlockClick(View.OnClickListener onClickListener) {
        OplusKeyguardOlockView oplusKeyguardOlockView = this.olockView;
        if (oplusKeyguardOlockView != null) {
            oplusKeyguardOlockView.setUnlockListen(onClickListener);
        }
    }

    public final void setOlockView(OplusKeyguardOlockView oplusKeyguardOlockView) {
        this.olockView = oplusKeyguardOlockView;
    }

    public final void setOlockhelperBackButtonListener(View.OnClickListener onClickListener) {
        View view = this.olockhelperBackButton;
        if (view != null) {
            view.setOnClickListener(onClickListener);
        }
    }

    public final void setOnShowPwdClickListener(Function0 function0) {
        View view = this.showPwdButton;
        if (view != null) {
            ViewOnClickListenerC19821 viewOnClickListenerC19821 = new ViewOnClickListenerC19821();
            viewOnClickListenerC19821.$listener = function0;
            VarHandle.storeStoreFence();
            view.setOnClickListener(viewOnClickListenerC19821);
        }
    }

    public final void setSecureLockDeviceTipsView(TextView textView) {
        this.secureLockDeviceTipsView = textView;
    }
}
