package androidx.compose.foundation.text.selection;

import androidx.compose.foundation.contextmenu.ContextMenuState;
import androidx.compose.foundation.text.Handle;
import androidx.compose.foundation.text.selection.Selection;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.geometry.RectKt;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.LayoutCoordinatesKt;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.unit.IntSize;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.ranges.RangesKt___RangesKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class SelectionManagerKt {
    private static final Rect invertedInfiniteRect = new Rect(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY, Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Handle.values().length];
            try {
                Handle handle = Handle.Cursor;
                iArr[1] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                Handle handle2 = Handle.Cursor;
                iArr[2] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                Handle handle3 = Handle.Cursor;
                iArr[0] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* renamed from: calculateSelectionMagnifierCenterAndroid-O0kMr_c, reason: not valid java name */
    public static final long m999calculateSelectionMagnifierCenterAndroidO0kMr_c(SelectionManager selectionManager, long j) {
        Selection selection = selectionManager.getSelection();
        if (selection == null) {
            return Offset.Companion.m2842getUnspecifiedF1C5BW0();
        }
        Handle draggingHandle = selectionManager.getDraggingHandle();
        int i = draggingHandle == null ? -1 : WhenMappings.$EnumSwitchMapping$0[draggingHandle.ordinal()];
        if (i == -1) {
            return Offset.Companion.m2842getUnspecifiedF1C5BW0();
        }
        if (i == 1) {
            return m1001getMagnifierCenterJVtK1S4(selectionManager, j, selection.getStart());
        }
        if (i == 2) {
            return m1001getMagnifierCenterJVtK1S4(selectionManager, j, selection.getEnd());
        }
        if (i != 3) {
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
            return 0L;
        }
        Path$$ExternalSyntheticBUOutline0.m$1("SelectionContainer does not support cursor");
        return 0L;
    }

    /* renamed from: containsInclusive-Uv8p0NA, reason: not valid java name */
    public static final boolean m1000containsInclusiveUv8p0NA(Rect rect, long j) {
        float left = rect.getLeft();
        float right = rect.getRight();
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32));
        if (left > fIntBitsToFloat || fIntBitsToFloat > right) {
            return false;
        }
        float top = rect.getTop();
        float bottom = rect.getBottom();
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L));
        return top <= fIntBitsToFloat2 && fIntBitsToFloat2 <= bottom;
    }

    public static final Function1 contextMenuBuilder(SelectionManager selectionManager, ContextMenuState contextMenuState) {
        SelectionManagerKt$$ExternalSyntheticLambda0 selectionManagerKt$$ExternalSyntheticLambda0 = new SelectionManagerKt$$ExternalSyntheticLambda0();
        selectionManagerKt$$ExternalSyntheticLambda0.f$0 = selectionManager;
        selectionManagerKt$$ExternalSyntheticLambda0.f$1 = contextMenuState;
        VarHandle.storeStoreFence();
        return selectionManagerKt$$ExternalSyntheticLambda0;
    }

    /* renamed from: getMagnifierCenter-JVtK1S4, reason: not valid java name */
    public static final long m1001getMagnifierCenterJVtK1S4(SelectionManager selectionManager, long j, Selection.AnchorInfo anchorInfo) {
        LayoutCoordinates containerLayoutCoordinates;
        LayoutCoordinates layoutCoordinates;
        int offset;
        float fCoerceIn;
        Selectable anchorSelectable$foundation = selectionManager.getAnchorSelectable$foundation(anchorInfo);
        if (anchorSelectable$foundation != null && (containerLayoutCoordinates = selectionManager.getContainerLayoutCoordinates()) != null && (layoutCoordinates = anchorSelectable$foundation.getLayoutCoordinates()) != null && (offset = anchorInfo.getOffset()) <= anchorSelectable$foundation.getLastVisibleOffset()) {
            Offset offsetM992getCurrentDragPosition_m7T9E = selectionManager.m992getCurrentDragPosition_m7T9E();
            offsetM992getCurrentDragPosition_m7T9E.getClass();
            float fIntBitsToFloat = Float.intBitsToFloat((int) (layoutCoordinates.mo3829localPositionOfR5De75A(containerLayoutCoordinates, offsetM992getCurrentDragPosition_m7T9E.packedValue) >> 32));
            MultiWidgetSelectionDelegate multiWidgetSelectionDelegate = (MultiWidgetSelectionDelegate) anchorSelectable$foundation;
            long jM963getRangeOfLineContainingjx7JFs = multiWidgetSelectionDelegate.m963getRangeOfLineContainingjx7JFs(offset);
            if (TextRange.m4215getCollapsedimpl(jM963getRangeOfLineContainingjx7JFs)) {
                fCoerceIn = multiWidgetSelectionDelegate.getLineLeft(offset);
            } else {
                float lineLeft = multiWidgetSelectionDelegate.getLineLeft((int) (jM963getRangeOfLineContainingjx7JFs >> 32));
                float lineRight = multiWidgetSelectionDelegate.getLineRight(((int) (jM963getRangeOfLineContainingjx7JFs & 4294967295L)) - 1);
                fCoerceIn = RangesKt___RangesKt.coerceIn(fIntBitsToFloat, Math.min(lineLeft, lineRight), Math.max(lineLeft, lineRight));
            }
            if (fCoerceIn == -1.0f) {
                return Offset.Companion.m2842getUnspecifiedF1C5BW0();
            }
            if (!IntSize.m4575equalsimpl0(j, IntSize.Companion.m4577getZeroYbymL2g()) && Math.abs(fIntBitsToFloat - fCoerceIn) > ((int) (j >> 32)) / 2) {
                return Offset.Companion.m2842getUnspecifiedF1C5BW0();
            }
            return multiWidgetSelectionDelegate.getCenterYForOffset(offset) == -1.0f ? Offset.Companion.m2842getUnspecifiedF1C5BW0() : containerLayoutCoordinates.mo3829localPositionOfR5De75A(layoutCoordinates, (Float.floatToRawIntBits(fCoerceIn) << 32) | (Float.floatToRawIntBits(r12) & 4294967295L));
        }
        return Offset.Companion.m2842getUnspecifiedF1C5BW0();
    }

    public static final Rect getSelectedRegionRect(List<? extends Pair<? extends Selectable, Selection>> list, LayoutCoordinates layoutCoordinates) {
        LayoutCoordinates layoutCoordinates2;
        int[] iArr;
        List<? extends Pair<? extends Selectable, Selection>> list2 = list;
        if (list2.isEmpty()) {
            return invertedInfiniteRect;
        }
        Rect rect = invertedInfiniteRect;
        float fMin = rect.left;
        float fMin2 = rect.top;
        float fMax = rect.right;
        float fMax2 = rect.bottom;
        int size = list2.size();
        char c = 0;
        int i = 0;
        while (i < size) {
            Pair<? extends Selectable, Selection> pair = list2.get(i);
            Selectable selectable = (Selectable) pair.component1();
            Selection selection = (Selection) pair.component2();
            int offset = selection.getStart().getOffset();
            int offset2 = selection.getEnd().getOffset();
            if (offset != offset2 && (layoutCoordinates2 = selectable.getLayoutCoordinates()) != null) {
                int iMin = Math.min(offset, offset2);
                int iMax = Math.max(offset, offset2) - 1;
                if (iMin == iMax) {
                    iArr = new int[1];
                    iArr[c] = iMin;
                } else {
                    int[] iArr2 = new int[2];
                    iArr2[c] = iMin;
                    iArr2[1] = iMax;
                    iArr = iArr2;
                }
                Rect rect2 = invertedInfiniteRect;
                float fMin3 = rect2.left;
                float fMin4 = rect2.top;
                float fMax3 = rect2.right;
                float fMax4 = rect2.bottom;
                int length = iArr.length;
                int i2 = 0;
                while (i2 < length) {
                    int i3 = i2;
                    Rect boundingBox = selectable.getBoundingBox(iArr[i3]);
                    fMin3 = Math.min(fMin3, boundingBox.getLeft());
                    fMin4 = Math.min(fMin4, boundingBox.getTop());
                    fMax3 = Math.max(fMax3, boundingBox.getRight());
                    fMax4 = Math.max(fMax4, boundingBox.getBottom());
                    i2 = i3 + 1;
                }
                long jFloatToRawIntBits = (Float.floatToRawIntBits(fMin3) << 32) | (Float.floatToRawIntBits(fMin4) & 4294967295L);
                long jFloatToRawIntBits2 = Float.floatToRawIntBits(fMax3);
                long jMo3829localPositionOfR5De75A = layoutCoordinates.mo3829localPositionOfR5De75A(layoutCoordinates2, jFloatToRawIntBits);
                long jMo3829localPositionOfR5De75A2 = layoutCoordinates.mo3829localPositionOfR5De75A(layoutCoordinates2, (Float.floatToRawIntBits(fMax4) & 4294967295L) | (jFloatToRawIntBits2 << 32));
                fMin = Math.min(fMin, Float.intBitsToFloat((int) (jMo3829localPositionOfR5De75A >> 32)));
                fMin2 = Math.min(fMin2, Float.intBitsToFloat((int) (jMo3829localPositionOfR5De75A & 4294967295L)));
                fMax = Math.max(fMax, Float.intBitsToFloat((int) (jMo3829localPositionOfR5De75A2 >> 32)));
                fMax2 = Math.max(fMax2, Float.intBitsToFloat((int) (jMo3829localPositionOfR5De75A2 & 4294967295L)));
            }
            i++;
            list2 = list;
            c = 0;
        }
        return new Rect(fMin, fMin2, fMax, fMax2);
    }

    public static final Selection merge(Selection selection, Selection selection2) {
        Selection selectionMerge;
        return (selection == null || (selectionMerge = selection.merge(selection2)) == null) ? selection2 : selectionMerge;
    }

    public static final Rect visibleBounds(LayoutCoordinates layoutCoordinates) {
        Rect rectBoundsInWindow = LayoutCoordinatesKt.boundsInWindow(layoutCoordinates, true);
        return RectKt.m2859Rect0a9Yr6o(layoutCoordinates.mo3837windowToLocalMKHz9U(rectBoundsInWindow.m2856getTopLeftF1C5BW0()), layoutCoordinates.mo3837windowToLocalMKHz9U(rectBoundsInWindow.m2850getBottomRightF1C5BW0()));
    }
}
