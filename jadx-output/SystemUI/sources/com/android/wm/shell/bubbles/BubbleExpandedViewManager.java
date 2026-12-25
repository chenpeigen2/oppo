package com.android.wm.shell.bubbles;

import com.android.wm.shell.bubbles.BubbleData;
import com.android.wm.shell.shared.bubbles.BubbleBarLocation;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface BubbleExpandedViewManager {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        private Companion() {
        }

        public final BubbleExpandedViewManager fromBubbleController(final BubbleController bubbleController) {
            return new BubbleExpandedViewManager() { // from class: com.android.wm.shell.bubbles.BubbleExpandedViewManager$Companion$fromBubbleController$1
                @Override // com.android.wm.shell.bubbles.BubbleExpandedViewManager
                public void collapseStack() {
                    bubbleController.collapseStack();
                }

                @Override // com.android.wm.shell.bubbles.BubbleExpandedViewManager
                public void dismissBubble(Bubble bubble, int i) {
                    bubbleController.dismissBubble(bubble, i);
                }

                @Override // com.android.wm.shell.bubbles.BubbleExpandedViewManager
                public BubbleHelper getBubbleHelper() {
                    return bubbleController.getBubbleHelper();
                }

                @Override // com.android.wm.shell.bubbles.BubbleExpandedViewManager
                public List<Bubble> getOverflowBubbles() {
                    return bubbleController.getOverflowBubbles();
                }

                @Override // com.android.wm.shell.bubbles.BubbleExpandedViewManager
                public void hideCurrentInputMethod() {
                    bubbleController.hideCurrentInputMethod(null);
                }

                @Override // com.android.wm.shell.bubbles.BubbleExpandedViewManager
                public boolean isShowingAsBubbleBar() {
                    return bubbleController.isShowingAsBubbleBar();
                }

                @Override // com.android.wm.shell.bubbles.BubbleExpandedViewManager
                public boolean isStackExpanded() {
                    return bubbleController.isStackExpanded();
                }

                @Override // com.android.wm.shell.bubbles.BubbleExpandedViewManager
                public void promoteBubbleFromOverflow(Bubble bubble) {
                    bubbleController.promoteBubbleFromOverflow(bubble);
                }

                @Override // com.android.wm.shell.bubbles.BubbleExpandedViewManager
                public void removeBubble(String str, int i) {
                    bubbleController.removeBubble(str, i);
                }

                @Override // com.android.wm.shell.bubbles.BubbleExpandedViewManager
                public void setNoteBubbleTaskId(String str, int i) {
                    bubbleController.setNoteBubbleTaskId(str, i);
                }

                @Override // com.android.wm.shell.bubbles.BubbleExpandedViewManager
                public void setOverflowListener(BubbleData.Listener listener) {
                    bubbleController.setOverflowListener(listener);
                }

                @Override // com.android.wm.shell.bubbles.BubbleExpandedViewManager
                public void updateBubbleBarLocation(BubbleBarLocation bubbleBarLocation, int i) {
                    bubbleController.setBubbleBarLocation(bubbleBarLocation, i);
                }

                @Override // com.android.wm.shell.bubbles.BubbleExpandedViewManager
                public void updateWindowFlagsForBackpress(boolean z) {
                    bubbleController.updateWindowFlagsForBackpress(z);
                }

                @Override // com.android.wm.shell.bubbles.BubbleExpandedViewManager
                public void removeBubble(String str, int i, int i2) {
                    bubbleController.removeBubble(str, i, i2);
                }
            };
        }
    }

    static BubbleExpandedViewManager fromBubbleController(BubbleController bubbleController) {
        return Companion.fromBubbleController(bubbleController);
    }

    void collapseStack();

    void dismissBubble(Bubble bubble, int i);

    BubbleHelper getBubbleHelper();

    List<Bubble> getOverflowBubbles();

    void hideCurrentInputMethod();

    boolean isShowingAsBubbleBar();

    boolean isStackExpanded();

    void promoteBubbleFromOverflow(Bubble bubble);

    void removeBubble(String str, int i);

    void removeBubble(String str, int i, int i2);

    void setNoteBubbleTaskId(String str, int i);

    void setOverflowListener(BubbleData.Listener listener);

    void updateBubbleBarLocation(BubbleBarLocation bubbleBarLocation, int i);

    void updateWindowFlagsForBackpress(boolean z);
}
