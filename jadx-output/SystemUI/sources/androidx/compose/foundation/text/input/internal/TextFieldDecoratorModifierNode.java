package androidx.compose.foundation.text.input.internal;

import android.view.KeyEvent;
import androidx.compose.foundation.FocusableNode;
import androidx.compose.foundation.content.TransferableContent;
import androidx.compose.foundation.content.TransferableContent_androidKt;
import androidx.compose.foundation.content.internal.ReceiveContentConfiguration;
import androidx.compose.foundation.content.internal.ReceiveContentConfigurationKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.interaction.MutableInteractionSourceImpl;
import androidx.compose.foundation.text.AutofillHighlightKt;
import androidx.compose.foundation.text.Handle;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.foundation.text.input.InputTransformation;
import androidx.compose.foundation.text.input.KeyboardActionHandler;
import androidx.compose.foundation.text.input.TextFieldBuffer;
import androidx.compose.foundation.text.input.TextFieldCharSequence;
import androidx.compose.foundation.text.input.TextFieldState;
import androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState;
import androidx.compose.foundation.text.input.internal.selection.TextToolbarState;
import androidx.compose.foundation.text.input.internal.undo.TextFieldEditUndoBehavior;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.ui.autofill.ContentDataType;
import androidx.compose.ui.autofill.ContentType;
import androidx.compose.ui.autofill.FillableData;
import androidx.compose.ui.autofill.FillableData_androidKt;
import androidx.compose.ui.draganddrop.DragAndDropNode;
import androidx.compose.ui.draganddrop.DragAndDropTargetModifierNode;
import androidx.compose.ui.focus.FocusDirection;
import androidx.compose.ui.focus.FocusManager;
import androidx.compose.ui.focus.FocusOwnerImpl;
import androidx.compose.ui.focus.FocusProperties;
import androidx.compose.ui.focus.FocusPropertiesModifierNode;
import androidx.compose.ui.focus.FocusStateImpl;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.input.key.KeyInputModifierNode;
import androidx.compose.ui.input.pointer.PointerEvent;
import androidx.compose.ui.input.pointer.PointerEventPass;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNode;
import androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.modifier.ModifierLocal;
import androidx.compose.ui.modifier.ModifierLocalMap;
import androidx.compose.ui.modifier.ModifierLocalModifierNode;
import androidx.compose.ui.node.CompositionLocalConsumerModifierNode;
import androidx.compose.ui.node.CompositionLocalConsumerModifierNodeKt;
import androidx.compose.ui.node.DelegatingNode;
import androidx.compose.ui.node.DrawModifierNode;
import androidx.compose.ui.node.GlobalPositionAwareModifierNode;
import androidx.compose.ui.node.LayoutAwareModifierNode;
import androidx.compose.ui.node.LayoutNodeDrawScope;
import androidx.compose.ui.node.ObserverModifierNode;
import androidx.compose.ui.node.ObserverModifierNodeKt;
import androidx.compose.ui.node.PointerInputModifierNode;
import androidx.compose.ui.node.SemanticsModifierNode;
import androidx.compose.ui.node.SemanticsModifierNodeKt;
import androidx.compose.ui.platform.ClipEntry;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.DelegatingSoftwareKeyboardController;
import androidx.compose.ui.platform.LazyWindowInfo;
import androidx.compose.ui.platform.PlatformTextInputModifierNode;
import androidx.compose.ui.platform.PlatformTextInputModifierNodeKt;
import androidx.compose.ui.platform.PlatformTextInputSessionScope;
import androidx.compose.ui.platform.SoftwareKeyboardController;
import androidx.compose.ui.platform.ViewConfiguration;
import androidx.compose.ui.platform.WindowInfo;
import androidx.compose.ui.semantics.InputTextSuggestionState;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.TextRangeKt;
import androidx.compose.ui.text.input.ImeAction;
import androidx.compose.ui.text.input.ImeOptions;
import androidx.compose.ui.text.input.KeyboardType;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.MutableSharedFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class TextFieldDecoratorModifierNode extends DelegatingNode implements DrawModifierNode, PlatformTextInputModifierNode, SemanticsModifierNode, GlobalPositionAwareModifierNode, PointerInputModifierNode, KeyInputModifierNode, CompositionLocalConsumerModifierNode, ModifierLocalModifierNode, ObserverModifierNode, LayoutAwareModifierNode, FocusPropertiesModifierNode {
    private final MutableState autofillHighlightOn$delegate;
    private final Function1 clipboardKeyCommandsHandler;
    private final DragAndDropTargetModifierNode dragAndDropNode;
    private DragAndDropHoverInteraction$Enter dragEnterEvent;
    public boolean enabled;
    private InputTransformation filter;
    private final FocusableNode focusableNode;
    private Job inputSessionJob;
    private MutableInteractionSource interactionSource;
    public boolean isPassword;
    private KeyboardActionHandler keyboardActionHandler;
    private final TextFieldDecoratorModifierNode$keyboardActionScope$1 keyboardActionScope;
    private KeyboardOptions keyboardOptions;
    private final SuspendingPointerInputModifierNode pointerInputNode;
    public boolean readOnly;
    private final Function0 receiveContentConfigurationProvider;
    public boolean singleLine;
    private MutableSharedFlow stylusHandwritingTrigger;
    private final TextFieldKeyEventHandler textFieldKeyEventHandler;
    private TextFieldSelectionState textFieldSelectionState;
    private TransformedTextFieldState textFieldState;
    private TextLayoutState textLayoutState;
    private Job toolbarAndHandlesVisibilityObserverJob;
    private WindowInfo windowInfo;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode$startInputSession$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ ReceiveContentConfiguration $receiveContentConfiguration;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode$startInputSession$1$1, reason: invalid class name and collision with other inner class name */
        final class C00181 extends SuspendLambda implements Function2 {
            final /* synthetic */ ReceiveContentConfiguration $receiveContentConfiguration;
            private /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ TextFieldDecoratorModifierNode this$0;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode$startInputSession$1$1$1, reason: invalid class name and collision with other inner class name */
            final /* synthetic */ class C00191 extends AdaptedFunctionReference implements Function1 {
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    ((TextFieldDecoratorModifierNode) this.receiver).m862onImeActionPerformedKlQnJC8(((ImeAction) obj).value);
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C00181(TextFieldDecoratorModifierNode textFieldDecoratorModifierNode, ReceiveContentConfiguration receiveContentConfiguration, Continuation continuation) {
                super(2, continuation);
                this.this$0 = textFieldDecoratorModifierNode;
                this.$receiveContentConfiguration = receiveContentConfiguration;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                C00181 c00181 = new C00181(this.this$0, this.$receiveContentConfiguration, continuation);
                c00181.L$0 = obj;
                return c00181;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C00181) create((PlatformTextInputSessionScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    PlatformTextInputSessionScope platformTextInputSessionScope = (PlatformTextInputSessionScope) this.L$0;
                    TransformedTextFieldState textFieldState = this.this$0.getTextFieldState();
                    TextLayoutState textLayoutState = this.this$0.getTextLayoutState();
                    ImeOptions imeOptions$foundation = this.this$0.getKeyboardOptions().toImeOptions$foundation(this.this$0.getSingleLine());
                    ReceiveContentConfiguration receiveContentConfiguration = this.$receiveContentConfiguration;
                    TextFieldDecoratorModifierNode textFieldDecoratorModifierNode = this.this$0;
                    C00191 c00191 = new C00191(1, textFieldDecoratorModifierNode, TextFieldDecoratorModifierNode.class, "onImeActionPerformed", "onImeActionPerformed-KlQnJC8(I)Z", 8);
                    TextFieldDecoratorModifierNode$$ExternalSyntheticLambda1 textFieldDecoratorModifierNode$$ExternalSyntheticLambda1 = new TextFieldDecoratorModifierNode$$ExternalSyntheticLambda1(13);
                    textFieldDecoratorModifierNode$$ExternalSyntheticLambda1.f$0 = textFieldDecoratorModifierNode;
                    VarHandle.storeStoreFence();
                    MutableSharedFlow stylusHandwritingTrigger = textFieldDecoratorModifierNode.getStylusHandwritingTrigger();
                    ViewConfiguration viewConfiguration = (ViewConfiguration) CompositionLocalConsumerModifierNodeKt.currentValueOf(this.this$0, CompositionLocalsKt.getLocalViewConfiguration());
                    TextFieldDecoratorModifierNode textFieldDecoratorModifierNode2 = this.this$0;
                    TextFieldDecoratorModifierNode$$ExternalSyntheticLambda2 textFieldDecoratorModifierNode$$ExternalSyntheticLambda2 = new TextFieldDecoratorModifierNode$$ExternalSyntheticLambda2(8);
                    textFieldDecoratorModifierNode$$ExternalSyntheticLambda2.f$0 = textFieldDecoratorModifierNode2;
                    VarHandle.storeStoreFence();
                    this.label = 1;
                    if (AndroidTextInputSession_androidKt.platformSpecificTextInputSession(platformTextInputSessionScope, textFieldState, textLayoutState, imeOptions$foundation, receiveContentConfiguration, c00191, textFieldDecoratorModifierNode$$ExternalSyntheticLambda1, stylusHandwritingTrigger, viewConfiguration, textFieldDecoratorModifierNode$$ExternalSyntheticLambda2, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.throwOnFailure(obj);
                }
                Regex$$ExternalSyntheticBUOutline0.m$1();
                return null;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(ReceiveContentConfiguration receiveContentConfiguration, Continuation continuation) {
            super(2, continuation);
            this.$receiveContentConfiguration = receiveContentConfiguration;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return TextFieldDecoratorModifierNode.this.new AnonymousClass1(this.$receiveContentConfiguration, continuation);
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
                TextFieldDecoratorModifierNode textFieldDecoratorModifierNode = TextFieldDecoratorModifierNode.this;
                C00181 c00181 = new C00181(textFieldDecoratorModifierNode, this.$receiveContentConfiguration, null);
                this.label = 1;
                if (PlatformTextInputModifierNodeKt.establishTextInputSession(textFieldDecoratorModifierNode, c00181, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            Regex$$ExternalSyntheticBUOutline0.m$1();
            return null;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode$updateNode$1, reason: invalid class name and case insensitive filesystem */
    final class C10771 extends SuspendLambda implements Function2 {
        final /* synthetic */ TextFieldSelectionState $textFieldSelectionState;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C10771(TextFieldSelectionState textFieldSelectionState, Continuation continuation) {
            super(2, continuation);
            this.$textFieldSelectionState = textFieldSelectionState;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new C10771(this.$textFieldSelectionState, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C10771) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                TextFieldSelectionState textFieldSelectionState = this.$textFieldSelectionState;
                this.label = 1;
                if (textFieldSelectionState.startToolbarAndHandlesVisibilityObserver(this) == coroutine_suspended) {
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

    public static Unit $r8$lambda$4iN0moU4_6VDLY2wI5EM3BgJHFQ(TextFieldDecoratorModifierNode textFieldDecoratorModifierNode) {
        textFieldDecoratorModifierNode.windowInfo = (WindowInfo) CompositionLocalConsumerModifierNodeKt.currentValueOf(textFieldDecoratorModifierNode, CompositionLocalsKt.getLocalWindowInfo());
        textFieldDecoratorModifierNode.textFieldSelectionState.setFocused(textFieldDecoratorModifierNode.isFocused$1());
        if (textFieldDecoratorModifierNode.isFocused$1() && textFieldDecoratorModifierNode.toolbarAndHandlesVisibilityObserverJob == null) {
            textFieldDecoratorModifierNode.toolbarAndHandlesVisibilityObserverJob = BuildersKt.launch$default(textFieldDecoratorModifierNode.getCoroutineScope(), null, null, new TextFieldDecoratorModifierNode$onIsFocusedUpdated$1(textFieldDecoratorModifierNode, null), 3);
        } else if (!textFieldDecoratorModifierNode.isFocused$1()) {
            Job job = textFieldDecoratorModifierNode.toolbarAndHandlesVisibilityObserverJob;
            if (job != null) {
                Job.Key key = Job.Key;
                job.cancel(null);
            }
            textFieldDecoratorModifierNode.toolbarAndHandlesVisibilityObserverJob = null;
        }
        return Unit.INSTANCE;
    }

    public static void $r8$lambda$7TCqtaLuHuTIgLfexShUDTAvnZw(TextFieldDecoratorModifierNode textFieldDecoratorModifierNode, ClipEntry clipEntry) {
        textFieldDecoratorModifierNode.emitDragExitEvent();
        textFieldDecoratorModifierNode.textFieldSelectionState.clearHandleDragging();
        String plainText = TransferableContent_androidKt.readPlainText(clipEntry);
        ReceiveContentConfiguration receiveContentConfiguration = ReceiveContentConfigurationKt.getReceiveContentConfiguration(textFieldDecoratorModifierNode);
        if (receiveContentConfiguration != null) {
            TransferableContent.Source.Companion.m203getDragAndDropkB6V9T0();
            receiveContentConfiguration.getReceiveContentListener();
            throw null;
        }
        if (plainText != null) {
            TransformedTextFieldState.replaceSelectedText$default(textFieldDecoratorModifierNode.textFieldState, plainText, false, 14);
        }
    }

    /* renamed from: $r8$lambda$9a8WLu234ZWihEh72DCu-45uhcs, reason: not valid java name */
    public static boolean m856$r8$lambda$9a8WLu234ZWihEh72DCu45uhcs(boolean z, TextFieldDecoratorModifierNode textFieldDecoratorModifierNode, AnnotatedString annotatedString) {
        if (!z) {
            return false;
        }
        TransformedTextFieldState.replaceSelectedText$default(textFieldDecoratorModifierNode.textFieldState, annotatedString, false, 12);
        return true;
    }

    public static Unit $r8$lambda$DHlX_mFVl2kWUlX_4HGZ527SJXE(TextFieldDecoratorModifierNode textFieldDecoratorModifierNode) {
        DragAndDropHoverInteraction$Enter dragAndDropHoverInteraction$Enter = new DragAndDropHoverInteraction$Enter();
        ((MutableInteractionSourceImpl) textFieldDecoratorModifierNode.interactionSource).tryEmit(dragAndDropHoverInteraction$Enter);
        textFieldDecoratorModifierNode.dragEnterEvent = dragAndDropHoverInteraction$Enter;
        ReceiveContentConfiguration receiveContentConfiguration = ReceiveContentConfigurationKt.getReceiveContentConfiguration(textFieldDecoratorModifierNode);
        if (receiveContentConfiguration != null) {
            receiveContentConfiguration.getReceiveContentListener();
        }
        return Unit.INSTANCE;
    }

    /* renamed from: $r8$lambda$KAUcZsv5SYSIJeg3bAfvh-6WSr4, reason: not valid java name */
    public static Unit m857$r8$lambda$KAUcZsv5SYSIJeg3bAfvh6WSr4(TextFieldDecoratorModifierNode textFieldDecoratorModifierNode, Offset offset) {
        long jM880fromWindowToDecorationUv8p0NA = TextLayoutStateKt.m880fromWindowToDecorationUv8p0NA(textFieldDecoratorModifierNode.textLayoutState, offset.packedValue);
        int iM873getOffsetForPosition3MmeM6k = textFieldDecoratorModifierNode.textLayoutState.m873getOffsetForPosition3MmeM6k(jM880fromWindowToDecorationUv8p0NA, true);
        if (iM873getOffsetForPosition3MmeM6k >= 0) {
            textFieldDecoratorModifierNode.textFieldState.m888selectCharsIn5zctL8(TextRangeKt.TextRange(iM873getOffsetForPosition3MmeM6k, iM873getOffsetForPosition3MmeM6k));
        }
        textFieldDecoratorModifierNode.textFieldSelectionState.m912updateHandleDraggingUv8p0NA(Handle.Cursor, jM880fromWindowToDecorationUv8p0NA);
        return Unit.INSTANCE;
    }

    public static boolean $r8$lambda$MkRIsnu8U8EBcKzU_6LxFybaUK0(TextFieldDecoratorModifierNode textFieldDecoratorModifierNode, int i, int i2, boolean z) {
        TransformedTextFieldState transformedTextFieldState = textFieldDecoratorModifierNode.textFieldState;
        TextFieldCharSequence untransformedText = z ? transformedTextFieldState.getUntransformedText() : transformedTextFieldState.getVisualText();
        long jM813getSelectiond9O1mEE = untransformedText.m813getSelectiond9O1mEE();
        if (!textFieldDecoratorModifierNode.enabled || Math.min(i, i2) < 0 || Math.max(i, i2) > untransformedText.getLength()) {
            return false;
        }
        TextRange.Companion companion = TextRange.Companion;
        if (i == ((int) (jM813getSelectiond9O1mEE >> 32)) && i2 == ((int) (jM813getSelectiond9O1mEE & 4294967295L))) {
            return true;
        }
        long jTextRange = TextRangeKt.TextRange(i, i2);
        if (z || i == i2) {
            textFieldDecoratorModifierNode.textFieldSelectionState.updateTextToolbarState(TextToolbarState.None);
        } else {
            textFieldDecoratorModifierNode.textFieldSelectionState.updateTextToolbarState(TextToolbarState.Selection);
        }
        TransformedTextFieldState transformedTextFieldState2 = textFieldDecoratorModifierNode.textFieldState;
        if (z) {
            transformedTextFieldState2.m889selectUntransformedCharsIn5zctL8(jTextRange);
            return true;
        }
        transformedTextFieldState2.m888selectCharsIn5zctL8(jTextRange);
        return true;
    }

    public static void $r8$lambda$Qwr7kgwdUXuPDoTK5wMzev8fa8Y(TextFieldDecoratorModifierNode textFieldDecoratorModifierNode) {
        if (!textFieldDecoratorModifierNode.isFocused$1()) {
            textFieldDecoratorModifierNode.requestFocus();
        }
        textFieldDecoratorModifierNode.textFieldSelectionState.updateTextToolbarState(TextToolbarState.Selection);
    }

    /* renamed from: $r8$lambda$_iOV_EmyCJxf-hcW_hw_T55XuBE, reason: not valid java name */
    public static boolean m858$r8$lambda$_iOV_EmyCJxfhcW_hw_T55XuBE(boolean z, TextFieldDecoratorModifierNode textFieldDecoratorModifierNode, AnnotatedString annotatedString) {
        if (!z) {
            return false;
        }
        textFieldDecoratorModifierNode.textFieldState.replaceAll(annotatedString);
        return true;
    }

    public static Unit $r8$lambda$ckqeRE2MytIXJ71iuUBWu8veCr8(TextFieldDecoratorModifierNode textFieldDecoratorModifierNode) {
        textFieldDecoratorModifierNode.emitDragExitEvent();
        textFieldDecoratorModifierNode.textFieldSelectionState.clearHandleDragging();
        ReceiveContentConfiguration receiveContentConfiguration = ReceiveContentConfigurationKt.getReceiveContentConfiguration(textFieldDecoratorModifierNode);
        if (receiveContentConfiguration != null) {
            receiveContentConfiguration.getReceiveContentListener();
        }
        return Unit.INSTANCE;
    }

    public static Unit $r8$lambda$o65xbzIb3ZO3afMc90Hq7Xe1MKc(TextFieldDecoratorModifierNode textFieldDecoratorModifierNode, int i) {
        textFieldDecoratorModifierNode.keyboardActionScope.this$0.m861defaultKeyboardActionWithResultKlQnJC8(i);
        return Unit.INSTANCE;
    }

    public static Unit $r8$lambda$vK__K9CXcqyQ6dIK6IRImuiJPNI(TextFieldDecoratorModifierNode textFieldDecoratorModifierNode, boolean z) {
        boolean z2 = textFieldDecoratorModifierNode.enabled && !textFieldDecoratorModifierNode.readOnly;
        if (!z) {
            textFieldDecoratorModifierNode.disposeInputSession();
            TransformedTextFieldState transformedTextFieldState = textFieldDecoratorModifierNode.textFieldState;
            TextFieldState textFieldState = transformedTextFieldState.textFieldState;
            InputTransformation inputTransformation = transformedTextFieldState.inputTransformation;
            TextFieldEditUndoBehavior textFieldEditUndoBehavior = TextFieldEditUndoBehavior.MergeIfPossible;
            textFieldState.getMainBuffer$foundation().getChangeTracker$foundation().clearChanges();
            TextFieldBuffer mainBuffer$foundation = textFieldState.getMainBuffer$foundation();
            mainBuffer$foundation.commitComposition$foundation();
            transformedTextFieldState.updateWedgeAffinity(mainBuffer$foundation);
            TextFieldState.access$commitEditAsUser(textFieldState, inputTransformation, true, textFieldEditUndoBehavior);
            textFieldState.setUserCommit(true);
            textFieldDecoratorModifierNode.textFieldState.collapseSelectionToMax();
        } else if (z2) {
            textFieldDecoratorModifierNode.startInputSession(false);
        }
        TextFieldDecoratorModifierNode$$ExternalSyntheticLambda1 textFieldDecoratorModifierNode$$ExternalSyntheticLambda1 = new TextFieldDecoratorModifierNode$$ExternalSyntheticLambda1(3);
        textFieldDecoratorModifierNode$$ExternalSyntheticLambda1.f$0 = textFieldDecoratorModifierNode;
        VarHandle.storeStoreFence();
        ObserverModifierNodeKt.observeReads(textFieldDecoratorModifierNode, textFieldDecoratorModifierNode$$ExternalSyntheticLambda1);
        return Unit.INSTANCE;
    }

    /* renamed from: $r8$lambda$wGf3rY_tcr-4lVFrW6280iEELNg, reason: not valid java name */
    public static boolean m859$r8$lambda$wGf3rY_tcr4lVFrW6280iEELNg(TextFieldDecoratorModifierNode textFieldDecoratorModifierNode, List list) {
        TextLayoutResult layoutResult = textFieldDecoratorModifierNode.textLayoutState.getLayoutResult();
        if (layoutResult != null) {
            return list.add(layoutResult);
        }
        return false;
    }

    /* renamed from: $r8$lambda$wW_DchS7zQXP-SG8I2-BVSWm4c8, reason: not valid java name */
    public static boolean m860$r8$lambda$wW_DchS7zQXPSG8I2BVSWm4c8(boolean z, TextFieldDecoratorModifierNode textFieldDecoratorModifierNode, FillableData fillableData) {
        if (!z) {
            return false;
        }
        CharSequence textValue = fillableData.getTextValue();
        if (textValue != null) {
            textFieldDecoratorModifierNode.textFieldState.replaceAll(textValue);
        }
        textFieldDecoratorModifierNode.setAutofillHighlightOn(true);
        BuildersKt.launch$default(textFieldDecoratorModifierNode.getCoroutineScope(), null, null, new TextFieldDecoratorModifierNode$applySemantics$2$2(textFieldDecoratorModifierNode, null), 3);
        return true;
    }

    public TextFieldDecoratorModifierNode(TransformedTextFieldState transformedTextFieldState, TextLayoutState textLayoutState, TextFieldSelectionState textFieldSelectionState, InputTransformation inputTransformation, boolean z, boolean z2, KeyboardOptions keyboardOptions, KeyboardActionHandler keyboardActionHandler, boolean z3, MutableInteractionSource mutableInteractionSource, boolean z4, MutableSharedFlow mutableSharedFlow) {
        this.textFieldState = transformedTextFieldState;
        this.textLayoutState = textLayoutState;
        this.textFieldSelectionState = textFieldSelectionState;
        this.filter = inputTransformation;
        this.enabled = z;
        this.readOnly = z2;
        this.keyboardOptions = keyboardOptions;
        this.keyboardActionHandler = keyboardActionHandler;
        this.singleLine = z3;
        this.interactionSource = mutableInteractionSource;
        this.isPassword = z4;
        this.stylusHandwritingTrigger = mutableSharedFlow;
        int i = 5;
        TextFieldDecoratorModifierNode$$ExternalSyntheticLambda1 textFieldDecoratorModifierNode$$ExternalSyntheticLambda1 = new TextFieldDecoratorModifierNode$$ExternalSyntheticLambda1(i);
        textFieldDecoratorModifierNode$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        textFieldSelectionState.setRequestAutofillAction(textFieldDecoratorModifierNode$$ExternalSyntheticLambda1);
        MutableInteractionSource mutableInteractionSource2 = this.interactionSource;
        int i2 = 2;
        TextFieldDecoratorModifierNode$$ExternalSyntheticLambda2 textFieldDecoratorModifierNode$$ExternalSyntheticLambda2 = new TextFieldDecoratorModifierNode$$ExternalSyntheticLambda2(i2);
        textFieldDecoratorModifierNode$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        this.focusableNode = new FocusableNode(mutableInteractionSource2, textFieldDecoratorModifierNode$$ExternalSyntheticLambda2, i2);
        TextFieldDecoratorModifierNode$pointerInputNode$1 textFieldDecoratorModifierNode$pointerInputNode$1 = new TextFieldDecoratorModifierNode$pointerInputNode$1();
        textFieldDecoratorModifierNode$pointerInputNode$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.pointerInputNode = (SuspendingPointerInputModifierNode) delegate(SuspendingPointerInputFilterKt.SuspendingPointerInputModifierNode(textFieldDecoratorModifierNode$pointerInputNode$1));
        int i3 = 7;
        TextFieldDecoratorModifierNode$$ExternalSyntheticLambda1 textFieldDecoratorModifierNode$$ExternalSyntheticLambda12 = new TextFieldDecoratorModifierNode$$ExternalSyntheticLambda1(i3);
        textFieldDecoratorModifierNode$$ExternalSyntheticLambda12.f$0 = this;
        VarHandle.storeStoreFence();
        TextFieldDecoratorModifierNode$$ExternalSyntheticLambda17 textFieldDecoratorModifierNode$$ExternalSyntheticLambda17 = new TextFieldDecoratorModifierNode$$ExternalSyntheticLambda17();
        textFieldDecoratorModifierNode$$ExternalSyntheticLambda17.f$0 = this;
        VarHandle.storeStoreFence();
        TextFieldDecoratorModifierNode$$ExternalSyntheticLambda2 textFieldDecoratorModifierNode$$ExternalSyntheticLambda22 = new TextFieldDecoratorModifierNode$$ExternalSyntheticLambda2(3);
        textFieldDecoratorModifierNode$$ExternalSyntheticLambda22.f$0 = this;
        VarHandle.storeStoreFence();
        TextFieldDecoratorModifierNode$$ExternalSyntheticLambda2 textFieldDecoratorModifierNode$$ExternalSyntheticLambda23 = new TextFieldDecoratorModifierNode$$ExternalSyntheticLambda2(4);
        textFieldDecoratorModifierNode$$ExternalSyntheticLambda23.f$0 = this;
        VarHandle.storeStoreFence();
        TextFieldDecoratorModifierNode$$ExternalSyntheticLambda2 textFieldDecoratorModifierNode$$ExternalSyntheticLambda24 = new TextFieldDecoratorModifierNode$$ExternalSyntheticLambda2(i);
        textFieldDecoratorModifierNode$$ExternalSyntheticLambda24.f$0 = this;
        VarHandle.storeStoreFence();
        int i4 = 6;
        TextFieldDecoratorModifierNode$$ExternalSyntheticLambda2 textFieldDecoratorModifierNode$$ExternalSyntheticLambda25 = new TextFieldDecoratorModifierNode$$ExternalSyntheticLambda2(i4);
        textFieldDecoratorModifierNode$$ExternalSyntheticLambda25.f$0 = this;
        VarHandle.storeStoreFence();
        TextFieldDecoratorModifierNode$$ExternalSyntheticLambda2 textFieldDecoratorModifierNode$$ExternalSyntheticLambda26 = new TextFieldDecoratorModifierNode$$ExternalSyntheticLambda2(i3);
        textFieldDecoratorModifierNode$$ExternalSyntheticLambda26.f$0 = this;
        VarHandle.storeStoreFence();
        this.dragAndDropNode = (DragAndDropTargetModifierNode) delegate(TextFieldDragAndDropNode_androidKt.textFieldDragAndDropNode(textFieldDecoratorModifierNode$$ExternalSyntheticLambda12, textFieldDecoratorModifierNode$$ExternalSyntheticLambda17, textFieldDecoratorModifierNode$$ExternalSyntheticLambda22, null, textFieldDecoratorModifierNode$$ExternalSyntheticLambda23, textFieldDecoratorModifierNode$$ExternalSyntheticLambda24, null, textFieldDecoratorModifierNode$$ExternalSyntheticLambda25, textFieldDecoratorModifierNode$$ExternalSyntheticLambda26));
        this.textFieldKeyEventHandler = TextFieldKeyEventHandler_androidKt.createTextFieldKeyEventHandler();
        TextFieldDecoratorModifierNode$keyboardActionScope$1 textFieldDecoratorModifierNode$keyboardActionScope$1 = new TextFieldDecoratorModifierNode$keyboardActionScope$1();
        textFieldDecoratorModifierNode$keyboardActionScope$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.keyboardActionScope = textFieldDecoratorModifierNode$keyboardActionScope$1;
        TextFieldDecoratorModifierNode$$ExternalSyntheticLambda2 textFieldDecoratorModifierNode$$ExternalSyntheticLambda27 = new TextFieldDecoratorModifierNode$$ExternalSyntheticLambda2(1);
        textFieldDecoratorModifierNode$$ExternalSyntheticLambda27.f$0 = this;
        VarHandle.storeStoreFence();
        this.clipboardKeyCommandsHandler = ClipboardKeyCommandsHandler.m828constructorimpl(textFieldDecoratorModifierNode$$ExternalSyntheticLambda27);
        TextFieldDecoratorModifierNode$$ExternalSyntheticLambda1 textFieldDecoratorModifierNode$$ExternalSyntheticLambda13 = new TextFieldDecoratorModifierNode$$ExternalSyntheticLambda1(i4);
        textFieldDecoratorModifierNode$$ExternalSyntheticLambda13.f$0 = this;
        VarHandle.storeStoreFence();
        this.receiveContentConfigurationProvider = textFieldDecoratorModifierNode$$ExternalSyntheticLambda13;
        this.autofillHighlightOn$delegate = SnapshotStateKt.mutableStateOf(Boolean.FALSE, SnapshotStateKt.structuralEqualityPolicy());
    }

    private final boolean getAutofillHighlightOn() {
        return ((Boolean) this.autofillHighlightOn$delegate.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setAutofillHighlightOn(boolean z) {
        this.autofillHighlightOn$delegate.setValue(Boolean.valueOf(z));
    }

    @Override // androidx.compose.ui.focus.FocusPropertiesModifierNode
    public void applyFocusProperties(FocusProperties focusProperties) {
        focusProperties.setFocusRect(this.textFieldSelectionState.getFocusRect());
    }

    @Override // androidx.compose.ui.node.SemanticsModifierNode
    public void applySemantics(SemanticsPropertyReceiver semanticsPropertyReceiver) {
        TextFieldCharSequence outputText = this.textFieldState.getOutputText();
        long jM813getSelectiond9O1mEE = outputText.m813getSelectiond9O1mEE();
        SemanticsPropertiesKt.setInputText(semanticsPropertyReceiver, new AnnotatedString(this.textFieldState.getUntransformedText().toString()));
        SemanticsPropertiesKt.setEditableText(semanticsPropertyReceiver, new AnnotatedString(outputText.toString()));
        SemanticsPropertiesKt.m4093setTextSelectionRangeFDrldGo(semanticsPropertyReceiver, jM813getSelectiond9O1mEE);
        SemanticsPropertiesKt.m4092setTextCompositionRangepsREZIo(semanticsPropertyReceiver, this.textFieldState.m882getUntransformedCompositionMzsxiRA());
        boolean userCommit = this.textFieldState.getUserCommit();
        InputTextSuggestionState inputTextSuggestionState = new InputTextSuggestionState();
        inputTextSuggestionState.isCommittedByInputMethodEditor = userCommit;
        VarHandle.storeStoreFence();
        SemanticsPropertiesKt.setInputTextSuggestionState(semanticsPropertyReceiver, inputTextSuggestionState);
        if (!this.enabled) {
            SemanticsPropertiesKt.disabled(semanticsPropertyReceiver);
        }
        if (this.isPassword) {
            SemanticsPropertiesKt.password(semanticsPropertyReceiver);
        }
        int i = 0;
        int i2 = 1;
        boolean z = this.enabled && !this.readOnly;
        SemanticsPropertiesKt.setEditable(semanticsPropertyReceiver, z);
        SemanticsPropertiesKt.setContentDataType(semanticsPropertyReceiver, ContentDataType.Companion.getText());
        FillableData fillableDataCreateFromText = FillableData_androidKt.createFromText(FillableData.Companion, outputText);
        if (fillableDataCreateFromText != null) {
            SemanticsPropertiesKt.setFillableData(semanticsPropertyReceiver, fillableDataCreateFromText);
        }
        TextFieldDecoratorModifierNode$$ExternalSyntheticLambda0 textFieldDecoratorModifierNode$$ExternalSyntheticLambda0 = new TextFieldDecoratorModifierNode$$ExternalSyntheticLambda0(i);
        textFieldDecoratorModifierNode$$ExternalSyntheticLambda0.f$0 = z;
        textFieldDecoratorModifierNode$$ExternalSyntheticLambda0.f$1 = this;
        VarHandle.storeStoreFence();
        SemanticsPropertiesKt.onFillData(semanticsPropertyReceiver, null, textFieldDecoratorModifierNode$$ExternalSyntheticLambda0);
        int iM740getKeyboardTypePjHm6EE = this.keyboardOptions.m740getKeyboardTypePjHm6EE();
        KeyboardType.Companion companion = KeyboardType.Companion;
        if (iM740getKeyboardTypePjHm6EE == companion.m4350getEmailPjHm6EE()) {
            SemanticsPropertiesKt.setContentType(semanticsPropertyReceiver, ContentType.Companion.getEmailAddress());
        } else if (iM740getKeyboardTypePjHm6EE == companion.m4353getPasswordPjHm6EE() || iM740getKeyboardTypePjHm6EE == companion.m4352getNumberPasswordPjHm6EE()) {
            SemanticsPropertiesKt.setContentType(semanticsPropertyReceiver, ContentType.Companion.getPassword());
        } else if (iM740getKeyboardTypePjHm6EE == companion.m4354getPhonePjHm6EE()) {
            SemanticsPropertiesKt.setContentType(semanticsPropertyReceiver, ContentType.Companion.getPhoneNumber());
        }
        TextFieldDecoratorModifierNode$$ExternalSyntheticLambda2 textFieldDecoratorModifierNode$$ExternalSyntheticLambda2 = new TextFieldDecoratorModifierNode$$ExternalSyntheticLambda2(i);
        textFieldDecoratorModifierNode$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        SemanticsPropertiesKt.getTextLayoutResult(semanticsPropertyReceiver, null, textFieldDecoratorModifierNode$$ExternalSyntheticLambda2);
        int i3 = 2;
        if (z) {
            TextFieldDecoratorModifierNode$$ExternalSyntheticLambda0 textFieldDecoratorModifierNode$$ExternalSyntheticLambda02 = new TextFieldDecoratorModifierNode$$ExternalSyntheticLambda0(i2);
            textFieldDecoratorModifierNode$$ExternalSyntheticLambda02.f$0 = z;
            textFieldDecoratorModifierNode$$ExternalSyntheticLambda02.f$1 = this;
            VarHandle.storeStoreFence();
            SemanticsPropertiesKt.setText(semanticsPropertyReceiver, null, textFieldDecoratorModifierNode$$ExternalSyntheticLambda02);
            TextFieldDecoratorModifierNode$$ExternalSyntheticLambda0 textFieldDecoratorModifierNode$$ExternalSyntheticLambda03 = new TextFieldDecoratorModifierNode$$ExternalSyntheticLambda0(i3);
            textFieldDecoratorModifierNode$$ExternalSyntheticLambda03.f$0 = z;
            textFieldDecoratorModifierNode$$ExternalSyntheticLambda03.f$1 = this;
            VarHandle.storeStoreFence();
            SemanticsPropertiesKt.insertTextAtCursor(semanticsPropertyReceiver, null, textFieldDecoratorModifierNode$$ExternalSyntheticLambda03);
        }
        TextFieldDecoratorModifierNode$$ExternalSyntheticLambda5 textFieldDecoratorModifierNode$$ExternalSyntheticLambda5 = new TextFieldDecoratorModifierNode$$ExternalSyntheticLambda5();
        textFieldDecoratorModifierNode$$ExternalSyntheticLambda5.f$0 = this;
        VarHandle.storeStoreFence();
        SemanticsPropertiesKt.setSelection(semanticsPropertyReceiver, null, textFieldDecoratorModifierNode$$ExternalSyntheticLambda5);
        int iM739getImeActionOrDefaulteUduSuo$foundation = this.keyboardOptions.m739getImeActionOrDefaulteUduSuo$foundation();
        TextFieldDecoratorModifierNode$$ExternalSyntheticLambda6 textFieldDecoratorModifierNode$$ExternalSyntheticLambda6 = new TextFieldDecoratorModifierNode$$ExternalSyntheticLambda6(i);
        textFieldDecoratorModifierNode$$ExternalSyntheticLambda6.f$0 = this;
        textFieldDecoratorModifierNode$$ExternalSyntheticLambda6.f$1 = iM739getImeActionOrDefaulteUduSuo$foundation;
        VarHandle.storeStoreFence();
        SemanticsPropertiesKt.m4088onImeAction9UiTYpY(semanticsPropertyReceiver, iM739getImeActionOrDefaulteUduSuo$foundation, null, textFieldDecoratorModifierNode$$ExternalSyntheticLambda6);
        TextFieldDecoratorModifierNode$$ExternalSyntheticLambda1 textFieldDecoratorModifierNode$$ExternalSyntheticLambda1 = new TextFieldDecoratorModifierNode$$ExternalSyntheticLambda1(10);
        textFieldDecoratorModifierNode$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        SemanticsPropertiesKt.onClick(semanticsPropertyReceiver, null, textFieldDecoratorModifierNode$$ExternalSyntheticLambda1);
        TextFieldDecoratorModifierNode$$ExternalSyntheticLambda1 textFieldDecoratorModifierNode$$ExternalSyntheticLambda12 = new TextFieldDecoratorModifierNode$$ExternalSyntheticLambda1(11);
        textFieldDecoratorModifierNode$$ExternalSyntheticLambda12.f$0 = this;
        VarHandle.storeStoreFence();
        SemanticsPropertiesKt.onLongClick(semanticsPropertyReceiver, null, textFieldDecoratorModifierNode$$ExternalSyntheticLambda12);
        if (!TextRange.m4215getCollapsedimpl(jM813getSelectiond9O1mEE) && !this.isPassword) {
            TextFieldDecoratorModifierNode$$ExternalSyntheticLambda1 textFieldDecoratorModifierNode$$ExternalSyntheticLambda13 = new TextFieldDecoratorModifierNode$$ExternalSyntheticLambda1(i3);
            textFieldDecoratorModifierNode$$ExternalSyntheticLambda13.f$0 = this;
            VarHandle.storeStoreFence();
            SemanticsPropertiesKt.copyText(semanticsPropertyReceiver, null, textFieldDecoratorModifierNode$$ExternalSyntheticLambda13);
            if (this.enabled && !this.readOnly) {
                TextFieldDecoratorModifierNode$$ExternalSyntheticLambda1 textFieldDecoratorModifierNode$$ExternalSyntheticLambda14 = new TextFieldDecoratorModifierNode$$ExternalSyntheticLambda1(i2);
                textFieldDecoratorModifierNode$$ExternalSyntheticLambda14.f$0 = this;
                VarHandle.storeStoreFence();
                SemanticsPropertiesKt.cutText(semanticsPropertyReceiver, null, textFieldDecoratorModifierNode$$ExternalSyntheticLambda14);
            }
        }
        if (z) {
            TextFieldDecoratorModifierNode$$ExternalSyntheticLambda1 textFieldDecoratorModifierNode$$ExternalSyntheticLambda15 = new TextFieldDecoratorModifierNode$$ExternalSyntheticLambda1(i);
            textFieldDecoratorModifierNode$$ExternalSyntheticLambda15.f$0 = this;
            VarHandle.storeStoreFence();
            SemanticsPropertiesKt.pasteText(semanticsPropertyReceiver, null, textFieldDecoratorModifierNode$$ExternalSyntheticLambda15);
        }
        InputTransformation inputTransformation = this.filter;
        if (inputTransformation != null) {
            inputTransformation.applySemantics(semanticsPropertyReceiver);
        }
        if (this.enabled) {
            this.focusableNode.applySemantics(semanticsPropertyReceiver);
        }
    }

    /* renamed from: defaultKeyboardActionWithResult-KlQnJC8, reason: not valid java name */
    public final boolean m861defaultKeyboardActionWithResultKlQnJC8(int i) {
        ImeAction.Companion companion = ImeAction.Companion;
        if (i == companion.m4316getNexteUduSuo()) {
            ((FocusOwnerImpl) ((FocusManager) CompositionLocalConsumerModifierNodeKt.currentValueOf(this, CompositionLocalsKt.getLocalFocusManager()))).m2776moveFocusaToIllA(FocusDirection.Companion.m2763getNextdhqQ8s(), true);
            return true;
        }
        if (i == companion.m4318getPreviouseUduSuo()) {
            ((FocusOwnerImpl) ((FocusManager) CompositionLocalConsumerModifierNodeKt.currentValueOf(this, CompositionLocalsKt.getLocalFocusManager()))).m2776moveFocusaToIllA(FocusDirection.Companion.m2764getPreviousdhqQ8s(), true);
            return true;
        }
        if (i != companion.m4314getDoneeUduSuo()) {
            return false;
        }
        ((DelegatingSoftwareKeyboardController) requireKeyboardController()).hide();
        return true;
    }

    public final void disposeInputSession() {
        Job job = this.inputSessionJob;
        if (job != null) {
            Job.Key key = Job.Key;
            job.cancel(null);
        }
        this.inputSessionJob = null;
        MutableSharedFlow mutableSharedFlow = this.stylusHandwritingTrigger;
        if (mutableSharedFlow != null) {
            mutableSharedFlow.resetReplayCache();
        }
    }

    @Override // androidx.compose.ui.node.DrawModifierNode
    public void draw(ContentDrawScope contentDrawScope) {
        LayoutNodeDrawScope layoutNodeDrawScope = (LayoutNodeDrawScope) contentDrawScope;
        layoutNodeDrawScope.drawContent();
        if (getAutofillHighlightOn()) {
            DrawScope.m3252drawRectAsUm42w$default(layoutNodeDrawScope, AutofillHighlightKt.m675resolveAutofillHighlightWkMShQ((Brush) CompositionLocalConsumerModifierNodeKt.currentValueOf(this, AutofillHighlightKt.getLocalAutofillHighlightBrush()), ((Color) CompositionLocalConsumerModifierNodeKt.currentValueOf(this, AutofillHighlightKt.getLocalAutofillHighlightColor())).value, ColorKt.Color(1308617531)), 0L, 0L, 0.0f, null, null, 0, 126);
        }
    }

    public final void emitDragExitEvent() {
        DragAndDropHoverInteraction$Enter dragAndDropHoverInteraction$Enter = this.dragEnterEvent;
        if (dragAndDropHoverInteraction$Enter != null) {
            ((MutableInteractionSourceImpl) this.interactionSource).tryEmit(new DragAndDropHoverInteraction$Exit(dragAndDropHoverInteraction$Enter));
            this.dragEnterEvent = null;
        }
    }

    @Override // androidx.compose.ui.modifier.ModifierLocalModifierNode, androidx.compose.ui.modifier.ModifierLocalReadScope
    public /* bridge */ /* synthetic */ Object getCurrent(ModifierLocal modifierLocal) {
        return super.getCurrent(modifierLocal);
    }

    public final boolean getEnabled() {
        return this.enabled;
    }

    public final InputTransformation getFilter() {
        return this.filter;
    }

    public final MutableInteractionSource getInteractionSource() {
        return this.interactionSource;
    }

    public final KeyboardActionHandler getKeyboardActionHandler() {
        return this.keyboardActionHandler;
    }

    public final KeyboardOptions getKeyboardOptions() {
        return this.keyboardOptions;
    }

    @Override // androidx.compose.ui.modifier.ModifierLocalModifierNode
    public /* bridge */ /* synthetic */ ModifierLocalMap getProvidedValues() {
        return super.getProvidedValues();
    }

    public final boolean getReadOnly() {
        return this.readOnly;
    }

    @Override // androidx.compose.ui.node.SemanticsModifierNode
    public /* bridge */ /* synthetic */ boolean getShouldClearDescendantSemantics() {
        return super.getShouldClearDescendantSemantics();
    }

    @Override // androidx.compose.ui.node.SemanticsModifierNode
    public boolean getShouldMergeDescendantSemantics() {
        return true;
    }

    public final boolean getSingleLine() {
        return this.singleLine;
    }

    public final MutableSharedFlow getStylusHandwritingTrigger() {
        return this.stylusHandwritingTrigger;
    }

    public final TextFieldSelectionState getTextFieldSelectionState() {
        return this.textFieldSelectionState;
    }

    public final TransformedTextFieldState getTextFieldState() {
        return this.textFieldState;
    }

    public final TextLayoutState getTextLayoutState() {
        return this.textLayoutState;
    }

    @Override // androidx.compose.ui.node.PointerInputModifierNode
    /* renamed from: getTouchBoundsExpansion-RZrCHBk */
    public /* bridge */ /* synthetic */ long mo114getTouchBoundsExpansionRZrCHBk() {
        return super.mo114getTouchBoundsExpansionRZrCHBk();
    }

    public final boolean isFocused$1() {
        WindowInfo windowInfo;
        return ((FocusStateImpl) this.focusableNode.getFocusState()).isFocused() && (windowInfo = this.windowInfo) != null && ((LazyWindowInfo) windowInfo).isWindowFocused();
    }

    @Override // androidx.compose.ui.Modifier.Node
    public final void onAttach() {
        TextFieldDecoratorModifierNode$$ExternalSyntheticLambda1 textFieldDecoratorModifierNode$$ExternalSyntheticLambda1 = new TextFieldDecoratorModifierNode$$ExternalSyntheticLambda1(3);
        textFieldDecoratorModifierNode$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        ObserverModifierNodeKt.observeReads(this, textFieldDecoratorModifierNode$$ExternalSyntheticLambda1);
        this.textFieldSelectionState.setReceiveContentConfiguration(this.receiveContentConfigurationProvider);
        if (this.enabled) {
            delegate(this.focusableNode);
        }
    }

    @Override // androidx.compose.ui.node.PointerInputModifierNode
    public final void onCancelPointerInput() {
        ((SuspendingPointerInputModifierNodeImpl) this.pointerInputNode).onCancelPointerInput();
    }

    @Override // androidx.compose.ui.Modifier.Node
    public final void onDetach() {
        disposeInputSession();
        this.textFieldSelectionState.setReceiveContentConfiguration(null);
    }

    @Override // androidx.compose.ui.node.GlobalPositionAwareModifierNode
    public void onGloballyPositioned(LayoutCoordinates layoutCoordinates) {
        this.textLayoutState.setDecoratorNodeCoordinates(layoutCoordinates);
        if (this.enabled) {
            this.focusableNode.onGloballyPositioned(layoutCoordinates);
        }
    }

    /* renamed from: onImeActionPerformed-KlQnJC8, reason: not valid java name */
    public final boolean m862onImeActionPerformedKlQnJC8(int i) {
        KeyboardActionHandler keyboardActionHandler;
        ImeAction.Companion companion = ImeAction.Companion;
        if (i == companion.m4317getNoneeUduSuo() || i == companion.m4313getDefaulteUduSuo() || (keyboardActionHandler = this.keyboardActionHandler) == null) {
            return m861defaultKeyboardActionWithResultKlQnJC8(i);
        }
        int i2 = 1;
        if (keyboardActionHandler != null) {
            TextFieldDecoratorModifierNode$$ExternalSyntheticLambda6 textFieldDecoratorModifierNode$$ExternalSyntheticLambda6 = new TextFieldDecoratorModifierNode$$ExternalSyntheticLambda6(i2);
            textFieldDecoratorModifierNode$$ExternalSyntheticLambda6.f$0 = this;
            textFieldDecoratorModifierNode$$ExternalSyntheticLambda6.f$1 = i;
            VarHandle.storeStoreFence();
            keyboardActionHandler.onKeyboardAction(textFieldDecoratorModifierNode$$ExternalSyntheticLambda6);
        }
        return true;
    }

    @Override // androidx.compose.ui.input.key.KeyInputModifierNode
    /* renamed from: onKeyEvent-ZmokQxo */
    public boolean mo118onKeyEventZmokQxo(KeyEvent keyEvent) {
        TextFieldKeyEventHandler textFieldKeyEventHandler = this.textFieldKeyEventHandler;
        TransformedTextFieldState transformedTextFieldState = this.textFieldState;
        TextLayoutState textLayoutState = this.textLayoutState;
        TextFieldSelectionState textFieldSelectionState = this.textFieldSelectionState;
        Function1 function1 = this.clipboardKeyCommandsHandler;
        SoftwareKeyboardController softwareKeyboardControllerRequireKeyboardController = requireKeyboardController();
        boolean z = this.enabled && !this.readOnly;
        boolean z2 = this.singleLine;
        TextFieldDecoratorModifierNode$$ExternalSyntheticLambda1 textFieldDecoratorModifierNode$$ExternalSyntheticLambda1 = new TextFieldDecoratorModifierNode$$ExternalSyntheticLambda1(8);
        textFieldDecoratorModifierNode$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        return textFieldKeyEventHandler.mo823onKeyEvent8zsqlwg(keyEvent, transformedTextFieldState, textLayoutState, textFieldSelectionState, function1, softwareKeyboardControllerRequireKeyboardController, z, z2, textFieldDecoratorModifierNode$$ExternalSyntheticLambda1);
    }

    @Override // androidx.compose.ui.node.ObserverModifierNode
    public final void onObservedReadsChanged() {
        TextFieldDecoratorModifierNode$$ExternalSyntheticLambda1 textFieldDecoratorModifierNode$$ExternalSyntheticLambda1 = new TextFieldDecoratorModifierNode$$ExternalSyntheticLambda1(3);
        textFieldDecoratorModifierNode$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        ObserverModifierNodeKt.observeReads(this, textFieldDecoratorModifierNode$$ExternalSyntheticLambda1);
    }

    @Override // androidx.compose.ui.node.LayoutAwareModifierNode
    public void onPlaced(LayoutCoordinates layoutCoordinates) {
        this.dragAndDropNode.onPlaced(layoutCoordinates);
    }

    @Override // androidx.compose.ui.node.PointerInputModifierNode
    /* renamed from: onPointerEvent-H0pRuoY */
    public void mo119onPointerEventH0pRuoY(PointerEvent pointerEvent, PointerEventPass pointerEventPass, long j) {
        this.pointerInputNode.mo119onPointerEventH0pRuoY(pointerEvent, pointerEventPass, j);
    }

    @Override // androidx.compose.ui.input.key.KeyInputModifierNode
    /* renamed from: onPreKeyEvent-ZmokQxo */
    public boolean mo120onPreKeyEventZmokQxo(KeyEvent keyEvent) {
        return this.textFieldKeyEventHandler.m863onPreKeyEventMyFupTE(keyEvent, this.textFieldState, this.textFieldSelectionState, (FocusManager) CompositionLocalConsumerModifierNodeKt.currentValueOf(this, CompositionLocalsKt.getLocalFocusManager()), requireKeyboardController());
    }

    @Override // androidx.compose.ui.node.LayoutAwareModifierNode, androidx.compose.ui.node.MeasuredSizeAwareModifierNode
    /* renamed from: onRemeasured-ozmzZPI */
    public final void mo231onRemeasuredozmzZPI(long j) {
        ((DragAndDropNode) this.dragAndDropNode).size = j;
    }

    @Override // androidx.compose.ui.modifier.ModifierLocalModifierNode
    public /* bridge */ /* synthetic */ void provide(ModifierLocal modifierLocal, Object obj) {
        super.provide(modifierLocal, obj);
    }

    public final void requestFocus() {
        FocusableNode focusableNode = this.focusableNode;
        if (focusableNode.isAttached) {
            focusableNode.requestFocus();
        }
    }

    public final SoftwareKeyboardController requireKeyboardController() {
        SoftwareKeyboardController softwareKeyboardController = (SoftwareKeyboardController) CompositionLocalConsumerModifierNodeKt.currentValueOf(this, CompositionLocalsKt.getLocalSoftwareKeyboardController());
        if (softwareKeyboardController != null) {
            return softwareKeyboardController;
        }
        Path$$ExternalSyntheticBUOutline0.m$1("No software keyboard controller");
        return null;
    }

    public final void setEnabled(boolean z) {
        this.enabled = z;
    }

    public final void setFilter(InputTransformation inputTransformation) {
        this.filter = inputTransformation;
    }

    public final void setInteractionSource(MutableInteractionSource mutableInteractionSource) {
        this.interactionSource = mutableInteractionSource;
    }

    public final void setKeyboardActionHandler(KeyboardActionHandler keyboardActionHandler) {
        this.keyboardActionHandler = keyboardActionHandler;
    }

    public final void setKeyboardOptions(KeyboardOptions keyboardOptions) {
        this.keyboardOptions = keyboardOptions;
    }

    public final void setPassword(boolean z) {
        this.isPassword = z;
    }

    public final void setReadOnly(boolean z) {
        this.readOnly = z;
    }

    public final void setSingleLine(boolean z) {
        this.singleLine = z;
    }

    public final void setStylusHandwritingTrigger(MutableSharedFlow mutableSharedFlow) {
        this.stylusHandwritingTrigger = mutableSharedFlow;
    }

    public final void setTextFieldSelectionState(TextFieldSelectionState textFieldSelectionState) {
        this.textFieldSelectionState = textFieldSelectionState;
    }

    public final void setTextFieldState(TransformedTextFieldState transformedTextFieldState) {
        this.textFieldState = transformedTextFieldState;
    }

    public final void setTextLayoutState(TextLayoutState textLayoutState) {
        this.textLayoutState = textLayoutState;
    }

    public final void startInputSession(boolean z) {
        if (z || this.keyboardOptions.getShowKeyboardOnFocusOrDefault$foundation()) {
            this.inputSessionJob = BuildersKt.launch$default(getCoroutineScope(), null, null, new AnonymousClass1(ReceiveContentConfigurationKt.getReceiveContentConfiguration(this), null), 3);
        }
    }

    public final void updateNode(TransformedTextFieldState transformedTextFieldState, TextLayoutState textLayoutState, TextFieldSelectionState textFieldSelectionState, InputTransformation inputTransformation, boolean z, boolean z2, KeyboardOptions keyboardOptions, KeyboardActionHandler keyboardActionHandler, boolean z3, MutableInteractionSource mutableInteractionSource, boolean z4, MutableSharedFlow mutableSharedFlow) {
        TextFieldSelectionState textFieldSelectionState2;
        boolean z5;
        Job job;
        boolean z6 = this.enabled;
        boolean z7 = z6 && !this.readOnly;
        TransformedTextFieldState transformedTextFieldState2 = this.textFieldState;
        KeyboardOptions keyboardOptions2 = this.keyboardOptions;
        TextFieldSelectionState textFieldSelectionState3 = this.textFieldSelectionState;
        MutableInteractionSource mutableInteractionSource2 = this.interactionSource;
        boolean z8 = this.isPassword;
        MutableSharedFlow mutableSharedFlow2 = this.stylusHandwritingTrigger;
        if (!z || z2) {
            textFieldSelectionState2 = textFieldSelectionState3;
            z5 = false;
        } else {
            textFieldSelectionState2 = textFieldSelectionState3;
            z5 = true;
        }
        this.textFieldState = transformedTextFieldState;
        this.textLayoutState = textLayoutState;
        this.textFieldSelectionState = textFieldSelectionState;
        this.filter = inputTransformation;
        this.enabled = z;
        this.readOnly = z2;
        this.keyboardOptions = keyboardOptions;
        this.keyboardActionHandler = keyboardActionHandler;
        this.singleLine = z3;
        this.interactionSource = mutableInteractionSource;
        this.isPassword = z4;
        this.stylusHandwritingTrigger = mutableSharedFlow;
        if (z5 != z7 || !Intrinsics.areEqual(transformedTextFieldState, transformedTextFieldState2) || !Intrinsics.areEqual(keyboardOptions, keyboardOptions2) || !Intrinsics.areEqual(mutableSharedFlow, mutableSharedFlow2)) {
            if (z5 && (isFocused$1() || this.inputSessionJob != null)) {
                startInputSession(false);
            } else if (!z5) {
                disposeInputSession();
            }
        }
        if (z != z6 || z5 != z7 || keyboardOptions.m739getImeActionOrDefaulteUduSuo$foundation() != keyboardOptions2.m739getImeActionOrDefaulteUduSuo$foundation() || z4 != z8) {
            SemanticsModifierNodeKt.invalidateSemantics(this);
        }
        if (!Intrinsics.areEqual(textFieldSelectionState, textFieldSelectionState2)) {
            ((SuspendingPointerInputModifierNodeImpl) this.pointerInputNode).resetPointerInputHandler();
            if (this.isAttached) {
                textFieldSelectionState.setReceiveContentConfiguration(this.receiveContentConfigurationProvider);
                if (isFocused$1() && (job = this.toolbarAndHandlesVisibilityObserverJob) != null) {
                    Job.Key key = Job.Key;
                    job.cancel(null);
                    this.toolbarAndHandlesVisibilityObserverJob = BuildersKt.launch$default(getCoroutineScope(), null, null, new C10771(textFieldSelectionState, null), 3);
                }
            }
            TextFieldDecoratorModifierNode$$ExternalSyntheticLambda1 textFieldDecoratorModifierNode$$ExternalSyntheticLambda1 = new TextFieldDecoratorModifierNode$$ExternalSyntheticLambda1(4);
            textFieldDecoratorModifierNode$$ExternalSyntheticLambda1.f$0 = this;
            VarHandle.storeStoreFence();
            textFieldSelectionState.setRequestAutofillAction(textFieldDecoratorModifierNode$$ExternalSyntheticLambda1);
        }
        if (!Intrinsics.areEqual(mutableInteractionSource, mutableInteractionSource2)) {
            ((SuspendingPointerInputModifierNodeImpl) this.pointerInputNode).resetPointerInputHandler();
            FocusableNode focusableNode = this.focusableNode;
            if (focusableNode.isAttached) {
                focusableNode.update(mutableInteractionSource);
            }
        }
        if (z != z6) {
            FocusableNode focusableNode2 = this.focusableNode;
            if (!z) {
                undelegate(focusableNode2);
            } else {
                delegate(focusableNode2);
                this.focusableNode.update(mutableInteractionSource);
            }
        }
    }
}
