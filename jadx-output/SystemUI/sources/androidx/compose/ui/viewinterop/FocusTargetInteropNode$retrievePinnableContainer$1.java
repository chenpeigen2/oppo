package androidx.compose.ui.viewinterop;

import androidx.compose.ui.layout.PinnableContainer;
import androidx.compose.ui.layout.PinnableContainerKt;
import androidx.compose.ui.node.CompositionLocalConsumerModifierNodeKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref$ObjectRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
final class FocusTargetInteropNode$retrievePinnableContainer$1 extends Lambda implements Function0 {
    final /* synthetic */ Ref$ObjectRef<PinnableContainer> $container;
    final /* synthetic */ FocusTargetInteropNode this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FocusTargetInteropNode$retrievePinnableContainer$1(Ref$ObjectRef ref$ObjectRef, FocusTargetInteropNode focusTargetInteropNode) {
        super(0);
        this.$container = ref$ObjectRef;
        this.this$0 = focusTargetInteropNode;
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [T, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        this.$container.element = CompositionLocalConsumerModifierNodeKt.currentValueOf(this.this$0, PinnableContainerKt.getLocalPinnableContainer());
        return Unit.INSTANCE;
    }
}
