package androidx.compose.foundation.text;

import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.foundation.OverscrollKt;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.platform.InspectableValueKt;
import androidx.compose.ui.platform.InspectorInfo;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.input.TextFieldValue;
import androidx.compose.ui.text.input.TransformedText;
import androidx.compose.ui.text.input.VisualTransformation;
import com.android.systemui.qs.composefragment.FrameLayoutTouchPassthrough;
import java.lang.invoke.VarHandle;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class TextFieldScrollKt {
    public static final Rect access$getCursorRectInScroller(Placeable.PlacementScope placementScope, int i, TransformedText transformedText, TextLayoutResult textLayoutResult, boolean z, int i2) {
        Rect zero;
        if (textLayoutResult == null || (zero = textLayoutResult.getCursorRect(transformedText.getOffsetMapping().originalToTransformed(i))) == null) {
            zero = Rect.Companion.getZero();
        }
        int iMo233roundToPx0680j_4 = placementScope.mo233roundToPx0680j_4(TextFieldCursor_androidKt.getDefaultCursorThickness());
        return Rect.copy$default(zero, z ? (i2 - zero.getLeft()) - iMo233roundToPx0680j_4 : zero.getLeft(), z ? i2 - zero.getLeft() : iMo233roundToPx0680j_4 + zero.getLeft(), 0.0f, 10);
    }

    public static final Modifier defaultTextFieldScroll(Modifier modifier, TextFieldScrollerPosition textFieldScrollerPosition, TextFieldValue textFieldValue, VisualTransformation visualTransformation, OverscrollEffect overscrollEffect, Function0 function0) {
        Modifier verticalScrollLayoutModifier;
        Orientation orientation = textFieldScrollerPosition.getOrientation();
        long jM4363getSelectiond9O1mEE = textFieldValue.m4363getSelectiond9O1mEE();
        TextRange.Companion companion = TextRange.Companion;
        int iM4218getMinimpl = (int) (jM4363getSelectiond9O1mEE >> 32);
        long j = textFieldScrollerPosition.previousSelection;
        if (iM4218getMinimpl == ((int) (j >> 32))) {
            int i = (int) (jM4363getSelectiond9O1mEE & 4294967295L);
            iM4218getMinimpl = i != ((int) (4294967295L & j)) ? i : TextRange.m4218getMinimpl(jM4363getSelectiond9O1mEE);
        }
        textFieldScrollerPosition.m777setPreviousSelection5zctL8(textFieldValue.m4363getSelectiond9O1mEE());
        TransformedText transformedTextFilterWithValidation = ValidatingOffsetMappingKt.filterWithValidation(visualTransformation, textFieldValue.getAnnotatedString());
        int iOrdinal = orientation.ordinal();
        if (iOrdinal == 0) {
            verticalScrollLayoutModifier = new VerticalScrollLayoutModifier(textFieldScrollerPosition, iM4218getMinimpl, transformedTextFilterWithValidation, function0);
        } else {
            if (iOrdinal != 1) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            verticalScrollLayoutModifier = new HorizontalScrollLayoutModifier(textFieldScrollerPosition, iM4218getMinimpl, transformedTextFilterWithValidation, function0);
        }
        return ClipKt.clipToBounds(OverscrollKt.overscroll(modifier, overscrollEffect)).then(verticalScrollLayoutModifier);
    }

    public static final Modifier textFieldScrollable(Modifier modifier, final TextFieldScrollerPosition textFieldScrollerPosition, final MutableInteractionSource mutableInteractionSource, final boolean z, OverscrollEffect overscrollEffect) {
        Function1 noInspectorInfo = InspectableValueKt.isDebugInspectorInfoEnabled ? new Function1() { // from class: androidx.compose.foundation.text.TextFieldScrollKt$textFieldScrollable$$inlined$debugInspectorInfo$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                InspectorInfo inspectorInfo = (InspectorInfo) obj;
                inspectorInfo.setName("textFieldScrollable");
                inspectorInfo.getProperties().set("scrollerPosition", textFieldScrollerPosition);
                inspectorInfo.getProperties().set("interactionSource", mutableInteractionSource);
                inspectorInfo.getProperties().set(FrameLayoutTouchPassthrough.COL_CLIP_ENABLED, Boolean.valueOf(z));
                return Unit.INSTANCE;
            }
        } : InspectableValueKt.getNoInspectorInfo();
        TextFieldScrollKt$$ExternalSyntheticLambda0 textFieldScrollKt$$ExternalSyntheticLambda0 = new TextFieldScrollKt$$ExternalSyntheticLambda0();
        textFieldScrollKt$$ExternalSyntheticLambda0.f$0 = textFieldScrollerPosition;
        textFieldScrollKt$$ExternalSyntheticLambda0.f$1 = z;
        textFieldScrollKt$$ExternalSyntheticLambda0.f$2 = overscrollEffect;
        textFieldScrollKt$$ExternalSyntheticLambda0.f$3 = mutableInteractionSource;
        VarHandle.storeStoreFence();
        return ComposedModifierKt.composed(modifier, noInspectorInfo, textFieldScrollKt$$ExternalSyntheticLambda0);
    }
}
