package com.android.systemui.screenshot;

import android.widget.Toast;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class TakeScreenshotService$$ExternalSyntheticLambda4 implements Runnable {
    public /* synthetic */ TakeScreenshotService f$0;
    public /* synthetic */ String f$1;

    @Override // java.lang.Runnable
    public final void run() {
        TakeScreenshotService takeScreenshotService = this.f$0;
        Toast.makeText(takeScreenshotService.mContext, this.f$1, 0).show();
    }
}
