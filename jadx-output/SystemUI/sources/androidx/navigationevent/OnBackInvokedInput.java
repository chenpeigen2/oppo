package androidx.navigationevent;

import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class OnBackInvokedInput extends NavigationEventInput {
    public boolean backInvokedCallbackRegistered;
    private final OnBackInvokedCallback onBackInvokedCallback;
    public final int onBackInvokedCallbackPriority;
    private final OnBackInvokedDispatcher onBackInvokedDispatcher;

    public OnBackInvokedInput(OnBackInvokedDispatcher onBackInvokedDispatcher, int i) {
        this.onBackInvokedDispatcher = onBackInvokedDispatcher;
        this.onBackInvokedCallbackPriority = i;
        OnBackInvokedInput$createOnBackAnimationCallback$1 onBackInvokedInput$createOnBackAnimationCallback$1 = new OnBackInvokedInput$createOnBackAnimationCallback$1();
        onBackInvokedInput$createOnBackAnimationCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.onBackInvokedCallback = onBackInvokedInput$createOnBackAnimationCallback$1;
    }

    @Override // androidx.navigationevent.NavigationEventInput
    public final void onHasEnabledHandlersChanged(boolean z) {
        updateBackInvokedCallbackState(z);
    }

    @Override // androidx.navigationevent.NavigationEventInput
    public final void onRemoved() {
        updateBackInvokedCallbackState(false);
    }

    public final void updateBackInvokedCallbackState(boolean z) {
        if (z && !this.backInvokedCallbackRegistered) {
            this.onBackInvokedDispatcher.registerOnBackInvokedCallback(this.onBackInvokedCallbackPriority, this.onBackInvokedCallback);
            this.backInvokedCallbackRegistered = true;
        } else {
            if (z || !this.backInvokedCallbackRegistered) {
                return;
            }
            this.onBackInvokedDispatcher.unregisterOnBackInvokedCallback(this.onBackInvokedCallback);
            this.backInvokedCallbackRegistered = false;
        }
    }
}
