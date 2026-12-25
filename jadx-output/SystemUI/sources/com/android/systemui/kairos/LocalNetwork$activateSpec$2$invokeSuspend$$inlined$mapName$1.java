package com.android.systemui.kairos;

import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import com.android.systemui.kairos.util.FullNameTag;
import com.android.systemui.kairos.util.NameData;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class LocalNetwork$activateSpec$2$invokeSuspend$$inlined$mapName$1 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ NameData $this_mapName;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return Bundler$$ExternalSyntheticOutline0.m((String) ((FullNameTag) this.$this_mapName).getName().getValue(), "-specEndSignal");
            default:
                return Bundler$$ExternalSyntheticOutline0.m((String) ((FullNameTag) this.$this_mapName).getName().getValue(), "-applySpec");
        }
    }
}
