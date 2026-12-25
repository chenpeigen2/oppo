package com.android.systemui.kairos;

import com.android.systemui.kairos.internal.DemuxKt;
import com.android.systemui.kairos.util.FullNameTag;
import com.android.systemui.kairos.util.NameData;
import com.android.systemui.kairos.util.NameTaggingDisabled;
import com.android.systemui.kairos.util.TaggingKt;
import com.android.systemui.kairos.util.TaggingKt$appendNames$$inlined$mapName$1;
import java.lang.invoke.VarHandle;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class GroupByKt {
    public static final <K, A> KeyedEvents groupBy(Events events, NameData nameData, Integer num, Function2 function2) {
        NameData fullNameTag;
        String[] strArr = {"extractKey"};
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
        GroupByKt$$ExternalSyntheticLambda7 groupByKt$$ExternalSyntheticLambda7 = new GroupByKt$$ExternalSyntheticLambda7();
        groupByKt$$ExternalSyntheticLambda7.f$0 = function2;
        VarHandle.storeStoreFence();
        return groupByKey(EventsKt.map(events, fullNameTag, groupByKt$$ExternalSyntheticLambda7), nameData, num);
    }

    public static final <K, A> KeyedEvents groupByKey(Events events, NameData nameData, Integer num) {
        GroupByKt$$ExternalSyntheticLambda3 groupByKt$$ExternalSyntheticLambda3 = new GroupByKt$$ExternalSyntheticLambda3();
        groupByKt$$ExternalSyntheticLambda3.f$0 = events;
        VarHandle.storeStoreFence();
        return new KeyedEvents(DemuxKt.demuxImpl(nameData, groupByKt$$ExternalSyntheticLambda3, num));
    }

    public static final <A> Pair<Events, Events> partition(Events events, NameData nameData, Function2 function2) {
        KeyedEvents keyedEventsGroupBy = groupBy(events, nameData, 2, function2);
        return new Pair<>(keyedEventsGroupBy.eventsForKey$vendor__oplus__packages__apps__systemui__utils__kairos__android_common__kairos(Boolean.TRUE, nameData), keyedEventsGroupBy.eventsForKey$vendor__oplus__packages__apps__systemui__utils__kairos__android_common__kairos(Boolean.FALSE, nameData));
    }

    public static final <A, B> Pair<Events, Events> partitionEither(Events events, NameData nameData) {
        NameData fullNameTag;
        Pair<Events, Events> pairPartition = partition(events, nameData, new GroupByKt$$ExternalSyntheticLambda0(3));
        Events events2 = (Events) pairPartition.component1();
        Events events3 = (Events) pairPartition.component2();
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
        Events eventsMapCheap = EventsKt.mapCheap(events2, fullNameTag, new GroupByKt$$ExternalSyntheticLambda0(4));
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
        return new Pair<>(eventsMapCheap, EventsKt.mapCheap(events3, nameData, new GroupByKt$$ExternalSyntheticLambda0(5)));
    }

    public static final <A, B> Pair<Events, Events> partitionThese(Events events, NameData nameData) {
        NameData fullNameTag;
        NameData fullNameTag2;
        String[] strArr = {"projectBools"};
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
        KeyedEvents keyedEventsGroupByKey = groupByKey(EventsKt.mapCheap(events, fullNameTag, new GroupByKt$$ExternalSyntheticLambda0(0)), nameData, 2);
        Events eventsEventsForKey$vendor__oplus__packages__apps__systemui__utils__kairos__android_common__kairos = keyedEventsGroupByKey.eventsForKey$vendor__oplus__packages__apps__systemui__utils__kairos__android_common__kairos(Boolean.TRUE, nameData);
        String[] strArr2 = {"getFirst"};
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
        Events eventsMapCheap = EventsKt.mapCheap(eventsEventsForKey$vendor__oplus__packages__apps__systemui__utils__kairos__android_common__kairos, fullNameTag2, new GroupByKt$$ExternalSyntheticLambda0(1));
        Events eventsEventsForKey$vendor__oplus__packages__apps__systemui__utils__kairos__android_common__kairos2 = keyedEventsGroupByKey.eventsForKey$vendor__oplus__packages__apps__systemui__utils__kairos__android_common__kairos(Boolean.FALSE, nameData);
        String[] strArr3 = {"getSecond"};
        if (!z) {
            nameData = NameTaggingDisabled.INSTANCE;
        } else if (!(nameData instanceof NameTaggingDisabled)) {
            if (!(nameData instanceof FullNameTag)) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            nameData = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new TaggingKt$appendNames$$inlined$mapName$1(nameData, strArr3, "-")), ((FullNameTag) nameData).getOperatorName());
        }
        return new Pair<>(eventsMapCheap, EventsKt.mapCheap(eventsEventsForKey$vendor__oplus__packages__apps__systemui__utils__kairos__android_common__kairos2, nameData, new GroupByKt$$ExternalSyntheticLambda0(2)));
    }

    public static final <K, A> KeyedEvents groupByKey(Events events, Integer num) {
        return groupByKey(events, TaggingKt.toNameData(TaggingKt.nameTag("Events.groupByKey"), "Events.groupByKey"), num);
    }

    public static final <A> Pair<Events, Events> partition(Events events, Function2 function2) {
        return partition(events, TaggingKt.toNameData(TaggingKt.nameTag("Events.partition"), "Events.partition"), function2);
    }

    public static final <K, A> KeyedEvents groupBy(Events events, Integer num, Function2 function2) {
        return groupBy(events, TaggingKt.toNameData(TaggingKt.nameTag("Events.groupBy"), "Events.groupBy"), num, function2);
    }

    public static final <A, B> Pair<Events, Events> partitionEither(Events events) {
        return partitionEither(events, TaggingKt.toNameData(TaggingKt.nameTag("Events.partitionEither"), "Events.partitionEither"));
    }

    public static final <A, B> Pair<Events, Events> partitionThese(Events events) {
        return partitionThese(events, TaggingKt.toNameData(TaggingKt.nameTag("Events.partitionThese"), "Events.partitionThese"));
    }
}
