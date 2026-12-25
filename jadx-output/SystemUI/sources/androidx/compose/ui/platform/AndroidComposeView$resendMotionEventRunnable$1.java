package androidx.compose.ui.platform;

import android.view.MotionEvent;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class AndroidComposeView$resendMotionEventRunnable$1 implements Runnable {
    public /* synthetic */ AndroidComposeView this$0;

    @Override // java.lang.Runnable
    public final void run() {
        int actionMasked;
        int i;
        this.this$0.removeCallbacks(this);
        MotionEvent motionEvent = this.this$0.previousMotionEvent;
        if (motionEvent == null || (actionMasked = motionEvent.getActionMasked()) == 10 || actionMasked == 1) {
            return;
        }
        int i2 = 7;
        if (actionMasked == 7) {
            i = i2;
        } else if (actionMasked != 8) {
            if (actionMasked != 9) {
                i2 = 2;
            }
            i = i2;
        } else {
            i = 9;
        }
        AndroidComposeView androidComposeView = this.this$0;
        androidComposeView.sendSimulatedEvent(motionEvent, i, androidComposeView.relayoutTime, false);
    }
}
