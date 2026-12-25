package com.android.systemui.qs.tiles.impl.modes.ui;

import android.content.res.Resources;
import android.widget.Switch;
import com.android.systemui.R;
import com.android.systemui.common.shared.model.ContentDescription;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.qs.tiles.base.shared.model.QSTileConfig;
import com.android.systemui.qs.tiles.base.shared.model.QSTileState;
import com.android.systemui.qs.tiles.base.shared.model.QSTileUIConfig;
import com.android.systemui.qs.tiles.base.ui.model.QSTileDataToStateMapper;
import com.android.systemui.qs.tiles.impl.modes.domain.model.ModesDndTileModel;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Reflection;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ModesDndTileMapper implements QSTileDataToStateMapper {
    private final Resources resources;
    private final Resources.Theme theme;

    /* renamed from: $r8$lambda$4L0oBQ-eLh476QxcgnPUjgNVLDk, reason: not valid java name */
    public static Unit m6539$r8$lambda$4L0oBQeLh476QxcgnPUjgNVLDk(ModesDndTileModel modesDndTileModel, ModesDndTileMapper modesDndTileMapper, QSTileState.Builder builder) {
        int i = modesDndTileModel.isActivated ? R.drawable.qs_dnd_icon_on : R.drawable.qs_dnd_icon_off;
        builder.setIcon(new Icon.Loaded(modesDndTileMapper.resources.getDrawable(i, modesDndTileMapper.theme), (ContentDescription) null, Integer.valueOf(i), 8));
        builder.setActivationState(modesDndTileModel.isActivated ? QSTileState.ActivationState.ACTIVE : QSTileState.ActivationState.INACTIVE);
        builder.setLabel(modesDndTileMapper.resources.getString(R.string.quick_settings_dnd_label));
        builder.setSecondaryLabel(modesDndTileModel.getExtraStatus());
        builder.setContentDescription(builder.getLabel());
        builder.setStateDescription(modesDndTileModel.getExtraStatus());
        builder.setSupportedActions(SetsKt__SetsKt.setOf((Object[]) new QSTileState.UserAction[]{QSTileState.UserAction.CLICK, QSTileState.UserAction.LONG_CLICK}));
        builder.setExpandedAccessibilityClass(Reflection.getOrCreateKotlinClass(Switch.class));
        return Unit.INSTANCE;
    }

    public ModesDndTileMapper(Resources resources, Resources.Theme theme) {
        this.resources = resources;
        this.theme = theme;
    }

    public final Resources.Theme getTheme() {
        return this.theme;
    }

    @Override // com.android.systemui.qs.tiles.base.ui.model.QSTileDataToStateMapper
    public QSTileState map(QSTileConfig qSTileConfig, ModesDndTileModel modesDndTileModel) {
        QSTileState.Companion companion = QSTileState.Companion;
        Resources resources = this.resources;
        Resources.Theme theme = this.theme;
        QSTileUIConfig uiConfig = qSTileConfig.getUiConfig();
        ModesDndTileMapper$$ExternalSyntheticLambda0 modesDndTileMapper$$ExternalSyntheticLambda0 = new ModesDndTileMapper$$ExternalSyntheticLambda0();
        modesDndTileMapper$$ExternalSyntheticLambda0.f$0 = modesDndTileModel;
        modesDndTileMapper$$ExternalSyntheticLambda0.f$1 = this;
        VarHandle.storeStoreFence();
        return companion.build(resources, theme, uiConfig, modesDndTileMapper$$ExternalSyntheticLambda0);
    }
}
