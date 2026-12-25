package androidx.compose.foundation.text.selection;

import androidx.compose.foundation.internal.ClipboardUtils_androidKt;
import androidx.compose.foundation.text.Handle;
import androidx.compose.foundation.text.HandleState;
import androidx.compose.foundation.text.LegacyTextFieldState;
import androidx.compose.foundation.text.TextDelegate;
import androidx.compose.foundation.text.TextDragObserver;
import androidx.compose.foundation.text.TextFieldCursor_androidKt;
import androidx.compose.foundation.text.TextLayoutHelperKt;
import androidx.compose.foundation.text.TextLayoutResultProxy;
import androidx.compose.foundation.text.UndoManager;
import androidx.compose.foundation.text.ValidatingOffsetMappingKt;
import androidx.compose.foundation.text.contextmenu.modifier.TextContextMenuGesturesModifierKt;
import androidx.compose.foundation.text.contextmenu.modifier.TextContextMenuToolbarHandlerModifierKt;
import androidx.compose.foundation.text.contextmenu.modifier.TextContextMenuToolbarHandlerNode;
import androidx.compose.foundation.text.contextmenu.modifier.ToolbarRequester;
import androidx.compose.foundation.text.contextmenu.modifier.ToolbarRequesterImpl;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.focus.FocusRequester;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.hapticfeedback.HapticFeedback;
import androidx.compose.ui.hapticfeedback.HapticFeedbackType;
import androidx.compose.ui.hapticfeedback.PlatformHapticFeedback;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.platform.Clipboard;
import androidx.compose.ui.platform.TextToolbar;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.TextRangeKt;
import androidx.compose.ui.text.input.OffsetMapping;
import androidx.compose.ui.text.input.TextFieldValue;
import androidx.compose.ui.text.input.TextFieldValueKt;
import androidx.compose.ui.text.input.VisualTransformation;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import java.lang.invoke.VarHandle;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Job;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class TextFieldSelectionManager {
    private Clipboard clipboard;
    private CoroutineScope coroutineScope;
    private final MutableState currentDragPosition$delegate;
    public long dragBeginPosition;
    private TextRange dragBeginSelection;
    public long dragTotalDistance;
    private final MutableState draggingHandle$delegate;
    private final MutableState editable$delegate;
    private final MutableState enabled$delegate;
    private FocusRequester focusRequester;
    private HapticFeedback hapticFeedBack;
    private final MutableState hasAvailableTextToPaste$delegate;
    private TextRange latestSelection;
    private final MouseSelectionObserver mouseSelectionObserver;
    private TextFieldValue oldValue;
    private PlatformSelectionBehaviors platformSelectionBehaviors;
    public int previousRawDragOffset;
    private SelectionLayout previousSelectionLayout;
    private Function0 requestAutofillAction;
    private LegacyTextFieldState state;
    private TextToolbar textToolbar;
    public boolean textToolbarShownViaProvider;
    private ToolbarRequester toolbarRequester;
    private final TextDragObserver touchSelectionObserver;
    private final UndoManager undoManager;
    private OffsetMapping offsetMapping = ValidatingOffsetMappingKt.getValidatingEmptyOffsetMappingIdentity();
    private Function1 onValueChange = new TextFieldSelectionManager$$ExternalSyntheticLambda0();
    private final MutableState valueState = SnapshotStateKt.mutableStateOf(new TextFieldValue(7, (String) null, 0), SnapshotStateKt.structuralEqualityPolicy());
    private VisualTransformation visualTransformation = VisualTransformation.Companion.getNone();

    /* renamed from: $r8$lambda$7lOXLIT0xEHg8EhgB-TdYgmPfSw, reason: not valid java name */
    public static Rect m1007$r8$lambda$7lOXLIT0xEHg8EhgBTdYgmPfSw(TextFieldSelectionManager textFieldSelectionManager, LayoutCoordinates layoutCoordinates) {
        LayoutCoordinates layoutCoordinates2;
        Rect contentRect = textFieldSelectionManager.getContentRect();
        LegacyTextFieldState legacyTextFieldState = textFieldSelectionManager.state;
        if (legacyTextFieldState == null || (layoutCoordinates2 = legacyTextFieldState.getLayoutCoordinates()) == null) {
            return null;
        }
        return TextContextMenuToolbarHandlerModifierKt.translateRootToDestination(contentRect, layoutCoordinates2, layoutCoordinates);
    }

    public TextFieldSelectionManager(UndoManager undoManager) {
        this.undoManager = undoManager;
        Boolean bool = Boolean.TRUE;
        this.editable$delegate = SnapshotStateKt.mutableStateOf(bool, SnapshotStateKt.structuralEqualityPolicy());
        this.enabled$delegate = SnapshotStateKt.mutableStateOf(bool, SnapshotStateKt.structuralEqualityPolicy());
        Offset.Companion companion = Offset.Companion;
        this.dragBeginPosition = companion.m2843getZeroF1C5BW0();
        this.dragTotalDistance = companion.m2843getZeroF1C5BW0();
        this.draggingHandle$delegate = SnapshotStateKt.mutableStateOf(null, SnapshotStateKt.structuralEqualityPolicy());
        this.currentDragPosition$delegate = SnapshotStateKt.mutableStateOf(null, SnapshotStateKt.structuralEqualityPolicy());
        this.previousRawDragOffset = -1;
        this.oldValue = new TextFieldValue(7, (String) null, 0L);
        this.hasAvailableTextToPaste$delegate = SnapshotStateKt.mutableStateOf(Boolean.FALSE, SnapshotStateKt.structuralEqualityPolicy());
        this.toolbarRequester = new ToolbarRequesterImpl();
        TextFieldSelectionManager$touchSelectionObserver$1 textFieldSelectionManager$touchSelectionObserver$1 = new TextFieldSelectionManager$touchSelectionObserver$1();
        textFieldSelectionManager$touchSelectionObserver$1.this$0 = this;
        textFieldSelectionManager$touchSelectionObserver$1.isLongPressSelectionOnly = true;
        textFieldSelectionManager$touchSelectionObserver$1.selectionAdjustmentMode = SelectionAdjustment.Companion.getNone();
        VarHandle.storeStoreFence();
        this.touchSelectionObserver = textFieldSelectionManager$touchSelectionObserver$1;
        TextFieldSelectionManager$mouseSelectionObserver$1 textFieldSelectionManager$mouseSelectionObserver$1 = new TextFieldSelectionManager$mouseSelectionObserver$1();
        textFieldSelectionManager$mouseSelectionObserver$1.this$0 = this;
        textFieldSelectionManager$mouseSelectionObserver$1.isDoubleOrTripleClickSelectionOnly = true;
        VarHandle.storeStoreFence();
        this.mouseSelectionObserver = textFieldSelectionManager$mouseSelectionObserver$1;
    }

    /* renamed from: access$maybeSuggestSelection-OEnZFl4, reason: not valid java name */
    public static final void m1008access$maybeSuggestSelectionOEnZFl4(TextFieldSelectionManager textFieldSelectionManager, TextRange textRange) {
        AnnotatedString transformedText$foundation;
        String text;
        CoroutineScope coroutineScope;
        if (textRange == null) {
            return;
        }
        long j = textRange.packedValue;
        PlatformSelectionBehaviors platformSelectionBehaviors = textFieldSelectionManager.platformSelectionBehaviors;
        if (platformSelectionBehaviors == null || (transformedText$foundation = textFieldSelectionManager.getTransformedText$foundation()) == null || (text = transformedText$foundation.getText()) == null) {
            return;
        }
        OffsetMapping offsetMapping = textFieldSelectionManager.offsetMapping;
        long jTextRange = TextRangeKt.TextRange(offsetMapping.originalToTransformed((int) (j >> 32)), offsetMapping.originalToTransformed((int) (j & 4294967295L)));
        if (text.length() <= 0 || TextRange.m4215getCollapsedimpl(jTextRange) || (coroutineScope = textFieldSelectionManager.coroutineScope) == null) {
            return;
        }
        BuildersKt.launch$default(coroutineScope, null, null, new TextFieldSelectionManager$maybeSuggestSelection$1(platformSelectionBehaviors, text, jTextRange, textRange, textFieldSelectionManager, offsetMapping, null), 3);
    }

    /* renamed from: access$updateSelection-jSglsI8, reason: not valid java name */
    public static final long m1010access$updateSelectionjSglsI8(TextFieldSelectionManager textFieldSelectionManager, TextFieldValue textFieldValue, long j, boolean z, boolean z2, SelectionAdjustment selectionAdjustment, boolean z3, HapticFeedbackType hapticFeedbackType) {
        TextLayoutResultProxy layoutResult;
        HapticFeedback hapticFeedback;
        int i;
        LegacyTextFieldState legacyTextFieldState = textFieldSelectionManager.state;
        if (legacyTextFieldState == null || (layoutResult = legacyTextFieldState.getLayoutResult()) == null) {
            return TextRange.Companion.m4221getZerod9O1mEE();
        }
        OffsetMapping offsetMapping = textFieldSelectionManager.offsetMapping;
        long jM4363getSelectiond9O1mEE = textFieldValue.m4363getSelectiond9O1mEE();
        TextRange.Companion companion = TextRange.Companion;
        long jTextRange = TextRangeKt.TextRange(offsetMapping.originalToTransformed((int) (jM4363getSelectiond9O1mEE >> 32)), textFieldSelectionManager.offsetMapping.originalToTransformed((int) (textFieldValue.m4363getSelectiond9O1mEE() & 4294967295L)));
        boolean z4 = false;
        int iM783getOffsetForPosition3MmeM6k = layoutResult.m783getOffsetForPosition3MmeM6k(j, false);
        int i2 = (z2 || z) ? iM783getOffsetForPosition3MmeM6k : (int) (jTextRange >> 32);
        int i3 = (!z2 || z) ? iM783getOffsetForPosition3MmeM6k : (int) (jTextRange & 4294967295L);
        SelectionLayout selectionLayout = textFieldSelectionManager.previousSelectionLayout;
        SelectionLayout selectionLayoutM979getTextFieldSelectionLayoutRcvTLA = SelectionLayoutKt.m979getTextFieldSelectionLayoutRcvTLA(layoutResult.getValue(), i2, i3, (z || selectionLayout == null || (i = textFieldSelectionManager.previousRawDragOffset) == -1) ? -1 : i, jTextRange, z, z2);
        if (!selectionLayoutM979getTextFieldSelectionLayoutRcvTLA.shouldRecomputeSelection(selectionLayout)) {
            return textFieldValue.m4363getSelectiond9O1mEE();
        }
        textFieldSelectionManager.previousSelectionLayout = selectionLayoutM979getTextFieldSelectionLayoutRcvTLA;
        textFieldSelectionManager.previousRawDragOffset = iM783getOffsetForPosition3MmeM6k;
        Selection selectionAdjust = selectionAdjustment.adjust(selectionLayoutM979getTextFieldSelectionLayoutRcvTLA);
        long jTextRange2 = TextRangeKt.TextRange(textFieldSelectionManager.offsetMapping.transformedToOriginal(selectionAdjust.getStart().getOffset()), textFieldSelectionManager.offsetMapping.transformedToOriginal(selectionAdjust.getEnd().getOffset()));
        if (TextRange.m4214equalsimpl0(jTextRange2, textFieldValue.m4363getSelectiond9O1mEE())) {
            return textFieldValue.m4363getSelectiond9O1mEE();
        }
        boolean z5 = TextRange.m4219getReversedimpl(jTextRange2) != TextRange.m4219getReversedimpl(textFieldValue.m4363getSelectiond9O1mEE()) && TextRange.m4214equalsimpl0(TextRangeKt.TextRange((int) (4294967295L & jTextRange2), (int) (jTextRange2 >> 32)), textFieldValue.m4363getSelectiond9O1mEE());
        boolean z6 = TextRange.m4215getCollapsedimpl(jTextRange2) && TextRange.m4215getCollapsedimpl(textFieldValue.m4363getSelectiond9O1mEE());
        if (z3 && textFieldValue.getText().length() > 0 && !z5 && !z6 && hapticFeedbackType != null && (hapticFeedback = textFieldSelectionManager.hapticFeedBack) != null) {
            ((PlatformHapticFeedback) hapticFeedback).m3365performHapticFeedbackCdsT49E(hapticFeedbackType.value);
        }
        textFieldSelectionManager.onValueChange.invoke(m1011createTextFieldValueFDrldGo(textFieldValue.getAnnotatedString(), jTextRange2));
        textFieldSelectionManager.latestSelection = TextRange.m4211boximpl(jTextRange2);
        if (!z3) {
            textFieldSelectionManager.updateFloatingToolbar(!TextRange.m4215getCollapsedimpl(jTextRange2));
        }
        LegacyTextFieldState legacyTextFieldState2 = textFieldSelectionManager.state;
        if (legacyTextFieldState2 != null) {
            legacyTextFieldState2.setInTouchMode(z3);
        }
        LegacyTextFieldState legacyTextFieldState3 = textFieldSelectionManager.state;
        if (legacyTextFieldState3 != null) {
            legacyTextFieldState3.setShowSelectionHandleStart(!TextRange.m4215getCollapsedimpl(jTextRange2) && TextFieldSelectionManager_androidKt.isSelectionHandleInVisibleBound(textFieldSelectionManager, true));
        }
        LegacyTextFieldState legacyTextFieldState4 = textFieldSelectionManager.state;
        if (legacyTextFieldState4 != null) {
            legacyTextFieldState4.setShowSelectionHandleEnd(!TextRange.m4215getCollapsedimpl(jTextRange2) && TextFieldSelectionManager_androidKt.isSelectionHandleInVisibleBound(textFieldSelectionManager, false));
        }
        LegacyTextFieldState legacyTextFieldState5 = textFieldSelectionManager.state;
        if (legacyTextFieldState5 != null) {
            if (TextRange.m4215getCollapsedimpl(jTextRange2) && TextFieldSelectionManager_androidKt.isSelectionHandleInVisibleBound(textFieldSelectionManager, true)) {
                z4 = true;
            }
            legacyTextFieldState5.setShowCursorHandle(z4);
        }
        return jTextRange2;
    }

    /* renamed from: createTextFieldValue-FDrldGo, reason: not valid java name */
    public static TextFieldValue m1011createTextFieldValueFDrldGo(AnnotatedString annotatedString, long j) {
        return new TextFieldValue(annotatedString, j, (TextRange) null);
    }

    private final Rect getContentRect() {
        char c;
        long j;
        float fIntBitsToFloat;
        LayoutCoordinates layoutCoordinates;
        TextLayoutResult value;
        Rect cursorRect;
        LayoutCoordinates layoutCoordinates2;
        TextLayoutResult value2;
        Rect cursorRect2;
        LayoutCoordinates layoutCoordinates3;
        LayoutCoordinates layoutCoordinates4;
        LegacyTextFieldState legacyTextFieldState = this.state;
        if (legacyTextFieldState != null) {
            if (legacyTextFieldState.isLayoutResultStale) {
                legacyTextFieldState = null;
            }
            if (legacyTextFieldState != null) {
                OffsetMapping offsetMapping = this.offsetMapping;
                long jM4363getSelectiond9O1mEE = getValue$foundation().m4363getSelectiond9O1mEE();
                TextRange.Companion companion = TextRange.Companion;
                int iOriginalToTransformed = offsetMapping.originalToTransformed((int) (jM4363getSelectiond9O1mEE >> 32));
                int iOriginalToTransformed2 = this.offsetMapping.originalToTransformed((int) (getValue$foundation().m4363getSelectiond9O1mEE() & 4294967295L));
                LegacyTextFieldState legacyTextFieldState2 = this.state;
                long jM2843getZeroF1C5BW0 = (legacyTextFieldState2 == null || (layoutCoordinates4 = legacyTextFieldState2.getLayoutCoordinates()) == null) ? Offset.Companion.m2843getZeroF1C5BW0() : layoutCoordinates4.mo3831localToRootMKHz9U(m1016getHandlePositiontuRUvjQ$foundation(true));
                LegacyTextFieldState legacyTextFieldState3 = this.state;
                long jM2843getZeroF1C5BW02 = (legacyTextFieldState3 == null || (layoutCoordinates3 = legacyTextFieldState3.getLayoutCoordinates()) == null) ? Offset.Companion.m2843getZeroF1C5BW0() : layoutCoordinates3.mo3831localToRootMKHz9U(m1016getHandlePositiontuRUvjQ$foundation(false));
                LegacyTextFieldState legacyTextFieldState4 = this.state;
                float fIntBitsToFloat2 = 0.0f;
                if (legacyTextFieldState4 == null || (layoutCoordinates2 = legacyTextFieldState4.getLayoutCoordinates()) == null) {
                    c = ' ';
                    j = jM2843getZeroF1C5BW0;
                    fIntBitsToFloat = 0.0f;
                } else {
                    TextLayoutResultProxy layoutResult = legacyTextFieldState.getLayoutResult();
                    c = ' ';
                    j = jM2843getZeroF1C5BW0;
                    fIntBitsToFloat = Float.intBitsToFloat((int) (layoutCoordinates2.mo3831localToRootMKHz9U((Float.floatToRawIntBits((layoutResult == null || (value2 = layoutResult.getValue()) == null || (cursorRect2 = value2.getCursorRect(iOriginalToTransformed)) == null) ? 0.0f : cursorRect2.getTop()) & 4294967295L) | (Float.floatToRawIntBits(0.0f) << 32)) & 4294967295L));
                }
                LegacyTextFieldState legacyTextFieldState5 = this.state;
                if (legacyTextFieldState5 != null && (layoutCoordinates = legacyTextFieldState5.getLayoutCoordinates()) != null) {
                    TextLayoutResultProxy layoutResult2 = legacyTextFieldState.getLayoutResult();
                    fIntBitsToFloat2 = Float.intBitsToFloat((int) (layoutCoordinates.mo3831localToRootMKHz9U((Float.floatToRawIntBits(0.0f) << c) | (Float.floatToRawIntBits((layoutResult2 == null || (value = layoutResult2.getValue()) == null || (cursorRect = value.getCursorRect(iOriginalToTransformed2)) == null) ? 0.0f : cursorRect.getTop()) & 4294967295L)) & 4294967295L));
                }
                int i = (int) (j >> c);
                int i2 = (int) (jM2843getZeroF1C5BW02 >> c);
                return new Rect(Math.min(Float.intBitsToFloat(i), Float.intBitsToFloat(i2)), Math.min(fIntBitsToFloat, fIntBitsToFloat2), Math.max(Float.intBitsToFloat(i), Float.intBitsToFloat(i2)), (legacyTextFieldState.getTextDelegate().getDensity().getDensity() * Dp.m4514constructorimpl(25.0f)) + Math.max(Float.intBitsToFloat((int) (j & 4294967295L)), Float.intBitsToFloat((int) (jM2843getZeroF1C5BW02 & 4294967295L))));
            }
        }
        return Rect.Companion.getZero();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Pair<String, TextRange> getContextTextAndSelection() {
        String text;
        TextRange textRange;
        AnnotatedString transformedText$foundation = getTransformedText$foundation();
        if (transformedText$foundation == null || (text = transformedText$foundation.getText()) == null || (textRange = this.latestSelection) == null) {
            return null;
        }
        long j = textRange.packedValue;
        return new Pair<>(text, TextRange.m4211boximpl(TextRangeKt.TextRange(this.offsetMapping.originalToTransformed((int) (j >> 32)), this.offsetMapping.originalToTransformed((int) (j & 4294967295L)))));
    }

    private final boolean getHasAvailableTextToPaste() {
        return ((Boolean) this.hasAvailableTextToPaste$delegate.getValue()).booleanValue();
    }

    private final boolean getHasSelection() {
        return !TextRange.m4215getCollapsedimpl(getValue$foundation().m4363getSelectiond9O1mEE());
    }

    public static /* synthetic */ void getTextToolbarShown$foundation$annotations() {
    }

    public static /* synthetic */ void getToolbarRequester$foundation$annotations() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: setCurrentDragPosition-_kEHs6E, reason: not valid java name */
    public final void m1012setCurrentDragPosition_kEHs6E(Offset offset) {
        this.currentDragPosition$delegate.setValue(offset);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setDraggingHandle(Handle handle) {
        this.draggingHandle$delegate.setValue(handle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setHandleState(HandleState handleState) {
        LegacyTextFieldState legacyTextFieldState = this.state;
        if (legacyTextFieldState != null) {
            if (legacyTextFieldState.getHandleState() == handleState) {
                legacyTextFieldState = null;
            }
            if (legacyTextFieldState != null) {
                legacyTextFieldState.setHandleState(handleState);
            }
        }
    }

    private final void setHasAvailableTextToPaste(boolean z) {
        this.hasAvailableTextToPaste$delegate.setValue(Boolean.valueOf(z));
    }

    public final void autofill$foundation() {
        Function0 function0 = this.requestAutofillAction;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public final boolean canShowAutofillMenuItem$foundation() {
        return getEditable() && TextRange.m4215getCollapsedimpl(getValue$foundation().m4363getSelectiond9O1mEE());
    }

    public final boolean canShowCopyMenuItem$foundation() {
        Clipboard clipboard;
        return getHasSelection() && (clipboard = this.clipboard) != null && ClipboardUtils_androidKt.isWriteSupported(clipboard);
    }

    public final boolean canShowCutMenuItem$foundation() {
        Clipboard clipboard;
        return getHasSelection() && getEditable() && (clipboard = this.clipboard) != null && ClipboardUtils_androidKt.isWriteSupported(clipboard);
    }

    public final boolean canShowPasteMenuItem$foundation() {
        Clipboard clipboard;
        return getEditable() && getHasAvailableTextToPaste() && (clipboard = this.clipboard) != null && ClipboardUtils_androidKt.isReadSupported(clipboard);
    }

    public final boolean canShowSelectAllMenuItem$foundation() {
        return TextRange.m4216getLengthimpl(getValue$foundation().m4363getSelectiond9O1mEE()) != getValue$foundation().getText().length();
    }

    public final void clearPreviewHighlight$foundation() {
        LegacyTextFieldState legacyTextFieldState = this.state;
        if (legacyTextFieldState != null) {
            legacyTextFieldState.m746setDeletionPreviewHighlightRange5zctL8(TextRange.Companion.m4221getZerod9O1mEE());
        }
        LegacyTextFieldState legacyTextFieldState2 = this.state;
        if (legacyTextFieldState2 != null) {
            legacyTextFieldState2.m749setSelectionPreviewHighlightRange5zctL8(TextRange.Companion.m4221getZerod9O1mEE());
        }
    }

    public final Job copy$foundation(boolean z) {
        CoroutineScope coroutineScope = this.coroutineScope;
        if (coroutineScope != null) {
            return BuildersKt.launch$default(coroutineScope, null, CoroutineStart.UNDISPATCHED, new TextFieldSelectionManager$copy$1(this, z, null), 1);
        }
        return null;
    }

    public final AnnotatedString copyWithResult$foundation(boolean z) {
        if (!getHasSelection()) {
            return null;
        }
        AnnotatedString selectedText = TextFieldValueKt.getSelectedText(getValue$foundation());
        if (!z) {
            return selectedText;
        }
        int iM4217getMaximpl = TextRange.m4217getMaximpl(getValue$foundation().m4363getSelectiond9O1mEE());
        this.onValueChange.invoke(m1011createTextFieldValueFDrldGo(getValue$foundation().getAnnotatedString(), TextRangeKt.TextRange(iM4217getMaximpl, iM4217getMaximpl)));
        setHandleState(HandleState.None);
        return selectedText;
    }

    public final TextDragObserver cursorDragObserver$foundation() {
        TextFieldSelectionManager$cursorDragObserver$1 textFieldSelectionManager$cursorDragObserver$1 = new TextFieldSelectionManager$cursorDragObserver$1();
        textFieldSelectionManager$cursorDragObserver$1.this$0 = this;
        VarHandle.storeStoreFence();
        return textFieldSelectionManager$cursorDragObserver$1;
    }

    public final Job cut$foundation() {
        CoroutineScope coroutineScope = this.coroutineScope;
        if (coroutineScope != null) {
            return BuildersKt.launch$default(coroutineScope, null, CoroutineStart.UNDISPATCHED, new TextFieldSelectionManager$cut$1(this, null), 1);
        }
        return null;
    }

    public final AnnotatedString cutWithResult$foundation() {
        if (!getHasSelection() || !getEditable()) {
            return null;
        }
        AnnotatedString selectedText = TextFieldValueKt.getSelectedText(getValue$foundation());
        AnnotatedString annotatedStringPlus = TextFieldValueKt.getTextBeforeSelection(getValue$foundation(), getValue$foundation().getText().length()).plus(TextFieldValueKt.getTextAfterSelection(getValue$foundation(), getValue$foundation().getText().length()));
        int iM4218getMinimpl = TextRange.m4218getMinimpl(getValue$foundation().m4363getSelectiond9O1mEE());
        this.onValueChange.invoke(m1011createTextFieldValueFDrldGo(annotatedStringPlus, TextRangeKt.TextRange(iM4218getMinimpl, iM4218getMinimpl)));
        setHandleState(HandleState.None);
        UndoManager undoManager = this.undoManager;
        if (undoManager != null) {
            undoManager.forceNextSnapshot = true;
        }
        return selectedText;
    }

    /* renamed from: deselect-_kEHs6E$foundation, reason: not valid java name */
    public final void m1013deselect_kEHs6E$foundation(Offset offset) {
        if (!TextRange.m4215getCollapsedimpl(getValue$foundation().m4363getSelectiond9O1mEE())) {
            LegacyTextFieldState legacyTextFieldState = this.state;
            TextLayoutResultProxy layoutResult = legacyTextFieldState != null ? legacyTextFieldState.getLayoutResult() : null;
            int iM4217getMaximpl = (offset == null || layoutResult == null) ? TextRange.m4217getMaximpl(getValue$foundation().m4363getSelectiond9O1mEE()) : this.offsetMapping.transformedToOriginal(layoutResult.m783getOffsetForPosition3MmeM6k(offset.packedValue, true));
            TextFieldValue textFieldValueM4358copy3r_uNRQ$default = TextFieldValue.m4358copy3r_uNRQ$default(getValue$foundation(), null, TextRangeKt.TextRange(iM4217getMaximpl, iM4217getMaximpl), 5);
            this.onValueChange.invoke(textFieldValueM4358copy3r_uNRQ$default);
            this.latestSelection = TextRange.m4211boximpl(textFieldValueM4358copy3r_uNRQ$default.m4363getSelectiond9O1mEE());
        }
        setHandleState((offset == null || getValue$foundation().getText().length() <= 0) ? HandleState.None : HandleState.Cursor);
        updateFloatingToolbar(false);
    }

    public final void enterSelectionMode$foundation(boolean z) {
        FocusRequester focusRequester;
        LegacyTextFieldState legacyTextFieldState = this.state;
        if (legacyTextFieldState != null && !legacyTextFieldState.getHasFocus() && (focusRequester = this.focusRequester) != null) {
            FocusRequester.m2779requestFocus3ESFkO8$default(focusRequester);
        }
        this.oldValue = getValue$foundation();
        updateFloatingToolbar(z);
        setHandleState(HandleState.Selection);
    }

    public final void exitSelectionMode$foundation() {
        updateFloatingToolbar(false);
        setHandleState(HandleState.None);
    }

    public final Clipboard getClipboard$foundation() {
        return this.clipboard;
    }

    public final Modifier getContextMenuAreaModifier() {
        if (!getEnabled()) {
            return Modifier.Companion;
        }
        Modifier modifierShowTextContextMenuOnSecondaryClick = TextContextMenuGesturesModifierKt.showTextContextMenuOnSecondaryClick(Modifier.Companion, new TextFieldSelectionManager$contextMenuAreaModifier$1(this, null));
        ToolbarRequester toolbarRequester = this.toolbarRequester;
        TextFieldSelectionManager$contextMenuAreaModifier$2 textFieldSelectionManager$contextMenuAreaModifier$2 = new TextFieldSelectionManager$contextMenuAreaModifier$2(this, null);
        TextFieldSelectionManager$contextMenuAreaModifier$3 textFieldSelectionManager$contextMenuAreaModifier$3 = new TextFieldSelectionManager$contextMenuAreaModifier$3(this, null);
        TextFieldSelectionManager$$ExternalSyntheticLambda1 textFieldSelectionManager$$ExternalSyntheticLambda1 = new TextFieldSelectionManager$$ExternalSyntheticLambda1();
        textFieldSelectionManager$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        return TextContextMenuToolbarHandlerModifierKt.textContextMenuToolbarHandler(modifierShowTextContextMenuOnSecondaryClick, toolbarRequester, textFieldSelectionManager$contextMenuAreaModifier$2, textFieldSelectionManager$contextMenuAreaModifier$3, textFieldSelectionManager$$ExternalSyntheticLambda1);
    }

    public final CoroutineScope getCoroutineScope$foundation() {
        return this.coroutineScope;
    }

    /* renamed from: getCurrentDragPosition-_m7T9-E, reason: not valid java name */
    public final Offset m1014getCurrentDragPosition_m7T9E() {
        return (Offset) this.currentDragPosition$delegate.getValue();
    }

    /* renamed from: getCursorPosition-tuRUvjQ$foundation, reason: not valid java name */
    public final long m1015getCursorPositiontuRUvjQ$foundation(Density density) {
        OffsetMapping offsetMapping = this.offsetMapping;
        long jM4363getSelectiond9O1mEE = getValue$foundation().m4363getSelectiond9O1mEE();
        TextRange.Companion companion = TextRange.Companion;
        int iOriginalToTransformed = offsetMapping.originalToTransformed((int) (jM4363getSelectiond9O1mEE >> 32));
        LegacyTextFieldState legacyTextFieldState = this.state;
        TextLayoutResultProxy layoutResult = legacyTextFieldState != null ? legacyTextFieldState.getLayoutResult() : null;
        layoutResult.getClass();
        TextLayoutResult value = layoutResult.getValue();
        float fMo239toPx0680j_4 = (density.mo239toPx0680j_4(TextFieldCursor_androidKt.getDefaultCursorThickness()) / 2.0f) + value.getCursorRect(RangesKt___RangesKt.coerceIn(iOriginalToTransformed, 0, value.getLayoutInput().getText().getLength())).getLeft();
        return (Float.floatToRawIntBits(r4.getBottom()) & 4294967295L) | (Float.floatToRawIntBits(fMo239toPx0680j_4) << 32);
    }

    public final Rect getCursorRect$foundation() {
        OffsetMapping offsetMapping = this.offsetMapping;
        long jM4363getSelectiond9O1mEE = getValue$foundation().m4363getSelectiond9O1mEE();
        TextRange.Companion companion = TextRange.Companion;
        int iOriginalToTransformed = offsetMapping.originalToTransformed((int) (jM4363getSelectiond9O1mEE >> 32));
        LegacyTextFieldState legacyTextFieldState = this.state;
        TextLayoutResultProxy layoutResult = legacyTextFieldState != null ? legacyTextFieldState.getLayoutResult() : null;
        layoutResult.getClass();
        TextLayoutResult value = layoutResult.getValue();
        return value.getCursorRect(RangesKt___RangesKt.coerceIn(iOriginalToTransformed, 0, value.getLayoutInput().getText().getLength()));
    }

    public final Handle getDraggingHandle() {
        return (Handle) this.draggingHandle$delegate.getValue();
    }

    public final boolean getEditable() {
        return ((Boolean) this.editable$delegate.getValue()).booleanValue();
    }

    public final boolean getEnabled() {
        return ((Boolean) this.enabled$delegate.getValue()).booleanValue();
    }

    public final FocusRequester getFocusRequester() {
        return this.focusRequester;
    }

    public final float getHandleLineHeight$foundation(boolean z) {
        long j;
        TextLayoutResultProxy layoutResult;
        TextLayoutResult value;
        if (z) {
            long jM4363getSelectiond9O1mEE = getValue$foundation().m4363getSelectiond9O1mEE();
            TextRange.Companion companion = TextRange.Companion;
            j = jM4363getSelectiond9O1mEE >> 32;
        } else {
            long jM4363getSelectiond9O1mEE2 = getValue$foundation().m4363getSelectiond9O1mEE();
            TextRange.Companion companion2 = TextRange.Companion;
            j = jM4363getSelectiond9O1mEE2 & 4294967295L;
        }
        int i = (int) j;
        LegacyTextFieldState legacyTextFieldState = this.state;
        if (legacyTextFieldState == null || (layoutResult = legacyTextFieldState.getLayoutResult()) == null || (value = layoutResult.getValue()) == null) {
            return 0.0f;
        }
        return TextLayoutHelperKt.getLineHeight(value, i);
    }

    /* renamed from: getHandlePosition-tuRUvjQ$foundation, reason: not valid java name */
    public final long m1016getHandlePositiontuRUvjQ$foundation(boolean z) {
        TextLayoutResultProxy layoutResult;
        TextLayoutResult value;
        LegacyTextFieldState legacyTextFieldState = this.state;
        if (legacyTextFieldState == null || (layoutResult = legacyTextFieldState.getLayoutResult()) == null || (value = layoutResult.getValue()) == null) {
            return Offset.Companion.m2842getUnspecifiedF1C5BW0();
        }
        AnnotatedString transformedText$foundation = getTransformedText$foundation();
        if (transformedText$foundation == null) {
            return Offset.Companion.m2842getUnspecifiedF1C5BW0();
        }
        if (!Intrinsics.areEqual(transformedText$foundation.getText(), value.getLayoutInput().getText().getText())) {
            return Offset.Companion.m2842getUnspecifiedF1C5BW0();
        }
        long jM4363getSelectiond9O1mEE = getValue$foundation().m4363getSelectiond9O1mEE();
        TextRange.Companion companion = TextRange.Companion;
        return TextSelectionDelegateKt.getSelectionHandleCoordinates(value, this.offsetMapping.originalToTransformed((int) (z ? jM4363getSelectiond9O1mEE >> 32 : jM4363getSelectiond9O1mEE & 4294967295L)), z, TextRange.m4219getReversedimpl(getValue$foundation().m4363getSelectiond9O1mEE()));
    }

    public final HapticFeedback getHapticFeedBack() {
        return this.hapticFeedBack;
    }

    /* renamed from: getLatestSelection-MzsxiRA$foundation, reason: not valid java name */
    public final TextRange m1017getLatestSelectionMzsxiRA$foundation() {
        return this.latestSelection;
    }

    public final MouseSelectionObserver getMouseSelectionObserver$foundation() {
        return this.mouseSelectionObserver;
    }

    public final OffsetMapping getOffsetMapping$foundation() {
        return this.offsetMapping;
    }

    public final Function1 getOnValueChange$foundation() {
        return this.onValueChange;
    }

    public final PlatformSelectionBehaviors getPlatformSelectionBehaviors$foundation() {
        return this.platformSelectionBehaviors;
    }

    public final Function0 getRequestAutofillAction$foundation() {
        return this.requestAutofillAction;
    }

    public final LegacyTextFieldState getState$foundation() {
        return this.state;
    }

    public final TextToolbar getTextToolbar() {
        return this.textToolbar;
    }

    public final boolean getTextToolbarShown$foundation() {
        return this.textToolbarShownViaProvider;
    }

    public final boolean getTextToolbarShownViaProvider$foundation() {
        return this.textToolbarShownViaProvider;
    }

    public final ToolbarRequester getToolbarRequester$foundation() {
        return this.toolbarRequester;
    }

    public final TextDragObserver getTouchSelectionObserver$foundation() {
        return this.touchSelectionObserver;
    }

    public final AnnotatedString getTransformedText$foundation() {
        TextDelegate textDelegate;
        LegacyTextFieldState legacyTextFieldState = this.state;
        if (legacyTextFieldState == null || (textDelegate = legacyTextFieldState.getTextDelegate()) == null) {
            return null;
        }
        return textDelegate.getText();
    }

    public final UndoManager getUndoManager() {
        return this.undoManager;
    }

    public final TextFieldValue getValue$foundation() {
        return (TextFieldValue) this.valueState.getValue();
    }

    public final VisualTransformation getVisualTransformation$foundation() {
        return this.visualTransformation;
    }

    public final TextDragObserver handleDragObserver$foundation(boolean z) {
        TextFieldSelectionManager$handleDragObserver$1 textFieldSelectionManager$handleDragObserver$1 = new TextFieldSelectionManager$handleDragObserver$1();
        textFieldSelectionManager$handleDragObserver$1.this$0 = this;
        textFieldSelectionManager$handleDragObserver$1.$isStartHandle = z;
        VarHandle.storeStoreFence();
        return textFieldSelectionManager$handleDragObserver$1;
    }

    public final void hideSelectionToolbar$foundation() {
        TextContextMenuToolbarHandlerNode toolbarHandlerNode$foundation = ((ToolbarRequesterImpl) this.toolbarRequester).getToolbarHandlerNode$foundation();
        if (toolbarHandlerNode$foundation != null) {
            toolbarHandlerNode$foundation.hide();
        }
    }

    public final boolean isTextChanged$foundation() {
        return !Intrinsics.areEqual(this.oldValue.getText(), getValue$foundation().getText());
    }

    public final void paste$foundation(AnnotatedString annotatedString) {
        if (getEditable()) {
            AnnotatedString annotatedStringPlus = TextFieldValueKt.getTextBeforeSelection(getValue$foundation(), getValue$foundation().getText().length()).plus(annotatedString).plus(TextFieldValueKt.getTextAfterSelection(getValue$foundation(), getValue$foundation().getText().length()));
            int length = annotatedString.getLength() + TextRange.m4218getMinimpl(getValue$foundation().m4363getSelectiond9O1mEE());
            this.onValueChange.invoke(m1011createTextFieldValueFDrldGo(annotatedStringPlus, TextRangeKt.TextRange(length, length)));
            setHandleState(HandleState.None);
            UndoManager undoManager = this.undoManager;
            if (undoManager != null) {
                undoManager.forceNextSnapshot = true;
            }
        }
    }

    public final void selectAll$foundation() {
        TextFieldValue textFieldValueM1011createTextFieldValueFDrldGo = m1011createTextFieldValueFDrldGo(getValue$foundation().getAnnotatedString(), TextRangeKt.TextRange(0, getValue$foundation().getText().length()));
        this.onValueChange.invoke(textFieldValueM1011createTextFieldValueFDrldGo);
        this.latestSelection = TextRange.m4211boximpl(textFieldValueM1011createTextFieldValueFDrldGo.m4363getSelectiond9O1mEE());
        this.oldValue = TextFieldValue.m4358copy3r_uNRQ$default(this.oldValue, null, textFieldValueM1011createTextFieldValueFDrldGo.m4363getSelectiond9O1mEE(), 5);
        enterSelectionMode$foundation(true);
    }

    public final void setClipboard$foundation(Clipboard clipboard) {
        this.clipboard = clipboard;
    }

    public final void setCoroutineScope$foundation(CoroutineScope coroutineScope) {
        this.coroutineScope = coroutineScope;
    }

    /* renamed from: setDeletionPreviewHighlight-5zc-tL8$foundation, reason: not valid java name */
    public final void m1018setDeletionPreviewHighlight5zctL8$foundation(long j) {
        LegacyTextFieldState legacyTextFieldState = this.state;
        if (legacyTextFieldState != null) {
            legacyTextFieldState.m746setDeletionPreviewHighlightRange5zctL8(j);
        }
        LegacyTextFieldState legacyTextFieldState2 = this.state;
        if (legacyTextFieldState2 != null) {
            legacyTextFieldState2.m749setSelectionPreviewHighlightRange5zctL8(TextRange.Companion.m4221getZerod9O1mEE());
        }
        if (TextRange.m4215getCollapsedimpl(j)) {
            return;
        }
        exitSelectionMode$foundation();
    }

    public final void setEditable(boolean z) {
        this.editable$delegate.setValue(Boolean.valueOf(z));
    }

    public final void setEnabled(boolean z) {
        this.enabled$delegate.setValue(Boolean.valueOf(z));
    }

    public final void setFocusRequester(FocusRequester focusRequester) {
        this.focusRequester = focusRequester;
    }

    public final void setHapticFeedBack(HapticFeedback hapticFeedback) {
        this.hapticFeedBack = hapticFeedback;
    }

    /* renamed from: setLatestSelection-OEnZFl4$foundation, reason: not valid java name */
    public final void m1019setLatestSelectionOEnZFl4$foundation(TextRange textRange) {
        this.latestSelection = textRange;
    }

    public final void setOffsetMapping$foundation(OffsetMapping offsetMapping) {
        this.offsetMapping = offsetMapping;
    }

    public final void setOnValueChange$foundation(Function1 function1) {
        this.onValueChange = function1;
    }

    public final void setPlatformSelectionBehaviors$foundation(PlatformSelectionBehaviors platformSelectionBehaviors) {
        this.platformSelectionBehaviors = platformSelectionBehaviors;
    }

    public final void setRequestAutofillAction$foundation(Function0 function0) {
        this.requestAutofillAction = function0;
    }

    /* renamed from: setSelectionPreviewHighlight-5zc-tL8$foundation, reason: not valid java name */
    public final void m1020setSelectionPreviewHighlight5zctL8$foundation(long j) {
        LegacyTextFieldState legacyTextFieldState = this.state;
        if (legacyTextFieldState != null) {
            legacyTextFieldState.m749setSelectionPreviewHighlightRange5zctL8(j);
        }
        LegacyTextFieldState legacyTextFieldState2 = this.state;
        if (legacyTextFieldState2 != null) {
            legacyTextFieldState2.m746setDeletionPreviewHighlightRange5zctL8(TextRange.Companion.m4221getZerod9O1mEE());
        }
        if (TextRange.m4215getCollapsedimpl(j)) {
            return;
        }
        exitSelectionMode$foundation();
    }

    public final void setState$foundation(LegacyTextFieldState legacyTextFieldState) {
        this.state = legacyTextFieldState;
    }

    public final void setTextToolbar(TextToolbar textToolbar) {
        this.textToolbar = textToolbar;
    }

    public final void setTextToolbarShownViaProvider$foundation(boolean z) {
        this.textToolbarShownViaProvider = z;
    }

    public final void setToolbarRequester$foundation(ToolbarRequester toolbarRequester) {
        this.toolbarRequester = toolbarRequester;
    }

    public final void setValue$foundation(TextFieldValue textFieldValue) {
        this.valueState.setValue(textFieldValue);
        this.latestSelection = TextRange.m4211boximpl(textFieldValue.m4363getSelectiond9O1mEE());
    }

    public final void setVisualTransformation$foundation(VisualTransformation visualTransformation) {
        this.visualTransformation = visualTransformation;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0020, code lost:
    
        if (r4.isInTouchMode() == false) goto L20;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void showSelectionToolbar$foundation() {
        /*
            r5 = this;
            androidx.compose.runtime.snapshots.Snapshot$Companion r0 = androidx.compose.runtime.snapshots.Snapshot.Companion
            androidx.compose.runtime.snapshots.Snapshot r1 = r0.getCurrentThreadSnapshot()
            if (r1 == 0) goto Ld
            kotlin.jvm.functions.Function1 r2 = r1.getReadObserver()
            goto Le
        Ld:
            r2 = 0
        Le:
            androidx.compose.runtime.snapshots.Snapshot r3 = r0.makeCurrentNonObservable(r1)
            boolean r4 = r5.getEnabled()     // Catch: java.lang.Throwable -> L23
            if (r4 == 0) goto L36
            androidx.compose.foundation.text.LegacyTextFieldState r4 = r5.state     // Catch: java.lang.Throwable -> L23
            if (r4 == 0) goto L25
            boolean r4 = r4.isInTouchMode()     // Catch: java.lang.Throwable -> L23
            if (r4 != 0) goto L25
            goto L36
        L23:
            r5 = move-exception
            goto L3a
        L25:
            r0.restoreNonObservable(r1, r3, r2)
            androidx.compose.foundation.text.contextmenu.modifier.ToolbarRequester r5 = r5.toolbarRequester
            androidx.compose.foundation.text.contextmenu.modifier.ToolbarRequesterImpl r5 = (androidx.compose.foundation.text.contextmenu.modifier.ToolbarRequesterImpl) r5
            androidx.compose.foundation.text.contextmenu.modifier.TextContextMenuToolbarHandlerNode r5 = r5.requireInitialized$foundation()
            if (r5 == 0) goto L35
            r5.show()
        L35:
            return
        L36:
            r0.restoreNonObservable(r1, r3, r2)
            return
        L3a:
            r0.restoreNonObservable(r1, r3, r2)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.selection.TextFieldSelectionManager.showSelectionToolbar$foundation():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object updateClipboardEntry$foundation(kotlin.coroutines.Continuation r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof androidx.compose.foundation.text.selection.TextFieldSelectionManager$updateClipboardEntry$1
            if (r0 == 0) goto L13
            r0 = r5
            androidx.compose.foundation.text.selection.TextFieldSelectionManager$updateClipboardEntry$1 r0 = (androidx.compose.foundation.text.selection.TextFieldSelectionManager$updateClipboardEntry$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            androidx.compose.foundation.text.selection.TextFieldSelectionManager$updateClipboardEntry$1 r0 = new androidx.compose.foundation.text.selection.TextFieldSelectionManager$updateClipboardEntry$1
            r0.<init>(r4, r5)
        L18:
            java.lang.Object r5 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L34
            if (r2 != r3) goto L2d
            java.lang.Object r4 = r0.L$0
            androidx.compose.foundation.text.selection.TextFieldSelectionManager r4 = (androidx.compose.foundation.text.selection.TextFieldSelectionManager) r4
            kotlin.ResultKt.throwOnFailure(r5)
            goto L4c
        L2d:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r4)
            r4 = 0
            return r4
        L34:
            kotlin.ResultKt.throwOnFailure(r5)
            androidx.compose.ui.platform.Clipboard r5 = r4.clipboard
            if (r5 == 0) goto L55
            boolean r5 = androidx.compose.foundation.internal.ClipboardUtils_androidKt.isReadSupported(r5)
            if (r5 != r3) goto L55
            r0.L$0 = r4
            r0.label = r3
            java.lang.Object r5 = androidx.compose.foundation.text.selection.TextFieldSelectionManager_androidKt.hasAvailableTextToPaste(r4, r0)
            if (r5 != r1) goto L4c
            return r1
        L4c:
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r5 = r5.booleanValue()
            r4.setHasAvailableTextToPaste(r5)
        L55:
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.selection.TextFieldSelectionManager.updateClipboardEntry$foundation(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void updateFloatingToolbar(boolean z) {
        LegacyTextFieldState legacyTextFieldState = this.state;
        if (legacyTextFieldState != null) {
            legacyTextFieldState.setShowFloatingToolbar(z);
        }
        if (z) {
            showSelectionToolbar$foundation();
        } else {
            hideSelectionToolbar$foundation();
        }
    }

    public final Job paste$foundation() {
        CoroutineScope coroutineScope = this.coroutineScope;
        if (coroutineScope != null) {
            return BuildersKt.launch$default(coroutineScope, null, CoroutineStart.UNDISPATCHED, new TextFieldSelectionManager$paste$1(this, null), 1);
        }
        return null;
    }
}
