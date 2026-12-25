package com.oplus.systemui.keyguard;

import android.content.Context;
import android.os.Handler;
import android.util.Log;
import android.view.View;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.OplusKeyguardDependencyEx;
import com.android.keyguard.base.OplusKeyguardCtrl;
import com.android.systemui.DependencyEx;
import com.android.systemui.keyguard.shared.model.ClockSize;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.oplus.systemui.aod.display.SmoothTransitionController;
import com.oplus.systemui.keyguard.clockstyle.KeyguardStyleClockControllerImpl;
import com.oplus.systemui.keyguard.clockstyle.KeyguardStyleServiceCallbackImpl;
import com.oplus.systemui.keyguard.wallpaper.observer.DefaultKeyguardInSettingsObserver;
import com.oplus.systemui.keyguard.wallpaper.uiengine.KeyguardEngineContainerController;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.SystemUIThreadUtil;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import kotlin.LazyKt__LazyJVMKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class OplusKgdImmersiveThemeController {
    public static final Companion Companion = new Companion();
    private static final String REASON_ANIM_UPDATE_IMMERSIVE = "animUpdateImmersive";
    private static final String REASON_ENTER_IMMERSIVE = "enterImmersive";
    private static final String TAG = "OplusKgdImmersiveThemeController";
    private final Context context;
    private final Lazy defaultKeyguardInSettingsObserver;
    private final kotlin.Lazy immersiveAlphaAnimation$delegate;
    public boolean isPanoramicAodState;
    private final Lazy keyguardEngineContainerController;
    private final Lazy keyguardStateController;
    private final OplusKgdImmersiveThemeController$keyguardStyleServiceCallback$1 keyguardStyleServiceCallback;
    private final Lazy keyguardUpdateMonitor;
    private ClockSize lastClockSize = ClockSize.SMALL;
    private final Lazy pictorialMediator;
    private final Lazy styleClockController;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    /* JADX WARN: Type inference failed for: r1v4, types: [com.oplus.systemui.keyguard.OplusKgdImmersiveThemeController$keyguardStyleServiceCallback$1] */
    public OplusKgdImmersiveThemeController(Context context, Lazy lazy, Lazy lazy2, Lazy lazy3, Lazy lazy4, Lazy lazy5, Lazy lazy6) {
        this.context = context;
        this.styleClockController = lazy;
        this.keyguardEngineContainerController = lazy2;
        this.defaultKeyguardInSettingsObserver = lazy3;
        this.pictorialMediator = lazy4;
        this.keyguardUpdateMonitor = lazy5;
        this.keyguardStateController = lazy6;
        OplusKgdImmersiveThemeController$$ExternalSyntheticLambda0 oplusKgdImmersiveThemeController$$ExternalSyntheticLambda0 = new OplusKgdImmersiveThemeController$$ExternalSyntheticLambda0();
        oplusKgdImmersiveThemeController$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.immersiveAlphaAnimation$delegate = LazyKt__LazyJVMKt.lazy(oplusKgdImmersiveThemeController$$ExternalSyntheticLambda0);
        this.keyguardStyleServiceCallback = new KeyguardStyleServiceCallbackImpl() { // from class: com.oplus.systemui.keyguard.OplusKgdImmersiveThemeController$keyguardStyleServiceCallback$1
            @Override // com.oplus.systemui.keyguard.clockstyle.KeyguardStyleServiceCallbackImpl
            public void onUiStateChanged(SmoothTransitionController.SmoothTransitionUiState smoothTransitionUiState, boolean z) {
                Handler mainHandler = SystemUIThreadUtil.getMainHandler();
                OplusKgdImmersiveThemeController oplusKgdImmersiveThemeController = this.this$0;
                OplusKgdImmersiveThemeController$keyguardStyleServiceCallback$1$onUiStateChanged$1 oplusKgdImmersiveThemeController$keyguardStyleServiceCallback$1$onUiStateChanged$1 = new OplusKgdImmersiveThemeController$keyguardStyleServiceCallback$1$onUiStateChanged$1();
                oplusKgdImmersiveThemeController$keyguardStyleServiceCallback$1$onUiStateChanged$1.this$0 = oplusKgdImmersiveThemeController;
                oplusKgdImmersiveThemeController$keyguardStyleServiceCallback$1$onUiStateChanged$1.$uiState = smoothTransitionUiState;
                VarHandle.storeStoreFence();
                mainHandler.post(oplusKgdImmersiveThemeController$keyguardStyleServiceCallback$1$onUiStateChanged$1);
            }
        };
    }

    private final COUISpringAnimation getImmersiveAlphaAnimation() {
        return (COUISpringAnimation) this.immersiveAlphaAnimation$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setClockAlpha(float f) {
        if (((KeyguardStateControllerImpl) ((KeyguardStateController) this.keyguardStateController.get())).mPrimaryBouncerShowing) {
            return;
        }
        ((KeyguardStyleClockControllerImpl) this.styleClockController.get()).setKeyguardStyleClockAlpha(REASON_ANIM_UPDATE_IMMERSIVE, f);
    }

    public final void enterImmersiveDirectly(String str) {
        View exactLockView;
        KgdLogUtil.i(TAG, "enterImmersiveDirectly-reason=".concat(str));
        if (((DefaultKeyguardInSettingsObserver) this.defaultKeyguardInSettingsObserver.get()).isDefaultKeyguard) {
            return;
        }
        OplusKeyguardCtrl oplusKeyguardCtrl = ((KeyguardEngineContainerController) this.keyguardEngineContainerController.get()).getOplusKeyguardCtrl();
        if (oplusKeyguardCtrl != null) {
            oplusKeyguardCtrl.hide();
            View exactLockView2 = oplusKeyguardCtrl.getExactLockView();
            if (exactLockView2 != null) {
                exactLockView2.setVisibility(4);
            }
        }
        setClockAlpha(1.0f);
        OplusKeyguardCtrl oplusKeyguardCtrl2 = ((KeyguardEngineContainerController) this.keyguardEngineContainerController.get()).getOplusKeyguardCtrl();
        if (oplusKeyguardCtrl2 != null && (exactLockView = oplusKeyguardCtrl2.getExactLockView()) != null) {
            exactLockView.setAlpha(0.0f);
        }
        ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusPictorialEngineController().updateKeyguardSlideAndEngineAlpha(0.0f);
    }

    public final void exitImmersiveDirectly(String str) {
        View exactLockView;
        KgdLogUtil.i(TAG, "exitImmersiveDirectly-reason=".concat(str));
        boolean z = ((DefaultKeyguardInSettingsObserver) this.defaultKeyguardInSettingsObserver.get()).isDefaultKeyguard;
        Lazy lazy = this.styleClockController;
        if (z) {
            if (((KeyguardStyleClockControllerImpl) lazy.get()).isEngineImmersive) {
                ((KeyguardStyleClockControllerImpl) this.styleClockController.get()).setEngineImmsersiveState(false);
                return;
            }
            return;
        }
        ((KeyguardStyleClockControllerImpl) lazy.get()).setEngineImmsersiveState(false);
        setClockAlpha(0.0f);
        OplusKeyguardCtrl oplusKeyguardCtrl = ((KeyguardEngineContainerController) this.keyguardEngineContainerController.get()).getOplusKeyguardCtrl();
        if (oplusKeyguardCtrl != null && (exactLockView = oplusKeyguardCtrl.getExactLockView()) != null) {
            exactLockView.setAlpha(1.0f);
        }
        ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusPictorialEngineController().updateKeyguardSlideAndEngineAlpha(1.0f);
    }

    public final void immersiveAnimateTo(float f, float f2) {
        View exactLockView;
        KgdLogUtil.i(TAG, "immersiveAnimateTo startValue=" + f + ",endValue=" + f2);
        getImmersiveAlphaAnimation().cancel();
        getImmersiveAlphaAnimation().setStartValue(f);
        boolean z = f2 == 1.0f;
        if (!((DefaultKeyguardInSettingsObserver) this.defaultKeyguardInSettingsObserver.get()).isDefaultKeyguard) {
            if (z) {
                ((KeyguardStyleClockControllerImpl) this.styleClockController.get()).setEngineImmsersiveState(true);
                setClockAlpha(0.0f);
            } else {
                OplusKeyguardCtrl oplusKeyguardCtrl = ((KeyguardEngineContainerController) this.keyguardEngineContainerController.get()).getOplusKeyguardCtrl();
                if (oplusKeyguardCtrl != null && ((exactLockView = oplusKeyguardCtrl.getExactLockView()) == null || exactLockView.getVisibility() != 0)) {
                    oplusKeyguardCtrl.show();
                    oplusKeyguardCtrl.reset();
                    View exactLockView2 = oplusKeyguardCtrl.getExactLockView();
                    if (exactLockView2 != null) {
                        exactLockView2.setVisibility(0);
                    }
                    View exactLockView3 = oplusKeyguardCtrl.getExactLockView();
                    if (exactLockView3 != null) {
                        exactLockView3.setAlpha(0.0f);
                    }
                }
            }
        }
        getImmersiveAlphaAnimation().animateToFinalPosition(f2);
    }

    public final void init() {
        SmoothTransitionController.Companion.getInstance(this.context).registerSmoothTransitionCallback(this.keyguardStyleServiceCallback, false, true);
    }

    public final void setClockSize(ClockSize clockSize) {
        View exactLockView;
        View exactLockView2;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", "OplusKgdImmersiveThemeController-->".concat("setClockSize clockSize : " + clockSize));
        }
        ClockSize clockSize2 = this.lastClockSize;
        ClockSize clockSize3 = ClockSize.IMMERSED;
        Float fValueOf = null;
        if (clockSize2 != clockSize3 && clockSize == clockSize3) {
            ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusPictorialEngineController().setImmersive(true);
            OplusKeyguardCtrl oplusKeyguardCtrl = ((KeyguardEngineContainerController) this.keyguardEngineContainerController.get()).getOplusKeyguardCtrl();
            if (oplusKeyguardCtrl != null && (exactLockView2 = oplusKeyguardCtrl.getExactLockView()) != null) {
                fValueOf = Float.valueOf(exactLockView2.getAlpha());
            }
            if (fValueOf != null) {
                float fFloatValue = fValueOf.floatValue();
                if (((KeyguardUpdateMonitor) this.keyguardUpdateMonitor.get()).isKeyguardVisible$1() || this.isPanoramicAodState) {
                    immersiveAnimateTo(1.0f - fFloatValue, 1.0f);
                } else {
                    if (!((DefaultKeyguardInSettingsObserver) this.defaultKeyguardInSettingsObserver.get()).isDefaultKeyguard) {
                        ((KeyguardStyleClockControllerImpl) this.styleClockController.get()).setEngineImmsersiveState(true);
                    }
                    enterImmersiveDirectly(REASON_ENTER_IMMERSIVE);
                }
            }
        } else if (clockSize2 == clockSize3 && clockSize != clockSize3) {
            ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusPictorialEngineController().setImmersive(false);
            OplusKeyguardCtrl oplusKeyguardCtrl2 = ((KeyguardEngineContainerController) this.keyguardEngineContainerController.get()).getOplusKeyguardCtrl();
            if (oplusKeyguardCtrl2 != null && (exactLockView = oplusKeyguardCtrl2.getExactLockView()) != null) {
                fValueOf = Float.valueOf(exactLockView.getAlpha());
            }
            if (fValueOf != null) {
                float fFloatValue2 = fValueOf.floatValue();
                if (((KeyguardUpdateMonitor) this.keyguardUpdateMonitor.get()).isKeyguardVisible$1() || this.isPanoramicAodState) {
                    immersiveAnimateTo(1.0f - fFloatValue2, 0.0f);
                } else {
                    exitImmersiveDirectly("exitImmersive");
                }
            }
        }
        this.lastClockSize = clockSize;
    }
}
