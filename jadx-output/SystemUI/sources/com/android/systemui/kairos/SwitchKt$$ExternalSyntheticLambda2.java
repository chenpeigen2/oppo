package com.android.systemui.kairos;

import com.android.systemui.kairos.util.FullNameTag;
import com.android.systemui.kairos.util.NameData;
import com.android.systemui.kairos.util.NameTaggingDisabled;
import com.android.systemui.kairos.util.TaggingKt;
import com.android.systemui.kairos.util.TaggingKt$appendNames$$inlined$mapName$1;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class SwitchKt$$ExternalSyntheticLambda2 implements Function2 {
    public /* synthetic */ Events f$0;
    public /* synthetic */ NameData f$1;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        NameData fullNameTag;
        Events events = this.f$0;
        NameData fullNameTag2 = this.f$1;
        Incremental incremental = (Incremental) obj2;
        String[] strArr = {"mergeCoincidentalPatches"};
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
        String[] strArr2 = {"innerUpdates"};
        if (!z) {
            fullNameTag2 = NameTaggingDisabled.INSTANCE;
        } else if (!(fullNameTag2 instanceof NameTaggingDisabled)) {
            if (!(fullNameTag2 instanceof FullNameTag)) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            fullNameTag2 = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new TaggingKt$appendNames$$inlined$mapName$1(fullNameTag2, strArr2, "-")), ((FullNameTag) fullNameTag2).getOperatorName());
        }
        return MergeKt.mergeWith(events, fullNameTag, IncrementalKt.updates(incremental, fullNameTag2), new SwitchKt$$ExternalSyntheticLambda0(2));
    }
}
