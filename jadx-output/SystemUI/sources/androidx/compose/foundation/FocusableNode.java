package androidx.compose.foundation;

import androidx.compose.foundation.interaction.FocusInteraction$Focus;
import androidx.compose.foundation.interaction.FocusInteraction$Unfocus;
import androidx.compose.foundation.interaction.Interaction;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.interaction.MutableInteractionSourceImpl;
import androidx.compose.foundation.lazy.layout.LazyLayoutPinnableItem;
import androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode$$ExternalSyntheticLambda2;
import androidx.compose.ui.focus.FocusDirection;
import androidx.compose.ui.focus.FocusState;
import androidx.compose.ui.focus.FocusStateImpl;
import androidx.compose.ui.focus.FocusTargetModifierNode;
import androidx.compose.ui.focus.FocusTargetModifierNodeKt;
import androidx.compose.ui.focus.FocusTargetNode;
import androidx.compose.ui.focus.Focusability;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.PinnableContainer;
import androidx.compose.ui.node.CompositionLocalConsumerModifierNode;
import androidx.compose.ui.node.DelegatingNode;
import androidx.compose.ui.node.GlobalPositionAwareModifierNode;
import androidx.compose.ui.node.ObserverModifierNode;
import androidx.compose.ui.node.ObserverModifierNodeKt;
import androidx.compose.ui.node.SemanticsModifierNode;
import androidx.compose.ui.node.SemanticsModifierNodeKt;
import androidx.compose.ui.node.TraversableNode;
import androidx.compose.ui.node.TraversableNodeKt;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DisposableHandle;
import kotlinx.coroutines.Job;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class FocusableNode extends DelegatingNode implements SemanticsModifierNode, GlobalPositionAwareModifierNode, CompositionLocalConsumerModifierNode, ObserverModifierNode, TraversableNode {
    private static final TraverseKey TraverseKey = new TraverseKey();
    private final FocusTargetModifierNode focusTargetNode;
    private FocusInteraction$Focus focusedInteraction;
    private LayoutCoordinates globalLayoutCoordinates;
    private MutableInteractionSource interactionSource;
    private final Function1 onFocusChange;
    private PinnableContainer.PinnedHandle pinnedHandle;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class TraverseKey {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.compose.foundation.FocusableNode$applySemantics$1, reason: invalid class name */
    final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function0 {
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Boolean.valueOf(((FocusableNode) this.receiver).requestFocus());
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.compose.foundation.FocusableNode$emitWithFallback$1, reason: invalid class name and case insensitive filesystem */
    final class C10381 extends SuspendLambda implements Function2 {
        final /* synthetic */ DisposableHandle $handler;
        final /* synthetic */ Interaction $interaction;
        final /* synthetic */ MutableInteractionSource $this_emitWithFallback;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C10381(MutableInteractionSource mutableInteractionSource, Interaction interaction, DisposableHandle disposableHandle, Continuation continuation) {
            super(2, continuation);
            this.$this_emitWithFallback = mutableInteractionSource;
            this.$interaction = interaction;
            this.$handler = disposableHandle;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new C10381(this.$this_emitWithFallback, this.$interaction, this.$handler, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C10381) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                MutableInteractionSource mutableInteractionSource = this.$this_emitWithFallback;
                Interaction interaction = this.$interaction;
                this.label = 1;
                if (((MutableInteractionSourceImpl) mutableInteractionSource).emit(interaction, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            DisposableHandle disposableHandle = this.$handler;
            if (disposableHandle != null) {
                disposableHandle.dispose();
            }
            return Unit.INSTANCE;
        }
    }

    public FocusableNode(MutableInteractionSource mutableInteractionSource, int i, Function1 function1) {
        this.interactionSource = mutableInteractionSource;
        this.onFocusChange = function1;
        this.focusTargetNode = (FocusTargetModifierNode) delegate(FocusTargetModifierNodeKt.m2783FocusTargetModifierNodePYyLHbc(i, new FocusableNode$focusTargetNode$1(2, this, FocusableNode.class, "onFocusStateChange", "onFocusStateChange(Landroidx/compose/ui/focus/FocusState;Landroidx/compose/ui/focus/FocusState;)V", 0)));
    }

    public static final void access$onFocusStateChange(FocusableNode focusableNode, FocusState focusState, FocusState focusState2) {
        boolean zIsFocused;
        FocusedBoundsObserverNode focusedBoundsObserver;
        if (focusableNode.isAttached && (zIsFocused = ((FocusStateImpl) focusState2).isFocused()) != ((FocusStateImpl) focusState).isFocused()) {
            Function1 function1 = focusableNode.onFocusChange;
            if (function1 != null) {
                function1.invoke(Boolean.valueOf(zIsFocused));
            }
            if (zIsFocused) {
                BuildersKt.launch$default(focusableNode.getCoroutineScope(), null, null, new FocusableNode$onFocusStateChange$1(focusableNode, null), 3);
                Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
                FocusableNode$$ExternalSyntheticLambda1 focusableNode$$ExternalSyntheticLambda1 = new FocusableNode$$ExternalSyntheticLambda1();
                focusableNode$$ExternalSyntheticLambda1.f$0 = ref$ObjectRef;
                focusableNode$$ExternalSyntheticLambda1.f$1 = focusableNode;
                VarHandle.storeStoreFence();
                ObserverModifierNodeKt.observeReads(focusableNode, focusableNode$$ExternalSyntheticLambda1);
                PinnableContainer pinnableContainer = (PinnableContainer) ref$ObjectRef.element;
                focusableNode.pinnedHandle = pinnableContainer != null ? pinnableContainer.pin() : null;
                LayoutCoordinates layoutCoordinates = focusableNode.globalLayoutCoordinates;
                if (layoutCoordinates != null && layoutCoordinates.isAttached$1() && (focusedBoundsObserver = focusableNode.getFocusedBoundsObserver()) != null) {
                    focusedBoundsObserver.onFocusBoundsChanged(focusableNode.globalLayoutCoordinates);
                }
            } else {
                PinnableContainer.PinnedHandle pinnedHandle = focusableNode.pinnedHandle;
                if (pinnedHandle != null) {
                    ((LazyLayoutPinnableItem) pinnedHandle).release();
                }
                focusableNode.pinnedHandle = null;
                FocusedBoundsObserverNode focusedBoundsObserver2 = focusableNode.getFocusedBoundsObserver();
                if (focusedBoundsObserver2 != null) {
                    focusedBoundsObserver2.onFocusBoundsChanged(null);
                }
            }
            SemanticsModifierNodeKt.invalidateSemantics(focusableNode);
            MutableInteractionSource mutableInteractionSource = focusableNode.interactionSource;
            if (mutableInteractionSource != null) {
                FocusInteraction$Focus focusInteraction$Focus = focusableNode.focusedInteraction;
                if (!zIsFocused) {
                    if (focusInteraction$Focus != null) {
                        focusableNode.emitWithFallback(mutableInteractionSource, new FocusInteraction$Unfocus(focusInteraction$Focus));
                        focusableNode.focusedInteraction = null;
                        return;
                    }
                    return;
                }
                if (focusInteraction$Focus != null) {
                    focusableNode.emitWithFallback(mutableInteractionSource, new FocusInteraction$Unfocus(focusInteraction$Focus));
                    focusableNode.focusedInteraction = null;
                }
                FocusInteraction$Focus focusInteraction$Focus2 = new FocusInteraction$Focus();
                focusableNode.emitWithFallback(mutableInteractionSource, focusInteraction$Focus2);
                focusableNode.focusedInteraction = focusInteraction$Focus2;
            }
        }
    }

    private final FocusedBoundsObserverNode getFocusedBoundsObserver() {
        if (!this.isAttached) {
            return null;
        }
        TraversableNode traversableNodeFindNearestAncestor = TraversableNodeKt.findNearestAncestor(this, FocusedBoundsObserverNode.TraverseKey);
        if (traversableNodeFindNearestAncestor instanceof FocusedBoundsObserverNode) {
            return (FocusedBoundsObserverNode) traversableNodeFindNearestAncestor;
        }
        return null;
    }

    @Override // androidx.compose.ui.node.SemanticsModifierNode
    public void applySemantics(SemanticsPropertyReceiver semanticsPropertyReceiver) {
        SemanticsPropertiesKt.setFocused(semanticsPropertyReceiver, ((FocusStateImpl) ((FocusTargetNode) this.focusTargetNode).getFocusState()).isFocused());
        SemanticsPropertiesKt.requestFocus(semanticsPropertyReceiver, null, new AnonymousClass1(0, this, FocusableNode.class, "requestFocus", "requestFocus()Z", 0));
    }

    public final void emitWithFallback(MutableInteractionSource mutableInteractionSource, Interaction interaction) {
        DisposableHandle disposableHandleInvokeOnCompletion;
        if (!this.isAttached) {
            ((MutableInteractionSourceImpl) mutableInteractionSource).tryEmit(interaction);
            return;
        }
        Job job = (Job) getCoroutineScope().getCoroutineContext().get(Job.Key);
        if (job != null) {
            FocusableNode$$ExternalSyntheticLambda0 focusableNode$$ExternalSyntheticLambda0 = new FocusableNode$$ExternalSyntheticLambda0();
            focusableNode$$ExternalSyntheticLambda0.f$0 = mutableInteractionSource;
            focusableNode$$ExternalSyntheticLambda0.f$1 = interaction;
            VarHandle.storeStoreFence();
            disposableHandleInvokeOnCompletion = job.invokeOnCompletion(focusableNode$$ExternalSyntheticLambda0);
        } else {
            disposableHandleInvokeOnCompletion = null;
        }
        BuildersKt.launch$default(getCoroutineScope(), null, null, new C10381(mutableInteractionSource, interaction, disposableHandleInvokeOnCompletion, null), 3);
    }

    public final FocusState getFocusState() {
        return ((FocusTargetNode) this.focusTargetNode).getFocusState();
    }

    @Override // androidx.compose.ui.Modifier.Node
    public boolean getShouldAutoInvalidate() {
        return false;
    }

    @Override // androidx.compose.ui.node.SemanticsModifierNode
    public /* bridge */ /* synthetic */ boolean getShouldClearDescendantSemantics() {
        return super.getShouldClearDescendantSemantics();
    }

    @Override // androidx.compose.ui.node.SemanticsModifierNode
    public /* bridge */ /* synthetic */ boolean getShouldMergeDescendantSemantics() {
        return super.getShouldMergeDescendantSemantics();
    }

    @Override // androidx.compose.ui.node.TraversableNode
    public Object getTraverseKey() {
        return TraverseKey;
    }

    @Override // androidx.compose.ui.node.GlobalPositionAwareModifierNode
    public void onGloballyPositioned(LayoutCoordinates layoutCoordinates) {
        FocusedBoundsObserverNode focusedBoundsObserver;
        this.globalLayoutCoordinates = layoutCoordinates;
        if (((FocusStateImpl) ((FocusTargetNode) this.focusTargetNode).getFocusState()).isFocused()) {
            if (!layoutCoordinates.isAttached$1()) {
                FocusedBoundsObserverNode focusedBoundsObserver2 = getFocusedBoundsObserver();
                if (focusedBoundsObserver2 != null) {
                    focusedBoundsObserver2.onFocusBoundsChanged(null);
                    return;
                }
                return;
            }
            LayoutCoordinates layoutCoordinates2 = this.globalLayoutCoordinates;
            if (layoutCoordinates2 == null || !layoutCoordinates2.isAttached$1() || (focusedBoundsObserver = getFocusedBoundsObserver()) == null) {
                return;
            }
            focusedBoundsObserver.onFocusBoundsChanged(this.globalLayoutCoordinates);
        }
    }

    @Override // androidx.compose.ui.node.ObserverModifierNode
    public final void onObservedReadsChanged() {
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        FocusableNode$$ExternalSyntheticLambda1 focusableNode$$ExternalSyntheticLambda1 = new FocusableNode$$ExternalSyntheticLambda1();
        focusableNode$$ExternalSyntheticLambda1.f$0 = ref$ObjectRef;
        focusableNode$$ExternalSyntheticLambda1.f$1 = this;
        VarHandle.storeStoreFence();
        ObserverModifierNodeKt.observeReads(this, focusableNode$$ExternalSyntheticLambda1);
        PinnableContainer pinnableContainer = (PinnableContainer) ref$ObjectRef.element;
        if (((FocusStateImpl) ((FocusTargetNode) this.focusTargetNode).getFocusState()).isFocused()) {
            PinnableContainer.PinnedHandle pinnedHandle = this.pinnedHandle;
            if (pinnedHandle != null) {
                ((LazyLayoutPinnableItem) pinnedHandle).release();
            }
            this.pinnedHandle = pinnableContainer != null ? pinnableContainer.pin() : null;
        }
    }

    @Override // androidx.compose.ui.Modifier.Node
    public final void onReset() {
        PinnableContainer.PinnedHandle pinnedHandle = this.pinnedHandle;
        if (pinnedHandle != null) {
            ((LazyLayoutPinnableItem) pinnedHandle).release();
        }
        this.pinnedHandle = null;
    }

    public final boolean requestFocus() {
        return ((FocusTargetNode) this.focusTargetNode).m2787requestFocus3ESFkO8(FocusDirection.Companion.m2760getEnterdhqQ8s());
    }

    public final void update(MutableInteractionSource mutableInteractionSource) {
        FocusInteraction$Focus focusInteraction$Focus;
        if (Intrinsics.areEqual(this.interactionSource, mutableInteractionSource)) {
            return;
        }
        MutableInteractionSource mutableInteractionSource2 = this.interactionSource;
        if (mutableInteractionSource2 != null && (focusInteraction$Focus = this.focusedInteraction) != null) {
            ((MutableInteractionSourceImpl) mutableInteractionSource2).tryEmit(new FocusInteraction$Unfocus(focusInteraction$Focus));
        }
        this.focusedInteraction = null;
        this.interactionSource = mutableInteractionSource;
    }

    public /* synthetic */ FocusableNode(MutableInteractionSource mutableInteractionSource, TextFieldDecoratorModifierNode$$ExternalSyntheticLambda2 textFieldDecoratorModifierNode$$ExternalSyntheticLambda2, int i) {
        this(mutableInteractionSource, Focusability.Companion.m2795getAlwaysLCbbffg(), (i & 4) != 0 ? null : textFieldDecoratorModifierNode$$ExternalSyntheticLambda2);
    }
}
