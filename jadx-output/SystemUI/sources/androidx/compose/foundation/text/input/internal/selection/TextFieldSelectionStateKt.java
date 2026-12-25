package androidx.compose.foundation.text.input.internal.selection;

import androidx.compose.foundation.contextmenu.ContextMenuScope;
import androidx.compose.foundation.contextmenu.ContextMenuState;
import androidx.compose.foundation.gestures.PressGestureScope;
import androidx.compose.foundation.gestures.TapGestureDetectorKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.text.CommonContextMenuAreaKt;
import androidx.compose.foundation.text.TextContextMenuItems;
import androidx.compose.foundation.text.TextDragObserver;
import androidx.compose.foundation.text.selection.MouseSelectionObserver;
import androidx.compose.foundation.text.selection.SelectionGesturesKt;
import androidx.compose.runtime.State;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.pointer.PointerInputScope;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.CoroutineScopeKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class TextFieldSelectionStateKt {
    private static final String DEBUG_TAG = "TextFieldSelectionState";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionStateKt$defaultDetectTextFieldTapGestures$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function3 {
        final /* synthetic */ MutableInteractionSource $interactionSource;
        final /* synthetic */ TextFieldSelectionState $this_defaultDetectTextFieldTapGestures;
        /* synthetic */ long J$0;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(MutableInteractionSource mutableInteractionSource, TextFieldSelectionState textFieldSelectionState, Continuation continuation) {
            super(3, continuation);
            this.$interactionSource = mutableInteractionSource;
            this.$this_defaultDetectTextFieldTapGestures = textFieldSelectionState;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            long j = ((Offset) obj2).packedValue;
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$interactionSource, this.$this_defaultDetectTextFieldTapGestures, (Continuation) obj3);
            anonymousClass2.L$0 = (PressGestureScope) obj;
            anonymousClass2.J$0 = j;
            return anonymousClass2.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                PressGestureScope pressGestureScope = (PressGestureScope) this.L$0;
                long j = this.J$0;
                MutableInteractionSource mutableInteractionSource = this.$interactionSource;
                if (mutableInteractionSource != null) {
                    TextFieldSelectionStateKt$defaultDetectTextFieldTapGestures$2$1$1 textFieldSelectionStateKt$defaultDetectTextFieldTapGestures$2$1$1 = new TextFieldSelectionStateKt$defaultDetectTextFieldTapGestures$2$1$1(pressGestureScope, this.$this_defaultDetectTextFieldTapGestures, j, mutableInteractionSource, null);
                    this.label = 1;
                    if (CoroutineScopeKt.coroutineScope(textFieldSelectionStateKt$defaultDetectTextFieldTapGestures$2$1$1, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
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
    /* renamed from: androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionStateKt$menuItem$1, reason: invalid class name */
    public final class AnonymousClass1 implements Function0 {
        public /* synthetic */ TextToolbarState $desiredState;
        public /* synthetic */ Function0 $operation;
        public /* synthetic */ TextFieldSelectionState $this_menuItem;

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            this.$operation.invoke();
            this.$this_menuItem.updateTextToolbarState(this.$desiredState);
            return Unit.INSTANCE;
        }
    }

    public static final Function1 contextMenuBuilder(TextFieldSelectionState textFieldSelectionState, ContextMenuState contextMenuState, State state, Function2 function2) {
        TextFieldSelectionStateKt$$ExternalSyntheticLambda1 textFieldSelectionStateKt$$ExternalSyntheticLambda1 = new TextFieldSelectionStateKt$$ExternalSyntheticLambda1();
        textFieldSelectionStateKt$$ExternalSyntheticLambda1.f$0 = state;
        textFieldSelectionStateKt$$ExternalSyntheticLambda1.f$1 = contextMenuState;
        textFieldSelectionStateKt$$ExternalSyntheticLambda1.f$2 = function2;
        textFieldSelectionStateKt$$ExternalSyntheticLambda1.f$3 = textFieldSelectionState;
        VarHandle.storeStoreFence();
        return textFieldSelectionStateKt$$ExternalSyntheticLambda1;
    }

    public static final void contextMenuBuilder$lambda$0$textFieldItem(ContextMenuScope contextMenuScope, ContextMenuState contextMenuState, Function2 function2, TextFieldSelectionState textFieldSelectionState, TextContextMenuItems textContextMenuItems, boolean z) {
        if (z) {
            CommonContextMenuAreaKt.AnonymousClass1 anonymousClass1 = new CommonContextMenuAreaKt.AnonymousClass1(textContextMenuItems);
            TextFieldSelectionStateKt$contextMenuBuilder$lambda$0$textFieldItem$$inlined$TextItem$1 textFieldSelectionStateKt$contextMenuBuilder$lambda$0$textFieldItem$$inlined$TextItem$1 = new TextFieldSelectionStateKt$contextMenuBuilder$lambda$0$textFieldItem$$inlined$TextItem$1();
            textFieldSelectionStateKt$contextMenuBuilder$lambda$0$textFieldItem$$inlined$TextItem$1.$state = contextMenuState;
            textFieldSelectionStateKt$contextMenuBuilder$lambda$0$textFieldItem$$inlined$TextItem$1.$onMenuItemClicked$inlined = function2;
            textFieldSelectionStateKt$contextMenuBuilder$lambda$0$textFieldItem$$inlined$TextItem$1.$this_contextMenuBuilder$inlined = textFieldSelectionState;
            textFieldSelectionStateKt$contextMenuBuilder$lambda$0$textFieldItem$$inlined$TextItem$1.$label$inlined = textContextMenuItems;
            VarHandle.storeStoreFence();
            ContextMenuScope.item$default(contextMenuScope, anonymousClass1, null, textFieldSelectionStateKt$contextMenuBuilder$lambda$0$textFieldItem$$inlined$TextItem$1, 14);
        }
    }

    public static final Object defaultDetectTextFieldTapGestures(TextFieldSelectionState textFieldSelectionState, PointerInputScope pointerInputScope, MutableInteractionSource mutableInteractionSource, Function0 function0, Function0 function02, Continuation continuation) {
        AnonymousClass2 anonymousClass2 = new AnonymousClass2(mutableInteractionSource, textFieldSelectionState, null);
        TextFieldSelectionStateKt$$ExternalSyntheticLambda0 textFieldSelectionStateKt$$ExternalSyntheticLambda0 = new TextFieldSelectionStateKt$$ExternalSyntheticLambda0();
        textFieldSelectionStateKt$$ExternalSyntheticLambda0.f$0 = function0;
        textFieldSelectionStateKt$$ExternalSyntheticLambda0.f$1 = textFieldSelectionState;
        textFieldSelectionStateKt$$ExternalSyntheticLambda0.f$2 = function02;
        VarHandle.storeStoreFence();
        Object objDetectTapAndPress = TapGestureDetectorKt.detectTapAndPress(pointerInputScope, anonymousClass2, textFieldSelectionStateKt$$ExternalSyntheticLambda0, continuation);
        return objDetectTapAndPress == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDetectTapAndPress : Unit.INSTANCE;
    }

    public static final Object defaultTextFieldSelectionGestures(PointerInputScope pointerInputScope, MouseSelectionObserver mouseSelectionObserver, TextDragObserver textDragObserver, Continuation continuation) {
        Object objAwaitSelectionGestures = SelectionGesturesKt.awaitSelectionGestures(pointerInputScope, mouseSelectionObserver, textDragObserver, continuation);
        return objAwaitSelectionGestures == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objAwaitSelectionGestures : Unit.INSTANCE;
    }

    public static final Function0 menuItem(TextFieldSelectionState textFieldSelectionState, boolean z, TextToolbarState textToolbarState, Function0 function0) {
        if (!z) {
            return null;
        }
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$operation = function0;
        anonymousClass1.$this_menuItem = textFieldSelectionState;
        anonymousClass1.$desiredState = textToolbarState;
        VarHandle.storeStoreFence();
        return anonymousClass1;
    }
}
