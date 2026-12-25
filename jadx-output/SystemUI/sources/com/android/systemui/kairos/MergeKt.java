package com.android.systemui.kairos;

import com.android.systemui.kairos.internal.EventsImpl;
import com.android.systemui.kairos.internal.Init;
import com.android.systemui.kairos.internal.InitKt$constInit$1;
import com.android.systemui.kairos.internal.MuxDeferredKt;
import com.android.systemui.kairos.internal.MuxPromptKt;
import com.android.systemui.kairos.internal.PullNodesKt;
import com.android.systemui.kairos.internal.store.ArrayMapK;
import com.android.systemui.kairos.internal.store.HashMapK;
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
import kotlin.collections.MapsKt___MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt___SequencesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class MergeKt {
    public static final <A> Events merge(Iterable<? extends Events> iterable, NameData nameData) {
        NameData fullNameTag;
        MergeKt$merge$$inlined$mergeNodes$1 mergeKt$merge$$inlined$mergeNodes$1 = new MergeKt$merge$$inlined$mergeNodes$1(0);
        mergeKt$merge$$inlined$mergeNodes$1.$this_merge$inlined = iterable;
        VarHandle.storeStoreFence();
        EventsImpl eventsImplSwitchDeferredImpl = MuxDeferredKt.switchDeferredImpl(nameData, mergeKt$merge$$inlined$mergeNodes$1, MuxDeferredKt.AnonymousClass2.INSTANCE$2, ArrayMapK.Factory.INSTANCE, MuxDeferredKt.AnonymousClass9.INSTANCE);
        String[] strArr = {"cached"};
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
        return new EventsInit(new Init(nameData, new InitKt$constInit$1(PullNodesKt.cached(eventsImplSwitchDeferredImpl, fullNameTag))));
    }

    public static final <K, V> Events mergeEventsIncrementally(Incremental incremental, NameData nameData) {
        NameData fullNameTag;
        String[] strArr = {"patches"};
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
        MergeKt$mergeEventsIncrementally$$inlined$mapImpl$1 mergeKt$mergeEventsIncrementally$$inlined$mapImpl$1 = new MergeKt$mergeEventsIncrementally$$inlined$mapImpl$1(0);
        mergeKt$mergeEventsIncrementally$$inlined$mapImpl$1.$nameData$inlined = fullNameTag;
        mergeKt$mergeEventsIncrementally$$inlined$mapImpl$1.$this_mergeEventsIncrementally$inlined = incremental;
        VarHandle.storeStoreFence();
        int i = 1;
        MergeKt$$ExternalSyntheticLambda1 mergeKt$$ExternalSyntheticLambda1 = new MergeKt$$ExternalSyntheticLambda1(i);
        mergeKt$$ExternalSyntheticLambda1.f$0 = incremental;
        VarHandle.storeStoreFence();
        MergeKt$$ExternalSyntheticLambda2 mergeKt$$ExternalSyntheticLambda2 = new MergeKt$$ExternalSyntheticLambda2(i);
        mergeKt$$ExternalSyntheticLambda2.f$0 = mergeKt$mergeEventsIncrementally$$inlined$mapImpl$1;
        VarHandle.storeStoreFence();
        return new EventsInit(new Init(nameData, new InitKt$constInit$1(MuxDeferredKt.switchDeferredImpl(nameData, mergeKt$$ExternalSyntheticLambda1, mergeKt$$ExternalSyntheticLambda2, new HashMapK.Factory(), new MergeKt$$ExternalSyntheticLambda3(i)))));
    }

    public static final <K, V> Events mergeEventsIncrementallyPromptly(Incremental incremental, NameData nameData) {
        NameData fullNameTag;
        String[] strArr = {"patches"};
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
        MergeKt$mergeEventsIncrementally$$inlined$mapImpl$1 mergeKt$mergeEventsIncrementally$$inlined$mapImpl$1 = new MergeKt$mergeEventsIncrementally$$inlined$mapImpl$1(1);
        mergeKt$mergeEventsIncrementally$$inlined$mapImpl$1.$nameData$inlined = fullNameTag;
        mergeKt$mergeEventsIncrementally$$inlined$mapImpl$1.$this_mergeEventsIncrementally$inlined = incremental;
        VarHandle.storeStoreFence();
        int i = 0;
        MergeKt$$ExternalSyntheticLambda1 mergeKt$$ExternalSyntheticLambda1 = new MergeKt$$ExternalSyntheticLambda1(i);
        mergeKt$$ExternalSyntheticLambda1.f$0 = incremental;
        VarHandle.storeStoreFence();
        MergeKt$$ExternalSyntheticLambda2 mergeKt$$ExternalSyntheticLambda2 = new MergeKt$$ExternalSyntheticLambda2(i);
        mergeKt$$ExternalSyntheticLambda2.f$0 = mergeKt$mergeEventsIncrementally$$inlined$mapImpl$1;
        VarHandle.storeStoreFence();
        return new EventsInit(new Init(nameData, new InitKt$constInit$1(MuxPromptKt.switchPromptImpl(nameData, mergeKt$$ExternalSyntheticLambda1, mergeKt$$ExternalSyntheticLambda2, new HashMapK.Factory(), new MergeKt$$ExternalSyntheticLambda3(i)))));
    }

    public static final <A, B> Events mergeFold(NameData nameData, Iterable<? extends Events> iterable, B b, Function3 function3) {
        NameData fullNameTag;
        MergeKt$merge$$inlined$mergeNodes$1 mergeKt$merge$$inlined$mergeNodes$1 = new MergeKt$merge$$inlined$mergeNodes$1(1);
        mergeKt$merge$$inlined$mergeNodes$1.$this_merge$inlined = iterable;
        VarHandle.storeStoreFence();
        MuxDeferredKt.AnonymousClass2 anonymousClass2 = MuxDeferredKt.AnonymousClass2.INSTANCE$1;
        ArrayMapK.Factory factory = ArrayMapK.Factory.INSTANCE;
        MergeKt$mergeFold$$inlined$mergeFoldNodes$2 mergeKt$mergeFold$$inlined$mergeFoldNodes$2 = new MergeKt$mergeFold$$inlined$mergeFoldNodes$2();
        mergeKt$mergeFold$$inlined$mergeFoldNodes$2.$initialValue = b;
        mergeKt$mergeFold$$inlined$mergeFoldNodes$2.$fold$inlined = function3;
        VarHandle.storeStoreFence();
        EventsImpl eventsImplSwitchDeferredImpl = MuxDeferredKt.switchDeferredImpl(nameData, mergeKt$merge$$inlined$mergeNodes$1, anonymousClass2, factory, mergeKt$mergeFold$$inlined$mergeFoldNodes$2);
        String[] strArr = {"cached"};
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
        return new EventsInit(new Init(nameData, new InitKt$constInit$1(PullNodesKt.cached(eventsImplSwitchDeferredImpl, fullNameTag))));
    }

    public static final <A> Events mergeLeft(Iterable<? extends Events> iterable, NameData nameData) {
        NameData fullNameTag;
        MergeKt$merge$$inlined$mergeNodes$1 mergeKt$merge$$inlined$mergeNodes$1 = new MergeKt$merge$$inlined$mergeNodes$1(2);
        mergeKt$merge$$inlined$mergeNodes$1.$this_merge$inlined = iterable;
        VarHandle.storeStoreFence();
        EventsImpl eventsImplSwitchDeferredImpl = MuxDeferredKt.switchDeferredImpl(nameData, mergeKt$merge$$inlined$mergeNodes$1, MuxDeferredKt.AnonymousClass2.INSTANCE$3, ArrayMapK.Factory.INSTANCE, MuxDeferredKt.AnonymousClass9.INSTANCE$1);
        String[] strArr = {"cached"};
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
        return new EventsInit(new Init(nameData, new InitKt$constInit$1(PullNodesKt.cached(eventsImplSwitchDeferredImpl, fullNameTag))));
    }

    public static final <S, T extends S> Events mergeReduce(NameData nameData, Iterable<? extends Events> iterable, Function3 function3) {
        NameData fullNameTag;
        MergeKt$merge$$inlined$mergeNodes$1 mergeKt$merge$$inlined$mergeNodes$1 = new MergeKt$merge$$inlined$mergeNodes$1(3);
        mergeKt$merge$$inlined$mergeNodes$1.$this_merge$inlined = iterable;
        VarHandle.storeStoreFence();
        MuxDeferredKt.AnonymousClass2 anonymousClass2 = MuxDeferredKt.AnonymousClass2.INSTANCE$4;
        ArrayMapK.Factory factory = ArrayMapK.Factory.INSTANCE;
        MergeKt$mergeWith$$inlined$mergeNodes$2 mergeKt$mergeWith$$inlined$mergeNodes$2 = new MergeKt$mergeWith$$inlined$mergeNodes$2(1);
        mergeKt$mergeWith$$inlined$mergeNodes$2.$transformCoincidence$inlined = function3;
        VarHandle.storeStoreFence();
        EventsImpl eventsImplSwitchDeferredImpl = MuxDeferredKt.switchDeferredImpl(nameData, mergeKt$merge$$inlined$mergeNodes$1, anonymousClass2, factory, mergeKt$mergeWith$$inlined$mergeNodes$2);
        String[] strArr = {"cached"};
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
        return new EventsInit(new Init(nameData, new InitKt$constInit$1(PullNodesKt.cached(eventsImplSwitchDeferredImpl, fullNameTag))));
    }

    public static final <A> Events mergeWith(Events events, NameData nameData, Events events2, Function3 function3) {
        NameData fullNameTag;
        MergeKt$mergeWith$$inlined$mergeNodes$1 mergeKt$mergeWith$$inlined$mergeNodes$1 = new MergeKt$mergeWith$$inlined$mergeNodes$1();
        mergeKt$mergeWith$$inlined$mergeNodes$1.$this_mergeWith$inlined = events;
        mergeKt$mergeWith$$inlined$mergeNodes$1.$other$inlined = events2;
        VarHandle.storeStoreFence();
        MuxDeferredKt.AnonymousClass2 anonymousClass2 = MuxDeferredKt.AnonymousClass2.INSTANCE;
        ArrayMapK.Factory factory = ArrayMapK.Factory.INSTANCE;
        MergeKt$mergeWith$$inlined$mergeNodes$2 mergeKt$mergeWith$$inlined$mergeNodes$2 = new MergeKt$mergeWith$$inlined$mergeNodes$2(0);
        mergeKt$mergeWith$$inlined$mergeNodes$2.$transformCoincidence$inlined = function3;
        VarHandle.storeStoreFence();
        EventsImpl eventsImplSwitchDeferredImpl = MuxDeferredKt.switchDeferredImpl(nameData, mergeKt$mergeWith$$inlined$mergeNodes$1, anonymousClass2, factory, mergeKt$mergeWith$$inlined$mergeNodes$2);
        String[] strArr = {"cached"};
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
        return new EventsInit(new Init(nameData, new InitKt$constInit$1(PullNodesKt.cached(eventsImplSwitchDeferredImpl, fullNameTag))));
    }

    public static final <A> Events merge(NameData nameData, Events... eventsArr) {
        return merge((Iterable<? extends Events>) ArraysKt___ArraysKt.asIterable(eventsArr), nameData);
    }

    public static final <A> Events mergeLeft(NameData nameData, Events... eventsArr) {
        return mergeLeft((Iterable<? extends Events>) ArraysKt___ArraysKt.asIterable(eventsArr), nameData);
    }

    public static final <A> Events merge(Iterable<? extends Events> iterable) {
        return merge(iterable, TaggingKt.toNameData(TaggingKt.nameTag("Iterable<Events>.merge"), "Iterable<Events>.merge"));
    }

    public static final <A> Events mergeLeft(Iterable<? extends Events> iterable) {
        return mergeLeft(iterable, TaggingKt.toNameData(TaggingKt.nameTag("Iterable<Events>.mergeLeft"), "Iterable<Events>.mergeLeft"));
    }

    public static final <A> Events merge(Events... eventsArr) {
        return merge(TaggingKt.toNameData(TaggingKt.nameTag("mergeList"), "mergeList"), (Events[]) Arrays.copyOf(eventsArr, eventsArr.length));
    }

    public static final <A> Events mergeLeft(Events... eventsArr) {
        return mergeLeft(TaggingKt.toNameData(TaggingKt.nameTag("mergeLeftVarArg"), "mergeLeftVarArg"), (Events[]) Arrays.copyOf(eventsArr, eventsArr.length));
    }

    public static final <A> Events merge(Sequence sequence) {
        return merge(sequence, TaggingKt.toNameData(TaggingKt.nameTag("Sequence<Events>.mergeList"), "Sequence<Events>.mergeList"));
    }

    public static final <A> Events merge(Sequence sequence, NameData nameData) {
        return merge((Iterable<? extends Events>) SequencesKt___SequencesKt.asIterable(sequence), nameData);
    }

    public static final <K, A> Events merge(Map<K, ? extends Events> map) {
        return merge(map, TaggingKt.toNameData(TaggingKt.nameTag("Map<K, Events>.merge"), "Map<K, Events>.merge"));
    }

    public static final <K, A> Events merge(Map<K, ? extends Events> map, NameData nameData) {
        Sequence sequenceAsSequence = MapsKt___MapsKt.asSequence(map);
        int i = 2;
        MergeKt$$ExternalSyntheticLambda2 mergeKt$$ExternalSyntheticLambda2 = new MergeKt$$ExternalSyntheticLambda2(i);
        mergeKt$$ExternalSyntheticLambda2.f$0 = nameData;
        VarHandle.storeStoreFence();
        Events eventsMerge = merge(SequencesKt___SequencesKt.toList(SequencesKt___SequencesKt.map(sequenceAsSequence, mergeKt$$ExternalSyntheticLambda2)), nameData);
        String[] strArr = {"toMap"};
        if (!TaggingKt.TaggingEnabled) {
            nameData = NameTaggingDisabled.INSTANCE;
        } else if (!(nameData instanceof NameTaggingDisabled)) {
            if (nameData instanceof FullNameTag) {
                nameData = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new TaggingKt$appendNames$$inlined$mapName$1(nameData, strArr, "-")), ((FullNameTag) nameData).getOperatorName());
            } else {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
            }
        }
        return EventsKt.map(eventsMerge, nameData, new MergeKt$$ExternalSyntheticLambda3(i));
    }

    public static final <S, T extends S> Events mergeReduce(Iterable<? extends Events> iterable, Function3 function3) {
        return mergeReduce(TaggingKt.toNameData(TaggingKt.nameTag("Iterable<Events>.mergeLeft"), "Iterable<Events>.mergeLeft"), iterable, function3);
    }

    public static final <A, B> Events mergeFold(Iterable<? extends Events> iterable, B b, Function3 function3) {
        return mergeFold(TaggingKt.toNameData(TaggingKt.nameTag("Iterable<Events>.mergeLeft"), "Iterable<Events>.mergeLeft"), iterable, b, function3);
    }

    public static final <A> Events mergeWith(Events events, Events events2, Function3 function3) {
        return mergeWith(events, TaggingKt.toNameData(TaggingKt.nameTag("Events.mergeWith"), "Events.mergeWith"), events2, function3);
    }

    public static final <A> Events mergeReduce(Events[] eventsArr, Function3 function3) {
        return mergeReduce(TaggingKt.toNameData(TaggingKt.nameTag("mergeVarArg"), "mergeVarArg"), ArraysKt___ArraysKt.asIterable(eventsArr), function3);
    }

    public static final <A, B> Events mergeFold(B b, Events[] eventsArr, Function3 function3) {
        return mergeFold(TaggingKt.toNameData(TaggingKt.nameTag("mergeVarArg"), "mergeVarArg"), ArraysKt___ArraysKt.asIterable(eventsArr), b, function3);
    }

    public static final <K, V> Events mergeEventsIncrementally(Incremental incremental) {
        return mergeEventsIncrementally(incremental, TaggingKt.toNameData(TaggingKt.nameTag("Incremental<K, Events>.mergeEventsIncrementally"), "Incremental<K, Events>.mergeEventsIncrementally"));
    }

    public static final <K, V> Events mergeEventsIncrementallyPromptly(Incremental incremental) {
        return mergeEventsIncrementallyPromptly(incremental, TaggingKt.toNameData(TaggingKt.nameTag("Incremental<K, Events>.mergeEventsIncrementallyPromptly"), "Incremental<K, Events>.mergeEventsIncrementallyPromptly"));
    }
}
