package com.android.systemui.media.taptotransfer.receiver;

import android.view.ViewGroup;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class MediaTttChipControllerReceiver$animateViewOut$1 implements Runnable {
    public /* synthetic */ Runnable $onAnimationEnd;
    public /* synthetic */ ViewGroup $view;

    @Override // java.lang.Runnable
    public final void run() {
        if (this.$view.isAttachedToWindow()) {
            this.$onAnimationEnd.run();
        }
    }
}
