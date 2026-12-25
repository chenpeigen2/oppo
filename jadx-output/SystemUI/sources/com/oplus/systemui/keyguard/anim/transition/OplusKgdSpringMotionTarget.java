package com.oplus.systemui.keyguard.anim.transition;

import android.os.Looper;
import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import android.util.AndroidRuntimeException;
import com.coe.expr.Expressions$28$$ExternalSyntheticBUOutline0;
import com.coui.appcompat.animation.blendanimation.COUISpringMotion;
import com.coui.appcompat.animation.dynamicanimation.COUIRtAnimationHandler;
import com.oplus.view.IRtAnimationTarget;
import com.oplusos.keyguard.utils.KgdLogUtil;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class OplusKgdSpringMotionTarget implements IRtAnimationTarget {
    public static final Companion Companion = new Companion();
    public static final String TAG = "OplusKgdSpringMotionTarget";
    private final COUISpringMotion springMotion;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class Companion {
    }

    public OplusKgdSpringMotionTarget(COUISpringMotion cOUISpringMotion) {
        this.springMotion = cOUISpringMotion;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String setAnimationHandler$lambda$3(IllegalAccessError illegalAccessError) {
        return FileProvider$$ExternalSyntheticOutline0.m("setAnimationHandler, IllegalAccessError e = ", illegalAccessError.getMessage());
    }

    public final void cancel() {
        try {
            this.springMotion.cancel();
        } catch (IllegalStateException e) {
            OplusKgdSpringMotionTarget$$ExternalSyntheticLambda1 oplusKgdSpringMotionTarget$$ExternalSyntheticLambda1 = new OplusKgdSpringMotionTarget$$ExternalSyntheticLambda1(1);
            oplusKgdSpringMotionTarget$$ExternalSyntheticLambda1.f$0 = e;
            VarHandle.storeStoreFence();
            KgdLogUtil.d$default(TAG, TAG, 50, false, oplusKgdSpringMotionTarget$$ExternalSyntheticLambda1, 8);
        }
    }

    public final boolean doFrame(long j) {
        return this.springMotion.doAnimationFrame(j);
    }

    public final void end() {
        try {
            COUISpringMotion cOUISpringMotion = this.springMotion;
            if (cOUISpringMotion.mSpring.mDampingRatio <= 0.0d) {
                Expressions$28$$ExternalSyntheticBUOutline0.m("Spring animations can only come to an end when there is damping");
                return;
            }
            if (!cOUISpringMotion.mEnableNonMainThread && Looper.myLooper() != Looper.getMainLooper()) {
                throw new AndroidRuntimeException("Animations may only be started on the main thread");
            }
            if (cOUISpringMotion.mRunning) {
                cOUISpringMotion.mEndRequested = true;
            }
        } catch (IllegalStateException e) {
            OplusKgdSpringMotionTarget$$ExternalSyntheticLambda1 oplusKgdSpringMotionTarget$$ExternalSyntheticLambda1 = new OplusKgdSpringMotionTarget$$ExternalSyntheticLambda1(0);
            oplusKgdSpringMotionTarget$$ExternalSyntheticLambda1.f$0 = e;
            VarHandle.storeStoreFence();
            KgdLogUtil.d$default(TAG, TAG, 50, false, oplusKgdSpringMotionTarget$$ExternalSyntheticLambda1, 8);
        }
    }

    public final COUISpringMotion getSpringMotion() {
        return this.springMotion;
    }

    public final boolean isRunning() {
        return this.springMotion.mRunning;
    }

    public final void setAnimationHandler() {
        try {
            this.springMotion.setEnableNonMainThread(true);
            this.springMotion.setAnimationHandler(COUIRtAnimationHandler.getInstance());
        } catch (IllegalAccessError e) {
            OplusKgdSpringMotionTarget$$ExternalSyntheticLambda1 oplusKgdSpringMotionTarget$$ExternalSyntheticLambda1 = new OplusKgdSpringMotionTarget$$ExternalSyntheticLambda1(3);
            oplusKgdSpringMotionTarget$$ExternalSyntheticLambda1.f$0 = e;
            VarHandle.storeStoreFence();
            KgdLogUtil.d$default(TAG, TAG, 50, false, oplusKgdSpringMotionTarget$$ExternalSyntheticLambda1, 8);
        }
    }

    public final void start() {
        try {
            this.springMotion.start();
        } catch (IllegalStateException e) {
            OplusKgdSpringMotionTarget$$ExternalSyntheticLambda1 oplusKgdSpringMotionTarget$$ExternalSyntheticLambda1 = new OplusKgdSpringMotionTarget$$ExternalSyntheticLambda1(2);
            oplusKgdSpringMotionTarget$$ExternalSyntheticLambda1.f$0 = e;
            VarHandle.storeStoreFence();
            KgdLogUtil.d$default(TAG, TAG, 50, false, oplusKgdSpringMotionTarget$$ExternalSyntheticLambda1, 8);
        }
    }
}
