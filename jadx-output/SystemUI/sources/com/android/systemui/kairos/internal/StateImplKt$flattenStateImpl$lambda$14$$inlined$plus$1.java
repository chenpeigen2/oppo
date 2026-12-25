package com.android.systemui.kairos.internal;

import com.android.systemui.kairos.util.FullNameTag;
import com.android.systemui.kairos.util.NameData;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class StateImplKt$flattenStateImpl$lambda$14$$inlined$plus$1 implements Function0 {
    public /* synthetic */ StateImpl $newInner$inlined;
    public /* synthetic */ NameData $this_mapName;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return ((String) ((FullNameTag) this.$this_mapName).getName().getValue()) + "-" + ((Object) ("innerChanges[inner=" + this.$newInner$inlined.getNameData() + "]"));
    }
}
