package com.android.systemui.kairos.internal;

import com.android.systemui.kairos.MergeKt$$ExternalSyntheticOutline0;
import com.android.systemui.kairos.internal.store.ArrayMapK;
import com.android.systemui.kairos.internal.store.HashMapK;
import com.android.systemui.kairos.internal.store.SingletonMapK;
import com.android.systemui.kairos.util.FullNameTag;
import com.android.systemui.kairos.util.NameData;
import com.android.systemui.kairos.util.NameTaggingDisabled;
import com.android.systemui.kairos.util.TaggingKt;
import com.android.systemui.kairos.util.TaggingKt$appendNames$$inlined$mapName$1;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.functions.Function7;
import kotlin.jvm.functions.Function8;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class StateImplKt {
    public static final <A> StateImpl activatedStateSource(NameData nameData, EvalScope evalScope, Function1 function1, Lazy lazy) {
        NameData fullNameTag;
        NameData fullNameTag2;
        NameData fullNameTag3;
        NameData fullNameTag4;
        StateSource stateSource = new StateSource(lazy, nameData);
        String[] strArr = {"calm"};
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
        String[] strArr2 = {"newValues"};
        if (!z) {
            fullNameTag2 = NameTaggingDisabled.INSTANCE;
        } else if (fullNameTag instanceof NameTaggingDisabled) {
            fullNameTag2 = fullNameTag;
        } else {
            if (!(fullNameTag instanceof FullNameTag)) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            fullNameTag2 = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new TaggingKt$appendNames$$inlined$mapName$1(fullNameTag, strArr2, "-")), ((FullNameTag) fullNameTag).getOperatorName());
        }
        PullNodesKt$cached$$inlined$EventsImplCheap$1 pullNodesKt$cached$$inlined$EventsImplCheap$1 = new PullNodesKt$cached$$inlined$EventsImplCheap$1(function1, fullNameTag2, new StateImplKt$distinctChanges$newValues$1(stateSource));
        String[] strArr3 = {"newValues", "cached"};
        if (!z) {
            fullNameTag3 = NameTaggingDisabled.INSTANCE;
        } else if (fullNameTag instanceof NameTaggingDisabled) {
            fullNameTag3 = fullNameTag;
        } else {
            if (!(fullNameTag instanceof FullNameTag)) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            fullNameTag3 = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new TaggingKt$appendNames$$inlined$mapName$1(fullNameTag, strArr3, "-")), ((FullNameTag) fullNameTag).getOperatorName());
        }
        EventsImpl eventsImplFilterPresentImpl = FilterNodeKt.filterPresentImpl(fullNameTag, new AnonymousClass1(PullNodesKt.cached(pullNodesKt$cached$$inlined$EventsImplCheap$1, fullNameTag3)));
        String[] strArr4 = {"activateState"};
        if (!z) {
            fullNameTag4 = NameTaggingDisabled.INSTANCE;
        } else if (nameData instanceof NameTaggingDisabled) {
            fullNameTag4 = nameData;
        } else {
            if (!(nameData instanceof FullNameTag)) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            fullNameTag4 = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new TaggingKt$appendNames$$inlined$mapName$1(nameData, strArr4, "-")), ((FullNameTag) nameData).getOperatorName());
        }
        Output output = new Output(fullNameTag4, new StateImplKt$activatedStateSource$$inlined$OneShot$1(eventsImplFilterPresentImpl, stateSource));
        output.setResult(Unit.INSTANCE);
        evalScope.scheduleOutput(output);
        return new StateImpl(nameData, eventsImplFilterPresentImpl, stateSource);
    }

    public static final <A> StateImpl constState(NameData nameData, A a) {
        return new StateImpl(nameData, PullNodesKt.getNeverImpl(), new StateSource(a, nameData));
    }

    public static final <A> EventsImpl distinctChanges(Function1 function1, NameData nameData, CachedStateStore cachedStateStore) {
        NameData fullNameTag;
        NameData fullNameTag2;
        String[] strArr = {"newValues"};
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
        PullNodesKt$cached$$inlined$EventsImplCheap$1 pullNodesKt$cached$$inlined$EventsImplCheap$1 = new PullNodesKt$cached$$inlined$EventsImplCheap$1(function1, fullNameTag, new StateImplKt$distinctChanges$newValues$1(cachedStateStore));
        String[] strArr2 = {"newValues", "cached"};
        if (!z) {
            fullNameTag2 = NameTaggingDisabled.INSTANCE;
        } else if (nameData instanceof NameTaggingDisabled) {
            fullNameTag2 = nameData;
        } else {
            if (!(nameData instanceof FullNameTag)) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            fullNameTag2 = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new TaggingKt$appendNames$$inlined$mapName$1(nameData, strArr2, "-")), ((FullNameTag) nameData).getOperatorName());
        }
        return FilterNodeKt.filterPresentImpl(nameData, new AnonymousClass1(PullNodesKt.cached(pullNodesKt$cached$$inlined$EventsImplCheap$1, fullNameTag2)));
    }

    public static final <A, B> StateImpl flatMapStateImpl(Function1 function1, NameData nameData, Function2 function2) {
        NameData fullNameTag;
        String[] strArr = {"mapStatePreFlatten"};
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
        StateImpl stateImplMapStateImpl = mapStateImpl(function1, fullNameTag, function2);
        StateImplKt$$ExternalSyntheticLambda6 stateImplKt$$ExternalSyntheticLambda6 = new StateImplKt$$ExternalSyntheticLambda6(2);
        stateImplKt$$ExternalSyntheticLambda6.f$0 = stateImplMapStateImpl;
        VarHandle.storeStoreFence();
        return flattenStateImpl(stateImplKt$$ExternalSyntheticLambda6, nameData);
    }

    public static final <A> StateImpl flattenStateImpl(Function1 function1, NameData nameData) {
        NameData fullNameTag;
        NameData fullNameTag2;
        NameData fullNameTag3;
        NameData fullNameTag4;
        NameData fullNameTag5;
        NameData fullNameTag6;
        NameData fullNameTag7;
        String[] strArr = {"switchEvents"};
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
        StateImplKt$$ExternalSyntheticLambda26 stateImplKt$$ExternalSyntheticLambda26 = new StateImplKt$$ExternalSyntheticLambda26();
        StateImplKt$mapStateImpl$$inlined$mapImpl$1 stateImplKt$mapStateImpl$$inlined$mapImpl$1 = new StateImplKt$mapStateImpl$$inlined$mapImpl$1(2);
        stateImplKt$mapStateImpl$$inlined$mapImpl$1.$nameData$inlined = fullNameTag;
        stateImplKt$mapStateImpl$$inlined$mapImpl$1.$transform$inlined = stateImplKt$$ExternalSyntheticLambda26;
        stateImplKt$mapStateImpl$$inlined$mapImpl$1.$stateImpl$inlined = function1;
        VarHandle.storeStoreFence();
        String[] strArr2 = {"innerChanges"};
        if (!z) {
            fullNameTag2 = NameTaggingDisabled.INSTANCE;
        } else if (nameData instanceof NameTaggingDisabled) {
            fullNameTag2 = nameData;
        } else {
            if (!(nameData instanceof FullNameTag)) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            fullNameTag2 = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new TaggingKt$appendNames$$inlined$mapName$1(nameData, strArr2, "-")), ((FullNameTag) nameData).getOperatorName());
        }
        StateImplKt$$ExternalSyntheticLambda27 stateImplKt$$ExternalSyntheticLambda27 = new StateImplKt$$ExternalSyntheticLambda27();
        stateImplKt$$ExternalSyntheticLambda27.f$0 = nameData;
        stateImplKt$$ExternalSyntheticLambda27.f$1 = stateImplKt$mapStateImpl$$inlined$mapImpl$1;
        VarHandle.storeStoreFence();
        StateImplKt$mapStateImpl$$inlined$mapImpl$1 stateImplKt$mapStateImpl$$inlined$mapImpl$12 = new StateImplKt$mapStateImpl$$inlined$mapImpl$1(3);
        stateImplKt$mapStateImpl$$inlined$mapImpl$12.$nameData$inlined = fullNameTag2;
        stateImplKt$mapStateImpl$$inlined$mapImpl$12.$transform$inlined = stateImplKt$$ExternalSyntheticLambda27;
        stateImplKt$mapStateImpl$$inlined$mapImpl$12.$stateImpl$inlined = function1;
        VarHandle.storeStoreFence();
        String[] strArr3 = {"switchedChanges"};
        if (!z) {
            fullNameTag3 = NameTaggingDisabled.INSTANCE;
        } else if (nameData instanceof NameTaggingDisabled) {
            fullNameTag3 = nameData;
        } else {
            if (!(nameData instanceof FullNameTag)) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            fullNameTag3 = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new TaggingKt$appendNames$$inlined$mapName$1(nameData, strArr3, "-")), ((FullNameTag) nameData).getOperatorName());
        }
        String[] strArr4 = {"patches"};
        if (!z) {
            fullNameTag4 = NameTaggingDisabled.INSTANCE;
        } else if (fullNameTag3 instanceof NameTaggingDisabled) {
            fullNameTag4 = fullNameTag3;
        } else {
            if (!(fullNameTag3 instanceof FullNameTag)) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            fullNameTag4 = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new TaggingKt$appendNames$$inlined$mapName$1(fullNameTag3, strArr4, "-")), ((FullNameTag) fullNameTag3).getOperatorName());
        }
        StateImplKt$flattenStateImpl$$inlined$switchPromptImplSingle$1 stateImplKt$flattenStateImpl$$inlined$switchPromptImplSingle$1 = new StateImplKt$flattenStateImpl$$inlined$switchPromptImplSingle$1();
        stateImplKt$flattenStateImpl$$inlined$switchPromptImplSingle$1.$nameData$inlined = fullNameTag4;
        stateImplKt$flattenStateImpl$$inlined$switchPromptImplSingle$1.$innerChanges$inlined = stateImplKt$mapStateImpl$$inlined$mapImpl$12;
        VarHandle.storeStoreFence();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$newValues = function1;
        VarHandle.storeStoreFence();
        EventsImpl eventsImplSwitchPromptImpl = MuxPromptKt.switchPromptImpl(fullNameTag3, anonymousClass1, new MuxPromptKt$switchPromptImplSingle$switchPromptImpl$1(stateImplKt$flattenStateImpl$$inlined$switchPromptImplSingle$1), SingletonMapK.Factory.INSTANCE, MuxPromptKt$switchPromptImplSingle$switchPromptImpl$3.INSTANCE);
        String[] strArr5 = {"getResult"};
        if (!z) {
            fullNameTag3 = NameTaggingDisabled.INSTANCE;
        } else if (!(fullNameTag3 instanceof NameTaggingDisabled)) {
            if (!(fullNameTag3 instanceof FullNameTag)) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            fullNameTag3 = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new TaggingKt$appendNames$$inlined$mapName$1(fullNameTag3, strArr5, "-")), ((FullNameTag) fullNameTag3).getOperatorName());
        }
        MuxPromptKt$switchPromptImplSingle$$inlined$mapImpl$1 muxPromptKt$switchPromptImplSingle$$inlined$mapImpl$1 = new MuxPromptKt$switchPromptImplSingle$$inlined$mapImpl$1(eventsImplSwitchPromptImpl, fullNameTag3);
        DerivedFlatten derivedFlatten = new DerivedFlatten(nameData, function1);
        String[] strArr6 = {"calm"};
        if (!z) {
            fullNameTag5 = NameTaggingDisabled.INSTANCE;
        } else if (nameData instanceof NameTaggingDisabled) {
            fullNameTag5 = nameData;
        } else {
            if (!(nameData instanceof FullNameTag)) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            fullNameTag5 = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new TaggingKt$appendNames$$inlined$mapName$1(nameData, strArr6, "-")), ((FullNameTag) nameData).getOperatorName());
        }
        String[] strArr7 = {"newValues"};
        if (!z) {
            fullNameTag6 = NameTaggingDisabled.INSTANCE;
        } else if (fullNameTag5 instanceof NameTaggingDisabled) {
            fullNameTag6 = fullNameTag5;
        } else {
            if (!(fullNameTag5 instanceof FullNameTag)) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            fullNameTag6 = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new TaggingKt$appendNames$$inlined$mapName$1(fullNameTag5, strArr7, "-")), ((FullNameTag) fullNameTag5).getOperatorName());
        }
        StateImplKt$distinctChanges$newValues$1 stateImplKt$distinctChanges$newValues$1 = new StateImplKt$distinctChanges$newValues$1(derivedFlatten);
        StateImplKt$mapStateImpl$$inlined$mapImpl$1 stateImplKt$mapStateImpl$$inlined$mapImpl$13 = new StateImplKt$mapStateImpl$$inlined$mapImpl$1(1);
        stateImplKt$mapStateImpl$$inlined$mapImpl$13.$nameData$inlined = fullNameTag6;
        stateImplKt$mapStateImpl$$inlined$mapImpl$13.$transform$inlined = stateImplKt$distinctChanges$newValues$1;
        stateImplKt$mapStateImpl$$inlined$mapImpl$13.$stateImpl$inlined = muxPromptKt$switchPromptImplSingle$$inlined$mapImpl$1;
        VarHandle.storeStoreFence();
        String[] strArr8 = {"newValues", "cached"};
        if (!z) {
            fullNameTag7 = NameTaggingDisabled.INSTANCE;
        } else if (fullNameTag5 instanceof NameTaggingDisabled) {
            fullNameTag7 = fullNameTag5;
        } else {
            if (!(fullNameTag5 instanceof FullNameTag)) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            fullNameTag7 = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new TaggingKt$appendNames$$inlined$mapName$1(fullNameTag5, strArr8, "-")), ((FullNameTag) fullNameTag5).getOperatorName());
        }
        return new StateImpl(nameData, FilterNodeKt.filterPresentImpl(fullNameTag5, new AnonymousClass1(PullNodesKt.cached(stateImplKt$mapStateImpl$$inlined$mapImpl$13, fullNameTag7))), derivedFlatten);
    }

    public static final <A, B> StateImpl mapStateImpl(Function1 function1, NameData nameData, Function2 function2) {
        NameData fullNameTag;
        NameData fullNameTag2;
        NameData fullNameTag3;
        NameData fullNameTag4;
        DerivedMap derivedMap = new DerivedMap(nameData, function1, function2);
        String[] strArr = {"mappedChanges"};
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
        StateImplKt$$ExternalSyntheticLambda12 stateImplKt$$ExternalSyntheticLambda12 = new StateImplKt$$ExternalSyntheticLambda12(1);
        stateImplKt$$ExternalSyntheticLambda12.f$0 = function2;
        VarHandle.storeStoreFence();
        StateImplKt$mapStateImpl$$inlined$mapImpl$1 stateImplKt$mapStateImpl$$inlined$mapImpl$1 = new StateImplKt$mapStateImpl$$inlined$mapImpl$1(0);
        stateImplKt$mapStateImpl$$inlined$mapImpl$1.$nameData$inlined = fullNameTag;
        stateImplKt$mapStateImpl$$inlined$mapImpl$1.$transform$inlined = stateImplKt$$ExternalSyntheticLambda12;
        stateImplKt$mapStateImpl$$inlined$mapImpl$1.$stateImpl$inlined = function1;
        VarHandle.storeStoreFence();
        String[] strArr2 = {"calm"};
        if (!z) {
            fullNameTag2 = NameTaggingDisabled.INSTANCE;
        } else if (nameData instanceof NameTaggingDisabled) {
            fullNameTag2 = nameData;
        } else {
            if (!(nameData instanceof FullNameTag)) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            fullNameTag2 = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new TaggingKt$appendNames$$inlined$mapName$1(nameData, strArr2, "-")), ((FullNameTag) nameData).getOperatorName());
        }
        String[] strArr3 = {"newValues"};
        if (!z) {
            fullNameTag3 = NameTaggingDisabled.INSTANCE;
        } else if (fullNameTag2 instanceof NameTaggingDisabled) {
            fullNameTag3 = fullNameTag2;
        } else {
            if (!(fullNameTag2 instanceof FullNameTag)) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            fullNameTag3 = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new TaggingKt$appendNames$$inlined$mapName$1(fullNameTag2, strArr3, "-")), ((FullNameTag) fullNameTag2).getOperatorName());
        }
        StateImplKt$distinctChanges$newValues$1 stateImplKt$distinctChanges$newValues$1 = new StateImplKt$distinctChanges$newValues$1(derivedMap);
        StateImplKt$mapStateImpl$$inlined$mapImpl$1 stateImplKt$mapStateImpl$$inlined$mapImpl$12 = new StateImplKt$mapStateImpl$$inlined$mapImpl$1(4);
        stateImplKt$mapStateImpl$$inlined$mapImpl$12.$nameData$inlined = fullNameTag3;
        stateImplKt$mapStateImpl$$inlined$mapImpl$12.$transform$inlined = stateImplKt$distinctChanges$newValues$1;
        stateImplKt$mapStateImpl$$inlined$mapImpl$12.$stateImpl$inlined = stateImplKt$mapStateImpl$$inlined$mapImpl$1;
        VarHandle.storeStoreFence();
        String[] strArr4 = {"newValues", "cached"};
        if (!z) {
            fullNameTag4 = NameTaggingDisabled.INSTANCE;
        } else if (fullNameTag2 instanceof NameTaggingDisabled) {
            fullNameTag4 = fullNameTag2;
        } else {
            if (!(fullNameTag2 instanceof FullNameTag)) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            fullNameTag4 = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new TaggingKt$appendNames$$inlined$mapName$1(fullNameTag2, strArr4, "-")), ((FullNameTag) fullNameTag2).getOperatorName());
        }
        return new StateImpl(nameData, FilterNodeKt.filterPresentImpl(fullNameTag2, new AnonymousClass1(PullNodesKt.cached(stateImplKt$mapStateImpl$$inlined$mapImpl$12, fullNameTag4))), derivedMap);
    }

    public static final <A, B> StateImpl mapStateImplCheap(Init init, NameData nameData, Function2 function2) {
        NameData fullNameTag;
        String[] strArr = {"mappedCheapChanges"};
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
        StateImplKt$$ExternalSyntheticLambda12 stateImplKt$$ExternalSyntheticLambda12 = new StateImplKt$$ExternalSyntheticLambda12(0);
        stateImplKt$$ExternalSyntheticLambda12.f$0 = function2;
        VarHandle.storeStoreFence();
        StateImplKt$mapStateImpl$$inlined$mapImpl$1 stateImplKt$mapStateImpl$$inlined$mapImpl$1 = new StateImplKt$mapStateImpl$$inlined$mapImpl$1(5);
        stateImplKt$mapStateImpl$$inlined$mapImpl$1.$nameData$inlined = fullNameTag;
        stateImplKt$mapStateImpl$$inlined$mapImpl$1.$transform$inlined = stateImplKt$$ExternalSyntheticLambda12;
        stateImplKt$mapStateImpl$$inlined$mapImpl$1.$stateImpl$inlined = init;
        VarHandle.storeStoreFence();
        return new StateImpl(nameData, stateImplKt$mapStateImpl$$inlined$mapImpl$1, new DerivedMapCheap(nameData, init, function2));
    }

    public static final <V> StateImpl zipStateList(NameData nameData, Init init) {
        NameData fullNameTag;
        NameData fullNameTag2;
        ArrayMapK.Factory factory = ArrayMapK.Factory.INSTANCE;
        DerivedZippedList derivedZippedList = new DerivedZippedList(nameData, init);
        String[] strArr = {"mergedChanges"};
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
        StateImplKt$$ExternalSyntheticLambda6 stateImplKt$$ExternalSyntheticLambda6 = new StateImplKt$$ExternalSyntheticLambda6(0);
        stateImplKt$$ExternalSyntheticLambda6.f$0 = init;
        VarHandle.storeStoreFence();
        StateImplKt$$ExternalSyntheticLambda1 stateImplKt$$ExternalSyntheticLambda1 = new StateImplKt$$ExternalSyntheticLambda1(7);
        StateImplKt$$ExternalSyntheticLambda8 stateImplKt$$ExternalSyntheticLambda8 = new StateImplKt$$ExternalSyntheticLambda8();
        stateImplKt$$ExternalSyntheticLambda8.f$0 = init;
        stateImplKt$$ExternalSyntheticLambda8.f$1 = derivedZippedList;
        VarHandle.storeStoreFence();
        EventsImpl eventsImplSwitchDeferredImpl = MuxDeferredKt.switchDeferredImpl(fullNameTag, stateImplKt$$ExternalSyntheticLambda6, stateImplKt$$ExternalSyntheticLambda1, factory, stateImplKt$$ExternalSyntheticLambda8);
        String[] strArr2 = {"cached"};
        if (!z) {
            fullNameTag2 = NameTaggingDisabled.INSTANCE;
        } else if (nameData instanceof NameTaggingDisabled) {
            fullNameTag2 = nameData;
        } else {
            if (!(nameData instanceof FullNameTag)) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            fullNameTag2 = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new TaggingKt$appendNames$$inlined$mapName$1(nameData, strArr2, "-")), ((FullNameTag) nameData).getOperatorName());
        }
        return new StateImpl(nameData, PullNodesKt.cached(eventsImplSwitchDeferredImpl, fullNameTag2), derivedZippedList);
    }

    public static final <K, V> StateImpl zipStateMap(NameData nameData, int i, Init init) {
        NameData fullNameTag;
        NameData fullNameTag2;
        NameData fullNameTag3;
        HashMapK.Factory factory = new HashMapK.Factory();
        DerivedZippedMap derivedZippedMap = new DerivedZippedMap(nameData, i, init, factory);
        String[] strArr = {"mergedChanges"};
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
        StateImplKt$$ExternalSyntheticLambda6 stateImplKt$$ExternalSyntheticLambda6 = new StateImplKt$$ExternalSyntheticLambda6(1);
        stateImplKt$$ExternalSyntheticLambda6.f$0 = init;
        VarHandle.storeStoreFence();
        StateImplKt$$ExternalSyntheticLambda1 stateImplKt$$ExternalSyntheticLambda1 = new StateImplKt$$ExternalSyntheticLambda1(1);
        StateImplKt$zipStateMap$changes$3 stateImplKt$zipStateMap$changes$3 = new StateImplKt$zipStateMap$changes$3();
        stateImplKt$zipStateMap$changes$3.$storeFactory = factory;
        stateImplKt$zipStateMap$changes$3.$numStates = i;
        stateImplKt$zipStateMap$changes$3.$states = init;
        stateImplKt$zipStateMap$changes$3.$stateStore = derivedZippedMap;
        VarHandle.storeStoreFence();
        EventsImpl eventsImplSwitchDeferredImpl = MuxDeferredKt.switchDeferredImpl(fullNameTag, stateImplKt$$ExternalSyntheticLambda6, stateImplKt$$ExternalSyntheticLambda1, factory, stateImplKt$zipStateMap$changes$3);
        String[] strArr2 = {"cached"};
        if (!z) {
            fullNameTag2 = NameTaggingDisabled.INSTANCE;
        } else if (nameData instanceof NameTaggingDisabled) {
            fullNameTag2 = nameData;
        } else {
            if (!(nameData instanceof FullNameTag)) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            fullNameTag2 = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new TaggingKt$appendNames$$inlined$mapName$1(nameData, strArr2, "-")), ((FullNameTag) nameData).getOperatorName());
        }
        EventsImpl eventsImplCached = PullNodesKt.cached(eventsImplSwitchDeferredImpl, fullNameTag2);
        String[] strArr3 = {"fromMapK"};
        if (!z) {
            fullNameTag3 = NameTaggingDisabled.INSTANCE;
        } else if (nameData instanceof NameTaggingDisabled) {
            fullNameTag3 = nameData;
        } else {
            if (!(nameData instanceof FullNameTag)) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            fullNameTag3 = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new TaggingKt$appendNames$$inlined$mapName$1(nameData, strArr3, "-")), ((FullNameTag) nameData).getOperatorName());
        }
        return mapStateImplCheap(new Init(fullNameTag3, new InitKt$constInit$1(new StateImpl(nameData, eventsImplCached, derivedZippedMap))), fullNameTag3, new StateImplKt$$ExternalSyntheticLambda11());
    }

    public static final <A, B, C, D, E, F, G, Z> StateImpl zipStates(NameData nameData, Init init, Init init2, Init init3, Init init4, Init init5, Init init6, Init init7, Function8 function8) {
        NameData fullNameTag;
        NameData fullNameTag2;
        NameData fullNameTag3;
        NameData fullNameTag4;
        DerivedZipped7 derivedZipped7 = new DerivedZipped7(nameData, init, init2, init3, init4, init5, init6, init7, function8);
        String[] strArr = {"mergedChanges"};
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
        StateImplKt$$ExternalSyntheticLambda3 stateImplKt$$ExternalSyntheticLambda3 = new StateImplKt$$ExternalSyntheticLambda3();
        stateImplKt$$ExternalSyntheticLambda3.f$0 = init;
        stateImplKt$$ExternalSyntheticLambda3.f$1 = init2;
        stateImplKt$$ExternalSyntheticLambda3.f$2 = init3;
        stateImplKt$$ExternalSyntheticLambda3.f$3 = init4;
        stateImplKt$$ExternalSyntheticLambda3.f$4 = init5;
        stateImplKt$$ExternalSyntheticLambda3.f$5 = init6;
        stateImplKt$$ExternalSyntheticLambda3.f$6 = init7;
        VarHandle.storeStoreFence();
        StateImplKt$$ExternalSyntheticLambda1 stateImplKt$$ExternalSyntheticLambda1 = new StateImplKt$$ExternalSyntheticLambda1(6);
        ArrayMapK.Factory factory = ArrayMapK.Factory.INSTANCE;
        StateImplKt$$ExternalSyntheticLambda5 stateImplKt$$ExternalSyntheticLambda5 = new StateImplKt$$ExternalSyntheticLambda5();
        stateImplKt$$ExternalSyntheticLambda5.f$0 = init;
        stateImplKt$$ExternalSyntheticLambda5.f$1 = init2;
        stateImplKt$$ExternalSyntheticLambda5.f$2 = init3;
        stateImplKt$$ExternalSyntheticLambda5.f$3 = init4;
        stateImplKt$$ExternalSyntheticLambda5.f$4 = init5;
        stateImplKt$$ExternalSyntheticLambda5.f$5 = init6;
        stateImplKt$$ExternalSyntheticLambda5.f$6 = init7;
        stateImplKt$$ExternalSyntheticLambda5.f$7 = function8;
        VarHandle.storeStoreFence();
        EventsImpl eventsImplSwitchDeferredImpl = MuxDeferredKt.switchDeferredImpl(fullNameTag, stateImplKt$$ExternalSyntheticLambda3, stateImplKt$$ExternalSyntheticLambda1, factory, stateImplKt$$ExternalSyntheticLambda5);
        String[] strArr2 = {"calm"};
        if (!z) {
            fullNameTag2 = NameTaggingDisabled.INSTANCE;
        } else if (nameData instanceof NameTaggingDisabled) {
            fullNameTag2 = nameData;
        } else {
            if (!(nameData instanceof FullNameTag)) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            fullNameTag2 = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new TaggingKt$appendNames$$inlined$mapName$1(nameData, strArr2, "-")), ((FullNameTag) nameData).getOperatorName());
        }
        String[] strArr3 = {"newValues"};
        if (!z) {
            fullNameTag3 = NameTaggingDisabled.INSTANCE;
        } else if (fullNameTag2 instanceof NameTaggingDisabled) {
            fullNameTag3 = fullNameTag2;
        } else {
            if (!(fullNameTag2 instanceof FullNameTag)) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            fullNameTag3 = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new TaggingKt$appendNames$$inlined$mapName$1(fullNameTag2, strArr3, "-")), ((FullNameTag) fullNameTag2).getOperatorName());
        }
        StateImplKt$distinctChanges$newValues$1 stateImplKt$distinctChanges$newValues$1 = new StateImplKt$distinctChanges$newValues$1(derivedZipped7);
        StateImplKt$zipStates$$inlined$distinctChanges$1 stateImplKt$zipStates$$inlined$distinctChanges$1 = new StateImplKt$zipStates$$inlined$distinctChanges$1(5);
        stateImplKt$zipStates$$inlined$distinctChanges$1.$nameData$inlined = fullNameTag3;
        stateImplKt$zipStates$$inlined$distinctChanges$1.$transform$inlined = stateImplKt$distinctChanges$newValues$1;
        stateImplKt$zipStates$$inlined$distinctChanges$1.$mergedChanges$inlined = eventsImplSwitchDeferredImpl;
        VarHandle.storeStoreFence();
        String[] strArr4 = {"newValues", "cached"};
        if (!z) {
            fullNameTag4 = NameTaggingDisabled.INSTANCE;
        } else if (fullNameTag2 instanceof NameTaggingDisabled) {
            fullNameTag4 = fullNameTag2;
        } else {
            if (!(fullNameTag2 instanceof FullNameTag)) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            fullNameTag4 = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new TaggingKt$appendNames$$inlined$mapName$1(fullNameTag2, strArr4, "-")), ((FullNameTag) fullNameTag2).getOperatorName());
        }
        return new StateImpl(nameData, FilterNodeKt.filterPresentImpl(fullNameTag2, new AnonymousClass1(PullNodesKt.cached(stateImplKt$zipStates$$inlined$distinctChanges$1, fullNameTag4))), derivedZipped7);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.kairos.internal.StateImplKt$distinctChanges$1, reason: invalid class name */
    /* loaded from: classes3.dex */
    public final class AnonymousClass1 implements Function1 {
        public /* synthetic */ Object $newValues;
        public final /* synthetic */ int $r8$classId = 1;

        public AnonymousClass1(EventsImpl eventsImpl) {
            this.$newValues = eventsImpl;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            switch (this.$r8$classId) {
                case 0:
                    return (EventsImpl) this.$newValues;
                default:
                    EvalScope evalScope = (EvalScope) obj;
                    return new SingletonMapK(((StateImpl) MergeKt$$ExternalSyntheticOutline0.m((StateImpl) ((Function1) this.$newValues).invoke(evalScope), evalScope)).getChanges());
            }
        }

        public /* synthetic */ AnonymousClass1() {
        }
    }

    public static final <A, B, C, Z> StateImpl zipStates(NameData nameData, Init init, Init init2, Init init3, Function4 function4) {
        NameData fullNameTag;
        NameData fullNameTag2;
        NameData fullNameTag3;
        NameData fullNameTag4;
        DerivedZipped3 derivedZipped3 = new DerivedZipped3(nameData, init, init2, init3, function4);
        String[] strArr = {"mergedChanges"};
        boolean z = TaggingKt.TaggingEnabled;
        if (!z) {
            fullNameTag = NameTaggingDisabled.INSTANCE;
        } else if (nameData instanceof NameTaggingDisabled) {
            fullNameTag = nameData;
        } else if (nameData instanceof FullNameTag) {
            fullNameTag = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new TaggingKt$appendNames$$inlined$mapName$1(nameData, strArr, "-")), ((FullNameTag) nameData).getOperatorName());
        } else {
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
            return null;
        }
        StateImplKt$$ExternalSyntheticLambda0 stateImplKt$$ExternalSyntheticLambda0 = new StateImplKt$$ExternalSyntheticLambda0();
        stateImplKt$$ExternalSyntheticLambda0.f$0 = init;
        stateImplKt$$ExternalSyntheticLambda0.f$1 = init2;
        stateImplKt$$ExternalSyntheticLambda0.f$2 = init3;
        VarHandle.storeStoreFence();
        StateImplKt$$ExternalSyntheticLambda1 stateImplKt$$ExternalSyntheticLambda1 = new StateImplKt$$ExternalSyntheticLambda1(0);
        ArrayMapK.Factory factory = ArrayMapK.Factory.INSTANCE;
        StateImplKt$$ExternalSyntheticLambda2 stateImplKt$$ExternalSyntheticLambda2 = new StateImplKt$$ExternalSyntheticLambda2();
        stateImplKt$$ExternalSyntheticLambda2.f$0 = init;
        stateImplKt$$ExternalSyntheticLambda2.f$1 = init2;
        stateImplKt$$ExternalSyntheticLambda2.f$2 = init3;
        stateImplKt$$ExternalSyntheticLambda2.f$3 = function4;
        VarHandle.storeStoreFence();
        EventsImpl eventsImplSwitchDeferredImpl = MuxDeferredKt.switchDeferredImpl(fullNameTag, stateImplKt$$ExternalSyntheticLambda0, stateImplKt$$ExternalSyntheticLambda1, factory, stateImplKt$$ExternalSyntheticLambda2);
        String[] strArr2 = {"calm"};
        if (!z) {
            fullNameTag2 = NameTaggingDisabled.INSTANCE;
        } else if (nameData instanceof NameTaggingDisabled) {
            fullNameTag2 = nameData;
        } else if (nameData instanceof FullNameTag) {
            fullNameTag2 = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new TaggingKt$appendNames$$inlined$mapName$1(nameData, strArr2, "-")), ((FullNameTag) nameData).getOperatorName());
        } else {
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
            return null;
        }
        String[] strArr3 = {"newValues"};
        if (!z) {
            fullNameTag3 = NameTaggingDisabled.INSTANCE;
        } else if (fullNameTag2 instanceof NameTaggingDisabled) {
            fullNameTag3 = fullNameTag2;
        } else if (fullNameTag2 instanceof FullNameTag) {
            fullNameTag3 = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new TaggingKt$appendNames$$inlined$mapName$1(fullNameTag2, strArr3, "-")), ((FullNameTag) fullNameTag2).getOperatorName());
        } else {
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
            return null;
        }
        StateImplKt$distinctChanges$newValues$1 stateImplKt$distinctChanges$newValues$1 = new StateImplKt$distinctChanges$newValues$1(derivedZipped3);
        StateImplKt$zipStates$$inlined$distinctChanges$1 stateImplKt$zipStates$$inlined$distinctChanges$1 = new StateImplKt$zipStates$$inlined$distinctChanges$1(1);
        stateImplKt$zipStates$$inlined$distinctChanges$1.$nameData$inlined = fullNameTag3;
        stateImplKt$zipStates$$inlined$distinctChanges$1.$transform$inlined = stateImplKt$distinctChanges$newValues$1;
        stateImplKt$zipStates$$inlined$distinctChanges$1.$mergedChanges$inlined = eventsImplSwitchDeferredImpl;
        VarHandle.storeStoreFence();
        String[] strArr4 = {"newValues", "cached"};
        if (!z) {
            fullNameTag4 = NameTaggingDisabled.INSTANCE;
        } else if (fullNameTag2 instanceof NameTaggingDisabled) {
            fullNameTag4 = fullNameTag2;
        } else if (fullNameTag2 instanceof FullNameTag) {
            fullNameTag4 = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new TaggingKt$appendNames$$inlined$mapName$1(fullNameTag2, strArr4, "-")), ((FullNameTag) fullNameTag2).getOperatorName());
        } else {
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
            return null;
        }
        return new StateImpl(nameData, FilterNodeKt.filterPresentImpl(fullNameTag2, new AnonymousClass1(PullNodesKt.cached(stateImplKt$zipStates$$inlined$distinctChanges$1, fullNameTag4))), derivedZipped3);
    }

    public static final <A, B, C, D, Z> StateImpl zipStates(NameData nameData, Init init, Init init2, Init init3, Init init4, Function5 function5) {
        NameData fullNameTag;
        NameData fullNameTag2;
        NameData fullNameTag3;
        NameData fullNameTag4;
        DerivedZipped4 derivedZipped4 = new DerivedZipped4(nameData, init, init2, init3, init4, function5);
        String[] strArr = {"mergedChanges"};
        boolean z = TaggingKt.TaggingEnabled;
        if (!z) {
            fullNameTag = NameTaggingDisabled.INSTANCE;
        } else if (nameData instanceof NameTaggingDisabled) {
            fullNameTag = nameData;
        } else if (nameData instanceof FullNameTag) {
            fullNameTag = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new TaggingKt$appendNames$$inlined$mapName$1(nameData, strArr, "-")), ((FullNameTag) nameData).getOperatorName());
        } else {
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
            return null;
        }
        StateImplKt$$ExternalSyntheticLambda19 stateImplKt$$ExternalSyntheticLambda19 = new StateImplKt$$ExternalSyntheticLambda19();
        stateImplKt$$ExternalSyntheticLambda19.f$0 = init;
        stateImplKt$$ExternalSyntheticLambda19.f$1 = init2;
        stateImplKt$$ExternalSyntheticLambda19.f$2 = init3;
        stateImplKt$$ExternalSyntheticLambda19.f$3 = init4;
        VarHandle.storeStoreFence();
        StateImplKt$$ExternalSyntheticLambda1 stateImplKt$$ExternalSyntheticLambda1 = new StateImplKt$$ExternalSyntheticLambda1(4);
        ArrayMapK.Factory factory = ArrayMapK.Factory.INSTANCE;
        StateImplKt$$ExternalSyntheticLambda21 stateImplKt$$ExternalSyntheticLambda21 = new StateImplKt$$ExternalSyntheticLambda21();
        stateImplKt$$ExternalSyntheticLambda21.f$0 = init;
        stateImplKt$$ExternalSyntheticLambda21.f$1 = init2;
        stateImplKt$$ExternalSyntheticLambda21.f$2 = init3;
        stateImplKt$$ExternalSyntheticLambda21.f$3 = init4;
        stateImplKt$$ExternalSyntheticLambda21.f$4 = function5;
        VarHandle.storeStoreFence();
        EventsImpl eventsImplSwitchDeferredImpl = MuxDeferredKt.switchDeferredImpl(fullNameTag, stateImplKt$$ExternalSyntheticLambda19, stateImplKt$$ExternalSyntheticLambda1, factory, stateImplKt$$ExternalSyntheticLambda21);
        String[] strArr2 = {"calm"};
        if (!z) {
            fullNameTag2 = NameTaggingDisabled.INSTANCE;
        } else if (nameData instanceof NameTaggingDisabled) {
            fullNameTag2 = nameData;
        } else if (nameData instanceof FullNameTag) {
            fullNameTag2 = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new TaggingKt$appendNames$$inlined$mapName$1(nameData, strArr2, "-")), ((FullNameTag) nameData).getOperatorName());
        } else {
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
            return null;
        }
        String[] strArr3 = {"newValues"};
        if (!z) {
            fullNameTag3 = NameTaggingDisabled.INSTANCE;
        } else if (fullNameTag2 instanceof NameTaggingDisabled) {
            fullNameTag3 = fullNameTag2;
        } else if (fullNameTag2 instanceof FullNameTag) {
            fullNameTag3 = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new TaggingKt$appendNames$$inlined$mapName$1(fullNameTag2, strArr3, "-")), ((FullNameTag) fullNameTag2).getOperatorName());
        } else {
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
            return null;
        }
        StateImplKt$distinctChanges$newValues$1 stateImplKt$distinctChanges$newValues$1 = new StateImplKt$distinctChanges$newValues$1(derivedZipped4);
        StateImplKt$zipStates$$inlined$distinctChanges$1 stateImplKt$zipStates$$inlined$distinctChanges$1 = new StateImplKt$zipStates$$inlined$distinctChanges$1(2);
        stateImplKt$zipStates$$inlined$distinctChanges$1.$nameData$inlined = fullNameTag3;
        stateImplKt$zipStates$$inlined$distinctChanges$1.$transform$inlined = stateImplKt$distinctChanges$newValues$1;
        stateImplKt$zipStates$$inlined$distinctChanges$1.$mergedChanges$inlined = eventsImplSwitchDeferredImpl;
        VarHandle.storeStoreFence();
        String[] strArr4 = {"newValues", "cached"};
        if (!z) {
            fullNameTag4 = NameTaggingDisabled.INSTANCE;
        } else if (fullNameTag2 instanceof NameTaggingDisabled) {
            fullNameTag4 = fullNameTag2;
        } else if (fullNameTag2 instanceof FullNameTag) {
            fullNameTag4 = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new TaggingKt$appendNames$$inlined$mapName$1(fullNameTag2, strArr4, "-")), ((FullNameTag) fullNameTag2).getOperatorName());
        } else {
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
            return null;
        }
        return new StateImpl(nameData, FilterNodeKt.filterPresentImpl(fullNameTag2, new AnonymousClass1(PullNodesKt.cached(stateImplKt$zipStates$$inlined$distinctChanges$1, fullNameTag4))), derivedZipped4);
    }

    public static final <A, B, C, D, E, Z> StateImpl zipStates(NameData nameData, Init init, Init init2, Init init3, Init init4, Init init5, Function6 function6) {
        NameData fullNameTag;
        NameData fullNameTag2;
        NameData fullNameTag3;
        NameData fullNameTag4;
        DerivedZipped5 derivedZipped5 = new DerivedZipped5(nameData, init, init2, init3, init4, init5, function6);
        String[] strArr = {"mergedChanges"};
        boolean z = TaggingKt.TaggingEnabled;
        if (!z) {
            fullNameTag = NameTaggingDisabled.INSTANCE;
        } else if (nameData instanceof NameTaggingDisabled) {
            fullNameTag = nameData;
        } else if (nameData instanceof FullNameTag) {
            fullNameTag = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new TaggingKt$appendNames$$inlined$mapName$1(nameData, strArr, "-")), ((FullNameTag) nameData).getOperatorName());
        } else {
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
            return null;
        }
        StateImplKt$$ExternalSyntheticLambda16 stateImplKt$$ExternalSyntheticLambda16 = new StateImplKt$$ExternalSyntheticLambda16();
        stateImplKt$$ExternalSyntheticLambda16.f$0 = init;
        stateImplKt$$ExternalSyntheticLambda16.f$1 = init2;
        stateImplKt$$ExternalSyntheticLambda16.f$2 = init3;
        stateImplKt$$ExternalSyntheticLambda16.f$3 = init4;
        stateImplKt$$ExternalSyntheticLambda16.f$4 = init5;
        VarHandle.storeStoreFence();
        int i = 3;
        StateImplKt$$ExternalSyntheticLambda1 stateImplKt$$ExternalSyntheticLambda1 = new StateImplKt$$ExternalSyntheticLambda1(3);
        ArrayMapK.Factory factory = ArrayMapK.Factory.INSTANCE;
        StateImplKt$$ExternalSyntheticLambda18 stateImplKt$$ExternalSyntheticLambda18 = new StateImplKt$$ExternalSyntheticLambda18();
        stateImplKt$$ExternalSyntheticLambda18.f$0 = init;
        stateImplKt$$ExternalSyntheticLambda18.f$1 = init2;
        stateImplKt$$ExternalSyntheticLambda18.f$2 = init3;
        stateImplKt$$ExternalSyntheticLambda18.f$3 = init4;
        stateImplKt$$ExternalSyntheticLambda18.f$4 = init5;
        stateImplKt$$ExternalSyntheticLambda18.f$5 = function6;
        VarHandle.storeStoreFence();
        EventsImpl eventsImplSwitchDeferredImpl = MuxDeferredKt.switchDeferredImpl(fullNameTag, stateImplKt$$ExternalSyntheticLambda16, stateImplKt$$ExternalSyntheticLambda1, factory, stateImplKt$$ExternalSyntheticLambda18);
        String[] strArr2 = {"calm"};
        if (!z) {
            fullNameTag2 = NameTaggingDisabled.INSTANCE;
        } else if (nameData instanceof NameTaggingDisabled) {
            fullNameTag2 = nameData;
        } else if (nameData instanceof FullNameTag) {
            fullNameTag2 = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new TaggingKt$appendNames$$inlined$mapName$1(nameData, strArr2, "-")), ((FullNameTag) nameData).getOperatorName());
        } else {
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
            return null;
        }
        String[] strArr3 = {"newValues"};
        if (!z) {
            fullNameTag3 = NameTaggingDisabled.INSTANCE;
        } else if (fullNameTag2 instanceof NameTaggingDisabled) {
            fullNameTag3 = fullNameTag2;
        } else if (fullNameTag2 instanceof FullNameTag) {
            fullNameTag3 = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new TaggingKt$appendNames$$inlined$mapName$1(fullNameTag2, strArr3, "-")), ((FullNameTag) fullNameTag2).getOperatorName());
        } else {
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
            return null;
        }
        StateImplKt$distinctChanges$newValues$1 stateImplKt$distinctChanges$newValues$1 = new StateImplKt$distinctChanges$newValues$1(derivedZipped5);
        StateImplKt$zipStates$$inlined$distinctChanges$1 stateImplKt$zipStates$$inlined$distinctChanges$1 = new StateImplKt$zipStates$$inlined$distinctChanges$1(i);
        stateImplKt$zipStates$$inlined$distinctChanges$1.$nameData$inlined = fullNameTag3;
        stateImplKt$zipStates$$inlined$distinctChanges$1.$transform$inlined = stateImplKt$distinctChanges$newValues$1;
        stateImplKt$zipStates$$inlined$distinctChanges$1.$mergedChanges$inlined = eventsImplSwitchDeferredImpl;
        VarHandle.storeStoreFence();
        String[] strArr4 = {"newValues", "cached"};
        if (!z) {
            fullNameTag4 = NameTaggingDisabled.INSTANCE;
        } else if (fullNameTag2 instanceof NameTaggingDisabled) {
            fullNameTag4 = fullNameTag2;
        } else if (fullNameTag2 instanceof FullNameTag) {
            fullNameTag4 = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new TaggingKt$appendNames$$inlined$mapName$1(fullNameTag2, strArr4, "-")), ((FullNameTag) fullNameTag2).getOperatorName());
        } else {
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
            return null;
        }
        return new StateImpl(nameData, FilterNodeKt.filterPresentImpl(fullNameTag2, new AnonymousClass1(PullNodesKt.cached(stateImplKt$zipStates$$inlined$distinctChanges$1, fullNameTag4))), derivedZipped5);
    }

    public static final <A, B, C, D, E, F, Z> StateImpl zipStates(NameData nameData, Init init, Init init2, Init init3, Init init4, Init init5, Init init6, Function7 function7) {
        NameData fullNameTag;
        NameData fullNameTag2;
        NameData fullNameTag3;
        NameData fullNameTag4;
        DerivedZipped6 derivedZipped6 = new DerivedZipped6(nameData, init, init2, init3, init4, init5, init6, function7);
        String[] strArr = {"mergedChanges"};
        boolean z = TaggingKt.TaggingEnabled;
        if (!z) {
            fullNameTag = NameTaggingDisabled.INSTANCE;
        } else if (nameData instanceof NameTaggingDisabled) {
            fullNameTag = nameData;
        } else if (nameData instanceof FullNameTag) {
            fullNameTag = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new TaggingKt$appendNames$$inlined$mapName$1(nameData, strArr, "-")), ((FullNameTag) nameData).getOperatorName());
        } else {
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
            return null;
        }
        StateImplKt$$ExternalSyntheticLambda13 stateImplKt$$ExternalSyntheticLambda13 = new StateImplKt$$ExternalSyntheticLambda13();
        stateImplKt$$ExternalSyntheticLambda13.f$0 = init;
        stateImplKt$$ExternalSyntheticLambda13.f$1 = init2;
        stateImplKt$$ExternalSyntheticLambda13.f$2 = init3;
        stateImplKt$$ExternalSyntheticLambda13.f$3 = init4;
        stateImplKt$$ExternalSyntheticLambda13.f$4 = init5;
        stateImplKt$$ExternalSyntheticLambda13.f$5 = init6;
        VarHandle.storeStoreFence();
        StateImplKt$$ExternalSyntheticLambda1 stateImplKt$$ExternalSyntheticLambda1 = new StateImplKt$$ExternalSyntheticLambda1(2);
        ArrayMapK.Factory factory = ArrayMapK.Factory.INSTANCE;
        StateImplKt$$ExternalSyntheticLambda15 stateImplKt$$ExternalSyntheticLambda15 = new StateImplKt$$ExternalSyntheticLambda15();
        stateImplKt$$ExternalSyntheticLambda15.f$0 = init;
        stateImplKt$$ExternalSyntheticLambda15.f$1 = init2;
        stateImplKt$$ExternalSyntheticLambda15.f$2 = init3;
        stateImplKt$$ExternalSyntheticLambda15.f$3 = init4;
        stateImplKt$$ExternalSyntheticLambda15.f$4 = init5;
        stateImplKt$$ExternalSyntheticLambda15.f$5 = init6;
        stateImplKt$$ExternalSyntheticLambda15.f$6 = function7;
        VarHandle.storeStoreFence();
        EventsImpl eventsImplSwitchDeferredImpl = MuxDeferredKt.switchDeferredImpl(fullNameTag, stateImplKt$$ExternalSyntheticLambda13, stateImplKt$$ExternalSyntheticLambda1, factory, stateImplKt$$ExternalSyntheticLambda15);
        String[] strArr2 = {"calm"};
        if (!z) {
            fullNameTag2 = NameTaggingDisabled.INSTANCE;
        } else if (nameData instanceof NameTaggingDisabled) {
            fullNameTag2 = nameData;
        } else if (nameData instanceof FullNameTag) {
            fullNameTag2 = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new TaggingKt$appendNames$$inlined$mapName$1(nameData, strArr2, "-")), ((FullNameTag) nameData).getOperatorName());
        } else {
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
            return null;
        }
        String[] strArr3 = {"newValues"};
        if (!z) {
            fullNameTag3 = NameTaggingDisabled.INSTANCE;
        } else if (fullNameTag2 instanceof NameTaggingDisabled) {
            fullNameTag3 = fullNameTag2;
        } else if (fullNameTag2 instanceof FullNameTag) {
            fullNameTag3 = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new TaggingKt$appendNames$$inlined$mapName$1(fullNameTag2, strArr3, "-")), ((FullNameTag) fullNameTag2).getOperatorName());
        } else {
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
            return null;
        }
        StateImplKt$distinctChanges$newValues$1 stateImplKt$distinctChanges$newValues$1 = new StateImplKt$distinctChanges$newValues$1(derivedZipped6);
        StateImplKt$zipStates$$inlined$distinctChanges$1 stateImplKt$zipStates$$inlined$distinctChanges$1 = new StateImplKt$zipStates$$inlined$distinctChanges$1(4);
        stateImplKt$zipStates$$inlined$distinctChanges$1.$nameData$inlined = fullNameTag3;
        stateImplKt$zipStates$$inlined$distinctChanges$1.$transform$inlined = stateImplKt$distinctChanges$newValues$1;
        stateImplKt$zipStates$$inlined$distinctChanges$1.$mergedChanges$inlined = eventsImplSwitchDeferredImpl;
        VarHandle.storeStoreFence();
        String[] strArr4 = {"newValues", "cached"};
        if (!z) {
            fullNameTag4 = NameTaggingDisabled.INSTANCE;
        } else if (fullNameTag2 instanceof NameTaggingDisabled) {
            fullNameTag4 = fullNameTag2;
        } else if (fullNameTag2 instanceof FullNameTag) {
            fullNameTag4 = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new TaggingKt$appendNames$$inlined$mapName$1(fullNameTag2, strArr4, "-")), ((FullNameTag) fullNameTag2).getOperatorName());
        } else {
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
            return null;
        }
        return new StateImpl(nameData, FilterNodeKt.filterPresentImpl(fullNameTag2, new AnonymousClass1(PullNodesKt.cached(stateImplKt$zipStates$$inlined$distinctChanges$1, fullNameTag4))), derivedZipped6);
    }

    public static final <A, B, Z> StateImpl zipStates(NameData nameData, Init init, Init init2, Function3 function3) {
        NameData fullNameTag;
        NameData fullNameTag2;
        NameData fullNameTag3;
        NameData fullNameTag4;
        DerivedZipped2 derivedZipped2 = new DerivedZipped2(nameData, init, init2, function3);
        String[] strArr = {"mergedChanges"};
        boolean z = TaggingKt.TaggingEnabled;
        if (!z) {
            fullNameTag = NameTaggingDisabled.INSTANCE;
        } else if (nameData instanceof NameTaggingDisabled) {
            fullNameTag = nameData;
        } else if (nameData instanceof FullNameTag) {
            fullNameTag = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new TaggingKt$appendNames$$inlined$mapName$1(nameData, strArr, "-")), ((FullNameTag) nameData).getOperatorName());
        } else {
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
            return null;
        }
        StateImplKt$$ExternalSyntheticLambda23 stateImplKt$$ExternalSyntheticLambda23 = new StateImplKt$$ExternalSyntheticLambda23();
        stateImplKt$$ExternalSyntheticLambda23.f$0 = init;
        stateImplKt$$ExternalSyntheticLambda23.f$1 = init2;
        VarHandle.storeStoreFence();
        StateImplKt$$ExternalSyntheticLambda1 stateImplKt$$ExternalSyntheticLambda1 = new StateImplKt$$ExternalSyntheticLambda1(5);
        ArrayMapK.Factory factory = ArrayMapK.Factory.INSTANCE;
        int i = 0;
        StateImplKt$$ExternalSyntheticLambda25 stateImplKt$$ExternalSyntheticLambda25 = new StateImplKt$$ExternalSyntheticLambda25(i);
        stateImplKt$$ExternalSyntheticLambda25.f$0 = init;
        stateImplKt$$ExternalSyntheticLambda25.f$1 = init2;
        stateImplKt$$ExternalSyntheticLambda25.f$2 = function3;
        VarHandle.storeStoreFence();
        EventsImpl eventsImplSwitchDeferredImpl = MuxDeferredKt.switchDeferredImpl(fullNameTag, stateImplKt$$ExternalSyntheticLambda23, stateImplKt$$ExternalSyntheticLambda1, factory, stateImplKt$$ExternalSyntheticLambda25);
        String[] strArr2 = {"calm"};
        if (!z) {
            fullNameTag2 = NameTaggingDisabled.INSTANCE;
        } else if (nameData instanceof NameTaggingDisabled) {
            fullNameTag2 = nameData;
        } else if (nameData instanceof FullNameTag) {
            fullNameTag2 = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new TaggingKt$appendNames$$inlined$mapName$1(nameData, strArr2, "-")), ((FullNameTag) nameData).getOperatorName());
        } else {
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
            return null;
        }
        String[] strArr3 = {"newValues"};
        if (!z) {
            fullNameTag3 = NameTaggingDisabled.INSTANCE;
        } else if (fullNameTag2 instanceof NameTaggingDisabled) {
            fullNameTag3 = fullNameTag2;
        } else if (fullNameTag2 instanceof FullNameTag) {
            fullNameTag3 = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new TaggingKt$appendNames$$inlined$mapName$1(fullNameTag2, strArr3, "-")), ((FullNameTag) fullNameTag2).getOperatorName());
        } else {
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
            return null;
        }
        StateImplKt$distinctChanges$newValues$1 stateImplKt$distinctChanges$newValues$1 = new StateImplKt$distinctChanges$newValues$1(derivedZipped2);
        StateImplKt$zipStates$$inlined$distinctChanges$1 stateImplKt$zipStates$$inlined$distinctChanges$1 = new StateImplKt$zipStates$$inlined$distinctChanges$1(i);
        stateImplKt$zipStates$$inlined$distinctChanges$1.$nameData$inlined = fullNameTag3;
        stateImplKt$zipStates$$inlined$distinctChanges$1.$transform$inlined = stateImplKt$distinctChanges$newValues$1;
        stateImplKt$zipStates$$inlined$distinctChanges$1.$mergedChanges$inlined = eventsImplSwitchDeferredImpl;
        VarHandle.storeStoreFence();
        String[] strArr4 = {"newValues", "cached"};
        if (!z) {
            fullNameTag4 = NameTaggingDisabled.INSTANCE;
        } else if (fullNameTag2 instanceof NameTaggingDisabled) {
            fullNameTag4 = fullNameTag2;
        } else if (fullNameTag2 instanceof FullNameTag) {
            fullNameTag4 = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new TaggingKt$appendNames$$inlined$mapName$1(fullNameTag2, strArr4, "-")), ((FullNameTag) fullNameTag2).getOperatorName());
        } else {
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
            return null;
        }
        return new StateImpl(nameData, FilterNodeKt.filterPresentImpl(fullNameTag2, new AnonymousClass1(PullNodesKt.cached(stateImplKt$zipStates$$inlined$distinctChanges$1, fullNameTag4))), derivedZipped2);
    }
}
