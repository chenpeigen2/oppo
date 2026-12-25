package androidx.navigationevent;

import androidx.navigationevent.NavigationEventTransitionState;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class NavigationEventHandler {
    private List<NavigationEventInfo> backInfo;
    private NavigationEventInfo currentInfo;
    private NavigationEventDispatcher dispatcher;
    private List<NavigationEventInfo> forwardInfo;
    public boolean isBackEnabled;
    public boolean isForwardEnabled;
    private NavigationEventTransitionState transitionState;

    public NavigationEventHandler(NavigationEventInfo navigationEventInfo, boolean z, boolean z2) {
        this.currentInfo = navigationEventInfo;
        this.backInfo = CollectionsKt__CollectionsKt.emptyList();
        this.forwardInfo = CollectionsKt__CollectionsKt.emptyList();
        this.transitionState = NavigationEventTransitionState.Idle.INSTANCE;
        this.isBackEnabled = z;
        this.isForwardEnabled = z2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void setInfo$default(NavigationEventHandler navigationEventHandler, NavigationEventInfo navigationEventInfo, List list, int i) {
        if ((i & 2) != 0) {
            list = CollectionsKt__CollectionsKt.emptyList();
        }
        navigationEventHandler.setInfo(navigationEventInfo, list, CollectionsKt__CollectionsKt.emptyList());
    }

    public final void doOnBackCancelled$navigationevent() {
        this.transitionState = NavigationEventTransitionState.Idle.INSTANCE;
        onBackCancelled();
    }

    public final void doOnBackCompleted$navigationevent() {
        this.transitionState = NavigationEventTransitionState.Idle.INSTANCE;
        onBackCompleted();
    }

    public final void doOnBackProgressed$navigationevent(NavigationEvent navigationEvent) {
        this.transitionState = new NavigationEventTransitionState.InProgress(navigationEvent, -1);
        onBackProgressed(navigationEvent);
    }

    public final void doOnBackStarted$navigationevent(NavigationEvent navigationEvent) {
        this.transitionState = new NavigationEventTransitionState.InProgress(navigationEvent, -1);
        onBackStarted(navigationEvent);
    }

    public final void doOnForwardCancelled$navigationevent() {
        this.transitionState = NavigationEventTransitionState.Idle.INSTANCE;
    }

    public final void doOnForwardCompleted$navigationevent() {
        this.transitionState = NavigationEventTransitionState.Idle.INSTANCE;
        throw new UnsupportedOperationException("A handler that receives a 'forwardCompleted' event must override 'onForwardCompleted()' to handle the callback.");
    }

    public final void doOnForwardProgressed$navigationevent(NavigationEvent navigationEvent) {
        this.transitionState = new NavigationEventTransitionState.InProgress(navigationEvent, 1);
        onForwardProgressed(navigationEvent);
    }

    public final void doOnForwardStarted$navigationevent(NavigationEvent navigationEvent) {
        this.transitionState = new NavigationEventTransitionState.InProgress(navigationEvent, 1);
        onForwardStarted(navigationEvent);
    }

    public final List<NavigationEventInfo> getBackInfo() {
        return this.backInfo;
    }

    public final NavigationEventInfo getCurrentInfo() {
        return this.currentInfo;
    }

    public final NavigationEventDispatcher getDispatcher$navigationevent() {
        return this.dispatcher;
    }

    public final List<NavigationEventInfo> getForwardInfo() {
        return this.forwardInfo;
    }

    public final NavigationEventTransitionState getTransitionState() {
        return this.transitionState;
    }

    public final boolean isBackEnabled() {
        NavigationEventDispatcher navigationEventDispatcher = this.dispatcher;
        if (navigationEventDispatcher == null || navigationEventDispatcher.isEnabled()) {
            return this.isBackEnabled;
        }
        return false;
    }

    public final boolean isForwardEnabled() {
        NavigationEventDispatcher navigationEventDispatcher = this.dispatcher;
        if (navigationEventDispatcher == null || navigationEventDispatcher.isEnabled()) {
            return this.isForwardEnabled;
        }
        return false;
    }

    public void onBackCancelled() {
    }

    public void onBackCompleted() {
        throw new UnsupportedOperationException("A handler that receives a 'backCompleted' event must override 'onBackCompleted()' to handle the callback.");
    }

    public void onBackProgressed(NavigationEvent navigationEvent) {
    }

    public void onBackStarted(NavigationEvent navigationEvent) {
    }

    public void onForwardProgressed(NavigationEvent navigationEvent) {
    }

    public void onForwardStarted(NavigationEvent navigationEvent) {
    }

    public final void remove() {
        NavigationEventDispatcher navigationEventDispatcher = this.dispatcher;
        if (navigationEventDispatcher != null) {
            navigationEventDispatcher.removeHandler$navigationevent(this);
        }
    }

    public final void setBackEnabled(boolean z) {
        NavigationEventProcessor sharedProcessor$navigationevent;
        if (this.isBackEnabled == z) {
            return;
        }
        this.isBackEnabled = z;
        NavigationEventDispatcher navigationEventDispatcher = this.dispatcher;
        if (navigationEventDispatcher == null || (sharedProcessor$navigationevent = navigationEventDispatcher.getSharedProcessor$navigationevent()) == null) {
            return;
        }
        sharedProcessor$navigationevent.refreshEnabledHandlers();
    }

    public final void setDispatcher$navigationevent(NavigationEventDispatcher navigationEventDispatcher) {
        this.dispatcher = navigationEventDispatcher;
    }

    public final void setForwardEnabled(boolean z) {
        NavigationEventProcessor sharedProcessor$navigationevent;
        if (this.isForwardEnabled == z) {
            return;
        }
        this.isForwardEnabled = z;
        NavigationEventDispatcher navigationEventDispatcher = this.dispatcher;
        if (navigationEventDispatcher == null || (sharedProcessor$navigationevent = navigationEventDispatcher.getSharedProcessor$navigationevent()) == null) {
            return;
        }
        sharedProcessor$navigationevent.refreshEnabledHandlers();
    }

    public final void setInfo(NavigationEventInfo navigationEventInfo, List<NavigationEventInfo> list, List<NavigationEventInfo> list2) {
        NavigationEventProcessor sharedProcessor$navigationevent;
        this.currentInfo = navigationEventInfo;
        this.backInfo = list;
        this.forwardInfo = list2;
        NavigationEventDispatcher navigationEventDispatcher = this.dispatcher;
        if (navigationEventDispatcher == null || (sharedProcessor$navigationevent = navigationEventDispatcher.getSharedProcessor$navigationevent()) == null) {
            return;
        }
        sharedProcessor$navigationevent.updateEnabledHandlerInfo$navigationevent(this);
    }

    public final void setInfo(NavigationEventInfo navigationEventInfo, List<NavigationEventInfo> list) {
        setInfo$default(this, navigationEventInfo, list, 4);
    }

    public final void setInfo(NavigationEventInfo navigationEventInfo) {
        setInfo$default(this, navigationEventInfo, null, 6);
    }

    public NavigationEventHandler(NavigationEventInfo navigationEventInfo, boolean z) {
        this(navigationEventInfo, z, false);
    }
}
