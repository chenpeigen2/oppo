package androidx.compose.foundation.text;

import androidx.collection.MutableObjectList;
import androidx.compose.foundation.interaction.FocusInteraction$Focus;
import androidx.compose.foundation.interaction.FocusInteraction$Unfocus;
import androidx.compose.foundation.interaction.HoverInteraction$Enter;
import androidx.compose.foundation.interaction.HoverInteraction$Exit;
import androidx.compose.foundation.interaction.Interaction;
import androidx.compose.foundation.interaction.InteractionSource;
import androidx.compose.foundation.interaction.MutableInteractionSourceImpl;
import androidx.compose.foundation.interaction.PressInteraction;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.SnapshotIntStateKt;
import androidx.compose.runtime.SnapshotMutableIntStateImpl;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class LinkStateInteractionSourceObserver {
    private final InteractionSource interactionSource;
    private final MutableIntState interactionState = SnapshotIntStateKt.mutableIntStateOf(0);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.compose.foundation.text.LinkStateInteractionSourceObserver$collectInteractionsForLinks$2, reason: invalid class name */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ MutableObjectList $interactions;
        public /* synthetic */ LinkStateInteractionSourceObserver this$0;

        @Override // kotlinx.coroutines.flow.FlowCollector
        public final Object emit(Object obj, Continuation continuation) {
            Interaction interaction = (Interaction) obj;
            LinkStateInteractionSourceObserver linkStateInteractionSourceObserver = this.this$0;
            MutableObjectList mutableObjectList = this.$interactions;
            if ((interaction instanceof HoverInteraction$Enter) || (interaction instanceof FocusInteraction$Focus) || (interaction instanceof PressInteraction.Press)) {
                mutableObjectList.add(interaction);
            } else if (interaction instanceof HoverInteraction$Exit) {
                mutableObjectList.remove(((HoverInteraction$Exit) interaction).getEnter());
            } else if (interaction instanceof FocusInteraction$Unfocus) {
                mutableObjectList.remove(((FocusInteraction$Unfocus) interaction).getFocus());
            } else if (interaction instanceof PressInteraction.Release) {
                mutableObjectList.remove(((PressInteraction.Release) interaction).getPress());
            } else if (interaction instanceof PressInteraction.Cancel) {
                mutableObjectList.remove(((PressInteraction.Cancel) interaction).getPress());
            }
            Object[] objArr = mutableObjectList.content;
            int i = mutableObjectList._size;
            int i2 = 0;
            for (int i3 = 0; i3 < i; i3++) {
                Interaction interaction2 = (Interaction) objArr[i3];
                if (interaction2 instanceof HoverInteraction$Enter) {
                    i2 |= 2;
                } else if (interaction2 instanceof FocusInteraction$Focus) {
                    i2 |= 1;
                } else if (interaction2 instanceof PressInteraction.Press) {
                    i2 |= 4;
                }
            }
            ((SnapshotMutableIntStateImpl) linkStateInteractionSourceObserver.interactionState).setIntValue(i2);
            return Unit.INSTANCE;
        }
    }

    public LinkStateInteractionSourceObserver(InteractionSource interactionSource) {
        this.interactionSource = interactionSource;
    }

    public final Object collectInteractionsForLinks(Continuation continuation) {
        MutableObjectList mutableObjectList = new MutableObjectList();
        Flow interactions = ((MutableInteractionSourceImpl) this.interactionSource).getInteractions();
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.$interactions = mutableObjectList;
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        Object objCollect = interactions.collect(anonymousClass2, continuation);
        return objCollect == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
    }

    public final boolean isFocused() {
        return (((SnapshotMutableIntStateImpl) this.interactionState).getIntValue() & 1) != 0;
    }

    public final boolean isHovered() {
        return (((SnapshotMutableIntStateImpl) this.interactionState).getIntValue() & 2) != 0;
    }

    public final boolean isPressed() {
        return (((SnapshotMutableIntStateImpl) this.interactionState).getIntValue() & 4) != 0;
    }
}
