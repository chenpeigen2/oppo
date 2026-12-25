package androidx.lifecycle;

import androidx.appcompat.view.menu.CascadingMenuPopup$$ExternalSyntheticOutline0;
import androidx.arch.core.executor.ArchTaskExecutor;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import androidx.lifecycle.Lifecycle;
import io.grpc.internal.JsonUtil$$ExternalSyntheticBUOutline0;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class LifecycleRegistry extends Lifecycle {
    public static final Companion Companion = new Companion();
    private final MutableStateFlow _currentStateFlow;
    public int addingObserverCounter;
    public final boolean enforceMainThread;
    public boolean handlingEvent;
    private final WeakReference lifecycleOwner;
    public boolean newEventOccurred;
    private FastSafeIterableMap observerMap;
    private List<Lifecycle.State> parentStates;
    private Lifecycle.State state;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class Companion {
        public final LifecycleRegistry createUnsafe(LifecycleOwner lifecycleOwner) {
            return new LifecycleRegistry(lifecycleOwner, false);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class ObserverWithState {
        private LifecycleEventObserver lifecycleObserver;
        private Lifecycle.State state;

        public ObserverWithState(LifecycleObserver lifecycleObserver, Lifecycle.State state) {
            this.state = state;
            lifecycleObserver.getClass();
            this.lifecycleObserver = Lifecycling.lifecycleEventObserver(lifecycleObserver);
        }

        public final void dispatchEvent(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
            Lifecycle.State targetState = event.getTargetState();
            Lifecycle.State state = this.state;
            if (targetState != null && targetState.compareTo(state) < 0) {
                state = targetState;
            }
            this.state = state;
            LifecycleEventObserver lifecycleEventObserver = this.lifecycleObserver;
            lifecycleOwner.getClass();
            lifecycleEventObserver.onStateChanged(lifecycleOwner, event);
            this.state = targetState;
        }

        public final LifecycleEventObserver getLifecycleObserver() {
            return this.lifecycleObserver;
        }

        public final Lifecycle.State getState() {
            return this.state;
        }

        public final void setLifecycleObserver(LifecycleEventObserver lifecycleEventObserver) {
            this.lifecycleObserver = lifecycleEventObserver;
        }

        public final void setState(Lifecycle.State state) {
            this.state = state;
        }
    }

    /* renamed from: $r8$lambda$0D5eFGnUA40HVp-9uW0LVcCRwjE, reason: not valid java name */
    public static Unit m4664$r8$lambda$0D5eFGnUA40HVp9uW0LVcCRwjE(LifecycleRegistry lifecycleRegistry, LifecycleOwner lifecycleOwner, Map.Entry entry) {
        LifecycleObserver lifecycleObserver = (LifecycleObserver) entry.getKey();
        ObserverWithState observerWithState = (ObserverWithState) entry.getValue();
        while (observerWithState.getState().compareTo(lifecycleRegistry.state) > 0 && !lifecycleRegistry.newEventOccurred && lifecycleRegistry.observerMap.contains(lifecycleObserver)) {
            Lifecycle.Event eventDownFrom = Lifecycle.Event.Companion.downFrom(observerWithState.getState());
            if (eventDownFrom == null) {
                Lifecycle$Event$$ExternalSyntheticBUOutline0.m((Object) observerWithState.getState(), "no event down from ");
                return null;
            }
            lifecycleRegistry.parentStates.add(eventDownFrom.getTargetState());
            observerWithState.dispatchEvent(lifecycleOwner, eventDownFrom);
            CollectionsKt__MutableCollectionsKt.removeLastOrNull(lifecycleRegistry.parentStates);
        }
        return Unit.INSTANCE;
    }

    /* renamed from: $r8$lambda$sIRNHHyujojK-OxRELgp4WNMal8, reason: not valid java name */
    public static Unit m4665$r8$lambda$sIRNHHyujojKOxRELgp4WNMal8(LifecycleRegistry lifecycleRegistry, LifecycleOwner lifecycleOwner, Map.Entry entry) {
        LifecycleObserver lifecycleObserver = (LifecycleObserver) entry.getKey();
        ObserverWithState observerWithState = (ObserverWithState) entry.getValue();
        while (observerWithState.getState().compareTo(lifecycleRegistry.state) < 0 && !lifecycleRegistry.newEventOccurred && lifecycleRegistry.observerMap.contains(lifecycleObserver)) {
            lifecycleRegistry.parentStates.add(observerWithState.getState());
            Lifecycle.Event eventUpFrom = Lifecycle.Event.Companion.upFrom(observerWithState.getState());
            if (eventUpFrom == null) {
                Lifecycle$Event$$ExternalSyntheticBUOutline0.m((Object) observerWithState.getState(), "no event up from ");
                return null;
            }
            observerWithState.dispatchEvent(lifecycleOwner, eventUpFrom);
            CollectionsKt__MutableCollectionsKt.removeLastOrNull(lifecycleRegistry.parentStates);
        }
        return Unit.INSTANCE;
    }

    public LifecycleRegistry(LifecycleOwner lifecycleOwner, boolean z) {
        this.enforceMainThread = z;
        this.observerMap = new FastSafeIterableMap();
        this.lifecycleOwner = new WeakReference(lifecycleOwner);
        this.parentStates = new ArrayList();
        Lifecycle.State state = Lifecycle.State.INITIALIZED;
        this.state = state;
        this._currentStateFlow = StateFlowKt.MutableStateFlow(state);
    }

    public static final LifecycleRegistry createUnsafe(LifecycleOwner lifecycleOwner) {
        return Companion.createUnsafe(lifecycleOwner);
    }

    @Override // androidx.lifecycle.Lifecycle
    public void addObserver(LifecycleObserver lifecycleObserver) {
        LifecycleOwner lifecycleOwner;
        enforceMainThreadIfNeeded("addObserver");
        Lifecycle.State state = this.state;
        Lifecycle.State state2 = Lifecycle.State.DESTROYED;
        if (state != state2) {
            state2 = Lifecycle.State.INITIALIZED;
        }
        ObserverWithState observerWithState = new ObserverWithState(lifecycleObserver, state2);
        if (((ObserverWithState) this.observerMap.putIfAbsent(lifecycleObserver, observerWithState)) == null && (lifecycleOwner = (LifecycleOwner) this.lifecycleOwner.get()) != null) {
            boolean z = this.addingObserverCounter != 0 || this.handlingEvent;
            Lifecycle.State stateCalculateTargetState = calculateTargetState(lifecycleObserver);
            this.addingObserverCounter++;
            while (observerWithState.getState().compareTo(stateCalculateTargetState) < 0 && this.observerMap.contains(lifecycleObserver)) {
                this.parentStates.add(observerWithState.getState());
                Lifecycle.Event eventUpFrom = Lifecycle.Event.Companion.upFrom(observerWithState.getState());
                if (eventUpFrom == null) {
                    JsonUtil$$ExternalSyntheticBUOutline0.m(observerWithState.getState(), "no event up from ");
                    return;
                } else {
                    observerWithState.dispatchEvent(lifecycleOwner, eventUpFrom);
                    CollectionsKt__MutableCollectionsKt.removeLastOrNull(this.parentStates);
                    stateCalculateTargetState = calculateTargetState(lifecycleObserver);
                }
            }
            if (!z) {
                sync();
            }
            this.addingObserverCounter--;
        }
    }

    public final Lifecycle.State calculateTargetState(LifecycleObserver lifecycleObserver) {
        ObserverWithState observerWithState;
        Map.Entry<Object, Object> entryCeil = this.observerMap.ceil(lifecycleObserver);
        Lifecycle.State state = (entryCeil == null || (observerWithState = (ObserverWithState) entryCeil.getValue()) == null) ? null : observerWithState.getState();
        Lifecycle.State state2 = this.parentStates.isEmpty() ? null : (Lifecycle.State) CascadingMenuPopup$$ExternalSyntheticOutline0.m(1, this.parentStates);
        Lifecycle.State state3 = this.state;
        if (state == null || state.compareTo(state3) >= 0) {
            state = state3;
        }
        return (state2 == null || state2.compareTo(state) >= 0) ? state : state2;
    }

    public final void enforceMainThreadIfNeeded(String str) {
        if (!this.enforceMainThread || ArchTaskExecutor.getInstance().mDelegate.isMainThread()) {
            return;
        }
        Path$$ExternalSyntheticBUOutline0.m((Object) Bundler$$ExternalSyntheticOutline0.m("Method ", str, " must be called on the main thread"));
    }

    @Override // androidx.lifecycle.Lifecycle
    public Lifecycle.State getCurrentState() {
        return this.state;
    }

    @Override // androidx.lifecycle.Lifecycle
    public StateFlow getCurrentStateFlow() {
        return FlowKt.asStateFlow(this._currentStateFlow);
    }

    public int getObserverCount() {
        enforceMainThreadIfNeeded("getObserverCount");
        return this.observerMap.size();
    }

    public void handleLifecycleEvent(Lifecycle.Event event) {
        enforceMainThreadIfNeeded("handleLifecycleEvent");
        moveToState(event.getTargetState());
    }

    @Deprecated
    public void markState(Lifecycle.State state) {
        enforceMainThreadIfNeeded("markState");
        setCurrentState(state);
    }

    public final void moveToState(Lifecycle.State state) {
        if (this.state == state) {
            return;
        }
        LifecycleOwner lifecycleOwner = (LifecycleOwner) this.lifecycleOwner.get();
        Lifecycle.State state2 = this.state;
        if (state2 == Lifecycle.State.INITIALIZED && state == Lifecycle.State.DESTROYED) {
            throw new IllegalStateException(("State must be at least '" + Lifecycle.State.CREATED + "' to be moved to '" + state + "' in component " + lifecycleOwner).toString());
        }
        Lifecycle.State state3 = Lifecycle.State.DESTROYED;
        if (state2 == state3 && state2 != state) {
            throw new IllegalStateException(("State is '" + state3 + "' and cannot be moved to `" + state + "` in component " + lifecycleOwner).toString());
        }
        this.state = state;
        if (this.handlingEvent || this.addingObserverCounter != 0) {
            this.newEventOccurred = true;
            return;
        }
        this.handlingEvent = true;
        sync();
        this.handlingEvent = false;
        if (this.state == state3) {
            this.observerMap = new FastSafeIterableMap();
        }
    }

    @Override // androidx.lifecycle.Lifecycle
    public void removeObserver(LifecycleObserver lifecycleObserver) {
        enforceMainThreadIfNeeded("removeObserver");
        this.observerMap.remove(lifecycleObserver);
    }

    public void setCurrentState(Lifecycle.State state) {
        enforceMainThreadIfNeeded("setCurrentState");
        moveToState(state);
    }

    public final void sync() {
        Object obj = this.lifecycleOwner.get();
        if (obj == null) {
            Path$$ExternalSyntheticBUOutline0.m$1("LifecycleOwner of this LifecycleRegistry is already garbage collected. It is too late to change lifecycle state.");
            return;
        }
        LifecycleOwner lifecycleOwner = (LifecycleOwner) obj;
        while (true) {
            int i = 0;
            if (this.observerMap.size() != 0) {
                Lifecycle.State state = ((ObserverWithState) this.observerMap.first().getValue()).getState();
                Lifecycle.State state2 = ((ObserverWithState) this.observerMap.last().getValue()).getState();
                if (state == state2 && this.state == state2) {
                    break;
                }
                this.newEventOccurred = false;
                if (this.state.compareTo(((ObserverWithState) this.observerMap.first().getValue()).getState()) < 0) {
                    FastSafeIterableMap fastSafeIterableMap = this.observerMap;
                    LifecycleRegistry$$ExternalSyntheticLambda1 lifecycleRegistry$$ExternalSyntheticLambda1 = new LifecycleRegistry$$ExternalSyntheticLambda1(i);
                    lifecycleRegistry$$ExternalSyntheticLambda1.f$0 = this;
                    lifecycleRegistry$$ExternalSyntheticLambda1.f$1 = lifecycleOwner;
                    VarHandle.storeStoreFence();
                    fastSafeIterableMap.forEachReversed(lifecycleRegistry$$ExternalSyntheticLambda1);
                }
                Map.Entry<Object, Object> entryLastOrNull = this.observerMap.lastOrNull();
                if (!this.newEventOccurred && entryLastOrNull != null && this.state.compareTo(((ObserverWithState) entryLastOrNull.getValue()).getState()) > 0) {
                    FastSafeIterableMap fastSafeIterableMap2 = this.observerMap;
                    LifecycleRegistry$$ExternalSyntheticLambda1 lifecycleRegistry$$ExternalSyntheticLambda12 = new LifecycleRegistry$$ExternalSyntheticLambda1(1);
                    lifecycleRegistry$$ExternalSyntheticLambda12.f$0 = this;
                    lifecycleRegistry$$ExternalSyntheticLambda12.f$1 = lifecycleOwner;
                    VarHandle.storeStoreFence();
                    fastSafeIterableMap2.forEachWithAdditions(lifecycleRegistry$$ExternalSyntheticLambda12);
                }
            } else {
                break;
            }
        }
        this.newEventOccurred = false;
        this._currentStateFlow.setValue(getCurrentState());
    }

    public LifecycleRegistry(LifecycleOwner lifecycleOwner) {
        this(lifecycleOwner, true);
    }
}
