package androidx.compose.foundation.text;

import androidx.compose.foundation.text.selection.SelectionManagerKt;
import androidx.compose.ui.graphics.Canvas;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Paint;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.SpanStyle;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextPainter;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.TextRangeKt;
import androidx.compose.ui.text.input.EditCommand;
import androidx.compose.ui.text.input.EditProcessor;
import androidx.compose.ui.text.input.ImeOptions;
import androidx.compose.ui.text.input.OffsetMapping;
import androidx.compose.ui.text.input.TextFieldValue;
import androidx.compose.ui.text.input.TextInputService;
import androidx.compose.ui.text.input.TextInputSession;
import androidx.compose.ui.text.input.TransformedText;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.LayoutDirection;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.Triple;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$ObjectRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class TextFieldDelegate {
    public static final Companion Companion = new Companion();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        /* renamed from: drawHighlight-Le-punE, reason: not valid java name */
        public static void m767drawHighlightLepunE(Canvas canvas, long j, OffsetMapping offsetMapping, TextLayoutResult textLayoutResult, Paint paint) {
            int iOriginalToTransformed = offsetMapping.originalToTransformed(TextRange.m4218getMinimpl(j));
            int iOriginalToTransformed2 = offsetMapping.originalToTransformed(TextRange.m4217getMaximpl(j));
            if (iOriginalToTransformed != iOriginalToTransformed2) {
                canvas.drawPath(textLayoutResult.getPathForRange(iOriginalToTransformed, iOriginalToTransformed2), paint);
            }
        }

        /* renamed from: applyCompositionDecoration-72CqOWE, reason: not valid java name */
        public final TransformedText m768applyCompositionDecoration72CqOWE(long j, TransformedText transformedText) {
            OffsetMapping offsetMapping = transformedText.getOffsetMapping();
            TextRange.Companion companion = TextRange.Companion;
            int iOriginalToTransformed = offsetMapping.originalToTransformed((int) (j >> 32));
            int iOriginalToTransformed2 = transformedText.getOffsetMapping().originalToTransformed((int) (j & 4294967295L));
            int iMin = Math.min(iOriginalToTransformed, iOriginalToTransformed2);
            int iMax = Math.max(iOriginalToTransformed, iOriginalToTransformed2);
            AnnotatedString.Builder builder = new AnnotatedString.Builder(transformedText.getText());
            builder.addStyle(new SpanStyle(0L, 0L, null, null, null, null, null, 0L, null, null, null, 0L, TextDecoration.Companion.getUnderline(), null, 61439), iMin, iMax);
            return new TransformedText(builder.toAnnotatedString(), transformedText.getOffsetMapping());
        }

        /* renamed from: draw-Q1vqE60$foundation, reason: not valid java name */
        public final void m769drawQ1vqE60$foundation(Canvas canvas, TextFieldValue textFieldValue, long j, long j2, OffsetMapping offsetMapping, TextLayoutResult textLayoutResult, Paint paint, long j3) {
            TextLayoutResult textLayoutResult2;
            if (!TextRange.m4215getCollapsedimpl(j)) {
                paint.mo2912setColor8_81llA(j3);
                textLayoutResult2 = textLayoutResult;
                m767drawHighlightLepunE(canvas, j, offsetMapping, textLayoutResult2, paint);
            } else if (!TextRange.m4215getCollapsedimpl(j2)) {
                Color colorM2994boximpl = Color.m2994boximpl(textLayoutResult.getLayoutInput().getStyle().m4235getColor0d7_KjU());
                if (colorM2994boximpl.value == 16) {
                    colorM2994boximpl = null;
                }
                long jM3018getBlack0d7_KjU = colorM2994boximpl != null ? colorM2994boximpl.value : Color.Companion.m3018getBlack0d7_KjU();
                paint.mo2912setColor8_81llA(ColorKt.Color(Color.m3002getRedimpl(jM3018getBlack0d7_KjU), Color.m3001getGreenimpl(jM3018getBlack0d7_KjU), Color.m2999getBlueimpl(jM3018getBlack0d7_KjU), Color.m2998getAlphaimpl(jM3018getBlack0d7_KjU) * 0.2f, Color.m3000getColorSpaceimpl(jM3018getBlack0d7_KjU)));
                textLayoutResult2 = textLayoutResult;
                m767drawHighlightLepunE(canvas, j2, offsetMapping, textLayoutResult2, paint);
            } else if (TextRange.m4215getCollapsedimpl(textFieldValue.m4363getSelectiond9O1mEE())) {
                textLayoutResult2 = textLayoutResult;
            } else {
                paint.mo2912setColor8_81llA(j3);
                textLayoutResult2 = textLayoutResult;
                m767drawHighlightLepunE(canvas, textFieldValue.m4363getSelectiond9O1mEE(), offsetMapping, textLayoutResult2, paint);
            }
            TextPainter.INSTANCE.paint(canvas, textLayoutResult2);
        }

        /* renamed from: layout-_EkL_-Y$foundation, reason: not valid java name */
        public final Triple<Integer, Integer, TextLayoutResult> m770layout_EkL_Y$foundation(TextDelegate textDelegate, long j, LayoutDirection layoutDirection, TextLayoutResult textLayoutResult) {
            TextLayoutResult textLayoutResultM759layoutNN6EwU = textDelegate.m759layoutNN6EwU(j, layoutDirection, textLayoutResult);
            return new Triple<>(Integer.valueOf((int) (textLayoutResultM759layoutNN6EwU.m4205getSizeYbymL2g() >> 32)), Integer.valueOf((int) (textLayoutResultM759layoutNN6EwU.m4205getSizeYbymL2g() & 4294967295L)), textLayoutResultM759layoutNN6EwU);
        }

        public final void notifyFocusedRect$foundation(TextFieldValue textFieldValue, TextDelegate textDelegate, TextLayoutResult textLayoutResult, LayoutCoordinates layoutCoordinates, TextInputSession textInputSession, boolean z, OffsetMapping offsetMapping) {
            if (z) {
                int iOriginalToTransformed = offsetMapping.originalToTransformed(TextRange.m4217getMaximpl(textFieldValue.m4363getSelectiond9O1mEE()));
                TextFieldDelegate$Companion$$ExternalSyntheticLambda0 textFieldDelegate$Companion$$ExternalSyntheticLambda0 = new TextFieldDelegate$Companion$$ExternalSyntheticLambda0();
                textFieldDelegate$Companion$$ExternalSyntheticLambda0.f$0 = textDelegate;
                VarHandle.storeStoreFence();
                textInputSession.notifyFocusedRect(TextFieldDelegateKt.focusedRectInRoot(textLayoutResult, layoutCoordinates, iOriginalToTransformed, textFieldDelegate$Companion$$ExternalSyntheticLambda0));
            }
        }

        public final void onBlur$foundation(TextInputSession textInputSession, EditProcessor editProcessor, Function1 function1) {
            function1.invoke(TextFieldValue.m4358copy3r_uNRQ$default(editProcessor.toTextFieldValue(), null, 0L, 3));
            textInputSession.dispose();
        }

        public final void onEditCommand$foundation(List<? extends EditCommand> list, EditProcessor editProcessor, Function1 function1, TextInputSession textInputSession) {
            TextFieldValue textFieldValueApply = editProcessor.apply(list);
            if (textInputSession != null) {
                textInputSession.updateState(null, textFieldValueApply);
            }
            function1.invoke(textFieldValueApply);
        }

        public final TextInputSession onFocus$foundation(TextInputService textInputService, TextFieldValue textFieldValue, EditProcessor editProcessor, ImeOptions imeOptions, Function1 function1, Function1 function12) {
            return restartInput$foundation(textInputService, textFieldValue, editProcessor, imeOptions, function1, function12);
        }

        /* JADX WARN: Type inference failed for: r2v1, types: [T, androidx.compose.ui.text.input.TextInputSession] */
        public final TextInputSession restartInput$foundation(TextInputService textInputService, TextFieldValue textFieldValue, EditProcessor editProcessor, ImeOptions imeOptions, Function1 function1, Function1 function12) {
            Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
            TextFieldDelegate$Companion$$ExternalSyntheticLambda1 textFieldDelegate$Companion$$ExternalSyntheticLambda1 = new TextFieldDelegate$Companion$$ExternalSyntheticLambda1();
            textFieldDelegate$Companion$$ExternalSyntheticLambda1.f$0 = editProcessor;
            textFieldDelegate$Companion$$ExternalSyntheticLambda1.f$1 = function1;
            textFieldDelegate$Companion$$ExternalSyntheticLambda1.f$2 = ref$ObjectRef;
            VarHandle.storeStoreFence();
            ?? StartInput = textInputService.startInput(textFieldValue, imeOptions, textFieldDelegate$Companion$$ExternalSyntheticLambda1, function12);
            ref$ObjectRef.element = StartInput;
            return StartInput;
        }

        /* renamed from: setCursorOffset-ULxng0E$foundation, reason: not valid java name */
        public final void m771setCursorOffsetULxng0E$foundation(long j, TextLayoutResultProxy textLayoutResultProxy, EditProcessor editProcessor, OffsetMapping offsetMapping, Function1 function1) {
            int iTransformedToOriginal = offsetMapping.transformedToOriginal(textLayoutResultProxy.m783getOffsetForPosition3MmeM6k(j, true));
            function1.invoke(TextFieldValue.m4358copy3r_uNRQ$default(editProcessor.toTextFieldValue(), null, TextRangeKt.TextRange(iTransformedToOriginal, iTransformedToOriginal), 5));
        }

        public final void updateTextLayoutResult$foundation(TextInputSession textInputSession, TextFieldValue textFieldValue, OffsetMapping offsetMapping, TextLayoutResultProxy textLayoutResultProxy) {
            LayoutCoordinates decorationBoxCoordinates;
            LayoutCoordinates innerTextFieldCoordinates = textLayoutResultProxy.getInnerTextFieldCoordinates();
            if (innerTextFieldCoordinates == null || !innerTextFieldCoordinates.isAttached$1() || (decorationBoxCoordinates = textLayoutResultProxy.getDecorationBoxCoordinates()) == null) {
                return;
            }
            TextLayoutResult value = textLayoutResultProxy.getValue();
            TextFieldDelegate$Companion$updateTextLayoutResult$1$1$1 textFieldDelegate$Companion$updateTextLayoutResult$1$1$1 = new TextFieldDelegate$Companion$updateTextLayoutResult$1$1$1();
            textFieldDelegate$Companion$updateTextLayoutResult$1$1$1.$innerTextFieldCoordinates = innerTextFieldCoordinates;
            VarHandle.storeStoreFence();
            textInputSession.updateTextLayoutResult(textFieldValue, offsetMapping, value, textFieldDelegate$Companion$updateTextLayoutResult$1$1$1, SelectionManagerKt.visibleBounds(innerTextFieldCoordinates), innerTextFieldCoordinates.localBoundingBoxOf(decorationBoxCoordinates, false));
        }
    }
}
