package com.android.systemui.qs.tiles.impl.sensorprivacy.ui.mapper;

import android.content.res.Resources;
import com.android.systemui.R;
import com.android.systemui.common.shared.model.ContentDescription;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.qs.tiles.base.shared.model.QSTileConfig;
import com.android.systemui.qs.tiles.base.shared.model.QSTileState;
import com.android.systemui.qs.tiles.base.shared.model.QSTileUIConfig;
import com.android.systemui.qs.tiles.base.ui.model.QSTileDataToStateMapper;
import com.android.systemui.qs.tiles.impl.sensorprivacy.domain.model.SensorPrivacyToggleTileModel;
import com.android.systemui.qs.tiles.impl.sensorprivacy.ui.model.SensorPrivacyTileResources;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.collections.SetsKt__SetsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class SensorPrivacyToggleTileMapper implements QSTileDataToStateMapper {
    private final Resources resources;
    private final SensorPrivacyTileResources sensorPrivacyTileResources;
    private final Resources.Theme theme;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public interface Factory {
        SensorPrivacyToggleTileMapper create(SensorPrivacyTileResources sensorPrivacyTileResources);
    }

    public static Unit $r8$lambda$gyDTTM0OI4MTYB5EHWLQbmOjl14(SensorPrivacyToggleTileMapper sensorPrivacyToggleTileMapper, boolean z, QSTileState.Builder builder) {
        builder.setLabel(sensorPrivacyToggleTileMapper.resources.getString(sensorPrivacyToggleTileMapper.sensorPrivacyTileResources.getTileLabelRes()));
        builder.setContentDescription(builder.getLabel());
        builder.setSupportedActions(SetsKt__SetsKt.setOf((Object[]) new QSTileState.UserAction[]{QSTileState.UserAction.CLICK, QSTileState.UserAction.LONG_CLICK}));
        int iconRes = sensorPrivacyToggleTileMapper.sensorPrivacyTileResources.getIconRes(z);
        builder.setIcon(new Icon.Loaded(sensorPrivacyToggleTileMapper.resources.getDrawable(iconRes, sensorPrivacyToggleTileMapper.theme), (ContentDescription) null, Integer.valueOf(iconRes), 8));
        builder.setSideViewIcon(QSTileState.SideViewIcon.None.INSTANCE);
        if (z) {
            builder.setActivationState(QSTileState.ActivationState.INACTIVE);
            builder.setSecondaryLabel(sensorPrivacyToggleTileMapper.resources.getString(R.string.quick_settings_camera_mic_blocked));
        } else {
            builder.setActivationState(QSTileState.ActivationState.ACTIVE);
            builder.setSecondaryLabel(sensorPrivacyToggleTileMapper.resources.getString(R.string.quick_settings_camera_mic_available));
        }
        return Unit.INSTANCE;
    }

    public SensorPrivacyToggleTileMapper(Resources resources, Resources.Theme theme, SensorPrivacyTileResources sensorPrivacyTileResources) {
        this.resources = resources;
        this.theme = theme;
        this.sensorPrivacyTileResources = sensorPrivacyTileResources;
    }

    @Override // com.android.systemui.qs.tiles.base.ui.model.QSTileDataToStateMapper
    public final /* synthetic */ QSTileState map(QSTileConfig qSTileConfig, Object obj) {
        return m6544map3sIJOlY(qSTileConfig, ((SensorPrivacyToggleTileModel) obj).isBlocked);
    }

    /* renamed from: map-3sIJOlY, reason: not valid java name */
    public QSTileState m6544map3sIJOlY(QSTileConfig qSTileConfig, boolean z) {
        QSTileState.Companion companion = QSTileState.Companion;
        Resources resources = this.resources;
        Resources.Theme theme = this.theme;
        QSTileUIConfig uiConfig = qSTileConfig.getUiConfig();
        SensorPrivacyToggleTileMapper$$ExternalSyntheticLambda0 sensorPrivacyToggleTileMapper$$ExternalSyntheticLambda0 = new SensorPrivacyToggleTileMapper$$ExternalSyntheticLambda0();
        sensorPrivacyToggleTileMapper$$ExternalSyntheticLambda0.f$0 = this;
        sensorPrivacyToggleTileMapper$$ExternalSyntheticLambda0.f$1 = z;
        VarHandle.storeStoreFence();
        return companion.build(resources, theme, uiConfig, sensorPrivacyToggleTileMapper$$ExternalSyntheticLambda0);
    }
}
