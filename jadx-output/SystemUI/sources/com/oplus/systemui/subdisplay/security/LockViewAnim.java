package com.oplus.systemui.subdisplay.security;

import android.util.Log;
import com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.MobileConnectionRepositoryImpl$callbackEvents$1$1$$ExternalSyntheticOutline0;
import com.oplus.anim.EffectiveAnimationView;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class LockViewAnim {
    private static final String TAG = "LockViewAnim";
    private final EffectiveAnimationView lockLav;
    public int mLockState;
    public static final Companion Companion = new Companion();
    private static final int[] NEW_FRAMES_BG_SHOW = {0, 15};
    private static final int[] NEW_FRAMES_LOCK_TO_FACE = {15, 35};
    private static final int[] NEW_FRAMES_FACE_RECOGNITION = {35, 95};
    private static final int[] NEW_FRAMES_FACE_TO_FAIL = {95, 135};
    private static final int[] NEW_FRAMES_FACE_TO_LOCK = {215, 235};
    private static final int[] NEW_FRAMES_UNLOCK = {235, 280};
    private static final int[] NEW_FRAMES_LOCK = {280, 325};
    private static final int[] NEW_FRAMES_LOCK_TO_FINGER = {325, 345};
    private static final int[] NEW_FRAMES_FINGER_RECOGNITION = {345, 355};
    private static final int[] NEW_FRAMES_FINGER_TO_LOCK = {405, 425};
    private static final int[] NEW_FRAMES_BG_HIDE = {425, 440};
    private static final int[] NEW_FRAMES_FINGER_FAIL = {355, 425};

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public static Unit $r8$lambda$2Wv_XmCHv_GD5psxyin2QySBfpA(LockViewAnim lockViewAnim) {
        playAnimation$default(lockViewAnim, NEW_FRAMES_FACE_RECOGNITION, null, 58);
        return Unit.INSTANCE;
    }

    /* renamed from: $r8$lambda$QV-UQUA-W2KtF4jjxhhyv4EX8c4, reason: not valid java name */
    public static Unit m10598$r8$lambda$QVUQUAW2KtF4jjxhhyv4EX8c4(LockViewAnim lockViewAnim) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", "LockViewAnim-->FRAMES_FACE_TO_LOCK end");
        }
        playAnimation$default(lockViewAnim, NEW_FRAMES_UNLOCK, null, 62);
        return Unit.INSTANCE;
    }

    public static Unit $r8$lambda$QeLoukzVxoq0LhvMppotgGjuj0I(LockViewAnim lockViewAnim) {
        playAnimation$default(lockViewAnim, NEW_FRAMES_FINGER_FAIL, null, 62);
        return Unit.INSTANCE;
    }

    public LockViewAnim(EffectiveAnimationView effectiveAnimationView) {
        this.lockLav = effectiveAnimationView;
    }

    private static /* synthetic */ void getMLockState$annotations() {
    }

    public static void playAnimation$default(LockViewAnim lockViewAnim, int[] iArr, Function0 function0, int i) {
        boolean z = (i & 2) != 0;
        boolean z2 = (i & 4) == 0;
        if ((i & 32) != 0) {
            function0 = null;
        }
        lockViewAnim.lockLav.setLayerType(2, null);
        lockViewAnim.lockLav.removeAllAnimatorListeners();
        lockViewAnim.lockLav.cancelAnimation();
        if ((lockViewAnim.lockLav.getVisibility() != 0 || lockViewAnim.lockLav.getRootView().getVisibility() != 0) && z) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Log.d("SystemUi--Keyguard", "LockViewAnim-->playAnimation invisible or no window focus");
            }
            z = false;
        }
        EffectiveAnimationView effectiveAnimationView = lockViewAnim.lockLav;
        if (!z) {
            effectiveAnimationView.setMinAndMaxFrame(iArr[0], iArr[1]);
            lockViewAnim.lockLav.setRepeatCount(0);
            lockViewAnim.lockLav.setFrame(ArraysKt___ArraysKt.last(iArr));
            if (function0 != null) {
                function0.invoke();
                return;
            }
            return;
        }
        effectiveAnimationView.setMinAndMaxFrame(iArr[0], iArr[1]);
        effectiveAnimationView.setRepeatCount(z2 ? -1 : 0);
        effectiveAnimationView.setSpeed(1.0f);
        LockViewAnim$playAnimation$2$1 lockViewAnim$playAnimation$2$1 = new LockViewAnim$playAnimation$2$1();
        lockViewAnim$playAnimation$2$1.$onCompleted = function0;
        VarHandle.storeStoreFence();
        effectiveAnimationView.effectiveDrawable.animator.addListener(lockViewAnim$playAnimation$2$1);
        effectiveAnimationView.playAnimation();
    }

    public final void cancelFaceRecognize() {
        if (this.mLockState == 1) {
            return;
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            MobileConnectionRepositoryImpl$callbackEvents$1$1$$ExternalSyntheticOutline0.m(this.mLockState, "cancelFaceRecognize: try mLockState:", " to STATE_LOCK.", "LockViewAnim-->", "SystemUi--Keyguard");
        }
        if (this.mLockState == 2) {
            this.mLockState = 0;
            playAnimation$default(this, NEW_FRAMES_FACE_TO_LOCK, null, 62);
        } else {
            if (this.lockLav.effectiveDrawable.isAnimating()) {
                return;
            }
            this.mLockState = 0;
            playAnimation$default(this, NEW_FRAMES_LOCK, null, 60);
        }
    }

    public final void faceRecognizeFail() {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            MobileConnectionRepositoryImpl$callbackEvents$1$1$$ExternalSyntheticOutline0.m(this.mLockState, "faceRecognizeFail: try mLockState:", " to STATE_LOCK.", "LockViewAnim-->", "SystemUi--Keyguard");
        }
        if (this.mLockState == 2) {
            this.mLockState = 0;
            playAnimation$default(this, NEW_FRAMES_FACE_TO_FAIL, null, 62);
        } else {
            this.mLockState = 0;
            playAnimation$default(this, NEW_FRAMES_LOCK, null, 60);
        }
    }

    public final void fingerRecognizeFail() {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            MobileConnectionRepositoryImpl$callbackEvents$1$1$$ExternalSyntheticOutline0.m(this.mLockState, "fingerRecognizeFail: try mLockState:", " to STATE_LOCK.", "LockViewAnim-->", "SystemUi--Keyguard");
        }
        int i = this.mLockState;
        int i2 = 2;
        if (i == 2 || i == 1) {
            return;
        }
        if (i != 0) {
            this.mLockState = 0;
            playAnimation$default(this, NEW_FRAMES_LOCK, null, 60);
            return;
        }
        int[] iArr = NEW_FRAMES_LOCK_TO_FINGER;
        LockViewAnim$$ExternalSyntheticLambda0 lockViewAnim$$ExternalSyntheticLambda0 = new LockViewAnim$$ExternalSyntheticLambda0(i2);
        lockViewAnim$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        playAnimation$default(this, iArr, lockViewAnim$$ExternalSyntheticLambda0, 30);
    }

    public final void lock() {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            MobileConnectionRepositoryImpl$callbackEvents$1$1$$ExternalSyntheticOutline0.m(this.mLockState, "lock: try mLockState:", " to STATE_LOCK", "LockViewAnim-->", "SystemUi--Keyguard");
        }
        int i = this.mLockState;
        if (i == 0) {
            return;
        }
        if (i == 1) {
            this.mLockState = 0;
            playAnimation$default(this, NEW_FRAMES_LOCK, null, 62);
        } else if (i != 2) {
            this.mLockState = 0;
            playAnimation$default(this, NEW_FRAMES_LOCK, null, 60);
        } else {
            this.mLockState = 0;
            playAnimation$default(this, NEW_FRAMES_FACE_TO_LOCK, null, 62);
        }
    }

    public final void startFaceRecognize() {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            MobileConnectionRepositoryImpl$callbackEvents$1$1$$ExternalSyntheticOutline0.m(this.mLockState, "startFaceRecognize: try mLockState:", " to STATE_FACE.", "LockViewAnim-->", "SystemUi--Keyguard");
        }
        if (this.mLockState != 0) {
            this.mLockState = 2;
            playAnimation$default(this, NEW_FRAMES_FACE_RECOGNITION, null, 58);
            return;
        }
        this.mLockState = 2;
        int[] iArr = NEW_FRAMES_LOCK_TO_FACE;
        LockViewAnim$$ExternalSyntheticLambda0 lockViewAnim$$ExternalSyntheticLambda0 = new LockViewAnim$$ExternalSyntheticLambda0(1);
        lockViewAnim$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        playAnimation$default(this, iArr, lockViewAnim$$ExternalSyntheticLambda0, 30);
    }

    public final void unlock() {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            MobileConnectionRepositoryImpl$callbackEvents$1$1$$ExternalSyntheticOutline0.m(this.mLockState, "unlock: try mLockState:", " to STATE_UNLOCK.", "LockViewAnim-->", "SystemUi--Keyguard");
        }
        int i = this.mLockState;
        if (i == 1) {
            return;
        }
        if (i == 0) {
            this.mLockState = 1;
            playAnimation$default(this, NEW_FRAMES_UNLOCK, null, 62);
        } else {
            if (i != 2) {
                this.mLockState = 1;
                playAnimation$default(this, NEW_FRAMES_UNLOCK, null, 60);
                return;
            }
            this.mLockState = 1;
            int[] iArr = NEW_FRAMES_FACE_TO_LOCK;
            LockViewAnim$$ExternalSyntheticLambda0 lockViewAnim$$ExternalSyntheticLambda0 = new LockViewAnim$$ExternalSyntheticLambda0(0);
            lockViewAnim$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            playAnimation$default(this, iArr, lockViewAnim$$ExternalSyntheticLambda0, 30);
        }
    }
}
