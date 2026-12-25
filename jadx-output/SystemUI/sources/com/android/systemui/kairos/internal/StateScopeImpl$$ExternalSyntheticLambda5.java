package com.android.systemui.kairos.internal;

import com.android.systemui.kairos.Events;
import com.android.systemui.kairos.MergeKt;
import com.android.systemui.kairos.util.FullNameTag;
import com.android.systemui.kairos.util.NameData;
import com.android.systemui.kairos.util.NameTaggingDisabled;
import com.android.systemui.kairos.util.TaggingKt;
import com.android.systemui.kairos.util.TaggingKt$appendNames$$inlined$mapName$1;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class StateScopeImpl$$ExternalSyntheticLambda5 implements Function0 {
    public /* synthetic */ NameData f$0;
    public /* synthetic */ StateScopeImpl f$1;
    public /* synthetic */ Events f$2;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        NameData fullNameTag;
        NameData fullNameTag2 = this.f$0;
        StateScopeImpl stateScopeImpl = this.f$1;
        Events events = this.f$2;
        String[] strArr = {"mergedDeathSignal"};
        boolean z = TaggingKt.TaggingEnabled;
        if (!z) {
            fullNameTag = NameTaggingDisabled.INSTANCE;
        } else if (fullNameTag2 instanceof NameTaggingDisabled) {
            fullNameTag = fullNameTag2;
        } else {
            if (!(fullNameTag2 instanceof FullNameTag)) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            fullNameTag = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new TaggingKt$appendNames$$inlined$mapName$1(fullNameTag2, strArr, "-")), ((FullNameTag) fullNameTag2).getOperatorName());
        }
        Events eventsMergeLeft = MergeKt.mergeLeft(fullNameTag, stateScopeImpl.getDeathSignal(), events);
        String[] strArr2 = {"deathSignal"};
        if (!z) {
            fullNameTag2 = NameTaggingDisabled.INSTANCE;
        } else if (!(fullNameTag2 instanceof NameTaggingDisabled)) {
            if (!(fullNameTag2 instanceof FullNameTag)) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            fullNameTag2 = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new TaggingKt$appendNames$$inlined$mapName$1(fullNameTag2, strArr2, "-")), ((FullNameTag) fullNameTag2).getOperatorName());
        }
        return StateScopeImplKt.nextOnlyUnsafe(eventsMergeLeft, fullNameTag2);
    }
}
