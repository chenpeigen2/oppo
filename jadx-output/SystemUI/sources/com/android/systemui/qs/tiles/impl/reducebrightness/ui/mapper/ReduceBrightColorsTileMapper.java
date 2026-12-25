package com.android.systemui.qs.tiles.impl.reducebrightness.ui.mapper;

import android.content.res.Resources;
import com.android.systemui.R;
import com.android.systemui.common.shared.model.ContentDescription;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.qs.tiles.base.shared.model.QSTileConfig;
import com.android.systemui.qs.tiles.base.shared.model.QSTileState;
import com.android.systemui.qs.tiles.base.shared.model.QSTileUIConfig;
import com.android.systemui.qs.tiles.base.ui.model.QSTileDataToStateMapper;
import com.android.systemui.qs.tiles.impl.reducebrightness.domain.model.ReduceBrightColorsTileModel;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.collections.SetsKt__SetsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ReduceBrightColorsTileMapper implements QSTileDataToStateMapper {
    private final Resources resources;
    private final Resources.Theme theme;

    public static Unit $r8$lambda$p0igyZ35p5cWkewJhDow760dvfc(boolean z, ReduceBrightColorsTileMapper reduceBrightColorsTileMapper, QSTileState.Builder builder) {
        int i;
        if (z) {
            builder.setActivationState(QSTileState.ActivationState.ACTIVE);
            i = R.drawable.qs_extra_dim_icon_on;
        } else {
            builder.setActivationState(QSTileState.ActivationState.INACTIVE);
            i = R.drawable.qs_extra_dim_icon_off;
        }
        builder.setIcon(new Icon.Loaded(reduceBrightColorsTileMapper.resources.getDrawable(i, reduceBrightColorsTileMapper.theme), (ContentDescription) null, Integer.valueOf(i), 8));
        builder.setLabel(reduceBrightColorsTileMapper.resources.getString(android.R.string.usb_unsupported_audio_accessory_title));
        builder.setContentDescription(builder.getLabel());
        builder.setSupportedActions(SetsKt__SetsKt.setOf((Object[]) new QSTileState.UserAction[]{QSTileState.UserAction.CLICK, QSTileState.UserAction.LONG_CLICK}));
        return Unit.INSTANCE;
    }

    public ReduceBrightColorsTileMapper(Resources resources, Resources.Theme theme) {
        this.resources = resources;
        this.theme = theme;
    }

    @Override // com.android.systemui.qs.tiles.base.ui.model.QSTileDataToStateMapper
    public final /* synthetic */ QSTileState map(QSTileConfig qSTileConfig, Object obj) {
        return m6542mapMAgAf8s(qSTileConfig, ((ReduceBrightColorsTileModel) obj).isEnabled);
    }

    /* renamed from: map-MAgAf8s, reason: not valid java name */
    public QSTileState m6542mapMAgAf8s(QSTileConfig qSTileConfig, boolean z) {
        QSTileState.Companion companion = QSTileState.Companion;
        Resources resources = this.resources;
        Resources.Theme theme = this.theme;
        QSTileUIConfig uiConfig = qSTileConfig.getUiConfig();
        ReduceBrightColorsTileMapper$$ExternalSyntheticLambda0 reduceBrightColorsTileMapper$$ExternalSyntheticLambda0 = new ReduceBrightColorsTileMapper$$ExternalSyntheticLambda0();
        reduceBrightColorsTileMapper$$ExternalSyntheticLambda0.f$0 = z;
        reduceBrightColorsTileMapper$$ExternalSyntheticLambda0.f$1 = this;
        VarHandle.storeStoreFence();
        return companion.build(resources, theme, uiConfig, reduceBrightColorsTileMapper$$ExternalSyntheticLambda0);
    }
}
