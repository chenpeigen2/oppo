package com.android.systemui.kairos;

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

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class SelectorKt {
    public static final <A> StateSelector selector(State state, NameData nameData, Integer num) {
        NameData fullNameTag;
        NameData fullNameTag2;
        String[] strArr = {"changes"};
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
        EventsInit eventsInitChanges = StateKt.changes(state, fullNameTag);
        String[] strArr2 = {"changesOnAndOff"};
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
        SelectorKt$$ExternalSyntheticLambda0 selectorKt$$ExternalSyntheticLambda0 = new SelectorKt$$ExternalSyntheticLambda0();
        selectorKt$$ExternalSyntheticLambda0.f$0 = state;
        VarHandle.storeStoreFence();
        return new StateSelector(state, GroupByKt.groupByKey(EventsKt.map(eventsInitChanges, fullNameTag2, selectorKt$$ExternalSyntheticLambda0), nameData, num));
    }

    public static final <A> StateSelector selector(State state, Integer num) {
        return selector(state, TaggingKt.toNameData(TaggingKt.nameTag("State.selector"), "State.selector"), num);
    }
}
