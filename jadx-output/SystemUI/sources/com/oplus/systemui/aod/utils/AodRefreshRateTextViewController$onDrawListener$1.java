package com.oplus.systemui.aod.utils;

import android.os.SystemClock;
import android.util.Log;
import android.view.ViewTreeObserver;
import android.widget.TextView;
import androidx.car.app.model.TimerSpan$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class AodRefreshRateTextViewController$onDrawListener$1 implements ViewTreeObserver.OnDrawListener {
    public /* synthetic */ AodRefreshRateTextViewController this$0;

    @Override // android.view.ViewTreeObserver.OnDrawListener
    public final void onDraw() {
        this.this$0.dreamingDrawCount++;
        long jElapsedRealtime = (SystemClock.elapsedRealtime() - this.this$0.dreamingStartTimeStamp) / 1000;
        if (jElapsedRealtime != 0) {
            int iRound = Math.round(r2.dreamingDrawCount / jElapsedRealtime);
            long j = this.this$0.dreamingDrawCount;
            StringBuilder sbM = TimerSpan$$ExternalSyntheticOutline0.m(jElapsedRealtime, "onDraw seconds=", ", drawCount=");
            sbM.append(j);
            sbM.append(", fps=");
            sbM.append(iRound);
            Log.d(AodRefreshRateTextViewController.TAG, sbM.toString());
            TextView textView = this.this$0.infoView;
            textView.getClass();
            textView.setText("FPS = " + iRound);
        }
    }
}
