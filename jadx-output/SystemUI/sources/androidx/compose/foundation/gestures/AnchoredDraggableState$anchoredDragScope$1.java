package androidx.compose.foundation.gestures;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class AnchoredDraggableState$anchoredDragScope$1 {
    public float distance;
    public Object leftBound;
    public Object rightBound;
    public /* synthetic */ AnchoredDraggableState this$0;

    public final void dragTo(float f, float f2) {
        AnchoredDraggableState anchoredDraggableState = this.this$0;
        float offset = anchoredDraggableState.getOffset();
        anchoredDraggableState.setOffset(f);
        anchoredDraggableState.setLastVelocity(f2);
        if (Float.isNaN(offset)) {
            return;
        }
        boolean z = f >= offset;
        if (anchoredDraggableState.getOffset() == ((DefaultDraggableAnchors) anchoredDraggableState.getAnchors()).positionOf(anchoredDraggableState.getCurrentValue())) {
            Object objClosestAnchor = anchoredDraggableState.getAnchors().closestAnchor(anchoredDraggableState.getOffset() + (z ? 1.0f : -1.0f), z);
            if (objClosestAnchor == null) {
                objClosestAnchor = anchoredDraggableState.getCurrentValue();
            }
            if (z) {
                this.leftBound = anchoredDraggableState.getCurrentValue();
                this.rightBound = objClosestAnchor;
            } else {
                this.leftBound = objClosestAnchor;
                this.rightBound = anchoredDraggableState.getCurrentValue();
            }
        } else {
            Object objClosestAnchor2 = anchoredDraggableState.getAnchors().closestAnchor(anchoredDraggableState.getOffset(), false);
            if (objClosestAnchor2 == null) {
                objClosestAnchor2 = anchoredDraggableState.getCurrentValue();
            }
            Object objClosestAnchor3 = anchoredDraggableState.getAnchors().closestAnchor(anchoredDraggableState.getOffset(), true);
            if (objClosestAnchor3 == null) {
                objClosestAnchor3 = anchoredDraggableState.getCurrentValue();
            }
            this.leftBound = objClosestAnchor2;
            this.rightBound = objClosestAnchor3;
        }
        DraggableAnchors anchors = anchoredDraggableState.getAnchors();
        Object obj = this.leftBound;
        obj.getClass();
        float fPositionOf = ((DefaultDraggableAnchors) anchors).positionOf(obj);
        DraggableAnchors anchors2 = anchoredDraggableState.getAnchors();
        Object obj2 = this.rightBound;
        obj2.getClass();
        this.distance = Math.abs(fPositionOf - ((DefaultDraggableAnchors) anchors2).positionOf(obj2));
        if (Math.abs(anchoredDraggableState.getOffset() - ((DefaultDraggableAnchors) anchoredDraggableState.getAnchors()).positionOf(anchoredDraggableState.getCurrentValue())) >= this.distance / 2.0f) {
            Object currentValue = z ? this.rightBound : this.leftBound;
            if (currentValue == null) {
                currentValue = anchoredDraggableState.getCurrentValue();
            }
            if (((Boolean) anchoredDraggableState.getConfirmValueChange$foundation().invoke(currentValue)).booleanValue()) {
                anchoredDraggableState.setCurrentValue(currentValue);
            }
        }
    }

    public final float getDistance() {
        return this.distance;
    }

    public final Object getLeftBound() {
        return this.leftBound;
    }

    public final Object getRightBound() {
        return this.rightBound;
    }

    public final void setDistance(float f) {
        this.distance = f;
    }

    public final void setLeftBound(Object obj) {
        this.leftBound = obj;
    }

    public final void setRightBound(Object obj) {
        this.rightBound = obj;
    }
}
