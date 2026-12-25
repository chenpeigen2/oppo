package com.android.systemui.qs.tiles.impl.inversion.ui.mapper;

import android.content.res.Resources;
import com.android.systemui.R;
import com.android.systemui.common.shared.model.ContentDescription;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.qs.tiles.base.shared.model.QSTileConfig;
import com.android.systemui.qs.tiles.base.shared.model.QSTileState;
import com.android.systemui.qs.tiles.base.shared.model.QSTileUIConfig;
import com.android.systemui.qs.tiles.base.ui.model.QSTileDataToStateMapper;
import com.android.systemui.qs.tiles.impl.inversion.domain.model.ColorInversionTileModel;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.collections.SetsKt__SetsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ColorInversionTileMapper implements QSTileDataToStateMapper {
    private final Resources resources;
    private final Resources.Theme theme;

    public static Unit $r8$lambda$vkOW2_Q4246fcp9dUvka6KCjcDA(boolean z, ColorInversionTileMapper colorInversionTileMapper, QSTileState.Builder builder) {
        int i;
        if (z) {
            builder.setActivationState(QSTileState.ActivationState.ACTIVE);
            i = R.drawable.qs_invert_colors_icon_on;
        } else {
            builder.setActivationState(QSTileState.ActivationState.INACTIVE);
            i = R.drawable.qs_invert_colors_icon_off;
        }
        builder.setIcon(new Icon.Loaded(colorInversionTileMapper.resources.getDrawable(i, colorInversionTileMapper.theme), (ContentDescription) null, Integer.valueOf(i), 8));
        builder.setContentDescription(builder.getLabel());
        builder.setSupportedActions(SetsKt__SetsKt.setOf((Object[]) new QSTileState.UserAction[]{QSTileState.UserAction.CLICK, QSTileState.UserAction.LONG_CLICK}));
        return Unit.INSTANCE;
    }

    public ColorInversionTileMapper(Resources resources, Resources.Theme theme) {
        this.resources = resources;
        this.theme = theme;
    }

    @Override // com.android.systemui.qs.tiles.base.ui.model.QSTileDataToStateMapper
    public final /* synthetic */ QSTileState map(QSTileConfig qSTileConfig, Object obj) {
        return m6535mapczLMXLg(qSTileConfig, ((ColorInversionTileModel) obj).isEnabled);
    }

    /* renamed from: map-czLMXLg, reason: not valid java name */
    public QSTileState m6535mapczLMXLg(QSTileConfig qSTileConfig, boolean z) {
        QSTileState.Companion companion = QSTileState.Companion;
        Resources resources = this.resources;
        Resources.Theme theme = this.theme;
        QSTileUIConfig uiConfig = qSTileConfig.getUiConfig();
        ColorInversionTileMapper$$ExternalSyntheticLambda0 colorInversionTileMapper$$ExternalSyntheticLambda0 = new ColorInversionTileMapper$$ExternalSyntheticLambda0();
        colorInversionTileMapper$$ExternalSyntheticLambda0.f$0 = z;
        colorInversionTileMapper$$ExternalSyntheticLambda0.f$1 = this;
        VarHandle.storeStoreFence();
        return companion.build(resources, theme, uiConfig, colorInversionTileMapper$$ExternalSyntheticLambda0);
    }
}
