package com.android.systemui.notetask;

import android.content.Intent;
import android.graphics.drawable.Icon;
import android.os.UserHandle;
import com.android.wm.shell.bubbles.Bubble;
import com.android.wm.shell.bubbles.Bubbles;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class NoteTaskBubblesController$NoteTaskBubblesService$onBind$1$showOrHideNoteBubble$1 implements Consumer {
    public /* synthetic */ NoteTaskBubbleExpandBehavior $bubbleExpandBehavior;
    public /* synthetic */ Icon $icon;
    public /* synthetic */ Intent $intent;
    public /* synthetic */ UserHandle $userHandle;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        Bubbles bubbles = (Bubbles) obj;
        if (this.$bubbleExpandBehavior == NoteTaskBubbleExpandBehavior.KEEP_IF_EXPANDED && bubbles.isBubbleExpanded(Bubble.getNoteBubbleKeyForApp(this.$intent.getPackage(), this.$userHandle))) {
            return;
        }
        bubbles.showOrHideNoteBubble(this.$intent, this.$userHandle, this.$icon);
    }
}
