package androidx.compose.animation;

import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotIntStateKt;
import androidx.compose.runtime.SnapshotMutableIntStateImpl;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.ui.geometry.Rect;
import java.util.List;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class SharedTransitionStateMachine {
    public int lastHandledRequestId;
    public int lastHandledTargetProviderUpdateRequestId;
    private final SharedElement sharedElement;
    private BoundsProvider targetBoundsProvider;
    private final MutableState state$delegate = SnapshotStateKt.mutableStateOf(NoMatchFound.INSTANCE, SnapshotStateKt.structuralEqualityPolicy());
    private final MutableIntState requestId$delegate = SnapshotIntStateKt.mutableIntStateOf(0);
    private StateChangeRequest requestToBeHandled = StateChangeRequest.NoRequest;
    private final MutableIntState targetBoundsProviderUpdateRequestId$delegate = SnapshotIntStateKt.mutableIntStateOf(0);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class State {
        /* renamed from: configureActiveMatch-38uP1EE */
        public State mo32configureActiveMatch38uP1EE(SharedElement sharedElement, BoundsProvider boundsProvider, long j, long j2, long j3) {
            throw new IllegalStateException(("Active match can only be configured in ActiveMatchFoundConfigPending or ActiveMatchConfigured state. Current state: " + this).toString());
        }

        public boolean getActiveMatchFound() {
            return false;
        }

        public Rect getCurrentBounds() {
            return null;
        }

        public boolean getMatchIsOrHasBeenConfigured() {
            return false;
        }

        public TargetData getTargetData() {
            return null;
        }

        public Rect initializeCurrentBounds(SharedElement sharedElement) {
            return getCurrentBounds();
        }

        public abstract State onMatchFound(BoundsProvider boundsProvider);

        public abstract State onVisibleContentRemovedDuringTransition();

        public void updateBounds(Rect rect) {
        }
    }

    public SharedTransitionStateMachine(SharedElement sharedElement) {
        this.sharedElement = sharedElement;
    }

    private final List<SharedElementEntry> getAllEntries() {
        return this.sharedElement.getAllEntries();
    }

    private final List<SharedElementEntry> getEnabledEntries() {
        return this.sharedElement.getEnabledEntries();
    }

    private final int getRequestId() {
        return ((SnapshotMutableIntStateImpl) this.requestId$delegate).getIntValue();
    }

    private final int getTargetBoundsProviderUpdateRequestId() {
        return ((SnapshotMutableIntStateImpl) this.targetBoundsProviderUpdateRequestId$delegate).getIntValue();
    }

    private final void setRequestId(int i) {
        ((SnapshotMutableIntStateImpl) this.requestId$delegate).setIntValue(i);
    }

    private final void setState(State state) {
        this.state$delegate.setValue(state);
    }

    private final void setTargetBoundsProviderUpdateRequestId(int i) {
        ((SnapshotMutableIntStateImpl) this.targetBoundsProviderUpdateRequestId$delegate).setIntValue(i);
    }

    public final void checkForAndDeferStateUpdates(boolean z) {
        if (getEnabledEntries().size() > 1 && z) {
            deferRequest(StateChangeRequest.MatchFound);
        } else if (!this.sharedElement.getScope().isTransitionActive()) {
            resetState();
        } else if (!z) {
            deferRequest(StateChangeRequest.VisibleContentAbsentDuringTransition);
        }
        invalidateTargetBoundsProvider();
    }

    /* renamed from: configureActiveMatch-L7TYDSY, reason: not valid java name */
    public final void m71configureActiveMatchL7TYDSY(long j, long j2, long j3) {
        State state = getState();
        SharedElement sharedElement = this.sharedElement;
        BoundsProvider boundsProvider = this.targetBoundsProvider;
        boundsProvider.getClass();
        setState(state.mo32configureActiveMatch38uP1EE(sharedElement, boundsProvider, j, j2, j3));
    }

    public final void deferRequest(StateChangeRequest stateChangeRequest) {
        this.requestToBeHandled = stateChangeRequest;
        setRequestId(this.lastHandledRequestId + 1);
    }

    public final boolean getActiveMatchDeferred() {
        return this.requestToBeHandled == StateChangeRequest.MatchFound;
    }

    public final SharedElement getSharedElement() {
        return this.sharedElement;
    }

    public final State getState() {
        return (State) this.state$delegate.getValue();
    }

    public final void invalidateTargetBoundsProvider() {
        SharedElementEntry sharedElementEntry;
        List<SharedElementEntry> enabledEntries = getEnabledEntries();
        int size = enabledEntries.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                sharedElementEntry = null;
                break;
            }
            sharedElementEntry = enabledEntries.get(i);
            if (sharedElementEntry.getTarget()) {
                break;
            } else {
                i++;
            }
        }
        SharedElementEntry sharedElementEntry2 = sharedElementEntry;
        if (sharedElementEntry2 == null && this.targetBoundsProvider == null) {
            return;
        }
        if (Intrinsics.areEqual(sharedElementEntry2 != null ? sharedElementEntry2.getBoundsProvider() : null, this.targetBoundsProvider)) {
            return;
        }
        setTargetBoundsProviderUpdateRequestId(this.lastHandledTargetProviderUpdateRequestId + 1);
    }

    public final void processPendingRequest() {
        SharedElementEntry sharedElementEntry;
        SharedElementEntry sharedElementEntry2;
        State state;
        int i = 0;
        if (getRequestId() != this.lastHandledRequestId) {
            this.lastHandledRequestId = getRequestId();
            int iOrdinal = this.requestToBeHandled.ordinal();
            if (iOrdinal == 0) {
                state = getState();
            } else if (iOrdinal == 1) {
                state = getState().onMatchFound(this.targetBoundsProvider);
            } else if (iOrdinal == 2) {
                List<SharedElementEntry> enabledEntries = getEnabledEntries();
                int size = enabledEntries.size();
                int i2 = 0;
                while (true) {
                    if (i2 >= size) {
                        state = getState().onVisibleContentRemovedDuringTransition();
                        break;
                    } else {
                        if (Intrinsics.areEqual(enabledEntries.get(i2).getBoundsProvider(), this.targetBoundsProvider)) {
                            state = NoMatchFound.INSTANCE;
                            break;
                        }
                        i2++;
                    }
                }
            } else {
                if (iOrdinal != 3) {
                    LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                    return;
                }
                state = NoMatchFound.INSTANCE;
            }
            setState(state);
            this.requestToBeHandled = StateChangeRequest.NoRequest;
        }
        if (getTargetBoundsProviderUpdateRequestId() != this.lastHandledTargetProviderUpdateRequestId) {
            BoundsProvider boundsProvider = null;
            if (this.sharedElement.getScope().isTransitionActive()) {
                List<SharedElementEntry> enabledEntries2 = getEnabledEntries();
                int size2 = enabledEntries2.size();
                while (true) {
                    if (i >= size2) {
                        sharedElementEntry2 = null;
                        break;
                    }
                    sharedElementEntry2 = enabledEntries2.get(i);
                    if (sharedElementEntry2.getTarget()) {
                        break;
                    } else {
                        i++;
                    }
                }
                SharedElementEntry sharedElementEntry3 = sharedElementEntry2;
                if (sharedElementEntry3 != null) {
                    boundsProvider = sharedElementEntry3.getBoundsProvider();
                }
            } else {
                List<SharedElementEntry> allEntries = getAllEntries();
                int size3 = allEntries.size();
                while (true) {
                    if (i >= size3) {
                        sharedElementEntry = null;
                        break;
                    }
                    sharedElementEntry = allEntries.get(i);
                    if (sharedElementEntry.getTarget()) {
                        break;
                    } else {
                        i++;
                    }
                }
                SharedElementEntry sharedElementEntry4 = sharedElementEntry;
                if (sharedElementEntry4 != null) {
                    boundsProvider = sharedElementEntry4.getBoundsProvider();
                }
            }
            if (!Intrinsics.areEqual(boundsProvider, this.targetBoundsProvider)) {
                this.targetBoundsProvider = boundsProvider;
            }
            this.lastHandledTargetProviderUpdateRequestId = getTargetBoundsProviderUpdateRequestId();
        }
    }

    public final void resetState() {
        this.requestToBeHandled = StateChangeRequest.NoRequest;
        this.lastHandledRequestId = getRequestId();
        setState(NoMatchFound.INSTANCE);
    }

    public final Rect tryInitializingCurrentBounds() {
        processPendingRequest();
        return getState().initializeCurrentBounds(this.sharedElement);
    }
}
