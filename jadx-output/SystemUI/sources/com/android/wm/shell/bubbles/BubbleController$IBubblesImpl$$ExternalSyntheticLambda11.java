package com.android.wm.shell.bubbles;

import android.content.pm.ShortcutInfo;
import com.android.wm.shell.shared.bubbles.BubbleBarLocation;
import com.android.wm.shell.shared.bubbles.logging.EntryPoint;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class BubbleController$IBubblesImpl$$ExternalSyntheticLambda11 implements Consumer {
    public /* synthetic */ ShortcutInfo f$0;
    public /* synthetic */ EntryPoint f$1;
    public /* synthetic */ BubbleBarLocation f$2;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        ((BubbleController) obj).expandStackAndSelectBubble(this.f$0, this.f$1, this.f$2);
    }
}
