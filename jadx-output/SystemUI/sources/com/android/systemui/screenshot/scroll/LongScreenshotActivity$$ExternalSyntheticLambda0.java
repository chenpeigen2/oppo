package com.android.systemui.screenshot.scroll;

import android.util.Log;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import com.android.systemui.screenshot.scroll.ImageLoader;
import java.io.File;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class LongScreenshotActivity$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ LongScreenshotActivity f$0;
    public /* synthetic */ CallbackToFutureAdapter.SafeFuture f$1;

    @Override // java.lang.Runnable
    public final void run() {
        LongScreenshotActivity longScreenshotActivity = this.f$0;
        CallbackToFutureAdapter.SafeFuture safeFuture = this.f$1;
        int i = LongScreenshotActivity.$r8$clinit;
        Log.d("Screenshot", "cached bitmap load complete");
        try {
            longScreenshotActivity.onCachedImageLoaded((ImageLoader.Result) safeFuture.get());
        } catch (InterruptedException | CancellationException | ExecutionException e) {
            Log.e("Screenshot", "Failed to load cached image", e);
            File file = longScreenshotActivity.mSavedImagePath;
            if (file != null) {
                file.delete();
                longScreenshotActivity.mSavedImagePath = null;
            }
            longScreenshotActivity.finishAndRemoveTask();
        }
    }
}
