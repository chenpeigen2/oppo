package com.android.systemui.kairos;

import com.android.systemui.kairos.internal.DerivedMapCheap;
import com.android.systemui.kairos.internal.EventsImpl;
import com.android.systemui.kairos.internal.Init;
import com.android.systemui.kairos.internal.StateImpl;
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
public final class StateSelector {
    private final KeyedEvents groupedChanges;
    private final State upstream;

    public static StateImpl $r8$lambda$rmpoQ4S3WZKVJOLN3Q7Ncs8aZZ0(NameData nameData, StateSelector stateSelector, Object obj) {
        NameData fullNameTag;
        EventsImpl eventsImplEventsForKey = stateSelector.groupedChanges.getImpl$vendor__oplus__packages__apps__systemui__utils__kairos__android_common__kairos().eventsForKey(obj);
        String[] strArr = {"checkEquality"};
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
        Init init$vendor__oplus__packages__apps__systemui__utils__kairos__android_common__kairos = stateSelector.upstream.getInit$vendor__oplus__packages__apps__systemui__utils__kairos__android_common__kairos();
        StateSelector$$ExternalSyntheticLambda1 stateSelector$$ExternalSyntheticLambda1 = new StateSelector$$ExternalSyntheticLambda1();
        stateSelector$$ExternalSyntheticLambda1.f$0 = obj;
        VarHandle.storeStoreFence();
        return new StateImpl(nameData, eventsImplEventsForKey, new DerivedMapCheap(fullNameTag, init$vendor__oplus__packages__apps__systemui__utils__kairos__android_common__kairos, stateSelector$$ExternalSyntheticLambda1));
    }

    public StateSelector(State state, KeyedEvents keyedEvents) {
        this.upstream = state;
        this.groupedChanges = keyedEvents;
    }

    public final State get(Object obj) {
        return whenSelected(obj);
    }

    public final State whenSelected(Object obj) {
        return whenSelected$vendor__oplus__packages__apps__systemui__utils__kairos__android_common__kairos(TaggingKt.toNameData(TaggingKt.nameTag("StateSelector.whenSelected"), "StateSelector.whenSelected"), obj);
    }

    public final State whenSelected$vendor__oplus__packages__apps__systemui__utils__kairos__android_common__kairos(NameData nameData, Object obj) {
        StateSelector$$ExternalSyntheticLambda0 stateSelector$$ExternalSyntheticLambda0 = new StateSelector$$ExternalSyntheticLambda0();
        stateSelector$$ExternalSyntheticLambda0.f$0 = nameData;
        stateSelector$$ExternalSyntheticLambda0.f$1 = this;
        stateSelector$$ExternalSyntheticLambda0.f$2 = obj;
        VarHandle.storeStoreFence();
        return new StateInit(new Init(nameData, stateSelector$$ExternalSyntheticLambda0));
    }
}
