package com.android.systemui.kairos.internal;

import com.android.systemui.kairos.util.FullNameTag;
import com.android.systemui.kairos.util.NameData;
import com.android.systemui.kairos.util.NameTaggingDisabled;
import com.android.systemui.kairos.util.TaggingKt;
import com.android.systemui.kairos.util.TaggingKt$appendNames$$inlined$mapName$1;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class MuxDeferredKt$mergeNodes$$inlined$mergeNodes$1 implements Function1 {
    public /* synthetic */ Function1 $getOther$inlined;
    public /* synthetic */ Function1 $getPulse$inlined;
    public /* synthetic */ NameData $nameData$inlined;
    public /* synthetic */ NameData $nameData$inlined$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        NameData fullNameTag = this.$nameData$inlined;
        String[] strArr = {"firstMergeInput"};
        boolean z = TaggingKt.TaggingEnabled;
        if (!z) {
            fullNameTag = NameTaggingDisabled.INSTANCE;
        } else if (!(fullNameTag instanceof NameTaggingDisabled)) {
            if (!(fullNameTag instanceof FullNameTag)) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            fullNameTag = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new TaggingKt$appendNames$$inlined$mapName$1(fullNameTag, strArr, "-")), ((FullNameTag) fullNameTag).getOperatorName());
        }
        PullNodesKt$cached$$inlined$EventsImplCheap$1 pullNodesKt$cached$$inlined$EventsImplCheap$1 = new PullNodesKt$cached$$inlined$EventsImplCheap$1(this.$getPulse$inlined, fullNameTag, MuxDeferredKt$mergeNodes$4$1.INSTANCE);
        NameData fullNameTag2 = this.$nameData$inlined$1;
        String[] strArr2 = {"secondMergeInput"};
        if (!z) {
            fullNameTag2 = NameTaggingDisabled.INSTANCE;
        } else if (!(fullNameTag2 instanceof NameTaggingDisabled)) {
            if (!(fullNameTag2 instanceof FullNameTag)) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            fullNameTag2 = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new TaggingKt$appendNames$$inlined$mapName$1(fullNameTag2, strArr2, "-")), ((FullNameTag) fullNameTag2).getOperatorName());
        }
        return MuxDeferredKt.asIterableWithIndex(CollectionsKt__CollectionsKt.listOf((Object[]) new EventsImpl[]{pullNodesKt$cached$$inlined$EventsImplCheap$1, new PullNodesKt$cached$$inlined$EventsImplCheap$1(this.$getOther$inlined, fullNameTag2, MuxDeferredKt$mergeNodes$4$1.INSTANCE$1)}));
    }
}
