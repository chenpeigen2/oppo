package com.android.systemui.media.remedia.data.repository;

import com.android.internal.logging.InstanceId;
import com.android.systemui.media.remedia.data.model.MediaDataModel;
import java.util.List;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface MediaRepository {
    boolean getAllowMediaOnLockscreen();

    int getCurrentCarouselIndex();

    List<MediaDataModel> getCurrentMedia();

    List<InstanceId> getKeysNeedRemoval();

    boolean getShouldScrollToFirst();

    Flow getVisualStabilityListenerFlow();

    void seek(InstanceId instanceId, long j);
}
