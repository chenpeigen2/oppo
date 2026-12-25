package com.android.systemui.qs.tiles.impl.onehanded.ui.mapper;

import android.content.res.Resources;
import com.android.systemui.R;
import com.android.systemui.common.shared.model.ContentDescription;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.qs.tiles.base.shared.model.QSTileConfig;
import com.android.systemui.qs.tiles.base.shared.model.QSTileState;
import com.android.systemui.qs.tiles.base.shared.model.QSTileUIConfig;
import com.android.systemui.qs.tiles.base.ui.model.QSTileDataToStateMapper;
import com.android.systemui.qs.tiles.impl.onehanded.domain.model.OneHandedModeTileModel;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.collections.SetsKt__SetsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class OneHandedModeTileMapper implements QSTileDataToStateMapper {
    private final Resources resources;
    private final Resources.Theme theme;

    public static Unit $r8$lambda$g9_bFEwXjyMlrNAv_KNtnTLtNTk(OneHandedModeTileMapper oneHandedModeTileMapper, boolean z, QSTileState.Builder builder) {
        builder.setLabel(oneHandedModeTileMapper.resources.getString(R.string.quick_settings_onehanded_label));
        builder.setIcon(new Icon.Loaded(oneHandedModeTileMapper.resources.getDrawable(android.R.drawable.item_background_activated_holo_dark, oneHandedModeTileMapper.theme), (ContentDescription) null, Integer.valueOf(android.R.drawable.item_background_activated_holo_dark), 8));
        if (z) {
            builder.setActivationState(QSTileState.ActivationState.ACTIVE);
        } else {
            builder.setActivationState(QSTileState.ActivationState.INACTIVE);
        }
        builder.setSideViewIcon(QSTileState.SideViewIcon.None.INSTANCE);
        builder.setContentDescription(builder.getLabel());
        builder.setSupportedActions(SetsKt__SetsKt.setOf((Object[]) new QSTileState.UserAction[]{QSTileState.UserAction.CLICK, QSTileState.UserAction.LONG_CLICK}));
        return Unit.INSTANCE;
    }

    public OneHandedModeTileMapper(Resources resources, Resources.Theme theme) {
        this.resources = resources;
        this.theme = theme;
    }

    @Override // com.android.systemui.qs.tiles.base.ui.model.QSTileDataToStateMapper
    public final /* synthetic */ QSTileState map(QSTileConfig qSTileConfig, Object obj) {
        return m6541mapfwRgHcw(qSTileConfig, ((OneHandedModeTileModel) obj).isEnabled);
    }

    /* renamed from: map-fwRgHcw, reason: not valid java name */
    public QSTileState m6541mapfwRgHcw(QSTileConfig qSTileConfig, boolean z) {
        QSTileState.Companion companion = QSTileState.Companion;
        Resources resources = this.resources;
        Resources.Theme theme = this.theme;
        QSTileUIConfig uiConfig = qSTileConfig.getUiConfig();
        OneHandedModeTileMapper$$ExternalSyntheticLambda0 oneHandedModeTileMapper$$ExternalSyntheticLambda0 = new OneHandedModeTileMapper$$ExternalSyntheticLambda0();
        oneHandedModeTileMapper$$ExternalSyntheticLambda0.f$0 = this;
        oneHandedModeTileMapper$$ExternalSyntheticLambda0.f$1 = z;
        VarHandle.storeStoreFence();
        return companion.build(resources, theme, uiConfig, oneHandedModeTileMapper$$ExternalSyntheticLambda0);
    }
}
