package androidx.compose.foundation.text;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.runtime.MutableFloatState;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.PrimitiveSnapshotStateKt;
import androidx.compose.runtime.SnapshotIntStateKt;
import androidx.compose.runtime.SnapshotMutableFloatStateImpl;
import androidx.compose.runtime.SnapshotMutableIntStateImpl;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.saveable.ListSaverKt;
import androidx.compose.runtime.saveable.Saver;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.text.TextRange;
import kotlin.ranges.RangesKt___RangesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class TextFieldScrollerPosition {
    public static final Companion Companion = new Companion();
    private static final Saver Saver = ListSaverKt.listSaver(new TextFieldScrollerPosition$$ExternalSyntheticLambda0(), new TextFieldScrollerPosition$$ExternalSyntheticLambda1());
    private final MutableFloatState offset$delegate;
    private final MutableState orientation$delegate;
    private final MutableFloatState maximum$delegate = PrimitiveSnapshotStateKt.mutableFloatStateOf(0.0f);
    private final MutableIntState viewportSize$delegate = SnapshotIntStateKt.mutableIntStateOf(0);
    private Rect previousCursorRect = Rect.Companion.getZero();
    public long previousSelection = TextRange.Companion.m4221getZerod9O1mEE();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final Saver getSaver() {
            return TextFieldScrollerPosition.Saver;
        }
    }

    public TextFieldScrollerPosition(Orientation orientation, float f) {
        this.offset$delegate = PrimitiveSnapshotStateKt.mutableFloatStateOf(f);
        this.orientation$delegate = SnapshotStateKt.mutableStateOf(orientation, SnapshotStateKt.structuralEqualityPolicy());
    }

    private final void setMaximum(float f) {
        ((SnapshotMutableFloatStateImpl) this.maximum$delegate).setFloatValue(f);
    }

    private final void setViewportSize(int i) {
        ((SnapshotMutableIntStateImpl) this.viewportSize$delegate).setIntValue(i);
    }

    public final float getMaximum() {
        return this.maximum$delegate.getFloatValue();
    }

    public final float getOffset() {
        return this.offset$delegate.getFloatValue();
    }

    public final Orientation getOrientation() {
        return (Orientation) this.orientation$delegate.getValue();
    }

    /* renamed from: getPreviousSelection-d9O1mEE, reason: not valid java name */
    public final long m776getPreviousSelectiond9O1mEE() {
        return this.previousSelection;
    }

    public final int getViewportSize() {
        return ((SnapshotMutableIntStateImpl) this.viewportSize$delegate).getIntValue();
    }

    public final void setOffset(float f) {
        ((SnapshotMutableFloatStateImpl) this.offset$delegate).setFloatValue(f);
    }

    public final void setOrientation(Orientation orientation) {
        this.orientation$delegate.setValue(orientation);
    }

    /* renamed from: setPreviousSelection-5zc-tL8, reason: not valid java name */
    public final void m777setPreviousSelection5zctL8(long j) {
        this.previousSelection = j;
    }

    public final void update(Orientation orientation, Rect rect, int i, int i2) {
        float f = i2 - i;
        setMaximum(f);
        if (rect.getLeft() != this.previousCursorRect.getLeft() || rect.getTop() != this.previousCursorRect.getTop()) {
            boolean z = orientation == Orientation.Vertical;
            float top = z ? rect.getTop() : rect.getLeft();
            float bottom = z ? rect.getBottom() : rect.getRight();
            float offset = getOffset();
            float f2 = i;
            float f3 = offset + f2;
            setOffset(getOffset() + ((bottom <= f3 && (top >= offset || bottom - top <= f2)) ? (top >= offset || bottom - top > f2) ? 0.0f : top - offset : bottom - f3));
            this.previousCursorRect = rect;
        }
        setOffset(RangesKt___RangesKt.coerceIn(getOffset(), 0.0f, f));
        setViewportSize(i);
    }
}
