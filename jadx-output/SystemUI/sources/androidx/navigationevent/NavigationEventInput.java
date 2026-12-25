package androidx.navigationevent;

import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class NavigationEventInput {
    private NavigationEventDispatcher dispatcher;
    public boolean isPredictiveBackInProgress;
    public boolean isPredictiveForwardInProgress;

    public final void dispatchOnBackCancelled() {
        NavigationEventDispatcher navigationEventDispatcher = this.dispatcher;
        if (navigationEventDispatcher == null) {
            Path$$ExternalSyntheticBUOutline0.m$1("This input is not added to any dispatcher.");
            return;
        }
        if (!this.isPredictiveBackInProgress) {
            navigationEventDispatcher.dispatchOnStarted$navigationevent(this, -1, null);
        }
        navigationEventDispatcher.dispatchOnCancelled$navigationevent(this, -1);
        this.isPredictiveBackInProgress = false;
    }

    public final void dispatchOnBackCompleted() {
        NavigationEventDispatcher navigationEventDispatcher = this.dispatcher;
        if (navigationEventDispatcher == null) {
            Path$$ExternalSyntheticBUOutline0.m$1("This input is not added to any dispatcher.");
            return;
        }
        if (!this.isPredictiveBackInProgress) {
            navigationEventDispatcher.dispatchOnStarted$navigationevent(this, -1, null);
        }
        navigationEventDispatcher.dispatchOnCompleted$navigationevent(this, -1);
        this.isPredictiveBackInProgress = false;
    }

    public final void dispatchOnBackProgressed(NavigationEvent navigationEvent) {
        NavigationEventDispatcher navigationEventDispatcher = this.dispatcher;
        if (navigationEventDispatcher == null) {
            Path$$ExternalSyntheticBUOutline0.m$1("This input is not added to any dispatcher.");
        } else if (this.isPredictiveBackInProgress) {
            navigationEventDispatcher.dispatchOnProgressed$navigationevent(this, -1, navigationEvent);
        }
    }

    public final void dispatchOnBackStarted(NavigationEvent navigationEvent) {
        NavigationEventDispatcher navigationEventDispatcher = this.dispatcher;
        if (navigationEventDispatcher == null) {
            Path$$ExternalSyntheticBUOutline0.m$1("This input is not added to any dispatcher.");
        } else {
            if (this.isPredictiveBackInProgress) {
                return;
            }
            navigationEventDispatcher.dispatchOnStarted$navigationevent(this, -1, navigationEvent);
            this.isPredictiveBackInProgress = true;
        }
    }

    public final void dispatchOnForwardProgressed(NavigationEvent navigationEvent) {
        NavigationEventDispatcher navigationEventDispatcher = this.dispatcher;
        if (navigationEventDispatcher == null) {
            Path$$ExternalSyntheticBUOutline0.m$1("This input is not added to any dispatcher.");
        } else if (this.isPredictiveForwardInProgress) {
            navigationEventDispatcher.dispatchOnProgressed$navigationevent(this, 1, navigationEvent);
        }
    }

    public final void dispatchOnForwardStarted(NavigationEvent navigationEvent) {
        NavigationEventDispatcher navigationEventDispatcher = this.dispatcher;
        if (navigationEventDispatcher == null) {
            Path$$ExternalSyntheticBUOutline0.m$1("This input is not added to any dispatcher.");
        } else {
            if (this.isPredictiveForwardInProgress) {
                return;
            }
            navigationEventDispatcher.dispatchOnStarted$navigationevent(this, 1, navigationEvent);
            this.isPredictiveForwardInProgress = true;
        }
    }

    public final void doOnAdded$navigationevent(NavigationEventDispatcher navigationEventDispatcher) {
        onAdded(navigationEventDispatcher);
    }

    public final void doOnHistoryChanged$navigationevent(NavigationEventHistory navigationEventHistory) {
        onHistoryChanged(navigationEventHistory);
    }

    public final NavigationEventDispatcher getDispatcher$navigationevent() {
        return this.dispatcher;
    }

    public void onAdded(NavigationEventDispatcher navigationEventDispatcher) {
    }

    public void onHasEnabledHandlersChanged(boolean z) {
    }

    public void onHistoryChanged(NavigationEventHistory navigationEventHistory) {
    }

    public void onRemoved() {
    }

    public final void setDispatcher$navigationevent(NavigationEventDispatcher navigationEventDispatcher) {
        this.dispatcher = navigationEventDispatcher;
    }
}
