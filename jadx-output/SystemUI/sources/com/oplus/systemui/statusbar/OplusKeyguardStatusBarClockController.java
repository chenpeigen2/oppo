package com.oplus.systemui.statusbar;

import android.animation.ObjectAnimator;
import android.util.Log;
import android.util.Property;
import android.view.View;
import com.android.keyguard.logging.KeyguardLogger;
import com.android.systemui.Dependency;
import com.android.systemui.keyguard.KeyguardService$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.coui.appcompat.animation.COUIEaseInterpolator;
import com.oplus.systemui.statusbar.widget.OplusKeyguardStatusBarClock;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusKeyguardStatusBarClockController {
    public static final Companion Companion = new Companion();
    public static final String TAG = "OplusKeyguardStatClockController";
    private ObjectAnimator clockAnimator;
    private OplusKeyguardStatusBarClock keyguardStatusBarClock;
    private KeyguardLogger logger;
    public int statusBarState = -1;
    private final OplusKeyguardStatusBarClockController$statusBarStateListener$1 statusBarStateListener;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    public OplusKeyguardStatusBarClockController(KeyguardLogger keyguardLogger) {
        this.logger = keyguardLogger;
        OplusKeyguardStatusBarClockController$statusBarStateListener$1 oplusKeyguardStatusBarClockController$statusBarStateListener$1 = new OplusKeyguardStatusBarClockController$statusBarStateListener$1();
        oplusKeyguardStatusBarClockController$statusBarStateListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.statusBarStateListener = oplusKeyguardStatusBarClockController$statusBarStateListener$1;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0060  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void access$animateAppear(com.oplus.systemui.statusbar.OplusKeyguardStatusBarClockController r6) {
        /*
            android.animation.ObjectAnimator r0 = r6.clockAnimator
            if (r0 == 0) goto L7
            r0.removeAllListeners()
        L7:
            android.animation.ObjectAnimator r0 = r6.clockAnimator
            if (r0 == 0) goto Le
            r0.cancel()
        Le:
            r0 = 0
            r6.clockAnimator = r0
            com.oplus.systemui.statusbar.widget.OplusKeyguardStatusBarClock r1 = r6.keyguardStatusBarClock
            r2 = 1065353216(0x3f800000, float:1.0)
            if (r1 == 0) goto L3e
            int r1 = r1.getVisibility()
            if (r1 != 0) goto L3e
            com.oplus.systemui.statusbar.widget.OplusKeyguardStatusBarClock r1 = r6.keyguardStatusBarClock
            if (r1 == 0) goto L2a
            float r1 = r1.getAlpha()
            java.lang.Float r1 = java.lang.Float.valueOf(r1)
            goto L2b
        L2a:
            r1 = r0
        L2b:
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            if (r1 == 0) goto L3e
            java.lang.String r6 = "no animateAppear required"
            r1 = 8
            java.lang.String r2 = "Keyguard"
            java.lang.String r3 = "OplusKeyguardStatClockController"
            com.oplusos.systemui.common.util.LogUtil.i$default(r2, r3, r6, r0, r1)
            return
        L3e:
            com.oplus.systemui.statusbar.widget.OplusKeyguardStatusBarClock r1 = r6.keyguardStatusBarClock
            r3 = 0
            r4 = 0
            if (r1 == 0) goto L4c
            int r1 = r1.getVisibility()
            r5 = 4
            if (r1 != r5) goto L4c
            goto L60
        L4c:
            com.oplus.systemui.statusbar.widget.OplusKeyguardStatusBarClock r1 = r6.keyguardStatusBarClock
            if (r1 == 0) goto L59
            float r1 = r1.getAlpha()
            java.lang.Float r1 = java.lang.Float.valueOf(r1)
            goto L5a
        L59:
            r1 = r0
        L5a:
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r4)
            if (r1 == 0) goto L6e
        L60:
            com.oplus.systemui.statusbar.widget.OplusKeyguardStatusBarClock r1 = r6.keyguardStatusBarClock
            if (r1 == 0) goto L67
            r1.setVisibility(r3)
        L67:
            com.oplus.systemui.statusbar.widget.OplusKeyguardStatusBarClock r1 = r6.keyguardStatusBarClock
            if (r1 == 0) goto L6e
            r1.setAlpha(r4)
        L6e:
            com.oplus.systemui.statusbar.widget.OplusKeyguardStatusBarClock r1 = r6.keyguardStatusBarClock
            if (r1 == 0) goto L9e
            android.util.Property r0 = android.view.View.ALPHA
            float r4 = r1.getAlpha()
            r5 = 2
            float[] r5 = new float[r5]
            r5[r3] = r4
            r4 = 1
            r5[r4] = r2
            android.animation.ObjectAnimator r0 = android.animation.ObjectAnimator.ofFloat(r1, r0, r5)
            r1 = 200(0xc8, double:9.9E-322)
            r0.setDuration(r1)
            com.coui.appcompat.animation.COUIEaseInterpolator r1 = new com.coui.appcompat.animation.COUIEaseInterpolator
            r1.<init>()
            r0.setInterpolator(r1)
            r1 = 100
            r0.setStartDelay(r1)
            com.oplus.systemui.statusbar.OplusKeyguardStatusBarClockController$animateAppear$1$1$1 r1 = new com.oplus.systemui.statusbar.OplusKeyguardStatusBarClockController$animateAppear$1$1$1
            r1.<init>(r6, r3)
            r0.addListener(r1)
        L9e:
            r6.clockAnimator = r0
            if (r0 == 0) goto La5
            r0.start()
        La5:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.statusbar.OplusKeyguardStatusBarClockController.access$animateAppear(com.oplus.systemui.statusbar.OplusKeyguardStatusBarClockController):void");
    }

    public static final void access$animateDisappear(OplusKeyguardStatusBarClockController oplusKeyguardStatusBarClockController) {
        ObjectAnimator objectAnimator = oplusKeyguardStatusBarClockController.clockAnimator;
        if (objectAnimator != null) {
            objectAnimator.removeAllListeners();
        }
        ObjectAnimator objectAnimator2 = oplusKeyguardStatusBarClockController.clockAnimator;
        if (objectAnimator2 != null) {
            objectAnimator2.cancel();
        }
        ObjectAnimator objectAnimatorOfFloat = null;
        oplusKeyguardStatusBarClockController.clockAnimator = null;
        OplusKeyguardStatusBarClock oplusKeyguardStatusBarClock = oplusKeyguardStatusBarClockController.keyguardStatusBarClock;
        if (oplusKeyguardStatusBarClock != null && oplusKeyguardStatusBarClock.getVisibility() == 0) {
            OplusKeyguardStatusBarClock oplusKeyguardStatusBarClock2 = oplusKeyguardStatusBarClockController.keyguardStatusBarClock;
            if (!Intrinsics.areEqual(oplusKeyguardStatusBarClock2 != null ? Float.valueOf(oplusKeyguardStatusBarClock2.getAlpha()) : null, 0.0f)) {
                OplusKeyguardStatusBarClock oplusKeyguardStatusBarClock3 = oplusKeyguardStatusBarClockController.keyguardStatusBarClock;
                if (oplusKeyguardStatusBarClock3 != null) {
                    objectAnimatorOfFloat = ObjectAnimator.ofFloat(oplusKeyguardStatusBarClock3, (Property<OplusKeyguardStatusBarClock, Float>) View.ALPHA, oplusKeyguardStatusBarClock3.getAlpha(), 0.0f);
                    objectAnimatorOfFloat.setDuration(200L);
                    objectAnimatorOfFloat.setInterpolator(new COUIEaseInterpolator());
                    objectAnimatorOfFloat.addListener(new OplusKeyguardStatusBarClockController$animateAppear$1$1$1(oplusKeyguardStatusBarClockController, 1));
                }
                oplusKeyguardStatusBarClockController.clockAnimator = objectAnimatorOfFloat;
                if (objectAnimatorOfFloat != null) {
                    objectAnimatorOfFloat.start();
                    return;
                }
                return;
            }
        }
        LogUtil.i$default("Keyguard", TAG, "no animateDisappear required", null, 8);
        oplusKeyguardStatusBarClockController.hideClockInternal();
    }

    public final void bindView(OplusKeyguardStatusBarClock oplusKeyguardStatusBarClock) {
        this.keyguardStatusBarClock = oplusKeyguardStatusBarClock;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", "OplusKeyguardStatClockController-->".concat("bindView " + oplusKeyguardStatusBarClock));
        }
    }

    public final void hideClockInternal() {
        this.logger.log(TAG, LogLevel.DEBUG, "hideClockInternal", (Throwable) null);
        OplusKeyguardStatusBarClock oplusKeyguardStatusBarClock = this.keyguardStatusBarClock;
        if (oplusKeyguardStatusBarClock != null) {
            oplusKeyguardStatusBarClock.setVisibility(4);
        }
        OplusKeyguardStatusBarClock oplusKeyguardStatusBarClock2 = this.keyguardStatusBarClock;
        if (oplusKeyguardStatusBarClock2 != null) {
            oplusKeyguardStatusBarClock2.setAlpha(0.0f);
        }
    }

    public final void onViewAttached() {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", "OplusKeyguardStatClockController-->onViewAttached");
        }
        StatusBarStateController statusBarStateController = (StatusBarStateController) Dependency.sDependency.getDependencyInner(StatusBarStateController.class);
        statusBarStateController.addCallback(this.statusBarStateListener);
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            KeyguardService$$ExternalSyntheticOutline0.m(statusBarStateController.getState(), "onViewAttached state: ", "OplusKeyguardStatClockController-->", "SystemUi--Keyguard");
        }
        int state = statusBarStateController.getState();
        this.statusBarState = state;
        if (state == 2) {
            showClockInternal();
        } else {
            hideClockInternal();
        }
    }

    public final void onViewDetached() {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", "OplusKeyguardStatClockController-->onViewDetached");
        }
        ((StatusBarStateController) Dependency.sDependency.getDependencyInner(StatusBarStateController.class)).removeCallback(this.statusBarStateListener);
    }

    public final void showClockInternal() {
        this.logger.log(TAG, LogLevel.DEBUG, "showClockInternal", (Throwable) null);
        OplusKeyguardStatusBarClock oplusKeyguardStatusBarClock = this.keyguardStatusBarClock;
        if (oplusKeyguardStatusBarClock != null) {
            oplusKeyguardStatusBarClock.setVisibility(0);
        }
        OplusKeyguardStatusBarClock oplusKeyguardStatusBarClock2 = this.keyguardStatusBarClock;
        if (oplusKeyguardStatusBarClock2 != null) {
            oplusKeyguardStatusBarClock2.setAlpha(1.0f);
        }
    }

    public final void updateColor(int i) {
        OplusKeyguardStatusBarClock oplusKeyguardStatusBarClock = this.keyguardStatusBarClock;
        if (oplusKeyguardStatusBarClock != null) {
            oplusKeyguardStatusBarClock.setTextColor(i);
        }
    }
}
