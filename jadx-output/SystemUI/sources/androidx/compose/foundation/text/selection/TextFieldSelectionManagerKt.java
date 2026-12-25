package androidx.compose.foundation.text.selection;

import androidx.compose.foundation.contextmenu.ContextMenuScope;
import androidx.compose.foundation.contextmenu.ContextMenuState;
import androidx.compose.foundation.text.CommonContextMenuAreaKt;
import androidx.compose.foundation.text.Handle;
import androidx.compose.foundation.text.LegacyTextFieldState;
import androidx.compose.foundation.text.TextContextMenuItems;
import androidx.compose.foundation.text.TextDelegate;
import androidx.compose.foundation.text.TextLayoutResultProxy;
import androidx.compose.runtime.State;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.unit.IntSize;
import java.lang.invoke.VarHandle;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.ranges.RangesKt___RangesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class TextFieldSelectionManagerKt {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Handle.values().length];
            try {
                Handle handle = Handle.Cursor;
                iArr[0] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                Handle handle2 = Handle.Cursor;
                iArr[1] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                Handle handle3 = Handle.Cursor;
                iArr[2] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00ce  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void TextFieldSelectionHandle(boolean r12, androidx.compose.ui.text.style.ResolvedTextDirection r13, androidx.compose.foundation.text.selection.TextFieldSelectionManager r14, androidx.compose.runtime.Composer r15, int r16) {
        /*
            Method dump skipped, instructions count: 277
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.selection.TextFieldSelectionManagerKt.TextFieldSelectionHandle(boolean, androidx.compose.ui.text.style.ResolvedTextDirection, androidx.compose.foundation.text.selection.TextFieldSelectionManager, androidx.compose.runtime.Composer, int):void");
    }

    /* renamed from: calculateSelectionMagnifierCenterAndroid-O0kMr_c, reason: not valid java name */
    public static final long m1021calculateSelectionMagnifierCenterAndroidO0kMr_c(TextFieldSelectionManager textFieldSelectionManager, long j) {
        long j2;
        TextLayoutResultProxy layoutResult;
        TextDelegate textDelegate;
        AnnotatedString text;
        Offset offsetM1014getCurrentDragPosition_m7T9E = textFieldSelectionManager.m1014getCurrentDragPosition_m7T9E();
        if (offsetM1014getCurrentDragPosition_m7T9E == null) {
            return Offset.Companion.m2842getUnspecifiedF1C5BW0();
        }
        long j3 = offsetM1014getCurrentDragPosition_m7T9E.packedValue;
        AnnotatedString transformedText$foundation = textFieldSelectionManager.getTransformedText$foundation();
        if (transformedText$foundation == null || transformedText$foundation.getLength() == 0) {
            return Offset.Companion.m2842getUnspecifiedF1C5BW0();
        }
        Handle draggingHandle = textFieldSelectionManager.getDraggingHandle();
        int i = draggingHandle == null ? -1 : WhenMappings.$EnumSwitchMapping$0[draggingHandle.ordinal()];
        if (i == -1) {
            return Offset.Companion.m2842getUnspecifiedF1C5BW0();
        }
        if (i == 1 || i == 2) {
            long jM4363getSelectiond9O1mEE = textFieldSelectionManager.getValue$foundation().m4363getSelectiond9O1mEE();
            TextRange.Companion companion = TextRange.Companion;
            j2 = jM4363getSelectiond9O1mEE >> 32;
        } else {
            if (i != 3) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return 0L;
            }
            long jM4363getSelectiond9O1mEE2 = textFieldSelectionManager.getValue$foundation().m4363getSelectiond9O1mEE();
            TextRange.Companion companion2 = TextRange.Companion;
            j2 = jM4363getSelectiond9O1mEE2 & 4294967295L;
        }
        int i2 = (int) j2;
        LegacyTextFieldState state$foundation = textFieldSelectionManager.getState$foundation();
        if (state$foundation == null || (layoutResult = state$foundation.getLayoutResult()) == null) {
            return Offset.Companion.m2842getUnspecifiedF1C5BW0();
        }
        LegacyTextFieldState state$foundation2 = textFieldSelectionManager.getState$foundation();
        if (state$foundation2 == null || (textDelegate = state$foundation2.getTextDelegate()) == null || (text = textDelegate.getText()) == null) {
            return Offset.Companion.m2842getUnspecifiedF1C5BW0();
        }
        int iCoerceIn = RangesKt___RangesKt.coerceIn(textFieldSelectionManager.getOffsetMapping$foundation().originalToTransformed(i2), 0, text.getLength());
        float fIntBitsToFloat = Float.intBitsToFloat((int) (layoutResult.m785translateDecorationToInnerCoordinatesMKHz9U$foundation(j3) >> 32));
        TextLayoutResult value = layoutResult.getValue();
        int lineForOffset = value.getLineForOffset(iCoerceIn);
        float lineLeft = value.getLineLeft(lineForOffset);
        float lineRight = value.getLineRight(lineForOffset);
        float fCoerceIn = RangesKt___RangesKt.coerceIn(fIntBitsToFloat, Math.min(lineLeft, lineRight), Math.max(lineLeft, lineRight));
        if (!IntSize.m4575equalsimpl0(j, IntSize.Companion.m4577getZeroYbymL2g()) && Math.abs(fIntBitsToFloat - fCoerceIn) > ((int) (j >> 32)) / 2) {
            return Offset.Companion.m2842getUnspecifiedF1C5BW0();
        }
        float lineTop = value.getLineTop(lineForOffset);
        return (Float.floatToRawIntBits(fCoerceIn) << 32) | (Float.floatToRawIntBits(((value.getLineBottom(lineForOffset) - lineTop) / 2.0f) + lineTop) & 4294967295L);
    }

    public static final Function1 contextMenuBuilder(TextFieldSelectionManager textFieldSelectionManager, ContextMenuState contextMenuState, State state) {
        TextFieldSelectionManagerKt$$ExternalSyntheticLambda0 textFieldSelectionManagerKt$$ExternalSyntheticLambda0 = new TextFieldSelectionManagerKt$$ExternalSyntheticLambda0();
        textFieldSelectionManagerKt$$ExternalSyntheticLambda0.f$0 = state;
        textFieldSelectionManagerKt$$ExternalSyntheticLambda0.f$1 = textFieldSelectionManager;
        textFieldSelectionManagerKt$$ExternalSyntheticLambda0.f$2 = contextMenuState;
        VarHandle.storeStoreFence();
        return textFieldSelectionManagerKt$$ExternalSyntheticLambda0;
    }

    public static final void contextMenuBuilder$lambda$0$textFieldItem(ContextMenuScope contextMenuScope, ContextMenuState contextMenuState, TextContextMenuItems textContextMenuItems, boolean z, Function0 function0) {
        if (z) {
            ContextMenuScope.item$default(contextMenuScope, new CommonContextMenuAreaKt.AnonymousClass1(textContextMenuItems), null, new CommonContextMenuAreaKt.AnonymousClass2(function0, contextMenuState), 14);
        }
    }

    public static final boolean isSelectionHandleInVisibleBoundDefault(TextFieldSelectionManager textFieldSelectionManager, boolean z) {
        LayoutCoordinates layoutCoordinates;
        Rect rectVisibleBounds;
        LegacyTextFieldState state$foundation = textFieldSelectionManager.getState$foundation();
        if (state$foundation == null || (layoutCoordinates = state$foundation.getLayoutCoordinates()) == null || (rectVisibleBounds = SelectionManagerKt.visibleBounds(layoutCoordinates)) == null) {
            return false;
        }
        return SelectionManagerKt.m1000containsInclusiveUv8p0NA(rectVisibleBounds, textFieldSelectionManager.m1016getHandlePositiontuRUvjQ$foundation(z));
    }
}
