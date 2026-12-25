package com.android.systemui.qs.tiles.impl.uimodenight.ui.mapper;

import android.content.res.Resources;
import android.text.TextUtils;
import com.android.systemui.R;
import com.android.systemui.common.shared.model.ContentDescription;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.qs.tiles.base.shared.model.QSTileConfig;
import com.android.systemui.qs.tiles.base.shared.model.QSTileState;
import com.android.systemui.qs.tiles.base.shared.model.QSTileUIConfig;
import com.android.systemui.qs.tiles.base.ui.model.QSTileDataToStateMapper;
import com.android.systemui.qs.tiles.impl.uimodenight.domain.interactor.model.UiModeNightTileModel;
import java.lang.invoke.VarHandle;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import kotlin.Unit;
import kotlin.collections.SetsKt__SetsJVMKt;
import kotlin.collections.SetsKt__SetsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class UiModeNightTileMapper implements QSTileDataToStateMapper {
    public static final Companion Companion = new Companion();
    private static final DateTimeFormatter formatter12Hour = DateTimeFormatter.ofPattern("hh:mm a");
    private static final DateTimeFormatter formatter24Hour = DateTimeFormatter.ofPattern("HH:mm");
    private final Resources resources;
    private final Resources.Theme theme;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final DateTimeFormatter getFormatter12Hour() {
            return UiModeNightTileMapper.formatter12Hour;
        }

        public final DateTimeFormatter getFormatter24Hour() {
            return UiModeNightTileMapper.formatter24Hour;
        }
    }

    /* renamed from: $r8$lambda$t7hZMAyHMes_1e1--jgKotfL5zQ, reason: not valid java name */
    public static Unit m6545$r8$lambda$t7hZMAyHMes_1e1jgKotfL5zQ(UiModeNightTileModel uiModeNightTileModel, UiModeNightTileMapper uiModeNightTileMapper, QSTileState.Builder builder) {
        boolean z = uiModeNightTileModel.isPowerSave;
        boolean z2 = uiModeNightTileModel.isNightMode;
        if (z) {
            builder.setSecondaryLabel(uiModeNightTileMapper.resources.getString(R.string.quick_settings_dark_mode_secondary_label_battery_saver));
        } else if (uiModeNightTileModel.getUiMode() == 0 && uiModeNightTileModel.isLocationEnabled) {
            builder.setSecondaryLabel(uiModeNightTileMapper.resources.getString(z2 ? R.string.quick_settings_dark_mode_secondary_label_until_sunrise : R.string.quick_settings_dark_mode_secondary_label_on_at_sunset));
        } else if (uiModeNightTileModel.getUiMode() != 3) {
            builder.setSecondaryLabel(null);
        } else if (uiModeNightTileModel.getNightModeCustomType() == 0) {
            LocalTime customNightModeEnd = z2 ? uiModeNightTileModel.getCustomNightModeEnd() : uiModeNightTileModel.getCustomNightModeStart();
            builder.setSecondaryLabel(uiModeNightTileMapper.resources.getString(z2 ? R.string.quick_settings_dark_mode_secondary_label_until : R.string.quick_settings_dark_mode_secondary_label_on_at, (uiModeNightTileModel.is24HourFormat ? formatter24Hour : formatter12Hour).format(customNightModeEnd)));
        } else if (uiModeNightTileModel.getNightModeCustomType() == 1) {
            builder.setSecondaryLabel(uiModeNightTileMapper.resources.getString(z2 ? R.string.quick_settings_dark_mode_secondary_label_until_bedtime_ends : R.string.quick_settings_dark_mode_secondary_label_on_at_bedtime));
        } else {
            builder.setSecondaryLabel(null);
        }
        builder.setContentDescription(TextUtils.isEmpty(builder.getSecondaryLabel()) ? builder.getLabel() : TextUtils.concat(builder.getLabel(), ", ", builder.getSecondaryLabel()));
        if (uiModeNightTileModel.isPowerSave) {
            builder.setActivationState(QSTileState.ActivationState.UNAVAILABLE);
        } else {
            builder.setActivationState(z2 ? QSTileState.ActivationState.ACTIVE : QSTileState.ActivationState.INACTIVE);
        }
        int i = builder.getActivationState() == QSTileState.ActivationState.ACTIVE ? R.drawable.qs_light_dark_theme_icon_on : R.drawable.qs_light_dark_theme_icon_off;
        builder.setIcon(new Icon.Loaded(uiModeNightTileMapper.resources.getDrawable(i, uiModeNightTileMapper.theme), (ContentDescription) null, Integer.valueOf(i), 8));
        builder.setSupportedActions(builder.getActivationState() == QSTileState.ActivationState.UNAVAILABLE ? SetsKt__SetsJVMKt.setOf(QSTileState.UserAction.LONG_CLICK) : SetsKt__SetsKt.setOf((Object[]) new QSTileState.UserAction[]{QSTileState.UserAction.CLICK, QSTileState.UserAction.LONG_CLICK}));
        return Unit.INSTANCE;
    }

    public UiModeNightTileMapper(Resources resources, Resources.Theme theme) {
        this.resources = resources;
        this.theme = theme;
    }

    @Override // com.android.systemui.qs.tiles.base.ui.model.QSTileDataToStateMapper
    public QSTileState map(QSTileConfig qSTileConfig, UiModeNightTileModel uiModeNightTileModel) {
        QSTileState.Companion companion = QSTileState.Companion;
        Resources resources = this.resources;
        Resources.Theme theme = this.theme;
        QSTileUIConfig uiConfig = qSTileConfig.getUiConfig();
        UiModeNightTileMapper$$ExternalSyntheticLambda0 uiModeNightTileMapper$$ExternalSyntheticLambda0 = new UiModeNightTileMapper$$ExternalSyntheticLambda0();
        uiModeNightTileMapper$$ExternalSyntheticLambda0.f$0 = uiModeNightTileModel;
        uiModeNightTileMapper$$ExternalSyntheticLambda0.f$1 = this;
        VarHandle.storeStoreFence();
        return companion.build(resources, theme, uiConfig, uiModeNightTileMapper$$ExternalSyntheticLambda0);
    }
}
