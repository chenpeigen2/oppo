package androidx.activity.compose.internal;

import androidx.activity.OnBackPressedDispatcher;
import androidx.navigationevent.NavigationEventDispatcher;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class BackHandlerDispatcherCompat {
    private final NavigationEventDispatcher navigationEventDispatcher;
    private final OnBackPressedDispatcher onBackPressedDispatcher;

    /* JADX WARN: Multi-variable type inference failed */
    public BackHandlerDispatcherCompat(NavigationEventDispatcher navigationEventDispatcher, OnBackPressedDispatcher onBackPressedDispatcher) {
        this.navigationEventDispatcher = navigationEventDispatcher;
        this.onBackPressedDispatcher = onBackPressedDispatcher;
        if ((navigationEventDispatcher == null ? onBackPressedDispatcher : navigationEventDispatcher) != null) {
            return;
        }
        Path$$ExternalSyntheticBUOutline0.m("At least one dispatcher (NavigationEventDispatcher or OnBackPressedDispatcher) must be non-null.");
        throw null;
    }

    public final void addHandler(BackHandlerCompat backHandlerCompat) {
        NavigationEventDispatcher navigationEventDispatcher = this.navigationEventDispatcher;
        if (navigationEventDispatcher != null) {
            navigationEventDispatcher.addHandler(backHandlerCompat.getNavigationEventHandler(), 1);
            return;
        }
        OnBackPressedDispatcher onBackPressedDispatcher = this.onBackPressedDispatcher;
        if (onBackPressedDispatcher != null) {
            onBackPressedDispatcher.addCallback(backHandlerCompat.getOnBackPressedCallback());
        } else {
            Path$$ExternalSyntheticBUOutline0.m$1("Unreachable");
        }
    }

    public final void removeHandler(BackHandlerCompat backHandlerCompat) throws Exception {
        if (this.navigationEventDispatcher != null) {
            backHandlerCompat.getNavigationEventHandler().remove();
        } else if (this.onBackPressedDispatcher != null) {
            backHandlerCompat.getOnBackPressedCallback().remove();
        } else {
            Path$$ExternalSyntheticBUOutline0.m$1("Unreachable");
        }
    }
}
