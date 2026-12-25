package com.android.systemui.kairos;

import com.android.systemui.kairos.internal.Init;
import com.android.systemui.kairos.internal.InitKt$constInit$1;
import com.android.systemui.kairos.internal.InputsKt;
import com.android.systemui.kairos.internal.PullNodesKt;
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
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class EventsKt {
    private static final Events emptyEvents = Events.Companion.getEmpty();

    public static final <In, Out> CoalescingMutableEvents CoalescingMutableEvents(Out out, NameTag nameTag, Function3 function3) {
        NameData nameData = TaggingKt.toNameData(nameTag, "CoalescingMutableEvents");
        EventsKt$$ExternalSyntheticLambda2 eventsKt$$ExternalSyntheticLambda2 = new EventsKt$$ExternalSyntheticLambda2(0);
        eventsKt$$ExternalSyntheticLambda2.f$0 = function3;
        VarHandle.storeStoreFence();
        EventsKt$$ExternalSyntheticLambda3 eventsKt$$ExternalSyntheticLambda3 = new EventsKt$$ExternalSyntheticLambda3(0);
        eventsKt$$ExternalSyntheticLambda3.f$0 = out;
        VarHandle.storeStoreFence();
        return new CoalescingMutableEvents(nameData, eventsKt$$ExternalSyntheticLambda2, eventsKt$$ExternalSyntheticLambda3);
    }

    public static final <T> CoalescingMutableEvents ConflatedMutableEvents(NameTag nameTag) {
        return new CoalescingMutableEvents(TaggingKt.toNameData(nameTag, "CoalescingMutableEvents"), new EventsKt$$ExternalSyntheticLambda8(0), new EventsKt$$ExternalSyntheticLambda9());
    }

    public static final <T> MutableEvents MutableEvents(NameTag nameTag) {
        return new MutableEvents(TaggingKt.toNameData(nameTag, "MutableEvents"));
    }

    public static final <A> Events defer(Lazy lazy) {
        NameTaggingDisabled nameTaggingDisabled = NameTaggingDisabled.INSTANCE;
        EventsKt$defer$$inlined$deferInline$1 eventsKt$defer$$inlined$deferInline$1 = new EventsKt$defer$$inlined$deferInline$1(0);
        eventsKt$defer$$inlined$deferInline$1.$this_defer$inlined = lazy;
        VarHandle.storeStoreFence();
        return new EventsInit(new Init(nameTaggingDisabled, eventsKt$defer$$inlined$deferInline$1));
    }

    public static final <A> Events deferredEvents(Function1 function1) {
        NameTaggingDisabled nameTaggingDisabled = NameTaggingDisabled.INSTANCE;
        EventsKt$defer$$inlined$deferInline$1 eventsKt$defer$$inlined$deferInline$1 = new EventsKt$defer$$inlined$deferInline$1(2);
        eventsKt$defer$$inlined$deferInline$1.$this_defer$inlined = function1;
        VarHandle.storeStoreFence();
        return new EventsInit(new Init(nameTaggingDisabled, eventsKt$defer$$inlined$deferInline$1));
    }

    public static final Events getEmptyEvents() {
        return emptyEvents;
    }

    public static final <A> Init getInit(Events events) {
        if (events instanceof EmptyEvents) {
            return new Init(TaggingKt.toNameData(TaggingKt.nameTag("neverEvents"), "neverEvents"), new InitKt$constInit$1(PullNodesKt.getNeverImpl()));
        }
        if (events instanceof EventsInit) {
            return ((EventsInit) events).getInit();
        }
        if (events instanceof EventsLoop) {
            return ((EventsLoop) events).getInit$vendor__oplus__packages__apps__systemui__utils__kairos__android_common__kairos();
        }
        if (events instanceof CoalescingMutableEvents) {
            CoalescingMutableEvents coalescingMutableEvents = (CoalescingMutableEvents) events;
            return new Init(coalescingMutableEvents.getNameData$vendor__oplus__packages__apps__systemui__utils__kairos__android_common__kairos(), new InitKt$constInit$1(InputsKt.activated(coalescingMutableEvents.getImpl$vendor__oplus__packages__apps__systemui__utils__kairos__android_common__kairos())));
        }
        if (events instanceof MutableEvents) {
            MutableEvents mutableEvents = (MutableEvents) events;
            return new Init(mutableEvents.getNameData$vendor__oplus__packages__apps__systemui__utils__kairos__android_common__kairos(), new InitKt$constInit$1(InputsKt.activated(mutableEvents.getImpl$vendor__oplus__packages__apps__systemui__utils__kairos__android_common__kairos())));
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
        return null;
    }

    public static final <A, B> Events map(Events events, NameData nameData, Function2 function2) {
        NameData fullNameTag;
        EventsKt$$ExternalSyntheticLambda1 eventsKt$$ExternalSyntheticLambda1 = new EventsKt$$ExternalSyntheticLambda1(1);
        eventsKt$$ExternalSyntheticLambda1.f$0 = function2;
        VarHandle.storeStoreFence();
        EventsKt$map$$inlined$mapImpl$1 eventsKt$map$$inlined$mapImpl$1 = new EventsKt$map$$inlined$mapImpl$1(0);
        eventsKt$map$$inlined$mapImpl$1.$nameData$inlined = nameData;
        eventsKt$map$$inlined$mapImpl$1.$transform$inlined = eventsKt$$ExternalSyntheticLambda1;
        eventsKt$map$$inlined$mapImpl$1.$this_map$inlined = events;
        VarHandle.storeStoreFence();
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
        return new EventsInit(new Init(nameData, new InitKt$constInit$1(PullNodesKt.cached(eventsKt$map$$inlined$mapImpl$1, fullNameTag))));
    }

    public static final <A, B> Events mapCheap(Events events, NameData nameData, Function2 function2) {
        EventsKt$$ExternalSyntheticLambda1 eventsKt$$ExternalSyntheticLambda1 = new EventsKt$$ExternalSyntheticLambda1(0);
        eventsKt$$ExternalSyntheticLambda1.f$0 = function2;
        VarHandle.storeStoreFence();
        EventsKt$map$$inlined$mapImpl$1 eventsKt$map$$inlined$mapImpl$1 = new EventsKt$map$$inlined$mapImpl$1(1);
        eventsKt$map$$inlined$mapImpl$1.$nameData$inlined = nameData;
        eventsKt$map$$inlined$mapImpl$1.$transform$inlined = eventsKt$$ExternalSyntheticLambda1;
        eventsKt$map$$inlined$mapImpl$1.$this_map$inlined = events;
        VarHandle.storeStoreFence();
        return new EventsInit(new Init(nameData, new InitKt$constInit$1(eventsKt$map$$inlined$mapImpl$1)));
    }

    public static final <A, B> Events mapMaybe(Events events, NameData nameData, Function2 function2) {
        NameData fullNameTag;
        String[] strArr = {"map"};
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
        return FilterKt.filterPresent(map(events, fullNameTag, function2), nameData);
    }

    public static final <A, B> Events mapNotNull(Events events, NameData nameData, Function2 function2) {
        EventsKt$$ExternalSyntheticLambda0 eventsKt$$ExternalSyntheticLambda0 = new EventsKt$$ExternalSyntheticLambda0(1);
        eventsKt$$ExternalSyntheticLambda0.f$0 = function2;
        VarHandle.storeStoreFence();
        return mapMaybe(events, nameData, eventsKt$$ExternalSyntheticLambda0);
    }

    public static final <A> Events onEach(Events events, NameData nameData, Function2 function2) {
        EventsKt$$ExternalSyntheticLambda0 eventsKt$$ExternalSyntheticLambda0 = new EventsKt$$ExternalSyntheticLambda0(0);
        eventsKt$$ExternalSyntheticLambda0.f$0 = function2;
        VarHandle.storeStoreFence();
        return map(events, nameData, eventsKt$$ExternalSyntheticLambda0);
    }

    public static final <A, B> Pair<Events, Events> unzip(Events events, NameData nameData) {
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
        Events map = map(events, fullNameTag, new EventsKt$$ExternalSyntheticLambda8(1));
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
        return TuplesKt.to(map, map(events, nameData, new EventsKt$$ExternalSyntheticLambda8(2)));
    }

    public static final <A, B> Events mapNotNull(Events events, Function2 function2) {
        return mapNotNull(events, TaggingKt.toNameData(TaggingKt.nameTag("Events.mapNotNull"), "Events.mapNotNull"), function2);
    }

    public static final <A> Events onEach(Events events, Function2 function2) {
        return onEach(events, TaggingKt.toNameData(TaggingKt.nameTag("Events.onEach"), "Events.onEach"), function2);
    }

    public static final <A> Events defer(DeferredValue deferredValue) {
        NameTaggingDisabled nameTaggingDisabled = NameTaggingDisabled.INSTANCE;
        EventsKt$defer$$inlined$deferInline$1 eventsKt$defer$$inlined$deferInline$1 = new EventsKt$defer$$inlined$deferInline$1(1);
        eventsKt$defer$$inlined$deferInline$1.$this_defer$inlined = deferredValue;
        VarHandle.storeStoreFence();
        return new EventsInit(new Init(nameTaggingDisabled, eventsKt$defer$$inlined$deferInline$1));
    }

    public static final <In, Out> CoalescingMutableEvents CoalescingMutableEvents(Function1 function1, NameTag nameTag, Function3 function3) {
        NameData nameData = TaggingKt.toNameData(nameTag, "CoalescingMutableEvents");
        EventsKt$$ExternalSyntheticLambda2 eventsKt$$ExternalSyntheticLambda2 = new EventsKt$$ExternalSyntheticLambda2(1);
        eventsKt$$ExternalSyntheticLambda2.f$0 = function3;
        VarHandle.storeStoreFence();
        EventsKt$$ExternalSyntheticLambda3 eventsKt$$ExternalSyntheticLambda3 = new EventsKt$$ExternalSyntheticLambda3(1);
        eventsKt$$ExternalSyntheticLambda3.f$0 = function1;
        VarHandle.storeStoreFence();
        return new CoalescingMutableEvents(nameData, eventsKt$$ExternalSyntheticLambda2, eventsKt$$ExternalSyntheticLambda3);
    }

    public static final <A, B> Events mapCheap(Events events, Function2 function2) {
        return mapCheap(events, TaggingKt.toNameData(TaggingKt.nameTag("Events.mapCheap"), "Events.mapCheap"), function2);
    }

    public static final <A, B> Events mapMaybe(Events events, Function2 function2) {
        return mapMaybe(events, TaggingKt.toNameData(TaggingKt.nameTag("Events.mapMaybe"), "Events.mapMaybe"), function2);
    }

    public static final <A, B> Events map(Events events, Function2 function2) {
        return map(events, TaggingKt.toNameData(TaggingKt.nameTag("Events.map"), "Events.map"), function2);
    }

    public static final <A, B> Pair<Events, Events> unzip(Events events) {
        return unzip(events, TaggingKt.toNameData(TaggingKt.nameTag("Events.unzip"), "Events.unzip"));
    }
}
