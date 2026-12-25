package com.android.systemui.kairos;

import com.android.systemui.kairos.internal.Init;
import com.android.systemui.kairos.internal.InitKt$constInit$1;
import com.android.systemui.kairos.internal.MutableStateImpl;
import com.android.systemui.kairos.internal.StateImplKt;
import com.android.systemui.kairos.util.FullNameTag;
import com.android.systemui.kairos.util.NameData;
import com.android.systemui.kairos.util.NameTag;
import com.android.systemui.kairos.util.NameTaggingDisabled;
import com.android.systemui.kairos.util.TaggingKt;
import com.android.systemui.kairos.util.TaggingKt$appendNames$$inlined$mapName$1;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.LazyKt__LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class StateKt {
    public static final <T> MutableState MutableState(Lazy lazy, NameTag nameTag) {
        return new MutableState(new MutableStateImpl(TaggingKt.toNameData(nameTag, "MutableState"), lazy));
    }

    public static final <A> EventsInit changes(State state, NameData nameData) {
        StateKt$$ExternalSyntheticLambda1 stateKt$$ExternalSyntheticLambda1 = new StateKt$$ExternalSyntheticLambda1(0);
        stateKt$$ExternalSyntheticLambda1.f$0 = state;
        VarHandle.storeStoreFence();
        return new EventsInit(new Init(nameData, stateKt$$ExternalSyntheticLambda1));
    }

    public static final <A> State defer(Lazy lazy) {
        NameTaggingDisabled nameTaggingDisabled = NameTaggingDisabled.INSTANCE;
        StateKt$defer$$inlined$deferInline$1 stateKt$defer$$inlined$deferInline$1 = new StateKt$defer$$inlined$deferInline$1(0);
        stateKt$defer$$inlined$deferInline$1.$this_defer$inlined = lazy;
        VarHandle.storeStoreFence();
        return new StateInit(new Init(nameTaggingDisabled, stateKt$defer$$inlined$deferInline$1));
    }

    public static final <A> State deferredState(Function1 function1) {
        NameTaggingDisabled nameTaggingDisabled = NameTaggingDisabled.INSTANCE;
        StateKt$defer$$inlined$deferInline$1 stateKt$defer$$inlined$deferInline$1 = new StateKt$defer$$inlined$deferInline$1(2);
        stateKt$defer$$inlined$deferInline$1.$this_defer$inlined = function1;
        VarHandle.storeStoreFence();
        return new StateInit(new Init(nameTaggingDisabled, stateKt$defer$$inlined$deferInline$1));
    }

    public static final <A, B> State flatMap(State state, NameData nameData, Function2 function2) {
        StateKt$$ExternalSyntheticLambda4 stateKt$$ExternalSyntheticLambda4 = new StateKt$$ExternalSyntheticLambda4(1);
        stateKt$$ExternalSyntheticLambda4.f$0 = nameData;
        stateKt$$ExternalSyntheticLambda4.f$1 = state;
        stateKt$$ExternalSyntheticLambda4.f$2 = function2;
        VarHandle.storeStoreFence();
        return new StateInit(new Init(nameData, stateKt$$ExternalSyntheticLambda4));
    }

    public static final <A> State flatten(State state) {
        return flatten(state, TaggingKt.toNameData(TaggingKt.nameTag("State.flatten"), "State.flatten"));
    }

    public static final <A> Events getChanges(State state) {
        return changes(state, TaggingKt.toNameData(TaggingKt.nameTag("State.changes"), "State.changes"));
    }

    public static final <A> Events getTransitions(State state) {
        return transitions(state, TaggingKt.toNameData(TaggingKt.nameTag("State.transitions"), "State.transitions"));
    }

    public static final <A, B> State map(State state, NameData nameData, Function2 function2) {
        StateKt$$ExternalSyntheticLambda4 stateKt$$ExternalSyntheticLambda4 = new StateKt$$ExternalSyntheticLambda4(0);
        stateKt$$ExternalSyntheticLambda4.f$0 = nameData;
        stateKt$$ExternalSyntheticLambda4.f$1 = state;
        stateKt$$ExternalSyntheticLambda4.f$2 = function2;
        VarHandle.storeStoreFence();
        return new StateInit(new Init(nameData, stateKt$$ExternalSyntheticLambda4));
    }

    public static final <A, B> State mapCheapUnsafe(State state, NameData nameData, Function2 function2) {
        StateKt$$ExternalSyntheticLambda4 stateKt$$ExternalSyntheticLambda4 = new StateKt$$ExternalSyntheticLambda4(2);
        stateKt$$ExternalSyntheticLambda4.f$1 = state;
        stateKt$$ExternalSyntheticLambda4.f$0 = nameData;
        stateKt$$ExternalSyntheticLambda4.f$2 = function2;
        VarHandle.storeStoreFence();
        return new StateInit(new Init(nameData, stateKt$$ExternalSyntheticLambda4));
    }

    public static final <A> State stateOf(NameData nameData, A a) {
        return new StateInit(new Init(nameData, new InitKt$constInit$1(StateImplKt.constState(nameData, a))));
    }

    public static final <A> Events transitions(State state, NameData nameData) {
        NameData fullNameTag;
        String[] strArr = {"changes"};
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
        EventsInit eventsInitChanges = changes(state, fullNameTag);
        StateKt$$ExternalSyntheticLambda8 stateKt$$ExternalSyntheticLambda8 = new StateKt$$ExternalSyntheticLambda8(3);
        stateKt$$ExternalSyntheticLambda8.f$0 = state;
        VarHandle.storeStoreFence();
        return EventsKt.map(eventsInitChanges, nameData, stateKt$$ExternalSyntheticLambda8);
    }

    public static final <A, B> Pair<State, State> unzip(State state, NameData nameData) {
        NameData fullNameTag;
        String[] strArr = {"getFirst"};
        boolean z = TaggingKt.TaggingEnabled;
        if (!z) {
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
        State map = map(state, fullNameTag, new StateKt$$ExternalSyntheticLambda0(1));
        String[] strArr2 = {"getSecond"};
        if (!z) {
            nameData = NameTaggingDisabled.INSTANCE;
        } else if (!(nameData instanceof NameTaggingDisabled)) {
            if (!(nameData instanceof FullNameTag)) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            nameData = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new TaggingKt$appendNames$$inlined$mapName$1(nameData, strArr2, "-")), ((FullNameTag) nameData).getOperatorName());
        }
        return TuplesKt.to(map, map(state, nameData, new StateKt$$ExternalSyntheticLambda0(2)));
    }

    public static final <A> State flatten(State state, NameData nameData) {
        return flatMap(state, nameData, new StateKt$$ExternalSyntheticLambda0(0));
    }

    public static final <T> MutableState MutableState(DeferredValue deferredValue, NameTag nameTag) {
        return MutableState(deferredValue.getUnwrapped$vendor__oplus__packages__apps__systemui__utils__kairos__android_common__kairos(), nameTag);
    }

    public static final <T> MutableState MutableState(NameTag nameTag, Function0 function0) {
        return MutableState(LazyKt__LazyJVMKt.lazy(function0), nameTag);
    }

    public static final <T> MutableState MutableState(T t, NameTag nameTag) {
        return MutableState(LazyKt__LazyKt.lazyOf(t), nameTag);
    }

    public static final <A> State stateOf(A a) {
        return stateOf(TaggingKt.toNameData(TaggingKt.nameTag("stateOf"), "stateOf"), a);
    }

    public static final <A> State defer(DeferredValue deferredValue) {
        NameTaggingDisabled nameTaggingDisabled = NameTaggingDisabled.INSTANCE;
        StateKt$defer$$inlined$deferInline$1 stateKt$defer$$inlined$deferInline$1 = new StateKt$defer$$inlined$deferInline$1(1);
        stateKt$defer$$inlined$deferInline$1.$this_defer$inlined = deferredValue;
        VarHandle.storeStoreFence();
        return new StateInit(new Init(nameTaggingDisabled, stateKt$defer$$inlined$deferInline$1));
    }

    public static final <A, B> State flatMap(State state, Function2 function2) {
        return flatMap(state, TaggingKt.toNameData(TaggingKt.nameTag("State.flatMap"), "State.flatMap"), function2);
    }

    public static final <A, B> State map(State state, Function2 function2) {
        return map(state, TaggingKt.toNameData(TaggingKt.nameTag("State.map"), "State.map"), function2);
    }

    public static final <A, B> State mapCheapUnsafe(State state, Function2 function2) {
        return mapCheapUnsafe(state, TaggingKt.toNameData(TaggingKt.nameTag("State.mapCheapUnsafe"), "State.mapCheapUnsafe"), function2);
    }

    public static final <A, B> Pair<State, State> unzip(State state) {
        return unzip(state, TaggingKt.toNameData(TaggingKt.nameTag("State.unzip"), "State.unzip"));
    }
}
