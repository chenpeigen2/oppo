package androidx.navigationevent;

import android.window.BackEvent;
import android.window.OnBackAnimationCallback;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class OnBackInvokedInput$createOnBackAnimationCallback$1 implements OnBackAnimationCallback {
    public /* synthetic */ OnBackInvokedInput this$0;

    @Override // android.window.OnBackAnimationCallback
    public final void onBackCancelled() {
        this.this$0.dispatchOnBackCancelled();
    }

    @Override // android.window.OnBackInvokedCallback
    public final void onBackInvoked() {
        this.this$0.dispatchOnBackCompleted();
    }

    @Override // android.window.OnBackAnimationCallback
    public final void onBackProgressed(BackEvent backEvent) {
        this.this$0.dispatchOnBackProgressed(NavigationEventKt.toNavigationEvent(backEvent));
    }

    @Override // android.window.OnBackAnimationCallback
    public final void onBackStarted(BackEvent backEvent) {
        this.this$0.dispatchOnBackStarted(NavigationEventKt.toNavigationEvent(backEvent));
    }
}
