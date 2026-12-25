package com.android.systemui.media.remedia.data.repository;

import com.android.systemui.media.controls.shared.model.MediaData;
import com.android.systemui.media.remedia.data.model.MediaDataModel;
import java.util.function.Predicate;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class MediaRepositoryImpl$removeFromSortedMediaLocked$1 implements Predicate {
    public /* synthetic */ MediaData $data;

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        return Intrinsics.areEqual(this.$data.getInstanceId(), ((MediaDataModel) obj).getInstanceId());
    }
}
