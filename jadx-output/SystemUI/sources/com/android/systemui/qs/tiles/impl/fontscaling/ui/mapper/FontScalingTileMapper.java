package com.android.systemui.qs.tiles.impl.fontscaling.ui.mapper;

import android.content.res.Resources;
import com.android.systemui.R;
import com.android.systemui.common.shared.model.ContentDescription;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.qs.tiles.base.shared.model.QSTileConfig;
import com.android.systemui.qs.tiles.base.shared.model.QSTileState;
import com.android.systemui.qs.tiles.base.shared.model.QSTileUIConfig;
import com.android.systemui.qs.tiles.base.ui.model.QSTileDataToStateMapper;
import com.android.systemui.qs.tiles.impl.fontscaling.domain.model.FontScalingTileModel;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.collections.SetsKt__SetsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class FontScalingTileMapper implements QSTileDataToStateMapper {
    private final Resources resources;
    private final Resources.Theme theme;

    /* renamed from: $r8$lambda$xFNaGopZ8Mhuh5K4Sy-_622ez8s, reason: not valid java name */
    public static Unit m6534$r8$lambda$xFNaGopZ8Mhuh5K4Sy_622ez8s(FontScalingTileMapper fontScalingTileMapper, QSTileState.Builder builder) {
        builder.setIcon(new Icon.Loaded(fontScalingTileMapper.resources.getDrawable(R.drawable.ic_qs_font_scaling, fontScalingTileMapper.theme), (ContentDescription) null, Integer.valueOf(R.drawable.ic_qs_font_scaling), 8));
        builder.setContentDescription(builder.getLabel());
        builder.setActivationState(QSTileState.ActivationState.ACTIVE);
        builder.setSideViewIcon(QSTileState.SideViewIcon.Chevron.INSTANCE);
        builder.setSupportedActions(SetsKt__SetsKt.setOf((Object[]) new QSTileState.UserAction[]{QSTileState.UserAction.CLICK, QSTileState.UserAction.LONG_CLICK}));
        return Unit.INSTANCE;
    }

    public FontScalingTileMapper(Resources resources, Resources.Theme theme) {
        this.resources = resources;
        this.theme = theme;
    }

    @Override // com.android.systemui.qs.tiles.base.ui.model.QSTileDataToStateMapper
    public QSTileState map(QSTileConfig qSTileConfig, FontScalingTileModel fontScalingTileModel) {
        QSTileState.Companion companion = QSTileState.Companion;
        Resources resources = this.resources;
        Resources.Theme theme = this.theme;
        QSTileUIConfig uiConfig = qSTileConfig.getUiConfig();
        FontScalingTileMapper$$ExternalSyntheticLambda0 fontScalingTileMapper$$ExternalSyntheticLambda0 = new FontScalingTileMapper$$ExternalSyntheticLambda0();
        fontScalingTileMapper$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        return companion.build(resources, theme, uiConfig, fontScalingTileMapper$$ExternalSyntheticLambda0);
    }
}
