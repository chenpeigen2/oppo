package com.oplus.systemui.plugins.qs.customize.view.tile;

import android.content.Context;
import android.content.res.ColorStateList;
import com.android.systemui.R;
import com.android.systemui.plugins.qs.QSTile;
import com.oplus.systemui.qs.base.util.QsColorUtil;
import com.oplus.util.OplusDarkModeUtil;
import com.oplusos.systemui.common.util.ScrimUtil;
import kotlin.Pair;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusQSHighlightTileViewLabelColorManager implements IOplusQSTileViewLabelColorManager {
    public boolean disableTheme;
    private ColorStateList mColorLabelActive;
    private ColorStateList mColorLabelInActive;
    private ColorStateList mColorLabelUnavailable;
    private ColorStateList mColorSecondLabelActive;

    @Override // com.oplus.systemui.plugins.qs.customize.view.tile.IOplusQSTileViewLabelColorManager
    public final void disableTheme(boolean z) {
        this.disableTheme = z;
    }

    @Override // com.oplus.systemui.plugins.qs.customize.view.tile.IOplusQSTileViewLabelColorManager
    public Pair<ColorStateList, ColorStateList> getColorByTileState(Context context, QSTile.State state) {
        ColorStateList colorStateList;
        if (ScrimUtil.isWallpaperBlurDisable()) {
            Integer numValueOf = state != null ? Integer.valueOf(state.state) : null;
            ColorStateList colorStateList2 = ((numValueOf != null && numValueOf.intValue() == 0) || (numValueOf != null && numValueOf.intValue() == 101)) ? context.getColorStateList(R.color.status_bar_qs_highlight_tile_label_color_unavailable_default) : OplusDarkModeUtil.isNightMode(context) ? context.getColorStateList(R.color.qs_sep_highlight_view_active_color) : context.getColorStateList(R.color.status_bar_qs_highlight_tile_label_color_default);
            colorStateList2.getClass();
            return new Pair<>(colorStateList2, colorStateList2);
        }
        Integer numValueOf2 = state != null ? Integer.valueOf(state.state) : null;
        if ((numValueOf2 != null && numValueOf2.intValue() == 0) || (numValueOf2 != null && numValueOf2.intValue() == 101)) {
            ColorStateList colorStateList3 = QsColorUtil.isNeedUseDarkThemeColor(context, this.disableTheme) ? context.getColorStateList(R.color.qs_sep_view_disable_color) : this.mColorLabelUnavailable;
            return new Pair<>(colorStateList3, colorStateList3);
        }
        if (numValueOf2 != null && numValueOf2.intValue() == 2) {
            ColorStateList colorStateList4 = this.mColorLabelActive;
            if (QsColorUtil.isNeedUseDarkThemeColor(context, this.disableTheme)) {
                colorStateList4 = context.getColorStateList(R.color.qs_sep_highlight_view_active_color);
                colorStateList = context.getColorStateList(R.color.qs_sep_view_desc_inactive_color);
            } else {
                colorStateList = colorStateList4;
            }
            return new Pair<>(colorStateList4, colorStateList);
        }
        if (numValueOf2 == null || numValueOf2.intValue() != 1) {
            return null;
        }
        ColorStateList colorStateList5 = this.mColorLabelInActive;
        boolean z = state.toggleable;
        boolean z2 = this.disableTheme;
        if (z) {
            if (QsColorUtil.isNeedUseDarkThemeColor(context, z2)) {
                colorStateList5 = context.getColorStateList(R.color.qs_sep_view_inactive_color);
            }
        } else if (QsColorUtil.isNeedUseDarkThemeColor(context, z2)) {
            colorStateList5 = context.getColorStateList(R.color.qs_sep_view_inactive_color);
        }
        return new Pair<>(colorStateList5, colorStateList5);
    }

    @Override // com.oplus.systemui.plugins.qs.customize.view.tile.IOplusQSTileViewLabelColorManager
    public void initLabelColor(Context context) {
        this.mColorLabelUnavailable = context.getColorStateList(!this.disableTheme ? R.color.status_bar_qs_highlight_tile_label_color_unavailable : R.color.status_bar_qs_highlight_tile_label_color_unavailable_default);
        this.mColorLabelActive = context.getColorStateList(!this.disableTheme ? R.color.status_bar_qs_highlight_tile_label_color_active : R.color.status_bar_qs_highlight_tile_label_color_active_default);
        this.mColorLabelInActive = context.getColorStateList(!this.disableTheme ? R.color.status_bar_qs_highlight_tile_label_color : R.color.status_bar_qs_highlight_tile_label_color_default);
        this.mColorSecondLabelActive = context.getColorStateList(R.color.status_bar_qs_highlight_tile_label_second_color_active);
    }
}
