package com.android.systemui.qs.tiles.impl.location.ui.mapper;

import android.content.res.Resources;
import com.android.systemui.R;
import com.android.systemui.common.shared.model.ContentDescription;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.qs.tiles.base.shared.model.QSTileConfig;
import com.android.systemui.qs.tiles.base.shared.model.QSTileState;
import com.android.systemui.qs.tiles.base.shared.model.QSTileUIConfig;
import com.android.systemui.qs.tiles.base.ui.model.QSTileDataToStateMapper;
import com.android.systemui.qs.tiles.impl.location.domain.model.LocationTileModel;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.collections.SetsKt__SetsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class LocationTileMapper implements QSTileDataToStateMapper {
    private final Resources resources;
    private final Resources.Theme theme;

    public static Unit $r8$lambda$NSSh89rhVFuNq8eYIw7VPCm1H8k(boolean z, LocationTileMapper locationTileMapper, QSTileState.Builder builder) {
        int i = z ? R.drawable.qs_location_icon_on : R.drawable.qs_location_icon_off;
        builder.setIcon(new Icon.Loaded(locationTileMapper.resources.getDrawable(i, locationTileMapper.theme), (ContentDescription) null, Integer.valueOf(i), 8));
        builder.setLabel(locationTileMapper.resources.getString(R.string.quick_settings_location_label));
        if (z) {
            builder.setActivationState(QSTileState.ActivationState.ACTIVE);
        } else {
            builder.setActivationState(QSTileState.ActivationState.INACTIVE);
        }
        builder.setContentDescription(builder.getLabel());
        builder.setSupportedActions(SetsKt__SetsKt.setOf((Object[]) new QSTileState.UserAction[]{QSTileState.UserAction.CLICK, QSTileState.UserAction.LONG_CLICK}));
        return Unit.INSTANCE;
    }

    public LocationTileMapper(Resources resources, Resources.Theme theme) {
        this.resources = resources;
        this.theme = theme;
    }

    @Override // com.android.systemui.qs.tiles.base.ui.model.QSTileDataToStateMapper
    public final /* synthetic */ QSTileState map(QSTileConfig qSTileConfig, Object obj) {
        return m6538map8ub76aY(qSTileConfig, ((LocationTileModel) obj).isEnabled);
    }

    /* renamed from: map-8ub76aY, reason: not valid java name */
    public QSTileState m6538map8ub76aY(QSTileConfig qSTileConfig, boolean z) {
        QSTileState.Companion companion = QSTileState.Companion;
        Resources resources = this.resources;
        Resources.Theme theme = this.theme;
        QSTileUIConfig uiConfig = qSTileConfig.getUiConfig();
        LocationTileMapper$$ExternalSyntheticLambda0 locationTileMapper$$ExternalSyntheticLambda0 = new LocationTileMapper$$ExternalSyntheticLambda0();
        locationTileMapper$$ExternalSyntheticLambda0.f$0 = z;
        locationTileMapper$$ExternalSyntheticLambda0.f$1 = this;
        VarHandle.storeStoreFence();
        return companion.build(resources, theme, uiConfig, locationTileMapper$$ExternalSyntheticLambda0);
    }
}
