package com.android.systemui.screenshot;

import android.app.admin.DevicePolicyResourcesManager;
import android.os.Handler;
import android.os.Message;
import android.os.RemoteException;
import android.util.Log;
import com.android.internal.util.ScreenshotRequest;
import com.android.systemui.screenshot.TakeScreenshotService;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class TakeScreenshotService$$ExternalSyntheticLambda2 implements Runnable {
    public /* synthetic */ TakeScreenshotService f$0;
    public /* synthetic */ ScreenshotRequest f$1;
    public /* synthetic */ TakeScreenshotService.RequestCallbackImpl f$2;

    @Override // java.lang.Runnable
    public final void run() throws RemoteException {
        TakeScreenshotService takeScreenshotService = this.f$0;
        ScreenshotRequest screenshotRequest = this.f$1;
        TakeScreenshotService.RequestCallbackImpl requestCallbackImpl = this.f$2;
        int i = TakeScreenshotService.$r8$clinit;
        Log.w("Screenshot", "Skipping screenshot because an IT admin has disabled screenshots on the device");
        takeScreenshotService.logFailedRequest(screenshotRequest);
        DevicePolicyResourcesManager resources = takeScreenshotService.mDevicePolicyManager.getResources();
        TakeScreenshotService$$ExternalSyntheticLambda3 takeScreenshotService$$ExternalSyntheticLambda3 = new TakeScreenshotService$$ExternalSyntheticLambda3();
        takeScreenshotService$$ExternalSyntheticLambda3.f$0 = takeScreenshotService;
        VarHandle.storeStoreFence();
        String string = resources.getString("SystemUi.SCREENSHOT_BLOCKED_BY_ADMIN", takeScreenshotService$$ExternalSyntheticLambda3);
        Handler handler = takeScreenshotService.mHandler;
        TakeScreenshotService$$ExternalSyntheticLambda4 takeScreenshotService$$ExternalSyntheticLambda4 = new TakeScreenshotService$$ExternalSyntheticLambda4();
        takeScreenshotService$$ExternalSyntheticLambda4.f$0 = takeScreenshotService;
        takeScreenshotService$$ExternalSyntheticLambda4.f$1 = string;
        VarHandle.storeStoreFence();
        handler.post(takeScreenshotService$$ExternalSyntheticLambda4);
        try {
            requestCallbackImpl.mReplyTo.send(Message.obtain(null, 1, null));
        } catch (RemoteException e) {
            Log.d("Screenshot", "ignored remote exception", e);
        }
        try {
            requestCallbackImpl.mReplyTo.send(Message.obtain((Handler) null, 2));
        } catch (RemoteException e2) {
            Log.d("Screenshot", "ignored remote exception", e2);
        }
    }
}
