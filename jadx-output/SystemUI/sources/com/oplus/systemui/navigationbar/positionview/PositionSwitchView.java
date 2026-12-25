package com.oplus.systemui.navigationbar.positionview;

import android.animation.ArgbEvaluator;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.widget.ImageView;
import com.android.settingslib.Utils;
import com.android.systemui.R;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class PositionSwitchView extends ImageView {
    public final int mDarkColor;
    public final int mLightColor;

    public PositionSwitchView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        int themeAttr = Utils.getThemeAttr(R.attr.darkIconTheme, context);
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, Utils.getThemeAttr(R.attr.lightIconTheme, context));
        ContextThemeWrapper contextThemeWrapper2 = new ContextThemeWrapper(context, themeAttr);
        this.mLightColor = Utils.getColorAttrDefaultColor(R.attr.singleToneColor, 0, contextThemeWrapper);
        this.mDarkColor = Utils.getColorAttrDefaultColor(R.attr.singleToneColor, 0, contextThemeWrapper2);
        Drawable drawable = context.getDrawable(R.drawable.navbar_buttons_position_switch_left);
        if (drawable != null) {
            drawable.setAutoMirrored(true);
        }
        setImageDrawable(drawable);
    }

    public final void updateDarkness(float f) {
        setColorFilter(new PorterDuffColorFilter(((Integer) ArgbEvaluator.getInstance().evaluate(f, Integer.valueOf(this.mLightColor), Integer.valueOf(this.mDarkColor))).intValue(), PorterDuff.Mode.SRC_ATOP));
    }
}
