package com.android.systemui.screenshot;

import android.os.RemoteException;
import android.util.Log;
import com.android.systemui.screenshot.AssistContentRequester;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class AssistContentRequester$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ AssistContentRequester f$0;
    public /* synthetic */ AssistContentRequester.Callback f$1;
    public /* synthetic */ int f$2;

    @Override // java.lang.Runnable
    public final void run() {
        AssistContentRequester assistContentRequester = this.f$0;
        AssistContentRequester.Callback callback = this.f$1;
        int i = this.f$2;
        try {
            if (assistContentRequester.mActivityTaskManager.requestAssistDataForTask(new AssistContentRequester.AssistDataReceiver(callback, assistContentRequester), i, assistContentRequester.mPackageName, assistContentRequester.mAttributionTag, false)) {
                return;
            }
            callback.onAssistContentAvailable(null);
        } catch (RemoteException e) {
            Log.e("AssistContentRequester", "Requesting assist content failed for task: " + i, e);
        }
    }
}
