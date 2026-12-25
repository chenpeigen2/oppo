package com.android.systemui.kairos.internal;

import com.android.systemui.kairos.internal.FilterLifecycleState;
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
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class FilterNodeKt {
    public static final <A> EventsImpl filterImpl(NameData nameData, Function1 function1, Function2 function2) {
        return new FilterLifecycle(nameData, new FilterLifecycleState.Inactive(new FilterActivator(nameData, function1, function2)));
    }

    public static final <A> EventsImpl filterPresentImpl(NameData nameData, Function1 function1) {
        EventsImpl eventsImplFilterImpl = filterImpl(nameData, function1, new FilterNodeKt$$ExternalSyntheticLambda0());
        String[] strArr = {"fromMaybe"};
        if (!TaggingKt.TaggingEnabled) {
            nameData = NameTaggingDisabled.INSTANCE;
        } else if (!(nameData instanceof NameTaggingDisabled)) {
            if (!(nameData instanceof FullNameTag)) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            nameData = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new TaggingKt$appendNames$$inlined$mapName$1(nameData, strArr, "-")), ((FullNameTag) nameData).getOperatorName());
        }
        FilterNodeKt$$ExternalSyntheticLambda1 filterNodeKt$$ExternalSyntheticLambda1 = new FilterNodeKt$$ExternalSyntheticLambda1();
        FilterNodeKt$filterPresentImpl$$inlined$mapImpl$1 filterNodeKt$filterPresentImpl$$inlined$mapImpl$1 = new FilterNodeKt$filterPresentImpl$$inlined$mapImpl$1();
        filterNodeKt$filterPresentImpl$$inlined$mapImpl$1.$nameData$inlined = nameData;
        filterNodeKt$filterPresentImpl$$inlined$mapImpl$1.$transform$inlined = filterNodeKt$$ExternalSyntheticLambda1;
        filterNodeKt$filterPresentImpl$$inlined$mapImpl$1.$filter$inlined = eventsImplFilterImpl;
        VarHandle.storeStoreFence();
        return filterNodeKt$filterPresentImpl$$inlined$mapImpl$1;
    }
}
