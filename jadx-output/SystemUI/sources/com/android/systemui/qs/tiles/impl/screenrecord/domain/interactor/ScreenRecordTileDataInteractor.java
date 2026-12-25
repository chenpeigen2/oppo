package com.android.systemui.qs.tiles.impl.screenrecord.domain.interactor;

import android.os.UserHandle;
import com.android.systemui.qs.tiles.base.domain.interactor.QSTileDataInteractor;
import com.android.systemui.screencapture.record.domain.interactor.ScreenCaptureRecordFeaturesInteractor;
import com.android.systemui.screenrecord.data.repository.ScreenRecordingServiceRepository;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ScreenRecordTileDataInteractor implements QSTileDataInteractor {
    private final ScreenCaptureRecordFeaturesInteractor screenCaptureRecordFeaturesInteractor;
    private final ScreenRecordingServiceRepository screenRecordRepository;

    public ScreenRecordTileDataInteractor(ScreenRecordingServiceRepository screenRecordingServiceRepository, ScreenCaptureRecordFeaturesInteractor screenCaptureRecordFeaturesInteractor) {
        this.screenRecordRepository = screenRecordingServiceRepository;
        this.screenCaptureRecordFeaturesInteractor = screenCaptureRecordFeaturesInteractor;
    }

    @Override // com.android.systemui.qs.tiles.base.domain.interactor.QSTileDataInteractor, com.android.systemui.qs.tiles.base.domain.interactor.QSTileAvailabilityInteractor
    public Flow availability(UserHandle userHandle) {
        return FlowKt.flowOf(Boolean.TRUE);
    }

    @Override // com.android.systemui.qs.tiles.base.domain.interactor.QSTileDataInteractor
    public Flow tileData(UserHandle userHandle, Flow flow) {
        Flow screenRecordState = this.screenRecordRepository.getScreenRecordState();
        ScreenRecordTileDataInteractor$tileData$$inlined$map$1 screenRecordTileDataInteractor$tileData$$inlined$map$1 = new ScreenRecordTileDataInteractor$tileData$$inlined$map$1();
        screenRecordTileDataInteractor$tileData$$inlined$map$1.$this_unsafeTransform$inlined = screenRecordState;
        screenRecordTileDataInteractor$tileData$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        return screenRecordTileDataInteractor$tileData$$inlined$map$1;
    }
}
