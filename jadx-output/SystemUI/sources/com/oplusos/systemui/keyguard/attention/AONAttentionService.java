package com.oplusos.systemui.keyguard.attention;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.RemoteException;
import android.os.SystemClock;
import android.service.attention.AttentionService;
import com.aiunit.aon.AON.AONEventCallback;
import com.aiunit.aon.AON.FaceGaze;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.KeyguardUpdateMonitorCallback;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.Dependency;
import com.android.systemui.keyguard.anim.transition.OplusTransitionExtendedInfoUtil$$ExternalSyntheticOutline0;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.concurrency.OplusThreadFactoryImpl;
import com.oplusos.systemui.common.feature.KeyguardFeatureOption;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class AONAttentionService extends AttentionService {
    public static final Companion Companion = new Companion();
    private static final String TAG = "AONAttentionService";
    private final AONEventCallback mAonEventCallback;
    private AttentionService.AttentionCallback mAttentionCallback;
    private Handler mAttentionHandler;
    private HandlerThread mAttentionWorkThread;
    private final KeyguardUpdateMonitorCallback mCallback;
    private FaceGaze mFaceGaze;
    public boolean mIsServiceConnect;
    public int mRegisterResult = 4097;
    public long mStartTime;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplusos.systemui.keyguard.attention.AONAttentionService$onCheckAttention$1, reason: invalid class name */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ AttentionService.AttentionCallback $attentionCallback;
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ AONAttentionService this$0;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            switch (this.$r8$classId) {
                case 0:
                    AONAttentionService.access$handleCheckAttention(this.this$0, this.$attentionCallback);
                    break;
                default:
                    AONAttentionService.access$handleCancelAttentionCheck(this.this$0, this.$attentionCallback);
                    break;
            }
        }
    }

    public AONAttentionService() {
        AONAttentionService$mCallback$1 aONAttentionService$mCallback$1 = new AONAttentionService$mCallback$1();
        aONAttentionService$mCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mCallback = aONAttentionService$mCallback$1;
        AONAttentionService$mAonEventCallback$1 aONAttentionService$mAonEventCallback$1 = new AONAttentionService$mAonEventCallback$1();
        aONAttentionService$mAonEventCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mAonEventCallback = aONAttentionService$mAonEventCallback$1;
    }

    public static final void access$dealWithResult(AONAttentionService aONAttentionService) {
        AttentionService.AttentionCallback attentionCallback = aONAttentionService.mAttentionCallback;
        if (attentionCallback != null) {
            attentionCallback.onSuccess(1, SystemClock.uptimeMillis());
            aONAttentionService.unregisterAndStopCamera("onSuccess");
        }
    }

    public static final void access$handleCancelAttentionCheck(AONAttentionService aONAttentionService, AttentionService.AttentionCallback attentionCallback) {
        if (aONAttentionService.mFaceGaze != null) {
            if (attentionCallback != null) {
                attentionCallback.onFailure(3);
            }
            aONAttentionService.unregisterAndStopCamera("onCancel");
            if (aONAttentionService.mIsServiceConnect) {
                return;
            }
            aONAttentionService.destroyFaceGaze();
        }
    }

    public static final void access$handleCheckAttention(AONAttentionService aONAttentionService, AttentionService.AttentionCallback attentionCallback) {
        aONAttentionService.mAttentionCallback = attentionCallback;
        if (aONAttentionService.mIsServiceConnect) {
            aONAttentionService.registerAndStartCamera();
            return;
        }
        aONAttentionService.destroyFaceGaze();
        FaceGaze faceGaze = new FaceGaze(aONAttentionService.getApplicationContext());
        aONAttentionService.mFaceGaze = faceGaze;
        Context applicationContext = aONAttentionService.getApplicationContext();
        AONAttentionService$initVisionUnitIfNeed$1 aONAttentionService$initVisionUnitIfNeed$1 = new AONAttentionService$initVisionUnitIfNeed$1();
        aONAttentionService$initVisionUnitIfNeed$1.this$0 = aONAttentionService;
        VarHandle.storeStoreFence();
        faceGaze.init(applicationContext, aONAttentionService$initVisionUnitIfNeed$1);
    }

    public final void destroyFaceGaze() {
        FaceGaze faceGaze = this.mFaceGaze;
        if (faceGaze != null) {
            try {
                faceGaze.destroy();
            } catch (Exception e) {
                OplusTransitionExtendedInfoUtil$$ExternalSyntheticOutline0.m("destroyFaceGaze, e: ", e.getMessage(), TAG);
            }
        }
    }

    public void onCancelAttentionCheck(AttentionService.AttentionCallback attentionCallback) {
        KeyguardFeatureOption.INSTANCE.getClass();
        if (KeyguardFeatureOption.isAONHardwareSupport()) {
            KgdLogUtil.i(TAG, "onCancelAttentionCheck");
            Handler handler = this.mAttentionHandler;
            if (handler != null) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(1);
                anonymousClass1.this$0 = this;
                anonymousClass1.$attentionCallback = attentionCallback;
                VarHandle.storeStoreFence();
                handler.post(anonymousClass1);
            }
        }
    }

    public void onCheckAttention(AttentionService.AttentionCallback attentionCallback) {
        KeyguardFeatureOption.INSTANCE.getClass();
        if (KeyguardFeatureOption.isAONHardwareSupport()) {
            KgdLogUtil.i(TAG, "onCheckAttention");
            Handler handler = this.mAttentionHandler;
            if (handler != null) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(0);
                anonymousClass1.this$0 = this;
                anonymousClass1.$attentionCallback = attentionCallback;
                VarHandle.storeStoreFence();
                handler.post(anonymousClass1);
            }
        }
    }

    public final void onCreate() {
        super.onCreate();
        KeyguardFeatureOption.INSTANCE.getClass();
        if (KeyguardFeatureOption.isAONHardwareSupport()) {
            OplusLockIconView$$ExternalSyntheticOutline0.m(getUserId(), "onCreate id=", TAG);
            HandlerThread handlerThreadBuildNewThread = OplusThreadFactoryImpl.INSTANCE.buildNewThread("AONAttention Thread", 10);
            this.mAttentionWorkThread = handlerThreadBuildNewThread;
            if (handlerThreadBuildNewThread != null) {
                this.mAttentionHandler = new Handler(handlerThreadBuildNewThread.getLooper());
            }
            ((KeyguardUpdateMonitor) Dependency.sDependency.getDependencyInner(KeyguardUpdateMonitor.class)).registerCallback(this.mCallback);
            KgdLogUtil.i(TAG, "onCreate end, record the time");
        }
    }

    public final void onDestroy() {
        super.onDestroy();
        KeyguardFeatureOption.INSTANCE.getClass();
        if (KeyguardFeatureOption.isAONHardwareSupport()) {
            OplusLockIconView$$ExternalSyntheticOutline0.m(getUserId(), "onDestroy id=", TAG);
            ((KeyguardUpdateMonitor) Dependency.sDependency.getDependencyInner(KeyguardUpdateMonitor.class)).removeCallback(this.mCallback);
            Handler handler = this.mAttentionHandler;
            if (handler != null) {
                handler.removeCallbacksAndMessages(null);
            }
            HandlerThread handlerThread = this.mAttentionWorkThread;
            if (handlerThread != null) {
                handlerThread.quit();
            }
            if (this.mFaceGaze != null) {
                unregisterAndStopCamera("onDestroy");
                destroyFaceGaze();
            }
        }
    }

    public final void registerAndStartCamera() {
        FaceGaze faceGaze = this.mFaceGaze;
        if (faceGaze != null) {
            try {
                if (this.mRegisterResult != 0) {
                    int iRegisterGaze = faceGaze.registerGaze(this.mAonEventCallback);
                    this.mRegisterResult = iRegisterGaze;
                    KgdLogUtil.i(TAG, "registerAndStartCamera, registerResult=" + iRegisterGaze);
                }
                if (this.mRegisterResult == 0) {
                    this.mStartTime = System.currentTimeMillis();
                    int iStart = faceGaze.start();
                    faceGaze.setPhoneOrientation(0);
                    KgdLogUtil.i(TAG, "registerAndStartCamera, startResult = " + iStart);
                }
            } catch (RemoteException e) {
                OplusTransitionExtendedInfoUtil$$ExternalSyntheticOutline0.m("registerAndStartCamera occured error, ", e.getMessage(), TAG);
            } catch (Exception e2) {
                OplusTransitionExtendedInfoUtil$$ExternalSyntheticOutline0.m("registerAndStartCamera occured error, ", e2.getMessage(), TAG);
            }
        }
    }

    public final void unregisterAndStopCamera(String str) {
        FaceGaze faceGaze = this.mFaceGaze;
        if (faceGaze != null) {
            try {
                try {
                    KgdLogUtil.i(TAG, "unregisterAndStopCamera, stopResult = " + faceGaze.stop() + ", unregisterResult = " + faceGaze.unRegisterGaze() + ", reason= " + str);
                } catch (RemoteException e) {
                    KgdLogUtil.e(TAG, "registerAndStartCamera occured error, " + e.getMessage());
                } catch (Exception e2) {
                    KgdLogUtil.e(TAG, "registerAndStartCamera occured error, " + e2.getMessage());
                }
            } finally {
                this.mRegisterResult = 4097;
            }
        }
    }
}
