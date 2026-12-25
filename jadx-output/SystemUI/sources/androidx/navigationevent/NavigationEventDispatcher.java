package androidx.navigationevent;

import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.collection.MutableOrderedScatterSet;
import androidx.collection.OrderedScatterSetKt;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class NavigationEventDispatcher {
    public static final Companion Companion = new Companion();
    private final MutableOrderedScatterSet childDispatchers;
    private final MutableOrderedScatterSet handlers;
    private final MutableOrderedScatterSet inputs;
    public boolean isEnabled;
    private final OnBackCompletedFallback onBackCompletedFallback;
    private final OnForwardCompletedFallback onForwardCompletedFallback;
    private NavigationEventDispatcher parent;
    private final NavigationEventProcessor sharedProcessor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public NavigationEventDispatcher(NavigationEventDispatcher navigationEventDispatcher, OnBackCompletedFallback onBackCompletedFallback) {
        NavigationEventProcessor navigationEventProcessor;
        this.parent = navigationEventDispatcher;
        this.onBackCompletedFallback = onBackCompletedFallback;
        this.isEnabled = true;
        this.sharedProcessor = (navigationEventDispatcher == null || (navigationEventProcessor = navigationEventDispatcher.sharedProcessor) == null) ? new NavigationEventProcessor() : navigationEventProcessor;
        this.childDispatchers = OrderedScatterSetKt.mutableOrderedScatterSetOf();
        this.handlers = OrderedScatterSetKt.mutableOrderedScatterSetOf();
        this.inputs = OrderedScatterSetKt.mutableOrderedScatterSetOf();
        NavigationEventDispatcher navigationEventDispatcher2 = this.parent;
        if (navigationEventDispatcher2 != null) {
            navigationEventDispatcher2.childDispatchers.plusAssign(this);
        }
    }

    public final void addHandler(NavigationEventHandler navigationEventHandler, int i) {
        checkInvariants();
        if (this.handlers.add(navigationEventHandler)) {
            this.sharedProcessor.addHandler(this, navigationEventHandler, i);
        }
    }

    public final void addInput(NavigationEventInput navigationEventInput, int i) {
        checkInvariants();
        if (i != 1 && i != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1((Object) ListPopupWindow$$ExternalSyntheticOutline0.m(i, "Unsupported priority value: "));
        } else if (this.inputs.add(navigationEventInput)) {
            this.sharedProcessor.addInput(this, navigationEventInput, i);
        }
    }

    public final void checkInvariants() {
        if (isDisposed()) {
            Path$$ExternalSyntheticBUOutline0.m$1("This NavigationEventDispatcher has already been disposed and cannot be used.");
        }
    }

    public final void dispatchOnCancelled$navigationevent(NavigationEventInput navigationEventInput, int i) {
        checkInvariants();
        if (isEnabled()) {
            this.sharedProcessor.dispatchOnCancelled(navigationEventInput, i);
        }
    }

    public final void dispatchOnCompleted$navigationevent(NavigationEventInput navigationEventInput, int i) {
        checkInvariants();
        if (isEnabled()) {
            this.sharedProcessor.dispatchOnCompleted(navigationEventInput, i, this.onBackCompletedFallback, null);
        }
    }

    public final void dispatchOnProgressed$navigationevent(NavigationEventInput navigationEventInput, int i, NavigationEvent navigationEvent) {
        checkInvariants();
        if (isEnabled()) {
            this.sharedProcessor.dispatchOnProgressed(navigationEventInput, i, navigationEvent);
        }
    }

    public final void dispatchOnStarted$navigationevent(NavigationEventInput navigationEventInput, int i, NavigationEvent navigationEvent) {
        checkInvariants();
        if (isEnabled()) {
            this.sharedProcessor.dispatchOnStarted(navigationEventInput, i, navigationEvent);
        }
    }

    public final MutableOrderedScatterSet getChildDispatchers$navigationevent() {
        return this.childDispatchers;
    }

    public final StateFlow getHistory() {
        return this.sharedProcessor.getHistory();
    }

    public final NavigationEventProcessor getSharedProcessor$navigationevent() {
        return this.sharedProcessor;
    }

    public final StateFlow getTransitionState() {
        return this.sharedProcessor.getTransitionState();
    }

    public final boolean isDisposed() {
        NavigationEventDispatcher navigationEventDispatcher = this.parent;
        return navigationEventDispatcher != null && navigationEventDispatcher.isDisposed();
    }

    public final boolean isEnabled() {
        NavigationEventDispatcher navigationEventDispatcher = this.parent;
        if (navigationEventDispatcher == null || navigationEventDispatcher.isEnabled()) {
            return this.isEnabled;
        }
        return false;
    }

    public final void removeHandler$navigationevent(NavigationEventHandler navigationEventHandler) {
        if (this.handlers.remove(navigationEventHandler)) {
            this.sharedProcessor.removeHandler(navigationEventHandler);
        }
    }

    public final void removeInput(NavigationEventInput navigationEventInput) {
        checkInvariants();
        if (this.inputs.remove(navigationEventInput)) {
            this.sharedProcessor.removeInput(navigationEventInput);
        }
    }

    public final void setEnabled(boolean z) {
        checkInvariants();
        if (this.isEnabled == z) {
            return;
        }
        this.isEnabled = z;
        this.sharedProcessor.refreshEnabledHandlers();
    }

    public final void addHandler(NavigationEventHandler navigationEventHandler) {
        addHandler(navigationEventHandler, 1);
    }

    public final void addInput(NavigationEventInput navigationEventInput) {
        checkInvariants();
        if (this.inputs.add(navigationEventInput)) {
            this.sharedProcessor.addInput(this, navigationEventInput, -1);
        }
    }

    public NavigationEventDispatcher(OnBackCompletedFallback onBackCompletedFallback) {
        this((NavigationEventDispatcher) null, onBackCompletedFallback);
    }

    public NavigationEventDispatcher(OnBackCompletedFallback onBackCompletedFallback, OnForwardCompletedFallback onForwardCompletedFallback) {
        this((NavigationEventDispatcher) null, onBackCompletedFallback);
    }

    public NavigationEventDispatcher(NavigationEventDispatcher navigationEventDispatcher) {
        this(navigationEventDispatcher, (OnBackCompletedFallback) null);
    }
}
