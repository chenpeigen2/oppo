package com.android.mechanics.compose.modifier;

import androidx.compose.ui.layout.Placeable;
import com.android.mechanics.ManagedMotionValue;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public interface MotionDriver {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class State {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ State[] $VALUES;
        public static final State MaxValue;
        public static final State MinValue;
        public static final State Transition;

        static {
            State state = new State("MinValue", 0);
            MinValue = state;
            State state2 = new State("Transition", 1);
            Transition = state2;
            State state3 = new State("MaxValue", 2);
            MaxValue = state3;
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

    /* renamed from: driverOffset-tuRUvjQ, reason: not valid java name */
    long mo5177driverOffsettuRUvjQ(Placeable.PlacementScope placementScope);

    State getVerticalState();

    ManagedMotionValue maxHeightDriven(Function0 function0, String str);
}
