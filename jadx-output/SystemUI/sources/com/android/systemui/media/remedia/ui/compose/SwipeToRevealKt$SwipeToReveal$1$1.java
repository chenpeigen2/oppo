package com.android.systemui.media.remedia.ui.compose;

import androidx.compose.ui.input.pointer.PointerInputChange;
import androidx.compose.ui.input.pointer.PointerType;
import com.android.compose.gesture.NestedDraggable;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class SwipeToRevealKt$SwipeToReveal$1$1 implements NestedDraggable {
    public /* synthetic */ RevealedContentDragController $revealedContentDragController;

    @Override // com.android.compose.gesture.NestedDraggable
    /* renamed from: onDragStarted-w4f02Oo */
    public final NestedDraggable.Controller mo4871onDragStartedw4f02Oo(long j, float f, int i, PointerType pointerType) {
        return this.$revealedContentDragController;
    }

    @Override // com.android.compose.gesture.NestedDraggable
    public final boolean shouldConsumeNestedPostScroll(float f) {
        return this.$revealedContentDragController.shouldConsumePostScrolls(f);
    }

    @Override // com.android.compose.gesture.NestedDraggable
    public final boolean shouldConsumeNestedPreScroll(float f) {
        return this.$revealedContentDragController.shouldConsumePreScrolls(f);
    }

    @Override // com.android.compose.gesture.NestedDraggable
    public /* bridge */ /* synthetic */ boolean shouldStartDrag(PointerInputChange pointerInputChange) {
        return super.shouldStartDrag(pointerInputChange);
    }
}
