package com.android.wm.shell.shared.bubbles;

import com.android.launcher3.icons.IconProvider$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public interface DraggedObject {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Bubble implements DraggedObject {
        private final BubbleBarLocation initialLocation;

        public Bubble(BubbleBarLocation bubbleBarLocation) {
            this.initialLocation = bubbleBarLocation;
        }

        public static /* synthetic */ Bubble copy$default(Bubble bubble, BubbleBarLocation bubbleBarLocation, int i, Object obj) {
            if ((i & 1) != 0) {
                bubbleBarLocation = bubble.initialLocation;
            }
            return bubble.copy(bubbleBarLocation);
        }

        public final BubbleBarLocation component1() {
            return this.initialLocation;
        }

        public final Bubble copy(BubbleBarLocation bubbleBarLocation) {
            return new Bubble(bubbleBarLocation);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Bubble) && this.initialLocation == ((Bubble) obj).initialLocation;
        }

        public final BubbleBarLocation getInitialLocation() {
            return this.initialLocation;
        }

        public int hashCode() {
            return this.initialLocation.hashCode();
        }

        public String toString() {
            return "Bubble(initialLocation=" + this.initialLocation + ")";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class BubbleBar implements DraggedObject {
        private final BubbleBarLocation initialLocation;

        public BubbleBar(BubbleBarLocation bubbleBarLocation) {
            this.initialLocation = bubbleBarLocation;
        }

        public static /* synthetic */ BubbleBar copy$default(BubbleBar bubbleBar, BubbleBarLocation bubbleBarLocation, int i, Object obj) {
            if ((i & 1) != 0) {
                bubbleBarLocation = bubbleBar.initialLocation;
            }
            return bubbleBar.copy(bubbleBarLocation);
        }

        public final BubbleBarLocation component1() {
            return this.initialLocation;
        }

        public final BubbleBar copy(BubbleBarLocation bubbleBarLocation) {
            return new BubbleBar(bubbleBarLocation);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof BubbleBar) && this.initialLocation == ((BubbleBar) obj).initialLocation;
        }

        public final BubbleBarLocation getInitialLocation() {
            return this.initialLocation;
        }

        public int hashCode() {
            return this.initialLocation.hashCode();
        }

        public String toString() {
            return "BubbleBar(initialLocation=" + this.initialLocation + ")";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ExpandedView implements DraggedObject {
        private final BubbleBarLocation initialLocation;

        public ExpandedView(BubbleBarLocation bubbleBarLocation) {
            this.initialLocation = bubbleBarLocation;
        }

        public static /* synthetic */ ExpandedView copy$default(ExpandedView expandedView, BubbleBarLocation bubbleBarLocation, int i, Object obj) {
            if ((i & 1) != 0) {
                bubbleBarLocation = expandedView.initialLocation;
            }
            return expandedView.copy(bubbleBarLocation);
        }

        public final BubbleBarLocation component1() {
            return this.initialLocation;
        }

        public final ExpandedView copy(BubbleBarLocation bubbleBarLocation) {
            return new ExpandedView(bubbleBarLocation);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof ExpandedView) && this.initialLocation == ((ExpandedView) obj).initialLocation;
        }

        public final BubbleBarLocation getInitialLocation() {
            return this.initialLocation;
        }

        public int hashCode() {
            return this.initialLocation.hashCode();
        }

        public String toString() {
            return "ExpandedView(initialLocation=" + this.initialLocation + ")";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class LauncherIcon implements DraggedObject {
        private final boolean showBubbleBarPillowDropTarget;
        private final boolean showExpandedViewDropTarget;

        public /* synthetic */ LauncherIcon(boolean z, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? true : z, (i & 2) != 0 ? false : z2);
        }

        public static /* synthetic */ LauncherIcon copy$default(LauncherIcon launcherIcon, boolean z, boolean z2, int i, Object obj) {
            if ((i & 1) != 0) {
                z = launcherIcon.showExpandedViewDropTarget;
            }
            if ((i & 2) != 0) {
                z2 = launcherIcon.showBubbleBarPillowDropTarget;
            }
            return launcherIcon.copy(z, z2);
        }

        public final boolean component1() {
            return this.showExpandedViewDropTarget;
        }

        public final boolean component2() {
            return this.showBubbleBarPillowDropTarget;
        }

        public final LauncherIcon copy(boolean z, boolean z2) {
            return new LauncherIcon(z, z2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof LauncherIcon)) {
                return false;
            }
            LauncherIcon launcherIcon = (LauncherIcon) obj;
            return this.showExpandedViewDropTarget == launcherIcon.showExpandedViewDropTarget && this.showBubbleBarPillowDropTarget == launcherIcon.showBubbleBarPillowDropTarget;
        }

        public final boolean getShowBubbleBarPillowDropTarget() {
            return this.showBubbleBarPillowDropTarget;
        }

        public final boolean getShowExpandedViewDropTarget() {
            return this.showExpandedViewDropTarget;
        }

        public int hashCode() {
            return Boolean.hashCode(this.showBubbleBarPillowDropTarget) + (Boolean.hashCode(this.showExpandedViewDropTarget) * 31);
        }

        public String toString() {
            return IconProvider$$ExternalSyntheticOutline0.m("LauncherIcon(showExpandedViewDropTarget=", ", showBubbleBarPillowDropTarget=", ")", this.showExpandedViewDropTarget, this.showBubbleBarPillowDropTarget);
        }

        public LauncherIcon(boolean z, boolean z2) {
            this.showExpandedViewDropTarget = z;
            this.showBubbleBarPillowDropTarget = z2;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public LauncherIcon() {
            boolean z = false;
            this(z, z, 3, null);
        }
    }
}
