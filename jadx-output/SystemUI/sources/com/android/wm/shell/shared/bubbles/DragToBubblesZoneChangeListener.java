package com.android.wm.shell.shared.bubbles;

import com.android.wm.shell.shared.bubbles.BubbleBarLocation;
import com.android.wm.shell.shared.bubbles.DragZone;
import com.android.wm.shell.shared.bubbles.DropTargetManager;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class DragToBubblesZoneChangeListener implements DropTargetManager.DragZoneChangedListener {
    private final Callback callback;
    private final boolean isRtl;
    private BubbleBarLocation lastUpdateLocation;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Callback {
        default void animateBubbleBarLocation(BubbleBarLocation bubbleBarLocation) {
        }

        default void bubbleBarPillowShownAtLocation(BubbleBarLocation bubbleBarLocation) {
        }

        BubbleBarLocation getStartingBubbleBarLocation();

        boolean hasBubbles();

        default void onDragEnteredLocation(BubbleBarLocation bubbleBarLocation) {
        }
    }

    public DragToBubblesZoneChangeListener(boolean z, Callback callback) {
        this.isRtl = z;
        this.callback = callback;
    }

    private final void actOnLocationUpdate(BubbleBarLocation bubbleBarLocation) {
        boolean z = this.lastUpdateLocation != null;
        BubbleBarLocation startingBubbleBarLocation = this.callback.getStartingBubbleBarLocation();
        BubbleBarLocation.Companion companion = BubbleBarLocation.Companion;
        boolean zIsDifferentSides = companion.isDifferentSides(this.lastUpdateLocation, bubbleBarLocation, this.isRtl);
        if (shouldNotifyZoneChanged(bubbleBarLocation)) {
            this.callback.onDragEnteredLocation(bubbleBarLocation);
        }
        if (!this.callback.hasBubbles()) {
            if (bubbleBarLocation == null || !z || zIsDifferentSides) {
                this.callback.bubbleBarPillowShownAtLocation(bubbleBarLocation);
                return;
            }
            return;
        }
        if (bubbleBarLocation == null) {
            if (isLocationChangedFromOriginal()) {
                this.callback.animateBubbleBarLocation(startingBubbleBarLocation);
            }
        } else if (z && zIsDifferentSides) {
            this.callback.animateBubbleBarLocation(bubbleBarLocation);
        } else {
            if (z || !companion.isDifferentSides(startingBubbleBarLocation, bubbleBarLocation, this.isRtl)) {
                return;
            }
            this.callback.animateBubbleBarLocation(bubbleBarLocation);
        }
    }

    private final boolean isLocationChangedFromOriginal() {
        BubbleBarLocation bubbleBarLocation = this.lastUpdateLocation;
        return bubbleBarLocation != null && BubbleBarLocation.Companion.isDifferentSides(bubbleBarLocation, this.callback.getStartingBubbleBarLocation(), this.isRtl);
    }

    private final void processLocationUpdate(BubbleBarLocation bubbleBarLocation) {
        actOnLocationUpdate(bubbleBarLocation);
        this.lastUpdateLocation = bubbleBarLocation;
    }

    private final boolean shouldNotifyZoneChanged(BubbleBarLocation bubbleBarLocation) {
        BubbleBarLocation bubbleBarLocation2 = this.lastUpdateLocation;
        return (bubbleBarLocation2 == null) != (bubbleBarLocation == null) || BubbleBarLocation.Companion.isDifferentSides(bubbleBarLocation2, bubbleBarLocation, this.isRtl);
    }

    private final BubbleBarLocation toBubbleBarLocation(DragZone dragZone) {
        if (dragZone instanceof DragZone.Bubble.Left) {
            return BubbleBarLocation.LEFT;
        }
        if (dragZone instanceof DragZone.Bubble.Right) {
            return BubbleBarLocation.RIGHT;
        }
        return null;
    }

    @Override // com.android.wm.shell.shared.bubbles.DropTargetManager.DragZoneChangedListener
    public void onDragEnded(DragZone dragZone) {
        processLocationUpdate(null);
    }

    @Override // com.android.wm.shell.shared.bubbles.DropTargetManager.DragZoneChangedListener
    public void onDragZoneChanged(DraggedObject draggedObject, DragZone dragZone, DragZone dragZone2) {
        processLocationUpdate(toBubbleBarLocation(dragZone2));
    }

    @Override // com.android.wm.shell.shared.bubbles.DropTargetManager.DragZoneChangedListener
    public void onInitialDragZoneSet(DragZone dragZone) {
    }
}
