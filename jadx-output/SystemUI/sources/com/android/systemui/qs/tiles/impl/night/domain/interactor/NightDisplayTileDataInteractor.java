package com.android.systemui.qs.tiles.impl.night.domain.interactor;

import android.content.Context;
import android.hardware.display.ColorDisplayManager;
import android.os.UserHandle;
import com.android.systemui.accessibility.data.repository.NightDisplayRepository;
import com.android.systemui.qs.tiles.base.domain.interactor.QSTileDataInteractor;
import com.android.systemui.qs.tiles.impl.night.domain.model.NightDisplayTileModel;
import com.android.systemui.util.time.DateFormatUtil;
import java.lang.invoke.VarHandle;
import java.time.LocalTime;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class NightDisplayTileDataInteractor implements QSTileDataInteractor {
    private final Context context;
    private final DateFormatUtil dateFormatUtil;
    private final NightDisplayRepository nightDisplayRepository;

    public NightDisplayTileDataInteractor(Context context, DateFormatUtil dateFormatUtil, NightDisplayRepository nightDisplayRepository) {
        this.context = context;
        this.dateFormatUtil = dateFormatUtil;
        this.nightDisplayRepository = nightDisplayRepository;
    }

    public static final NightDisplayTileModel access$generateModel(NightDisplayTileDataInteractor nightDisplayTileDataInteractor, int i, boolean z, LocalTime localTime, LocalTime localTime2, boolean z2, boolean z3) {
        return i != 1 ? i != 2 ? new NightDisplayTileModel.AutoModeOff(z, z2) : new NightDisplayTileModel.AutoModeTwilight(z, z2, z3) : new NightDisplayTileModel.AutoModeCustom(z, z2, localTime, localTime2, nightDisplayTileDataInteractor.dateFormatUtil.is24HourFormat());
    }

    @Override // com.android.systemui.qs.tiles.base.domain.interactor.QSTileDataInteractor, com.android.systemui.qs.tiles.base.domain.interactor.QSTileAvailabilityInteractor
    public Flow availability(UserHandle userHandle) {
        return FlowKt.flowOf(Boolean.valueOf(ColorDisplayManager.isNightDisplayAvailable(this.context)));
    }

    @Override // com.android.systemui.qs.tiles.base.domain.interactor.QSTileDataInteractor
    public Flow tileData(UserHandle userHandle, Flow flow) {
        Flow flowNightDisplayState = this.nightDisplayRepository.nightDisplayState(userHandle);
        NightDisplayTileDataInteractor$tileData$$inlined$map$1 nightDisplayTileDataInteractor$tileData$$inlined$map$1 = new NightDisplayTileDataInteractor$tileData$$inlined$map$1();
        nightDisplayTileDataInteractor$tileData$$inlined$map$1.$this_unsafeTransform$inlined = flowNightDisplayState;
        nightDisplayTileDataInteractor$tileData$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        return nightDisplayTileDataInteractor$tileData$$inlined$map$1;
    }
}
