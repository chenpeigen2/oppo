package com.android.systemui.qs.tiles.impl.cell.ui.mapper;

import android.content.res.Resources;
import com.android.systemui.R;
import com.android.systemui.common.shared.model.ContentDescription;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.qs.tiles.base.shared.model.QSTileConfig;
import com.android.systemui.qs.tiles.base.shared.model.QSTileState;
import com.android.systemui.qs.tiles.base.shared.model.QSTileUIConfig;
import com.android.systemui.qs.tiles.base.ui.model.QSTileDataToStateMapper;
import com.android.systemui.qs.tiles.impl.cell.domain.model.MobileDataTileModel;
import java.lang.invoke.VarHandle;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.SetsKt__SetsJVMKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class MobileDataTileMapper implements QSTileDataToStateMapper {
    private final Resources resources;
    private final Resources.Theme theme;

    public static Unit $r8$lambda$_gyQlrdV8BHjnYmJrAXRVGqQSIk(MobileDataTileMapper mobileDataTileMapper, MobileDataTileModel mobileDataTileModel, QSTileState.Builder builder) {
        builder.setContentDescription(mobileDataTileMapper.resources.getString(R.string.quick_settings_cellular_detail_title));
        boolean z = mobileDataTileModel.isSimActive;
        int i = R.drawable.ic_cell_off;
        if (!z) {
            builder.setSecondaryLabel(mobileDataTileMapper.resources.getString(R.string.tile_unavailable));
            builder.setActivationState(QSTileState.ActivationState.UNAVAILABLE);
        } else if (mobileDataTileModel.isEnabled) {
            builder.setActivationState(QSTileState.ActivationState.ACTIVE);
            builder.setSecondaryLabel(mobileDataTileModel.getSecondaryLabel());
            i = R.drawable.ic_cell_on;
        } else {
            builder.setActivationState(QSTileState.ActivationState.INACTIVE);
            builder.setSecondaryLabel(null);
        }
        builder.setIcon(new Icon.Loaded(mobileDataTileMapper.resources.getDrawable(i, mobileDataTileMapper.theme), (ContentDescription) null, Integer.valueOf(i), 8));
        Set setCreateSetBuilder = SetsKt__SetsJVMKt.createSetBuilder();
        setCreateSetBuilder.add(QSTileState.UserAction.CLICK);
        setCreateSetBuilder.add(QSTileState.UserAction.LONG_CLICK);
        if (mobileDataTileModel.isSimActive) {
            setCreateSetBuilder.add(QSTileState.UserAction.TOGGLE_CLICK);
        }
        builder.setSupportedActions(SetsKt__SetsJVMKt.build(setCreateSetBuilder));
        return Unit.INSTANCE;
    }

    public MobileDataTileMapper(Resources resources, Resources.Theme theme) {
        this.resources = resources;
        this.theme = theme;
    }

    @Override // com.android.systemui.qs.tiles.base.ui.model.QSTileDataToStateMapper
    public QSTileState map(QSTileConfig qSTileConfig, MobileDataTileModel mobileDataTileModel) {
        QSTileState.Companion companion = QSTileState.Companion;
        Resources resources = this.resources;
        Resources.Theme theme = this.theme;
        QSTileUIConfig uiConfig = qSTileConfig.getUiConfig();
        MobileDataTileMapper$$ExternalSyntheticLambda0 mobileDataTileMapper$$ExternalSyntheticLambda0 = new MobileDataTileMapper$$ExternalSyntheticLambda0();
        mobileDataTileMapper$$ExternalSyntheticLambda0.f$0 = this;
        mobileDataTileMapper$$ExternalSyntheticLambda0.f$1 = mobileDataTileModel;
        VarHandle.storeStoreFence();
        return companion.build(resources, theme, uiConfig, mobileDataTileMapper$$ExternalSyntheticLambda0);
    }
}
