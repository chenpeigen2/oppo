package androidx.compose.material3;

import androidx.compose.foundation.interaction.DragInteraction;
import androidx.compose.foundation.interaction.FocusInteraction$Focus;
import androidx.compose.foundation.interaction.FocusInteraction$Unfocus;
import androidx.compose.foundation.interaction.HoverInteraction$Enter;
import androidx.compose.foundation.interaction.HoverInteraction$Exit;
import androidx.compose.foundation.interaction.Interaction;
import androidx.compose.foundation.interaction.InteractionSource;
import androidx.compose.foundation.interaction.MutableInteractionSourceImpl;
import androidx.compose.foundation.interaction.PressInteraction;
import androidx.compose.runtime.MutableState;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
final class ListItemKt$CollectInteractionsAsState$1$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ MutableState $draggedState;
    final /* synthetic */ MutableState $focusedState;
    final /* synthetic */ MutableState $hoveredState;
    final /* synthetic */ MutableState $pressedState;
    final /* synthetic */ InteractionSource $this_CollectInteractionsAsState;
    int label;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.compose.material3.ListItemKt$CollectInteractionsAsState$1$1$1, reason: invalid class name */
    public final class AnonymousClass1 implements FlowCollector {
        public /* synthetic */ List $dragInteractions;
        public /* synthetic */ MutableState $draggedState;
        public /* synthetic */ List $focusInteractions;
        public /* synthetic */ MutableState $focusedState;
        public /* synthetic */ List $hoverInteractions;
        public /* synthetic */ MutableState $hoveredState;
        public /* synthetic */ List $pressInteractions;
        public /* synthetic */ MutableState $pressedState;

        @Override // kotlinx.coroutines.flow.FlowCollector
        public final Object emit(Object obj, Continuation continuation) {
            List list;
            List list2;
            List list3;
            List list4;
            List list5;
            Interaction interaction = (Interaction) obj;
            if (interaction instanceof PressInteraction.Press) {
                List list6 = this.$pressInteractions;
                if (list6 != null) {
                    Boxing.boxBoolean(list6.add(interaction));
                }
            } else if (interaction instanceof PressInteraction.Release) {
                List list7 = this.$pressInteractions;
                if (list7 != null) {
                    Boxing.boxBoolean(list7.remove(((PressInteraction.Release) interaction).getPress()));
                }
            } else if (interaction instanceof PressInteraction.Cancel) {
                List list8 = this.$pressInteractions;
                if (list8 != null) {
                    Boxing.boxBoolean(list8.remove(((PressInteraction.Cancel) interaction).getPress()));
                }
            } else if (interaction instanceof FocusInteraction$Focus) {
                List list9 = this.$focusInteractions;
                if (list9 != null) {
                    Boxing.boxBoolean(list9.add(interaction));
                }
            } else if (interaction instanceof FocusInteraction$Unfocus) {
                List list10 = this.$focusInteractions;
                if (list10 != null) {
                    Boxing.boxBoolean(list10.remove(((FocusInteraction$Unfocus) interaction).getFocus()));
                }
            } else if (interaction instanceof HoverInteraction$Enter) {
                List list11 = this.$hoverInteractions;
                if (list11 != null) {
                    Boxing.boxBoolean(list11.add(interaction));
                }
            } else if (interaction instanceof HoverInteraction$Exit) {
                List list12 = this.$hoverInteractions;
                if (list12 != null) {
                    Boxing.boxBoolean(list12.remove(((HoverInteraction$Exit) interaction).getEnter()));
                }
            } else if (interaction instanceof DragInteraction.Start) {
                List list13 = this.$dragInteractions;
                if (list13 != null) {
                    Boxing.boxBoolean(list13.add(interaction));
                }
            } else if (interaction instanceof DragInteraction.Stop) {
                List list14 = this.$dragInteractions;
                if (list14 != null) {
                    Boxing.boxBoolean(list14.remove(((DragInteraction.Stop) interaction).getStart()));
                }
            } else if ((interaction instanceof DragInteraction.Cancel) && (list = this.$dragInteractions) != null) {
                Boxing.boxBoolean(list.remove(((DragInteraction.Cancel) interaction).getStart()));
            }
            MutableState mutableState = this.$pressedState;
            if (mutableState != null && (list5 = this.$pressInteractions) != null) {
                mutableState.setValue(Boxing.boxBoolean(!list5.isEmpty()));
            }
            MutableState mutableState2 = this.$focusedState;
            if (mutableState2 != null && (list4 = this.$focusInteractions) != null) {
                mutableState2.setValue(Boxing.boxBoolean(!list4.isEmpty()));
            }
            MutableState mutableState3 = this.$hoveredState;
            if (mutableState3 != null && (list3 = this.$hoverInteractions) != null) {
                mutableState3.setValue(Boxing.boxBoolean(!list3.isEmpty()));
            }
            MutableState mutableState4 = this.$draggedState;
            if (mutableState4 != null && (list2 = this.$dragInteractions) != null) {
                mutableState4.setValue(Boxing.boxBoolean(!list2.isEmpty()));
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ListItemKt$CollectInteractionsAsState$1$1(MutableState mutableState, MutableState mutableState2, MutableState mutableState3, MutableState mutableState4, InteractionSource interactionSource, Continuation continuation) {
        super(2, continuation);
        this.$pressedState = mutableState;
        this.$focusedState = mutableState2;
        this.$hoveredState = mutableState3;
        this.$draggedState = mutableState4;
        this.$this_CollectInteractionsAsState = interactionSource;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new ListItemKt$CollectInteractionsAsState$1$1(this.$pressedState, this.$focusedState, this.$hoveredState, this.$draggedState, this.$this_CollectInteractionsAsState, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ListItemKt$CollectInteractionsAsState$1$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ArrayList arrayList = this.$pressedState != null ? new ArrayList() : null;
            ArrayList arrayList2 = this.$focusedState != null ? new ArrayList() : null;
            ArrayList arrayList3 = this.$hoveredState != null ? new ArrayList() : null;
            ArrayList arrayList4 = this.$draggedState != null ? new ArrayList() : null;
            Flow interactions = ((MutableInteractionSourceImpl) this.$this_CollectInteractionsAsState).getInteractions();
            MutableState mutableState = this.$pressedState;
            MutableState mutableState2 = this.$focusedState;
            MutableState mutableState3 = this.$hoveredState;
            MutableState mutableState4 = this.$draggedState;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.$pressInteractions = arrayList;
            anonymousClass1.$focusInteractions = arrayList2;
            anonymousClass1.$hoverInteractions = arrayList3;
            anonymousClass1.$dragInteractions = arrayList4;
            anonymousClass1.$pressedState = mutableState;
            anonymousClass1.$focusedState = mutableState2;
            anonymousClass1.$hoveredState = mutableState3;
            anonymousClass1.$draggedState = mutableState4;
            VarHandle.storeStoreFence();
            this.label = 1;
            if (interactions.collect(anonymousClass1, this) == coroutine_suspended) {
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
