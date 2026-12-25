package com.android.systemui.media.remedia.domain.interactor;

import com.android.internal.logging.InstanceId;
import com.android.systemui.media.remedia.domain.model.MediaSessionModel;
import java.util.List;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface MediaInteractor {
    boolean getAllowMediaOnLockscreen();

    int getCurrentCarouselIndex();

    boolean getHasActiveMedia();

    boolean getHasAnyMedia();

    List<MediaSessionModel> getSessions();

    boolean getShouldScrollToFirst();

    void hide(InstanceId instanceId, long j, boolean z);

    Flow isOnLockscreen();

    void seek(InstanceId instanceId, long j);

    void setIsGutsVisible(boolean z);
}
