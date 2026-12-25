package androidx.compose.foundation;

import androidx.compose.foundation.gestures.ScrollableContainerNode;
import androidx.compose.ui.node.TraversableNode;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$BooleanRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class ClickableKt$$ExternalSyntheticLambda2 implements Function1 {
    public /* synthetic */ Ref$BooleanRef f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Ref$BooleanRef ref$BooleanRef = this.f$0;
        boolean z = ref$BooleanRef.element || ((ScrollableContainerNode) ((TraversableNode) obj)).getEnabled();
        ref$BooleanRef.element = z;
        return Boolean.valueOf(!z);
    }
}
