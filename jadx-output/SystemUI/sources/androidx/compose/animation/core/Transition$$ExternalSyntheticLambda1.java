package androidx.compose.animation.core;

import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class Transition$$ExternalSyntheticLambda1 implements Function1 {
    public /* synthetic */ CoroutineScope f$0;
    public /* synthetic */ Transition f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        BuildersKt.launch$default(this.f$0, null, CoroutineStart.UNDISPATCHED, new Transition$animateTo$1$1$1(this.f$1, null), 1);
        return new Transition$animateTo$lambda$2$0$$inlined$onDispose$1();
    }
}
