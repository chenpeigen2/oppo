package com.oplus.systemui.qs.base.res.util;

import android.graphics.drawable.Drawable;
import android.view.View;
import com.android.systemui.R;
import com.android.systemui.plugins.qs.QSTile;
import com.oplus.systemui.qs.base.res.drawable.FluidGlassTileDrawable;
import com.oplus.systemui.qs.base.res.drawable.GradientTileDrawable;
import com.oplus.systemui.qs.base.res.drawable.MixColorTileDrawable;
import com.oplusos.systemui.common.util.QSBlurConfigProvider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class ViewTagUtils {
    public static final ViewTagUtils INSTANCE = new ViewTagUtils();

    public static final FluidGlassTileDrawable getFluidGlassDrawableTag(View view) {
        Object tag = view.getTag(R.id.tag_fluid_glass_drawable);
        if (tag instanceof FluidGlassTileDrawable) {
            return (FluidGlassTileDrawable) tag;
        }
        return null;
    }

    public static final GradientTileDrawable getGradientDrawableTag(View view) {
        Drawable gradientDrawableTag = QSBlurConfigProvider.getGradientDrawableTag(view);
        if (gradientDrawableTag instanceof GradientTileDrawable) {
            return (GradientTileDrawable) gradientDrawableTag;
        }
        return null;
    }

    public static final MixColorTileDrawable getMixColorDrawableTag(View view) {
        Drawable blurDrawableTag = QSBlurConfigProvider.getBlurDrawableTag(view);
        if (blurDrawableTag instanceof MixColorTileDrawable) {
            return (MixColorTileDrawable) blurDrawableTag;
        }
        return null;
    }

    public static final QSTile.Icon getQSIconTag(View view) {
        Object tag = view.getTag(R.id.qs_icon_tag);
        if (tag instanceof QSTile.Icon) {
            return (QSTile.Icon) tag;
        }
        return null;
    }

    public static final boolean getSepQSViewTag(View view) {
        Object tag = view.getTag(R.id.tag_sep_qs_view);
        Boolean bool = tag instanceof Boolean ? (Boolean) tag : null;
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public static final void setFluidGlassDrawableTag(View view, FluidGlassTileDrawable fluidGlassTileDrawable) {
        view.setTag(R.id.tag_fluid_glass_drawable, fluidGlassTileDrawable);
    }

    public static final void setGradientDrawableTag(View view, GradientTileDrawable gradientTileDrawable) {
        QSBlurConfigProvider.setGradientDrawableTag(view, gradientTileDrawable);
    }

    public static final void setMixColorDrawableTag(View view, MixColorTileDrawable mixColorTileDrawable) {
        QSBlurConfigProvider.setBlurDrawableTag(view, mixColorTileDrawable);
    }

    public static final void setQSIconTag(View view, QSTile.Icon icon) {
        view.setTag(R.id.qs_icon_tag, icon);
    }

    public static final void setSepQSViewTag(View view, boolean z) {
        view.setTag(R.id.tag_sep_qs_view, Boolean.valueOf(z));
    }
}
