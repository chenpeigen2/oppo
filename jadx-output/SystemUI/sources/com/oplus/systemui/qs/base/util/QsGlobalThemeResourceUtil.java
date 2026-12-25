package com.oplus.systemui.qs.base.util;

import android.content.Context;
import com.android.systemui.R;
import com.oplus.systemui.qs.base.res.BaseQSResPool;
import com.oplus.systemui.qs.base.res.util.QSConstant;
import com.oplus.util.OplusContextUtil;
import com.oplusos.systemui.common.feature.FlavorTwoFeatureOption;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class QsGlobalThemeResourceUtil {
    public static final QsGlobalThemeResourceUtil INSTANCE = new QsGlobalThemeResourceUtil();

    public static final int getDefaultAccentColor() {
        FlavorTwoFeatureOption.INSTANCE.getClass();
        return FlavorTwoFeatureOption.isFlavorTwoDeviceExp() ? R.color.status_bar_qs_tile_accent_color_default_one_plus_ext : R.color.status_bar_qs_tile_accent_color_default;
    }

    public static final int getDetailTileBgActiveColor() {
        return R.color.qs_detail_tile_bg_active;
    }

    public static final int getDetailTileBgInactiveColor() {
        return R.color.status_bar_qs_detail_bg;
    }

    public static final int getDetailTileIconActiveColor(Context context) {
        return context.getColor(R.color.qs_detail_tile_icon_active);
    }

    public static final int getDetailTileIconInactiveColor(Context context) {
        return OplusContextUtil.getAttrColor(context.getApplicationContext(), R.attr.couiColorLabelPrimary);
    }

    public static final int getDetailTileIconUnavailableColor(Context context) {
        return QSConstant.setColorAlpha(getDetailTileIconInactiveColor(context));
    }

    public static final int getHighlightBgActiveDrawable() {
        return R.drawable.status_bar_qs_highlighttile_bg_active;
    }

    public static final int getHighlightBgInactiveDrawable() {
        return R.drawable.status_bar_qs_highlighttile_bg_inactive;
    }

    public static final int getMediaPanelDrawable() {
        return R.drawable.status_bar_qs_media_bg_inactive;
    }

    public static final int getPrivacyAppNameColor() {
        return BaseQSResPool.globalThemeApplied() ? R.color.status_bar_qs_highlight_tile_label_color : R.color.qs_sep_view_inactive_color;
    }

    public static final int getTileBgActiveDrawable() {
        return R.drawable.status_bar_qs_tile_bg_active;
    }

    public static final int getTileBgInactiveDrawable() {
        return R.drawable.status_bar_qs_tile_bg_inactive;
    }
}
