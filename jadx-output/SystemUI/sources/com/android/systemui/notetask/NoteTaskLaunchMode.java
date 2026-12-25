package com.android.systemui.notetask;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class NoteTaskLaunchMode {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Activity extends NoteTaskLaunchMode {
        public static final Activity INSTANCE = new Activity();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class AppBubble extends NoteTaskLaunchMode {
        private final NoteTaskBubbleExpandBehavior bubbleExpandBehavior;

        public AppBubble(NoteTaskBubbleExpandBehavior noteTaskBubbleExpandBehavior) {
            this.bubbleExpandBehavior = noteTaskBubbleExpandBehavior;
        }

        public final NoteTaskBubbleExpandBehavior component1() {
            return this.bubbleExpandBehavior;
        }

        public final AppBubble copy(NoteTaskBubbleExpandBehavior noteTaskBubbleExpandBehavior) {
            return new AppBubble(noteTaskBubbleExpandBehavior);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof AppBubble) && this.bubbleExpandBehavior == ((AppBubble) obj).bubbleExpandBehavior;
        }

        public final NoteTaskBubbleExpandBehavior getBubbleExpandBehavior() {
            return this.bubbleExpandBehavior;
        }

        public final int hashCode() {
            return this.bubbleExpandBehavior.hashCode();
        }

        public String toString() {
            return "AppBubble(bubbleExpandBehavior=" + this.bubbleExpandBehavior + ")";
        }
    }
}
