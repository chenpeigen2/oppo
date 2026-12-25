package androidx.compose.ui.node;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class BackwardsCompatNodeKt {
    public static final /* synthetic */ int $r8$clinit = 0;
    private static final BackwardsCompatNodeKt$DetachedModifierLocalReadScope$1 DetachedModifierLocalReadScope = new BackwardsCompatNodeKt$DetachedModifierLocalReadScope$1();
    private static final Function1 onDrawCacheReadsChanged = new Function1() { // from class: androidx.compose.ui.node.BackwardsCompatNodeKt$onDrawCacheReadsChanged$1
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            BackwardsCompatNode backwardsCompatNode = (BackwardsCompatNode) obj;
            backwardsCompatNode.getClass();
            DrawModifierNodeKt.invalidateDraw(backwardsCompatNode);
            return Unit.INSTANCE;
        }
    };
    private static final Function1 updateModifierLocalConsumer = new Function1() { // from class: androidx.compose.ui.node.BackwardsCompatNodeKt$updateModifierLocalConsumer$1
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            ((BackwardsCompatNode) obj).updateModifierLocalConsumer();
            return Unit.INSTANCE;
        }
    };
}
