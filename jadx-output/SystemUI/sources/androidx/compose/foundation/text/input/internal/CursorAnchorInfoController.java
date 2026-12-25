package androidx.compose.foundation.text.input.internal;

import android.view.inputmethod.CursorAnchorInfo;
import androidx.compose.foundation.text.input.TextFieldCharSequence;
import androidx.compose.foundation.text.selection.SelectionManagerKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.graphics.AndroidMatrixConversions_androidKt;
import androidx.compose.ui.graphics.Matrix;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.text.TextLayoutResult;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Job;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class CursorAnchorInfoController {
    private final ComposeInputMethodManager composeImm;
    public boolean includeCharacterBounds;
    public boolean includeEditorBounds;
    public boolean includeInsertionMarker;
    public boolean includeLineBounds;
    private Job monitorJob;
    private final CoroutineScope monitorScope;
    private final TransformedTextFieldState textFieldState;
    private final TextLayoutState textLayoutState;
    private final CursorAnchorInfo.Builder builder = new CursorAnchorInfo.Builder();
    private final float[] matrix = Matrix.m3091constructorimpl(new float[]{1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f});
    private final android.graphics.Matrix androidMatrix = new android.graphics.Matrix();

    public CursorAnchorInfoController(TransformedTextFieldState transformedTextFieldState, TextLayoutState textLayoutState, ComposeInputMethodManager composeInputMethodManager, CoroutineScope coroutineScope) {
        this.textFieldState = transformedTextFieldState;
        this.textLayoutState = textLayoutState;
        this.composeImm = composeInputMethodManager;
        this.monitorScope = coroutineScope;
    }

    public final CursorAnchorInfo calculateCursorAnchorInfo() {
        LayoutCoordinates coreNodeCoordinates;
        LayoutCoordinates decoratorNodeCoordinates;
        TextLayoutResult layoutResult;
        LayoutCoordinates textLayoutNodeCoordinates = this.textLayoutState.getTextLayoutNodeCoordinates();
        if (textLayoutNodeCoordinates != null) {
            if (!textLayoutNodeCoordinates.isAttached$1()) {
                textLayoutNodeCoordinates = null;
            }
            if (textLayoutNodeCoordinates != null && (coreNodeCoordinates = this.textLayoutState.getCoreNodeCoordinates()) != null) {
                if (!coreNodeCoordinates.isAttached$1()) {
                    coreNodeCoordinates = null;
                }
                if (coreNodeCoordinates != null && (decoratorNodeCoordinates = this.textLayoutState.getDecoratorNodeCoordinates()) != null) {
                    if (!decoratorNodeCoordinates.isAttached$1()) {
                        decoratorNodeCoordinates = null;
                    }
                    if (decoratorNodeCoordinates != null && (layoutResult = this.textLayoutState.getLayoutResult()) != null) {
                        TextFieldCharSequence visualText = this.textFieldState.getVisualText();
                        Matrix.m3096resetimpl(this.matrix);
                        textLayoutNodeCoordinates.mo3836transformToScreen58bKbWc(this.matrix);
                        AndroidMatrixConversions_androidKt.m2903setFromEL8BTi8(this.androidMatrix, this.matrix);
                        Rect rectVisibleBounds = SelectionManagerKt.visibleBounds(coreNodeCoordinates);
                        Offset.Companion companion = Offset.Companion;
                        return CursorAnchorInfoBuilder_androidKt.m832buildvxqZcH0(this.builder, visualText, visualText.m813getSelectiond9O1mEE(), visualText.m812getCompositionMzsxiRA(), layoutResult, this.androidMatrix, rectVisibleBounds.m2858translatek4lQ0M(textLayoutNodeCoordinates.mo3829localPositionOfR5De75A(coreNodeCoordinates, companion.m2843getZeroF1C5BW0())), SelectionManagerKt.visibleBounds(decoratorNodeCoordinates).m2858translatek4lQ0M(textLayoutNodeCoordinates.mo3829localPositionOfR5De75A(decoratorNodeCoordinates, companion.m2843getZeroF1C5BW0())), this.includeInsertionMarker, this.includeCharacterBounds, this.includeEditorBounds, this.includeLineBounds);
                    }
                }
            }
        }
        return null;
    }

    public final void requestUpdates(int i) {
        CursorAnchorInfo cursorAnchorInfoCalculateCursorAnchorInfo;
        boolean z = (i & 1) != 0;
        boolean z2 = (i & 2) != 0;
        boolean z3 = (i & 16) != 0;
        boolean z4 = (i & 8) != 0;
        boolean z5 = (i & 4) != 0;
        boolean z6 = (i & 32) != 0;
        if (!z3 && !z4 && !z5 && !z6) {
            z6 = true;
            z3 = true;
            z4 = true;
            z5 = true;
        }
        this.includeInsertionMarker = z3;
        this.includeCharacterBounds = z4;
        this.includeEditorBounds = z5;
        this.includeLineBounds = z6;
        if (z && (cursorAnchorInfoCalculateCursorAnchorInfo = calculateCursorAnchorInfo()) != null) {
            this.composeImm.updateCursorAnchorInfo(cursorAnchorInfoCalculateCursorAnchorInfo);
        }
        Job job = this.monitorJob;
        if (z2) {
            if (job == null || !job.isActive()) {
                this.monitorJob = BuildersKt.launch$default(this.monitorScope, null, CoroutineStart.UNDISPATCHED, new CursorAnchorInfoController$startOrStopMonitoring$1(this, null), 1);
                return;
            }
            return;
        }
        if (job != null) {
            Job.Key key = Job.Key;
            job.cancel(null);
        }
        this.monitorJob = null;
    }
}
