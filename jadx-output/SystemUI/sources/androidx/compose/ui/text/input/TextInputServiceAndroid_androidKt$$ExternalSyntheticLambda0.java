package androidx.compose.ui.text.input;

import android.view.Choreographer;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class TextInputServiceAndroid_androidKt$$ExternalSyntheticLambda0 implements Executor {
    public /* synthetic */ Choreographer f$0;

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        Choreographer choreographer = this.f$0;
        TextInputServiceAndroid_androidKt$$ExternalSyntheticLambda1 textInputServiceAndroid_androidKt$$ExternalSyntheticLambda1 = new TextInputServiceAndroid_androidKt$$ExternalSyntheticLambda1();
        textInputServiceAndroid_androidKt$$ExternalSyntheticLambda1.f$0 = runnable;
        VarHandle.storeStoreFence();
        choreographer.postFrameCallback(textInputServiceAndroid_androidKt$$ExternalSyntheticLambda1);
    }
}
