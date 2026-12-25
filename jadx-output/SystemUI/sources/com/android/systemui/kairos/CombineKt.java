package com.android.systemui.kairos;

import com.android.systemui.kairos.internal.Init;
import com.android.systemui.kairos.util.FullNameTag;
import com.android.systemui.kairos.util.NameData;
import com.android.systemui.kairos.util.NameTaggingDisabled;
import com.android.systemui.kairos.util.TaggingKt;
import com.android.systemui.kairos.util.TaggingKt$appendNames$$inlined$mapName$1;
import java.lang.invoke.VarHandle;
import java.util.Arrays;
import java.util.Map;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.functions.Function7;
import kotlin.jvm.functions.Function8;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class CombineKt {
    public static final <A, B> State combine(Iterable<? extends State> iterable, NameData nameData, Function2 function2) {
        NameData fullNameTag;
        String[] strArr = {"combineToList"};
        if (!TaggingKt.TaggingEnabled) {
            fullNameTag = NameTaggingDisabled.INSTANCE;
        } else if (nameData instanceof NameTaggingDisabled) {
            fullNameTag = nameData;
        } else {
            if (!(nameData instanceof FullNameTag)) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            fullNameTag = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new TaggingKt$appendNames$$inlined$mapName$1(nameData, strArr, "-")), ((FullNameTag) nameData).getOperatorName());
        }
        return StateKt.map(combine(iterable, fullNameTag), nameData, function2);
    }

    public static final <A, B, C> State stateCombine(State state, State state2, Function3 function3) {
        return combine(state, TaggingKt.toNameData(TaggingKt.nameTag("State.combine"), "State.combine"), state2, function3);
    }

    public static final <A> State combine(Iterable<? extends State> iterable) {
        return combine(iterable, TaggingKt.toNameData(TaggingKt.nameTag("Iterable<State>.combineToList"), "Iterable<State>.combineToList"));
    }

    public static final <A> State combine(Iterable<? extends State> iterable, NameData nameData) {
        CombineKt$$ExternalSyntheticLambda1 combineKt$$ExternalSyntheticLambda1 = new CombineKt$$ExternalSyntheticLambda1(0);
        combineKt$$ExternalSyntheticLambda1.f$0 = iterable;
        combineKt$$ExternalSyntheticLambda1.f$1 = nameData;
        VarHandle.storeStoreFence();
        return new StateInit(new Init(nameData, combineKt$$ExternalSyntheticLambda1));
    }

    public static final <K, A> State combine(Map<K, ? extends State> map) {
        return combine(map, TaggingKt.toNameData(TaggingKt.nameTag("Map<K, State>.combine"), "Map<K, State>.combine"));
    }

    public static final <K, A> State combine(Map<K, ? extends State> map, NameData nameData) {
        CombineKt$$ExternalSyntheticLambda1 combineKt$$ExternalSyntheticLambda1 = new CombineKt$$ExternalSyntheticLambda1(1);
        combineKt$$ExternalSyntheticLambda1.f$1 = nameData;
        combineKt$$ExternalSyntheticLambda1.f$0 = map;
        VarHandle.storeStoreFence();
        return new StateInit(new Init(nameData, combineKt$$ExternalSyntheticLambda1));
    }

    public static final <A, B> State combine(Iterable<? extends State> iterable, Function2 function2) {
        return combine(iterable, TaggingKt.toNameData(TaggingKt.nameTag("Iterable<State>.combine"), "Iterable<State>.combine"), function2);
    }

    public static final <A, B, C> State combine(State state, NameData nameData, State state2, Function3 function3) {
        return combine(nameData, state, state2, function3);
    }

    public static final <A> State combine(State... stateArr) {
        return combine(TaggingKt.toNameData(TaggingKt.nameTag("combineVarArgToList"), "combineVarArgToList"), (State[]) Arrays.copyOf(stateArr, stateArr.length));
    }

    public static final <A> State combine(NameData nameData, State... stateArr) {
        return combine((Iterable<? extends State>) ArraysKt___ArraysKt.asIterable(stateArr), nameData);
    }

    public static final <A, B> State combine(State[] stateArr, Function2 function2) {
        return combine(TaggingKt.toNameData(TaggingKt.nameTag("combineVarArg"), "combineVarArg"), (State[]) Arrays.copyOf(stateArr, stateArr.length), function2);
    }

    public static final <A, B> State combine(NameData nameData, State[] stateArr, Function2 function2) {
        return combine((Iterable<? extends State>) ArraysKt___ArraysKt.asIterable(stateArr), nameData, function2);
    }

    public static final <A, B, Z> State combine(State state, State state2, Function3 function3) {
        return combine(TaggingKt.toNameData(TaggingKt.nameTag("combine2"), "combine2"), state, state2, function3);
    }

    public static final <A, B, Z> State combine(NameData nameData, State state, State state2, Function3 function3) {
        CombineKt$$ExternalSyntheticLambda2 combineKt$$ExternalSyntheticLambda2 = new CombineKt$$ExternalSyntheticLambda2();
        combineKt$$ExternalSyntheticLambda2.f$0 = nameData;
        combineKt$$ExternalSyntheticLambda2.f$1 = state;
        combineKt$$ExternalSyntheticLambda2.f$2 = state2;
        combineKt$$ExternalSyntheticLambda2.f$3 = function3;
        VarHandle.storeStoreFence();
        return new StateInit(new Init(nameData, combineKt$$ExternalSyntheticLambda2));
    }

    public static final <A, B, C, Z> State combine(State state, State state2, State state3, Function4 function4) {
        return combine(TaggingKt.toNameData(TaggingKt.nameTag("combine3"), "combine3"), state, state2, state3, function4);
    }

    public static final <A, B, C, Z> State combine(NameData nameData, State state, State state2, State state3, Function4 function4) {
        CombineKt$$ExternalSyntheticLambda0 combineKt$$ExternalSyntheticLambda0 = new CombineKt$$ExternalSyntheticLambda0();
        combineKt$$ExternalSyntheticLambda0.f$0 = nameData;
        combineKt$$ExternalSyntheticLambda0.f$1 = state;
        combineKt$$ExternalSyntheticLambda0.f$2 = state2;
        combineKt$$ExternalSyntheticLambda0.f$3 = state3;
        combineKt$$ExternalSyntheticLambda0.f$4 = function4;
        VarHandle.storeStoreFence();
        return new StateInit(new Init(nameData, combineKt$$ExternalSyntheticLambda0));
    }

    public static final <A, B, C, D, Z> State combine(State state, State state2, State state3, State state4, Function5 function5) {
        return combine(TaggingKt.toNameData(TaggingKt.nameTag("combine4"), "combine4"), state, state2, state3, state4, function5);
    }

    public static final <A, B, C, D, Z> State combine(NameData nameData, State state, State state2, State state3, State state4, Function5 function5) {
        CombineKt$$ExternalSyntheticLambda3 combineKt$$ExternalSyntheticLambda3 = new CombineKt$$ExternalSyntheticLambda3();
        combineKt$$ExternalSyntheticLambda3.f$0 = nameData;
        combineKt$$ExternalSyntheticLambda3.f$1 = state;
        combineKt$$ExternalSyntheticLambda3.f$2 = state2;
        combineKt$$ExternalSyntheticLambda3.f$3 = state3;
        combineKt$$ExternalSyntheticLambda3.f$4 = state4;
        combineKt$$ExternalSyntheticLambda3.f$5 = function5;
        VarHandle.storeStoreFence();
        return new StateInit(new Init(nameData, combineKt$$ExternalSyntheticLambda3));
    }

    public static final <A, B, C, D, E, Z> State combine(State state, State state2, State state3, State state4, State state5, Function6 function6) {
        return combine(TaggingKt.toNameData(TaggingKt.nameTag("combine5"), "combine5"), state, state2, state3, state4, state5, function6);
    }

    public static final <A, B, C, D, E, Z> State combine(NameData nameData, State state, State state2, State state3, State state4, State state5, Function6 function6) {
        CombineKt$$ExternalSyntheticLambda7 combineKt$$ExternalSyntheticLambda7 = new CombineKt$$ExternalSyntheticLambda7();
        combineKt$$ExternalSyntheticLambda7.f$0 = nameData;
        combineKt$$ExternalSyntheticLambda7.f$1 = state;
        combineKt$$ExternalSyntheticLambda7.f$2 = state2;
        combineKt$$ExternalSyntheticLambda7.f$3 = state3;
        combineKt$$ExternalSyntheticLambda7.f$4 = state4;
        combineKt$$ExternalSyntheticLambda7.f$5 = state5;
        combineKt$$ExternalSyntheticLambda7.f$6 = function6;
        VarHandle.storeStoreFence();
        return new StateInit(new Init(nameData, combineKt$$ExternalSyntheticLambda7));
    }

    public static final <A, B, C, D, E, F, Z> State combine(State state, State state2, State state3, State state4, State state5, State state6, Function7 function7) {
        return combine(TaggingKt.toNameData(TaggingKt.nameTag("combine6"), "combine6"), state, state2, state3, state4, state5, state6, function7);
    }

    public static final <A, B, C, D, E, F, Z> State combine(NameData nameData, State state, State state2, State state3, State state4, State state5, State state6, Function7 function7) {
        CombineKt$$ExternalSyntheticLambda4 combineKt$$ExternalSyntheticLambda4 = new CombineKt$$ExternalSyntheticLambda4();
        combineKt$$ExternalSyntheticLambda4.f$0 = nameData;
        combineKt$$ExternalSyntheticLambda4.f$1 = state;
        combineKt$$ExternalSyntheticLambda4.f$2 = state2;
        combineKt$$ExternalSyntheticLambda4.f$3 = state3;
        combineKt$$ExternalSyntheticLambda4.f$4 = state4;
        combineKt$$ExternalSyntheticLambda4.f$5 = state5;
        combineKt$$ExternalSyntheticLambda4.f$6 = state6;
        combineKt$$ExternalSyntheticLambda4.f$7 = function7;
        VarHandle.storeStoreFence();
        return new StateInit(new Init(nameData, combineKt$$ExternalSyntheticLambda4));
    }

    public static final <A, B, C, D, E, F, G, Z> State combine(State state, State state2, State state3, State state4, State state5, State state6, State state7, Function8 function8) {
        return combine(TaggingKt.toNameData(TaggingKt.nameTag("combine7"), "combine7"), state, state2, state3, state4, state5, state6, state7, function8);
    }

    public static final <A, B, C, D, E, F, G, Z> State combine(NameData nameData, State state, State state2, State state3, State state4, State state5, State state6, State state7, Function8 function8) {
        CombineKt$$ExternalSyntheticLambda6 combineKt$$ExternalSyntheticLambda6 = new CombineKt$$ExternalSyntheticLambda6();
        combineKt$$ExternalSyntheticLambda6.f$0 = nameData;
        combineKt$$ExternalSyntheticLambda6.f$1 = state;
        combineKt$$ExternalSyntheticLambda6.f$2 = state2;
        combineKt$$ExternalSyntheticLambda6.f$3 = state3;
        combineKt$$ExternalSyntheticLambda6.f$4 = state4;
        combineKt$$ExternalSyntheticLambda6.f$5 = state5;
        combineKt$$ExternalSyntheticLambda6.f$6 = state6;
        combineKt$$ExternalSyntheticLambda6.f$7 = state7;
        combineKt$$ExternalSyntheticLambda6.f$8 = function8;
        VarHandle.storeStoreFence();
        return new StateInit(new Init(nameData, combineKt$$ExternalSyntheticLambda6));
    }
}
