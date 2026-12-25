package com.android.systemui.qs.tiles.impl.hearingdevices.ui.mapper;

import android.content.res.Resources;
import com.android.systemui.R;
import com.android.systemui.common.shared.model.ContentDescription;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.qs.tiles.base.shared.model.QSTileConfig;
import com.android.systemui.qs.tiles.base.shared.model.QSTileState;
import com.android.systemui.qs.tiles.base.shared.model.QSTileUIConfig;
import com.android.systemui.qs.tiles.base.ui.model.QSTileDataToStateMapper;
import com.android.systemui.qs.tiles.impl.hearingdevices.domain.model.HearingDevicesTileModel;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.collections.SetsKt__SetsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class HearingDevicesTileMapper implements QSTileDataToStateMapper {
    private final Resources resources;
    private final Resources.Theme theme;

    public static Unit $r8$lambda$tFx_i8AjVkStZlQUNvuffggWGhk(HearingDevicesTileMapper hearingDevicesTileMapper, HearingDevicesTileModel hearingDevicesTileModel, QSTileState.Builder builder) {
        builder.setLabel(hearingDevicesTileMapper.resources.getString(R.string.quick_settings_hearing_devices_label));
        builder.setIcon(new Icon.Loaded(hearingDevicesTileMapper.resources.getDrawable(R.drawable.qs_hearing_devices_icon, hearingDevicesTileMapper.theme), (ContentDescription) null, Integer.valueOf(R.drawable.qs_hearing_devices_icon), 8));
        builder.setSideViewIcon(QSTileState.SideViewIcon.Chevron.INSTANCE);
        builder.setContentDescription(builder.getLabel());
        if (hearingDevicesTileModel.isAnyActiveHearingDevice) {
            builder.setActivationState(QSTileState.ActivationState.ACTIVE);
            builder.setSecondaryLabel(hearingDevicesTileMapper.resources.getString(R.string.quick_settings_hearing_devices_connected));
        } else if (hearingDevicesTileModel.isAnyPairedHearingDevice) {
            builder.setActivationState(QSTileState.ActivationState.INACTIVE);
            builder.setSecondaryLabel(hearingDevicesTileMapper.resources.getString(R.string.quick_settings_hearing_devices_disconnected));
        } else {
            builder.setActivationState(QSTileState.ActivationState.INACTIVE);
            builder.setSecondaryLabel("");
        }
        builder.setSupportedActions(SetsKt__SetsKt.setOf((Object[]) new QSTileState.UserAction[]{QSTileState.UserAction.CLICK, QSTileState.UserAction.LONG_CLICK}));
        return Unit.INSTANCE;
    }

    public HearingDevicesTileMapper(Resources resources, Resources.Theme theme) {
        this.resources = resources;
        this.theme = theme;
    }

    @Override // com.android.systemui.qs.tiles.base.ui.model.QSTileDataToStateMapper
    public QSTileState map(QSTileConfig qSTileConfig, HearingDevicesTileModel hearingDevicesTileModel) {
        QSTileState.Companion companion = QSTileState.Companion;
        Resources resources = this.resources;
        Resources.Theme theme = this.theme;
        QSTileUIConfig uiConfig = qSTileConfig.getUiConfig();
        HearingDevicesTileMapper$$ExternalSyntheticLambda0 hearingDevicesTileMapper$$ExternalSyntheticLambda0 = new HearingDevicesTileMapper$$ExternalSyntheticLambda0();
        hearingDevicesTileMapper$$ExternalSyntheticLambda0.f$0 = this;
        hearingDevicesTileMapper$$ExternalSyntheticLambda0.f$1 = hearingDevicesTileModel;
        VarHandle.storeStoreFence();
        return companion.build(resources, theme, uiConfig, hearingDevicesTileMapper$$ExternalSyntheticLambda0);
    }
}
