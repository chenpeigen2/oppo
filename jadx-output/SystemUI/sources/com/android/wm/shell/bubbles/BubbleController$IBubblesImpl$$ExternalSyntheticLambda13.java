package com.android.wm.shell.bubbles;

import android.content.Intent;
import android.os.UserHandle;
import com.android.wm.shell.shared.bubbles.BubbleBarLocation;
import com.android.wm.shell.shared.bubbles.logging.EntryPoint;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class BubbleController$IBubblesImpl$$ExternalSyntheticLambda13 implements Consumer {
    public /* synthetic */ Intent f$0;
    public /* synthetic */ UserHandle f$1;
    public /* synthetic */ EntryPoint f$2;
    public /* synthetic */ BubbleBarLocation f$3;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        ((BubbleController) obj).expandStackAndSelectBubble(this.f$0, this.f$1, this.f$2, this.f$3);
    }
}
