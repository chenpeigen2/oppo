package com.oplus.systemui.statusbar.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.res.Resources;
import android.util.Log;
import android.util.Property;
import android.view.View;
import com.android.keyguard.CarrierText;
import com.android.keyguard.CarrierTextController;
import com.android.keyguard.CarrierTextManager;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.logging.CarrierTextManagerLogger;
import com.android.keyguard.logging.KeyguardLogger;
import com.android.systemui.R;
import com.android.systemui.keyguard.KeyguardService$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.statusbar.SysuiStatusBarStateController;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.coui.appcompat.animation.COUIEaseInterpolator;
import com.oplus.keyguard.security.view.OplusKeyguardSimInputViewController$$ExternalSyntheticOutline0;
import com.oplus.systemui.qs.OplusQSCarrierTextController;
import com.oplusos.systemui.common.util.LogUtil;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusStatCarrierTextController extends CarrierTextController implements OplusQSCarrierTextController.CarrierTextCallback, ConfigurationController.ConfigurationListener {
    public static final Companion Companion = new Companion();
    private static final String TAG = "OplusStatCarrierTextController";
    private ValueAnimator carrierTextAnimator;
    private final ConfigurationController configurationController;
    private final KeyguardLogger keyguardLogger;
    private final CarrierTextManagerLogger logger;
    private final OplusQSCarrierTextController oplusQSCarrierTextController;
    public int statusBarState;
    private final SysuiStatusBarStateController statusBarStateController;
    private final OplusStatCarrierTextController$statusBarStateListener$1 statusBarStateListener;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [com.oplus.systemui.statusbar.widget.OplusStatCarrierTextController$statusBarStateListener$1] */
    public OplusStatCarrierTextController(OplusQSCarrierTextController oplusQSCarrierTextController, ConfigurationController configurationController, CarrierText carrierText, CarrierTextManager.Builder builder, KeyguardUpdateMonitor keyguardUpdateMonitor, SysuiStatusBarStateController sysuiStatusBarStateController, CarrierTextManagerLogger carrierTextManagerLogger, KeyguardLogger keyguardLogger) {
        super(carrierText, builder, keyguardUpdateMonitor);
        this.oplusQSCarrierTextController = oplusQSCarrierTextController;
        this.configurationController = configurationController;
        this.statusBarStateController = sysuiStatusBarStateController;
        this.logger = carrierTextManagerLogger;
        this.keyguardLogger = keyguardLogger;
        this.statusBarState = -1;
        this.statusBarStateListener = new StatusBarStateController.StateListener() { // from class: com.oplus.systemui.statusbar.widget.OplusStatCarrierTextController$statusBarStateListener$1
            @Override // com.android.systemui.plugins.statusbar.StatusBarStateController.StateListener
            public final void onStateChanged(int i) {
                super.onStateChanged(i);
                OplusStatCarrierTextController oplusStatCarrierTextController = this.this$0;
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                    Log.d("SystemUi--Keyguard", OplusKeyguardSimInputViewController$$ExternalSyntheticOutline0.m("onStateChanged ", oplusStatCarrierTextController.statusBarState, i, " -> ", "OplusStatCarrierTextController-->"));
                }
                OplusStatCarrierTextController oplusStatCarrierTextController2 = this.this$0;
                oplusStatCarrierTextController2.statusBarState = i;
                if (i == 2) {
                    OplusStatCarrierTextController.access$animateDisappear(oplusStatCarrierTextController2);
                } else {
                    OplusStatCarrierTextController.access$animateAppear(oplusStatCarrierTextController2);
                }
            }
        };
    }

    public static final void access$animateAppear(final OplusStatCarrierTextController oplusStatCarrierTextController) {
        ValueAnimator valueAnimator = oplusStatCarrierTextController.carrierTextAnimator;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
        }
        ValueAnimator valueAnimator2 = oplusStatCarrierTextController.carrierTextAnimator;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        oplusStatCarrierTextController.carrierTextAnimator = null;
        if (((CarrierText) oplusStatCarrierTextController.mView).getVisibility() == 0 && ((CarrierText) oplusStatCarrierTextController.mView).getAlpha() == 1.0f) {
            LogUtil.i$default("Keyguard", TAG, "no animateAppear required", null, 8);
            return;
        }
        if (((CarrierText) oplusStatCarrierTextController.mView).getVisibility() == 4 || ((CarrierText) oplusStatCarrierTextController.mView).getAlpha() == 0.0f) {
            ((CarrierText) oplusStatCarrierTextController.mView).setVisibility(0);
            ((CarrierText) oplusStatCarrierTextController.mView).setAlpha(0.0f);
        }
        View view = oplusStatCarrierTextController.mView;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.ALPHA, ((CarrierText) view).getAlpha(), 1.0f);
        objectAnimatorOfFloat.setDuration(200L);
        objectAnimatorOfFloat.setInterpolator(new COUIEaseInterpolator());
        objectAnimatorOfFloat.setStartDelay(100L);
        objectAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.oplus.systemui.statusbar.widget.OplusStatCarrierTextController$animateAppear$1$1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                this.this$0.showCarrierInternal();
            }
        });
        oplusStatCarrierTextController.carrierTextAnimator = objectAnimatorOfFloat;
        objectAnimatorOfFloat.start();
    }

    public static final void access$animateDisappear(final OplusStatCarrierTextController oplusStatCarrierTextController) {
        ValueAnimator valueAnimator = oplusStatCarrierTextController.carrierTextAnimator;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
        }
        ValueAnimator valueAnimator2 = oplusStatCarrierTextController.carrierTextAnimator;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        oplusStatCarrierTextController.carrierTextAnimator = null;
        if (((CarrierText) oplusStatCarrierTextController.mView).getVisibility() != 0 || ((CarrierText) oplusStatCarrierTextController.mView).getAlpha() == 0.0f) {
            LogUtil.i$default("Keyguard", TAG, "no animateDisappear required", null, 8);
            oplusStatCarrierTextController.hideCarrierInternal();
            return;
        }
        View view = oplusStatCarrierTextController.mView;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.ALPHA, ((CarrierText) view).getAlpha(), 0.0f);
        objectAnimatorOfFloat.setDuration(200L);
        objectAnimatorOfFloat.setInterpolator(new COUIEaseInterpolator());
        objectAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.oplus.systemui.statusbar.widget.OplusStatCarrierTextController$animateDisappear$1$1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                this.this$0.hideCarrierInternal();
            }
        });
        oplusStatCarrierTextController.carrierTextAnimator = objectAnimatorOfFloat;
        objectAnimatorOfFloat.start();
    }

    public final void hideCarrierInternal() {
        this.keyguardLogger.log("Keyguard", LogLevel.DEBUG, "hideCarrierInternal", (Throwable) null);
        CarrierText carrierText = (CarrierText) this.mView;
        if (carrierText != null) {
            carrierText.setVisibility(4);
        }
        CarrierText carrierText2 = (CarrierText) this.mView;
        if (carrierText2 != null) {
            carrierText2.setAlpha(0.0f);
        }
    }

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public final void onDensityOrFontScaleChanged() throws Resources.NotFoundException {
        Resources resources = ((CarrierText) this.mView).getContext().getApplicationContext().getResources();
        int i = resources.getConfiguration().densityDpi;
        int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.status_bar_operator_name_text_size);
        ((CarrierText) this.mView).setTextSize(0, dimensionPixelSize);
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_STATUSBAR)) {
            Log.d("SystemUi--Statusbar", OplusKeyguardSimInputViewController$$ExternalSyntheticOutline0.m("onDensityOrFontScaleChanged densityDpi=", i, dimensionPixelSize, " dimenPx=", "OplusStatCarrierTextController-->"));
        }
    }

    @Override // com.android.keyguard.CarrierTextController, com.android.systemui.util.ViewController
    public final void onInit() {
        super.onInit();
        this.oplusQSCarrierTextController.updateCarrierTextInBgThread(false);
        SysuiStatusBarStateController sysuiStatusBarStateController = this.statusBarStateController;
        sysuiStatusBarStateController.addCallback(this.statusBarStateListener);
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            KeyguardService$$ExternalSyntheticOutline0.m(sysuiStatusBarStateController.getState(), "onInit state: ", "OplusStatCarrierTextController-->", "SystemUi--Keyguard");
        }
        if (this.statusBarState == 2) {
            hideCarrierInternal();
        } else {
            showCarrierInternal();
        }
        ((OplusStatCarrierText) this.mView).setLogger(this.logger);
    }

    @Override // com.android.keyguard.CarrierTextController, com.android.systemui.util.ViewController
    public final void onViewAttached() {
        ((CarrierText) this.mView).setSelected(true);
        this.oplusQSCarrierTextController.setListening(this);
        this.configurationController.addCallback(this);
    }

    @Override // com.android.keyguard.CarrierTextController, com.android.systemui.util.ViewController
    public final void onViewDetached() {
        ((CarrierText) this.mView).setSelected(false);
        this.oplusQSCarrierTextController.removeCallback(this);
        this.configurationController.removeCallback(this);
    }

    @Override // com.oplus.systemui.qs.OplusQSCarrierTextController.CarrierTextCallback
    public void setVisible(boolean z) {
        View view = this.mView;
        if (z) {
            ((CarrierText) view).setVisibility(0);
        } else {
            ((CarrierText) view).setText("");
            ((CarrierText) this.mView).setVisibility(8);
        }
    }

    public final void showCarrierInternal() {
        this.keyguardLogger.log("Keyguard", LogLevel.DEBUG, "showCarrierInternal", (Throwable) null);
        CarrierText carrierText = (CarrierText) this.mView;
        if (carrierText != null) {
            carrierText.setVisibility(0);
        }
        CarrierText carrierText2 = (CarrierText) this.mView;
        if (carrierText2 != null) {
            carrierText2.setAlpha(1.0f);
        }
    }

    @Override // com.oplus.systemui.qs.OplusQSCarrierTextController.CarrierTextCallback
    public void updateCarrierInfo(OplusQSCarrierTextController.OplusCarrierTextCallbackInfo oplusCarrierTextCallbackInfo) {
        if (oplusCarrierTextCallbackInfo.carrierText == null || Intrinsics.areEqual(((CarrierText) this.mView).getText(), oplusCarrierTextCallbackInfo.carrierText)) {
            return;
        }
        ((CarrierText) this.mView).setText(oplusCarrierTextCallbackInfo.carrierText);
    }
}
