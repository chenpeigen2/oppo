package androidx.compose.foundation;

import androidx.compose.ui.layout.PinnableContainerKt;
import androidx.compose.ui.node.CompositionLocalConsumerModifierNodeKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref$ObjectRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class FocusableNode$$ExternalSyntheticLambda1 implements Function0 {
    public /* synthetic */ Ref$ObjectRef f$0;
    public /* synthetic */ FocusableNode f$1;

    /* JADX WARN: Type inference failed for: r2v2, types: [T, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        this.f$0.element = CompositionLocalConsumerModifierNodeKt.currentValueOf(this.f$1, PinnableContainerKt.getLocalPinnableContainer());
        return Unit.INSTANCE;
    }
}
