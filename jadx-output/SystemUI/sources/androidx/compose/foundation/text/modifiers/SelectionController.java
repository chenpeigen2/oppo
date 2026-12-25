package androidx.compose.foundation.text.modifiers;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.foundation.text.selection.MultiWidgetSelectionDelegate;
import androidx.compose.foundation.text.selection.Selectable;
import androidx.compose.foundation.text.selection.Selection;
import androidx.compose.foundation.text.selection.SelectionRegistrar;
import androidx.compose.foundation.text.selection.SelectionRegistrarImpl;
import androidx.compose.runtime.RememberObserver;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.ClipOp;
import androidx.compose.ui.graphics.Path;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScope$drawContext$1;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScopeKt$asDrawTransform$1;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.input.pointer.PointerIcon;
import androidx.compose.ui.input.pointer.PointerIconKt;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.text.TextLayoutResult;
import java.lang.invoke.VarHandle;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class SelectionController implements RememberObserver {
    public final long backgroundSelectionColor;
    private final Modifier modifier;
    private StaticTextSelectionParams params;
    private Selectable selectable;
    public final long selectableId;
    private final SelectionRegistrar selectionRegistrar;

    public SelectionController(long j, SelectionRegistrar selectionRegistrar, long j2) {
        StaticTextSelectionParams empty = StaticTextSelectionParams.Companion.getEmpty();
        this.selectableId = j;
        this.selectionRegistrar = selectionRegistrar;
        this.backgroundSelectionColor = j2;
        this.params = empty;
        SelectionController$$ExternalSyntheticLambda0 selectionController$$ExternalSyntheticLambda0 = new SelectionController$$ExternalSyntheticLambda0(2);
        selectionController$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.modifier = PointerIconKt.pointerHoverIcon(SelectionController_androidKt.makeSelectionModifier(selectionRegistrar, j, selectionController$$ExternalSyntheticLambda0), PointerIcon.Companion.getText(), false);
    }

    public final void draw(DrawScope drawScope) {
        Selection selection = (Selection) ((SelectionRegistrarImpl) this.selectionRegistrar).getSubselections().get(this.selectableId);
        if (selection == null) {
            return;
        }
        int offset = !selection.getHandlesCrossed() ? selection.getStart().getOffset() : selection.getEnd().getOffset();
        int offset2 = !selection.getHandlesCrossed() ? selection.getEnd().getOffset() : selection.getStart().getOffset();
        if (offset == offset2) {
            return;
        }
        Selectable selectable = this.selectable;
        int lastVisibleOffset = selectable != null ? selectable.getLastVisibleOffset() : 0;
        if (offset > lastVisibleOffset) {
            offset = lastVisibleOffset;
        }
        if (offset2 > lastVisibleOffset) {
            offset2 = lastVisibleOffset;
        }
        Path pathForRange = this.params.getPathForRange(offset, offset2);
        if (pathForRange == null) {
            return;
        }
        if (!this.params.getShouldClip()) {
            DrawScope.m3251drawPathLG529CI$default(drawScope, pathForRange, this.backgroundSelectionColor, null, 0, 60);
            return;
        }
        float fIntBitsToFloat = Float.intBitsToFloat((int) (drawScope.mo3230getSizeNHjbRc() >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (drawScope.mo3230getSizeNHjbRc() & 4294967295L));
        int iM2993getIntersectrtfAjoo = ClipOp.Companion.m2993getIntersectrtfAjoo();
        CanvasDrawScope$drawContext$1 canvasDrawScope$drawContext$1 = (CanvasDrawScope$drawContext$1) drawScope.getDrawContext();
        long jMo3235getSizeNHjbRc = canvasDrawScope$drawContext$1.mo3235getSizeNHjbRc();
        canvasDrawScope$drawContext$1.getCanvas().save();
        try {
            ((CanvasDrawScopeKt$asDrawTransform$1) canvasDrawScope$drawContext$1.getTransform()).m3238clipRectN_I0leg(0.0f, 0.0f, fIntBitsToFloat, fIntBitsToFloat2, iM2993getIntersectrtfAjoo);
            DrawScope.m3251drawPathLG529CI$default(drawScope, pathForRange, this.backgroundSelectionColor, null, 0, 60);
        } finally {
            ChangeSize$$ExternalSyntheticOutline0.m(canvasDrawScope$drawContext$1, jMo3235getSizeNHjbRc);
        }
    }

    public final Modifier getModifier() {
        return this.modifier;
    }

    @Override // androidx.compose.runtime.RememberObserver
    public final void onAbandoned() {
        Selectable selectable = this.selectable;
        if (selectable != null) {
            ((SelectionRegistrarImpl) this.selectionRegistrar).unsubscribe(selectable);
            this.selectable = null;
        }
    }

    @Override // androidx.compose.runtime.RememberObserver
    public final void onForgotten() {
        Selectable selectable = this.selectable;
        if (selectable != null) {
            ((SelectionRegistrarImpl) this.selectionRegistrar).unsubscribe(selectable);
            this.selectable = null;
        }
    }

    @Override // androidx.compose.runtime.RememberObserver
    public final void onRemembered() {
        SelectionRegistrar selectionRegistrar = this.selectionRegistrar;
        SelectionController$$ExternalSyntheticLambda0 selectionController$$ExternalSyntheticLambda0 = new SelectionController$$ExternalSyntheticLambda0(0);
        selectionController$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        SelectionController$$ExternalSyntheticLambda0 selectionController$$ExternalSyntheticLambda02 = new SelectionController$$ExternalSyntheticLambda0(1);
        selectionController$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        this.selectable = ((SelectionRegistrarImpl) selectionRegistrar).subscribe(new MultiWidgetSelectionDelegate(this.selectableId, selectionController$$ExternalSyntheticLambda0, selectionController$$ExternalSyntheticLambda02));
    }

    public final void updateGlobalPosition(LayoutCoordinates layoutCoordinates) {
        this.params = StaticTextSelectionParams.copy$default(this.params, layoutCoordinates, null, 2);
        ((SelectionRegistrarImpl) this.selectionRegistrar).notifyPositionChange(this.selectableId);
    }

    public final void updateTextLayout(TextLayoutResult textLayoutResult) {
        TextLayoutResult textLayoutResult2 = this.params.getTextLayoutResult();
        if (textLayoutResult2 != null && !Intrinsics.areEqual(textLayoutResult2.getLayoutInput().getText(), textLayoutResult.getLayoutInput().getText())) {
            ((SelectionRegistrarImpl) this.selectionRegistrar).notifySelectableChange(this.selectableId);
        }
        this.params = StaticTextSelectionParams.copy$default(this.params, null, textLayoutResult, 1);
    }
}
