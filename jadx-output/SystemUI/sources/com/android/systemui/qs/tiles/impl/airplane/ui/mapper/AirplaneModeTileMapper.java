package com.android.systemui.qs.tiles.impl.airplane.ui.mapper;

import android.content.res.Resources;
import com.android.systemui.R;
import com.android.systemui.common.shared.model.ContentDescription;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.qs.tiles.base.shared.model.QSTileConfig;
import com.android.systemui.qs.tiles.base.shared.model.QSTileState;
import com.android.systemui.qs.tiles.base.shared.model.QSTileUIConfig;
import com.android.systemui.qs.tiles.base.ui.model.QSTileDataToStateMapper;
import com.android.systemui.qs.tiles.impl.airplane.domain.model.AirplaneModeTileModel;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.collections.SetsKt__SetsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class AirplaneModeTileMapper implements QSTileDataToStateMapper {
    private final Resources resources;
    private final Resources.Theme theme;

    /* renamed from: $r8$lambda$aGg2XB1FzWQyKcwq0Gi1keQ-27M, reason: not valid java name */
    public static Unit m6530$r8$lambda$aGg2XB1FzWQyKcwq0Gi1keQ27M(boolean z, AirplaneModeTileMapper airplaneModeTileMapper, QSTileState.Builder builder) {
        int i = z ? R.drawable.qs_airplane_icon_on : R.drawable.qs_airplane_icon_off;
        builder.setIcon(new Icon.Loaded(airplaneModeTileMapper.resources.getDrawable(i, airplaneModeTileMapper.theme), (ContentDescription) null, Integer.valueOf(i), 8));
        if (z) {
            builder.setActivationState(QSTileState.ActivationState.ACTIVE);
        } else {
            builder.setActivationState(QSTileState.ActivationState.INACTIVE);
        }
        builder.setContentDescription(builder.getLabel());
        builder.setSupportedActions(SetsKt__SetsKt.setOf((Object[]) new QSTileState.UserAction[]{QSTileState.UserAction.CLICK, QSTileState.UserAction.LONG_CLICK}));
        return Unit.INSTANCE;
    }

    public AirplaneModeTileMapper(Resources resources, Resources.Theme theme) {
        this.resources = resources;
        this.theme = theme;
    }

    public final Resources.Theme getTheme() {
        return this.theme;
    }

    @Override // com.android.systemui.qs.tiles.base.ui.model.QSTileDataToStateMapper
    public final /* synthetic */ QSTileState map(QSTileConfig qSTileConfig, Object obj) {
        return m6531mapDI9wGRM(qSTileConfig, ((AirplaneModeTileModel) obj).isEnabled);
    }

    /* renamed from: map-DI9wGRM, reason: not valid java name */
    public QSTileState m6531mapDI9wGRM(QSTileConfig qSTileConfig, boolean z) {
        QSTileState.Companion companion = QSTileState.Companion;
        Resources resources = this.resources;
        Resources.Theme theme = this.theme;
        QSTileUIConfig uiConfig = qSTileConfig.getUiConfig();
        AirplaneModeTileMapper$$ExternalSyntheticLambda0 airplaneModeTileMapper$$ExternalSyntheticLambda0 = new AirplaneModeTileMapper$$ExternalSyntheticLambda0();
        airplaneModeTileMapper$$ExternalSyntheticLambda0.f$0 = z;
        airplaneModeTileMapper$$ExternalSyntheticLambda0.f$1 = this;
        VarHandle.storeStoreFence();
        return companion.build(resources, theme, uiConfig, airplaneModeTileMapper$$ExternalSyntheticLambda0);
    }
}
