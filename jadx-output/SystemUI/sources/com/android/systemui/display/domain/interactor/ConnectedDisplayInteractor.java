package com.android.systemui.display.domain.interactor;

import com.android.app.displaylib.ExternalDisplayConnectionType;
import kotlin.coroutines.Continuation;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface ConnectedDisplayInteractor {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface PendingDisplay {
        Object enable(Continuation continuation);

        ExternalDisplayConnectionType getConnectionType();

        int getId();

        Object ignore(Continuation continuation);

        Object updateConnectionPreference(ExternalDisplayConnectionType externalDisplayConnectionType, Continuation continuation);
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class State {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ State[] $VALUES;
        public static final State CONNECTED;
        public static final State CONNECTED_SECURE;
        public static final State DISCONNECTED;

        static {
            State state = new State("DISCONNECTED", 0);
            DISCONNECTED = state;
            State state2 = new State("CONNECTED", 1);
            CONNECTED = state2;
            State state3 = new State("CONNECTED_SECURE", 2);
            CONNECTED_SECURE = state3;
            State[] stateArr = {state, state2, state3};
            $VALUES = stateArr;
            $ENTRIES = EnumEntriesKt.enumEntries(stateArr);
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static State valueOf(String str) {
            return (State) Enum.valueOf(State.class, str);
        }

        public static State[] values() {
            return (State[]) $VALUES.clone();
        }
    }

    Flow getConcurrentDisplaysInProgress();

    Flow getConnectedDisplayAddition();

    Flow getConnectedDisplayRemoval();

    StateFlow getConnectedDisplayState();

    Flow getPendingDisplay();
}
