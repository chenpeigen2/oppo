package com.android.systemui.qs.tiles.impl.battery.domain.interactor;

import android.content.Intent;
import com.android.systemui.qs.tiles.base.domain.actions.QSTileIntentUserInputHandler;
import com.android.systemui.qs.tiles.base.domain.interactor.QSTileUserActionInteractor;
import com.android.systemui.qs.tiles.base.domain.model.QSTileInput;
import com.android.systemui.qs.tiles.base.shared.model.QSTileUserAction;
import com.android.systemui.qs.tiles.impl.battery.domain.model.BatterySaverTileModel;
import com.android.systemui.statusbar.policy.BatteryController;
import com.android.systemui.statusbar.policy.BatteryControllerImpl;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class BatterySaverTileUserActionInteractor implements QSTileUserActionInteractor {
    private final BatteryController batteryController;
    private final QSTileIntentUserInputHandler qsTileIntentUserActionHandler;

    public BatterySaverTileUserActionInteractor(QSTileIntentUserInputHandler qSTileIntentUserInputHandler, BatteryController batteryController) {
        this.qsTileIntentUserActionHandler = qSTileIntentUserInputHandler;
        this.batteryController = batteryController;
    }

    @Override // com.android.systemui.qs.tiles.base.domain.interactor.QSTileUserActionInteractor
    public Object handleInput(QSTileInput qSTileInput, Continuation continuation) {
        QSTileUserAction action = qSTileInput.getAction();
        if (action instanceof QSTileUserAction.Click) {
            if (!((BatterySaverTileModel.Standard) ((BatterySaverTileModel) qSTileInput.getData())).isPluggedIn) {
                ((BatteryControllerImpl) this.batteryController).setPowerSaveMode(((QSTileUserAction.Click) qSTileInput.getAction()).getExpandable(), !((BatterySaverTileModel.Standard) ((BatterySaverTileModel) qSTileInput.getData())).isPowerSaving);
            }
        } else if (action instanceof QSTileUserAction.LongClick) {
            this.qsTileIntentUserActionHandler.handle(((QSTileUserAction.LongClick) qSTileInput.getAction()).getExpandable(), new Intent("android.settings.BATTERY_SAVER_SETTINGS"), false);
        } else if (!(action instanceof QSTileUserAction.ToggleClick)) {
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
            return null;
        }
        return Unit.INSTANCE;
    }
}
