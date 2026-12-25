package com.oplus.systemui.plugins.qs.customize.view.tile;

import android.content.Context;
import android.content.res.ColorStateList;
import com.android.systemui.R;
import com.android.systemui.plugins.qs.QSTile;
import com.oplus.systemui.qs.base.util.QsColorUtil;
import kotlin.Pair;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class OplusQSTileViewLabelColorManager implements IOplusQSTileViewLabelColorManager {
    private ColorStateList mColorLabelDefault;
    private ColorStateList mColorLabelUnavailable;
    private ColorStateList mColorSecondLabelDefault;
    private ColorStateList mColorSecondLabelUnavailable;

    @Override // com.oplus.systemui.plugins.qs.customize.view.tile.IOplusQSTileViewLabelColorManager
    public final void disableTheme(boolean z) {
    }

    @Override // com.oplus.systemui.plugins.qs.customize.view.tile.IOplusQSTileViewLabelColorManager
    public Pair<ColorStateList, ColorStateList> getColorByTileState(Context context, QSTile.State state) {
        Integer numValueOf = state != null ? Integer.valueOf(state.state) : null;
        return ((numValueOf != null && numValueOf.intValue() == 0) || (numValueOf != null && numValueOf.intValue() == 101)) ? new Pair<>(this.mColorLabelUnavailable, this.mColorSecondLabelUnavailable) : new Pair<>(this.mColorLabelDefault, this.mColorSecondLabelDefault);
    }

    @Override // com.oplus.systemui.plugins.qs.customize.view.tile.IOplusQSTileViewLabelColorManager
    public void initLabelColor(Context context) {
        if (!QsColorUtil.isTextNeedUseLightColorWhenLight(context, QsColorUtil.getQsColorState())) {
            this.mColorLabelDefault = context.getColorStateList(R.color.status_bar_qs_tile_label_color);
            this.mColorLabelUnavailable = context.getColorStateList(R.color.status_bar_qs_tile_label_color_unavailable);
            this.mColorSecondLabelDefault = context.getColorStateList(R.color.status_bar_qs_tile_second_label_color);
            this.mColorSecondLabelUnavailable = context.getColorStateList(R.color.status_bar_qs_tile_second_label_color_unavailable);
            return;
        }
        this.mColorLabelDefault = context.getColorStateList(android.R.color.white);
        int i = QsColorUtil.QS_TILE_LABEL_UNAVAILABLE_COLOR;
        this.mColorLabelUnavailable = ColorStateList.valueOf(i);
        this.mColorSecondLabelDefault = context.getColorStateList(android.R.color.white);
        this.mColorSecondLabelUnavailable = ColorStateList.valueOf(i);
    }
}
