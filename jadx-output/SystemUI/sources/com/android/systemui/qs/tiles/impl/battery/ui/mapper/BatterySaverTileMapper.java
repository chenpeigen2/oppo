package com.android.systemui.qs.tiles.impl.battery.ui.mapper;

import android.content.res.Resources;
import com.android.systemui.R;
import com.android.systemui.common.shared.model.ContentDescription;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.qs.tiles.base.shared.model.QSTileConfig;
import com.android.systemui.qs.tiles.base.shared.model.QSTileState;
import com.android.systemui.qs.tiles.base.shared.model.QSTileUIConfig;
import com.android.systemui.qs.tiles.base.ui.model.QSTileDataToStateMapper;
import com.android.systemui.qs.tiles.impl.battery.domain.model.BatterySaverTileModel;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.collections.SetsKt__SetsJVMKt;
import kotlin.collections.SetsKt__SetsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public class BatterySaverTileMapper implements QSTileDataToStateMapper {
    private final Resources resources;
    private final Resources.Theme theme;

    public static Unit $r8$lambda$bIezczmSznrliRWsiRRHLnxo3F0(BatterySaverTileMapper batterySaverTileMapper, BatterySaverTileModel batterySaverTileModel, QSTileState.Builder builder) {
        builder.setLabel(batterySaverTileMapper.resources.getString(R.string.battery_detail_switch_title));
        builder.setContentDescription(builder.getLabel());
        int i = ((BatterySaverTileModel.Standard) batterySaverTileModel).isPowerSaving ? R.drawable.qs_battery_saver_icon_on : R.drawable.qs_battery_saver_icon_off;
        builder.setIcon(new Icon.Loaded(batterySaverTileMapper.resources.getDrawable(i, batterySaverTileMapper.theme), (ContentDescription) null, Integer.valueOf(i), 8));
        builder.setSideViewIcon(QSTileState.SideViewIcon.None.INSTANCE);
        BatterySaverTileModel.Standard standard = (BatterySaverTileModel.Standard) batterySaverTileModel;
        if (standard.isPluggedIn) {
            builder.setActivationState(QSTileState.ActivationState.UNAVAILABLE);
            builder.setSupportedActions(SetsKt__SetsJVMKt.setOf(QSTileState.UserAction.LONG_CLICK));
            builder.setSecondaryLabel("");
        } else if (standard.isPowerSaving) {
            builder.setActivationState(QSTileState.ActivationState.ACTIVE);
            builder.setSupportedActions(SetsKt__SetsKt.setOf((Object[]) new QSTileState.UserAction[]{QSTileState.UserAction.CLICK, QSTileState.UserAction.LONG_CLICK}));
            builder.setSecondaryLabel("");
        } else {
            builder.setActivationState(QSTileState.ActivationState.INACTIVE);
            builder.setSupportedActions(SetsKt__SetsKt.setOf((Object[]) new QSTileState.UserAction[]{QSTileState.UserAction.CLICK, QSTileState.UserAction.LONG_CLICK}));
            builder.setSecondaryLabel("");
        }
        return Unit.INSTANCE;
    }

    public BatterySaverTileMapper(Resources resources, Resources.Theme theme) {
        this.resources = resources;
        this.theme = theme;
    }

    public final Resources getResources() {
        return this.resources;
    }

    @Override // com.android.systemui.qs.tiles.base.ui.model.QSTileDataToStateMapper
    public QSTileState map(QSTileConfig qSTileConfig, BatterySaverTileModel batterySaverTileModel) {
        QSTileState.Companion companion = QSTileState.Companion;
        Resources resources = this.resources;
        Resources.Theme theme = this.theme;
        QSTileUIConfig uiConfig = qSTileConfig.getUiConfig();
        BatterySaverTileMapper$$ExternalSyntheticLambda0 batterySaverTileMapper$$ExternalSyntheticLambda0 = new BatterySaverTileMapper$$ExternalSyntheticLambda0();
        batterySaverTileMapper$$ExternalSyntheticLambda0.f$0 = this;
        batterySaverTileMapper$$ExternalSyntheticLambda0.f$1 = batterySaverTileModel;
        VarHandle.storeStoreFence();
        return companion.build(resources, theme, uiConfig, batterySaverTileMapper$$ExternalSyntheticLambda0);
    }
}
