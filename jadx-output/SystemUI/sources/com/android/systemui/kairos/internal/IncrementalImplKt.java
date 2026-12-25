package com.android.systemui.kairos.internal;

import com.android.systemui.kairos.util.FullNameTag;
import com.android.systemui.kairos.util.NameData;
import com.android.systemui.kairos.util.NameTaggingDisabled;
import com.android.systemui.kairos.util.TaggingKt;
import com.android.systemui.kairos.util.TaggingKt$appendNames$$inlined$mapName$1;
import java.lang.invoke.VarHandle;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class IncrementalImplKt {
    public static final <K, V> IncrementalImpl activatedIncremental(NameData nameData, EvalScope evalScope, Function1 function1, Lazy lazy) {
        NameData fullNameTag;
        NameData fullNameTag2;
        NameData fullNameTag3;
        NameData fullNameTag4;
        NameData fullNameTag5;
        NameData fullNameTag6;
        StateSource stateSource = new StateSource(lazy, nameData);
        String[] strArr = {"maybeChanges"};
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
        PullNodesKt$cached$$inlined$EventsImplCheap$1 pullNodesKt$cached$$inlined$EventsImplCheap$1 = new PullNodesKt$cached$$inlined$EventsImplCheap$1(function1, fullNameTag, new IncrementalImplKt$calmUpdates$maybeChanges$1(stateSource));
        String[] strArr2 = {"maybeChanges", "cached"};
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
        EventsImpl eventsImplCached = PullNodesKt.cached(pullNodesKt$cached$$inlined$EventsImplCheap$1, fullNameTag2);
        String[] strArr3 = {"calm"};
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
        EventsImpl eventsImplFilterPresentImpl = FilterNodeKt.filterPresentImpl(fullNameTag3, new IncrementalImplKt$calmUpdates$calm$1(eventsImplCached));
        String[] strArr4 = {"incChanges"};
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
        IncrementalImplKt$calmUpdates$$inlined$mapImpl$1 incrementalImplKt$calmUpdates$$inlined$mapImpl$1 = new IncrementalImplKt$calmUpdates$$inlined$mapImpl$1(fullNameTag4, eventsImplFilterPresentImpl, 0);
        String[] strArr5 = {"incPatches"};
        if (!z) {
            fullNameTag5 = NameTaggingDisabled.INSTANCE;
        } else if (nameData instanceof NameTaggingDisabled) {
            fullNameTag5 = nameData;
        } else {
            if (!(nameData instanceof FullNameTag)) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            fullNameTag5 = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new TaggingKt$appendNames$$inlined$mapName$1(nameData, strArr5, "-")), ((FullNameTag) nameData).getOperatorName());
        }
        Pair pair = TuplesKt.to(new IncrementalImplKt$calmUpdates$$inlined$mapImpl$1(fullNameTag5, eventsImplFilterPresentImpl, 1), incrementalImplKt$calmUpdates$$inlined$mapImpl$1);
        EventsImpl eventsImpl = (EventsImpl) pair.component1();
        EventsImpl eventsImpl2 = (EventsImpl) pair.component2();
        String[] strArr6 = {"activateIncremental"};
        if (!z) {
            fullNameTag6 = NameTaggingDisabled.INSTANCE;
        } else if (nameData instanceof NameTaggingDisabled) {
            fullNameTag6 = nameData;
        } else {
            if (!(nameData instanceof FullNameTag)) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            fullNameTag6 = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new TaggingKt$appendNames$$inlined$mapName$1(nameData, strArr6, "-")), ((FullNameTag) nameData).getOperatorName());
        }
        Output output = new Output(fullNameTag6, new IncrementalImplKt$activatedIncremental$$inlined$OneShot$1(eventsImpl2, stateSource));
        output.setResult(Unit.INSTANCE);
        evalScope.scheduleOutput(output);
        return new IncrementalImpl(nameData, eventsImpl2, eventsImpl, stateSource);
    }

    public static final <K, V> Pair<EventsImpl, EventsImpl> calmUpdates(Function1 function1, NameData nameData, CachedStateStore cachedStateStore) {
        NameData fullNameTag;
        NameData fullNameTag2;
        NameData fullNameTag3;
        NameData fullNameTag4;
        String[] strArr = {"maybeChanges"};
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
        PullNodesKt$cached$$inlined$EventsImplCheap$1 pullNodesKt$cached$$inlined$EventsImplCheap$1 = new PullNodesKt$cached$$inlined$EventsImplCheap$1(function1, fullNameTag, new IncrementalImplKt$calmUpdates$maybeChanges$1(cachedStateStore));
        String[] strArr2 = {"maybeChanges", "cached"};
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
        EventsImpl eventsImplCached = PullNodesKt.cached(pullNodesKt$cached$$inlined$EventsImplCheap$1, fullNameTag2);
        String[] strArr3 = {"calm"};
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
        EventsImpl eventsImplFilterPresentImpl = FilterNodeKt.filterPresentImpl(fullNameTag3, new IncrementalImplKt$calmUpdates$calm$1(eventsImplCached));
        String[] strArr4 = {"incChanges"};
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
        IncrementalImplKt$calmUpdates$$inlined$mapImpl$1 incrementalImplKt$calmUpdates$$inlined$mapImpl$1 = new IncrementalImplKt$calmUpdates$$inlined$mapImpl$1(fullNameTag4, eventsImplFilterPresentImpl, 0);
        String[] strArr5 = {"incPatches"};
        if (!z) {
            nameData = NameTaggingDisabled.INSTANCE;
        } else if (!(nameData instanceof NameTaggingDisabled)) {
            if (!(nameData instanceof FullNameTag)) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            nameData = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new TaggingKt$appendNames$$inlined$mapName$1(nameData, strArr5, "-")), ((FullNameTag) nameData).getOperatorName());
        }
        return TuplesKt.to(new IncrementalImplKt$calmUpdates$$inlined$mapImpl$1(nameData, eventsImplFilterPresentImpl, 1), incrementalImplKt$calmUpdates$$inlined$mapImpl$1);
    }

    public static final <K, V> IncrementalImpl constIncremental(NameData nameData, Map<K, ? extends V> map) {
        return new IncrementalImpl(nameData, PullNodesKt.getNeverImpl(), PullNodesKt.getNeverImpl(), new StateSource(map, nameData));
    }

    public static final <K, A, B> IncrementalImpl mapValuesImpl(Function1 function1, NameData nameData, Function2 function2) {
        NameData fullNameTag;
        NameData fullNameTag2;
        NameData fullNameTag3;
        NameData fullNameTag4;
        NameData fullNameTag5;
        NameData fullNameTag6;
        NameData fullNameTag7;
        IncrementalImplKt$$ExternalSyntheticLambda0 incrementalImplKt$$ExternalSyntheticLambda0 = new IncrementalImplKt$$ExternalSyntheticLambda0();
        incrementalImplKt$$ExternalSyntheticLambda0.f$0 = function2;
        VarHandle.storeStoreFence();
        DerivedMap derivedMap = new DerivedMap(nameData, function1, incrementalImplKt$$ExternalSyntheticLambda0);
        String[] strArr = {"mappedPatches"};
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
        IncrementalImplKt$$ExternalSyntheticLambda1 incrementalImplKt$$ExternalSyntheticLambda1 = new IncrementalImplKt$$ExternalSyntheticLambda1();
        incrementalImplKt$$ExternalSyntheticLambda1.f$0 = function2;
        VarHandle.storeStoreFence();
        IncrementalImplKt$mapValuesImpl$$inlined$mapImpl$1 incrementalImplKt$mapValuesImpl$$inlined$mapImpl$1 = new IncrementalImplKt$mapValuesImpl$$inlined$mapImpl$1(0);
        incrementalImplKt$mapValuesImpl$$inlined$mapImpl$1.$nameData$inlined = fullNameTag;
        incrementalImplKt$mapValuesImpl$$inlined$mapImpl$1.$transform$inlined = incrementalImplKt$$ExternalSyntheticLambda1;
        incrementalImplKt$mapValuesImpl$$inlined$mapImpl$1.$incrementalImpl$inlined = function1;
        VarHandle.storeStoreFence();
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
        EventsImpl eventsImplCached = PullNodesKt.cached(incrementalImplKt$mapValuesImpl$$inlined$mapImpl$1, fullNameTag2);
        String[] strArr3 = {"maybeChanges"};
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
        IncrementalImplKt$calmUpdates$maybeChanges$1 incrementalImplKt$calmUpdates$maybeChanges$1 = new IncrementalImplKt$calmUpdates$maybeChanges$1(derivedMap);
        IncrementalImplKt$mapValuesImpl$$inlined$mapImpl$1 incrementalImplKt$mapValuesImpl$$inlined$mapImpl$12 = new IncrementalImplKt$mapValuesImpl$$inlined$mapImpl$1(1);
        incrementalImplKt$mapValuesImpl$$inlined$mapImpl$12.$nameData$inlined = fullNameTag3;
        incrementalImplKt$mapValuesImpl$$inlined$mapImpl$12.$transform$inlined = incrementalImplKt$calmUpdates$maybeChanges$1;
        incrementalImplKt$mapValuesImpl$$inlined$mapImpl$12.$incrementalImpl$inlined = eventsImplCached;
        VarHandle.storeStoreFence();
        String[] strArr4 = {"maybeChanges", "cached"};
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
        EventsImpl eventsImplCached2 = PullNodesKt.cached(incrementalImplKt$mapValuesImpl$$inlined$mapImpl$12, fullNameTag4);
        String[] strArr5 = {"calm"};
        if (!z) {
            fullNameTag5 = NameTaggingDisabled.INSTANCE;
        } else if (nameData instanceof NameTaggingDisabled) {
            fullNameTag5 = nameData;
        } else {
            if (!(nameData instanceof FullNameTag)) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            fullNameTag5 = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new TaggingKt$appendNames$$inlined$mapName$1(nameData, strArr5, "-")), ((FullNameTag) nameData).getOperatorName());
        }
        EventsImpl eventsImplFilterPresentImpl = FilterNodeKt.filterPresentImpl(fullNameTag5, new IncrementalImplKt$calmUpdates$calm$1(eventsImplCached2));
        String[] strArr6 = {"incChanges"};
        if (!z) {
            fullNameTag6 = NameTaggingDisabled.INSTANCE;
        } else if (nameData instanceof NameTaggingDisabled) {
            fullNameTag6 = nameData;
        } else {
            if (!(nameData instanceof FullNameTag)) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            fullNameTag6 = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new TaggingKt$appendNames$$inlined$mapName$1(nameData, strArr6, "-")), ((FullNameTag) nameData).getOperatorName());
        }
        IncrementalImplKt$calmUpdates$$inlined$mapImpl$1 incrementalImplKt$calmUpdates$$inlined$mapImpl$1 = new IncrementalImplKt$calmUpdates$$inlined$mapImpl$1(fullNameTag6, eventsImplFilterPresentImpl, 0);
        String[] strArr7 = {"incPatches"};
        if (!z) {
            fullNameTag7 = NameTaggingDisabled.INSTANCE;
        } else if (nameData instanceof NameTaggingDisabled) {
            fullNameTag7 = nameData;
        } else {
            if (!(nameData instanceof FullNameTag)) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            fullNameTag7 = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new TaggingKt$appendNames$$inlined$mapName$1(nameData, strArr7, "-")), ((FullNameTag) nameData).getOperatorName());
        }
        Pair pair = TuplesKt.to(new IncrementalImplKt$calmUpdates$$inlined$mapImpl$1(fullNameTag7, eventsImplFilterPresentImpl, 1), incrementalImplKt$calmUpdates$$inlined$mapImpl$1);
        return new IncrementalImpl(nameData, (EventsImpl) pair.component2(), (EventsImpl) pair.component1(), derivedMap);
    }
}
