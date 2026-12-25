package com.android.wm.shell.bubbles;

import android.os.Bundle;
import com.android.wm.shell.bubbles.Bubbles;
import com.android.wm.shell.common.SingleInstanceRemoteListener;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class BubbleController$$ExternalSyntheticLambda14 implements SingleInstanceRemoteListener.RemoteCall, Bubbles.BubbleExpandListener {
    public /* synthetic */ Object f$0;

    @Override // com.android.wm.shell.common.SingleInstanceRemoteListener.RemoteCall
    public void accept(Object obj) {
        ((IBubblesListener) obj).onBubbleStateChange((Bundle) this.f$0);
    }

    @Override // com.android.wm.shell.bubbles.Bubbles.BubbleExpandListener
    public void onBubbleExpandChanged(boolean z, String str) {
        BubbleController.lambda$setExpandListener$10((Bubbles.BubbleExpandListener) this.f$0, z, str);
    }
}
