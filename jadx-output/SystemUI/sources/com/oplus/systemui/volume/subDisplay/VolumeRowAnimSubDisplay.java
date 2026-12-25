package com.oplus.systemui.volume.subDisplay;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import android.view.Display;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.car.app.model.TimerSpan$$ExternalSyntheticOutline0;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.android.systemui.keyguard.KeyguardService$$ExternalSyntheticOutline0;
import com.coui.appcompat.animation.COUIEaseInterpolator;
import com.coui.appcompat.animation.COUIMoveEaseInterpolator;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class VolumeRowAnimSubDisplay {
    public static final Companion Companion = new Companion();
    private static final String TAG = "VolumeSpringAnimDragonfly";
    public boolean enter;
    private final VolumeRowAnimSubDisplay$handler$1 handler;
    public boolean isScaled;
    public boolean isUltimate;
    public long startTouchTime;
    private final Lazy subDisplay$delegate;
    public boolean touchEffecting;
    private final Lazy translateDistance$delegate;
    private final Lazy ultimateDistance$delegate;
    private final View view;
    private final COUIMoveEaseInterpolator moveEaseInterpolator = new COUIMoveEaseInterpolator();
    private final COUIEaseInterpolator easeInterpolator = new COUIEaseInterpolator();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public static float $r8$lambda$YpMgEyFMHZGLGw6gQCR3giy68oU(VolumeRowAnimSubDisplay volumeRowAnimSubDisplay) {
        View viewFindViewById = volumeRowAnimSubDisplay.view.findViewById(R.id.row_slider);
        viewFindViewById.getClass();
        int width = viewFindViewById.getWidth();
        int height = viewFindViewById.getHeight();
        if (width > height) {
            width = height;
        }
        return width;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.oplus.systemui.volume.subDisplay.VolumeRowAnimSubDisplay$handler$1] */
    public VolumeRowAnimSubDisplay(View view) {
        this.view = view;
        final Looper mainLooper = Looper.getMainLooper();
        this.handler = new Handler(mainLooper) { // from class: com.oplus.systemui.volume.subDisplay.VolumeRowAnimSubDisplay$handler$1
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_VOLUME)) {
                    KeyguardService$$ExternalSyntheticOutline0.m(message.what, "handleMessage: ", "VolumeSpringAnimDragonfly-->", "SystemUi--Volume");
                }
                if (1 == message.what) {
                    this.this$0.recoveryTouchEffect();
                }
            }
        };
        VolumeRowAnimSubDisplay$$ExternalSyntheticLambda0 volumeRowAnimSubDisplay$$ExternalSyntheticLambda0 = new VolumeRowAnimSubDisplay$$ExternalSyntheticLambda0(0);
        volumeRowAnimSubDisplay$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.subDisplay$delegate = LazyKt__LazyJVMKt.lazy(volumeRowAnimSubDisplay$$ExternalSyntheticLambda0);
        VolumeRowAnimSubDisplay$$ExternalSyntheticLambda0 volumeRowAnimSubDisplay$$ExternalSyntheticLambda02 = new VolumeRowAnimSubDisplay$$ExternalSyntheticLambda0(1);
        volumeRowAnimSubDisplay$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        this.translateDistance$delegate = LazyKt__LazyJVMKt.lazy(volumeRowAnimSubDisplay$$ExternalSyntheticLambda02);
        VolumeRowAnimSubDisplay$$ExternalSyntheticLambda0 volumeRowAnimSubDisplay$$ExternalSyntheticLambda03 = new VolumeRowAnimSubDisplay$$ExternalSyntheticLambda0(2);
        volumeRowAnimSubDisplay$$ExternalSyntheticLambda03.f$0 = this;
        VarHandle.storeStoreFence();
        this.ultimateDistance$delegate = LazyKt__LazyJVMKt.lazy(volumeRowAnimSubDisplay$$ExternalSyntheticLambda03);
    }

    private final Display getSubDisplay() {
        return (Display) this.subDisplay$delegate.getValue();
    }

    private final float getTranslateDistance() {
        return ((Number) this.translateDistance$delegate.getValue()).floatValue();
    }

    private final float getUltimateDistance() {
        return ((Number) this.ultimateDistance$delegate.getValue()).floatValue();
    }

    public final void clear() {
        View view = this.view;
        view.setAlpha(1.0f);
        view.setTranslationX(0.0f);
        view.setTranslationY(0.0f);
        view.setScaleX(1.0f);
        view.setScaleY(1.0f);
    }

    public final COUIEaseInterpolator getEaseInterpolator() {
        return this.easeInterpolator;
    }

    public final boolean getEnter() {
        return this.enter;
    }

    public final void recoveryTouchEffect() {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_VOLUME)) {
            Log.d("SystemUi--Volume", "VolumeSpringAnimDragonfly-->recoveryTouchEffect");
        }
        ViewPropertyAnimator viewPropertyAnimatorAnimate = this.view.animate();
        viewPropertyAnimatorAnimate.cancel();
        viewPropertyAnimatorAnimate.scaleX(1.0f).scaleY(1.0f).alpha(1.0f).translationX(0.0f).translationY(0.0f).setInterpolator(this.easeInterpolator).setDuration(450L).start();
    }

    public final void setEnter(boolean z) {
        this.enter = z;
    }

    public final void startEnterAnim() {
        if (this.enter) {
            return;
        }
        this.view.setVisibility(0);
        if (this.view.getAlpha() == 1.0f) {
            this.view.setAlpha(0.0f);
            this.view.setScaleX(0.7f);
            this.view.setScaleY(0.7f);
        }
        this.view.setTranslationX(getSubDisplay().getRotation() == 0 ? getTranslateDistance() : -getTranslateDistance());
        this.view.setTranslationY(0.0f);
        ViewPropertyAnimator viewPropertyAnimatorAnimate = this.view.animate();
        viewPropertyAnimatorAnimate.cancel();
        viewPropertyAnimatorAnimate.scaleX(1.0f).scaleY(1.0f).alpha(1.0f).translationX(0.0f).setDuration(550L).setInterpolator(this.moveEaseInterpolator).start();
        this.enter = true;
    }

    public final void startExitAnim() {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_VOLUME)) {
            OplusLockIconView$$ExternalSyntheticOutline0.m("startExitAnim: ", "VolumeSpringAnimDragonfly-->", "SystemUi--Volume", this.enter);
        }
        if (this.enter) {
            if (this.view.getAlpha() == 0.0f) {
                clear();
            }
            ViewPropertyAnimator viewPropertyAnimatorAnimate = this.view.animate();
            float translateDistance = getSubDisplay().getRotation() == 0 ? getTranslateDistance() : -getTranslateDistance();
            viewPropertyAnimatorAnimate.cancel();
            viewPropertyAnimatorAnimate.scaleX(0.7f).scaleY(0.7f).alpha(0.0f).translationX(translateDistance).setDuration(550L).setInterpolator(this.moveEaseInterpolator).start();
            this.enter = false;
        }
    }

    public final void startTouchEffect(boolean z, boolean z2, boolean z3, boolean z4) {
        if (z && !this.isUltimate) {
            this.touchEffecting = false;
        }
        if (this.touchEffecting || this.isUltimate) {
            return;
        }
        this.touchEffecting = true;
        removeMessages(1);
        ViewPropertyAnimator viewPropertyAnimatorAnimate = this.view.animate();
        viewPropertyAnimatorAnimate.cancel();
        if (z) {
            float ultimateDistance = this.isScaled ? getUltimateDistance() + 10.0f : getUltimateDistance();
            if (z3) {
                ultimateDistance = -ultimateDistance;
            }
            viewPropertyAnimatorAnimate.translationY(ultimateDistance);
            this.isUltimate = true;
        } else {
            this.isScaled = true;
            viewPropertyAnimatorAnimate.scaleX(1.08f).scaleY(1.08f);
            if (!z4) {
                viewPropertyAnimatorAnimate.translationY(z2 ? -10.0f : 10.0f);
            }
        }
        viewPropertyAnimatorAnimate.setInterpolator(this.easeInterpolator).setDuration(z ? 200L : 433L);
        viewPropertyAnimatorAnimate.start();
        this.startTouchTime = System.currentTimeMillis();
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_VOLUME)) {
            OplusLockIconView$$ExternalSyntheticOutline0.m("startTouchEffect: ", "VolumeSpringAnimDragonfly-->", "SystemUi--Volume", z);
        }
    }

    public final void stopTouchEffect() {
        if (this.touchEffecting) {
            long jCurrentTimeMillis = System.currentTimeMillis() - this.startTouchTime;
            long j = this.isUltimate ? 150L : 216L;
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_VOLUME)) {
                StringBuilder sbM = TimerSpan$$ExternalSyntheticOutline0.m(jCurrentTimeMillis, "stopTouchEffect: ", " -- ");
                sbM.append(j);
                Log.d("SystemUi--Volume", "VolumeSpringAnimDragonfly-->".concat(sbM.toString()));
            }
            this.touchEffecting = false;
            this.isScaled = false;
            this.isUltimate = false;
            if (jCurrentTimeMillis >= j) {
                recoveryTouchEffect();
            } else {
                sendEmptyMessageDelayed(1, j - jCurrentTimeMillis);
            }
        }
    }
}
