package com.oplus.systemui.keyguard.frontcamera;

import android.view.WindowManager;
import com.oplus.flexibletask.animation.SurfaceAnimValueHolder;
import com.oplus.systemui.keyguard.frontcamera.view.BaseFrontCameraAnimView;
import com.oplus.systemui.keyguard.frontcamera.view.BaseFrontCameraAnimView$$ExternalSyntheticLambda0;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class FrontCameraAnimController$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ BaseFrontCameraAnimView f$0;

    @Override // java.lang.Runnable
    public final void run() {
        BaseFrontCameraAnimView baseFrontCameraAnimView = this.f$0;
        WindowManager.LayoutParams windowLayoutParams = baseFrontCameraAnimView.getWindowLayoutParams();
        baseFrontCameraAnimView.mWindowLayoutParams = windowLayoutParams;
        if (windowLayoutParams != null) {
            baseFrontCameraAnimView.mVerticalX = Integer.MIN_VALUE;
            baseFrontCameraAnimView.mVerticalY = Integer.MIN_VALUE;
            baseFrontCameraAnimView.mCurScreenRotation = baseFrontCameraAnimView.mWindowManager.getDefaultDisplay().getRotation();
            baseFrontCameraAnimView.mLastScreenRotation = baseFrontCameraAnimView.mCurScreenRotation;
            baseFrontCameraAnimView.updateLayoutParams();
            if (LogUtil.getNormalDebug()) {
                KgdLogUtil.d("BaseFrontCameraAnimView", "addToWindow sample, displayRot=" + baseFrontCameraAnimView.mCurScreenRotation + ", lp=(" + baseFrontCameraAnimView.mWindowLayoutParams.x + "," + baseFrontCameraAnimView.mWindowLayoutParams.y + "," + baseFrontCameraAnimView.mWindowLayoutParams.width + SurfaceAnimValueHolder.PROPERTY_X + baseFrontCameraAnimView.mWindowLayoutParams.height + ")");
            }
            BaseFrontCameraAnimView$$ExternalSyntheticLambda0 baseFrontCameraAnimView$$ExternalSyntheticLambda0 = new BaseFrontCameraAnimView$$ExternalSyntheticLambda0(4);
            baseFrontCameraAnimView$$ExternalSyntheticLambda0.f$0 = baseFrontCameraAnimView;
            VarHandle.storeStoreFence();
            baseFrontCameraAnimView.mWorkHandler.post(baseFrontCameraAnimView$$ExternalSyntheticLambda0);
        }
    }
}
