package androidx.compose.foundation.text.input.internal;

import android.os.CancellationSignal;
import android.view.inputmethod.DeleteGesture;
import android.view.inputmethod.DeleteRangeGesture;
import android.view.inputmethod.HandwritingGesture;
import android.view.inputmethod.InsertGesture;
import android.view.inputmethod.JoinOrSplitGesture;
import android.view.inputmethod.PreviewableHandwritingGesture;
import android.view.inputmethod.RemoveSpaceGesture;
import android.view.inputmethod.SelectGesture;
import android.view.inputmethod.SelectRangeGesture;
import androidx.compose.foundation.text.LegacyTextFieldState;
import androidx.compose.foundation.text.TextLayoutResultProxy;
import androidx.compose.foundation.text.input.InputTransformation;
import androidx.compose.foundation.text.input.TextFieldBuffer;
import androidx.compose.foundation.text.input.TextFieldState;
import androidx.compose.foundation.text.input.TextHighlightType;
import androidx.compose.foundation.text.input.internal.undo.TextFieldEditUndoBehavior;
import androidx.compose.foundation.text.selection.TextFieldSelectionManager;
import androidx.compose.ui.graphics.RectHelper_androidKt;
import androidx.compose.ui.platform.ViewConfiguration;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.MultiParagraph;
import androidx.compose.ui.text.TextGranularity;
import androidx.compose.ui.text.TextInclusionStrategy;
import androidx.compose.ui.text.TextLayoutInput;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.TextRangeKt;
import androidx.compose.ui.text.input.CommitTextCommand;
import androidx.compose.ui.text.input.DeleteSurroundingTextCommand;
import androidx.compose.ui.text.input.EditCommand;
import androidx.compose.ui.text.input.SetSelectionCommand;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.text.Regex;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class HandwritingGestureApi34 {
    public static final HandwritingGestureApi34 INSTANCE = new HandwritingGestureApi34();

    public static int fallback(TransformedTextFieldState transformedTextFieldState, HandwritingGesture handwritingGesture) {
        TextFieldState textFieldState = transformedTextFieldState.textFieldState;
        InputTransformation inputTransformation = transformedTextFieldState.inputTransformation;
        TextFieldEditUndoBehavior textFieldEditUndoBehavior = TextFieldEditUndoBehavior.MergeIfPossible;
        textFieldState.getMainBuffer$foundation().getChangeTracker$foundation().clearChanges();
        TextFieldBuffer mainBuffer$foundation = textFieldState.getMainBuffer$foundation();
        mainBuffer$foundation.clearHighlight$foundation();
        transformedTextFieldState.updateWedgeAffinity(mainBuffer$foundation);
        TextFieldState.access$commitEditAsUser(textFieldState, inputTransformation, true, textFieldEditUndoBehavior);
        textFieldState.setUserCommit(true);
        String fallbackText = handwritingGesture.getFallbackText();
        if (fallbackText == null) {
            return 3;
        }
        TransformedTextFieldState.replaceSelectedText$default(transformedTextFieldState, fallbackText, false, 12);
        return 5;
    }

    public static int fallbackOnLegacyTextField(HandwritingGesture handwritingGesture, Function1 function1) {
        String fallbackText = handwritingGesture.getFallbackText();
        if (fallbackText == null) {
            return 3;
        }
        function1.invoke(new CommitTextCommand(fallbackText, 1));
        return 5;
    }

    /* renamed from: highlightRange-XJREzCE, reason: not valid java name */
    public static void m834highlightRangeXJREzCE(TransformedTextFieldState transformedTextFieldState, long j, int i) {
        if (!TextRange.m4215getCollapsedimpl(j)) {
            transformedTextFieldState.m883highlightCharsIn7RAjNK8(i, j);
            return;
        }
        TextFieldState textFieldState = transformedTextFieldState.textFieldState;
        InputTransformation inputTransformation = transformedTextFieldState.inputTransformation;
        TextFieldEditUndoBehavior textFieldEditUndoBehavior = TextFieldEditUndoBehavior.MergeIfPossible;
        textFieldState.getMainBuffer$foundation().getChangeTracker$foundation().clearChanges();
        TextFieldBuffer mainBuffer$foundation = textFieldState.getMainBuffer$foundation();
        mainBuffer$foundation.clearHighlight$foundation();
        transformedTextFieldState.updateWedgeAffinity(mainBuffer$foundation);
        TextFieldState.access$commitEditAsUser(textFieldState, inputTransformation, true, textFieldEditUndoBehavior);
        textFieldState.setUserCommit(true);
    }

    /* renamed from: performDeletionOnLegacyTextField-vJH6DeI, reason: not valid java name */
    public static void m835performDeletionOnLegacyTextFieldvJH6DeI(long j, AnnotatedString annotatedString, boolean z, Function1 function1) {
        if (z) {
            j = HandwritingGesture_androidKt.m837access$adjustHandwritingDeleteGestureRange72CqOWE(annotatedString, j);
        }
        int i = (int) (4294967295L & j);
        EditCommand[] editCommandArr = {new SetSelectionCommand(i, i), new DeleteSurroundingTextCommand(TextRange.m4216getLengthimpl(j), 0)};
        HandwritingGesture_androidKt$compoundEditCommand$1 handwritingGesture_androidKt$compoundEditCommand$1 = new HandwritingGesture_androidKt$compoundEditCommand$1();
        handwritingGesture_androidKt$compoundEditCommand$1.$editCommands = editCommandArr;
        VarHandle.storeStoreFence();
        function1.invoke(handwritingGesture_androidKt$compoundEditCommand$1);
    }

    /* renamed from: toTextGranularity-NUwxegE, reason: not valid java name */
    public static int m836toTextGranularityNUwxegE(int i) {
        return i != 1 ? i != 2 ? TextGranularity.Companion.m4198getCharacterDRrd7Zo() : TextGranularity.Companion.m4198getCharacterDRrd7Zo() : TextGranularity.Companion.m4199getWordDRrd7Zo();
    }

    public final int performHandwritingGesture$foundation(LegacyTextFieldState legacyTextFieldState, HandwritingGesture handwritingGesture, TextFieldSelectionManager textFieldSelectionManager, ViewConfiguration viewConfiguration, Function1 function1) {
        int i;
        TextLayoutResultProxy layoutResult;
        TextLayoutResult value;
        TextLayoutResult value2;
        MultiParagraph multiParagraph;
        TextLayoutResultProxy layoutResult2;
        TextLayoutResult value3;
        TextLayoutResult value4;
        MultiParagraph multiParagraph2;
        TextLayoutResult value5;
        TextLayoutInput layoutInput;
        AnnotatedString untransformedText = legacyTextFieldState.getUntransformedText();
        if (untransformedText == null) {
            return 3;
        }
        TextLayoutResultProxy layoutResult3 = legacyTextFieldState.getLayoutResult();
        if (!untransformedText.equals((layoutResult3 == null || (value5 = layoutResult3.getValue()) == null || (layoutInput = value5.getLayoutInput()) == null) ? null : layoutInput.getText())) {
            return 3;
        }
        if (handwritingGesture instanceof SelectGesture) {
            SelectGesture selectGesture = (SelectGesture) handwritingGesture;
            long jM843getRangeForScreenRectOH9lIzo = HandwritingGesture_androidKt.m843getRangeForScreenRectOH9lIzo(legacyTextFieldState, RectHelper_androidKt.toComposeRect(selectGesture.getSelectionArea()), m836toTextGranularityNUwxegE(selectGesture.getGranularity()), TextInclusionStrategy.Companion.getContainsCenter());
            if (TextRange.m4215getCollapsedimpl(jM843getRangeForScreenRectOH9lIzo)) {
                INSTANCE.getClass();
                return fallbackOnLegacyTextField(selectGesture, function1);
            }
            function1.invoke(new SetSelectionCommand((int) (jM843getRangeForScreenRectOH9lIzo >> 32), (int) (jM843getRangeForScreenRectOH9lIzo & 4294967295L)));
            if (textFieldSelectionManager != null) {
                textFieldSelectionManager.enterSelectionMode$foundation(true);
                return 1;
            }
        } else {
            if (handwritingGesture instanceof DeleteGesture) {
                DeleteGesture deleteGesture = (DeleteGesture) handwritingGesture;
                int iM836toTextGranularityNUwxegE = m836toTextGranularityNUwxegE(deleteGesture.getGranularity());
                long jM843getRangeForScreenRectOH9lIzo2 = HandwritingGesture_androidKt.m843getRangeForScreenRectOH9lIzo(legacyTextFieldState, RectHelper_androidKt.toComposeRect(deleteGesture.getDeletionArea()), iM836toTextGranularityNUwxegE, TextInclusionStrategy.Companion.getContainsCenter());
                if (TextRange.m4215getCollapsedimpl(jM843getRangeForScreenRectOH9lIzo2)) {
                    INSTANCE.getClass();
                    return fallbackOnLegacyTextField(deleteGesture, function1);
                }
                m835performDeletionOnLegacyTextFieldvJH6DeI(jM843getRangeForScreenRectOH9lIzo2, untransformedText, iM836toTextGranularityNUwxegE == TextGranularity.Companion.m4199getWordDRrd7Zo(), function1);
                return 1;
            }
            if (!(handwritingGesture instanceof SelectRangeGesture)) {
                if (handwritingGesture instanceof DeleteRangeGesture) {
                    DeleteRangeGesture deleteRangeGesture = (DeleteRangeGesture) handwritingGesture;
                    int iM836toTextGranularityNUwxegE2 = m836toTextGranularityNUwxegE(deleteRangeGesture.getGranularity());
                    long jM839access$getRangeForScreenRectsO048IG0 = HandwritingGesture_androidKt.m839access$getRangeForScreenRectsO048IG0(legacyTextFieldState, RectHelper_androidKt.toComposeRect(deleteRangeGesture.getDeletionStartArea()), RectHelper_androidKt.toComposeRect(deleteRangeGesture.getDeletionEndArea()), iM836toTextGranularityNUwxegE2, TextInclusionStrategy.Companion.getContainsCenter());
                    if (TextRange.m4215getCollapsedimpl(jM839access$getRangeForScreenRectsO048IG0)) {
                        INSTANCE.getClass();
                        return fallbackOnLegacyTextField(deleteRangeGesture, function1);
                    }
                    m835performDeletionOnLegacyTextFieldvJH6DeI(jM839access$getRangeForScreenRectsO048IG0, untransformedText, iM836toTextGranularityNUwxegE2 == TextGranularity.Companion.m4199getWordDRrd7Zo(), function1);
                    return 1;
                }
                if (handwritingGesture instanceof JoinOrSplitGesture) {
                    JoinOrSplitGesture joinOrSplitGesture = (JoinOrSplitGesture) handwritingGesture;
                    if (viewConfiguration == null) {
                        return fallbackOnLegacyTextField(joinOrSplitGesture, function1);
                    }
                    long jAccess$toOffset = HandwritingGesture_androidKt.access$toOffset(joinOrSplitGesture.getJoinOrSplitPoint());
                    TextLayoutResultProxy layoutResult4 = legacyTextFieldState.getLayoutResult();
                    int iM842getOffsetForHandwritingGestureubNVwUQ = (layoutResult4 == null || (value4 = layoutResult4.getValue()) == null || (multiParagraph2 = value4.getMultiParagraph()) == null) ? -1 : HandwritingGesture_androidKt.m842getOffsetForHandwritingGestureubNVwUQ(multiParagraph2, jAccess$toOffset, legacyTextFieldState.getLayoutCoordinates(), viewConfiguration);
                    if (iM842getOffsetForHandwritingGestureubNVwUQ == -1 || !((layoutResult2 = legacyTextFieldState.getLayoutResult()) == null || (value3 = layoutResult2.getValue()) == null || !HandwritingGesture_androidKt.access$isBiDiBoundary(value3, iM842getOffsetForHandwritingGestureubNVwUQ))) {
                        return fallbackOnLegacyTextField(joinOrSplitGesture, function1);
                    }
                    long jAccess$rangeOfWhitespaces = HandwritingGesture_androidKt.access$rangeOfWhitespaces(iM842getOffsetForHandwritingGestureubNVwUQ, untransformedText);
                    if (!TextRange.m4215getCollapsedimpl(jAccess$rangeOfWhitespaces)) {
                        m835performDeletionOnLegacyTextFieldvJH6DeI(jAccess$rangeOfWhitespaces, untransformedText, false, function1);
                        return 1;
                    }
                    int i2 = (int) (jAccess$rangeOfWhitespaces >> 32);
                    EditCommand[] editCommandArr = {new SetSelectionCommand(i2, i2), new CommitTextCommand(" ", 1)};
                    HandwritingGesture_androidKt$compoundEditCommand$1 handwritingGesture_androidKt$compoundEditCommand$1 = new HandwritingGesture_androidKt$compoundEditCommand$1();
                    handwritingGesture_androidKt$compoundEditCommand$1.$editCommands = editCommandArr;
                    VarHandle.storeStoreFence();
                    function1.invoke(handwritingGesture_androidKt$compoundEditCommand$1);
                    return 1;
                }
                if (handwritingGesture instanceof InsertGesture) {
                    InsertGesture insertGesture = (InsertGesture) handwritingGesture;
                    if (viewConfiguration == null) {
                        return fallbackOnLegacyTextField(insertGesture, function1);
                    }
                    long jAccess$toOffset2 = HandwritingGesture_androidKt.access$toOffset(insertGesture.getInsertionPoint());
                    TextLayoutResultProxy layoutResult5 = legacyTextFieldState.getLayoutResult();
                    int iM842getOffsetForHandwritingGestureubNVwUQ2 = (layoutResult5 == null || (value2 = layoutResult5.getValue()) == null || (multiParagraph = value2.getMultiParagraph()) == null) ? -1 : HandwritingGesture_androidKt.m842getOffsetForHandwritingGestureubNVwUQ(multiParagraph, jAccess$toOffset2, legacyTextFieldState.getLayoutCoordinates(), viewConfiguration);
                    if (iM842getOffsetForHandwritingGestureubNVwUQ2 == -1 || !((layoutResult = legacyTextFieldState.getLayoutResult()) == null || (value = layoutResult.getValue()) == null || !HandwritingGesture_androidKt.access$isBiDiBoundary(value, iM842getOffsetForHandwritingGestureubNVwUQ2))) {
                        return fallbackOnLegacyTextField(insertGesture, function1);
                    }
                    EditCommand[] editCommandArr2 = {new SetSelectionCommand(iM842getOffsetForHandwritingGestureubNVwUQ2, iM842getOffsetForHandwritingGestureubNVwUQ2), new CommitTextCommand(insertGesture.getTextToInsert(), 1)};
                    HandwritingGesture_androidKt$compoundEditCommand$1 handwritingGesture_androidKt$compoundEditCommand$12 = new HandwritingGesture_androidKt$compoundEditCommand$1();
                    handwritingGesture_androidKt$compoundEditCommand$12.$editCommands = editCommandArr2;
                    VarHandle.storeStoreFence();
                    function1.invoke(handwritingGesture_androidKt$compoundEditCommand$12);
                    return 1;
                }
                if (!(handwritingGesture instanceof RemoveSpaceGesture)) {
                    return 2;
                }
                RemoveSpaceGesture removeSpaceGesture = (RemoveSpaceGesture) handwritingGesture;
                TextLayoutResultProxy layoutResult6 = legacyTextFieldState.getLayoutResult();
                long jM838access$getRangeForRemoveSpaceGesture5iVPX68 = HandwritingGesture_androidKt.m838access$getRangeForRemoveSpaceGesture5iVPX68(layoutResult6 != null ? layoutResult6.getValue() : null, HandwritingGesture_androidKt.access$toOffset(removeSpaceGesture.getStartPoint()), HandwritingGesture_androidKt.access$toOffset(removeSpaceGesture.getEndPoint()), legacyTextFieldState.getLayoutCoordinates(), viewConfiguration);
                if (TextRange.m4215getCollapsedimpl(jM838access$getRangeForRemoveSpaceGesture5iVPX68)) {
                    INSTANCE.getClass();
                    return fallbackOnLegacyTextField(removeSpaceGesture, function1);
                }
                Ref$IntRef ref$IntRef = new Ref$IntRef();
                ref$IntRef.element = -1;
                Ref$IntRef ref$IntRef2 = new Ref$IntRef();
                ref$IntRef2.element = -1;
                String strM4223substringFDrldGo = TextRangeKt.m4223substringFDrldGo(untransformedText, jM838access$getRangeForRemoveSpaceGesture5iVPX68);
                Regex regex = new Regex("\\s+");
                HandwritingGestureApi34$$ExternalSyntheticLambda0 handwritingGestureApi34$$ExternalSyntheticLambda0 = new HandwritingGestureApi34$$ExternalSyntheticLambda0(1);
                handwritingGestureApi34$$ExternalSyntheticLambda0.f$0 = ref$IntRef;
                handwritingGestureApi34$$ExternalSyntheticLambda0.f$1 = ref$IntRef2;
                VarHandle.storeStoreFence();
                String strReplace = regex.replace(strM4223substringFDrldGo, handwritingGestureApi34$$ExternalSyntheticLambda0);
                int i3 = ref$IntRef.element;
                if (i3 == -1 || (i = ref$IntRef2.element) == -1) {
                    return fallbackOnLegacyTextField(removeSpaceGesture, function1);
                }
                int i4 = (int) (jM838access$getRangeForRemoveSpaceGesture5iVPX68 >> 32);
                EditCommand[] editCommandArr3 = {new SetSelectionCommand(i4 + i3, i4 + i), new CommitTextCommand(strReplace.substring(i3, strReplace.length() - (TextRange.m4216getLengthimpl(jM838access$getRangeForRemoveSpaceGesture5iVPX68) - ref$IntRef2.element)), 1)};
                HandwritingGesture_androidKt$compoundEditCommand$1 handwritingGesture_androidKt$compoundEditCommand$13 = new HandwritingGesture_androidKt$compoundEditCommand$1();
                handwritingGesture_androidKt$compoundEditCommand$13.$editCommands = editCommandArr3;
                VarHandle.storeStoreFence();
                function1.invoke(handwritingGesture_androidKt$compoundEditCommand$13);
                return 1;
            }
            SelectRangeGesture selectRangeGesture = (SelectRangeGesture) handwritingGesture;
            long jM839access$getRangeForScreenRectsO048IG02 = HandwritingGesture_androidKt.m839access$getRangeForScreenRectsO048IG0(legacyTextFieldState, RectHelper_androidKt.toComposeRect(selectRangeGesture.getSelectionStartArea()), RectHelper_androidKt.toComposeRect(selectRangeGesture.getSelectionEndArea()), m836toTextGranularityNUwxegE(selectRangeGesture.getGranularity()), TextInclusionStrategy.Companion.getContainsCenter());
            if (TextRange.m4215getCollapsedimpl(jM839access$getRangeForScreenRectsO048IG02)) {
                INSTANCE.getClass();
                return fallbackOnLegacyTextField(selectRangeGesture, function1);
            }
            function1.invoke(new SetSelectionCommand((int) (jM839access$getRangeForScreenRectsO048IG02 >> 32), (int) (jM839access$getRangeForScreenRectsO048IG02 & 4294967295L)));
            if (textFieldSelectionManager != null) {
                textFieldSelectionManager.enterSelectionMode$foundation(true);
            }
        }
        return 1;
    }

    public final boolean previewHandwritingGesture$foundation(LegacyTextFieldState legacyTextFieldState, PreviewableHandwritingGesture previewableHandwritingGesture, TextFieldSelectionManager textFieldSelectionManager, CancellationSignal cancellationSignal) {
        TextLayoutResult value;
        TextLayoutInput layoutInput;
        AnnotatedString untransformedText = legacyTextFieldState.getUntransformedText();
        if (untransformedText == null) {
            return false;
        }
        TextLayoutResultProxy layoutResult = legacyTextFieldState.getLayoutResult();
        if (!untransformedText.equals((layoutResult == null || (value = layoutResult.getValue()) == null || (layoutInput = value.getLayoutInput()) == null) ? null : layoutInput.getText())) {
            return false;
        }
        if (previewableHandwritingGesture instanceof SelectGesture) {
            SelectGesture selectGesture = (SelectGesture) previewableHandwritingGesture;
            if (textFieldSelectionManager != null) {
                textFieldSelectionManager.m1020setSelectionPreviewHighlight5zctL8$foundation(HandwritingGesture_androidKt.m843getRangeForScreenRectOH9lIzo(legacyTextFieldState, RectHelper_androidKt.toComposeRect(selectGesture.getSelectionArea()), m836toTextGranularityNUwxegE(selectGesture.getGranularity()), TextInclusionStrategy.Companion.getContainsCenter()));
            }
        } else if (previewableHandwritingGesture instanceof DeleteGesture) {
            DeleteGesture deleteGesture = (DeleteGesture) previewableHandwritingGesture;
            if (textFieldSelectionManager != null) {
                textFieldSelectionManager.m1018setDeletionPreviewHighlight5zctL8$foundation(HandwritingGesture_androidKt.m843getRangeForScreenRectOH9lIzo(legacyTextFieldState, RectHelper_androidKt.toComposeRect(deleteGesture.getDeletionArea()), m836toTextGranularityNUwxegE(deleteGesture.getGranularity()), TextInclusionStrategy.Companion.getContainsCenter()));
            }
        } else if (previewableHandwritingGesture instanceof SelectRangeGesture) {
            SelectRangeGesture selectRangeGesture = (SelectRangeGesture) previewableHandwritingGesture;
            if (textFieldSelectionManager != null) {
                textFieldSelectionManager.m1020setSelectionPreviewHighlight5zctL8$foundation(HandwritingGesture_androidKt.m839access$getRangeForScreenRectsO048IG0(legacyTextFieldState, RectHelper_androidKt.toComposeRect(selectRangeGesture.getSelectionStartArea()), RectHelper_androidKt.toComposeRect(selectRangeGesture.getSelectionEndArea()), m836toTextGranularityNUwxegE(selectRangeGesture.getGranularity()), TextInclusionStrategy.Companion.getContainsCenter()));
            }
        } else {
            if (!(previewableHandwritingGesture instanceof DeleteRangeGesture)) {
                return false;
            }
            DeleteRangeGesture deleteRangeGesture = (DeleteRangeGesture) previewableHandwritingGesture;
            if (textFieldSelectionManager != null) {
                textFieldSelectionManager.m1018setDeletionPreviewHighlight5zctL8$foundation(HandwritingGesture_androidKt.m839access$getRangeForScreenRectsO048IG0(legacyTextFieldState, RectHelper_androidKt.toComposeRect(deleteRangeGesture.getDeletionStartArea()), RectHelper_androidKt.toComposeRect(deleteRangeGesture.getDeletionEndArea()), m836toTextGranularityNUwxegE(deleteRangeGesture.getGranularity()), TextInclusionStrategy.Companion.getContainsCenter()));
            }
        }
        int i = 1;
        if (cancellationSignal != null) {
            HandwritingGestureApi34$$ExternalSyntheticLambda1 handwritingGestureApi34$$ExternalSyntheticLambda1 = new HandwritingGestureApi34$$ExternalSyntheticLambda1(i);
            handwritingGestureApi34$$ExternalSyntheticLambda1.f$0 = textFieldSelectionManager;
            VarHandle.storeStoreFence();
            cancellationSignal.setOnCancelListener(handwritingGestureApi34$$ExternalSyntheticLambda1);
        }
        return true;
    }

    public final boolean previewHandwritingGesture$foundation(TransformedTextFieldState transformedTextFieldState, PreviewableHandwritingGesture previewableHandwritingGesture, TextLayoutState textLayoutState, CancellationSignal cancellationSignal) {
        int i = 0;
        if (previewableHandwritingGesture instanceof SelectGesture) {
            SelectGesture selectGesture = (SelectGesture) previewableHandwritingGesture;
            m834highlightRangeXJREzCE(transformedTextFieldState, HandwritingGesture_androidKt.m844getRangeForScreenRectOH9lIzo(textLayoutState, RectHelper_androidKt.toComposeRect(selectGesture.getSelectionArea()), m836toTextGranularityNUwxegE(selectGesture.getGranularity()), TextInclusionStrategy.Companion.getContainsCenter()), TextHighlightType.Companion.m819getHandwritingSelectPreviewsxJuwY());
        } else if (previewableHandwritingGesture instanceof DeleteGesture) {
            DeleteGesture deleteGesture = (DeleteGesture) previewableHandwritingGesture;
            m834highlightRangeXJREzCE(transformedTextFieldState, HandwritingGesture_androidKt.m844getRangeForScreenRectOH9lIzo(textLayoutState, RectHelper_androidKt.toComposeRect(deleteGesture.getDeletionArea()), m836toTextGranularityNUwxegE(deleteGesture.getGranularity()), TextInclusionStrategy.Companion.getContainsCenter()), TextHighlightType.Companion.m818getHandwritingDeletePreviewsxJuwY());
        } else if (previewableHandwritingGesture instanceof SelectRangeGesture) {
            SelectRangeGesture selectRangeGesture = (SelectRangeGesture) previewableHandwritingGesture;
            m834highlightRangeXJREzCE(transformedTextFieldState, HandwritingGesture_androidKt.m840access$getRangeForScreenRectsO048IG0(textLayoutState, RectHelper_androidKt.toComposeRect(selectRangeGesture.getSelectionStartArea()), RectHelper_androidKt.toComposeRect(selectRangeGesture.getSelectionEndArea()), m836toTextGranularityNUwxegE(selectRangeGesture.getGranularity()), TextInclusionStrategy.Companion.getContainsCenter()), TextHighlightType.Companion.m819getHandwritingSelectPreviewsxJuwY());
        } else {
            if (!(previewableHandwritingGesture instanceof DeleteRangeGesture)) {
                return false;
            }
            DeleteRangeGesture deleteRangeGesture = (DeleteRangeGesture) previewableHandwritingGesture;
            m834highlightRangeXJREzCE(transformedTextFieldState, HandwritingGesture_androidKt.m840access$getRangeForScreenRectsO048IG0(textLayoutState, RectHelper_androidKt.toComposeRect(deleteRangeGesture.getDeletionStartArea()), RectHelper_androidKt.toComposeRect(deleteRangeGesture.getDeletionEndArea()), m836toTextGranularityNUwxegE(deleteRangeGesture.getGranularity()), TextInclusionStrategy.Companion.getContainsCenter()), TextHighlightType.Companion.m818getHandwritingDeletePreviewsxJuwY());
        }
        if (cancellationSignal == null) {
            return true;
        }
        HandwritingGestureApi34$$ExternalSyntheticLambda1 handwritingGestureApi34$$ExternalSyntheticLambda1 = new HandwritingGestureApi34$$ExternalSyntheticLambda1(i);
        handwritingGestureApi34$$ExternalSyntheticLambda1.f$0 = transformedTextFieldState;
        VarHandle.storeStoreFence();
        cancellationSignal.setOnCancelListener(handwritingGestureApi34$$ExternalSyntheticLambda1);
        return true;
    }

    public final int performHandwritingGesture$foundation(TransformedTextFieldState transformedTextFieldState, HandwritingGesture handwritingGesture, TextLayoutState textLayoutState, Function0 function0, ViewConfiguration viewConfiguration) {
        int i;
        MultiParagraph multiParagraph;
        TextLayoutResult layoutResult;
        MultiParagraph multiParagraph2;
        if (handwritingGesture instanceof SelectGesture) {
            SelectGesture selectGesture = (SelectGesture) handwritingGesture;
            long jM844getRangeForScreenRectOH9lIzo = HandwritingGesture_androidKt.m844getRangeForScreenRectOH9lIzo(textLayoutState, RectHelper_androidKt.toComposeRect(selectGesture.getSelectionArea()), m836toTextGranularityNUwxegE(selectGesture.getGranularity()), TextInclusionStrategy.Companion.getContainsCenter());
            if (TextRange.m4215getCollapsedimpl(jM844getRangeForScreenRectOH9lIzo)) {
                INSTANCE.getClass();
                return fallback(transformedTextFieldState, selectGesture);
            }
            transformedTextFieldState.m888selectCharsIn5zctL8(jM844getRangeForScreenRectOH9lIzo);
            if (function0 != null) {
                function0.invoke();
                return 1;
            }
        } else {
            if (handwritingGesture instanceof DeleteGesture) {
                DeleteGesture deleteGesture = (DeleteGesture) handwritingGesture;
                int iM836toTextGranularityNUwxegE = m836toTextGranularityNUwxegE(deleteGesture.getGranularity());
                long jM844getRangeForScreenRectOH9lIzo2 = HandwritingGesture_androidKt.m844getRangeForScreenRectOH9lIzo(textLayoutState, RectHelper_androidKt.toComposeRect(deleteGesture.getDeletionArea()), iM836toTextGranularityNUwxegE, TextInclusionStrategy.Companion.getContainsCenter());
                if (TextRange.m4215getCollapsedimpl(jM844getRangeForScreenRectOH9lIzo2)) {
                    INSTANCE.getClass();
                    return fallback(transformedTextFieldState, deleteGesture);
                }
                if (iM836toTextGranularityNUwxegE == TextGranularity.Companion.m4199getWordDRrd7Zo()) {
                    jM844getRangeForScreenRectOH9lIzo2 = HandwritingGesture_androidKt.m837access$adjustHandwritingDeleteGestureRange72CqOWE(transformedTextFieldState.getVisualText(), jM844getRangeForScreenRectOH9lIzo2);
                }
                transformedTextFieldState.m887replaceTextM8tDOmk("", jM844getRangeForScreenRectOH9lIzo2, TextFieldEditUndoBehavior.MergeIfPossible, (12 & 8) != 0);
                return 1;
            }
            if (handwritingGesture instanceof SelectRangeGesture) {
                SelectRangeGesture selectRangeGesture = (SelectRangeGesture) handwritingGesture;
                long jM840access$getRangeForScreenRectsO048IG0 = HandwritingGesture_androidKt.m840access$getRangeForScreenRectsO048IG0(textLayoutState, RectHelper_androidKt.toComposeRect(selectRangeGesture.getSelectionStartArea()), RectHelper_androidKt.toComposeRect(selectRangeGesture.getSelectionEndArea()), m836toTextGranularityNUwxegE(selectRangeGesture.getGranularity()), TextInclusionStrategy.Companion.getContainsCenter());
                if (TextRange.m4215getCollapsedimpl(jM840access$getRangeForScreenRectsO048IG0)) {
                    INSTANCE.getClass();
                    return fallback(transformedTextFieldState, selectRangeGesture);
                }
                transformedTextFieldState.m888selectCharsIn5zctL8(jM840access$getRangeForScreenRectsO048IG0);
                if (function0 != null) {
                    function0.invoke();
                }
            } else {
                if (handwritingGesture instanceof DeleteRangeGesture) {
                    DeleteRangeGesture deleteRangeGesture = (DeleteRangeGesture) handwritingGesture;
                    int iM836toTextGranularityNUwxegE2 = m836toTextGranularityNUwxegE(deleteRangeGesture.getGranularity());
                    long jM840access$getRangeForScreenRectsO048IG02 = HandwritingGesture_androidKt.m840access$getRangeForScreenRectsO048IG0(textLayoutState, RectHelper_androidKt.toComposeRect(deleteRangeGesture.getDeletionStartArea()), RectHelper_androidKt.toComposeRect(deleteRangeGesture.getDeletionEndArea()), iM836toTextGranularityNUwxegE2, TextInclusionStrategy.Companion.getContainsCenter());
                    if (TextRange.m4215getCollapsedimpl(jM840access$getRangeForScreenRectsO048IG02)) {
                        INSTANCE.getClass();
                        return fallback(transformedTextFieldState, deleteRangeGesture);
                    }
                    if (iM836toTextGranularityNUwxegE2 == TextGranularity.Companion.m4199getWordDRrd7Zo()) {
                        jM840access$getRangeForScreenRectsO048IG02 = HandwritingGesture_androidKt.m837access$adjustHandwritingDeleteGestureRange72CqOWE(transformedTextFieldState.getVisualText(), jM840access$getRangeForScreenRectsO048IG02);
                    }
                    transformedTextFieldState.m887replaceTextM8tDOmk("", jM840access$getRangeForScreenRectsO048IG02, TextFieldEditUndoBehavior.MergeIfPossible, (12 & 8) != 0);
                    return 1;
                }
                if (handwritingGesture instanceof JoinOrSplitGesture) {
                    JoinOrSplitGesture joinOrSplitGesture = (JoinOrSplitGesture) handwritingGesture;
                    if (transformedTextFieldState.getOutputText() != transformedTextFieldState.getUntransformedText()) {
                        return 3;
                    }
                    long jAccess$toOffset = HandwritingGesture_androidKt.access$toOffset(joinOrSplitGesture.getJoinOrSplitPoint());
                    TextLayoutResult layoutResult2 = textLayoutState.getLayoutResult();
                    int iM842getOffsetForHandwritingGestureubNVwUQ = (layoutResult2 == null || (multiParagraph2 = layoutResult2.getMultiParagraph()) == null) ? -1 : HandwritingGesture_androidKt.m842getOffsetForHandwritingGestureubNVwUQ(multiParagraph2, jAccess$toOffset, textLayoutState.getTextLayoutNodeCoordinates(), viewConfiguration);
                    if (iM842getOffsetForHandwritingGestureubNVwUQ != -1 && ((layoutResult = textLayoutState.getLayoutResult()) == null || !HandwritingGesture_androidKt.access$isBiDiBoundary(layoutResult, iM842getOffsetForHandwritingGestureubNVwUQ))) {
                        long jAccess$rangeOfWhitespaces = HandwritingGesture_androidKt.access$rangeOfWhitespaces(iM842getOffsetForHandwritingGestureubNVwUQ, transformedTextFieldState.getVisualText());
                        if (TextRange.m4215getCollapsedimpl(jAccess$rangeOfWhitespaces)) {
                            transformedTextFieldState.m887replaceTextM8tDOmk(" ", jAccess$rangeOfWhitespaces, TextFieldEditUndoBehavior.MergeIfPossible, (12 & 8) != 0);
                            return 1;
                        }
                        transformedTextFieldState.m887replaceTextM8tDOmk("", jAccess$rangeOfWhitespaces, TextFieldEditUndoBehavior.MergeIfPossible, (12 & 8) != 0);
                        return 1;
                    }
                    return fallback(transformedTextFieldState, joinOrSplitGesture);
                }
                if (handwritingGesture instanceof InsertGesture) {
                    InsertGesture insertGesture = (InsertGesture) handwritingGesture;
                    long jAccess$toOffset2 = HandwritingGesture_androidKt.access$toOffset(insertGesture.getInsertionPoint());
                    TextLayoutResult layoutResult3 = textLayoutState.getLayoutResult();
                    int iM842getOffsetForHandwritingGestureubNVwUQ2 = (layoutResult3 == null || (multiParagraph = layoutResult3.getMultiParagraph()) == null) ? -1 : HandwritingGesture_androidKt.m842getOffsetForHandwritingGestureubNVwUQ(multiParagraph, jAccess$toOffset2, textLayoutState.getTextLayoutNodeCoordinates(), viewConfiguration);
                    if (iM842getOffsetForHandwritingGestureubNVwUQ2 == -1) {
                        return fallback(transformedTextFieldState, insertGesture);
                    }
                    transformedTextFieldState.m887replaceTextM8tDOmk(insertGesture.getTextToInsert(), TextRangeKt.TextRange(iM842getOffsetForHandwritingGestureubNVwUQ2, iM842getOffsetForHandwritingGestureubNVwUQ2), TextFieldEditUndoBehavior.MergeIfPossible, (12 & 8) != 0);
                    return 1;
                }
                if (!(handwritingGesture instanceof RemoveSpaceGesture)) {
                    return 2;
                }
                RemoveSpaceGesture removeSpaceGesture = (RemoveSpaceGesture) handwritingGesture;
                long jM838access$getRangeForRemoveSpaceGesture5iVPX68 = HandwritingGesture_androidKt.m838access$getRangeForRemoveSpaceGesture5iVPX68(textLayoutState.getLayoutResult(), HandwritingGesture_androidKt.access$toOffset(removeSpaceGesture.getStartPoint()), HandwritingGesture_androidKt.access$toOffset(removeSpaceGesture.getEndPoint()), textLayoutState.getTextLayoutNodeCoordinates(), viewConfiguration);
                if (TextRange.m4215getCollapsedimpl(jM838access$getRangeForRemoveSpaceGesture5iVPX68)) {
                    INSTANCE.getClass();
                    return fallback(transformedTextFieldState, removeSpaceGesture);
                }
                Ref$IntRef ref$IntRef = new Ref$IntRef();
                ref$IntRef.element = -1;
                Ref$IntRef ref$IntRef2 = new Ref$IntRef();
                ref$IntRef2.element = -1;
                String strM4223substringFDrldGo = TextRangeKt.m4223substringFDrldGo(transformedTextFieldState.getVisualText(), jM838access$getRangeForRemoveSpaceGesture5iVPX68);
                Regex regex = new Regex("\\s+");
                HandwritingGestureApi34$$ExternalSyntheticLambda0 handwritingGestureApi34$$ExternalSyntheticLambda0 = new HandwritingGestureApi34$$ExternalSyntheticLambda0(0);
                handwritingGestureApi34$$ExternalSyntheticLambda0.f$0 = ref$IntRef;
                handwritingGestureApi34$$ExternalSyntheticLambda0.f$1 = ref$IntRef2;
                VarHandle.storeStoreFence();
                String strReplace = regex.replace(strM4223substringFDrldGo, handwritingGestureApi34$$ExternalSyntheticLambda0);
                int i2 = ref$IntRef.element;
                if (i2 != -1 && (i = ref$IntRef2.element) != -1) {
                    int i3 = (int) (jM838access$getRangeForRemoveSpaceGesture5iVPX68 >> 32);
                    transformedTextFieldState.m887replaceTextM8tDOmk(strReplace.substring(ref$IntRef.element, strReplace.length() - (TextRange.m4216getLengthimpl(jM838access$getRangeForRemoveSpaceGesture5iVPX68) - ref$IntRef2.element)), TextRangeKt.TextRange(i2 + i3, i3 + i), TextFieldEditUndoBehavior.MergeIfPossible, (12 & 8) != 0);
                    return 1;
                }
                return fallback(transformedTextFieldState, removeSpaceGesture);
            }
        }
        return 1;
    }
}
