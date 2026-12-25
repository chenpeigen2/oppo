package com.android.systemui.screenshot.scroll;

import android.util.Log;
import java.io.File;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class LongScreenshotActivity$$ExternalSyntheticLambda5 implements Runnable {
    public /* synthetic */ LongScreenshotActivity f$0;

    @Override // java.lang.Runnable
    public final void run() {
        LongScreenshotActivity longScreenshotActivity = this.f$0;
        int i = LongScreenshotActivity.$r8$clinit;
        try {
            longScreenshotActivity.mSavedImagePath = (File) longScreenshotActivity.mCacheSaveFuture.get();
        } catch (InterruptedException | CancellationException | ExecutionException e) {
            Log.e("Screenshot", "Error saving temp image file", e);
            longScreenshotActivity.finishAndRemoveTask();
        }
    }
}
