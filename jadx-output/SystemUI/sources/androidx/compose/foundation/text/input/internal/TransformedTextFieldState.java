package androidx.compose.foundation.text.input.internal;

import androidx.compose.foundation.text.input.InputTransformation;
import androidx.compose.foundation.text.input.OutputTransformation;
import androidx.compose.foundation.text.input.TextFieldBuffer;
import androidx.compose.foundation.text.input.TextFieldBufferKt;
import androidx.compose.foundation.text.input.TextFieldCharSequence;
import androidx.compose.foundation.text.input.TextFieldState;
import androidx.compose.foundation.text.input.internal.undo.TextFieldEditUndoBehavior;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.TextRangeKt;
import java.lang.invoke.VarHandle;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class TransformedTextFieldState {
    private static final Companion Companion = new Companion();
    private final CodepointTransformation codepointTransformation;
    private final State codepointTransformedText;
    private InputTransformation inputTransformation;
    private final OutputTransformation outputTransformation;
    private final State outputTransformedText = null;
    private final MutableState selectionWedgeAffinity$delegate;
    private final TextFieldState textFieldState;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        /* renamed from: access$mapFromTransformed-xdX6-G0, reason: not valid java name */
        public static final long m890access$mapFromTransformedxdX6G0(Companion companion, long j, OffsetMappingCalculator offsetMappingCalculator) {
            companion.getClass();
            TextRange.Companion companion2 = TextRange.Companion;
            long jM848mapfzxv0v0 = offsetMappingCalculator.m848mapfzxv0v0((int) (j >> 32), false);
            long jM848mapfzxv0v02 = TextRange.m4215getCollapsedimpl(j) ? jM848mapfzxv0v0 : offsetMappingCalculator.m848mapfzxv0v0((int) (4294967295L & j), false);
            int iMin = Math.min(TextRange.m4218getMinimpl(jM848mapfzxv0v0), TextRange.m4218getMinimpl(jM848mapfzxv0v02));
            int iMax = Math.max(TextRange.m4217getMaximpl(jM848mapfzxv0v0), TextRange.m4217getMaximpl(jM848mapfzxv0v02));
            return TextRange.m4219getReversedimpl(j) ? TextRangeKt.TextRange(iMax, iMin) : TextRangeKt.TextRange(iMin, iMax);
        }

        /* renamed from: mapToTransformed-XGyztTk, reason: not valid java name */
        public static long m891mapToTransformedXGyztTk(long j, OffsetMappingCalculator offsetMappingCalculator, SelectionWedgeAffinity selectionWedgeAffinity) {
            long jTextRange;
            TextRange.Companion companion = TextRange.Companion;
            long jM848mapfzxv0v0 = offsetMappingCalculator.m848mapfzxv0v0((int) (j >> 32), true);
            long jM848mapfzxv0v02 = TextRange.m4215getCollapsedimpl(j) ? jM848mapfzxv0v0 : offsetMappingCalculator.m848mapfzxv0v0((int) (j & 4294967295L), true);
            WedgeAffinity endAffinity = null;
            WedgeAffinity startAffinity = selectionWedgeAffinity != null ? selectionWedgeAffinity.getStartAffinity() : null;
            if (TextRange.m4215getCollapsedimpl(j)) {
                endAffinity = startAffinity;
            } else if (selectionWedgeAffinity != null) {
                endAffinity = selectionWedgeAffinity.getEndAffinity();
            }
            if (startAffinity != null && !TextRange.m4215getCollapsedimpl(jM848mapfzxv0v0)) {
                int iOrdinal = startAffinity.ordinal();
                if (iOrdinal == 0) {
                    int i = (int) (jM848mapfzxv0v0 >> 32);
                    jM848mapfzxv0v0 = TextRangeKt.TextRange(i, i);
                } else {
                    if (iOrdinal != 1) {
                        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                        return 0L;
                    }
                    int i2 = (int) (jM848mapfzxv0v0 & 4294967295L);
                    jM848mapfzxv0v0 = TextRangeKt.TextRange(i2, i2);
                }
            }
            if (endAffinity != null && !TextRange.m4215getCollapsedimpl(jM848mapfzxv0v02)) {
                int iOrdinal2 = endAffinity.ordinal();
                if (iOrdinal2 == 0) {
                    int i3 = (int) (jM848mapfzxv0v02 >> 32);
                    jTextRange = TextRangeKt.TextRange(i3, i3);
                } else {
                    if (iOrdinal2 != 1) {
                        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                        return 0L;
                    }
                    int i4 = (int) (jM848mapfzxv0v02 & 4294967295L);
                    jTextRange = TextRangeKt.TextRange(i4, i4);
                }
                jM848mapfzxv0v02 = jTextRange;
            }
            int iMin = Math.min(TextRange.m4218getMinimpl(jM848mapfzxv0v0), TextRange.m4218getMinimpl(jM848mapfzxv0v02));
            int iMax = Math.max(TextRange.m4217getMaximpl(jM848mapfzxv0v0), TextRange.m4217getMaximpl(jM848mapfzxv0v02));
            return TextRange.m4219getReversedimpl(j) ? TextRangeKt.TextRange(iMax, iMin) : TextRangeKt.TextRange(iMin, iMax);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class TransformedText {
        private final OffsetMappingCalculator offsetMapping;
        private final TextFieldCharSequence text;

        public TransformedText(TextFieldCharSequence textFieldCharSequence, OffsetMappingCalculator offsetMappingCalculator) {
            this.text = textFieldCharSequence;
            this.offsetMapping = offsetMappingCalculator;
        }

        public final TextFieldCharSequence component1() {
            return this.text;
        }

        public final OffsetMappingCalculator component2() {
            return this.offsetMapping;
        }

        public final TransformedText copy(TextFieldCharSequence textFieldCharSequence, OffsetMappingCalculator offsetMappingCalculator) {
            return new TransformedText(textFieldCharSequence, offsetMappingCalculator);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof TransformedText)) {
                return false;
            }
            TransformedText transformedText = (TransformedText) obj;
            return Intrinsics.areEqual(this.text, transformedText.text) && Intrinsics.areEqual(this.offsetMapping, transformedText.offsetMapping);
        }

        public final OffsetMappingCalculator getOffsetMapping() {
            return this.offsetMapping;
        }

        public final TextFieldCharSequence getText() {
            return this.text;
        }

        public final int hashCode() {
            return this.offsetMapping.hashCode() + (this.text.hashCode() * 31);
        }

        public String toString() {
            return "TransformedText(text=" + ((Object) this.text) + ", offsetMapping=" + this.offsetMapping + ')';
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.compose.foundation.text.input.internal.TransformedTextFieldState$collectImeNotifications$1, reason: invalid class name */
    final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TransformedTextFieldState.this.collectImeNotifications(null, this);
        }
    }

    public static TransformedText $r8$lambda$0gOvt5vGmAbtxux9b89F_pmNnXA(TransformedTextFieldState transformedTextFieldState, CodepointTransformation codepointTransformation) {
        TextFieldCharSequence value$foundation;
        TransformedText transformedText;
        Companion companion = Companion;
        State state = transformedTextFieldState.outputTransformedText;
        if (state == null || (transformedText = (TransformedText) state.getValue()) == null || (value$foundation = transformedText.getText()) == null) {
            value$foundation = transformedTextFieldState.textFieldState.getValue$foundation();
        }
        SelectionWedgeAffinity selectionWedgeAffinity = transformedTextFieldState.getSelectionWedgeAffinity();
        companion.getClass();
        OffsetMappingCalculator offsetMappingCalculator = new OffsetMappingCalculator();
        CharSequence visualText = CodepointTransformationKt.toVisualText(value$foundation, codepointTransformation, offsetMappingCalculator);
        TextRange textRangeM4211boximpl = null;
        if (visualText == value$foundation) {
            return null;
        }
        long jM891mapToTransformedXGyztTk = Companion.m891mapToTransformedXGyztTk(value$foundation.m813getSelectiond9O1mEE(), offsetMappingCalculator, selectionWedgeAffinity);
        TextRange textRangeM812getCompositionMzsxiRA = value$foundation.m812getCompositionMzsxiRA();
        if (textRangeM812getCompositionMzsxiRA != null) {
            long j = textRangeM812getCompositionMzsxiRA.packedValue;
            companion.getClass();
            textRangeM4211boximpl = TextRange.m4211boximpl(Companion.m891mapToTransformedXGyztTk(j, offsetMappingCalculator, selectionWedgeAffinity));
        }
        return new TransformedText(new TextFieldCharSequence(visualText, jM891mapToTransformedXGyztTk, textRangeM4211boximpl, null, null, null, 56), offsetMappingCalculator);
    }

    public TransformedTextFieldState(TextFieldState textFieldState, InputTransformation inputTransformation, CodepointTransformation codepointTransformation, OutputTransformation outputTransformation) {
        this.textFieldState = textFieldState;
        this.inputTransformation = inputTransformation;
        this.codepointTransformation = codepointTransformation;
        State stateDerivedStateOf = null;
        if (codepointTransformation != null) {
            TransformedTextFieldState$$ExternalSyntheticLambda0 transformedTextFieldState$$ExternalSyntheticLambda0 = new TransformedTextFieldState$$ExternalSyntheticLambda0();
            transformedTextFieldState$$ExternalSyntheticLambda0.f$0 = this;
            transformedTextFieldState$$ExternalSyntheticLambda0.f$1 = codepointTransformation;
            VarHandle.storeStoreFence();
            stateDerivedStateOf = SnapshotStateKt.derivedStateOf(transformedTextFieldState$$ExternalSyntheticLambda0);
        }
        this.codepointTransformedText = stateDerivedStateOf;
        this.selectionWedgeAffinity$delegate = SnapshotStateKt.mutableStateOf(new SelectionWedgeAffinity(WedgeAffinity.Start), SnapshotStateKt.structuralEqualityPolicy());
    }

    public static /* synthetic */ void replaceSelectedText$default(TransformedTextFieldState transformedTextFieldState, CharSequence charSequence, boolean z, int i) {
        TextFieldEditUndoBehavior textFieldEditUndoBehavior = TextFieldEditUndoBehavior.NeverMerge;
        boolean z2 = (i & 2) == 0;
        if ((i & 4) != 0) {
            textFieldEditUndoBehavior = TextFieldEditUndoBehavior.MergeIfPossible;
        }
        if ((i & 8) != 0) {
            z = true;
        }
        transformedTextFieldState.replaceSelectedText(charSequence, z2, textFieldEditUndoBehavior, z);
    }

    public final void collapseSelectionToEnd() {
        TextFieldState textFieldState = this.textFieldState;
        InputTransformation inputTransformation = this.inputTransformation;
        TextFieldEditUndoBehavior textFieldEditUndoBehavior = TextFieldEditUndoBehavior.MergeIfPossible;
        textFieldState.getMainBuffer$foundation().getChangeTracker$foundation().clearChanges();
        TextFieldBuffer mainBuffer$foundation = textFieldState.getMainBuffer$foundation();
        long jM807getSelectiond9O1mEE = mainBuffer$foundation.m807getSelectiond9O1mEE();
        TextRange.Companion companion = TextRange.Companion;
        int i = (int) (jM807getSelectiond9O1mEE & 4294967295L);
        TextFieldBufferKt.setSelectionCoerced(mainBuffer$foundation, i, i);
        TextFieldState.access$commitEditAsUser(textFieldState, inputTransformation, true, textFieldEditUndoBehavior);
        textFieldState.setUserCommit(true);
    }

    public final void collapseSelectionToMax() {
        TextFieldState textFieldState = this.textFieldState;
        InputTransformation inputTransformation = this.inputTransformation;
        TextFieldEditUndoBehavior textFieldEditUndoBehavior = TextFieldEditUndoBehavior.MergeIfPossible;
        textFieldState.getMainBuffer$foundation().getChangeTracker$foundation().clearChanges();
        TextFieldBuffer mainBuffer$foundation = textFieldState.getMainBuffer$foundation();
        int iM4217getMaximpl = TextRange.m4217getMaximpl(mainBuffer$foundation.m807getSelectiond9O1mEE());
        TextFieldBufferKt.setSelectionCoerced(mainBuffer$foundation, iM4217getMaximpl, iM4217getMaximpl);
        TextFieldState.access$commitEditAsUser(textFieldState, inputTransformation, true, textFieldEditUndoBehavior);
        textFieldState.setUserCommit(true);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object collectImeNotifications(androidx.compose.foundation.text.input.TextFieldState.NotifyImeListener r6, kotlin.coroutines.Continuation r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof androidx.compose.foundation.text.input.internal.TransformedTextFieldState.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r7
            androidx.compose.foundation.text.input.internal.TransformedTextFieldState$collectImeNotifications$1 r0 = (androidx.compose.foundation.text.input.internal.TransformedTextFieldState.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            androidx.compose.foundation.text.input.internal.TransformedTextFieldState$collectImeNotifications$1 r0 = new androidx.compose.foundation.text.input.internal.TransformedTextFieldState$collectImeNotifications$1
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L34
            if (r2 == r4) goto L2c
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r5)
            return r3
        L2c:
            java.lang.Object r5 = r0.L$0
            androidx.compose.foundation.text.input.TextFieldState$NotifyImeListener r5 = (androidx.compose.foundation.text.input.TextFieldState.NotifyImeListener) r5
            kotlin.ResultKt.throwOnFailure(r7)
            goto L6b
        L34:
            kotlin.ResultKt.throwOnFailure(r7)
            r0.L$0 = r6
            r0.label = r4
            kotlinx.coroutines.CancellableContinuationImpl r7 = new kotlinx.coroutines.CancellableContinuationImpl
            kotlin.coroutines.Continuation r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.intercepted(r0)
            r7.<init>(r2, r4)
            r7.initCancellability()
            androidx.compose.foundation.text.input.TextFieldState r2 = r5.textFieldState
            r2.addNotifyImeListener$foundation(r6)
            androidx.compose.foundation.text.input.internal.TransformedTextFieldState$collectImeNotifications$2$1 r2 = new androidx.compose.foundation.text.input.internal.TransformedTextFieldState$collectImeNotifications$2$1
            r2.<init>()
            r2.this$0 = r5
            r2.$transformedNotifyImeListener = r6
            java.lang.invoke.VarHandle.storeStoreFence()
            r7.invokeOnCancellation(r2)
            java.lang.Object r5 = r7.getResult()
            java.lang.Object r6 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r5 != r6) goto L68
            kotlin.coroutines.jvm.internal.DebugProbesKt.probeCoroutineSuspended(r0)
        L68:
            if (r5 != r1) goto L6b
            return r1
        L6b:
            kotlin.text.Regex$$ExternalSyntheticBUOutline0.m$1()
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.input.internal.TransformedTextFieldState.collectImeNotifications(androidx.compose.foundation.text.input.TextFieldState$NotifyImeListener, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void deleteSelectedText() {
        TextFieldState textFieldState = this.textFieldState;
        InputTransformation inputTransformation = this.inputTransformation;
        TextFieldEditUndoBehavior textFieldEditUndoBehavior = TextFieldEditUndoBehavior.NeverMerge;
        textFieldState.getMainBuffer$foundation().getChangeTracker$foundation().clearChanges();
        TextFieldBuffer mainBuffer$foundation = textFieldState.getMainBuffer$foundation();
        TextFieldBufferKt.delete(mainBuffer$foundation, TextRange.m4218getMinimpl(mainBuffer$foundation.m807getSelectiond9O1mEE()), TextRange.m4217getMaximpl(mainBuffer$foundation.m807getSelectiond9O1mEE()));
        int iM4218getMinimpl = TextRange.m4218getMinimpl(mainBuffer$foundation.m807getSelectiond9O1mEE());
        TextFieldBufferKt.setSelectionCoerced(mainBuffer$foundation, iM4218getMinimpl, iM4218getMinimpl);
        updateWedgeAffinity(mainBuffer$foundation);
        TextFieldState.access$commitEditAsUser(textFieldState, inputTransformation, true, textFieldEditUndoBehavior);
        textFieldState.setUserCommit(true);
    }

    public final void editUntransformedTextAsUser(boolean z, Function1 function1) {
        TextFieldState textFieldState = this.textFieldState;
        InputTransformation inputTransformation = this.inputTransformation;
        TextFieldEditUndoBehavior textFieldEditUndoBehavior = TextFieldEditUndoBehavior.MergeIfPossible;
        textFieldState.getMainBuffer$foundation().getChangeTracker$foundation().clearChanges();
        TextFieldBuffer mainBuffer$foundation = textFieldState.getMainBuffer$foundation();
        function1.invoke(mainBuffer$foundation);
        updateWedgeAffinity(mainBuffer$foundation);
        TextFieldState.access$commitEditAsUser(textFieldState, inputTransformation, z, textFieldEditUndoBehavior);
        textFieldState.setUserCommit(true);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TransformedTextFieldState)) {
            return false;
        }
        TransformedTextFieldState transformedTextFieldState = (TransformedTextFieldState) obj;
        return Intrinsics.areEqual(this.textFieldState, transformedTextFieldState.textFieldState) && Intrinsics.areEqual(this.codepointTransformation, transformedTextFieldState.codepointTransformation);
    }

    public final TextFieldCharSequence getOutputText() {
        TransformedText transformedText;
        TextFieldCharSequence text;
        State state = this.outputTransformedText;
        return (state == null || (transformedText = (TransformedText) state.getValue()) == null || (text = transformedText.getText()) == null) ? getUntransformedText() : text;
    }

    public final SelectionWedgeAffinity getSelectionWedgeAffinity() {
        return (SelectionWedgeAffinity) this.selectionWedgeAffinity$delegate.getValue();
    }

    /* renamed from: getUntransformedComposition-MzsxiRA, reason: not valid java name */
    public final TextRange m882getUntransformedCompositionMzsxiRA() {
        return this.textFieldState.m814getCompositionMzsxiRA();
    }

    public final TextFieldCharSequence getUntransformedText() {
        return this.textFieldState.getValue$foundation();
    }

    public final boolean getUserCommit() {
        return this.textFieldState.getUserCommit$foundation();
    }

    public final TextFieldCharSequence getVisualText() {
        TransformedText transformedText;
        TextFieldCharSequence text;
        State state = this.codepointTransformedText;
        return (state == null || (transformedText = (TransformedText) state.getValue()) == null || (text = transformedText.getText()) == null) ? getOutputText() : text;
    }

    public final int hashCode() {
        int iHashCode = this.textFieldState.hashCode() * 31;
        CodepointTransformation codepointTransformation = this.codepointTransformation;
        return (iHashCode + (codepointTransformation != null ? codepointTransformation.hashCode() : 0)) * 31;
    }

    /* renamed from: highlightCharsIn-7RAjNK8, reason: not valid java name */
    public final void m883highlightCharsIn7RAjNK8(int i, long j) {
        long jM885mapFromTransformedGEjPoXI = m885mapFromTransformedGEjPoXI(j);
        TextFieldState textFieldState = this.textFieldState;
        InputTransformation inputTransformation = this.inputTransformation;
        TextFieldEditUndoBehavior textFieldEditUndoBehavior = TextFieldEditUndoBehavior.MergeIfPossible;
        textFieldState.getMainBuffer$foundation().getChangeTracker$foundation().clearChanges();
        TextFieldBuffer mainBuffer$foundation = textFieldState.getMainBuffer$foundation();
        TextRange.Companion companion = TextRange.Companion;
        mainBuffer$foundation.m808setHighlightK7f2yys$foundation(i, (int) (jM885mapFromTransformedGEjPoXI >> 32), (int) (jM885mapFromTransformedGEjPoXI & 4294967295L));
        TextFieldState.access$commitEditAsUser(textFieldState, inputTransformation, true, textFieldEditUndoBehavior);
        textFieldState.setUserCommit(true);
    }

    public final boolean isTransformed() {
        return this.codepointTransformation != null;
    }

    /* renamed from: mapFromTransformed--jx7JFs, reason: not valid java name */
    public final long m884mapFromTransformedjx7JFs(int i) {
        TransformedText transformedText;
        TransformedText transformedText2;
        State state = this.outputTransformedText;
        OffsetMappingCalculator offsetMapping = null;
        OffsetMappingCalculator offsetMapping2 = (state == null || (transformedText2 = (TransformedText) state.getValue()) == null) ? null : transformedText2.getOffsetMapping();
        State state2 = this.codepointTransformedText;
        if (state2 != null && (transformedText = (TransformedText) state2.getValue()) != null) {
            offsetMapping = transformedText.getOffsetMapping();
        }
        long jM848mapfzxv0v0 = offsetMapping != null ? offsetMapping.m848mapfzxv0v0(i, false) : TextRangeKt.TextRange(i, i);
        return offsetMapping2 != null ? Companion.m890access$mapFromTransformedxdX6G0(Companion, jM848mapfzxv0v0, offsetMapping2) : jM848mapfzxv0v0;
    }

    /* renamed from: mapFromTransformed-GEjPoXI, reason: not valid java name */
    public final long m885mapFromTransformedGEjPoXI(long j) {
        TransformedText transformedText;
        TransformedText transformedText2;
        State state = this.outputTransformedText;
        OffsetMappingCalculator offsetMapping = null;
        OffsetMappingCalculator offsetMapping2 = (state == null || (transformedText2 = (TransformedText) state.getValue()) == null) ? null : transformedText2.getOffsetMapping();
        State state2 = this.codepointTransformedText;
        if (state2 != null && (transformedText = (TransformedText) state2.getValue()) != null) {
            offsetMapping = transformedText.getOffsetMapping();
        }
        if (offsetMapping != null) {
            j = Companion.m890access$mapFromTransformedxdX6G0(Companion, j, offsetMapping);
        }
        return offsetMapping2 != null ? Companion.m890access$mapFromTransformedxdX6G0(Companion, j, offsetMapping2) : j;
    }

    /* renamed from: mapToTransformed-GEjPoXI, reason: not valid java name */
    public final long m886mapToTransformedGEjPoXI(long j) {
        TransformedText transformedText;
        TransformedText transformedText2;
        State state = this.outputTransformedText;
        OffsetMappingCalculator offsetMapping = (state == null || (transformedText2 = (TransformedText) state.getValue()) == null) ? null : transformedText2.getOffsetMapping();
        State state2 = this.codepointTransformedText;
        OffsetMappingCalculator offsetMapping2 = (state2 == null || (transformedText = (TransformedText) state2.getValue()) == null) ? null : transformedText.getOffsetMapping();
        if (offsetMapping != null) {
            Companion.getClass();
            j = Companion.m891mapToTransformedXGyztTk(j, offsetMapping, null);
        }
        if (offsetMapping2 == null) {
            return j;
        }
        Companion companion = Companion;
        SelectionWedgeAffinity selectionWedgeAffinity = getSelectionWedgeAffinity();
        companion.getClass();
        return Companion.m891mapToTransformedXGyztTk(j, offsetMapping2, selectionWedgeAffinity);
    }

    public final void redo() {
        this.textFieldState.getUndoState().redo();
    }

    public final void replaceAll(CharSequence charSequence) {
        TextFieldState textFieldState = this.textFieldState;
        InputTransformation inputTransformation = this.inputTransformation;
        TextFieldEditUndoBehavior textFieldEditUndoBehavior = TextFieldEditUndoBehavior.MergeIfPossible;
        textFieldState.getMainBuffer$foundation().getChangeTracker$foundation().clearChanges();
        TextFieldBuffer mainBuffer$foundation = textFieldState.getMainBuffer$foundation();
        TextFieldBufferKt.delete(mainBuffer$foundation, 0, mainBuffer$foundation.getLength());
        mainBuffer$foundation.append(charSequence.toString());
        updateWedgeAffinity(mainBuffer$foundation);
        TextFieldState.access$commitEditAsUser(textFieldState, inputTransformation, true, textFieldEditUndoBehavior);
        textFieldState.setUserCommit(true);
    }

    public final void replaceSelectedText(CharSequence charSequence, boolean z, TextFieldEditUndoBehavior textFieldEditUndoBehavior, boolean z2) {
        TextFieldState textFieldState = this.textFieldState;
        InputTransformation inputTransformation = this.inputTransformation;
        textFieldState.getMainBuffer$foundation().getChangeTracker$foundation().clearChanges();
        TextFieldBuffer mainBuffer$foundation = textFieldState.getMainBuffer$foundation();
        if (z) {
            mainBuffer$foundation.commitComposition$foundation();
        }
        long jM807getSelectiond9O1mEE = mainBuffer$foundation.m807getSelectiond9O1mEE();
        mainBuffer$foundation.replace(TextRange.m4218getMinimpl(jM807getSelectiond9O1mEE), TextRange.m4217getMaximpl(jM807getSelectiond9O1mEE), charSequence);
        int length = charSequence.length() + TextRange.m4218getMinimpl(jM807getSelectiond9O1mEE);
        TextFieldBufferKt.setSelectionCoerced(mainBuffer$foundation, length, length);
        updateWedgeAffinity(mainBuffer$foundation);
        TextFieldState.access$commitEditAsUser(textFieldState, inputTransformation, z2, textFieldEditUndoBehavior);
        textFieldState.setUserCommit(true);
    }

    /* renamed from: replaceText-M8tDOmk, reason: not valid java name */
    public final void m887replaceTextM8tDOmk(CharSequence charSequence, long j, TextFieldEditUndoBehavior textFieldEditUndoBehavior, boolean z) {
        TextFieldState textFieldState = this.textFieldState;
        InputTransformation inputTransformation = this.inputTransformation;
        textFieldState.getMainBuffer$foundation().getChangeTracker$foundation().clearChanges();
        TextFieldBuffer mainBuffer$foundation = textFieldState.getMainBuffer$foundation();
        long jM885mapFromTransformedGEjPoXI = m885mapFromTransformedGEjPoXI(j);
        mainBuffer$foundation.replace(TextRange.m4218getMinimpl(jM885mapFromTransformedGEjPoXI), TextRange.m4217getMaximpl(jM885mapFromTransformedGEjPoXI), charSequence);
        int length = charSequence.length() + TextRange.m4218getMinimpl(jM885mapFromTransformedGEjPoXI);
        TextFieldBufferKt.setSelectionCoerced(mainBuffer$foundation, length, length);
        updateWedgeAffinity(mainBuffer$foundation);
        TextFieldState.access$commitEditAsUser(textFieldState, inputTransformation, z, textFieldEditUndoBehavior);
        textFieldState.setUserCommit(true);
    }

    public final void selectAll() {
        TextFieldState textFieldState = this.textFieldState;
        InputTransformation inputTransformation = this.inputTransformation;
        TextFieldEditUndoBehavior textFieldEditUndoBehavior = TextFieldEditUndoBehavior.MergeIfPossible;
        textFieldState.getMainBuffer$foundation().getChangeTracker$foundation().clearChanges();
        TextFieldBuffer mainBuffer$foundation = textFieldState.getMainBuffer$foundation();
        TextFieldBufferKt.setSelectionCoerced(mainBuffer$foundation, 0, mainBuffer$foundation.getLength());
        TextFieldState.access$commitEditAsUser(textFieldState, inputTransformation, true, textFieldEditUndoBehavior);
        textFieldState.setUserCommit(true);
    }

    /* renamed from: selectCharsIn-5zc-tL8, reason: not valid java name */
    public final void m888selectCharsIn5zctL8(long j) {
        m889selectUntransformedCharsIn5zctL8(m885mapFromTransformedGEjPoXI(j));
    }

    /* renamed from: selectUntransformedCharsIn-5zc-tL8, reason: not valid java name */
    public final void m889selectUntransformedCharsIn5zctL8(long j) {
        TextFieldState textFieldState = this.textFieldState;
        InputTransformation inputTransformation = this.inputTransformation;
        TextFieldEditUndoBehavior textFieldEditUndoBehavior = TextFieldEditUndoBehavior.MergeIfPossible;
        textFieldState.getMainBuffer$foundation().getChangeTracker$foundation().clearChanges();
        TextFieldBuffer mainBuffer$foundation = textFieldState.getMainBuffer$foundation();
        TextRange.Companion companion = TextRange.Companion;
        TextFieldBufferKt.setSelectionCoerced(mainBuffer$foundation, (int) (j >> 32), (int) (j & 4294967295L));
        TextFieldState.access$commitEditAsUser(textFieldState, inputTransformation, true, textFieldEditUndoBehavior);
        textFieldState.setUserCommit(true);
    }

    public final void setSelectionWedgeAffinity(SelectionWedgeAffinity selectionWedgeAffinity) {
        this.selectionWedgeAffinity$delegate.setValue(selectionWedgeAffinity);
    }

    public String toString() {
        return "TransformedTextFieldState(textFieldState=" + this.textFieldState + ", outputTransformation=null, outputTransformedText=" + this.outputTransformedText + ", codepointTransformation=" + this.codepointTransformation + ", codepointTransformedText=" + this.codepointTransformedText + ", outputText=\"" + ((Object) getOutputText()) + "\", visualText=\"" + ((Object) getVisualText()) + "\")";
    }

    public final void undo() {
        this.textFieldState.getUndoState().undo();
    }

    public final void update(InputTransformation inputTransformation) {
        this.inputTransformation = inputTransformation;
    }

    public final void updateWedgeAffinity(TextFieldBuffer textFieldBuffer) {
        if (textFieldBuffer.getChangeTracker$foundation().getChangeCount() <= 0 || !TextRange.m4215getCollapsedimpl(textFieldBuffer.m807getSelectiond9O1mEE())) {
            return;
        }
        setSelectionWedgeAffinity(new SelectionWedgeAffinity(WedgeAffinity.Start));
    }
}
