package androidx.activity;

import androidx.lifecycle.Lifecycle;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class ComponentActivity$$ExternalSyntheticLambda10 implements Runnable {
    public /* synthetic */ ComponentActivity f$0;
    public /* synthetic */ OnBackPressedDispatcher f$1;

    @Override // java.lang.Runnable
    public final void run() {
        ComponentActivity componentActivity = this.f$0;
        OnBackPressedDispatcher onBackPressedDispatcher = this.f$1;
        Lifecycle lifecycle = componentActivity.getLifecycle();
        ComponentActivity$$ExternalSyntheticLambda12 componentActivity$$ExternalSyntheticLambda12 = new ComponentActivity$$ExternalSyntheticLambda12();
        componentActivity$$ExternalSyntheticLambda12.f$0 = onBackPressedDispatcher;
        componentActivity$$ExternalSyntheticLambda12.f$1 = componentActivity;
        VarHandle.storeStoreFence();
        lifecycle.addObserver(componentActivity$$ExternalSyntheticLambda12);
    }
}
