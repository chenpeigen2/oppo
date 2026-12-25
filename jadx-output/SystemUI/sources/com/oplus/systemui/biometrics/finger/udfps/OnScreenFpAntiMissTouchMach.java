package com.oplus.systemui.biometrics.finger.udfps;

import android.app.OplusActivityTaskManager;
import android.content.Context;
import android.os.Handler;
import android.os.RemoteException;
import android.util.Log;
import com.android.keyguard.OplusKeyguardDependencyEx;
import com.android.systemui.DependencyEx;
import com.oplus.channel.client.data.Action;
import com.oplus.systemui.aod.display.OplusWakeUpCallback;
import com.oplus.systemui.aod.display.OplusWakeUpController;
import com.oplusos.keyguard.utils.KgdLogUtil;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OnScreenFpAntiMissTouchMach {
    public Context mContext;
    public boolean mContinueUsingFp;
    public boolean mDetecting;
    public OnScreenFpControl mFpControl;
    public Handler mHandler;
    public OnScreenFpAntiMissTouchMach$$ExternalSyntheticLambda0 mLockoutRunnable;
    public AnonymousClass2 mStartTask;
    public AnonymousClass2 mStopTask;
    public AnonymousClass1 mWakeUpCallback;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.biometrics.finger.udfps.OnScreenFpAntiMissTouchMach$1, reason: invalid class name */
    public final class AnonymousClass1 extends OplusWakeUpCallback {
        public /* synthetic */ OnScreenFpAntiMissTouchMach this$0;

        @Override // com.oplus.systemui.aod.display.OplusWakeUpCallback
        public final void onHide() {
            Handler handler = this.this$0.mHandler;
            OnScreenFpAntiMissTouchMach$$ExternalSyntheticLambda0 onScreenFpAntiMissTouchMach$$ExternalSyntheticLambda0 = new OnScreenFpAntiMissTouchMach$$ExternalSyntheticLambda0(1);
            onScreenFpAntiMissTouchMach$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            handler.post(onScreenFpAntiMissTouchMach$$ExternalSyntheticLambda0);
        }

        @Override // com.oplus.systemui.aod.display.OplusWakeUpCallback
        public final void onProx(boolean z) {
            Handler handler = this.this$0.mHandler;
            OnScreenFpAntiMissTouchMach$1$$ExternalSyntheticLambda0 onScreenFpAntiMissTouchMach$1$$ExternalSyntheticLambda0 = new OnScreenFpAntiMissTouchMach$1$$ExternalSyntheticLambda0();
            onScreenFpAntiMissTouchMach$1$$ExternalSyntheticLambda0.f$0 = this;
            onScreenFpAntiMissTouchMach$1$$ExternalSyntheticLambda0.f$1 = z;
            VarHandle.storeStoreFence();
            handler.post(onScreenFpAntiMissTouchMach$1$$ExternalSyntheticLambda0);
        }

        @Override // com.oplus.systemui.aod.display.OplusWakeUpCallback
        public final void onWakeUp(int i) {
            Handler handler = this.this$0.mHandler;
            OnScreenFpAntiMissTouchMach$1$$ExternalSyntheticLambda1 onScreenFpAntiMissTouchMach$1$$ExternalSyntheticLambda1 = new OnScreenFpAntiMissTouchMach$1$$ExternalSyntheticLambda1();
            onScreenFpAntiMissTouchMach$1$$ExternalSyntheticLambda1.f$0 = this;
            onScreenFpAntiMissTouchMach$1$$ExternalSyntheticLambda1.f$1 = i;
            VarHandle.storeStoreFence();
            handler.post(onScreenFpAntiMissTouchMach$1$$ExternalSyntheticLambda1);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.biometrics.finger.udfps.OnScreenFpAntiMissTouchMach$2, reason: invalid class name */
    public final class AnonymousClass2 implements Runnable {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ OnScreenFpAntiMissTouchMach this$0;

        @Override // java.lang.Runnable
        public final void run() {
            switch (this.$r8$classId) {
                case 0:
                    OnScreenFpAntiMissTouchMach onScreenFpAntiMissTouchMach = this.this$0;
                    if (!onScreenFpAntiMissTouchMach.mDetecting) {
                        onScreenFpAntiMissTouchMach.mDetecting = true;
                        ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusBiometricAuthController().resetShowStateInAod();
                        KgdLogUtil.i("OnScreenFpAntiMistouchMech", Action.LIFE_CIRCLE_VALUE_START);
                        OplusWakeUpController.Companion companion = OplusWakeUpController.Companion;
                        companion.getInstance(this.this$0.mContext).addWakeUpCallback(0, this.this$0.mWakeUpCallback);
                        companion.getInstance(this.this$0.mContext).registerProximitySensor();
                        if (!companion.getInstance(this.this$0.mContext).isEnableTap) {
                            companion.getInstance(this.this$0.mContext).registerAMDSensor();
                            break;
                        }
                    } else {
                        Log.d("OnScreenFpAntiMistouchMech", "mDetecting");
                        break;
                    }
                    break;
                default:
                    OnScreenFpAntiMissTouchMach onScreenFpAntiMissTouchMach2 = this.this$0;
                    if (onScreenFpAntiMissTouchMach2.mDetecting) {
                        onScreenFpAntiMissTouchMach2.mDetecting = false;
                        ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusBiometricAuthController().resetShowStateInAod();
                        this.this$0.mFpControl.removeCancelFpAuthCallback();
                        Log.d("OnScreenFpAntiMistouchMech", "unregisterSensor");
                        OplusWakeUpController.Companion companion2 = OplusWakeUpController.Companion;
                        companion2.getInstance(this.this$0.mContext).removeWakeUpCallback(0);
                        companion2.getInstance(this.this$0.mContext).unregisterProximitySensor();
                        if (!companion2.getInstance(this.this$0.mContext).isEnableTap) {
                            companion2.getInstance(this.this$0.mContext).unregisterAMDSensor();
                        }
                        try {
                            OplusActivityTaskManager.getInstance().writeNodeFileByDevice(0, 199, "0");
                            break;
                        } catch (RemoteException e) {
                            Log.d("OnScreenFpAntiMistouchMech", "writeNodeFileByDevice error" + e.getMessage());
                        }
                    }
                    break;
            }
        }
    }

    public final boolean shouldStartFpAuth() {
        return !OplusWakeUpController.Companion.getInstance(this.mContext).getProxNear();
    }

    public final void unregisterSensorForAod() {
        Handler handler = this.mHandler;
        AnonymousClass2 anonymousClass2 = this.mStopTask;
        if (!handler.hasCallbacks(anonymousClass2)) {
            handler.post(anonymousClass2);
        }
        handler.removeCallbacks(this.mStartTask);
    }
}
