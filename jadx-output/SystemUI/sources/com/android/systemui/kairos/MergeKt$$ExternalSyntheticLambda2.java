package com.android.systemui.kairos;

import com.android.systemui.kairos.util.FullNameTag;
import com.android.systemui.kairos.util.NameData;
import com.android.systemui.kairos.util.NameTaggingDisabled;
import com.android.systemui.kairos.util.TaggingKt;
import com.android.systemui.kairos.util.TaggingKt$appendNames$$inlined$mapName$1;
import java.lang.invoke.VarHandle;
import java.util.Map;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class MergeKt$$ExternalSyntheticLambda2 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ MergeKt$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        Object obj2 = this.f$0;
        switch (i) {
            case 0:
            case 1:
                return (MergeKt$mergeEventsIncrementally$$inlined$mapImpl$1) obj2;
            default:
                NameData fullNameTag = (NameData) obj2;
                Map.Entry entry = (Map.Entry) obj;
                Object key = entry.getKey();
                Events events = (Events) entry.getValue();
                String[] strArr = {"pairWithKey"};
                if (!TaggingKt.TaggingEnabled) {
                    fullNameTag = NameTaggingDisabled.INSTANCE;
                } else if (!(fullNameTag instanceof NameTaggingDisabled)) {
                    if (!(fullNameTag instanceof FullNameTag)) {
                        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                        return null;
                    }
                    fullNameTag = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new TaggingKt$appendNames$$inlined$mapName$1(fullNameTag, strArr, "-")), ((FullNameTag) fullNameTag).getOperatorName());
                }
                MergeKt$$ExternalSyntheticLambda9 mergeKt$$ExternalSyntheticLambda9 = new MergeKt$$ExternalSyntheticLambda9();
                mergeKt$$ExternalSyntheticLambda9.f$0 = key;
                VarHandle.storeStoreFence();
                return EventsKt.mapCheap(events, fullNameTag, mergeKt$$ExternalSyntheticLambda9);
        }
    }
}
