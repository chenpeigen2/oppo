package com.android.wm.shell.bubbles;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class BubbleEducationControllerKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean isConversationBubble(BubbleViewProvider bubbleViewProvider) {
        if (bubbleViewProvider instanceof Bubble) {
            return ((Bubble) bubbleViewProvider).isChat();
        }
        return false;
    }
}
