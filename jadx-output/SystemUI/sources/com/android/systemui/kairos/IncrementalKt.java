package com.android.systemui.kairos;

import com.android.systemui.kairos.internal.IncrementalImplKt;
import com.android.systemui.kairos.internal.Init;
import com.android.systemui.kairos.internal.InitKt$constInit$1;
import com.android.systemui.kairos.util.FullNameTag;
import com.android.systemui.kairos.util.MapPatchKt;
import com.android.systemui.kairos.util.NameData;
import com.android.systemui.kairos.util.NameTag;
import com.android.systemui.kairos.util.NameTaggingDisabled;
import com.android.systemui.kairos.util.TaggingKt;
import com.android.systemui.kairos.util.TaggingKt$appendNames$$inlined$mapName$1;
import com.android.systemui.kairos.util.WithPrev;
import java.lang.invoke.VarHandle;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class IncrementalKt {
    public static final <K, V> Incremental asIncremental(State state, NameData nameData) {
        NameData fullNameTag;
        NameData fullNameTag2;
        if (state instanceof Incremental) {
            return (Incremental) state;
        }
        String[] strArr = {"hashState"};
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
        final int i = 0;
        State map = StateKt.map(state, fullNameTag, new Function2() { // from class: com.android.systemui.kairos.IncrementalKt$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                switch (i) {
                    case 0:
                        Map map2 = (Map) obj2;
                        return map2 instanceof HashMap ? (HashMap) map2 : new HashMap(map2);
                    default:
                        WithPrev withPrev = (WithPrev) obj2;
                        Map mapMapPatchFromFullDiff = MapPatchKt.mapPatchFromFullDiff((Map) withPrev.previousValue, (Map) withPrev.newValue);
                        if (mapMapPatchFromFullDiff.isEmpty()) {
                            return null;
                        }
                        return mapMapPatchFromFullDiff;
                }
            }
        });
        Events transitions = StateKt.getTransitions(state);
        String[] strArr2 = {"patches"};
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
        final int i2 = 1;
        Events eventsMapNotNull = EventsKt.mapNotNull(transitions, fullNameTag2, new Function2() { // from class: com.android.systemui.kairos.IncrementalKt$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                switch (i2) {
                    case 0:
                        Map map2 = (Map) obj2;
                        return map2 instanceof HashMap ? (HashMap) map2 : new HashMap(map2);
                    default:
                        WithPrev withPrev = (WithPrev) obj2;
                        Map mapMapPatchFromFullDiff = MapPatchKt.mapPatchFromFullDiff((Map) withPrev.previousValue, (Map) withPrev.newValue);
                        if (mapMapPatchFromFullDiff.isEmpty()) {
                            return null;
                        }
                        return mapMapPatchFromFullDiff;
                }
            }
        });
        IncrementalKt$$ExternalSyntheticLambda1 incrementalKt$$ExternalSyntheticLambda1 = new IncrementalKt$$ExternalSyntheticLambda1(i2);
        incrementalKt$$ExternalSyntheticLambda1.f$1 = map;
        incrementalKt$$ExternalSyntheticLambda1.f$0 = nameData;
        incrementalKt$$ExternalSyntheticLambda1.f$2 = eventsMapNotNull;
        VarHandle.storeStoreFence();
        return new IncrementalInit(new Init(nameData, incrementalKt$$ExternalSyntheticLambda1));
    }

    public static final <K, V> Incremental defer(Lazy lazy) {
        NameTaggingDisabled nameTaggingDisabled = NameTaggingDisabled.INSTANCE;
        IncrementalKt$defer$$inlined$deferInline$1 incrementalKt$defer$$inlined$deferInline$1 = new IncrementalKt$defer$$inlined$deferInline$1(0);
        incrementalKt$defer$$inlined$deferInline$1.$this_defer$inlined = lazy;
        VarHandle.storeStoreFence();
        return new IncrementalInit(new Init(nameTaggingDisabled, incrementalKt$defer$$inlined$deferInline$1));
    }

    public static final <K, V> Incremental deferredIncremental(Function1 function1) {
        NameTaggingDisabled nameTaggingDisabled = NameTaggingDisabled.INSTANCE;
        IncrementalKt$defer$$inlined$deferInline$1 incrementalKt$defer$$inlined$deferInline$1 = new IncrementalKt$defer$$inlined$deferInline$1(2);
        incrementalKt$defer$$inlined$deferInline$1.$this_defer$inlined = function1;
        VarHandle.storeStoreFence();
        return new IncrementalInit(new Init(nameTaggingDisabled, incrementalKt$defer$$inlined$deferInline$1));
    }

    public static final <K, V> Events getUpdates(Incremental incremental) {
        return updates(incremental, TaggingKt.toNameData(TaggingKt.nameTag("Incremental.updates"), "Incremental.updates"));
    }

    public static final <K, V> Incremental incrementalOf(Map<K, ? extends V> map) {
        IncrementalKt$$ExternalSyntheticLambda2 incrementalKt$$ExternalSyntheticLambda2 = new IncrementalKt$$ExternalSyntheticLambda2();
        incrementalKt$$ExternalSyntheticLambda2.f$0 = map;
        VarHandle.storeStoreFence();
        NameData nameData = TaggingKt.toNameData(TaggingKt.nameTag(incrementalKt$$ExternalSyntheticLambda2), "incrementalOf");
        return new IncrementalInit(new Init(nameData, new InitKt$constInit$1(IncrementalImplKt.constIncremental(nameData, map))));
    }

    public static final <K, V, U> Incremental mapValues(Incremental incremental, NameData nameData, Function2 function2) {
        IncrementalKt$$ExternalSyntheticLambda1 incrementalKt$$ExternalSyntheticLambda1 = new IncrementalKt$$ExternalSyntheticLambda1(0);
        incrementalKt$$ExternalSyntheticLambda1.f$0 = nameData;
        incrementalKt$$ExternalSyntheticLambda1.f$1 = incremental;
        incrementalKt$$ExternalSyntheticLambda1.f$2 = function2;
        VarHandle.storeStoreFence();
        return new IncrementalInit(new Init(nameData, incrementalKt$$ExternalSyntheticLambda1));
    }

    public static final <K, V> EventsInit updates(Incremental incremental, NameData nameData) {
        IncrementalKt$$ExternalSyntheticLambda0 incrementalKt$$ExternalSyntheticLambda0 = new IncrementalKt$$ExternalSyntheticLambda0(0);
        incrementalKt$$ExternalSyntheticLambda0.f$0 = incremental;
        VarHandle.storeStoreFence();
        return new EventsInit(new Init(nameData, incrementalKt$$ExternalSyntheticLambda0));
    }

    public static final <K, V> Incremental defer(DeferredValue deferredValue) {
        NameTaggingDisabled nameTaggingDisabled = NameTaggingDisabled.INSTANCE;
        IncrementalKt$defer$$inlined$deferInline$1 incrementalKt$defer$$inlined$deferInline$1 = new IncrementalKt$defer$$inlined$deferInline$1(1);
        incrementalKt$defer$$inlined$deferInline$1.$this_defer$inlined = deferredValue;
        VarHandle.storeStoreFence();
        return new IncrementalInit(new Init(nameTaggingDisabled, incrementalKt$defer$$inlined$deferInline$1));
    }

    public static final <K, V, U> Incremental mapValues(Incremental incremental, Function2 function2) {
        return mapValues(incremental, TaggingKt.toNameData(TaggingKt.nameTag("Incremental.mapValues"), "Incremental.mapValues"), function2);
    }

    public static final <K, V> Incremental asIncremental(State state, NameTag nameTag) {
        NameData nameData;
        if (nameTag == null || (nameData = TaggingKt.toNameData(nameTag, "State.asIncremental")) == null) {
            nameData = NameTaggingDisabled.INSTANCE;
        }
        return asIncremental(state, nameData);
    }
}
