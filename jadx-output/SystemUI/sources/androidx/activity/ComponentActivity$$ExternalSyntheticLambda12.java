package androidx.activity;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class ComponentActivity$$ExternalSyntheticLambda12 implements LifecycleEventObserver {
    public /* synthetic */ OnBackPressedDispatcher f$0;
    public /* synthetic */ ComponentActivity f$1;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        OnBackPressedDispatcher onBackPressedDispatcher = this.f$0;
        ComponentActivity componentActivity = this.f$1;
        if (event == Lifecycle.Event.ON_CREATE) {
            onBackPressedDispatcher.setOnBackInvokedDispatcher(componentActivity.getOnBackInvokedDispatcher());
        }
    }
}
