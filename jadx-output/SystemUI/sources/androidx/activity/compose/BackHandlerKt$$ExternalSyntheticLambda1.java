package androidx.activity.compose;

import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class BackHandlerKt$$ExternalSyntheticLambda1 implements Function1 {
    public /* synthetic */ ComposeBackHandler f$0;
    public /* synthetic */ boolean f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ComposeBackHandler composeBackHandler = this.f$0;
        composeBackHandler.setBackEnabled(this.f$1);
        BackHandlerKt$BackHandler$lambda$3$0$$inlined$onStopOrDispose$1 backHandlerKt$BackHandler$lambda$3$0$$inlined$onStopOrDispose$1 = new BackHandlerKt$BackHandler$lambda$3$0$$inlined$onStopOrDispose$1();
        backHandlerKt$BackHandler$lambda$3$0$$inlined$onStopOrDispose$1.$handler$inlined = composeBackHandler;
        VarHandle.storeStoreFence();
        return backHandlerKt$BackHandler$lambda$3$0$$inlined$onStopOrDispose$1;
    }
}
