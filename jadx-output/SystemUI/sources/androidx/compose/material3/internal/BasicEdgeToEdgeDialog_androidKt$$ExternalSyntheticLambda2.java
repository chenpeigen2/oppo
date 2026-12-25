package androidx.compose.material3.internal;

import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class BasicEdgeToEdgeDialog_androidKt$$ExternalSyntheticLambda2 implements Function1 {
    public /* synthetic */ DialogWrapper f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        DialogWrapper dialogWrapper = this.f$0;
        dialogWrapper.show();
        BasicEdgeToEdgeDialog_androidKt$BasicEdgeToEdgeDialog$lambda$5$0$$inlined$onDispose$1 basicEdgeToEdgeDialog_androidKt$BasicEdgeToEdgeDialog$lambda$5$0$$inlined$onDispose$1 = new BasicEdgeToEdgeDialog_androidKt$BasicEdgeToEdgeDialog$lambda$5$0$$inlined$onDispose$1();
        basicEdgeToEdgeDialog_androidKt$BasicEdgeToEdgeDialog$lambda$5$0$$inlined$onDispose$1.$dialog$inlined = dialogWrapper;
        VarHandle.storeStoreFence();
        return basicEdgeToEdgeDialog_androidKt$BasicEdgeToEdgeDialog$lambda$5$0$$inlined$onDispose$1;
    }
}
