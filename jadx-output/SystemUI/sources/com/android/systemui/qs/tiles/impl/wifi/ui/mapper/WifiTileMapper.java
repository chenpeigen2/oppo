package com.android.systemui.qs.tiles.impl.wifi.ui.mapper;

import android.content.Context;
import android.content.res.Resources;
import android.widget.Switch;
import com.android.systemui.R;
import com.android.systemui.common.shared.model.ContentDescription;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.qs.tiles.base.shared.model.QSTileConfig;
import com.android.systemui.qs.tiles.base.shared.model.QSTileState;
import com.android.systemui.qs.tiles.base.shared.model.QSTileUIConfig;
import com.android.systemui.qs.tiles.base.ui.model.QSTileDataToStateMapper;
import com.android.systemui.qs.tiles.impl.wifi.domain.model.WifiTileModel;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Reflection;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class WifiTileMapper implements QSTileDataToStateMapper {
    private final Context context;
    private final Resources resources;
    private final Resources.Theme theme;

    public static Unit $r8$lambda$l2M88J0inWh39v4RT1zMrbKIjSU(WifiTileMapper wifiTileMapper, WifiTileModel wifiTileModel, QSTileState.Builder builder) {
        builder.setLabel(wifiTileMapper.resources.getString(R.string.quick_settings_wifi_label));
        builder.setExpandedAccessibilityClass(Reflection.getOrCreateKotlinClass(Switch.class));
        builder.setSecondaryLabel(wifiTileModel.getSecondaryLabel() != null ? wifiTileModel.getSecondaryLabel() : null);
        builder.setStateDescription(builder.getSecondaryLabel());
        builder.setContentDescription(((Object) builder.getLabel()) + "," + ((Object) builder.getSecondaryLabel()));
        builder.setIcon(new Icon.Loaded(wifiTileMapper.resources.getDrawable(wifiTileModel.getIcon().getResId(), wifiTileMapper.theme), (ContentDescription) null, Integer.valueOf(wifiTileModel.getIcon().getResId()), 8));
        builder.setActivationState(wifiTileModel instanceof WifiTileModel.Active ? QSTileState.ActivationState.ACTIVE : QSTileState.ActivationState.INACTIVE);
        builder.setSupportedActions(SetsKt__SetsKt.setOf((Object[]) new QSTileState.UserAction[]{QSTileState.UserAction.CLICK, QSTileState.UserAction.LONG_CLICK, QSTileState.UserAction.TOGGLE_CLICK}));
        return Unit.INSTANCE;
    }

    public WifiTileMapper(Resources resources, Resources.Theme theme, Context context) {
        this.resources = resources;
        this.theme = theme;
        this.context = context;
    }

    @Override // com.android.systemui.qs.tiles.base.ui.model.QSTileDataToStateMapper
    public QSTileState map(QSTileConfig qSTileConfig, WifiTileModel wifiTileModel) {
        QSTileState.Companion companion = QSTileState.Companion;
        Resources resources = this.resources;
        Resources.Theme theme = this.theme;
        QSTileUIConfig uiConfig = qSTileConfig.getUiConfig();
        WifiTileMapper$$ExternalSyntheticLambda0 wifiTileMapper$$ExternalSyntheticLambda0 = new WifiTileMapper$$ExternalSyntheticLambda0();
        wifiTileMapper$$ExternalSyntheticLambda0.f$0 = this;
        wifiTileMapper$$ExternalSyntheticLambda0.f$1 = wifiTileModel;
        VarHandle.storeStoreFence();
        return companion.build(resources, theme, uiConfig, wifiTileMapper$$ExternalSyntheticLambda0);
    }
}
