package androidx.navigationevent;

import androidx.activity.OnBackPressedDispatcher$OnBackPressedEventInput$$ExternalSyntheticLambda0;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.collection.MutableOrderedScatterSet;
import androidx.collection.OrderedScatterSetKt;
import androidx.lifecycle.Lifecycle$Event$$ExternalSyntheticBUOutline0;
import androidx.navigationevent.NavigationEventTransitionState;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.collections.ArrayDeque;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class NavigationEventProcessor {
    private final MutableStateFlow _history;
    private final MutableStateFlow _transitionState;
    private final ArrayDeque defaultHandlers;
    private final MutableOrderedScatterSet defaultInputs;
    public boolean hasEnabledAnyHandlers;
    public boolean hasEnabledDefaultHandlers;
    public boolean hasEnabledOverlayHandlers;
    private final StateFlow history;
    public int inProgressDirection;
    private NavigationEventHandler inProgressHandler;
    private NavigationEventInput inProgressInput;
    private final ArrayDeque overlayHandlers;
    private final MutableOrderedScatterSet overlayInputs;
    private final StateFlow transitionState;
    private final MutableOrderedScatterSet unspecifiedInputs;

    public NavigationEventProcessor() {
        MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(NavigationEventTransitionState.Idle.INSTANCE);
        this._transitionState = MutableStateFlow;
        this.transitionState = FlowKt.asStateFlow(MutableStateFlow);
        MutableStateFlow MutableStateFlow2 = StateFlowKt.MutableStateFlow(new NavigationEventHistory());
        this._history = MutableStateFlow2;
        this.history = FlowKt.asStateFlow(MutableStateFlow2);
        this.overlayHandlers = new ArrayDeque();
        this.defaultHandlers = new ArrayDeque();
        this.unspecifiedInputs = OrderedScatterSetKt.mutableOrderedScatterSetOf();
        this.defaultInputs = OrderedScatterSetKt.mutableOrderedScatterSetOf();
        this.overlayInputs = OrderedScatterSetKt.mutableOrderedScatterSetOf();
    }

    private static /* synthetic */ void getInProgressDirection$annotations() {
    }

    public final void addHandler(NavigationEventDispatcher navigationEventDispatcher, NavigationEventHandler navigationEventHandler, int i) {
        if (navigationEventHandler.getDispatcher$navigationevent() != null) {
            Lifecycle$Event$$ExternalSyntheticBUOutline0.m("Handler '", navigationEventHandler, "' is already registered with a dispatcher");
            return;
        }
        if (i == 0) {
            this.overlayHandlers.addFirst(navigationEventHandler);
        } else {
            if (i != 1) {
                Path$$ExternalSyntheticBUOutline0.m(ListPopupWindow$$ExternalSyntheticOutline0.m(i, "Unsupported priority value: "));
                return;
            }
            this.defaultHandlers.addFirst(navigationEventHandler);
        }
        navigationEventHandler.setDispatcher$navigationevent(navigationEventDispatcher);
        refreshEnabledHandlers();
    }

    public final void addInput(NavigationEventDispatcher navigationEventDispatcher, NavigationEventInput navigationEventInput, int i) {
        if (navigationEventInput.getDispatcher$navigationevent() == null) {
            (i != 0 ? i != 1 ? this.unspecifiedInputs : this.defaultInputs : this.overlayInputs).plusAssign(navigationEventInput);
            navigationEventInput.setDispatcher$navigationevent(navigationEventDispatcher);
            navigationEventInput.doOnAdded$navigationevent(navigationEventDispatcher);
            navigationEventInput.doOnHistoryChanged$navigationevent((NavigationEventHistory) this.history.getValue());
            navigationEventInput.onHasEnabledHandlersChanged(i != 0 ? i != 1 ? this.hasEnabledAnyHandlers : this.hasEnabledDefaultHandlers : this.hasEnabledOverlayHandlers);
            return;
        }
        StringBuilder sb = new StringBuilder("Input '");
        sb.append(navigationEventInput);
        NavigationEventDispatcher dispatcher$navigationevent = navigationEventInput.getDispatcher$navigationevent();
        sb.append("' is already added to dispatcher ");
        sb.append(dispatcher$navigationevent);
        sb.append('.');
        throw new IllegalArgumentException(sb.toString().toString());
    }

    public final void dispatchOnCancelled(NavigationEventInput navigationEventInput, int i) {
        if (Intrinsics.areEqual(navigationEventInput, this.inProgressInput) && i == this.inProgressDirection) {
            NavigationEventHandler navigationEventHandlerResolveEnabledHandler = this.inProgressHandler;
            if (navigationEventHandlerResolveEnabledHandler == null) {
                navigationEventHandlerResolveEnabledHandler = resolveEnabledHandler(i);
            }
            this.inProgressHandler = null;
            this.inProgressDirection = 0;
            this.inProgressInput = null;
            if (i != -1) {
                if (i == 1 && navigationEventHandlerResolveEnabledHandler != null) {
                    navigationEventHandlerResolveEnabledHandler.doOnForwardCancelled$navigationevent();
                }
            } else if (navigationEventHandlerResolveEnabledHandler != null) {
                navigationEventHandlerResolveEnabledHandler.doOnBackCancelled$navigationevent();
            }
            this._transitionState.setValue(NavigationEventTransitionState.Idle.INSTANCE);
        }
    }

    public final void dispatchOnCompleted(NavigationEventInput navigationEventInput, int i, OnBackCompletedFallback onBackCompletedFallback, OnForwardCompletedFallback onForwardCompletedFallback) {
        Runnable runnable;
        if (Intrinsics.areEqual(navigationEventInput, this.inProgressInput) && i == this.inProgressDirection) {
            NavigationEventHandler navigationEventHandlerResolveEnabledHandler = this.inProgressHandler;
            if (navigationEventHandlerResolveEnabledHandler == null) {
                navigationEventHandlerResolveEnabledHandler = resolveEnabledHandler(i);
            }
            this.inProgressHandler = null;
            this.inProgressDirection = 0;
            this.inProgressInput = null;
            if (i != -1) {
                if (i == 1) {
                    if (navigationEventHandlerResolveEnabledHandler != null) {
                        navigationEventHandlerResolveEnabledHandler.doOnForwardCompleted$navigationevent();
                        throw null;
                    }
                    if (onForwardCompletedFallback != null) {
                        onForwardCompletedFallback.onForwardCompletedFallback();
                    }
                }
            } else if (navigationEventHandlerResolveEnabledHandler != null) {
                navigationEventHandlerResolveEnabledHandler.doOnBackCompleted$navigationevent();
            } else if (onBackCompletedFallback != null && (runnable = ((OnBackPressedDispatcher$OnBackPressedEventInput$$ExternalSyntheticLambda0) onBackCompletedFallback).f$0.fallbackOnBackPressed) != null) {
                runnable.run();
            }
            this._transitionState.setValue(NavigationEventTransitionState.Idle.INSTANCE);
        }
    }

    public final void dispatchOnProgressed(NavigationEventInput navigationEventInput, int i, NavigationEvent navigationEvent) {
        if (Intrinsics.areEqual(navigationEventInput, this.inProgressInput) && i == this.inProgressDirection) {
            NavigationEventHandler navigationEventHandlerResolveEnabledHandler = this.inProgressHandler;
            if (navigationEventHandlerResolveEnabledHandler == null) {
                navigationEventHandlerResolveEnabledHandler = resolveEnabledHandler(i);
            }
            if (i != -1) {
                if (i == 1 && navigationEventHandlerResolveEnabledHandler != null) {
                    navigationEventHandlerResolveEnabledHandler.doOnForwardProgressed$navigationevent(navigationEvent);
                }
            } else if (navigationEventHandlerResolveEnabledHandler != null) {
                navigationEventHandlerResolveEnabledHandler.doOnBackProgressed$navigationevent(navigationEvent);
            }
            this._transitionState.setValue(new NavigationEventTransitionState.InProgress(navigationEvent, i));
        }
    }

    public final void dispatchOnStarted(NavigationEventInput navigationEventInput, int i, NavigationEvent navigationEvent) {
        if (this.inProgressDirection != 0) {
            return;
        }
        NavigationEventHandler navigationEventHandlerResolveEnabledHandler = resolveEnabledHandler(i);
        this.inProgressHandler = navigationEventHandlerResolveEnabledHandler;
        this.inProgressDirection = i;
        this.inProgressInput = navigationEventInput;
        if (navigationEvent != null) {
            if (i != -1) {
                if (i == 1 && navigationEventHandlerResolveEnabledHandler != null) {
                    navigationEventHandlerResolveEnabledHandler.doOnForwardStarted$navigationevent(navigationEvent);
                }
            } else if (navigationEventHandlerResolveEnabledHandler != null) {
                navigationEventHandlerResolveEnabledHandler.doOnBackStarted$navigationevent(navigationEvent);
            }
            this._transitionState.setValue(new NavigationEventTransitionState.InProgress(navigationEvent, i));
        }
    }

    public final StateFlow getHistory() {
        return this.history;
    }

    public final StateFlow getTransitionState() {
        return this.transitionState;
    }

    public final void refreshEnabledHandlers() {
        boolean z;
        boolean z2;
        ArrayDeque arrayDeque = this.overlayHandlers;
        if (arrayDeque == null || !arrayDeque.isEmpty()) {
            Iterator it = arrayDeque.iterator();
            while (it.hasNext()) {
                NavigationEventHandler navigationEventHandler = (NavigationEventHandler) it.next();
                if (navigationEventHandler.isBackEnabled() || navigationEventHandler.isForwardEnabled()) {
                    z = true;
                    break;
                }
            }
            z = false;
        } else {
            z = false;
        }
        ArrayDeque arrayDeque2 = this.defaultHandlers;
        if (arrayDeque2 == null || !arrayDeque2.isEmpty()) {
            Iterator it2 = arrayDeque2.iterator();
            while (it2.hasNext()) {
                NavigationEventHandler navigationEventHandler2 = (NavigationEventHandler) it2.next();
                if (navigationEventHandler2.isBackEnabled() || navigationEventHandler2.isForwardEnabled()) {
                    z2 = true;
                    break;
                }
            }
            z2 = false;
        } else {
            z2 = false;
        }
        boolean z3 = z || z2;
        boolean z4 = this.hasEnabledOverlayHandlers != z;
        boolean z5 = this.hasEnabledDefaultHandlers != z2;
        boolean z6 = this.hasEnabledAnyHandlers != z3;
        if (z4) {
            MutableOrderedScatterSet mutableOrderedScatterSet = this.overlayInputs;
            Object[] objArr = mutableOrderedScatterSet.elements;
            long[] jArr = mutableOrderedScatterSet.nodes;
            int i = mutableOrderedScatterSet.tail;
            while (i != Integer.MAX_VALUE) {
                int i2 = (int) ((jArr[i] >> 31) & 2147483647L);
                ((NavigationEventInput) objArr[i]).onHasEnabledHandlersChanged(z);
                i = i2;
            }
        }
        if (z5) {
            MutableOrderedScatterSet mutableOrderedScatterSet2 = this.defaultInputs;
            Object[] objArr2 = mutableOrderedScatterSet2.elements;
            long[] jArr2 = mutableOrderedScatterSet2.nodes;
            int i3 = mutableOrderedScatterSet2.tail;
            while (i3 != Integer.MAX_VALUE) {
                int i4 = (int) ((jArr2[i3] >> 31) & 2147483647L);
                ((NavigationEventInput) objArr2[i3]).onHasEnabledHandlersChanged(z2);
                i3 = i4;
            }
        }
        if (z6) {
            MutableOrderedScatterSet mutableOrderedScatterSet3 = this.unspecifiedInputs;
            Object[] objArr3 = mutableOrderedScatterSet3.elements;
            long[] jArr3 = mutableOrderedScatterSet3.nodes;
            int i5 = mutableOrderedScatterSet3.tail;
            while (i5 != Integer.MAX_VALUE) {
                int i6 = (int) ((jArr3[i5] >> 31) & 2147483647L);
                ((NavigationEventInput) objArr3[i5]).onHasEnabledHandlersChanged(z3);
                i5 = i6;
            }
        }
        this.hasEnabledOverlayHandlers = z;
        this.hasEnabledDefaultHandlers = z2;
        this.hasEnabledAnyHandlers = z3;
        NavigationEventHandler navigationEventHandlerResolveEnabledHandler = this.inProgressHandler;
        if (navigationEventHandlerResolveEnabledHandler == null) {
            navigationEventHandlerResolveEnabledHandler = resolveEnabledHandler(0);
        }
        updateEnabledHandlerInfo$navigationevent(navigationEventHandlerResolveEnabledHandler);
    }

    public final void removeHandler(NavigationEventHandler navigationEventHandler) {
        if (Intrinsics.areEqual(navigationEventHandler, this.inProgressHandler)) {
            int i = this.inProgressDirection;
            if (i == -1) {
                navigationEventHandler.doOnBackCancelled$navigationevent();
            } else if (i == 1) {
                navigationEventHandler.doOnForwardCancelled$navigationevent();
            }
            this.inProgressHandler = null;
            this.inProgressDirection = 0;
            this.inProgressInput = null;
        }
        this.overlayHandlers.remove(navigationEventHandler);
        this.defaultHandlers.remove(navigationEventHandler);
        navigationEventHandler.setDispatcher$navigationevent(null);
        refreshEnabledHandlers();
    }

    public final void removeInput(NavigationEventInput navigationEventInput) {
        this.overlayInputs.remove(navigationEventInput);
        this.defaultInputs.remove(navigationEventInput);
        this.unspecifiedInputs.remove(navigationEventInput);
        navigationEventInput.setDispatcher$navigationevent(null);
        navigationEventInput.onRemoved();
    }

    public final NavigationEventHandler resolveEnabledHandler(int i) {
        Object next;
        Object next2;
        Object next3;
        Object obj = null;
        if (i == -1) {
            Iterator<E> it = this.overlayHandlers.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (((NavigationEventHandler) next).isBackEnabled()) {
                    break;
                }
            }
            NavigationEventHandler navigationEventHandler = (NavigationEventHandler) next;
            if (navigationEventHandler != null) {
                return navigationEventHandler;
            }
            Iterator<E> it2 = this.defaultHandlers.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                Object next4 = it2.next();
                if (((NavigationEventHandler) next4).isBackEnabled()) {
                    obj = next4;
                    break;
                }
            }
            return (NavigationEventHandler) obj;
        }
        if (i != 0) {
            if (i != 1) {
                NavigationEventProcessor$$ExternalSyntheticBUOutline0.m("Unsupported direction: '", i, "'.");
                return null;
            }
            Iterator<E> it3 = this.overlayHandlers.iterator();
            while (true) {
                if (!it3.hasNext()) {
                    next3 = null;
                    break;
                }
                next3 = it3.next();
                if (((NavigationEventHandler) next3).isForwardEnabled()) {
                    break;
                }
            }
            NavigationEventHandler navigationEventHandler2 = (NavigationEventHandler) next3;
            if (navigationEventHandler2 != null) {
                return navigationEventHandler2;
            }
            Iterator<E> it4 = this.defaultHandlers.iterator();
            while (true) {
                if (!it4.hasNext()) {
                    break;
                }
                Object next5 = it4.next();
                if (((NavigationEventHandler) next5).isForwardEnabled()) {
                    obj = next5;
                    break;
                }
            }
            return (NavigationEventHandler) obj;
        }
        Iterator<E> it5 = this.overlayHandlers.iterator();
        while (true) {
            if (!it5.hasNext()) {
                next2 = null;
                break;
            }
            next2 = it5.next();
            NavigationEventHandler navigationEventHandler3 = (NavigationEventHandler) next2;
            if (navigationEventHandler3.isBackEnabled() || navigationEventHandler3.isForwardEnabled()) {
                break;
            }
        }
        NavigationEventHandler navigationEventHandler4 = (NavigationEventHandler) next2;
        if (navigationEventHandler4 != null) {
            return navigationEventHandler4;
        }
        for (Object obj2 : this.defaultHandlers) {
            NavigationEventHandler navigationEventHandler5 = (NavigationEventHandler) obj2;
            if (navigationEventHandler5.isBackEnabled() || navigationEventHandler5.isForwardEnabled()) {
                obj = obj2;
                break;
            }
        }
        return (NavigationEventHandler) obj;
    }

    public final void updateEnabledHandlerInfo$navigationevent(NavigationEventHandler navigationEventHandler) {
        NavigationEventHistory navigationEventHistory;
        NavigationEventHandler navigationEventHandlerResolveEnabledHandler = this.inProgressHandler;
        if (navigationEventHandlerResolveEnabledHandler == null) {
            navigationEventHandlerResolveEnabledHandler = resolveEnabledHandler(0);
        }
        if (Intrinsics.areEqual(navigationEventHandlerResolveEnabledHandler, navigationEventHandler)) {
            if (navigationEventHandlerResolveEnabledHandler == null) {
                navigationEventHistory = new NavigationEventHistory();
            } else {
                ArrayList arrayList = new ArrayList();
                Iterator it = this.overlayHandlers.iterator();
                while (it.hasNext()) {
                    NavigationEventHandler navigationEventHandler2 = (NavigationEventHandler) it.next();
                    if (navigationEventHandler2.isBackEnabled() && !navigationEventHandler2.getBackInfo().isEmpty()) {
                        arrayList.addAll(navigationEventHandler2.getBackInfo());
                    }
                }
                Iterator it2 = this.defaultHandlers.iterator();
                while (it2.hasNext()) {
                    NavigationEventHandler navigationEventHandler3 = (NavigationEventHandler) it2.next();
                    if (navigationEventHandler3.isBackEnabled() && !navigationEventHandler3.getBackInfo().isEmpty()) {
                        arrayList.addAll(navigationEventHandler3.getBackInfo());
                    }
                }
                navigationEventHistory = new NavigationEventHistory(navigationEventHandlerResolveEnabledHandler.getCurrentInfo(), arrayList, navigationEventHandlerResolveEnabledHandler.getForwardInfo());
            }
            if (Intrinsics.areEqual((NavigationEventHistory) this._history.getValue(), navigationEventHistory)) {
                return;
            }
            this._history.setValue(navigationEventHistory);
            MutableOrderedScatterSet mutableOrderedScatterSet = this.overlayInputs;
            Object[] objArr = mutableOrderedScatterSet.elements;
            long[] jArr = mutableOrderedScatterSet.nodes;
            int i = mutableOrderedScatterSet.tail;
            while (i != Integer.MAX_VALUE) {
                int i2 = (int) (2147483647L & (jArr[i] >> 31));
                ((NavigationEventInput) objArr[i]).doOnHistoryChanged$navigationevent(navigationEventHistory);
                i = i2;
            }
            MutableOrderedScatterSet mutableOrderedScatterSet2 = this.defaultInputs;
            Object[] objArr2 = mutableOrderedScatterSet2.elements;
            long[] jArr2 = mutableOrderedScatterSet2.nodes;
            int i3 = mutableOrderedScatterSet2.tail;
            while (i3 != Integer.MAX_VALUE) {
                int i4 = (int) ((jArr2[i3] >> 31) & 2147483647L);
                ((NavigationEventInput) objArr2[i3]).doOnHistoryChanged$navigationevent(navigationEventHistory);
                i3 = i4;
            }
            MutableOrderedScatterSet mutableOrderedScatterSet3 = this.unspecifiedInputs;
            Object[] objArr3 = mutableOrderedScatterSet3.elements;
            long[] jArr3 = mutableOrderedScatterSet3.nodes;
            int i5 = mutableOrderedScatterSet3.tail;
            while (i5 != Integer.MAX_VALUE) {
                int i6 = (int) ((jArr3[i5] >> 31) & 2147483647L);
                ((NavigationEventInput) objArr3[i5]).doOnHistoryChanged$navigationevent(navigationEventHistory);
                i5 = i6;
            }
        }
    }
}
