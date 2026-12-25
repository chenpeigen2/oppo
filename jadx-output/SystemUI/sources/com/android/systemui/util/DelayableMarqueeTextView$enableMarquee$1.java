package com.android.systemui.util;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class DelayableMarqueeTextView$enableMarquee$1 implements Runnable {
    public /* synthetic */ DelayableMarqueeTextView this$0;

    @Override // java.lang.Runnable
    public final void run() {
        DelayableMarqueeTextView delayableMarqueeTextView = this.this$0;
        if (delayableMarqueeTextView.wantsMarquee) {
            delayableMarqueeTextView.marqueeBlocked = false;
            delayableMarqueeTextView.startMarquee();
        }
    }
}
