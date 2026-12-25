package com.android.systemui.qs.tiles.impl.uimodenight.domain.interactor;

import com.android.systemui.statusbar.policy.BatteryControllerImpl;
import com.android.systemui.statusbar.policy.LocationControllerImpl;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class UiModeNightTileDataInteractor$tileData$1$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ UiModeNightTileDataInteractor f$0;
    public /* synthetic */ UiModeNightTileDataInteractor$tileData$1$configurationCallback$1 f$1;
    public /* synthetic */ UiModeNightTileDataInteractor$tileData$1$batteryCallback$1 f$2;
    public /* synthetic */ UiModeNightTileDataInteractor$tileData$1$locationCallback$1 f$3;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        UiModeNightTileDataInteractor uiModeNightTileDataInteractor = this.f$0;
        UiModeNightTileDataInteractor$tileData$1$configurationCallback$1 uiModeNightTileDataInteractor$tileData$1$configurationCallback$1 = this.f$1;
        UiModeNightTileDataInteractor$tileData$1$batteryCallback$1 uiModeNightTileDataInteractor$tileData$1$batteryCallback$1 = this.f$2;
        UiModeNightTileDataInteractor$tileData$1$locationCallback$1 uiModeNightTileDataInteractor$tileData$1$locationCallback$1 = this.f$3;
        uiModeNightTileDataInteractor.configurationController.removeCallback(uiModeNightTileDataInteractor$tileData$1$configurationCallback$1);
        ((BatteryControllerImpl) uiModeNightTileDataInteractor.batteryController).removeCallback(uiModeNightTileDataInteractor$tileData$1$batteryCallback$1);
        ((LocationControllerImpl) uiModeNightTileDataInteractor.locationController).removeCallback(uiModeNightTileDataInteractor$tileData$1$locationCallback$1);
        return Unit.INSTANCE;
    }
}
