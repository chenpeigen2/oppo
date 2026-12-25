package com.android.systemui.qs.tiles.impl.screenrecord.domain.ui.mapper;

import android.content.res.Resources;
import android.text.TextUtils;
import com.android.systemui.R;
import com.android.systemui.common.shared.model.ContentDescription;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.qs.tiles.base.shared.model.QSTileConfig;
import com.android.systemui.qs.tiles.base.shared.model.QSTileState;
import com.android.systemui.qs.tiles.base.shared.model.QSTileUIConfig;
import com.android.systemui.qs.tiles.base.ui.model.QSTileDataToStateMapper;
import com.android.systemui.qs.tiles.impl.screenrecord.domain.model.ScreenRecordTileModel;
import com.android.systemui.screenrecord.data.model.ScreenRecordModel;
import java.lang.invoke.VarHandle;
import java.util.Arrays;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.Unit;
import kotlin.collections.SetsKt__SetsJVMKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ScreenRecordTileMapper implements QSTileDataToStateMapper {
    private final Resources resources;
    private final Resources.Theme theme;

    public static Unit $r8$lambda$oEQX1VL96YZqiKn7SM0jfc5td2c(ScreenRecordTileMapper screenRecordTileMapper, ScreenRecordTileModel screenRecordTileModel, QSTileState.Builder builder) throws Resources.NotFoundException {
        boolean z = screenRecordTileModel.isLargeScreenRecordingEnabled;
        Resources resources = screenRecordTileMapper.resources;
        builder.setLabel(z ? resources.getString(R.string.quick_settings_screen_capture_label) : resources.getString(R.string.quick_settings_screen_record_label));
        builder.setSupportedActions(SetsKt__SetsJVMKt.setOf(QSTileState.UserAction.CLICK));
        ScreenRecordModel screenRecordModel = screenRecordTileModel.getScreenRecordModel();
        boolean z2 = screenRecordModel instanceof ScreenRecordModel.Recording;
        int i = R.drawable.qs_screen_record_icon_on;
        if (z2) {
            builder.setActivationState(QSTileState.ActivationState.ACTIVE);
            builder.setSideViewIcon(QSTileState.SideViewIcon.None.INSTANCE);
            builder.setSecondaryLabel(screenRecordTileMapper.resources.getString(R.string.quick_settings_screen_record_stop));
        } else if (screenRecordModel instanceof ScreenRecordModel.Starting) {
            builder.setActivationState(QSTileState.ActivationState.ACTIVE);
            long countdownSeconds = ((ScreenRecordModel.Starting) screenRecordModel).getCountdownSeconds();
            builder.setSideViewIcon(QSTileState.SideViewIcon.None.INSTANCE);
            builder.setSecondaryLabel(String.format("%d...", Arrays.copyOf(new Object[]{Long.valueOf(countdownSeconds)}, 1)));
        } else {
            if (!(screenRecordModel instanceof ScreenRecordModel.DoingNothing)) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            builder.setActivationState(QSTileState.ActivationState.INACTIVE);
            builder.setSideViewIcon(QSTileState.SideViewIcon.Chevron.INSTANCE);
            String string = screenRecordTileMapper.resources.getString(R.string.quick_settings_screen_record_start);
            if (screenRecordTileModel.isLargeScreenRecordingEnabled) {
                string = null;
            }
            builder.setSecondaryLabel(string);
            i = R.drawable.qs_screen_record_icon_off;
        }
        builder.setIcon(new Icon.Loaded(screenRecordTileMapper.resources.getDrawable(i, screenRecordTileMapper.theme), (ContentDescription) null, Integer.valueOf(i), 8));
        builder.setContentDescription(TextUtils.isEmpty(builder.getSecondaryLabel()) ? builder.getLabel() : TextUtils.concat(builder.getLabel(), ", ", builder.getSecondaryLabel()));
        return Unit.INSTANCE;
    }

    public ScreenRecordTileMapper(Resources resources, Resources.Theme theme) {
        this.resources = resources;
        this.theme = theme;
    }

    @Override // com.android.systemui.qs.tiles.base.ui.model.QSTileDataToStateMapper
    public QSTileState map(QSTileConfig qSTileConfig, ScreenRecordTileModel screenRecordTileModel) {
        QSTileState.Companion companion = QSTileState.Companion;
        Resources resources = this.resources;
        Resources.Theme theme = this.theme;
        QSTileUIConfig uiConfig = qSTileConfig.getUiConfig();
        ScreenRecordTileMapper$$ExternalSyntheticLambda0 screenRecordTileMapper$$ExternalSyntheticLambda0 = new ScreenRecordTileMapper$$ExternalSyntheticLambda0();
        screenRecordTileMapper$$ExternalSyntheticLambda0.f$0 = this;
        screenRecordTileMapper$$ExternalSyntheticLambda0.f$1 = screenRecordTileModel;
        VarHandle.storeStoreFence();
        return companion.build(resources, theme, uiConfig, screenRecordTileMapper$$ExternalSyntheticLambda0);
    }
}
