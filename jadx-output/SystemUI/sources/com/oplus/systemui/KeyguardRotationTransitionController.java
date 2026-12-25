package com.oplus.systemui;

import android.app.ActivityTaskManager;
import android.app.IActivityTaskManager;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.RemoteException;
import android.view.OplusWindowManager;
import androidx.recyclerview.widget.ChildHelper$$ExternalSyntheticOutline0;
import com.android.systemui.Dependency;
import com.android.systemui.keyguard.WakefulnessLifecycle;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.oplus.systemui.aod.display.SmoothTransitionController;
import com.oplus.systemui.qs.base.util.SeparateQSStatisicUtil;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class KeyguardRotationTransitionController {
    public static volatile KeyguardRotationTransitionController sInstance;
    public boolean mAnim;
    public boolean mAodShowing;
    public final Context mContext;
    public boolean mEnableRotation;
    public final AnonymousClass1 mEnableRotationTask;
    public final Boolean mKeyguardScreenRotationAllowed;
    public boolean mKgdShowing;
    public SmoothTransitionController.SmoothTransitionUiState mUiState;
    public final AnonymousClass1 mUpdateLockScreenStateTask;
    public final AnonymousClass1 mUpdateUiStateTask;
    public final WakefulnessLifecycle mWakefulnessLifecycle;
    public final OplusWindowManager mOplusWindowManager = new OplusWindowManager();
    public final Handler mHandler = new Handler(Looper.getMainLooper());
    public Boolean mPlayingChangeTransition = Boolean.FALSE;
    public boolean mHasDelayState = false;
    public boolean mHasDelayUiStateTask = false;
    public boolean mHasDelayLockScreenStateTask = false;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.KeyguardRotationTransitionController$1, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass1 implements Runnable {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ KeyguardRotationTransitionController this$0;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            switch (this.$r8$classId) {
                case 0:
                    ChildHelper$$ExternalSyntheticOutline0.m("KeyguardRotationTransitionController", new StringBuilder("enableRotation to "), this.this$0.mEnableRotation);
                    try {
                        this.this$0.mOplusWindowManager.lockRotationForRequested(!r4.mEnableRotation, SeparateQSStatisicUtil.VALUE_KEYGUARD, 0);
                        break;
                    } catch (RemoteException unused) {
                        KgdLogUtil.e("KeyguardRotationTransitionController", "lockRotation, Exception.");
                        return;
                    }
                case 1:
                    StringBuilder sb = new StringBuilder("Real updateCurrentUiState, UiState=");
                    sb.append(this.this$0.mUiState);
                    sb.append(", Anim=");
                    ChildHelper$$ExternalSyntheticOutline0.m("KeyguardRotationTransitionController", sb, this.this$0.mAnim);
                    SmoothTransitionController smoothTransitionController = SmoothTransitionController.getInstance(this.this$0.mContext);
                    KeyguardRotationTransitionController keyguardRotationTransitionController = this.this$0;
                    smoothTransitionController.updateCurrentUiState(keyguardRotationTransitionController.mUiState, keyguardRotationTransitionController.mAnim);
                    break;
                default:
                    try {
                        if (LogUtil.getNormalDebug()) {
                            KgdLogUtil.d("KeyguardRotationTransitionController", "setLockScreenShown, kgdShowing=" + this.this$0.mKgdShowing + ", aodShowing=" + this.this$0.mAodShowing);
                        }
                        IActivityTaskManager service = ActivityTaskManager.getService();
                        KeyguardRotationTransitionController keyguardRotationTransitionController2 = this.this$0;
                        service.setLockScreenShown(keyguardRotationTransitionController2.mKgdShowing, keyguardRotationTransitionController2.mAodShowing);
                        break;
                    } catch (Exception unused2) {
                        KgdLogUtil.e("KeyguardRotationTransitionController", "setLockScreenShown, Exception.");
                    }
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.KeyguardRotationTransitionController$4, reason: invalid class name */
    public final class AnonymousClass4 implements WakefulnessLifecycle.Observer {
        public /* synthetic */ KeyguardRotationTransitionController this$0;

        @Override // com.android.systemui.keyguard.WakefulnessLifecycle.Observer
        public final void onFinishedWakingUp() {
            KgdLogUtil.i("KeyguardRotationTransitionController", "onFinishedWakingUp.");
            this.this$0.enableRotation(200, true);
        }

        @Override // com.android.systemui.keyguard.WakefulnessLifecycle.Observer
        public final void onStartedGoingToSleep() {
            KgdLogUtil.i("KeyguardRotationTransitionController", "onStartedGoingToSleep.");
            this.this$0.enableRotation(0, false);
        }

        @Override // com.android.systemui.keyguard.WakefulnessLifecycle.Observer
        public final void onStartedWakingUp() {
            KgdLogUtil.i("KeyguardRotationTransitionController", "onStartedWakingUp.");
            this.this$0.triggerUpdateLockScreenStateTask();
        }
    }

    public KeyguardRotationTransitionController(Context context) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(0);
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mEnableRotationTask = anonymousClass1;
        AnonymousClass1 anonymousClass12 = new AnonymousClass1(1);
        anonymousClass12.this$0 = this;
        VarHandle.storeStoreFence();
        this.mUpdateUiStateTask = anonymousClass12;
        AnonymousClass1 anonymousClass13 = new AnonymousClass1(2);
        anonymousClass13.this$0 = this;
        VarHandle.storeStoreFence();
        this.mUpdateLockScreenStateTask = anonymousClass13;
        this.mContext = context;
        this.mKeyguardScreenRotationAllowed = Boolean.valueOf(((KeyguardStateControllerImpl) ((KeyguardStateController) Dependency.sDependency.getDependencyInner(KeyguardStateController.class))).mOplusKeyguardStateController.isKeyguardScreenRotationAllowed());
        WakefulnessLifecycle wakefulnessLifecycle = (WakefulnessLifecycle) Dependency.sDependency.getDependencyInner(WakefulnessLifecycle.class);
        this.mWakefulnessLifecycle = wakefulnessLifecycle;
        AnonymousClass4 anonymousClass4 = new AnonymousClass4();
        anonymousClass4.this$0 = this;
        VarHandle.storeStoreFence();
        wakefulnessLifecycle.mObservers.add(anonymousClass4);
    }

    public static KeyguardRotationTransitionController getInstance(Context context) {
        if (sInstance == null) {
            synchronized (KeyguardRotationTransitionController.class) {
                try {
                    if (sInstance == null) {
                        sInstance = new KeyguardRotationTransitionController(context);
                    }
                } finally {
                }
            }
        }
        return sInstance;
    }

    public final void enableRotation(int i, boolean z) {
        if (this.mKeyguardScreenRotationAllowed.booleanValue()) {
            boolean z2 = z && this.mWakefulnessLifecycle.getWakefulness() == 2;
            if (this.mEnableRotation != z2) {
                this.mEnableRotation = z2;
                Handler handler = this.mHandler;
                AnonymousClass1 anonymousClass1 = this.mEnableRotationTask;
                handler.removeCallbacks(anonymousClass1);
                if (i <= 0) {
                    anonymousClass1.run();
                } else {
                    handler.postDelayed(anonymousClass1, i);
                }
            }
        }
    }

    public final boolean needDelayTask() {
        if (LogUtil.getNormalDebug()) {
            KgdLogUtil.d("KeyguardRotationTransitionController", "needDelayTask, mPlayingChangeTransition = " + this.mPlayingChangeTransition);
        }
        if (!this.mPlayingChangeTransition.booleanValue()) {
            return false;
        }
        int wakefulness = this.mWakefulnessLifecycle.getWakefulness();
        if (LogUtil.getNormalDebug()) {
            KgdLogUtil.d("KeyguardRotationTransitionController", "needDelayTask, wakefulness = " + wakefulness);
        }
        return wakefulness == 3 || wakefulness == 0;
    }

    public final void triggerUpdateLockScreenStateTask() {
        Handler handler = this.mHandler;
        AnonymousClass1 anonymousClass1 = this.mUpdateLockScreenStateTask;
        if (handler.hasCallbacks(anonymousClass1)) {
            handler.removeCallbacks(anonymousClass1);
            handler.post(anonymousClass1);
        } else if (this.mHasDelayLockScreenStateTask) {
            handler.post(anonymousClass1);
        }
        this.mHasDelayLockScreenStateTask = false;
    }
}
