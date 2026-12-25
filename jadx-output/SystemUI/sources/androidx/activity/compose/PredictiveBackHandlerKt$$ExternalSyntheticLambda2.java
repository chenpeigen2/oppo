package androidx.activity.compose;

import androidx.activity.compose.internal.BackHandlerDispatcherCompat;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class PredictiveBackHandlerKt$$ExternalSyntheticLambda2 implements Function1 {
    public /* synthetic */ BackHandlerDispatcherCompat f$0;
    public /* synthetic */ ComposePredictiveBackHandler f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        BackHandlerDispatcherCompat backHandlerDispatcherCompat = this.f$0;
        ComposePredictiveBackHandler composePredictiveBackHandler = this.f$1;
        backHandlerDispatcherCompat.addHandler(composePredictiveBackHandler);
        PredictiveBackHandlerKt$PredictiveBackHandler$lambda$4$0$$inlined$onDispose$1 predictiveBackHandlerKt$PredictiveBackHandler$lambda$4$0$$inlined$onDispose$1 = new PredictiveBackHandlerKt$PredictiveBackHandler$lambda$4$0$$inlined$onDispose$1();
        predictiveBackHandlerKt$PredictiveBackHandler$lambda$4$0$$inlined$onDispose$1.$dispatcher$inlined = backHandlerDispatcherCompat;
        predictiveBackHandlerKt$PredictiveBackHandler$lambda$4$0$$inlined$onDispose$1.$handler$inlined = composePredictiveBackHandler;
        VarHandle.storeStoreFence();
        return predictiveBackHandlerKt$PredictiveBackHandler$lambda$4$0$$inlined$onDispose$1;
    }
}
