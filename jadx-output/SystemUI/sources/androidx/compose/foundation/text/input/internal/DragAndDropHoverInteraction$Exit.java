package androidx.compose.foundation.text.input.internal;

import androidx.compose.foundation.interaction.Interaction;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class DragAndDropHoverInteraction$Exit implements Interaction {
    private final DragAndDropHoverInteraction$Enter enter;

    public DragAndDropHoverInteraction$Exit(DragAndDropHoverInteraction$Enter dragAndDropHoverInteraction$Enter) {
        this.enter = dragAndDropHoverInteraction$Enter;
    }

    public final DragAndDropHoverInteraction$Enter getEnter() {
        return this.enter;
    }
}
