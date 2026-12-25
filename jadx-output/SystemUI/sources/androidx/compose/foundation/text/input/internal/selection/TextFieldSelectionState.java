package androidx.compose.foundation.text.input.internal.selection;

import androidx.compose.foundation.content.internal.ReceiveContentConfiguration;
import androidx.compose.foundation.gestures.TapGestureDetectorKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.interaction.PressInteraction;
import androidx.compose.foundation.internal.ClipboardUtils_androidKt;
import androidx.compose.foundation.internal.InlineClassHelperKt;
import androidx.compose.foundation.text.Handle;
import androidx.compose.foundation.text.TextDragObserver;
import androidx.compose.foundation.text.TextFieldCursor_androidKt;
import androidx.compose.foundation.text.contextmenu.modifier.TextContextMenuToolbarHandlerNode;
import androidx.compose.foundation.text.contextmenu.modifier.ToolbarRequester;
import androidx.compose.foundation.text.contextmenu.modifier.ToolbarRequesterImpl;
import androidx.compose.foundation.text.input.TextFieldCharSequence;
import androidx.compose.foundation.text.input.TextFieldCharSequenceKt;
import androidx.compose.foundation.text.input.internal.TextLayoutState;
import androidx.compose.foundation.text.input.internal.TextLayoutStateKt;
import androidx.compose.foundation.text.input.internal.TransformedTextFieldState;
import androidx.compose.foundation.text.input.internal.undo.TextFieldEditUndoBehavior;
import androidx.compose.foundation.text.selection.MouseSelectionObserver;
import androidx.compose.foundation.text.selection.PlatformSelectionBehaviors;
import androidx.compose.foundation.text.selection.SelectionAdjustment;
import androidx.compose.foundation.text.selection.SelectionLayout;
import androidx.compose.foundation.text.selection.SelectionLayoutKt;
import androidx.compose.foundation.text.selection.SelectionManagerKt;
import androidx.compose.foundation.text.selection.TextSelectionDelegateKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.ui.focus.FocusProperties;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.geometry.RectKt;
import androidx.compose.ui.hapticfeedback.HapticFeedback;
import androidx.compose.ui.hapticfeedback.HapticFeedbackType;
import androidx.compose.ui.hapticfeedback.PlatformHapticFeedback;
import androidx.compose.ui.input.pointer.AwaitPointerEventScope;
import androidx.compose.ui.input.pointer.PointerInputChange;
import androidx.compose.ui.input.pointer.PointerInputScope;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.LayoutCoordinatesKt;
import androidx.compose.ui.platform.Clipboard;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.TextRangeKt;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.LayoutDirection;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$LongRef;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class TextFieldSelectionState {
    private Clipboard clipboard;
    private ClipboardPasteState clipboardPasteState;
    private final CoroutineScope coroutineScope;
    private Density density;
    private final State derivedVisibleContentBounds$delegate;
    private final MutableState directDragGestureInitiator$delegate;
    private final MutableState draggingHandle$delegate;
    public boolean enabled;
    private HapticFeedback hapticFeedBack;
    public boolean isFocused;
    private final MutableState isInTouchMode$delegate = SnapshotStateKt.mutableStateOf(Boolean.TRUE, SnapshotStateKt.structuralEqualityPolicy());
    public boolean isPassword;
    private final PlatformSelectionBehaviors platformSelectionBehaviors;
    private PressInteraction.Press pressInteraction;
    public int previousRawDragOffset;
    private SelectionLayout previousSelectionLayout;
    private final MutableState rawHandleDragPosition$delegate;
    public boolean readOnly;
    private Function0 receiveContentConfiguration;
    private Function0 requestAutofillAction;
    private final MutableState showCursorHandle$delegate;
    private final MutableState startTextLayoutPositionInWindow$delegate;
    private final TransformedTextFieldState textFieldState;
    private final TextLayoutState textLayoutState;
    private TextToolbarHandler textToolbarHandler;
    private final MutableState textToolbarShown$delegate;
    private final MutableState textToolbarState$delegate;
    private final ToolbarRequester toolbarRequester;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class InputType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ InputType[] $VALUES;
        public static final InputType Mouse;
        public static final InputType None;
        public static final InputType Touch;

        static {
            InputType inputType = new InputType("None", 0);
            None = inputType;
            InputType inputType2 = new InputType("Touch", 1);
            Touch = inputType2;
            InputType inputType3 = new InputType("Mouse", 2);
            Mouse = inputType3;
            InputType[] inputTypeArr = {inputType, inputType2, inputType3};
            $VALUES = inputTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(inputTypeArr);
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static InputType valueOf(String str) {
            return (InputType) Enum.valueOf(InputType.class, str);
        }

        public static InputType[] values() {
            return (InputType[]) $VALUES.clone();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class TextFieldMouseSelectionObserver implements MouseSelectionObserver {
        public int dragBeginOffsetInText = -1;
        public long dragBeginPosition = Offset.Companion.m2842getUnspecifiedF1C5BW0();
        public boolean isDoubleOrTripleClickOnly = true;
        private final Function0 requestFocus;

        public TextFieldMouseSelectionObserver(Function0 function0) {
            this.requestFocus = function0;
        }

        @Override // androidx.compose.foundation.text.selection.MouseSelectionObserver
        /* renamed from: onDrag-3MmeM6k, reason: not valid java name */
        public boolean mo914onDrag3MmeM6k(long j, SelectionAdjustment selectionAdjustment) {
            TextFieldSelectionState textFieldSelectionState = TextFieldSelectionState.this;
            TextLayoutResult layoutResult = textFieldSelectionState.getTextLayoutState$foundation().getLayoutResult();
            if (!textFieldSelectionState.getEnabled() || layoutResult == null || textFieldSelectionState.getTextFieldState$foundation().getVisualText().length() == 0) {
                return false;
            }
            if (TextRange.m4214equalsimpl0(textFieldSelectionState.getTextFieldState$foundation().getVisualText().m813getSelectiond9O1mEE(), m918updateSelection12glfjA(j, selectionAdjustment, layoutResult, false))) {
                return true;
            }
            this.isDoubleOrTripleClickOnly = false;
            return true;
        }

        @Override // androidx.compose.foundation.text.selection.MouseSelectionObserver
        public final void onDragDone() {
            InputType inputType = InputType.None;
            TextFieldSelectionState textFieldSelectionState = TextFieldSelectionState.this;
            textFieldSelectionState.setDirectDragGestureInitiator(inputType);
            if (this.isDoubleOrTripleClickOnly) {
                textFieldSelectionState.maybeSuggestSelectionRange();
            }
        }

        @Override // androidx.compose.foundation.text.selection.MouseSelectionObserver
        /* renamed from: onExtend-k-4lQ0M, reason: not valid java name */
        public final boolean mo915onExtendk4lQ0M(long j) {
            TextFieldSelectionState textFieldSelectionState = TextFieldSelectionState.this;
            TextLayoutResult layoutResult = textFieldSelectionState.getTextLayoutState$foundation().getLayoutResult();
            if (!textFieldSelectionState.getEnabled() || layoutResult == null || textFieldSelectionState.getTextFieldState$foundation().getVisualText().length() == 0) {
                return false;
            }
            this.isDoubleOrTripleClickOnly = false;
            this.requestFocus.invoke();
            m918updateSelection12glfjA(j, SelectionAdjustment.Companion.getNone(), layoutResult, false);
            return true;
        }

        @Override // androidx.compose.foundation.text.selection.MouseSelectionObserver
        /* renamed from: onExtendDrag-k-4lQ0M, reason: not valid java name */
        public final boolean mo916onExtendDragk4lQ0M(long j) {
            return true;
        }

        @Override // androidx.compose.foundation.text.selection.MouseSelectionObserver
        /* renamed from: onStart-9KIMszo, reason: not valid java name */
        public boolean mo917onStart9KIMszo(long j, SelectionAdjustment selectionAdjustment, int i) {
            TextFieldSelectionState textFieldSelectionState = TextFieldSelectionState.this;
            TextLayoutResult layoutResult = textFieldSelectionState.getTextLayoutState$foundation().getLayoutResult();
            if (!textFieldSelectionState.getEnabled() || layoutResult == null || textFieldSelectionState.getTextFieldState$foundation().getVisualText().length() == 0) {
                return false;
            }
            this.isDoubleOrTripleClickOnly = i >= 2;
            textFieldSelectionState.setDirectDragGestureInitiator(InputType.Mouse);
            this.requestFocus.invoke();
            textFieldSelectionState.previousRawDragOffset = -1;
            this.dragBeginOffsetInText = -1;
            this.dragBeginPosition = j;
            this.dragBeginOffsetInText = (int) (m918updateSelection12glfjA(j, selectionAdjustment, layoutResult, true) >> 32);
            return true;
        }

        /* renamed from: updateSelection-12glfjA, reason: not valid java name */
        public final long m918updateSelection12glfjA(long j, SelectionAdjustment selectionAdjustment, TextLayoutResult textLayoutResult, boolean z) {
            int length = textLayoutResult.getLayoutInput().getText().getLength();
            int iM873getOffsetForPosition3MmeM6k = this.dragBeginOffsetInText;
            TextFieldSelectionState textFieldSelectionState = TextFieldSelectionState.this;
            if (iM873getOffsetForPosition3MmeM6k < 0 || iM873getOffsetForPosition3MmeM6k > length) {
                iM873getOffsetForPosition3MmeM6k = textFieldSelectionState.getTextLayoutState$foundation().m873getOffsetForPosition3MmeM6k(this.dragBeginPosition, false);
            }
            int i = iM873getOffsetForPosition3MmeM6k;
            long jM913updateSelectionQkiN0lo$foundation = textFieldSelectionState.m913updateSelectionQkiN0lo$foundation(textFieldSelectionState.getTextFieldState$foundation().getVisualText(), i, textFieldSelectionState.getTextLayoutState$foundation().m873getOffsetForPosition3MmeM6k(j, false), false, selectionAdjustment, false, z, null);
            if (this.dragBeginOffsetInText == -1 && !TextRange.m4215getCollapsedimpl(jM913updateSelectionQkiN0lo$foundation)) {
                this.dragBeginOffsetInText = (int) (jM913updateSelectionQkiN0lo$foundation >> 32);
            }
            if (TextRange.m4219getReversedimpl(jM913updateSelectionQkiN0lo$foundation)) {
                jM913updateSelectionQkiN0lo$foundation = TextRangeKt.TextRange((int) (4294967295L & jM913updateSelectionQkiN0lo$foundation), (int) (jM913updateSelectionQkiN0lo$foundation >> 32));
            }
            textFieldSelectionState.getTextFieldState$foundation().m888selectCharsIn5zctL8(jM913updateSelectionQkiN0lo$foundation);
            textFieldSelectionState.updateTextToolbarState(TextToolbarState.Selection);
            return jM913updateSelectionQkiN0lo$foundation;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class TextFieldTextDragObserver implements TextDragObserver {
        private Handle actingHandle;
        public int dragBeginOffsetInText = -1;
        public long dragBeginPosition;
        public long dragTotalDistance;
        public boolean isLongPressSelectionOnly;
        private final Function0 requestFocus;
        private SelectionAdjustment selectionAdjustmentMode;

        public TextFieldTextDragObserver(Function0 function0) {
            this.requestFocus = function0;
            Offset.Companion companion = Offset.Companion;
            this.dragBeginPosition = companion.m2842getUnspecifiedF1C5BW0();
            this.dragTotalDistance = companion.m2843getZeroF1C5BW0();
            this.actingHandle = Handle.SelectionEnd;
            this.isLongPressSelectionOnly = true;
            this.selectionAdjustmentMode = SelectionAdjustment.Companion.getNone();
        }

        @Override // androidx.compose.foundation.text.TextDragObserver
        public final void onCancel() {
            onDragStop();
        }

        @Override // androidx.compose.foundation.text.TextDragObserver
        /* renamed from: onDown-k-4lQ0M */
        public final void mo761onDownk4lQ0M() {
        }

        @Override // androidx.compose.foundation.text.TextDragObserver
        /* renamed from: onDrag-k-4lQ0M */
        public final void mo762onDragk4lQ0M(long j) {
            int iIntValue;
            int iM873getOffsetForPosition3MmeM6k;
            SelectionAdjustment none;
            TextFieldSelectionState textFieldSelectionState = TextFieldSelectionState.this;
            if (!textFieldSelectionState.getEnabled() || textFieldSelectionState.getTextLayoutState$foundation().getLayoutResult() == null || textFieldSelectionState.getTextFieldState$foundation().getVisualText().getLength() == 0) {
                return;
            }
            long jM2835plusMKHz9U = Offset.m2835plusMKHz9U(this.dragTotalDistance, j);
            this.dragTotalDistance = jM2835plusMKHz9U;
            long jM2835plusMKHz9U2 = Offset.m2835plusMKHz9U(this.dragBeginPosition, jM2835plusMKHz9U);
            if (this.dragBeginOffsetInText >= 0 || textFieldSelectionState.getTextLayoutState$foundation().m874isPositionOnTextk4lQ0M(jM2835plusMKHz9U2)) {
                int i = this.dragBeginOffsetInText;
                Integer numValueOf = Integer.valueOf(i);
                if (i < 0) {
                    numValueOf = null;
                }
                iIntValue = numValueOf != null ? numValueOf.intValue() : textFieldSelectionState.getTextLayoutState$foundation().m873getOffsetForPosition3MmeM6k(this.dragBeginPosition, false);
                iM873getOffsetForPosition3MmeM6k = textFieldSelectionState.getTextLayoutState$foundation().m873getOffsetForPosition3MmeM6k(jM2835plusMKHz9U2, false);
                if (this.dragBeginOffsetInText < 0 && iIntValue == iM873getOffsetForPosition3MmeM6k) {
                    return;
                }
                none = this.selectionAdjustmentMode;
                textFieldSelectionState.updateTextToolbarState(TextToolbarState.Selection);
            } else {
                iIntValue = textFieldSelectionState.getTextLayoutState$foundation().m873getOffsetForPosition3MmeM6k(this.dragBeginPosition, true);
                iM873getOffsetForPosition3MmeM6k = textFieldSelectionState.getTextLayoutState$foundation().m873getOffsetForPosition3MmeM6k(jM2835plusMKHz9U2, true);
                none = iIntValue == iM873getOffsetForPosition3MmeM6k ? SelectionAdjustment.Companion.getNone() : this.selectionAdjustmentMode;
            }
            SelectionAdjustment selectionAdjustment = none;
            int i2 = iM873getOffsetForPosition3MmeM6k;
            int i3 = iIntValue;
            long jM813getSelectiond9O1mEE = textFieldSelectionState.getTextFieldState$foundation().getVisualText().m813getSelectiond9O1mEE();
            long jM913updateSelectionQkiN0lo$foundation = textFieldSelectionState.m913updateSelectionQkiN0lo$foundation(textFieldSelectionState.getTextFieldState$foundation().getVisualText(), i3, i2, false, selectionAdjustment, false, false, HapticFeedbackType.m3350boximpl(HapticFeedbackType.Companion.m3361getTextHandleMove5zf0vsI()));
            if (this.dragBeginOffsetInText == -1 && !TextRange.m4215getCollapsedimpl(jM913updateSelectionQkiN0lo$foundation)) {
                this.dragBeginOffsetInText = (int) (jM913updateSelectionQkiN0lo$foundation >> 32);
            }
            if (TextRange.m4219getReversedimpl(jM913updateSelectionQkiN0lo$foundation)) {
                jM913updateSelectionQkiN0lo$foundation = TextRangeKt.TextRange((int) (jM913updateSelectionQkiN0lo$foundation & 4294967295L), (int) (jM913updateSelectionQkiN0lo$foundation >> 32));
            }
            if (!TextRange.m4214equalsimpl0(jM913updateSelectionQkiN0lo$foundation, jM813getSelectiond9O1mEE)) {
                int i4 = (int) (jM913updateSelectionQkiN0lo$foundation >> 32);
                int i5 = (int) (jM813getSelectiond9O1mEE >> 32);
                Handle handle = (i4 == i5 || ((int) (jM913updateSelectionQkiN0lo$foundation & 4294967295L)) != ((int) (jM813getSelectiond9O1mEE & 4294967295L))) ? ((i4 != i5 || ((int) (jM913updateSelectionQkiN0lo$foundation & 4294967295L)) == ((int) (jM813getSelectiond9O1mEE & 4294967295L))) && ((float) (i4 + ((int) (jM913updateSelectionQkiN0lo$foundation & 4294967295L)))) / 2.0f <= ((float) (i5 + ((int) (jM813getSelectiond9O1mEE & 4294967295L)))) / 2.0f) ? Handle.SelectionStart : Handle.SelectionEnd : Handle.SelectionStart;
                this.actingHandle = handle;
                this.isLongPressSelectionOnly = false;
            }
            if (TextRange.m4215getCollapsedimpl(jM813getSelectiond9O1mEE) || !TextRange.m4215getCollapsedimpl(jM913updateSelectionQkiN0lo$foundation)) {
                textFieldSelectionState.getTextFieldState$foundation().m888selectCharsIn5zctL8(jM913updateSelectionQkiN0lo$foundation);
            }
            textFieldSelectionState.m912updateHandleDraggingUv8p0NA(this.actingHandle, jM2835plusMKHz9U2);
        }

        public final void onDragStop() {
            if ((this.dragBeginPosition & 9223372034707292159L) != 9205357640488583168L) {
                TextFieldSelectionState textFieldSelectionState = TextFieldSelectionState.this;
                textFieldSelectionState.clearHandleDragging();
                this.dragBeginOffsetInText = -1;
                Offset.Companion companion = Offset.Companion;
                this.dragBeginPosition = companion.m2842getUnspecifiedF1C5BW0();
                this.dragTotalDistance = companion.m2843getZeroF1C5BW0();
                textFieldSelectionState.previousRawDragOffset = -1;
                this.selectionAdjustmentMode = SelectionAdjustment.Companion.getNone();
                textFieldSelectionState.setDirectDragGestureInitiator(InputType.None);
                this.requestFocus.invoke();
                if (this.isLongPressSelectionOnly) {
                    textFieldSelectionState.maybeSuggestSelectionRange();
                }
            }
        }

        @Override // androidx.compose.foundation.text.TextDragObserver
        /* renamed from: onStart-3MmeM6k */
        public void mo763onStart3MmeM6k(long j, SelectionAdjustment selectionAdjustment) {
            TextFieldSelectionState textFieldSelectionState = TextFieldSelectionState.this;
            if (textFieldSelectionState.getEnabled()) {
                textFieldSelectionState.m912updateHandleDraggingUv8p0NA(this.actingHandle, j);
                textFieldSelectionState.setShowCursorHandle(false);
                textFieldSelectionState.setDirectDragGestureInitiator(InputType.Touch);
                this.dragBeginPosition = j;
                this.dragTotalDistance = Offset.Companion.m2843getZeroF1C5BW0();
                textFieldSelectionState.previousRawDragOffset = -1;
                this.isLongPressSelectionOnly = true;
                this.selectionAdjustmentMode = selectionAdjustment;
                if (textFieldSelectionState.getTextLayoutState$foundation().getLayoutResult() == null) {
                    return;
                }
                if (textFieldSelectionState.getTextLayoutState$foundation().m874isPositionOnTextk4lQ0M(j)) {
                    if (textFieldSelectionState.getTextFieldState$foundation().getVisualText().getLength() == 0) {
                        return;
                    }
                    int iM873getOffsetForPosition3MmeM6k = textFieldSelectionState.getTextLayoutState$foundation().m873getOffsetForPosition3MmeM6k(j, true);
                    long jM913updateSelectionQkiN0lo$foundation = textFieldSelectionState.m913updateSelectionQkiN0lo$foundation(new TextFieldCharSequence(textFieldSelectionState.getTextFieldState$foundation().getVisualText(), TextRange.Companion.m4221getZerod9O1mEE(), null, null, null, null, 60), iM873getOffsetForPosition3MmeM6k, iM873getOffsetForPosition3MmeM6k, false, this.selectionAdjustmentMode, false, false, HapticFeedbackType.m3350boximpl(HapticFeedbackType.Companion.m3357getLongPress5zf0vsI()));
                    textFieldSelectionState.getTextFieldState$foundation().m888selectCharsIn5zctL8(jM913updateSelectionQkiN0lo$foundation);
                    textFieldSelectionState.updateTextToolbarState(TextToolbarState.Selection);
                    this.dragBeginOffsetInText = (int) (jM913updateSelectionQkiN0lo$foundation >> 32);
                    return;
                }
                int iM873getOffsetForPosition3MmeM6k2 = textFieldSelectionState.getTextLayoutState$foundation().m873getOffsetForPosition3MmeM6k(j, true);
                HapticFeedback hapticFeedBack = textFieldSelectionState.getHapticFeedBack();
                if (hapticFeedBack != null) {
                    ((PlatformHapticFeedback) hapticFeedBack).m3365performHapticFeedbackCdsT49E(HapticFeedbackType.Companion.m3357getLongPress5zf0vsI());
                }
                TransformedTextFieldState textFieldState$foundation = textFieldSelectionState.getTextFieldState$foundation();
                textFieldState$foundation.getClass();
                textFieldState$foundation.m888selectCharsIn5zctL8(TextRangeKt.TextRange(iM873getOffsetForPosition3MmeM6k2, iM873getOffsetForPosition3MmeM6k2));
                textFieldSelectionState.setShowCursorHandle(true);
                this.isLongPressSelectionOnly = false;
                textFieldSelectionState.updateTextToolbarState(TextToolbarState.Cursor);
            }
        }

        @Override // androidx.compose.foundation.text.TextDragObserver
        public final void onStop() {
            onDragStop();
        }

        @Override // androidx.compose.foundation.text.TextDragObserver
        public final void onUp() {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$cursorHandleGestures$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ PointerInputScope $this_cursorHandleGestures;
        private /* synthetic */ Object L$0;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$cursorHandleGestures$2$1, reason: invalid class name */
        final class AnonymousClass1 extends SuspendLambda implements Function2 {
            final /* synthetic */ PointerInputScope $this_cursorHandleGestures;
            int label;
            final /* synthetic */ TextFieldSelectionState this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(TextFieldSelectionState textFieldSelectionState, PointerInputScope pointerInputScope, Continuation continuation) {
                super(2, continuation);
                this.this$0 = textFieldSelectionState;
                this.$this_cursorHandleGestures = pointerInputScope;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass1(this.this$0, this.$this_cursorHandleGestures, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    TextFieldSelectionState textFieldSelectionState = this.this$0;
                    PointerInputScope pointerInputScope = this.$this_cursorHandleGestures;
                    this.label = 1;
                    if (textFieldSelectionState.detectTouchMode(pointerInputScope, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$cursorHandleGestures$2$2, reason: invalid class name and collision with other inner class name */
        final class C00212 extends SuspendLambda implements Function2 {
            final /* synthetic */ PointerInputScope $this_cursorHandleGestures;
            int label;
            final /* synthetic */ TextFieldSelectionState this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C00212(TextFieldSelectionState textFieldSelectionState, PointerInputScope pointerInputScope, Continuation continuation) {
                super(2, continuation);
                this.this$0 = textFieldSelectionState;
                this.$this_cursorHandleGestures = pointerInputScope;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C00212(this.this$0, this.$this_cursorHandleGestures, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C00212) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    TextFieldSelectionState textFieldSelectionState = this.this$0;
                    PointerInputScope pointerInputScope = this.$this_cursorHandleGestures;
                    this.label = 1;
                    if (TextFieldSelectionState.access$detectCursorHandleDragGestures(textFieldSelectionState, pointerInputScope, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$cursorHandleGestures$2$3, reason: invalid class name */
        final class AnonymousClass3 extends SuspendLambda implements Function2 {
            final /* synthetic */ PointerInputScope $this_cursorHandleGestures;
            int label;
            final /* synthetic */ TextFieldSelectionState this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass3(TextFieldSelectionState textFieldSelectionState, PointerInputScope pointerInputScope, Continuation continuation) {
                super(2, continuation);
                this.$this_cursorHandleGestures = pointerInputScope;
                this.this$0 = textFieldSelectionState;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass3(this.this$0, this.$this_cursorHandleGestures, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass3) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    PointerInputScope pointerInputScope = this.$this_cursorHandleGestures;
                    TextFieldSelectionState textFieldSelectionState = this.this$0;
                    TextFieldSelectionState$cursorHandleGestures$2$3$$ExternalSyntheticLambda0 textFieldSelectionState$cursorHandleGestures$2$3$$ExternalSyntheticLambda0 = new TextFieldSelectionState$cursorHandleGestures$2$3$$ExternalSyntheticLambda0(0);
                    textFieldSelectionState$cursorHandleGestures$2$3$$ExternalSyntheticLambda0.f$0 = textFieldSelectionState;
                    VarHandle.storeStoreFence();
                    this.label = 1;
                    if (TapGestureDetectorKt.detectTapGestures$default(pointerInputScope, null, null, null, textFieldSelectionState$cursorHandleGestures$2$3$$ExternalSyntheticLambda0, this, 7) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(PointerInputScope pointerInputScope, Continuation continuation) {
            super(2, continuation);
            this.$this_cursorHandleGestures = pointerInputScope;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = TextFieldSelectionState.this.new AnonymousClass2(this.$this_cursorHandleGestures, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            CoroutineStart coroutineStart = CoroutineStart.UNDISPATCHED;
            BuildersKt.launch$default(coroutineScope, null, coroutineStart, new AnonymousClass1(TextFieldSelectionState.this, this.$this_cursorHandleGestures, null), 1);
            BuildersKt.launch$default(coroutineScope, null, coroutineStart, new C00212(TextFieldSelectionState.this, this.$this_cursorHandleGestures, null), 1);
            return BuildersKt.launch$default(coroutineScope, null, coroutineStart, new AnonymousClass3(TextFieldSelectionState.this, this.$this_cursorHandleGestures, null), 1);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$detectTouchMode$2, reason: invalid class name and case insensitive filesystem */
    final class C10782 extends RestrictedSuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        public C10782(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C10782 c10782 = TextFieldSelectionState.this.new C10782(continuation);
            c10782.L$0 = obj;
            return c10782;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C10782) create((AwaitPointerEventScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        /* JADX WARN: Removed duplicated region for block: B:11:0x002e A[RETURN] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x002c -> B:12:0x002f). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            /*
                r4 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r4.label
                r2 = 1
                if (r1 == 0) goto L1a
                if (r1 != r2) goto L13
                java.lang.Object r1 = r4.L$0
                androidx.compose.ui.input.pointer.AwaitPointerEventScope r1 = (androidx.compose.ui.input.pointer.AwaitPointerEventScope) r1
                kotlin.ResultKt.throwOnFailure(r5)
                goto L2f
            L13:
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r4)
                r4 = 0
                return r4
            L1a:
                kotlin.ResultKt.throwOnFailure(r5)
                java.lang.Object r5 = r4.L$0
                androidx.compose.ui.input.pointer.AwaitPointerEventScope r5 = (androidx.compose.ui.input.pointer.AwaitPointerEventScope) r5
                r1 = r5
            L22:
                androidx.compose.ui.input.pointer.PointerEventPass r5 = androidx.compose.ui.input.pointer.PointerEventPass.Initial
                r4.L$0 = r1
                r4.label = r2
                java.lang.Object r5 = r1.awaitPointerEvent(r5, r4)
                if (r5 != r0) goto L2f
                return r0
            L2f:
                androidx.compose.ui.input.pointer.PointerEvent r5 = (androidx.compose.ui.input.pointer.PointerEvent) r5
                androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState r3 = androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState.this
                boolean r5 = androidx.compose.foundation.text.selection.SelectionGestures_androidKt.isMouseOrTouchPad(r5)
                r5 = r5 ^ r2
                r3.setInTouchMode(r5)
                goto L22
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState.C10782.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$maybeSuggestSelectionRange$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ PlatformSelectionBehaviors $platformSelectionBehaviors;
        final /* synthetic */ long $selection;
        final /* synthetic */ CharSequence $text;
        int label;
        final /* synthetic */ TextFieldSelectionState this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(PlatformSelectionBehaviors platformSelectionBehaviors, CharSequence charSequence, long j, TextFieldSelectionState textFieldSelectionState, Continuation continuation) {
            super(2, continuation);
            this.$platformSelectionBehaviors = platformSelectionBehaviors;
            this.$text = charSequence;
            this.$selection = j;
            this.this$0 = textFieldSelectionState;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.$platformSelectionBehaviors, this.$text, this.$selection, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                PlatformSelectionBehaviors platformSelectionBehaviors = this.$platformSelectionBehaviors;
                CharSequence charSequence = this.$text;
                long j = this.$selection;
                this.label = 1;
                obj = platformSelectionBehaviors.mo968suggestSelectionForLongPressOrDoubleClickpYaCww(charSequence, j, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            TextRange textRange = (TextRange) obj;
            TextFieldSelectionState textFieldSelectionState = this.this$0;
            if (!textFieldSelectionState.isPassword && textRange != null) {
                long j2 = textRange.packedValue;
                if (Intrinsics.areEqual(textFieldSelectionState.getTextFieldState$foundation().getVisualText().getText(), this.$text) && TextRange.m4214equalsimpl0(this.this$0.getTextFieldState$foundation().getVisualText().m813getSelectiond9O1mEE(), this.$selection) && !TextRange.m4214equalsimpl0(j2, this.this$0.getTextFieldState$foundation().getVisualText().m813getSelectiond9O1mEE())) {
                    this.this$0.getTextFieldState$foundation().m888selectCharsIn5zctL8(j2);
                }
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$paste$1, reason: invalid class name and case insensitive filesystem */
    final class C10791 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C10791(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TextFieldSelectionState.this.paste(this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$pasteAsPlainText$1, reason: invalid class name and case insensitive filesystem */
    final class C10801 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C10801(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TextFieldSelectionState.this.pasteAsPlainText(this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$selectionHandleGestures$2, reason: invalid class name and case insensitive filesystem */
    final class C10812 extends SuspendLambda implements Function2 {
        final /* synthetic */ boolean $isStartHandle;
        final /* synthetic */ PointerInputScope $this_selectionHandleGestures;
        private /* synthetic */ Object L$0;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$selectionHandleGestures$2$1, reason: invalid class name */
        final class AnonymousClass1 extends SuspendLambda implements Function2 {
            final /* synthetic */ PointerInputScope $this_selectionHandleGestures;
            int label;
            final /* synthetic */ TextFieldSelectionState this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(TextFieldSelectionState textFieldSelectionState, PointerInputScope pointerInputScope, Continuation continuation) {
                super(2, continuation);
                this.this$0 = textFieldSelectionState;
                this.$this_selectionHandleGestures = pointerInputScope;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass1(this.this$0, this.$this_selectionHandleGestures, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    TextFieldSelectionState textFieldSelectionState = this.this$0;
                    PointerInputScope pointerInputScope = this.$this_selectionHandleGestures;
                    this.label = 1;
                    if (textFieldSelectionState.detectTouchMode(pointerInputScope, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$selectionHandleGestures$2$2, reason: invalid class name and collision with other inner class name */
        final class C00222 extends SuspendLambda implements Function2 {
            final /* synthetic */ boolean $isStartHandle;
            final /* synthetic */ PointerInputScope $this_selectionHandleGestures;
            int label;
            final /* synthetic */ TextFieldSelectionState this$0;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$selectionHandleGestures$2$2$1, reason: invalid class name */
            public final class AnonymousClass1 implements TapOnPosition {
                public /* synthetic */ boolean $isStartHandle;
                public /* synthetic */ TextFieldSelectionState this$0;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C00222(TextFieldSelectionState textFieldSelectionState, PointerInputScope pointerInputScope, Continuation continuation, boolean z) {
                super(2, continuation);
                this.$this_selectionHandleGestures = pointerInputScope;
                this.this$0 = textFieldSelectionState;
                this.$isStartHandle = z;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C00222(this.this$0, this.$this_selectionHandleGestures, continuation, this.$isStartHandle);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C00222) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    PointerInputScope pointerInputScope = this.$this_selectionHandleGestures;
                    TextFieldSelectionState textFieldSelectionState = this.this$0;
                    boolean z = this.$isStartHandle;
                    AnonymousClass1 anonymousClass1 = new AnonymousClass1();
                    anonymousClass1.this$0 = textFieldSelectionState;
                    anonymousClass1.$isStartHandle = z;
                    VarHandle.storeStoreFence();
                    TextFieldSelectionState$$ExternalSyntheticLambda0 textFieldSelectionState$$ExternalSyntheticLambda0 = new TextFieldSelectionState$$ExternalSyntheticLambda0(3);
                    textFieldSelectionState$$ExternalSyntheticLambda0.f$0 = textFieldSelectionState;
                    VarHandle.storeStoreFence();
                    this.label = 1;
                    if (PressDownGestureKt.detectPressDownGesture(pointerInputScope, anonymousClass1, textFieldSelectionState$$ExternalSyntheticLambda0, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$selectionHandleGestures$2$4, reason: invalid class name */
        final class AnonymousClass4 extends SuspendLambda implements Function2 {
            final /* synthetic */ boolean $isStartHandle;
            final /* synthetic */ PointerInputScope $this_selectionHandleGestures;
            int label;
            final /* synthetic */ TextFieldSelectionState this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass4(TextFieldSelectionState textFieldSelectionState, PointerInputScope pointerInputScope, Continuation continuation, boolean z) {
                super(2, continuation);
                this.this$0 = textFieldSelectionState;
                this.$this_selectionHandleGestures = pointerInputScope;
                this.$isStartHandle = z;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass4(this.this$0, this.$this_selectionHandleGestures, continuation, this.$isStartHandle);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass4) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    TextFieldSelectionState textFieldSelectionState = this.this$0;
                    PointerInputScope pointerInputScope = this.$this_selectionHandleGestures;
                    boolean z = this.$isStartHandle;
                    this.label = 1;
                    if (TextFieldSelectionState.access$detectSelectionHandleDragGestures(textFieldSelectionState, pointerInputScope, z, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C10812(PointerInputScope pointerInputScope, Continuation continuation, boolean z) {
            super(2, continuation);
            this.$this_selectionHandleGestures = pointerInputScope;
            this.$isStartHandle = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C10812 c10812 = TextFieldSelectionState.this.new C10812(this.$this_selectionHandleGestures, continuation, this.$isStartHandle);
            c10812.L$0 = obj;
            return c10812;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C10812) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            CoroutineStart coroutineStart = CoroutineStart.UNDISPATCHED;
            BuildersKt.launch$default(coroutineScope, null, coroutineStart, new AnonymousClass1(TextFieldSelectionState.this, this.$this_selectionHandleGestures, null), 1);
            Job jobLaunch$default = BuildersKt.launch$default(coroutineScope, null, coroutineStart, new C00222(TextFieldSelectionState.this, this.$this_selectionHandleGestures, null, this.$isStartHandle), 1);
            TextFieldSelectionState textFieldSelectionState = TextFieldSelectionState.this;
            TextFieldSelectionState$cursorHandleGestures$2$3$$ExternalSyntheticLambda0 textFieldSelectionState$cursorHandleGestures$2$3$$ExternalSyntheticLambda0 = new TextFieldSelectionState$cursorHandleGestures$2$3$$ExternalSyntheticLambda0(1);
            textFieldSelectionState$cursorHandleGestures$2$3$$ExternalSyntheticLambda0.f$0 = textFieldSelectionState;
            VarHandle.storeStoreFence();
            jobLaunch$default.invokeOnCompletion(textFieldSelectionState$cursorHandleGestures$2$3$$ExternalSyntheticLambda0);
            return BuildersKt.launch$default(coroutineScope, null, coroutineStart, new AnonymousClass4(TextFieldSelectionState.this, this.$this_selectionHandleGestures, null, this.$isStartHandle), 1);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$startToolbarAndHandlesVisibilityObserver$1, reason: invalid class name and case insensitive filesystem */
    final class C10821 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C10821(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TextFieldSelectionState.this.startToolbarAndHandlesVisibilityObserver(this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$startToolbarAndHandlesVisibilityObserver$2, reason: invalid class name and case insensitive filesystem */
    final class C10832 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$startToolbarAndHandlesVisibilityObserver$2$1, reason: invalid class name */
        final class AnonymousClass1 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ TextFieldSelectionState this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(TextFieldSelectionState textFieldSelectionState, Continuation continuation) {
                super(2, continuation);
                this.this$0 = textFieldSelectionState;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass1(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    TextFieldSelectionState textFieldSelectionState = this.this$0;
                    this.label = 1;
                    textFieldSelectionState.getClass();
                    TextFieldSelectionState$$ExternalSyntheticLambda0 textFieldSelectionState$$ExternalSyntheticLambda0 = new TextFieldSelectionState$$ExternalSyntheticLambda0(2);
                    textFieldSelectionState$$ExternalSyntheticLambda0.f$0 = textFieldSelectionState;
                    VarHandle.storeStoreFence();
                    Flow flowDrop = FlowKt.drop(FlowKt.distinctUntilChanged(SnapshotStateKt.snapshotFlow(textFieldSelectionState$$ExternalSyntheticLambda0), TextFieldSelectionState$observeTextChanges$3.INSTANCE), 1);
                    TextFieldSelectionState$observeTextChanges$4 textFieldSelectionState$observeTextChanges$4 = new TextFieldSelectionState$observeTextChanges$4(0);
                    textFieldSelectionState$observeTextChanges$4.this$0 = textFieldSelectionState;
                    VarHandle.storeStoreFence();
                    Object objCollect = flowDrop.collect(textFieldSelectionState$observeTextChanges$4, this);
                    if (objCollect != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        objCollect = Unit.INSTANCE;
                    }
                    if (objCollect == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$startToolbarAndHandlesVisibilityObserver$2$2, reason: invalid class name and collision with other inner class name */
        final class C00232 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ TextFieldSelectionState this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C00232(TextFieldSelectionState textFieldSelectionState, Continuation continuation) {
                super(2, continuation);
                this.this$0 = textFieldSelectionState;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C00232(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C00232) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                int i2 = 1;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    TextFieldSelectionState textFieldSelectionState = this.this$0;
                    this.label = 1;
                    textFieldSelectionState.getClass();
                    TextFieldSelectionState$$ExternalSyntheticLambda0 textFieldSelectionState$$ExternalSyntheticLambda0 = new TextFieldSelectionState$$ExternalSyntheticLambda0(0);
                    textFieldSelectionState$$ExternalSyntheticLambda0.f$0 = textFieldSelectionState;
                    VarHandle.storeStoreFence();
                    Flow flowDistinctUntilChangedBy = FlowKt.distinctUntilChangedBy(SnapshotStateKt.snapshotFlow(textFieldSelectionState$$ExternalSyntheticLambda0), new TextFieldSelectionState$$ExternalSyntheticLambda1());
                    TextFieldSelectionState$observeTextChanges$4 textFieldSelectionState$observeTextChanges$4 = new TextFieldSelectionState$observeTextChanges$4(i2);
                    textFieldSelectionState$observeTextChanges$4.this$0 = textFieldSelectionState;
                    VarHandle.storeStoreFence();
                    Object objCollect = flowDistinctUntilChangedBy.collect(textFieldSelectionState$observeTextChanges$4, this);
                    if (objCollect != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        objCollect = Unit.INSTANCE;
                    }
                    if (objCollect == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }
        }

        public C10832(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C10832 c10832 = TextFieldSelectionState.this.new C10832(continuation);
            c10832.L$0 = obj;
            return c10832;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C10832) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass1(TextFieldSelectionState.this, null), 3);
            return BuildersKt.launch$default(coroutineScope, null, null, new C00232(TextFieldSelectionState.this, null), 3);
        }
    }

    public static Unit $r8$lambda$LbnJ6RDB3rlwZZu7sDNWbfnGOmQ(Ref$LongRef ref$LongRef, TextFieldSelectionState textFieldSelectionState, Ref$LongRef ref$LongRef2, PointerInputChange pointerInputChange, Offset offset) {
        long jM2835plusMKHz9U = Offset.m2835plusMKHz9U(ref$LongRef.element, offset.packedValue);
        ref$LongRef.element = jM2835plusMKHz9U;
        textFieldSelectionState.m912updateHandleDraggingUv8p0NA(Handle.Cursor, Offset.m2835plusMKHz9U(ref$LongRef2.element, jM2835plusMKHz9U));
        if (textFieldSelectionState.m911placeCursorAtNearestOffsetk4lQ0M(textFieldSelectionState.m909getHandleDragPositionF1C5BW0())) {
            pointerInputChange.consume();
            HapticFeedback hapticFeedback = textFieldSelectionState.hapticFeedBack;
            if (hapticFeedback != null) {
                ((PlatformHapticFeedback) hapticFeedback).m3365performHapticFeedbackCdsT49E(HapticFeedbackType.Companion.m3361getTextHandleMove5zf0vsI());
            }
        }
        return Unit.INSTANCE;
    }

    /* renamed from: $r8$lambda$ZvbrjfpnY6zjYBFh9zdRiX-enfg, reason: not valid java name */
    public static Unit m903$r8$lambda$ZvbrjfpnY6zjYBFh9zdRiXenfg(Ref$LongRef ref$LongRef, TextFieldSelectionState textFieldSelectionState, Handle handle, Ref$LongRef ref$LongRef2, boolean z, Offset offset) {
        int iM4204getOffsetForPositionk4lQ0M;
        int iM4204getOffsetForPositionk4lQ0M2;
        ref$LongRef.element = Offset.m2835plusMKHz9U(ref$LongRef.element, offset.packedValue);
        TextLayoutResult layoutResult = textFieldSelectionState.textLayoutState.getLayoutResult();
        if (layoutResult == null) {
            return Unit.INSTANCE;
        }
        textFieldSelectionState.m912updateHandleDraggingUv8p0NA(handle, Offset.m2835plusMKHz9U(ref$LongRef2.element, ref$LongRef.element));
        if (z) {
            iM4204getOffsetForPositionk4lQ0M = layoutResult.m4204getOffsetForPositionk4lQ0M(textFieldSelectionState.m909getHandleDragPositionF1C5BW0());
        } else {
            long jM813getSelectiond9O1mEE = textFieldSelectionState.textFieldState.getVisualText().m813getSelectiond9O1mEE();
            TextRange.Companion companion = TextRange.Companion;
            iM4204getOffsetForPositionk4lQ0M = (int) (jM813getSelectiond9O1mEE >> 32);
        }
        int i = iM4204getOffsetForPositionk4lQ0M;
        if (z) {
            long jM813getSelectiond9O1mEE2 = textFieldSelectionState.textFieldState.getVisualText().m813getSelectiond9O1mEE();
            TextRange.Companion companion2 = TextRange.Companion;
            iM4204getOffsetForPositionk4lQ0M2 = (int) (jM813getSelectiond9O1mEE2 & 4294967295L);
        } else {
            iM4204getOffsetForPositionk4lQ0M2 = layoutResult.m4204getOffsetForPositionk4lQ0M(textFieldSelectionState.m909getHandleDragPositionF1C5BW0());
        }
        int i2 = iM4204getOffsetForPositionk4lQ0M2;
        long jM813getSelectiond9O1mEE3 = textFieldSelectionState.textFieldState.getVisualText().m813getSelectiond9O1mEE();
        long jM913updateSelectionQkiN0lo$foundation = textFieldSelectionState.m913updateSelectionQkiN0lo$foundation(textFieldSelectionState.textFieldState.getVisualText(), i, i2, z, SelectionAdjustment.Companion.getCharacterWithWordAccelerate(), false, false, HapticFeedbackType.m3350boximpl(HapticFeedbackType.Companion.m3361getTextHandleMove5zf0vsI()));
        if (TextRange.m4215getCollapsedimpl(jM813getSelectiond9O1mEE3) || !TextRange.m4215getCollapsedimpl(jM913updateSelectionQkiN0lo$foundation)) {
            textFieldSelectionState.textFieldState.m888selectCharsIn5zctL8(jM913updateSelectionQkiN0lo$foundation);
        }
        return Unit.INSTANCE;
    }

    public static Rect $r8$lambda$jxSVhbxSqwojClui0XKiWfYB4p4(TextFieldSelectionState textFieldSelectionState) {
        LayoutCoordinates textLayoutCoordinates;
        boolean zM4215getCollapsedimpl = TextRange.m4215getCollapsedimpl(textFieldSelectionState.textFieldState.getVisualText().m813getSelectiond9O1mEE());
        if ((!(zM4215getCollapsedimpl && textFieldSelectionState.getTextToolbarState() == TextToolbarState.Cursor) && (zM4215getCollapsedimpl || textFieldSelectionState.getTextToolbarState() != TextToolbarState.Selection)) || textFieldSelectionState.getDraggingHandle() != null || !textFieldSelectionState.isInTouchMode() || (textLayoutCoordinates = textFieldSelectionState.getTextLayoutCoordinates()) == null) {
            return null;
        }
        Rect rectVisibleBounds = SelectionManagerKt.visibleBounds(textLayoutCoordinates);
        Rect rectM2861Recttz77jQw = RectKt.m2861Recttz77jQw(textLayoutCoordinates.mo3831localToRootMKHz9U(rectVisibleBounds.m2856getTopLeftF1C5BW0()), rectVisibleBounds.m2854getSizeNHjbRc());
        Rect contentRect = textFieldSelectionState.getContentRect();
        if (contentRect.overlaps(rectM2861Recttz77jQw)) {
            return contentRect.intersect(rectM2861Recttz77jQw);
        }
        return null;
    }

    public TextFieldSelectionState(TransformedTextFieldState transformedTextFieldState, TextLayoutState textLayoutState, Density density, boolean z, boolean z2, boolean z3, boolean z4, ToolbarRequester toolbarRequester, CoroutineScope coroutineScope, PlatformSelectionBehaviors platformSelectionBehaviors, Clipboard clipboard) {
        this.textFieldState = transformedTextFieldState;
        this.textLayoutState = textLayoutState;
        this.density = density;
        this.isFocused = z3;
        this.isPassword = z4;
        this.toolbarRequester = toolbarRequester;
        this.coroutineScope = coroutineScope;
        this.platformSelectionBehaviors = platformSelectionBehaviors;
        this.clipboard = clipboard;
        this.enabled = z;
        this.readOnly = z2;
        Offset.Companion companion = Offset.Companion;
        this.startTextLayoutPositionInWindow$delegate = SnapshotStateKt.mutableStateOf(Offset.m2828boximpl(companion.m2842getUnspecifiedF1C5BW0()), SnapshotStateKt.structuralEqualityPolicy());
        this.rawHandleDragPosition$delegate = SnapshotStateKt.mutableStateOf(Offset.m2828boximpl(companion.m2842getUnspecifiedF1C5BW0()), SnapshotStateKt.structuralEqualityPolicy());
        this.draggingHandle$delegate = SnapshotStateKt.mutableStateOf(null, SnapshotStateKt.structuralEqualityPolicy());
        this.directDragGestureInitiator$delegate = SnapshotStateKt.mutableStateOf(InputType.None, SnapshotStateKt.structuralEqualityPolicy());
        Boolean bool = Boolean.FALSE;
        this.showCursorHandle$delegate = SnapshotStateKt.mutableStateOf(bool, SnapshotStateKt.structuralEqualityPolicy());
        this.textToolbarState$delegate = SnapshotStateKt.mutableStateOf(TextToolbarState.None, SnapshotStateKt.structuralEqualityPolicy());
        this.textToolbarShown$delegate = SnapshotStateKt.mutableStateOf(bool, SnapshotStateKt.structuralEqualityPolicy());
        this.previousRawDragOffset = -1;
        TextFieldSelectionState$$ExternalSyntheticLambda0 textFieldSelectionState$$ExternalSyntheticLambda0 = new TextFieldSelectionState$$ExternalSyntheticLambda0(1);
        textFieldSelectionState$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.derivedVisibleContentBounds$delegate = SnapshotStateKt.derivedStateOf(textFieldSelectionState$$ExternalSyntheticLambda0);
        this.clipboardPasteState = new ClipboardPasteState(this.clipboard);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object access$detectCursorHandleDragGestures(androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState r8, androidx.compose.ui.input.pointer.PointerInputScope r9, kotlin.coroutines.jvm.internal.ContinuationImpl r10) throws java.lang.Throwable {
        /*
            r8.getClass()
            boolean r0 = r10 instanceof androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$detectCursorHandleDragGestures$1
            if (r0 == 0) goto L17
            r0 = r10
            androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$detectCursorHandleDragGestures$1 r0 = (androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$detectCursorHandleDragGestures$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L17
            int r1 = r1 - r2
            r0.label = r1
        L15:
            r6 = r0
            goto L1d
        L17:
            androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$detectCursorHandleDragGestures$1 r0 = new androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$detectCursorHandleDragGestures$1
            r0.<init>(r8, r10)
            goto L15
        L1d:
            java.lang.Object r10 = r6.result
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r6.label
            r2 = 1
            if (r1 == 0) goto L43
            if (r1 != r2) goto L3c
            java.lang.Object r9 = r6.L$1
            kotlin.jvm.internal.Ref$LongRef r9 = (kotlin.jvm.internal.Ref$LongRef) r9
            java.lang.Object r0 = r6.L$0
            r1 = r0
            kotlin.jvm.internal.Ref$LongRef r1 = (kotlin.jvm.internal.Ref$LongRef) r1
            kotlin.ResultKt.throwOnFailure(r10)     // Catch: java.lang.Throwable -> L38
            goto La9
        L38:
            r0 = move-exception
            r10 = r0
            goto Lb4
        L3c:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r8)
            r8 = 0
            return r8
        L43:
            kotlin.ResultKt.throwOnFailure(r10)
            kotlin.jvm.internal.Ref$LongRef r10 = new kotlin.jvm.internal.Ref$LongRef
            r10.<init>()
            androidx.compose.ui.geometry.Offset$Companion r1 = androidx.compose.ui.geometry.Offset.Companion
            long r3 = r1.m2842getUnspecifiedF1C5BW0()
            r10.element = r3
            kotlin.jvm.internal.Ref$LongRef r7 = new kotlin.jvm.internal.Ref$LongRef
            r7.<init>()
            long r3 = r1.m2842getUnspecifiedF1C5BW0()
            r7.element = r3
            r1 = r2
            androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$$ExternalSyntheticLambda4 r2 = new androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$$ExternalSyntheticLambda4     // Catch: java.lang.Throwable -> Laf
            r2.<init>()     // Catch: java.lang.Throwable -> Laf
            r2.f$0 = r10     // Catch: java.lang.Throwable -> Laf
            r2.f$1 = r8     // Catch: java.lang.Throwable -> Laf
            r2.f$2 = r7     // Catch: java.lang.Throwable -> Laf
            java.lang.invoke.VarHandle.storeStoreFence()     // Catch: java.lang.Throwable -> Laf
            androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$$ExternalSyntheticLambda5 r3 = new androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$$ExternalSyntheticLambda5     // Catch: java.lang.Throwable -> Laf
            r4 = 0
            r3.<init>(r4)     // Catch: java.lang.Throwable -> Laf
            r3.f$0 = r10     // Catch: java.lang.Throwable -> Laf
            r3.f$1 = r7     // Catch: java.lang.Throwable -> Laf
            r3.f$2 = r8     // Catch: java.lang.Throwable -> Laf
            java.lang.invoke.VarHandle.storeStoreFence()     // Catch: java.lang.Throwable -> Laf
            androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$$ExternalSyntheticLambda5 r4 = new androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$$ExternalSyntheticLambda5     // Catch: java.lang.Throwable -> Laf
            r5 = 2
            r4.<init>(r5)     // Catch: java.lang.Throwable -> Laf
            r4.f$0 = r10     // Catch: java.lang.Throwable -> Laf
            r4.f$1 = r7     // Catch: java.lang.Throwable -> Laf
            r4.f$2 = r8     // Catch: java.lang.Throwable -> Laf
            java.lang.invoke.VarHandle.storeStoreFence()     // Catch: java.lang.Throwable -> Laf
            androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$$ExternalSyntheticLambda7 r5 = new androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$$ExternalSyntheticLambda7     // Catch: java.lang.Throwable -> Laf
            r5.<init>()     // Catch: java.lang.Throwable -> Laf
            r5.f$0 = r7     // Catch: java.lang.Throwable -> Laf
            r5.f$1 = r8     // Catch: java.lang.Throwable -> Laf
            r5.f$2 = r10     // Catch: java.lang.Throwable -> Laf
            java.lang.invoke.VarHandle.storeStoreFence()     // Catch: java.lang.Throwable -> Laf
            r6.L$0 = r10     // Catch: java.lang.Throwable -> Laf
            r6.L$1 = r7     // Catch: java.lang.Throwable -> Laf
            r6.label = r1     // Catch: java.lang.Throwable -> Laf
            r1 = r9
            java.lang.Object r9 = androidx.compose.foundation.gestures.DragGestureDetectorKt.detectDragGestures(r1, r2, r3, r4, r5, r6)     // Catch: java.lang.Throwable -> Laf
            if (r9 != r0) goto La7
            return r0
        La7:
            r1 = r10
            r9 = r7
        La9:
            detectCursorHandleDragGestures$onDragStop(r8, r1, r9)
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        Laf:
            r0 = move-exception
            r9 = r0
            r1 = r10
            r10 = r9
            r9 = r7
        Lb4:
            detectCursorHandleDragGestures$onDragStop(r8, r1, r9)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState.access$detectCursorHandleDragGestures(androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState, androidx.compose.ui.input.pointer.PointerInputScope, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:43:? A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object access$detectSelectionHandleDragGestures(androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState r9, androidx.compose.ui.input.pointer.PointerInputScope r10, boolean r11, kotlin.coroutines.jvm.internal.ContinuationImpl r12) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 220
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState.access$detectSelectionHandleDragGestures(androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState, androidx.compose.ui.input.pointer.PointerInputScope, boolean, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public static final Unit access$showTextToolbar(TextFieldSelectionState textFieldSelectionState) {
        TextContextMenuToolbarHandlerNode textContextMenuToolbarHandlerNodeRequireInitialized$foundation = ((ToolbarRequesterImpl) textFieldSelectionState.toolbarRequester).requireInitialized$foundation();
        if (textContextMenuToolbarHandlerNodeRequireInitialized$foundation != null) {
            textContextMenuToolbarHandlerNodeRequireInitialized$foundation.show();
        }
        return Unit.INSTANCE;
    }

    public static final void detectCursorHandleDragGestures$onDragStop(TextFieldSelectionState textFieldSelectionState, Ref$LongRef ref$LongRef, Ref$LongRef ref$LongRef2) {
        if ((ref$LongRef.element & 9223372034707292159L) != 9205357640488583168L) {
            Offset.Companion companion = Offset.Companion;
            ref$LongRef.element = companion.m2842getUnspecifiedF1C5BW0();
            ref$LongRef2.element = companion.m2842getUnspecifiedF1C5BW0();
            textFieldSelectionState.clearHandleDragging();
        }
    }

    public static final void detectSelectionHandleDragGestures$onDragStop(TextFieldSelectionState textFieldSelectionState, Ref$LongRef ref$LongRef, Ref$LongRef ref$LongRef2) {
        if ((ref$LongRef.element & 9223372034707292159L) != 9205357640488583168L) {
            textFieldSelectionState.clearHandleDragging();
            Offset.Companion companion = Offset.Companion;
            ref$LongRef.element = companion.m2842getUnspecifiedF1C5BW0();
            ref$LongRef2.element = companion.m2843getZeroF1C5BW0();
            textFieldSelectionState.previousRawDragOffset = -1;
        }
    }

    private final Rect getContentRect() {
        LayoutCoordinates textLayoutCoordinates = getTextLayoutCoordinates();
        if (textLayoutCoordinates == null) {
            InlineClassHelperKt.throwIllegalStateExceptionForNullCheck("textLayoutCoordinates should not be null.");
            Regex$$ExternalSyntheticBUOutline0.m$1();
            return null;
        }
        TextFieldCharSequence visualText = this.textFieldState.getVisualText();
        if (TextRange.m4215getCollapsedimpl(visualText.m813getSelectiond9O1mEE())) {
            Rect cursorRect = getCursorRect();
            return RectKt.m2861Recttz77jQw(textLayoutCoordinates.mo3831localToRootMKHz9U(cursorRect.m2856getTopLeftF1C5BW0()), cursorRect.m2854getSizeNHjbRc());
        }
        long jMo3831localToRootMKHz9U = textLayoutCoordinates.mo3831localToRootMKHz9U(m910getHandlePositiontuRUvjQ(true));
        long jMo3831localToRootMKHz9U2 = textLayoutCoordinates.mo3831localToRootMKHz9U(m910getHandlePositiontuRUvjQ(false));
        TextLayoutResult layoutResult = this.textLayoutState.getLayoutResult();
        if (layoutResult == null) {
            return Rect.Companion.getZero();
        }
        float top = layoutResult.getCursorRect((int) (visualText.m813getSelectiond9O1mEE() >> 32)).getTop();
        float fIntBitsToFloat = Float.intBitsToFloat((int) (textLayoutCoordinates.mo3831localToRootMKHz9U((Float.floatToRawIntBits(0.0f) << 32) | (Float.floatToRawIntBits(top) & 4294967295L)) & 4294967295L));
        float top2 = layoutResult.getCursorRect((int) (visualText.m813getSelectiond9O1mEE() & 4294967295L)).getTop();
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (textLayoutCoordinates.mo3831localToRootMKHz9U((Float.floatToRawIntBits(0.0f) << 32) | (Float.floatToRawIntBits(top2) & 4294967295L)) & 4294967295L));
        int i = (int) (jMo3831localToRootMKHz9U >> 32);
        int i2 = (int) (jMo3831localToRootMKHz9U2 >> 32);
        return new Rect(Math.min(Float.intBitsToFloat(i), Float.intBitsToFloat(i2)), Math.min(fIntBitsToFloat, fIntBitsToFloat2), Math.max(Float.intBitsToFloat(i), Float.intBitsToFloat(i2)), Math.max(Float.intBitsToFloat((int) (jMo3831localToRootMKHz9U & 4294967295L)), Float.intBitsToFloat((int) (jMo3831localToRootMKHz9U2 & 4294967295L))));
    }

    /* renamed from: getCurrentTextLayoutPositionInWindow-F1C5BW0, reason: not valid java name */
    private final long m904getCurrentTextLayoutPositionInWindowF1C5BW0() {
        LayoutCoordinates textLayoutCoordinates = getTextLayoutCoordinates();
        return textLayoutCoordinates != null ? LayoutCoordinatesKt.positionInWindow(textLayoutCoordinates) : Offset.Companion.m2842getUnspecifiedF1C5BW0();
    }

    /* renamed from: getRawHandleDragPosition-F1C5BW0, reason: not valid java name */
    private final long m905getRawHandleDragPositionF1C5BW0() {
        return ((Offset) this.rawHandleDragPosition$delegate.getValue()).packedValue;
    }

    /* renamed from: getStartTextLayoutPositionInWindow-F1C5BW0, reason: not valid java name */
    private final long m906getStartTextLayoutPositionInWindowF1C5BW0() {
        return ((Offset) this.startTextLayoutPositionInWindow$delegate.getValue()).packedValue;
    }

    private final LayoutCoordinates getTextLayoutCoordinates() {
        LayoutCoordinates textLayoutNodeCoordinates = this.textLayoutState.getTextLayoutNodeCoordinates();
        if (textLayoutNodeCoordinates == null || !textLayoutNodeCoordinates.isAttached$1()) {
            return null;
        }
        return textLayoutNodeCoordinates;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final TextToolbarState getTextToolbarState() {
        return (TextToolbarState) this.textToolbarState$delegate.getValue();
    }

    /* renamed from: setRawHandleDragPosition-k-4lQ0M, reason: not valid java name */
    private final void m907setRawHandleDragPositionk4lQ0M(long j) {
        this.rawHandleDragPosition$delegate.setValue(Offset.m2828boximpl(j));
    }

    /* renamed from: setStartTextLayoutPositionInWindow-k-4lQ0M, reason: not valid java name */
    private final void m908setStartTextLayoutPositionInWindowk4lQ0M(long j) {
        this.startTextLayoutPositionInWindow$delegate.setValue(Offset.m2828boximpl(j));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setTextToolbarState(TextToolbarState textToolbarState) {
        this.textToolbarState$delegate.setValue(textToolbarState);
    }

    public final void autofill() {
        Function0 function0 = this.requestAutofillAction;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public final Rect calculateCursorRect(TextLayoutResult textLayoutResult, TextFieldCharSequence textFieldCharSequence) {
        if (!TextRange.m4215getCollapsedimpl(textFieldCharSequence.m813getSelectiond9O1mEE())) {
            return Rect.Companion.getZero();
        }
        Rect cursorRect = textLayoutResult.getCursorRect((int) (textFieldCharSequence.m813getSelectiond9O1mEE() >> 32));
        float fFloor = (float) Math.floor(this.density.mo239toPx0680j_4(TextFieldCursor_androidKt.getDefaultCursorThickness()));
        if (fFloor < 1.0f) {
            fFloor = 1.0f;
        }
        float left = textLayoutResult.getLayoutInput().getLayoutDirection() == LayoutDirection.Ltr ? (fFloor / 2.0f) + cursorRect.getLeft() : cursorRect.getRight() - (fFloor / 2.0f);
        float f = fFloor / 2.0f;
        float fM4205getSizeYbymL2g = ((int) (textLayoutResult.m4205getSizeYbymL2g() >> 32)) - f;
        if (left > fM4205getSizeYbymL2g) {
            left = fM4205getSizeYbymL2g;
        }
        if (left < f) {
            left = f;
        }
        float fFloor2 = ((int) fFloor) % 2 == 1 ? ((float) Math.floor(left)) + 0.5f : (float) Math.rint(left);
        return new Rect(fFloor2 - f, cursorRect.getTop(), fFloor2 + f, cursorRect.getBottom());
    }

    public final boolean canShowAutofillMenuItem() {
        return getEditable$foundation() && TextRange.m4215getCollapsedimpl(this.textFieldState.getVisualText().m813getSelectiond9O1mEE());
    }

    public final boolean canShowCopyMenuItem() {
        return (TextRange.m4215getCollapsedimpl(getTextFieldState$foundation().getVisualText().m813getSelectiond9O1mEE()) || this.isPassword || !ClipboardUtils_androidKt.isWriteSupported(this.clipboard)) ? false : true;
    }

    public final boolean canShowCutMenuItem() {
        return !TextRange.m4215getCollapsedimpl(getTextFieldState$foundation().getVisualText().m813getSelectiond9O1mEE()) && getEditable$foundation() && !this.isPassword && ClipboardUtils_androidKt.isWriteSupported(this.clipboard);
    }

    public final boolean canShowPasteMenuItem() {
        if (getEditable$foundation() && ClipboardUtils_androidKt.isReadSupported(this.clipboard)) {
            if (this.clipboardPasteState.getHasText()) {
                return true;
            }
            Function0 function0 = this.receiveContentConfiguration;
            if ((function0 != null ? (ReceiveContentConfiguration) function0.invoke() : null) != null && this.clipboardPasteState.getHasClip()) {
                return true;
            }
        }
        return false;
    }

    public final boolean canShowSelectAllMenuItem() {
        return TextRange.m4216getLengthimpl(this.textFieldState.getVisualText().m813getSelectiond9O1mEE()) != this.textFieldState.getVisualText().getLength();
    }

    public final void clearHandleDragging() {
        setDraggingHandle(null);
        Offset.Companion companion = Offset.Companion;
        m907setRawHandleDragPositionk4lQ0M(companion.m2842getUnspecifiedF1C5BW0());
        m908setStartTextLayoutPositionInWindowk4lQ0M(companion.m2842getUnspecifiedF1C5BW0());
    }

    public final Object copy(boolean z, Continuation continuation) {
        Object clipEntry;
        AnnotatedString annotatedStringCopyWithResult$foundation = copyWithResult$foundation(z);
        return (annotatedStringCopyWithResult$foundation != null && (clipEntry = this.clipboard.setClipEntry(ClipboardUtils_androidKt.toClipEntry(annotatedStringCopyWithResult$foundation), continuation)) == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) ? clipEntry : Unit.INSTANCE;
    }

    public final AnnotatedString copyWithResult$foundation(boolean z) {
        if (TextRange.m4215getCollapsedimpl(getTextFieldState$foundation().getVisualText().m813getSelectiond9O1mEE()) || this.isPassword) {
            return null;
        }
        AnnotatedString annotatedString = new AnnotatedString(TextFieldCharSequenceKt.getSelectedText(this.textFieldState.getVisualText()).toString());
        if (z) {
            this.textFieldState.collapseSelectionToMax();
        }
        return annotatedString;
    }

    public final Object cursorHandleGestures(PointerInputScope pointerInputScope, Continuation continuation) {
        Object objCoroutineScope = CoroutineScopeKt.coroutineScope(new AnonymousClass2(pointerInputScope, null), continuation);
        return objCoroutineScope == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCoroutineScope : Unit.INSTANCE;
    }

    public final Object cut(Continuation continuation) {
        Object clipEntry;
        AnnotatedString annotatedStringCutWithResult = cutWithResult();
        return (annotatedStringCutWithResult != null && (clipEntry = this.clipboard.setClipEntry(ClipboardUtils_androidKt.toClipEntry(annotatedStringCutWithResult), continuation)) == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) ? clipEntry : Unit.INSTANCE;
    }

    public final AnnotatedString cutWithResult() {
        if (TextRange.m4215getCollapsedimpl(getTextFieldState$foundation().getVisualText().m813getSelectiond9O1mEE()) || !getEditable$foundation() || this.isPassword) {
            return null;
        }
        AnnotatedString annotatedString = new AnnotatedString(TextFieldCharSequenceKt.getSelectedText(this.textFieldState.getVisualText()).toString());
        this.textFieldState.deleteSelectedText();
        return annotatedString;
    }

    public final void deselect() {
        if (!TextRange.m4215getCollapsedimpl(this.textFieldState.getVisualText().m813getSelectiond9O1mEE())) {
            this.textFieldState.collapseSelectionToEnd();
        }
        setShowCursorHandle(false);
        updateTextToolbarState(TextToolbarState.None);
    }

    public final Object detectTextFieldTapGestures(PointerInputScope pointerInputScope, MutableInteractionSource mutableInteractionSource, Function0 function0, Function0 function02, Continuation continuation) {
        Object objDetectTextFieldTapGestures = TextFieldSelectionState_androidKt.detectTextFieldTapGestures(this, pointerInputScope, mutableInteractionSource, function0, function02, continuation);
        return objDetectTextFieldTapGestures == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDetectTextFieldTapGestures : Unit.INSTANCE;
    }

    public final Object detectTouchMode(PointerInputScope pointerInputScope, Continuation continuation) {
        Object objAwaitPointerEventScope = pointerInputScope.awaitPointerEventScope(new C10782(null), continuation);
        return objAwaitPointerEventScope == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objAwaitPointerEventScope : Unit.INSTANCE;
    }

    public final void dispose() {
        hideTextToolbar();
        this.hapticFeedBack = null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x0067, code lost:
    
        if (r4 != false) goto L34;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final androidx.compose.foundation.text.input.internal.selection.TextFieldHandleState getCursorHandleState$foundation(boolean r14) {
        /*
            r13 = this;
            androidx.compose.foundation.text.input.internal.TransformedTextFieldState r0 = r13.textFieldState
            androidx.compose.foundation.text.input.TextFieldCharSequence r0 = r0.getVisualText()
            boolean r1 = r13.getShowCursorHandle()
            androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$InputType r2 = r13.getDirectDragGestureInitiator()
            androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$InputType r3 = androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState.InputType.None
            r4 = 0
            if (r2 != r3) goto L15
            r2 = 1
            goto L16
        L15:
            r2 = r4
        L16:
            androidx.compose.foundation.text.Handle r3 = r13.getDraggingHandle()
            if (r1 == 0) goto L8e
            if (r2 == 0) goto L8e
            long r1 = r0.m813getSelectiond9O1mEE()
            boolean r1 = androidx.compose.ui.text.TextRange.m4215getCollapsedimpl(r1)
            if (r1 == 0) goto L8e
            boolean r1 = r0.shouldShowSelection()
            if (r1 == 0) goto L8e
            int r0 = r0.getLength()
            if (r0 <= 0) goto L8e
            androidx.compose.foundation.text.Handle r0 = androidx.compose.foundation.text.Handle.Cursor
            if (r3 == r0) goto L70
            androidx.compose.runtime.snapshots.Snapshot$Companion r1 = androidx.compose.runtime.snapshots.Snapshot.Companion
            androidx.compose.runtime.snapshots.Snapshot r2 = r1.getCurrentThreadSnapshot()
            if (r2 == 0) goto L46
            kotlin.jvm.functions.Function1 r0 = r2.getReadObserver()
        L44:
            r3 = r0
            goto L48
        L46:
            r0 = 0
            goto L44
        L48:
            androidx.compose.runtime.snapshots.Snapshot r5 = r1.makeCurrentNonObservable(r2)
            androidx.compose.ui.geometry.Rect r0 = r13.getCursorRect()     // Catch: java.lang.Throwable -> L6a
            long r6 = r0.m2848getBottomCenterF1C5BW0()     // Catch: java.lang.Throwable -> L6a
            r1.restoreNonObservable(r2, r5, r3)
            androidx.compose.ui.layout.LayoutCoordinates r0 = r13.getTextLayoutCoordinates()
            if (r0 == 0) goto L67
            androidx.compose.ui.geometry.Rect r0 = androidx.compose.foundation.text.selection.SelectionManagerKt.visibleBounds(r0)
            if (r0 == 0) goto L67
            boolean r4 = androidx.compose.foundation.text.selection.SelectionManagerKt.m1000containsInclusiveUv8p0NA(r0, r6)
        L67:
            if (r4 == 0) goto L8e
            goto L70
        L6a:
            r0 = move-exception
            r13 = r0
            r1.restoreNonObservable(r2, r5, r3)
            throw r13
        L70:
            androidx.compose.foundation.text.input.internal.selection.TextFieldHandleState r6 = new androidx.compose.foundation.text.input.internal.selection.TextFieldHandleState
            if (r14 == 0) goto L7e
            androidx.compose.ui.geometry.Rect r13 = r13.getCursorRect()
            long r13 = r13.m2848getBottomCenterF1C5BW0()
        L7c:
            r8 = r13
            goto L85
        L7e:
            androidx.compose.ui.geometry.Offset$Companion r13 = androidx.compose.ui.geometry.Offset.Companion
            long r13 = r13.m2842getUnspecifiedF1C5BW0()
            goto L7c
        L85:
            androidx.compose.ui.text.style.ResolvedTextDirection r11 = androidx.compose.ui.text.style.ResolvedTextDirection.Ltr
            r12 = 0
            r7 = 1
            r10 = 0
            r6.<init>(r7, r8, r10, r11, r12)
            return r6
        L8e:
            androidx.compose.foundation.text.input.internal.selection.TextFieldHandleState$Companion r13 = androidx.compose.foundation.text.input.internal.selection.TextFieldHandleState.Companion
            androidx.compose.foundation.text.input.internal.selection.TextFieldHandleState r13 = r13.getHidden()
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState.getCursorHandleState$foundation(boolean):androidx.compose.foundation.text.input.internal.selection.TextFieldHandleState");
    }

    public final Rect getCursorRect() {
        TextLayoutResult layoutResult = this.textLayoutState.getLayoutResult();
        return layoutResult == null ? Rect.Companion.getZero() : calculateCursorRect(layoutResult, this.textFieldState.getVisualText());
    }

    public final Rect getDerivedVisibleContentBounds$foundation() {
        return (Rect) this.derivedVisibleContentBounds$delegate.getValue();
    }

    public final InputType getDirectDragGestureInitiator() {
        return (InputType) this.directDragGestureInitiator$delegate.getValue();
    }

    public final Handle getDraggingHandle() {
        return (Handle) this.draggingHandle$delegate.getValue();
    }

    public final boolean getEditable$foundation() {
        return this.enabled && !this.readOnly;
    }

    public final boolean getEnabled() {
        return this.enabled;
    }

    public final Rect getFocusRect() {
        Rect bounds;
        TextLayoutResult layoutResult = this.textLayoutState.getLayoutResult();
        if (layoutResult == null) {
            return Rect.Companion.getZero();
        }
        if (!this.isFocused) {
            return FocusProperties.Companion.getUnsetFocusRect();
        }
        TextFieldCharSequence visualText = this.textFieldState.getVisualText();
        if (TextRange.m4215getCollapsedimpl(visualText.m813getSelectiond9O1mEE())) {
            bounds = calculateCursorRect(layoutResult, visualText);
        } else if (TextRange.m4215getCollapsedimpl(visualText.m813getSelectiond9O1mEE())) {
            bounds = Rect.Companion.getZero();
        } else {
            int lineForOffset = layoutResult.getLineForOffset((int) (visualText.m813getSelectiond9O1mEE() >> 32));
            int lineForOffset2 = layoutResult.getLineForOffset((int) (visualText.m813getSelectiond9O1mEE() & 4294967295L));
            if (lineForOffset == lineForOffset2) {
                float horizontalPosition = layoutResult.getHorizontalPosition((int) (visualText.m813getSelectiond9O1mEE() >> 32), true);
                float horizontalPosition2 = layoutResult.getHorizontalPosition((int) (visualText.m813getSelectiond9O1mEE() & 4294967295L), true);
                bounds = new Rect(Math.min(horizontalPosition, horizontalPosition2), layoutResult.getLineTop(lineForOffset), Math.max(horizontalPosition, horizontalPosition2), layoutResult.getLineBottom(lineForOffset2));
            } else {
                bounds = layoutResult.getPathForRange(TextRange.m4218getMinimpl(visualText.m813getSelectiond9O1mEE()), TextRange.m4217getMaximpl(visualText.m813getSelectiond9O1mEE())).getBounds();
            }
        }
        return TextLayoutStateKt.fromTextLayoutToDecoration(this.textLayoutState, bounds);
    }

    /* renamed from: getHandleDragPosition-F1C5BW0, reason: not valid java name */
    public final long m909getHandleDragPositionF1C5BW0() {
        return (m905getRawHandleDragPositionF1C5BW0() & 9223372034707292159L) == 9205357640488583168L ? Offset.Companion.m2842getUnspecifiedF1C5BW0() : (m906getStartTextLayoutPositionInWindowF1C5BW0() & 9223372034707292159L) == 9205357640488583168L ? TextLayoutStateKt.m878fromDecorationToTextLayoutUv8p0NA(this.textLayoutState, m905getRawHandleDragPositionF1C5BW0()) : Offset.m2835plusMKHz9U(m905getRawHandleDragPositionF1C5BW0(), Offset.m2834minusMKHz9U(m906getStartTextLayoutPositionInWindowF1C5BW0(), m904getCurrentTextLayoutPositionInWindowF1C5BW0()));
    }

    /* renamed from: getHandlePosition-tuRUvjQ, reason: not valid java name */
    public final long m910getHandlePositiontuRUvjQ(boolean z) {
        long j;
        TextLayoutResult layoutResult = this.textLayoutState.getLayoutResult();
        if (layoutResult == null) {
            return Offset.Companion.m2843getZeroF1C5BW0();
        }
        long jM813getSelectiond9O1mEE = this.textFieldState.getVisualText().m813getSelectiond9O1mEE();
        if (z) {
            TextRange.Companion companion = TextRange.Companion;
            j = jM813getSelectiond9O1mEE >> 32;
        } else {
            TextRange.Companion companion2 = TextRange.Companion;
            j = 4294967295L & jM813getSelectiond9O1mEE;
        }
        return TextSelectionDelegateKt.getSelectionHandleCoordinates(layoutResult, (int) j, z, TextRange.m4219getReversedimpl(jM813getSelectiond9O1mEE));
    }

    public final HapticFeedback getHapticFeedBack() {
        return this.hapticFeedBack;
    }

    public final PlatformSelectionBehaviors getPlatformSelectionBehaviors$foundation() {
        return this.platformSelectionBehaviors;
    }

    public final PressInteraction.Press getPressInteraction() {
        return this.pressInteraction;
    }

    public final boolean getReadOnly() {
        return this.readOnly;
    }

    public final Function0 getReceiveContentConfiguration() {
        return this.receiveContentConfiguration;
    }

    public final Function0 getRequestAutofillAction() {
        return this.requestAutofillAction;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0054, code lost:
    
        if (((r1 == null || (r1 = androidx.compose.foundation.text.selection.SelectionManagerKt.visibleBounds(r1)) == null) ? false : androidx.compose.foundation.text.selection.SelectionManagerKt.m1000containsInclusiveUv8p0NA(r1, r5)) != false) goto L25;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final androidx.compose.foundation.text.input.internal.selection.TextFieldHandleState getSelectionHandleState$foundation(boolean r19, boolean r20) {
        /*
            r18 = this;
            r0 = r18
            if (r19 == 0) goto L7
            androidx.compose.foundation.text.Handle r1 = androidx.compose.foundation.text.Handle.SelectionStart
            goto L9
        L7:
            androidx.compose.foundation.text.Handle r1 = androidx.compose.foundation.text.Handle.SelectionEnd
        L9:
            androidx.compose.foundation.text.input.internal.TextLayoutState r2 = r0.textLayoutState
            androidx.compose.ui.text.TextLayoutResult r2 = r2.getLayoutResult()
            if (r2 != 0) goto L18
            androidx.compose.foundation.text.input.internal.selection.TextFieldHandleState$Companion r0 = androidx.compose.foundation.text.input.internal.selection.TextFieldHandleState.Companion
            androidx.compose.foundation.text.input.internal.selection.TextFieldHandleState r0 = r0.getHidden()
            return r0
        L18:
            androidx.compose.foundation.text.input.internal.TransformedTextFieldState r3 = r0.textFieldState
            androidx.compose.foundation.text.input.TextFieldCharSequence r3 = r3.getVisualText()
            long r3 = r3.m813getSelectiond9O1mEE()
            boolean r5 = androidx.compose.ui.text.TextRange.m4215getCollapsedimpl(r3)
            if (r5 == 0) goto L2f
            androidx.compose.foundation.text.input.internal.selection.TextFieldHandleState$Companion r0 = androidx.compose.foundation.text.input.internal.selection.TextFieldHandleState.Companion
            androidx.compose.foundation.text.input.internal.selection.TextFieldHandleState r0 = r0.getHidden()
            return r0
        L2f:
            long r5 = r18.m910getHandlePositiontuRUvjQ(r19)
            androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$InputType r7 = r0.getDirectDragGestureInitiator()
            androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$InputType r8 = androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState.InputType.None
            if (r7 != r8) goto Lb6
            androidx.compose.foundation.text.Handle r7 = r0.getDraggingHandle()
            r8 = 0
            if (r7 == r1) goto L56
            androidx.compose.ui.layout.LayoutCoordinates r1 = r0.getTextLayoutCoordinates()
            if (r1 == 0) goto L53
            androidx.compose.ui.geometry.Rect r1 = androidx.compose.foundation.text.selection.SelectionManagerKt.visibleBounds(r1)
            if (r1 == 0) goto L53
            boolean r1 = androidx.compose.foundation.text.selection.SelectionManagerKt.m1000containsInclusiveUv8p0NA(r1, r5)
            goto L54
        L53:
            r1 = r8
        L54:
            if (r1 == 0) goto Lb6
        L56:
            androidx.compose.foundation.text.input.internal.TransformedTextFieldState r1 = r0.textFieldState
            androidx.compose.foundation.text.input.TextFieldCharSequence r1 = r1.getVisualText()
            boolean r1 = r1.shouldShowSelection()
            if (r1 != 0) goto L69
            androidx.compose.foundation.text.input.internal.selection.TextFieldHandleState$Companion r0 = androidx.compose.foundation.text.input.internal.selection.TextFieldHandleState.Companion
            androidx.compose.foundation.text.input.internal.selection.TextFieldHandleState r0 = r0.getHidden()
            return r0
        L69:
            r9 = 4294967295(0xffffffff, double:2.1219957905E-314)
            r1 = 32
            if (r19 == 0) goto L76
            long r7 = r3 >> r1
            int r7 = (int) r7
            goto L7f
        L76:
            long r11 = r3 & r9
            int r7 = (int) r11
            int r7 = r7 + (-1)
            int r7 = java.lang.Math.max(r7, r8)
        L7f:
            androidx.compose.ui.text.style.ResolvedTextDirection r16 = r2.getBidiRunDirection(r7)
            boolean r17 = androidx.compose.ui.text.TextRange.m4219getReversedimpl(r3)
            if (r20 == 0) goto L9b
            androidx.compose.ui.layout.LayoutCoordinates r0 = r0.getTextLayoutCoordinates()
            if (r0 == 0) goto L99
            androidx.compose.ui.geometry.Rect r0 = androidx.compose.foundation.text.selection.SelectionManagerKt.visibleBounds(r0)
            if (r0 == 0) goto L99
            long r5 = androidx.compose.foundation.text.input.internal.TextLayoutStateKt.m877coerceIn3MmeM6k(r5, r0)
        L99:
            r13 = r5
            goto La2
        L9b:
            androidx.compose.ui.geometry.Offset$Companion r0 = androidx.compose.ui.geometry.Offset.Companion
            long r5 = r0.m2842getUnspecifiedF1C5BW0()
            goto L99
        La2:
            if (r19 == 0) goto La8
            long r0 = r3 >> r1
        La6:
            int r0 = (int) r0
            goto Lab
        La8:
            long r0 = r3 & r9
            goto La6
        Lab:
            androidx.compose.foundation.text.input.internal.selection.TextFieldHandleState r11 = new androidx.compose.foundation.text.input.internal.selection.TextFieldHandleState
            r12 = 1
            float r15 = androidx.compose.foundation.text.TextLayoutHelperKt.getLineHeight(r2, r0)
            r11.<init>(r12, r13, r15, r16, r17)
            return r11
        Lb6:
            androidx.compose.foundation.text.input.internal.selection.TextFieldHandleState$Companion r0 = androidx.compose.foundation.text.input.internal.selection.TextFieldHandleState.Companion
            androidx.compose.foundation.text.input.internal.selection.TextFieldHandleState r0 = r0.getHidden()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState.getSelectionHandleState$foundation(boolean, boolean):androidx.compose.foundation.text.input.internal.selection.TextFieldHandleState");
    }

    public final boolean getShowCursorHandle() {
        return ((Boolean) this.showCursorHandle$delegate.getValue()).booleanValue();
    }

    public final TransformedTextFieldState getTextFieldState$foundation() {
        return this.textFieldState;
    }

    public final TextLayoutState getTextLayoutState$foundation() {
        return this.textLayoutState;
    }

    public final boolean getTextToolbarShown() {
        return ((Boolean) this.textToolbarShown$delegate.getValue()).booleanValue();
    }

    public final void hideTextToolbar() {
        TextContextMenuToolbarHandlerNode toolbarHandlerNode$foundation = ((ToolbarRequesterImpl) this.toolbarRequester).getToolbarHandlerNode$foundation();
        if (toolbarHandlerNode$foundation != null) {
            toolbarHandlerNode$foundation.hide();
        }
    }

    public final boolean isInTouchMode() {
        return ((Boolean) this.isInTouchMode$delegate.getValue()).booleanValue();
    }

    public final void markStartContentVisibleOffset() {
        m908setStartTextLayoutPositionInWindowk4lQ0M(m904getCurrentTextLayoutPositionInWindowF1C5BW0());
    }

    public final void maybeSuggestSelectionRange() {
        PlatformSelectionBehaviors platformSelectionBehaviors = this.platformSelectionBehaviors;
        if (platformSelectionBehaviors == null) {
            return;
        }
        CharSequence text = this.textFieldState.getVisualText().getText();
        long jM813getSelectiond9O1mEE = this.textFieldState.getVisualText().m813getSelectiond9O1mEE();
        if (text.length() <= 0 || TextRange.m4215getCollapsedimpl(jM813getSelectiond9O1mEE)) {
            return;
        }
        BuildersKt.launch$default(this.coroutineScope, null, CoroutineStart.UNDISPATCHED, new AnonymousClass1(platformSelectionBehaviors, text, jM813getSelectiond9O1mEE, this, null), 1);
    }

    public final void onPasteEvent$foundation(AnnotatedString annotatedString) {
        if (getEditable$foundation()) {
            TransformedTextFieldState transformedTextFieldState = this.textFieldState;
            String text = annotatedString.getText();
            TextFieldEditUndoBehavior textFieldEditUndoBehavior = TextFieldEditUndoBehavior.MergeIfPossible;
            TransformedTextFieldState.replaceSelectedText$default(transformedTextFieldState, text, false, 10);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x006c, code lost:
    
        if (pasteAsPlainText(r0) == r1) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0084, code lost:
    
        if (pasteAsPlainText(r0) == r1) goto L37;
     */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object paste(kotlin.coroutines.Continuation r8) {
        /*
            r7 = this;
            boolean r0 = r8 instanceof androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState.C10791
            if (r0 == 0) goto L13
            r0 = r8
            androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$paste$1 r0 = (androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState.C10791) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$paste$1 r0 = new androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$paste$1
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 3
            r5 = 2
            r6 = 1
            if (r2 == 0) goto L42
            if (r2 == r6) goto L3e
            if (r2 == r5) goto L36
            if (r2 != r4) goto L30
            kotlin.ResultKt.throwOnFailure(r8)
            goto L6f
        L30:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r7)
            return r3
        L36:
            java.lang.Object r2 = r0.L$0
            androidx.compose.foundation.content.internal.ReceiveContentConfiguration r2 = (androidx.compose.foundation.content.internal.ReceiveContentConfiguration) r2
            kotlin.ResultKt.throwOnFailure(r8)
            goto L60
        L3e:
            kotlin.ResultKt.throwOnFailure(r8)
            goto L87
        L42:
            kotlin.ResultKt.throwOnFailure(r8)
            kotlin.jvm.functions.Function0 r8 = r7.receiveContentConfiguration
            if (r8 == 0) goto L7e
            java.lang.Object r8 = r8.invoke()
            r2 = r8
            androidx.compose.foundation.content.internal.ReceiveContentConfiguration r2 = (androidx.compose.foundation.content.internal.ReceiveContentConfiguration) r2
            if (r2 != 0) goto L53
            goto L7e
        L53:
            androidx.compose.ui.platform.Clipboard r8 = r7.clipboard
            r0.L$0 = r2
            r0.label = r5
            java.lang.Object r8 = r8.getClipEntry(r0)
            if (r8 != r1) goto L60
            goto L86
        L60:
            androidx.compose.ui.platform.ClipEntry r8 = (androidx.compose.ui.platform.ClipEntry) r8
            if (r8 != 0) goto L72
            r0.L$0 = r3
            r0.label = r4
            java.lang.Object r7 = r7.pasteAsPlainText(r0)
            if (r7 != r1) goto L6f
            goto L86
        L6f:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        L72:
            r8.getClipMetadata()
            r2.getReceiveContentListener()
            androidx.compose.foundation.content.TransferableContent$Source$Companion r7 = androidx.compose.foundation.content.TransferableContent.Source.Companion
            r7.m202getClipboardkB6V9T0()
            throw r3
        L7e:
            r0.label = r6
            java.lang.Object r7 = r7.pasteAsPlainText(r0)
            if (r7 != r1) goto L87
        L86:
            return r1
        L87:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState.paste(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x004f, code lost:
    
        if (r6 == r1) goto L23;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object pasteAsPlainText(kotlin.coroutines.jvm.internal.ContinuationImpl r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState.C10801
            if (r0 == 0) goto L13
            r0 = r6
            androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$pasteAsPlainText$1 r0 = (androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState.C10801) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$pasteAsPlainText$1 r0 = new androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$pasteAsPlainText$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L37
            if (r2 == r4) goto L33
            if (r2 != r3) goto L2c
            kotlin.ResultKt.throwOnFailure(r6)
            goto L52
        L2c:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r5)
            r5 = 0
            return r5
        L33:
            kotlin.ResultKt.throwOnFailure(r6)
            goto L45
        L37:
            kotlin.ResultKt.throwOnFailure(r6)
            androidx.compose.ui.platform.Clipboard r6 = r5.clipboard
            r0.label = r4
            java.lang.Object r6 = r6.getClipEntry(r0)
            if (r6 != r1) goto L45
            goto L51
        L45:
            androidx.compose.ui.platform.ClipEntry r6 = (androidx.compose.ui.platform.ClipEntry) r6
            if (r6 == 0) goto L64
            r0.label = r3
            java.lang.Object r6 = androidx.compose.foundation.internal.ClipboardUtils_androidKt.readText(r6, r0)
            if (r6 != r1) goto L52
        L51:
            return r1
        L52:
            java.lang.String r6 = (java.lang.String) r6
            if (r6 != 0) goto L57
            goto L64
        L57:
            androidx.compose.foundation.text.input.internal.TransformedTextFieldState r5 = r5.textFieldState
            androidx.compose.foundation.text.input.internal.undo.TextFieldEditUndoBehavior r0 = androidx.compose.foundation.text.input.internal.undo.TextFieldEditUndoBehavior.MergeIfPossible
            r0 = 0
            r1 = 10
            androidx.compose.foundation.text.input.internal.TransformedTextFieldState.replaceSelectedText$default(r5, r6, r0, r1)
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        L64:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState.pasteAsPlainText(kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x00c9 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00df  */
    /* renamed from: placeCursorAtNearestOffset-k-4lQ0M, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean m911placeCursorAtNearestOffsetk4lQ0M(long r18) {
        /*
            Method dump skipped, instructions count: 229
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState.m911placeCursorAtNearestOffsetk4lQ0M(long):boolean");
    }

    public final void selectAll() {
        this.textFieldState.selectAll();
    }

    public final Object selectionHandleGestures(PointerInputScope pointerInputScope, boolean z, Continuation continuation) {
        Object objCoroutineScope = CoroutineScopeKt.coroutineScope(new C10812(pointerInputScope, null, z), continuation);
        return objCoroutineScope == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCoroutineScope : Unit.INSTANCE;
    }

    public final void setDirectDragGestureInitiator(InputType inputType) {
        this.directDragGestureInitiator$delegate.setValue(inputType);
    }

    public final void setDraggingHandle(Handle handle) {
        this.draggingHandle$delegate.setValue(handle);
    }

    public final void setFocused(boolean z) {
        this.isFocused = z;
    }

    public final void setHapticFeedBack(HapticFeedback hapticFeedback) {
        this.hapticFeedBack = hapticFeedback;
    }

    public final void setInTouchMode(boolean z) {
        this.isInTouchMode$delegate.setValue(Boolean.valueOf(z));
    }

    public final void setPressInteraction(PressInteraction.Press press) {
        this.pressInteraction = press;
    }

    public final void setReceiveContentConfiguration(Function0 function0) {
        this.receiveContentConfiguration = function0;
    }

    public final void setRequestAutofillAction(Function0 function0) {
        this.requestAutofillAction = function0;
    }

    public final void setShowCursorHandle(boolean z) {
        this.showCursorHandle$delegate.setValue(Boolean.valueOf(z));
    }

    public final void setTextToolbarShown$foundation(boolean z) {
        this.textToolbarShown$delegate.setValue(Boolean.valueOf(z));
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object startToolbarAndHandlesVisibilityObserver(kotlin.coroutines.Continuation r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState.C10821
            if (r0 == 0) goto L13
            r0 = r7
            androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$startToolbarAndHandlesVisibilityObserver$1 r0 = (androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState.C10821) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$startToolbarAndHandlesVisibilityObserver$1 r0 = new androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$startToolbarAndHandlesVisibilityObserver$1
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 0
            r5 = 1
            if (r2 == 0) goto L33
            if (r2 != r5) goto L2d
            kotlin.ResultKt.throwOnFailure(r7)     // Catch: java.lang.Throwable -> L2b
            goto L44
        L2b:
            r7 = move-exception
            goto L57
        L2d:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r6)
            return r3
        L33:
            kotlin.ResultKt.throwOnFailure(r7)
            androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$startToolbarAndHandlesVisibilityObserver$2 r7 = new androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$startToolbarAndHandlesVisibilityObserver$2     // Catch: java.lang.Throwable -> L2b
            r7.<init>(r3)     // Catch: java.lang.Throwable -> L2b
            r0.label = r5     // Catch: java.lang.Throwable -> L2b
            java.lang.Object r7 = kotlinx.coroutines.CoroutineScopeKt.coroutineScope(r7, r0)     // Catch: java.lang.Throwable -> L2b
            if (r7 != r1) goto L44
            return r1
        L44:
            kotlinx.coroutines.Job r7 = (kotlinx.coroutines.Job) r7     // Catch: java.lang.Throwable -> L2b
            r6.setShowCursorHandle(r4)
            androidx.compose.foundation.text.input.internal.selection.TextToolbarState r7 = r6.getTextToolbarState()
            androidx.compose.foundation.text.input.internal.selection.TextToolbarState r0 = androidx.compose.foundation.text.input.internal.selection.TextToolbarState.None
            if (r7 == r0) goto L54
            r6.hideTextToolbar()
        L54:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        L57:
            r6.setShowCursorHandle(r4)
            androidx.compose.foundation.text.input.internal.selection.TextToolbarState r0 = r6.getTextToolbarState()
            androidx.compose.foundation.text.input.internal.selection.TextToolbarState r1 = androidx.compose.foundation.text.input.internal.selection.TextToolbarState.None
            if (r0 == r1) goto L65
            r6.hideTextToolbar()
        L65:
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState.startToolbarAndHandlesVisibilityObserver(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Object textFieldSelectionGestures(PointerInputScope pointerInputScope, Function0 function0, Continuation continuation) {
        Object objTextFieldSelectionGestures = TextFieldSelectionState_androidKt.textFieldSelectionGestures(this, pointerInputScope, new TextFieldMouseSelectionObserver(function0), new TextFieldTextDragObserver(function0), continuation);
        return objTextFieldSelectionGestures == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objTextFieldSelectionGestures : Unit.INSTANCE;
    }

    public final void update(HapticFeedback hapticFeedback, Clipboard clipboard, TextToolbarHandler textToolbarHandler, Density density, boolean z, boolean z2, boolean z3) {
        if (!z) {
            hideTextToolbar();
        }
        this.hapticFeedBack = hapticFeedback;
        this.clipboard = clipboard;
        this.textToolbarHandler = textToolbarHandler;
        this.density = density;
        this.enabled = z;
        this.readOnly = z2;
        this.isPassword = z3;
    }

    public final Object updateClipboardEntry(Continuation continuation) {
        Object objUpdate = this.clipboardPasteState.update(continuation);
        return objUpdate == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objUpdate : Unit.INSTANCE;
    }

    /* renamed from: updateHandleDragging-Uv8p0NA, reason: not valid java name */
    public final void m912updateHandleDraggingUv8p0NA(Handle handle, long j) {
        setDraggingHandle(handle);
        m907setRawHandleDragPositionk4lQ0M(j);
    }

    /* renamed from: updateSelection-QkiN0lo$foundation, reason: not valid java name */
    public final long m913updateSelectionQkiN0lo$foundation(TextFieldCharSequence textFieldCharSequence, int i, int i2, boolean z, SelectionAdjustment selectionAdjustment, boolean z2, boolean z3, HapticFeedbackType hapticFeedbackType) {
        long jTextRange;
        HapticFeedback hapticFeedback;
        TextRange textRangeM4211boximpl = TextRange.m4211boximpl(textFieldCharSequence.m813getSelectiond9O1mEE());
        long j = textRangeM4211boximpl.packedValue;
        if (z3 || (!z2 && TextRange.m4215getCollapsedimpl(j))) {
            textRangeM4211boximpl = null;
        }
        TextLayoutResult layoutResult = this.textLayoutState.getLayoutResult();
        if (layoutResult == null) {
            jTextRange = TextRange.Companion.m4221getZerod9O1mEE();
        } else if (textRangeM4211boximpl == null && Intrinsics.areEqual(selectionAdjustment, SelectionAdjustment.Companion.getCharacter())) {
            jTextRange = TextRangeKt.TextRange(i, i2);
        } else {
            SelectionLayout selectionLayoutM979getTextFieldSelectionLayoutRcvTLA = SelectionLayoutKt.m979getTextFieldSelectionLayoutRcvTLA(layoutResult, i, i2, this.previousRawDragOffset, textRangeM4211boximpl != null ? textRangeM4211boximpl.packedValue : TextRange.Companion.m4221getZerod9O1mEE(), textRangeM4211boximpl == null, z);
            if (textRangeM4211boximpl == null || selectionLayoutM979getTextFieldSelectionLayoutRcvTLA.shouldRecomputeSelection(this.previousSelectionLayout)) {
                long jM973toTextRanged9O1mEE = selectionAdjustment.adjust(selectionLayoutM979getTextFieldSelectionLayoutRcvTLA).m973toTextRanged9O1mEE();
                this.previousSelectionLayout = selectionLayoutM979getTextFieldSelectionLayoutRcvTLA;
                if (!z) {
                    i = i2;
                }
                this.previousRawDragOffset = i;
                jTextRange = jM973toTextRanged9O1mEE;
            } else {
                jTextRange = textRangeM4211boximpl.packedValue;
            }
        }
        if (hapticFeedbackType != null && ((TextRange.m4218getMinimpl(jTextRange) != TextRange.m4218getMinimpl(textFieldCharSequence.m813getSelectiond9O1mEE()) || TextRange.m4217getMaximpl(jTextRange) != TextRange.m4217getMaximpl(textFieldCharSequence.m813getSelectiond9O1mEE())) && (hapticFeedback = this.hapticFeedBack) != null)) {
            ((PlatformHapticFeedback) hapticFeedback).m3365performHapticFeedbackCdsT49E(hapticFeedbackType.value);
        }
        return jTextRange;
    }

    public final void updateTextToolbarState(TextToolbarState textToolbarState) {
        setTextToolbarState(textToolbarState);
    }
}
