package com.oplus.systemui.keyguard.frontcamera.receiver;

import android.content.Context;
import android.content.Intent;
import com.oplus.systemui.keyguard.frontcamera.FrontCameraAnimController;
import com.oplus.systemui.keyguard.frontcamera.view.BaseFrontCameraAnimView;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.receiver.IReceiverListener;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.ref.WeakReference;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class FrontCameraAnimReceiver$$ExternalSyntheticLambda0 implements IReceiverListener {
    public /* synthetic */ FrontCameraAnimReceiver f$0;

    @Override // com.oplusos.systemui.common.receiver.IReceiverListener
    public final void onReceive(Context context, Intent intent) {
        BaseFrontCameraAnimView baseFrontCameraAnimView;
        FrontCameraAnimReceiver frontCameraAnimReceiver = this.f$0;
        frontCameraAnimReceiver.getClass();
        if (context == null || intent == null) {
            return;
        }
        if (!intent.getAction().equals("oplus.intent.action.camerastate")) {
            String action = intent.getAction();
            action.hashCode();
            if (action.equals("oplus.intent.action.MOTOR_UPING")) {
                FrontCameraAnimController.getInstance(context).showFrontCameraAnim("");
                return;
            }
            return;
        }
        try {
            String str = (String) intent.getExtra("packageName", "");
            int iIntValue = ((Integer) intent.getExtra("cameraState", -1)).intValue();
            boolean zBooleanValue = ((Boolean) intent.getExtra("frontCamera", Boolean.FALSE)).booleanValue();
            if (LogUtil.getNormalDebug()) {
                KgdLogUtil.d("FrontCameraAnimReceiver", "packageName=" + str + ", cameraState=" + iIntValue + ", frontCamera=" + zBooleanValue);
            }
            if (zBooleanValue) {
                FrontCameraAnimController frontCameraAnimController = FrontCameraAnimController.getInstance(context);
                frontCameraAnimController.getClass();
                if (str != null && !str.equals("com.aiunit.aon") && !str.equals(frontCameraAnimController.mAttentionPackage)) {
                    if (iIntValue == 0) {
                        if (!frontCameraAnimReceiver.mSkipOnce) {
                            FrontCameraAnimController.getInstance(context).showFrontCameraAnim(str);
                            return;
                        }
                        frontCameraAnimReceiver.mSkipOnce = false;
                        if (LogUtil.getNormalDebug()) {
                            KgdLogUtil.d("FrontCameraAnimReceiver", "skip Pinhole-Anim once");
                            return;
                        }
                        return;
                    }
                    if (iIntValue == 1 || iIntValue == 2 || iIntValue == 5 || "android".equals(str)) {
                        return;
                    }
                    FrontCameraAnimController frontCameraAnimController2 = FrontCameraAnimController.getInstance(context);
                    frontCameraAnimController2.getClass();
                    if (FrontCameraAnimController.isSupportFrontCameraAnim()) {
                        KgdLogUtil.i("FrontCameraAnimController", "cancelFrontCameraAnim");
                        frontCameraAnimController2.mMainHandler.removeCallbacks(frontCameraAnimController2.mShowRunnable);
                        WeakReference weakReference = frontCameraAnimController2.mWeakAnimView;
                        if (weakReference == null || (baseFrontCameraAnimView = (BaseFrontCameraAnimView) weakReference.get()) == null) {
                            return;
                        }
                        baseFrontCameraAnimView.cancelAnimation();
                        KgdLogUtil.i("FrontCameraAnimController", "cancelFrontCameraAnim, view stop animation");
                        return;
                    }
                    return;
                }
                if (LogUtil.getNormalDebug()) {
                    KgdLogUtil.d("FrontCameraAnimReceiver", "package name invalid: packageName=" + str);
                }
            }
        } catch (Exception e) {
            if (LogUtil.getNormalDebug()) {
                KgdLogUtil.d("FrontCameraAnimReceiver", "Obtain infos fails from intent:" + e.toString());
            }
        }
    }
}
