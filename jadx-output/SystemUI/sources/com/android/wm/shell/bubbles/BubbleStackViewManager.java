package com.android.wm.shell.bubbles;

import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public interface BubbleStackViewManager {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        private Companion() {
        }

        public final BubbleStackViewManager fromBubbleController(final BubbleController bubbleController) {
            return new BubbleStackViewManager() { // from class: com.android.wm.shell.bubbles.BubbleStackViewManager$Companion$fromBubbleController$1
                @Override // com.android.wm.shell.bubbles.BubbleStackViewManager
                public void checkNotificationPanelExpandedState(Consumer<Boolean> consumer) {
                    bubbleController.isNotificationPanelExpanded(consumer);
                }

                @Override // com.android.wm.shell.bubbles.BubbleStackViewManager
                public void clearImeHiddenRunnable() {
                    bubbleController.clearImeHiddenRunnable();
                }

                @Override // com.android.wm.shell.bubbles.BubbleStackViewManager
                public void hideBubbleTaskView(Bubble bubble) {
                    bubbleController.hideBubbleTaskView(bubble);
                }

                @Override // com.android.wm.shell.bubbles.BubbleStackViewManager
                public void hideCurrentInputMethod(Runnable runnable) {
                    bubbleController.hideCurrentInputMethod(runnable);
                }

                @Override // com.android.wm.shell.bubbles.BubbleStackViewManager
                public boolean isGestureNavigationMode() {
                    return bubbleController.isGestureNavigationMode();
                }

                @Override // com.android.wm.shell.bubbles.BubbleStackViewManager
                public void onAllBubblesAnimatedOut() {
                    bubbleController.onAllBubblesAnimatedOut();
                }

                @Override // com.android.wm.shell.bubbles.BubbleStackViewManager
                public void updateWindowFlagsForBackpress(boolean z) {
                    bubbleController.updateWindowFlagsForBackpress(z);
                }
            };
        }
    }

    static BubbleStackViewManager fromBubbleController(BubbleController bubbleController) {
        return Companion.fromBubbleController(bubbleController);
    }

    void checkNotificationPanelExpandedState(Consumer<Boolean> consumer);

    void clearImeHiddenRunnable();

    void hideBubbleTaskView(Bubble bubble);

    void hideCurrentInputMethod(Runnable runnable);

    boolean isGestureNavigationMode();

    void onAllBubblesAnimatedOut();

    void updateWindowFlagsForBackpress(boolean z);
}
