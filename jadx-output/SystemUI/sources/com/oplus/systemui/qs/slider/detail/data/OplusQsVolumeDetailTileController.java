package com.oplus.systemui.qs.slider.detail.data;

import java.lang.invoke.VarHandle;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusQsVolumeDetailTileController {
    public static final Companion Companion = new Companion();
    private static final String TAG = "OplusQsVolumeDetailTileController";
    private final CoroutineScope backgroundScope;
    private final StateFlow connectedMediaDevice;
    private final OplusQsVolumeDetailTileController$earCallback$1 earCallback;
    private final EarphoneController earphoneController;
    private final OplusQsLocalMediaDeviceRepository localMediaDeviceRepository;
    private final OplusQsSliderDetailTileRepository tileRepository;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public OplusQsVolumeDetailTileController(EarphoneController earphoneController, OplusQsLocalMediaDeviceRepository oplusQsLocalMediaDeviceRepository, OplusQsSliderDetailTileRepository oplusQsSliderDetailTileRepository, CoroutineScope coroutineScope) {
        this.earphoneController = earphoneController;
        this.localMediaDeviceRepository = oplusQsLocalMediaDeviceRepository;
        this.tileRepository = oplusQsSliderDetailTileRepository;
        this.backgroundScope = coroutineScope;
        OplusQsVolumeDetailTileController$earCallback$1 oplusQsVolumeDetailTileController$earCallback$1 = new OplusQsVolumeDetailTileController$earCallback$1();
        oplusQsVolumeDetailTileController$earCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.earCallback = oplusQsVolumeDetailTileController$earCallback$1;
        this.connectedMediaDevice = oplusQsLocalMediaDeviceRepository.getConnectedMediaDevice();
        oplusQsLocalMediaDeviceRepository.startCollectMediaDevice();
        BuildersKt.launch$default(coroutineScope, null, null, new OplusQsVolumeDetailTileController$collectEarAvailableState$1(this, null), 3);
    }

    public final StateFlow getConnectedMediaDevice() {
        return this.connectedMediaDevice;
    }
}
