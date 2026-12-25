package com.android.wm.shell.bubbles.fold;

import com.android.wm.shell.bubbles.Bubble;
import com.android.wm.shell.bubbles.BubbleData;
import com.android.wm.shell.bubbles.BubbleViewProvider;
import com.android.wm.shell.unfold.ShellUnfoldProgressProvider;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class BubblesUnfoldListener implements ShellUnfoldProgressProvider.UnfoldListener {
    private final BubbleData bubbleData;
    private final BubblesFoldLockSettingsObserver foldLockSettingsObserver;
    private final Function1 onStartBarToFloatingTransition;

    public BubblesUnfoldListener(BubbleData bubbleData, BubblesFoldLockSettingsObserver bubblesFoldLockSettingsObserver, Function1 function1) {
        this.bubbleData = bubbleData;
        this.foldLockSettingsObserver = bubblesFoldLockSettingsObserver;
        this.onStartBarToFloatingTransition = function1;
    }

    @Override // com.android.wm.shell.unfold.ShellUnfoldProgressProvider.UnfoldListener
    public void onFoldStateChanged(boolean z) {
        BubbleViewProvider selectedBubble = this.bubbleData.getSelectedBubble();
        if (z && this.bubbleData.isExpanded() && (selectedBubble instanceof Bubble) && ((Bubble) selectedBubble).isTaskValidToBubbleOnSmallScreen() && this.foldLockSettingsObserver.isStayAwakeOnFold()) {
            this.onStartBarToFloatingTransition.invoke(selectedBubble);
        }
    }
}
