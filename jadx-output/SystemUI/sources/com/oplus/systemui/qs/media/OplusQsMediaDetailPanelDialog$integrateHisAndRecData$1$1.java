package com.oplus.systemui.qs.media;

import com.android.systemui.media.controls.shared.model.MediaData;
import com.oplus.systemui.media.OplusMediaDataFilterExImpl;
import java.util.function.Predicate;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusQsMediaDetailPanelDialog$integrateHisAndRecData$1$1 implements Predicate {
    public /* synthetic */ OplusMediaDataFilterExImpl.MediaPlayerData.MediaSortKey $it;

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        return Intrinsics.areEqual(this.$it.getData().getPackageName(), ((MediaData) obj).getPackageName());
    }
}
