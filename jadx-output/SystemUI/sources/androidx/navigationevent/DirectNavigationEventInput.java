package androidx.navigationevent;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class DirectNavigationEventInput extends NavigationEventInput {
    public final void backProgressed(NavigationEvent navigationEvent) {
        dispatchOnBackProgressed(navigationEvent);
    }

    public final void backStarted(NavigationEvent navigationEvent) {
        dispatchOnBackStarted(navigationEvent);
    }

    public final void forwardProgressed(NavigationEvent navigationEvent) {
        dispatchOnForwardProgressed(navigationEvent);
    }

    public final void forwardStarted(NavigationEvent navigationEvent) {
        dispatchOnForwardStarted(navigationEvent);
    }
}
