package com.android.systemui.qs.tiles.impl.modes.ui.mapper;

import android.content.res.Resources;
import android.widget.Button;
import com.android.systemui.R;
import com.android.systemui.qs.tiles.base.shared.model.QSTileConfig;
import com.android.systemui.qs.tiles.base.shared.model.QSTileState;
import com.android.systemui.qs.tiles.base.shared.model.QSTileUIConfig;
import com.android.systemui.qs.tiles.base.ui.model.QSTileDataToStateMapper;
import com.android.systemui.qs.tiles.impl.modes.domain.model.ModesTileModel;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Reflection;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ModesTileMapper implements QSTileDataToStateMapper {
    private final Resources resources;
    private final Resources.Theme theme;

    public static Unit $r8$lambda$J6YfJN2WftVyQLDaUBzaOtDQrr8(ModesTileModel modesTileModel, ModesTileMapper modesTileMapper, QSTileState.Builder builder) {
        builder.setIcon(modesTileModel.getIcon());
        builder.setActivationState(modesTileModel.isActivated ? QSTileState.ActivationState.ACTIVE : QSTileState.ActivationState.INACTIVE);
        Resources resources = modesTileMapper.resources;
        builder.setLabel(modesTileModel.getActiveModes().size() >= 2 ? resources.getString(R.string.zen_modes_multiple_on_title, Integer.valueOf(modesTileModel.getActiveModes().size())) : modesTileModel.getActiveModes().size() == 1 ? ((ModesTileModel.ActiveMode) CollectionsKt___CollectionsKt.first((List) modesTileModel.getActiveModes())).getName() : resources.getString(R.string.quick_settings_modes_label));
        Resources resources2 = modesTileMapper.resources;
        builder.setSecondaryLabel(modesTileModel.getActiveModes().size() >= 2 ? resources2.getString(R.string.zen_modes_multiple_on_status) : modesTileModel.getActiveModes().size() == 1 ? resources2.getString(R.string.zen_mode_on) : "");
        builder.setContentDescription(((Object) builder.getLabel()) + ". " + ((Object) builder.getSecondaryLabel()));
        builder.setSupportedActions(SetsKt__SetsKt.setOf((Object[]) new QSTileState.UserAction[]{QSTileState.UserAction.CLICK, QSTileState.UserAction.LONG_CLICK, QSTileState.UserAction.TOGGLE_CLICK}));
        builder.setSideViewIcon(QSTileState.SideViewIcon.Chevron.INSTANCE);
        builder.setExpandedAccessibilityClass(Reflection.getOrCreateKotlinClass(Button.class));
        return Unit.INSTANCE;
    }

    public ModesTileMapper(Resources resources, Resources.Theme theme) {
        this.resources = resources;
        this.theme = theme;
    }

    public final Resources.Theme getTheme() {
        return this.theme;
    }

    @Override // com.android.systemui.qs.tiles.base.ui.model.QSTileDataToStateMapper
    public QSTileState map(QSTileConfig qSTileConfig, ModesTileModel modesTileModel) {
        QSTileState.Companion companion = QSTileState.Companion;
        Resources resources = this.resources;
        Resources.Theme theme = this.theme;
        QSTileUIConfig uiConfig = qSTileConfig.getUiConfig();
        ModesTileMapper$$ExternalSyntheticLambda0 modesTileMapper$$ExternalSyntheticLambda0 = new ModesTileMapper$$ExternalSyntheticLambda0();
        modesTileMapper$$ExternalSyntheticLambda0.f$0 = modesTileModel;
        modesTileMapper$$ExternalSyntheticLambda0.f$1 = this;
        VarHandle.storeStoreFence();
        return companion.build(resources, theme, uiConfig, modesTileMapper$$ExternalSyntheticLambda0);
    }
}
