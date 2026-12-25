package androidx.compose.material3.internal;

import androidx.compose.foundation.gestures.DraggableAnchors;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class AnchoredDraggableUninitializedException extends Throwable {
    private final String message;

    public AnchoredDraggableUninitializedException(boolean z, boolean z2, DraggableAnchors draggableAnchors, Object obj) {
        StringBuilder sbM = TextFieldImplKt$$ExternalSyntheticOutline0.m("AnchoredDraggableState was not initialized correctly. isLookingAhead=", ",didLookahead=", ",anchors=", z, z2);
        sbM.append(draggableAnchors);
        sbM.append(",targetValue=");
        sbM.append(obj);
        this.message = sbM.toString();
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return this.message;
    }
}
