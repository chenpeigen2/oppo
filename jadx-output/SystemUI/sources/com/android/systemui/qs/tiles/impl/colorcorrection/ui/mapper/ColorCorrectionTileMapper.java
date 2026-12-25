package com.android.systemui.qs.tiles.impl.colorcorrection.ui.mapper;

import android.content.res.Resources;
import com.android.systemui.R;
import com.android.systemui.common.shared.model.ContentDescription;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.qs.tiles.base.shared.model.QSTileConfig;
import com.android.systemui.qs.tiles.base.shared.model.QSTileState;
import com.android.systemui.qs.tiles.base.shared.model.QSTileUIConfig;
import com.android.systemui.qs.tiles.base.ui.model.QSTileDataToStateMapper;
import com.android.systemui.qs.tiles.impl.colorcorrection.domain.model.ColorCorrectionTileModel;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.collections.SetsKt__SetsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ColorCorrectionTileMapper implements QSTileDataToStateMapper {
    private final Resources resources;
    private final Resources.Theme theme;

    /* renamed from: $r8$lambda$sYL32TmYmz-xTomHAlAd-TmTsG0, reason: not valid java name */
    public static Unit m6532$r8$lambda$sYL32TmYmzxTomHAlAdTmTsG0(ColorCorrectionTileMapper colorCorrectionTileMapper, boolean z, QSTileState.Builder builder) throws Resources.NotFoundException {
        colorCorrectionTileMapper.resources.getStringArray(R.array.tile_states_color_correction);
        builder.setIcon(new Icon.Loaded(colorCorrectionTileMapper.resources.getDrawable(R.drawable.ic_qs_color_correction, colorCorrectionTileMapper.theme), (ContentDescription) null, Integer.valueOf(R.drawable.ic_qs_color_correction), 8));
        if (z) {
            builder.setActivationState(QSTileState.ActivationState.ACTIVE);
        } else {
            builder.setActivationState(QSTileState.ActivationState.INACTIVE);
        }
        builder.setContentDescription(builder.getLabel());
        builder.setSupportedActions(SetsKt__SetsKt.setOf((Object[]) new QSTileState.UserAction[]{QSTileState.UserAction.CLICK, QSTileState.UserAction.LONG_CLICK}));
        return Unit.INSTANCE;
    }

    public ColorCorrectionTileMapper(Resources resources, Resources.Theme theme) {
        this.resources = resources;
        this.theme = theme;
    }

    @Override // com.android.systemui.qs.tiles.base.ui.model.QSTileDataToStateMapper
    public final /* synthetic */ QSTileState map(QSTileConfig qSTileConfig, Object obj) {
        return m6533mapNnrEQ84(qSTileConfig, ((ColorCorrectionTileModel) obj).isEnabled);
    }

    /* renamed from: map-NnrEQ84, reason: not valid java name */
    public QSTileState m6533mapNnrEQ84(QSTileConfig qSTileConfig, boolean z) {
        QSTileState.Companion companion = QSTileState.Companion;
        Resources resources = this.resources;
        Resources.Theme theme = this.theme;
        QSTileUIConfig uiConfig = qSTileConfig.getUiConfig();
        ColorCorrectionTileMapper$$ExternalSyntheticLambda0 colorCorrectionTileMapper$$ExternalSyntheticLambda0 = new ColorCorrectionTileMapper$$ExternalSyntheticLambda0();
        colorCorrectionTileMapper$$ExternalSyntheticLambda0.f$0 = this;
        colorCorrectionTileMapper$$ExternalSyntheticLambda0.f$1 = z;
        VarHandle.storeStoreFence();
        return companion.build(resources, theme, uiConfig, colorCorrectionTileMapper$$ExternalSyntheticLambda0);
    }
}
