package com.coui.appcompat.uiutil;

import android.content.res.Resources;
import android.graphics.Color;
import android.view.View;
import com.android.systemui.R;
import com.coui.appcompat.log.COUILog;
import com.coui.appcompat.version.COUIVersionUtil;
import com.oplus.view.OplusView;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public abstract class ShadowUtils {
    public static boolean checkOPlusViewElevationSDK() {
        return COUIVersionUtil.checkOPlusViewSubSDK(34, 2);
    }

    public static void clearShadow(View view) {
        if (view == null) {
            return;
        }
        if (checkOPlusViewElevationSDK()) {
            setElevationToViewFromOPlusView(view, 0.0f, 0, 0, 0, 0, -1);
        } else {
            view.setOutlineSpotShadowColor(0);
            view.setElevation(0.0f);
        }
    }

    public static void setElevationToView(View view, int i, int i2, int i3, float f) {
        if (view == null) {
            COUILog.e("ShadowUtils", "setElevationToView view is null");
            return;
        }
        if (!checkOPlusViewElevationSDK()) {
            if (i == -1) {
                view.setOutlineSpotShadowColor(0);
                view.setElevation(0.0f);
                return;
            } else {
                view.setOutlineSpotShadowColor(i3);
                view.setElevation(i2 * 1.0f);
                return;
            }
        }
        Resources resources = view.getContext().getResources();
        if (i == -1) {
            clearShadow(view);
            return;
        }
        if (i == 0) {
            setElevationToViewFromOPlusView(view, resources.getDimensionPixelSize(R.dimen.coui_shadow_elevation_level1) * f, Color.argb(resources.getInteger(R.integer.coui_shadow_color_lv1), 0, 0, 0), resources.getDimensionPixelSize(R.dimen.coui_shadow_light_y_level1), resources.getDimensionPixelSize(R.dimen.coui_shadow_light_z_level1), resources.getDimensionPixelSize(R.dimen.coui_shadow_light_r_level1), resources.getDimensionPixelSize(R.dimen.coui_shadow_blur_r_level1));
            return;
        }
        if (i == 1) {
            setElevationToViewFromOPlusView(view, resources.getDimensionPixelSize(R.dimen.coui_shadow_elevation_level2) * f, Color.argb(resources.getInteger(R.integer.coui_shadow_color_lv2), 0, 0, 0), resources.getDimensionPixelSize(R.dimen.coui_shadow_light_y_level2), resources.getDimensionPixelSize(R.dimen.coui_shadow_light_z_level2), resources.getDimensionPixelSize(R.dimen.coui_shadow_light_r_level2), resources.getDimensionPixelSize(R.dimen.coui_shadow_blur_r_level2));
            return;
        }
        if (i == 5) {
            setElevationToViewFromOPlusView(view, resources.getDimensionPixelSize(R.dimen.coui_shadow_elevation_level3a) * f, Color.argb(resources.getInteger(R.integer.coui_shadow_color_lv3a), 0, 0, 0), resources.getDimensionPixelSize(R.dimen.coui_shadow_light_y_level3a), resources.getDimensionPixelSize(R.dimen.coui_shadow_light_z_level3a), resources.getDimensionPixelSize(R.dimen.coui_shadow_light_r_level3a), resources.getDimensionPixelSize(R.dimen.coui_shadow_blur_r_level3a));
            return;
        }
        if (i == 2) {
            setElevationToViewFromOPlusView(view, resources.getDimensionPixelSize(R.dimen.coui_shadow_elevation_level3b) * f, Color.argb(resources.getInteger(R.integer.coui_shadow_color_lv3b), 0, 0, 0), resources.getDimensionPixelSize(R.dimen.coui_shadow_light_y_level3b), resources.getDimensionPixelSize(R.dimen.coui_shadow_light_z_level3b), resources.getDimensionPixelSize(R.dimen.coui_shadow_light_r_level3b), resources.getDimensionPixelSize(R.dimen.coui_shadow_blur_r_level3b));
            return;
        }
        if (i == 3) {
            setElevationToViewFromOPlusView(view, resources.getDimensionPixelSize(R.dimen.coui_shadow_elevation_level4) * f, Color.argb(resources.getInteger(R.integer.coui_shadow_color_lv4), 0, 0, 0), resources.getDimensionPixelSize(R.dimen.coui_shadow_light_y_level4), resources.getDimensionPixelSize(R.dimen.coui_shadow_light_z_level4), resources.getDimensionPixelSize(R.dimen.coui_shadow_light_r_level4), resources.getDimensionPixelSize(R.dimen.coui_shadow_blur_r_level4));
            return;
        }
        if (i == 4) {
            setElevationToViewFromOPlusView(view, resources.getDimensionPixelSize(R.dimen.coui_shadow_elevation_level5) * f, Color.argb(resources.getInteger(R.integer.coui_shadow_color_lv5), 0, 0, 0), resources.getDimensionPixelSize(R.dimen.coui_shadow_light_y_level5), resources.getDimensionPixelSize(R.dimen.coui_shadow_light_z_level5), resources.getDimensionPixelSize(R.dimen.coui_shadow_light_r_level5), resources.getDimensionPixelSize(R.dimen.coui_shadow_blur_r_level5));
        } else if (i == 6) {
            setElevationToViewFromOPlusView(view, resources.getDimensionPixelSize(R.dimen.coui_shadow_elevation_caustic_upper) * f, Color.argb(resources.getInteger(R.integer.coui_shadow_color_alpha_caustic_upper), 0, 0, 0), resources.getDimensionPixelSize(R.dimen.coui_shadow_light_y_caustic_upper), resources.getDimensionPixelSize(R.dimen.coui_shadow_light_z_caustic_upper), resources.getDimensionPixelSize(R.dimen.coui_shadow_light_r_caustic_upper), resources.getDimensionPixelSize(R.dimen.coui_shadow_blur_r_caustic_upper));
        } else if (i == 7) {
            setElevationToViewFromOPlusView(view, resources.getDimensionPixelSize(R.dimen.coui_shadow_elevation_caustic_down) * f, Color.argb(resources.getInteger(R.integer.coui_shadow_color_alpha_caustic_down), 0, 0, 0), resources.getDimensionPixelSize(R.dimen.coui_shadow_light_y_caustic_down), resources.getDimensionPixelSize(R.dimen.coui_shadow_light_z_caustic_down), resources.getDimensionPixelSize(R.dimen.coui_shadow_light_r_caustic_down), resources.getDimensionPixelSize(R.dimen.coui_shadow_blur_r_caustic_down));
        }
    }

    public static void setElevationToViewFromOPlusView(View view, float f, int i, int i2, int i3, int i4, int i5) {
        if (view != null && checkOPlusViewElevationSDK()) {
            view.setOutlineAmbientShadowColor(i);
            view.setOutlineSpotShadowColor(i);
            view.setElevation(f);
            try {
                new OplusView(view).setOverrideLightSourceGeometry(-1.0f, i2, i3, i4, i5);
            } catch (Exception e) {
                COUILog.d("ShadowUtils", "setOverrideLightSourceGeometry error:" + e.getMessage());
            }
        }
    }

    public static void setElevationToView(View view, int i, int i2, int i3) {
        setElevationToView(view, i, i2, i3, 1.0f);
    }
}
