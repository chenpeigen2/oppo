package com.oplus.systemui.qs.res.data.repository;

import android.content.Context;
import com.android.systemui.R;
import com.android.systemui.user.domain.interactor.SelectedUserInteractor;
import com.android.systemui.util.settings.SecureSettings;
import com.oplus.systemui.qs.base.util.QsColorUtil;
import com.oplusos.systemui.common.feature.FlavorTwoFeatureOption;
import com.oplusos.systemui.common.util.OnePlusQsColorUtil;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class QSColorfulIconRepository {
    public static final Companion Companion = new Companion();
    private static final String KEY = "qs_tile_colorful_config";
    private static final String TAG = "QSColorfulIconRepository";
    private static final String TWO_TONE_KEY = "oos_theme_customization_two_tone";
    private final StateFlow accentColor;
    private final StateFlow colorfulIconAvailable;
    private final Context context;
    private final CoroutineScope scope;
    private final SecureSettings secureSettings;
    private final StateFlow tintTileIconEnable;
    private final StateFlow twoToneThemeEnabled;

    public QSColorfulIconRepository(Context context, CoroutineScope coroutineScope, SecureSettings secureSettings, SelectedUserInteractor selectedUserInteractor, QSConfigurationRepository qSConfigurationRepository) {
        this.context = context;
        this.scope = coroutineScope;
        this.secureSettings = secureSettings;
        Flow flowFlowOf = QsColorUtil.INSTANCE.getWallpaperBlurDisable() ? FlowKt.flowOf(Boolean.FALSE) : FlowKt.transformLatest(selectedUserInteractor.getSelectedUser(), new QSColorfulIconRepository$special$$inlined$flatMapLatest$1(this, null));
        CoroutineScope settingsScope = secureSettings.getSettingsScope();
        SharingStarted.Companion companion = SharingStarted.Companion;
        SharingStarted sharingStartedWhileSubscribed$default = SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3);
        Boolean bool = Boolean.FALSE;
        this.colorfulIconAvailable = FlowKt.stateIn(flowFlowOf, settingsScope, sharingStartedWhileSubscribed$default, bool);
        this.accentColor = FlowKt.asStateFlow(StateFlowKt.MutableStateFlow(Integer.valueOf(Companion.getColorfulIconAccentColor(context))));
        this.tintTileIconEnable = FlowKt.stateIn(FlowKt.mapLatest(qSConfigurationRepository.getConfiguration(), new QSColorfulIconRepository$tintTileIconEnable$1(this, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), Boolean.TRUE);
        FlavorTwoFeatureOption.INSTANCE.getClass();
        this.twoToneThemeEnabled = FlowKt.stateIn(!FlavorTwoFeatureOption.isFlavorTwoDeviceExp() ? FlowKt.flowOf(bool) : FlowKt.transformLatest(selectedUserInteractor.getSelectedUser(), new QSColorfulIconRepository$special$$inlined$flatMapLatest$2(this, null)), secureSettings.getSettingsScope(), SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), bool);
    }

    public static final boolean access$isColorfulIconSettingEnabled(QSColorfulIconRepository qSColorfulIconRepository, int i) {
        return qSColorfulIconRepository.secureSettings.getIntForUser(KEY, 0, i) == 0;
    }

    public static final int getColorfulIconAccentColor(Context context) {
        return Companion.getColorfulIconAccentColor(context);
    }

    public static final int getSepActiveIconColor(Context context, boolean z) {
        return Companion.getSepActiveIconColor(context, z);
    }

    public static final int getSepThemeActiveIconColor(Context context, boolean z) {
        return Companion.getSepThemeActiveIconColor(context, z);
    }

    public static final int getSepThreeStageInactiveIconColor(Context context, boolean z) {
        return Companion.getSepThreeStageInactiveIconColor(context, z);
    }

    public static final int getSepTwoToneAccentColor(Context context, boolean z) {
        return Companion.getSepTwoToneAccentColor(context, z);
    }

    public static final int getSepUnavailableIconColor(Context context, boolean z) {
        return Companion.getSepUnavailableIconColor(context, z);
    }

    public static final int getStdActiveIconColor(Context context, boolean z) {
        return Companion.getStdActiveIconColor(context, z);
    }

    public static final int getStdInactiveIconColor(Context context) {
        return Companion.getStdInactiveIconColor(context);
    }

    public static final int getStdInactiveIconDarkColor(Context context) {
        return Companion.getStdInactiveIconDarkColor(context);
    }

    public static final int getStdTwoToneAccentColor(Context context, boolean z) {
        return Companion.getStdTwoToneAccentColor(context, z);
    }

    public static final int getStdUnavailableIconColor(Context context) {
        return Companion.getStdUnavailableIconColor(context);
    }

    public static final int getStdUnavailableIconDarkColor(Context context) {
        return Companion.getStdUnavailableIconDarkColor(context);
    }

    public static final boolean isTintIconAllowed(Context context) {
        return Companion.isTintIconAllowed(context);
    }

    public final StateFlow getAccentColor() {
        return this.accentColor;
    }

    public final StateFlow getColorfulIconAvailable() {
        return this.colorfulIconAvailable;
    }

    public final StateFlow getTintTileIconEnable() {
        return this.tintTileIconEnable;
    }

    public final StateFlow getTwoToneThemeEnabled() {
        return this.twoToneThemeEnabled;
    }

    public static final int getSepThreeStageInactiveIconColor(Context context, boolean z, boolean z2) {
        return Companion.getSepThreeStageInactiveIconColor(context, z, z2);
    }

    public static final int getSepUnavailableIconColor(Context context, boolean z, boolean z2) {
        return Companion.getSepUnavailableIconColor(context, z, z2);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final int getColorfulIconAccentColor(Context context) {
            return context.getColor(R.color.status_bar_qs_tile_accent_color_default_separate);
        }

        public final int getSepActiveIconColor(Context context, boolean z) {
            FlavorTwoFeatureOption.INSTANCE.getClass();
            return !FlavorTwoFeatureOption.isFlavorTwoDeviceExp() ? QsColorUtil.QS_ICON_INACTIVE_DARK_COLOR : OnePlusQsColorUtil.INSTANCE.getEnableTwoToneTheme() ? z ? context.getColor(R.color.status_bar_qs_tile_icon_color_active) : context.getColor(R.color.oneplus_qs_tile_icon_feature_color_active) : context.getColor(R.color.status_bar_qs_tile_icon_color_active_default);
        }

        public final int getSepThemeActiveIconColor(Context context, boolean z) {
            FlavorTwoFeatureOption.INSTANCE.getClass();
            return (FlavorTwoFeatureOption.isFlavorTwoDeviceExp() && OnePlusQsColorUtil.INSTANCE.getEnableTwoToneTheme()) ? z ? context.getColor(R.color.status_bar_qs_tile_icon_color_active) : context.getColor(R.color.oneplus_qs_tile_icon_feature_color_active) : context.getColor(R.color.status_bar_qs_tile_icon_color_active);
        }

        public final int getSepThreeStageInactiveIconColor(Context context, boolean z, boolean z2) {
            return z2 ? z ? QsColorUtil.QS_ICON_INACTIVE_DARK_COLOR : QsColorUtil.BRIGHTNESS_ICON_BG_LIGHT_COLOR : context.getColor(R.color.qs_three_stage_icon_default_color);
        }

        public final int getSepTwoToneAccentColor(Context context, boolean z) {
            return z ? context.getColor(R.color.oneplus_two_tone_bright_accent_color) : context.getColor(R.color.oneplus_two_tone_separate_bright_accent_color);
        }

        public final int getSepUnavailableIconColor(Context context, boolean z, boolean z2) {
            return (!z2 || z) ? context.getColor(R.color.qs_sep_view_unavailable_color) : context.getColor(R.color.status_bar_qs_tile_icon_color_unavailable_default);
        }

        public final int getStdActiveIconColor(Context context, boolean z) {
            return OnePlusQsColorUtil.INSTANCE.getEnableTwoToneTheme() ? z ? context.getColor(R.color.oneplus_two_tone_std_tile_icon_color_active_low_gaussian) : context.getColor(R.color.oneplus_qs_tile_icon_feature_color_active) : context.getColor(R.color.status_bar_qs_tile_icon_color_active);
        }

        public final int getStdInactiveIconColor(Context context) {
            return context.getColor(R.color.status_bar_qs_tile_icon_color_inactive);
        }

        public final int getStdInactiveIconDarkColor(Context context) {
            return context.getColor(R.color.status_bar_qs_tile_icon_color_inactive_night);
        }

        public final int getStdTwoToneAccentColor(Context context, boolean z) {
            return z ? context.getColor(R.color.oneplus_two_tone_std_bright_accent_color_low_gaussian) : context.getColor(R.color.oneplus_two_tone_std_bright_accent_color);
        }

        public final int getStdUnavailableIconColor(Context context) {
            return context.getColor(R.color.status_bar_qs_tile_icon_color_unavailable);
        }

        public final int getStdUnavailableIconDarkColor(Context context) {
            return context.getColor(R.color.status_bar_qs_tile_icon_color_unavailable_night);
        }

        public final boolean isTintIconAllowed(Context context) {
            return context.getResources().getBoolean(R.bool.status_bar_qs_icon_tint_color);
        }

        public final int getSepThreeStageInactiveIconColor(Context context, boolean z) {
            return getSepThreeStageInactiveIconColor(context, z, QsColorUtil.INSTANCE.getWallpaperBlurDisable());
        }

        public final int getSepUnavailableIconColor(Context context, boolean z) {
            return getSepUnavailableIconColor(context, z, QsColorUtil.INSTANCE.getWallpaperBlurDisable());
        }
    }
}
