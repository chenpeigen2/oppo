package com.android.systemui.screenshot.appclips;

import android.graphics.Bitmap;
import android.util.Log;
import com.android.internal.infra.ServiceConnector;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class AppClipsViewModel$$ExternalSyntheticLambda1 implements Runnable {
    public /* synthetic */ AppClipsViewModel f$0;
    public /* synthetic */ int f$1;

    @Override // java.lang.Runnable
    public final void run() {
        Bitmap bitmapWrapHardwareBuffer;
        AppClipsViewModel appClipsViewModel = this.f$0;
        int i = this.f$1;
        AppClipsCrossProcessHelper appClipsCrossProcessHelper = appClipsViewModel.mAppClipsCrossProcessHelper;
        appClipsCrossProcessHelper.getClass();
        try {
            ServiceConnector serviceConnector = appClipsCrossProcessHelper.mProxyConnector;
            AppClipsCrossProcessHelper$$ExternalSyntheticLambda1 appClipsCrossProcessHelper$$ExternalSyntheticLambda1 = new AppClipsCrossProcessHelper$$ExternalSyntheticLambda1();
            appClipsCrossProcessHelper$$ExternalSyntheticLambda1.f$0 = i;
            VarHandle.storeStoreFence();
            ScreenshotHardwareBufferInternal screenshotHardwareBufferInternal = (ScreenshotHardwareBufferInternal) serviceConnector.postForResult(appClipsCrossProcessHelper$$ExternalSyntheticLambda1).get();
            bitmapWrapHardwareBuffer = Bitmap.wrapHardwareBuffer(screenshotHardwareBufferInternal.mHardwareBuffer, screenshotHardwareBufferInternal.mParcelableColorSpace.getColorSpace());
            screenshotHardwareBufferInternal.mHardwareBuffer.close();
        } catch (Exception e) {
            Log.e("AppClipsCrossProcessHelper", String.format("Error while capturing a screenshot of displayId %d", Integer.valueOf(i)), e);
            bitmapWrapHardwareBuffer = null;
        }
        Executor executor = appClipsViewModel.mMainExecutor;
        AppClipsViewModel$$ExternalSyntheticLambda3 appClipsViewModel$$ExternalSyntheticLambda3 = new AppClipsViewModel$$ExternalSyntheticLambda3(1);
        appClipsViewModel$$ExternalSyntheticLambda3.f$0 = appClipsViewModel;
        appClipsViewModel$$ExternalSyntheticLambda3.f$1 = bitmapWrapHardwareBuffer;
        VarHandle.storeStoreFence();
        executor.execute(appClipsViewModel$$ExternalSyntheticLambda3);
    }
}
