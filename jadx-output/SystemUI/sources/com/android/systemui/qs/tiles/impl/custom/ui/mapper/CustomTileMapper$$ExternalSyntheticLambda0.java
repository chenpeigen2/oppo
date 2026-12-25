package com.android.systemui.qs.tiles.impl.custom.ui.mapper;

import android.service.quicksettings.Tile;
import android.widget.Button;
import android.widget.Switch;
import com.android.systemui.qs.tiles.base.shared.model.QSTileState;
import com.android.systemui.qs.tiles.impl.custom.domain.model.CustomTileDataModel;
import com.android.systemui.qs.tiles.impl.custom.ui.mapper.CustomTileMapper;
import kotlin.Unit;
import kotlin.collections.SetsKt__SetsJVMKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Reflection;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class CustomTileMapper$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ CustomTileDataModel f$0;
    public /* synthetic */ CustomTileMapper.IconResult f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        CustomTileDataModel customTileDataModel = this.f$0;
        CustomTileMapper.IconResult iconResult = this.f$1;
        QSTileState.Builder builder = (QSTileState.Builder) obj;
        Tile tile = customTileDataModel.getTile();
        boolean z = customTileDataModel.isToggleable;
        int state = tile.getState();
        if (customTileDataModel.getHasPendingBind()) {
            state = 0;
        }
        builder.setIcon(iconResult.getIcon());
        builder.setActivationState(iconResult.getFailedToLoad() ? QSTileState.ActivationState.UNAVAILABLE : QSTileState.ActivationState.Companion.valueOf(state));
        CharSequence subtitle = customTileDataModel.getTile().getSubtitle();
        if (subtitle != null && subtitle.length() != 0) {
            builder.setSecondaryLabel(customTileDataModel.getTile().getSubtitle());
        }
        builder.setContentDescription(customTileDataModel.getTile().getContentDescription());
        builder.setStateDescription(customTileDataModel.getTile().getStateDescription());
        if (!z) {
            builder.setSideViewIcon(QSTileState.SideViewIcon.Chevron.INSTANCE);
        }
        builder.setSupportedActions(state == 0 ? SetsKt__SetsJVMKt.setOf(QSTileState.UserAction.LONG_CLICK) : SetsKt__SetsKt.setOf((Object[]) new QSTileState.UserAction[]{QSTileState.UserAction.CLICK, QSTileState.UserAction.LONG_CLICK}));
        builder.setExpandedAccessibilityClass(Reflection.getOrCreateKotlinClass(z ? Switch.class : Button.class));
        return Unit.INSTANCE;
    }
}
