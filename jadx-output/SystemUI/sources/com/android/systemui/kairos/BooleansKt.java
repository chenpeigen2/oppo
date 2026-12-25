package com.android.systemui.kairos;

import com.android.systemui.kairos.util.NameData;
import com.android.systemui.kairos.util.TaggingKt;
import java.util.Arrays;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class BooleansKt {
    public static final State allOf(State... stateArr) {
        return allOf(TaggingKt.toNameData(TaggingKt.nameTag("allOf"), "allOf"), (State[]) Arrays.copyOf(stateArr, stateArr.length));
    }

    public static final State anyOf(State... stateArr) {
        return anyOf(TaggingKt.toNameData(TaggingKt.nameTag("anyOf"), "anyOf"), (State[]) Arrays.copyOf(stateArr, stateArr.length));
    }

    public static final State not(State state) {
        return not(TaggingKt.toNameData(TaggingKt.nameTag("State.not"), "State.not"), state);
    }

    public static final State not(NameData nameData, State state) {
        return StateKt.mapCheapUnsafe(state, nameData, new BooleansKt$$ExternalSyntheticLambda0(0));
    }

    public static final State allOf(NameData nameData, State... stateArr) {
        return CombineKt.combine(nameData, (State[]) Arrays.copyOf(stateArr, stateArr.length), new BooleansKt$$ExternalSyntheticLambda0(2));
    }

    public static final State anyOf(NameData nameData, State... stateArr) {
        return CombineKt.combine(nameData, (State[]) Arrays.copyOf(stateArr, stateArr.length), new BooleansKt$$ExternalSyntheticLambda0(1));
    }
}
