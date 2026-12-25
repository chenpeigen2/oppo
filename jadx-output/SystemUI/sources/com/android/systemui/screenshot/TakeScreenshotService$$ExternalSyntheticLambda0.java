package com.android.systemui.screenshot;

import android.os.Handler;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.util.Log;
import com.android.internal.util.ScreenshotRequest;
import com.android.systemui.R;
import com.android.systemui.screenshot.TakeScreenshotService;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class TakeScreenshotService$$ExternalSyntheticLambda0 implements Handler.Callback {
    public /* synthetic */ TakeScreenshotService f$0;

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) throws RemoteException {
        TakeScreenshotService takeScreenshotService = this.f$0;
        int i = TakeScreenshotService.$r8$clinit;
        Messenger messenger = message.replyTo;
        TakeScreenshotService$$ExternalSyntheticLambda1 takeScreenshotService$$ExternalSyntheticLambda1 = new TakeScreenshotService$$ExternalSyntheticLambda1();
        takeScreenshotService$$ExternalSyntheticLambda1.f$0 = messenger;
        VarHandle.storeStoreFence();
        TakeScreenshotService.RequestCallbackImpl requestCallbackImpl = new TakeScreenshotService.RequestCallbackImpl();
        requestCallbackImpl.mReplyTo = messenger;
        VarHandle.storeStoreFence();
        ScreenshotRequest screenshotRequest = (ScreenshotRequest) message.obj;
        if (!takeScreenshotService.mUserManager.isUserUnlocked()) {
            Log.w("Screenshot", "Skipping screenshot because storage is locked!");
            takeScreenshotService.logFailedRequest(screenshotRequest);
            takeScreenshotService.mNotificationsController.notifyScreenshotError(R.string.screenshot_failed_to_save_user_locked_text);
            try {
                messenger.send(Message.obtain(null, 1, null));
            } catch (RemoteException e) {
                Log.d("Screenshot", "ignored remote exception", e);
            }
            try {
                requestCallbackImpl.mReplyTo.send(Message.obtain((Handler) null, 2));
            } catch (RemoteException e2) {
                Log.d("Screenshot", "ignored remote exception", e2);
            }
        } else if (takeScreenshotService.mDevicePolicyManager.getScreenCaptureDisabled(null, -1)) {
            Executor executor = takeScreenshotService.mBgExecutor;
            TakeScreenshotService$$ExternalSyntheticLambda2 takeScreenshotService$$ExternalSyntheticLambda2 = new TakeScreenshotService$$ExternalSyntheticLambda2();
            takeScreenshotService$$ExternalSyntheticLambda2.f$0 = takeScreenshotService;
            takeScreenshotService$$ExternalSyntheticLambda2.f$1 = screenshotRequest;
            takeScreenshotService$$ExternalSyntheticLambda2.f$2 = requestCallbackImpl;
            VarHandle.storeStoreFence();
            executor.execute(takeScreenshotService$$ExternalSyntheticLambda2);
        } else {
            Log.d("Screenshot", "Processing screenshot data");
            takeScreenshotService.mTakeScreenshotExecutor.executeScreenshotsAsync(screenshotRequest, takeScreenshotService$$ExternalSyntheticLambda1, requestCallbackImpl);
        }
        return true;
    }
}
