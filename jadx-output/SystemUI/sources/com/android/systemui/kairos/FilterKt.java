package com.android.systemui.kairos;

import com.android.systemui.kairos.internal.FilterNodeKt;
import com.android.systemui.kairos.internal.Init;
import com.android.systemui.kairos.internal.InitKt$constInit$1;
import com.android.systemui.kairos.util.FullNameTag;
import com.android.systemui.kairos.util.NameData;
import com.android.systemui.kairos.util.NameTaggingDisabled;
import com.android.systemui.kairos.util.TaggingKt;
import com.android.systemui.kairos.util.TaggingKt$appendNames$$inlined$mapName$1;
import java.lang.invoke.VarHandle;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class FilterKt {
    public static final <A> Events filter(Events events, NameData nameData, Function2 function2) {
        FilterKt$$ExternalSyntheticLambda1 filterKt$$ExternalSyntheticLambda1 = new FilterKt$$ExternalSyntheticLambda1(1);
        filterKt$$ExternalSyntheticLambda1.f$0 = events;
        VarHandle.storeStoreFence();
        FilterKt$$ExternalSyntheticLambda0 filterKt$$ExternalSyntheticLambda0 = new FilterKt$$ExternalSyntheticLambda0(1);
        filterKt$$ExternalSyntheticLambda0.f$0 = function2;
        VarHandle.storeStoreFence();
        return new EventsInit(new Init(nameData, new InitKt$constInit$1(FilterNodeKt.filterImpl(nameData, filterKt$$ExternalSyntheticLambda1, filterKt$$ExternalSyntheticLambda0))));
    }

    public static final <A> Events filterNotNull(Events events, NameData nameData) {
        NameData fullNameTag;
        String[] strArr = {"mapToMaybe"};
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
        return filterPresent(EventsKt.mapCheap(events, fullNameTag, new FilterKt$$ExternalSyntheticLambda2()), nameData);
    }

    public static final <A> Events filterPresent(Events events, NameData nameData) {
        FilterKt$$ExternalSyntheticLambda1 filterKt$$ExternalSyntheticLambda1 = new FilterKt$$ExternalSyntheticLambda1(0);
        filterKt$$ExternalSyntheticLambda1.f$0 = events;
        VarHandle.storeStoreFence();
        return new EventsInit(new Init(nameData, new InitKt$constInit$1(FilterNodeKt.filterPresentImpl(nameData, filterKt$$ExternalSyntheticLambda1))));
    }

    public static final <A> Events filterPresent(Events events) {
        return filterPresent(events, TaggingKt.toNameData(TaggingKt.nameTag("Events.filterPresent"), "Events.filterPresent"));
    }

    public static final <A> Events filter(Events events, NameData nameData, State state) {
        FilterKt$$ExternalSyntheticLambda0 filterKt$$ExternalSyntheticLambda0 = new FilterKt$$ExternalSyntheticLambda0(0);
        filterKt$$ExternalSyntheticLambda0.f$0 = state;
        VarHandle.storeStoreFence();
        return filter(events, nameData, filterKt$$ExternalSyntheticLambda0);
    }

    public static final <A> Events filter(Events events, Function2 function2) {
        return filter(events, TaggingKt.toNameData(TaggingKt.nameTag("Events.filter"), "Events.filter"), function2);
    }

    public static final <A> Events filter(Events events, State state) {
        return filter(events, TaggingKt.toNameData(TaggingKt.nameTag("Events.filter(State)"), "Events.filter(State)"), state);
    }

    public static final <A> Events filterNotNull(Events events) {
        return filterNotNull(events, TaggingKt.toNameData(TaggingKt.nameTag("Events.filterNotNull"), "Events.filterNotNull"));
    }
}
