package com.android.systemui.screenshot;

import android.app.BroadcastOptions;
import android.app.PendingIntent;
import android.util.Log;
import android.view.View;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class OverlayActionChip$$ExternalSyntheticLambda0 implements View.OnClickListener {
    public /* synthetic */ PendingIntent f$0;
    public /* synthetic */ Runnable f$1;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws PendingIntent.CanceledException {
        PendingIntent pendingIntent = this.f$0;
        Runnable runnable = this.f$1;
        int i = OverlayActionChip.$r8$clinit;
        try {
            BroadcastOptions broadcastOptionsMakeBasic = BroadcastOptions.makeBasic();
            broadcastOptionsMakeBasic.setInteractive(true);
            broadcastOptionsMakeBasic.setPendingIntentBackgroundActivityStartMode(1);
            pendingIntent.send(broadcastOptionsMakeBasic.toBundle());
            runnable.run();
        } catch (PendingIntent.CanceledException e) {
            Log.e("ScreenshotActionChip", "Intent cancelled", e);
        }
    }
}
