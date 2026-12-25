package com.oplus.materialsdk.uxcolor.color;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.util.Size;
import androidx.core.graphics.ColorUtils;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.oplus.materialsdk.uxcolor.m3color.DynamicColorsOptions;
import com.oplus.materialsdk.uxcolor.m3color.data.ColorMasterData;
import com.oplus.materialsdk.uxcolor.m3color.m3.OriginalAlgorithm.ContrastCurve;
import com.oplus.materialsdk.uxcolor.m3color.m3.OriginalAlgorithm.DynamicColor;
import com.oplus.materialsdk.uxcolor.m3color.m3.OriginalAlgorithm.DynamicScheme;
import com.oplus.materialsdk.uxcolor.m3color.m3.OriginalAlgorithm.MaterialDynamicColors;
import com.oplus.materialsdk.uxcolor.m3color.m3.OriginalAlgorithm.MaterialDynamicColors$$ExternalSyntheticLambda0;
import com.oplus.materialsdk.uxcolor.m3color.m3.OriginalAlgorithm.MaterialDynamicColors$$ExternalSyntheticLambda2;
import com.oplus.materialsdk.uxcolor.m3color.m3.UxMaterialDynamicColors;
import com.oplus.materialsdk.uxcolor.m3color.m3.UxMaterialDynamicColors$$ExternalSyntheticLambda0;
import com.oplus.materialsdk.uxcolor.m3color.m3.UxMaterialDynamicColors$$ExternalSyntheticLambda1;
import com.oplus.materialsdk.uxcolor.m3color.m3.UxMaterialDynamicColors$$ExternalSyntheticLambda5;
import com.oplus.materialsdk.uxcolor.m3color.m3.utils.LogUtil;
import com.oplus.materialsdk.uxcolor.m3color.m3.utils.M3ColorUtil;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class Material3ColorManager {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface OnAppliedCallback {
        void onApplied(Activity activity);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface Precondition {
        boolean shouldApplyDynamicColors(Activity activity, int i);
    }

    public static ColorMasterData getColorGroup(DynamicScheme dynamicScheme, boolean z) {
        MaterialDynamicColors materialDynamicColors = new MaterialDynamicColors();
        float[] fArr = new float[3];
        ColorUtils.colorToHSL(materialDynamicColors.primary().getArgb(dynamicScheme), fArr);
        fArr[1] = 0.95f;
        fArr[2] = z ? 0.55f : 0.35f;
        int iHSLToColor = ColorUtils.HSLToColor(fArr);
        int alpha = M3ColorUtil.setAlpha(1.0f, materialDynamicColors.primary().getArgb(dynamicScheme));
        int alpha2 = M3ColorUtil.setAlpha(0.9f, materialDynamicColors.onPrimaryContainer().getArgb(dynamicScheme));
        int alpha3 = M3ColorUtil.setAlpha(0.54f, materialDynamicColors.onPrimaryContainer().getArgb(dynamicScheme));
        int alpha4 = M3ColorUtil.setAlpha(0.4f, materialDynamicColors.onPrimaryContainer().getArgb(dynamicScheme));
        int alpha5 = M3ColorUtil.setAlpha(0.26f, materialDynamicColors.onPrimaryContainer().getArgb(dynamicScheme));
        int alpha6 = M3ColorUtil.setAlpha(0.08f, materialDynamicColors.onPrimaryContainer().getArgb(dynamicScheme));
        MaterialDynamicColors$$ExternalSyntheticLambda0 materialDynamicColors$$ExternalSyntheticLambda0 = new MaterialDynamicColors$$ExternalSyntheticLambda0(1);
        MaterialDynamicColors$$ExternalSyntheticLambda0 materialDynamicColors$$ExternalSyntheticLambda02 = new MaterialDynamicColors$$ExternalSyntheticLambda0(2);
        MaterialDynamicColors$$ExternalSyntheticLambda2 materialDynamicColors$$ExternalSyntheticLambda2 = new MaterialDynamicColors$$ExternalSyntheticLambda2(1);
        materialDynamicColors$$ExternalSyntheticLambda2.f$0 = materialDynamicColors;
        VarHandle.storeStoreFence();
        int alpha7 = M3ColorUtil.setAlpha(1.0f, new DynamicColor("inverse_primary", materialDynamicColors$$ExternalSyntheticLambda0, materialDynamicColors$$ExternalSyntheticLambda02, false, materialDynamicColors$$ExternalSyntheticLambda2, new ContrastCurve(3.0d, 4.5d, 7.0d, 11.0d), null).getArgb(dynamicScheme));
        int alpha8 = M3ColorUtil.setAlpha(1.0f, materialDynamicColors.primary().getArgb(dynamicScheme));
        int alpha9 = M3ColorUtil.setAlpha(1.0f, materialDynamicColors.secondaryContainer().getArgb(dynamicScheme));
        int alpha10 = M3ColorUtil.setAlpha(1.0f, materialDynamicColors.secondaryContainer().getArgb(dynamicScheme));
        float[] fArr2 = new float[3];
        ColorUtils.colorToHSL(materialDynamicColors.primary().getArgb(dynamicScheme), fArr2);
        fArr2[1] = 0.95f;
        fArr2[2] = z ? 0.55f : 0.35f;
        return new ColorMasterData(iHSLToColor, alpha, alpha2, alpha3, alpha4, alpha5, alpha6, alpha7, alpha8, alpha9, alpha10, ColorUtils.HSLToColor(fArr2), M3ColorUtil.setAlpha(1.0f, materialDynamicColors.primary().getArgb(dynamicScheme)), M3ColorUtil.setAlpha(0.54f, materialDynamicColors.onPrimaryContainer().getArgb(dynamicScheme)), M3ColorUtil.setAlpha(1.0f, materialDynamicColors.secondaryContainer().getArgb(dynamicScheme)));
    }

    public final Integer getUxPn(Context context, int i, boolean z, double d, MaterialStyle materialStyle) {
        DynamicColor dynamicColorFromPalette;
        StringBuilder sbM = KeyguardLogger$$ExternalSyntheticOutline0.m("getUxPn() colorInt=", i, " isDark=", " tone=", z);
        sbM.append(d);
        sbM.append(" style=");
        sbM.append(materialStyle);
        LogUtil.i("Material3ColorManager", sbM.toString());
        DynamicColorsOptions dynamicColorsOptionsBuild = new DynamicColorsOptions.Builder().setContentBasedSource(i).build();
        StringBuilder sb = new StringBuilder("getUxPn() seed = ");
        Integer contentBasedSeedColor = dynamicColorsOptionsBuild.getContentBasedSeedColor();
        sb.append(contentBasedSeedColor != null ? Integer.toHexString(contentBasedSeedColor.intValue()) : null);
        sb.append(' ');
        LogUtil.i("Material3ColorManager", sb.toString());
        DynamicScheme dynamicSchemeStyle = M3ColorUtil.getDynamicSchemeStyle(materialStyle, z, context, dynamicColorsOptionsBuild);
        if (dynamicSchemeStyle == null) {
            return null;
        }
        UxMaterialDynamicColors uxMaterialDynamicColors = new UxMaterialDynamicColors();
        if (d < 0.0d) {
            UxMaterialDynamicColors$$ExternalSyntheticLambda0 uxMaterialDynamicColors$$ExternalSyntheticLambda0 = new UxMaterialDynamicColors$$ExternalSyntheticLambda0(0);
            UxMaterialDynamicColors$$ExternalSyntheticLambda1 uxMaterialDynamicColors$$ExternalSyntheticLambda1 = new UxMaterialDynamicColors$$ExternalSyntheticLambda1(0);
            uxMaterialDynamicColors$$ExternalSyntheticLambda1.f$0 = uxMaterialDynamicColors;
            VarHandle.storeStoreFence();
            dynamicColorFromPalette = DynamicColor.fromPalette("ux_p0", uxMaterialDynamicColors$$ExternalSyntheticLambda0, uxMaterialDynamicColors$$ExternalSyntheticLambda1);
        } else if (d > 100.0d) {
            UxMaterialDynamicColors$$ExternalSyntheticLambda0 uxMaterialDynamicColors$$ExternalSyntheticLambda02 = new UxMaterialDynamicColors$$ExternalSyntheticLambda0(4);
            UxMaterialDynamicColors$$ExternalSyntheticLambda1 uxMaterialDynamicColors$$ExternalSyntheticLambda12 = new UxMaterialDynamicColors$$ExternalSyntheticLambda1(1);
            uxMaterialDynamicColors$$ExternalSyntheticLambda12.f$0 = uxMaterialDynamicColors;
            VarHandle.storeStoreFence();
            dynamicColorFromPalette = DynamicColor.fromPalette("ux_p100", uxMaterialDynamicColors$$ExternalSyntheticLambda02, uxMaterialDynamicColors$$ExternalSyntheticLambda12);
        } else {
            UxMaterialDynamicColors$$ExternalSyntheticLambda0 uxMaterialDynamicColors$$ExternalSyntheticLambda03 = new UxMaterialDynamicColors$$ExternalSyntheticLambda0(5);
            UxMaterialDynamicColors$$ExternalSyntheticLambda5 uxMaterialDynamicColors$$ExternalSyntheticLambda5 = new UxMaterialDynamicColors$$ExternalSyntheticLambda5(0);
            uxMaterialDynamicColors$$ExternalSyntheticLambda5.f$0 = d;
            VarHandle.storeStoreFence();
            dynamicColorFromPalette = DynamicColor.fromPalette("ux_p" + ((int) d), uxMaterialDynamicColors$$ExternalSyntheticLambda03, uxMaterialDynamicColors$$ExternalSyntheticLambda5);
        }
        int argb = dynamicColorFromPalette.getArgb(dynamicSchemeStyle);
        LogUtil.i("Material3ColorManager", "getUxPn() color=" + argb);
        return Integer.valueOf(argb);
    }

    public final Integer getUxSn(Context context, int i, boolean z, double d, MaterialStyle materialStyle) {
        StringBuilder sbM = KeyguardLogger$$ExternalSyntheticOutline0.m("getUxSn() colorInt=", i, " isDark=", " tone=", z);
        sbM.append(d);
        sbM.append(" style=");
        sbM.append(materialStyle);
        LogUtil.i("Material3ColorManager", sbM.toString());
        DynamicColorsOptions dynamicColorsOptionsBuild = new DynamicColorsOptions.Builder().setContentBasedSource(i).build();
        StringBuilder sb = new StringBuilder("getUxSn() seed = ");
        Integer contentBasedSeedColor = dynamicColorsOptionsBuild.getContentBasedSeedColor();
        sb.append(contentBasedSeedColor != null ? Integer.toHexString(contentBasedSeedColor.intValue()) : null);
        sb.append(' ');
        LogUtil.i("Material3ColorManager", sb.toString());
        DynamicScheme dynamicSchemeStyle = M3ColorUtil.getDynamicSchemeStyle(materialStyle, z, context, dynamicColorsOptionsBuild);
        if (dynamicSchemeStyle == null) {
            return null;
        }
        int argb = new UxMaterialDynamicColors().getUxSn(d).getArgb(dynamicSchemeStyle);
        LogUtil.i("Material3ColorManager", "getUxSn() color=" + argb);
        return Integer.valueOf(argb);
    }

    public final Integer getUxTn(Context context, int i, boolean z, double d, MaterialStyle materialStyle) {
        DynamicColor dynamicColorFromPalette;
        StringBuilder sbM = KeyguardLogger$$ExternalSyntheticOutline0.m("getUxTn() colorInt=", i, " isDark=", " tone=", z);
        sbM.append(d);
        sbM.append(" style=");
        sbM.append(materialStyle);
        LogUtil.i("Material3ColorManager", sbM.toString());
        DynamicColorsOptions dynamicColorsOptionsBuild = new DynamicColorsOptions.Builder().setContentBasedSource(i).build();
        StringBuilder sb = new StringBuilder("getUxTn() seed = ");
        Integer contentBasedSeedColor = dynamicColorsOptionsBuild.getContentBasedSeedColor();
        sb.append(contentBasedSeedColor != null ? Integer.toHexString(contentBasedSeedColor.intValue()) : null);
        sb.append(' ');
        LogUtil.i("Material3ColorManager", sb.toString());
        DynamicScheme dynamicSchemeStyle = M3ColorUtil.getDynamicSchemeStyle(materialStyle, z, context, dynamicColorsOptionsBuild);
        if (dynamicSchemeStyle == null) {
            return null;
        }
        UxMaterialDynamicColors uxMaterialDynamicColors = new UxMaterialDynamicColors();
        if (d < 0.0d) {
            UxMaterialDynamicColors$$ExternalSyntheticLambda0 uxMaterialDynamicColors$$ExternalSyntheticLambda0 = new UxMaterialDynamicColors$$ExternalSyntheticLambda0(1);
            UxMaterialDynamicColors$$ExternalSyntheticLambda1 uxMaterialDynamicColors$$ExternalSyntheticLambda1 = new UxMaterialDynamicColors$$ExternalSyntheticLambda1(0);
            uxMaterialDynamicColors$$ExternalSyntheticLambda1.f$0 = uxMaterialDynamicColors;
            VarHandle.storeStoreFence();
            dynamicColorFromPalette = DynamicColor.fromPalette("ux_t0", uxMaterialDynamicColors$$ExternalSyntheticLambda0, uxMaterialDynamicColors$$ExternalSyntheticLambda1);
        } else if (d > 100.0d) {
            UxMaterialDynamicColors$$ExternalSyntheticLambda0 uxMaterialDynamicColors$$ExternalSyntheticLambda02 = new UxMaterialDynamicColors$$ExternalSyntheticLambda0(2);
            UxMaterialDynamicColors$$ExternalSyntheticLambda1 uxMaterialDynamicColors$$ExternalSyntheticLambda12 = new UxMaterialDynamicColors$$ExternalSyntheticLambda1(1);
            uxMaterialDynamicColors$$ExternalSyntheticLambda12.f$0 = uxMaterialDynamicColors;
            VarHandle.storeStoreFence();
            dynamicColorFromPalette = DynamicColor.fromPalette("ux_t100", uxMaterialDynamicColors$$ExternalSyntheticLambda02, uxMaterialDynamicColors$$ExternalSyntheticLambda12);
        } else {
            UxMaterialDynamicColors$$ExternalSyntheticLambda0 uxMaterialDynamicColors$$ExternalSyntheticLambda03 = new UxMaterialDynamicColors$$ExternalSyntheticLambda0(3);
            UxMaterialDynamicColors$$ExternalSyntheticLambda5 uxMaterialDynamicColors$$ExternalSyntheticLambda5 = new UxMaterialDynamicColors$$ExternalSyntheticLambda5(1);
            uxMaterialDynamicColors$$ExternalSyntheticLambda5.f$0 = d;
            VarHandle.storeStoreFence();
            dynamicColorFromPalette = DynamicColor.fromPalette("ux_t" + ((int) d), uxMaterialDynamicColors$$ExternalSyntheticLambda03, uxMaterialDynamicColors$$ExternalSyntheticLambda5);
        }
        int argb = dynamicColorFromPalette.getArgb(dynamicSchemeStyle);
        LogUtil.i("Material3ColorManager", "getUxTn() color=" + argb);
        return Integer.valueOf(argb);
    }

    public final ColorMasterData setBitmap(Context context, Bitmap bitmap, boolean z, MaterialStyle materialStyle) {
        LogUtil.i("Material3ColorManager", "setBitmap() isDark=" + z + " style=" + materialStyle);
        boolean z2 = false;
        if (bitmap.getHeight() * bitmap.getWidth() > 12544) {
            Size sizeCalculateOptimalSize = M3ColorUtil.calculateOptimalSize(bitmap.getWidth(), bitmap.getHeight());
            bitmap = Bitmap.createScaledBitmap(bitmap, sizeCalculateOptimalSize.getWidth(), sizeCalculateOptimalSize.getHeight(), false);
            z2 = true;
        }
        DynamicColorsOptions dynamicColorsOptionsBuild = new DynamicColorsOptions.Builder().setContentBasedSource(bitmap).build();
        if (z2) {
            bitmap.recycle();
        }
        StringBuilder sb = new StringBuilder("setBitmap() seed = ");
        Integer contentBasedSeedColor = dynamicColorsOptionsBuild.getContentBasedSeedColor();
        sb.append(contentBasedSeedColor != null ? Integer.toHexString(contentBasedSeedColor.intValue()) : null);
        sb.append(' ');
        LogUtil.e("Material3ColorManager", sb.toString());
        DynamicScheme dynamicSchemeStyle = M3ColorUtil.getDynamicSchemeStyle(materialStyle, z, context, dynamicColorsOptionsBuild);
        if (dynamicSchemeStyle == null) {
            return null;
        }
        ColorMasterData colorGroup = getColorGroup(dynamicSchemeStyle, z);
        LogUtil.i("Material3ColorManager", "setBitmap() ColorMasterData=" + colorGroup);
        return colorGroup;
    }

    public final ColorMasterData setColorInt(Context context, int i, boolean z, MaterialStyle materialStyle) {
        StringBuilder sbM = KeyguardLogger$$ExternalSyntheticOutline0.m("setColorInt() colorInt=", i, " isDark=", " style=", z);
        sbM.append(materialStyle);
        LogUtil.i("Material3ColorManager", sbM.toString());
        DynamicColorsOptions dynamicColorsOptionsBuild = new DynamicColorsOptions.Builder().setContentBasedSource(i).build();
        StringBuilder sb = new StringBuilder("setColorInt() seed = ");
        Integer contentBasedSeedColor = dynamicColorsOptionsBuild.getContentBasedSeedColor();
        sb.append(contentBasedSeedColor != null ? Integer.toHexString(contentBasedSeedColor.intValue()) : null);
        sb.append(' ');
        LogUtil.i("Material3ColorManager", sb.toString());
        DynamicScheme dynamicSchemeStyle = M3ColorUtil.getDynamicSchemeStyle(materialStyle, z, context, dynamicColorsOptionsBuild);
        if (dynamicSchemeStyle == null) {
            return null;
        }
        ColorMasterData colorGroup = getColorGroup(dynamicSchemeStyle, z);
        LogUtil.i("Material3ColorManager", "setColorInt() ColorMasterData=" + colorGroup);
        return colorGroup;
    }
}
