package androidx.compose.material3;

import android.R;
import android.content.Context;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.material3.internal.colorUtil.Cam;
import androidx.compose.material3.internal.colorUtil.CamUtils;
import androidx.compose.material3.internal.colorUtil.Frame;
import androidx.compose.material3.internal.colorUtil.HctSolver;
import androidx.compose.ui.graphics.ColorKt;
import java.lang.invoke.VarHandle;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class DynamicTonalPaletteKt {
    public static final ColorScheme dynamicDarkColorScheme(Context context) {
        return dynamicDarkColorScheme34(context);
    }

    public static final ColorScheme dynamicDarkColorScheme31(TonalPalette tonalPalette) {
        long jM1810getPrimary800d7_KjU = tonalPalette.m1810getPrimary800d7_KjU();
        long jM1804getPrimary200d7_KjU = tonalPalette.m1804getPrimary200d7_KjU();
        long jM1805getPrimary300d7_KjU = tonalPalette.m1805getPrimary300d7_KjU();
        long jM1811getPrimary900d7_KjU = tonalPalette.m1811getPrimary900d7_KjU();
        long jM1806getPrimary400d7_KjU = tonalPalette.m1806getPrimary400d7_KjU();
        long jM1823getSecondary800d7_KjU = tonalPalette.m1823getSecondary800d7_KjU();
        long jM1817getSecondary200d7_KjU = tonalPalette.m1817getSecondary200d7_KjU();
        long jM1818getSecondary300d7_KjU = tonalPalette.m1818getSecondary300d7_KjU();
        long jM1824getSecondary900d7_KjU = tonalPalette.m1824getSecondary900d7_KjU();
        long jM1836getTertiary800d7_KjU = tonalPalette.m1836getTertiary800d7_KjU();
        long jM1830getTertiary200d7_KjU = tonalPalette.m1830getTertiary200d7_KjU();
        long jM1831getTertiary300d7_KjU = tonalPalette.m1831getTertiary300d7_KjU();
        long jM1837getTertiary900d7_KjU = tonalPalette.m1837getTertiary900d7_KjU();
        long jM1789getNeutralVariant60d7_KjU = tonalPalette.m1789getNeutralVariant60d7_KjU();
        long jM1794getNeutralVariant900d7_KjU = tonalPalette.m1794getNeutralVariant900d7_KjU();
        long jM1789getNeutralVariant60d7_KjU2 = tonalPalette.m1789getNeutralVariant60d7_KjU();
        long jM1794getNeutralVariant900d7_KjU2 = tonalPalette.m1794getNeutralVariant900d7_KjU();
        long jM1785getNeutralVariant300d7_KjU = tonalPalette.m1785getNeutralVariant300d7_KjU();
        long jM1792getNeutralVariant800d7_KjU = tonalPalette.m1792getNeutralVariant800d7_KjU();
        long jM1794getNeutralVariant900d7_KjU3 = tonalPalette.m1794getNeutralVariant900d7_KjU();
        long jM1782getNeutralVariant200d7_KjU = tonalPalette.m1782getNeutralVariant200d7_KjU();
        long jM1790getNeutralVariant600d7_KjU = tonalPalette.m1790getNeutralVariant600d7_KjU();
        long jM1785getNeutralVariant300d7_KjU2 = tonalPalette.m1785getNeutralVariant300d7_KjU();
        long jM1777getNeutralVariant00d7_KjU = tonalPalette.m1777getNeutralVariant00d7_KjU();
        long jM1784getNeutralVariant240d7_KjU = tonalPalette.m1784getNeutralVariant240d7_KjU();
        long jM1789getNeutralVariant60d7_KjU3 = tonalPalette.m1789getNeutralVariant60d7_KjU();
        return ColorSchemeKt.m1207darkColorScheme_VG5OTI$default(jM1810getPrimary800d7_KjU, jM1804getPrimary200d7_KjU, jM1805getPrimary300d7_KjU, jM1811getPrimary900d7_KjU, jM1806getPrimary400d7_KjU, jM1823getSecondary800d7_KjU, jM1817getSecondary200d7_KjU, jM1818getSecondary300d7_KjU, jM1824getSecondary900d7_KjU, jM1836getTertiary800d7_KjU, jM1830getTertiary200d7_KjU, jM1831getTertiary300d7_KjU, jM1837getTertiary900d7_KjU, jM1789getNeutralVariant60d7_KjU, jM1794getNeutralVariant900d7_KjU, jM1789getNeutralVariant60d7_KjU2, jM1794getNeutralVariant900d7_KjU2, jM1785getNeutralVariant300d7_KjU, jM1792getNeutralVariant800d7_KjU, tonalPalette.m1810getPrimary800d7_KjU(), jM1794getNeutralVariant900d7_KjU3, jM1782getNeutralVariant200d7_KjU, jM1790getNeutralVariant600d7_KjU, jM1785getNeutralVariant300d7_KjU2, jM1777getNeutralVariant00d7_KjU, jM1784getNeutralVariant240d7_KjU, tonalPalette.m1780getNeutralVariant120d7_KjU(), tonalPalette.m1781getNeutralVariant170d7_KjU(), tonalPalette.m1783getNeutralVariant220d7_KjU(), tonalPalette.m1778getNeutralVariant100d7_KjU(), tonalPalette.m1786getNeutralVariant40d7_KjU(), jM1789getNeutralVariant60d7_KjU3, tonalPalette.m1811getPrimary900d7_KjU(), tonalPalette.m1810getPrimary800d7_KjU(), tonalPalette.m1802getPrimary100d7_KjU(), tonalPalette.m1805getPrimary300d7_KjU(), tonalPalette.m1824getSecondary900d7_KjU(), tonalPalette.m1823getSecondary800d7_KjU(), tonalPalette.m1815getSecondary100d7_KjU(), tonalPalette.m1818getSecondary300d7_KjU(), tonalPalette.m1837getTertiary900d7_KjU(), tonalPalette.m1836getTertiary800d7_KjU(), tonalPalette.m1828getTertiary100d7_KjU(), tonalPalette.m1831getTertiary300d7_KjU(), 62914560, 0);
    }

    public static final ColorScheme dynamicDarkColorScheme34(Context context) {
        ColorResourceHelper colorResourceHelper = ColorResourceHelper.INSTANCE;
        long jM1152getColorWaAFU9c = colorResourceHelper.m1152getColorWaAFU9c(context, R.color.system_primary_dark);
        long jM1152getColorWaAFU9c2 = colorResourceHelper.m1152getColorWaAFU9c(context, R.color.system_on_primary_dark);
        long jM1152getColorWaAFU9c3 = colorResourceHelper.m1152getColorWaAFU9c(context, R.color.system_primary_container_dark);
        long jM1152getColorWaAFU9c4 = colorResourceHelper.m1152getColorWaAFU9c(context, R.color.system_on_primary_container_dark);
        long jM1152getColorWaAFU9c5 = colorResourceHelper.m1152getColorWaAFU9c(context, R.color.system_primary_light);
        long jM1152getColorWaAFU9c6 = colorResourceHelper.m1152getColorWaAFU9c(context, R.color.system_secondary_dark);
        long jM1152getColorWaAFU9c7 = colorResourceHelper.m1152getColorWaAFU9c(context, R.color.system_on_secondary_dark);
        long jM1152getColorWaAFU9c8 = colorResourceHelper.m1152getColorWaAFU9c(context, R.color.system_secondary_container_dark);
        long jM1152getColorWaAFU9c9 = colorResourceHelper.m1152getColorWaAFU9c(context, R.color.system_on_secondary_container_dark);
        long jM1152getColorWaAFU9c10 = colorResourceHelper.m1152getColorWaAFU9c(context, R.color.system_tertiary_dark);
        long jM1152getColorWaAFU9c11 = colorResourceHelper.m1152getColorWaAFU9c(context, R.color.system_on_tertiary_dark);
        long jM1152getColorWaAFU9c12 = colorResourceHelper.m1152getColorWaAFU9c(context, R.color.system_tertiary_container_dark);
        long jM1152getColorWaAFU9c13 = colorResourceHelper.m1152getColorWaAFU9c(context, R.color.system_on_tertiary_container_dark);
        long jM1152getColorWaAFU9c14 = colorResourceHelper.m1152getColorWaAFU9c(context, R.color.system_background_dark);
        long jM1152getColorWaAFU9c15 = colorResourceHelper.m1152getColorWaAFU9c(context, R.color.system_on_background_dark);
        long jM1152getColorWaAFU9c16 = colorResourceHelper.m1152getColorWaAFU9c(context, R.color.system_surface_dark);
        long jM1152getColorWaAFU9c17 = colorResourceHelper.m1152getColorWaAFU9c(context, R.color.system_on_surface_dark);
        long jM1152getColorWaAFU9c18 = colorResourceHelper.m1152getColorWaAFU9c(context, R.color.system_surface_variant_dark);
        long jM1152getColorWaAFU9c19 = colorResourceHelper.m1152getColorWaAFU9c(context, R.color.system_on_surface_variant_dark);
        long jM1152getColorWaAFU9c20 = colorResourceHelper.m1152getColorWaAFU9c(context, R.color.system_surface_light);
        long jM1152getColorWaAFU9c21 = colorResourceHelper.m1152getColorWaAFU9c(context, R.color.system_on_surface_light);
        long jM1152getColorWaAFU9c22 = colorResourceHelper.m1152getColorWaAFU9c(context, R.color.system_outline_dark);
        long jM1152getColorWaAFU9c23 = colorResourceHelper.m1152getColorWaAFU9c(context, R.color.system_outline_variant_dark);
        long jM1152getColorWaAFU9c24 = colorResourceHelper.m1152getColorWaAFU9c(context, R.color.system_surface_bright_dark);
        long jM1152getColorWaAFU9c25 = colorResourceHelper.m1152getColorWaAFU9c(context, R.color.system_surface_dim_dark);
        return ColorSchemeKt.m1207darkColorScheme_VG5OTI$default(jM1152getColorWaAFU9c, jM1152getColorWaAFU9c2, jM1152getColorWaAFU9c3, jM1152getColorWaAFU9c4, jM1152getColorWaAFU9c5, jM1152getColorWaAFU9c6, jM1152getColorWaAFU9c7, jM1152getColorWaAFU9c8, jM1152getColorWaAFU9c9, jM1152getColorWaAFU9c10, jM1152getColorWaAFU9c11, jM1152getColorWaAFU9c12, jM1152getColorWaAFU9c13, jM1152getColorWaAFU9c14, jM1152getColorWaAFU9c15, jM1152getColorWaAFU9c16, jM1152getColorWaAFU9c17, jM1152getColorWaAFU9c18, jM1152getColorWaAFU9c19, colorResourceHelper.m1152getColorWaAFU9c(context, R.color.system_primary_dark), jM1152getColorWaAFU9c20, jM1152getColorWaAFU9c21, jM1152getColorWaAFU9c22, jM1152getColorWaAFU9c23, 0L, jM1152getColorWaAFU9c24, colorResourceHelper.m1152getColorWaAFU9c(context, R.color.system_surface_container_dark), colorResourceHelper.m1152getColorWaAFU9c(context, R.color.system_surface_container_high_dark), colorResourceHelper.m1152getColorWaAFU9c(context, R.color.system_surface_container_highest_dark), colorResourceHelper.m1152getColorWaAFU9c(context, R.color.system_surface_container_low_dark), colorResourceHelper.m1152getColorWaAFU9c(context, R.color.system_surface_container_lowest_dark), jM1152getColorWaAFU9c25, colorResourceHelper.m1152getColorWaAFU9c(context, R.color.system_primary_fixed), colorResourceHelper.m1152getColorWaAFU9c(context, R.color.system_primary_fixed_dim), colorResourceHelper.m1152getColorWaAFU9c(context, R.color.system_on_primary_fixed), colorResourceHelper.m1152getColorWaAFU9c(context, R.color.system_on_primary_fixed_variant), colorResourceHelper.m1152getColorWaAFU9c(context, R.color.system_secondary_fixed), colorResourceHelper.m1152getColorWaAFU9c(context, R.color.system_secondary_fixed_dim), colorResourceHelper.m1152getColorWaAFU9c(context, R.color.system_on_secondary_fixed), colorResourceHelper.m1152getColorWaAFU9c(context, R.color.system_on_secondary_fixed_variant), colorResourceHelper.m1152getColorWaAFU9c(context, R.color.system_tertiary_fixed), colorResourceHelper.m1152getColorWaAFU9c(context, R.color.system_tertiary_fixed_dim), colorResourceHelper.m1152getColorWaAFU9c(context, R.color.system_on_tertiary_fixed), colorResourceHelper.m1152getColorWaAFU9c(context, R.color.system_on_tertiary_fixed_variant), 331350016, 0);
    }

    public static final ColorScheme dynamicLightColorScheme(Context context) {
        return dynamicLightColorScheme34(context);
    }

    public static final ColorScheme dynamicLightColorScheme31(TonalPalette tonalPalette) {
        long jM1806getPrimary400d7_KjU = tonalPalette.m1806getPrimary400d7_KjU();
        long jM1803getPrimary1000d7_KjU = tonalPalette.m1803getPrimary1000d7_KjU();
        long jM1811getPrimary900d7_KjU = tonalPalette.m1811getPrimary900d7_KjU();
        long jM1802getPrimary100d7_KjU = tonalPalette.m1802getPrimary100d7_KjU();
        long jM1810getPrimary800d7_KjU = tonalPalette.m1810getPrimary800d7_KjU();
        long jM1819getSecondary400d7_KjU = tonalPalette.m1819getSecondary400d7_KjU();
        long jM1816getSecondary1000d7_KjU = tonalPalette.m1816getSecondary1000d7_KjU();
        long jM1824getSecondary900d7_KjU = tonalPalette.m1824getSecondary900d7_KjU();
        long jM1815getSecondary100d7_KjU = tonalPalette.m1815getSecondary100d7_KjU();
        long jM1832getTertiary400d7_KjU = tonalPalette.m1832getTertiary400d7_KjU();
        long jM1829getTertiary1000d7_KjU = tonalPalette.m1829getTertiary1000d7_KjU();
        long jM1837getTertiary900d7_KjU = tonalPalette.m1837getTertiary900d7_KjU();
        long jM1828getTertiary100d7_KjU = tonalPalette.m1828getTertiary100d7_KjU();
        long jM1799getNeutralVariant980d7_KjU = tonalPalette.m1799getNeutralVariant980d7_KjU();
        long jM1778getNeutralVariant100d7_KjU = tonalPalette.m1778getNeutralVariant100d7_KjU();
        long jM1799getNeutralVariant980d7_KjU2 = tonalPalette.m1799getNeutralVariant980d7_KjU();
        long jM1778getNeutralVariant100d7_KjU2 = tonalPalette.m1778getNeutralVariant100d7_KjU();
        long jM1794getNeutralVariant900d7_KjU = tonalPalette.m1794getNeutralVariant900d7_KjU();
        long jM1785getNeutralVariant300d7_KjU = tonalPalette.m1785getNeutralVariant300d7_KjU();
        long jM1782getNeutralVariant200d7_KjU = tonalPalette.m1782getNeutralVariant200d7_KjU();
        long jM1797getNeutralVariant950d7_KjU = tonalPalette.m1797getNeutralVariant950d7_KjU();
        long jM1788getNeutralVariant500d7_KjU = tonalPalette.m1788getNeutralVariant500d7_KjU();
        long jM1792getNeutralVariant800d7_KjU = tonalPalette.m1792getNeutralVariant800d7_KjU();
        long jM1777getNeutralVariant00d7_KjU = tonalPalette.m1777getNeutralVariant00d7_KjU();
        long jM1799getNeutralVariant980d7_KjU3 = tonalPalette.m1799getNeutralVariant980d7_KjU();
        long jM1793getNeutralVariant870d7_KjU = tonalPalette.m1793getNeutralVariant870d7_KjU();
        return ColorSchemeKt.m1209lightColorScheme_VG5OTI$default(jM1806getPrimary400d7_KjU, jM1803getPrimary1000d7_KjU, jM1811getPrimary900d7_KjU, jM1802getPrimary100d7_KjU, jM1810getPrimary800d7_KjU, jM1819getSecondary400d7_KjU, jM1816getSecondary1000d7_KjU, jM1824getSecondary900d7_KjU, jM1815getSecondary100d7_KjU, jM1832getTertiary400d7_KjU, jM1829getTertiary1000d7_KjU, jM1837getTertiary900d7_KjU, jM1828getTertiary100d7_KjU, jM1799getNeutralVariant980d7_KjU, jM1778getNeutralVariant100d7_KjU, jM1799getNeutralVariant980d7_KjU2, jM1778getNeutralVariant100d7_KjU2, jM1794getNeutralVariant900d7_KjU, jM1785getNeutralVariant300d7_KjU, tonalPalette.m1806getPrimary400d7_KjU(), jM1782getNeutralVariant200d7_KjU, jM1797getNeutralVariant950d7_KjU, 0L, jM1788getNeutralVariant500d7_KjU, jM1792getNeutralVariant800d7_KjU, jM1777getNeutralVariant00d7_KjU, jM1799getNeutralVariant980d7_KjU3, tonalPalette.m1796getNeutralVariant940d7_KjU(), tonalPalette.m1795getNeutralVariant920d7_KjU(), tonalPalette.m1794getNeutralVariant900d7_KjU(), tonalPalette.m1798getNeutralVariant960d7_KjU(), tonalPalette.m1779getNeutralVariant1000d7_KjU(), jM1793getNeutralVariant870d7_KjU, tonalPalette.m1811getPrimary900d7_KjU(), tonalPalette.m1810getPrimary800d7_KjU(), tonalPalette.m1802getPrimary100d7_KjU(), tonalPalette.m1805getPrimary300d7_KjU(), tonalPalette.m1824getSecondary900d7_KjU(), tonalPalette.m1823getSecondary800d7_KjU(), tonalPalette.m1815getSecondary100d7_KjU(), tonalPalette.m1818getSecondary300d7_KjU(), tonalPalette.m1837getTertiary900d7_KjU(), tonalPalette.m1836getTertiary800d7_KjU(), tonalPalette.m1828getTertiary100d7_KjU(), tonalPalette.m1831getTertiary300d7_KjU(), 62914560, 0);
    }

    public static final ColorScheme dynamicLightColorScheme34(Context context) {
        ColorResourceHelper colorResourceHelper = ColorResourceHelper.INSTANCE;
        long jM1152getColorWaAFU9c = colorResourceHelper.m1152getColorWaAFU9c(context, R.color.system_primary_light);
        long jM1152getColorWaAFU9c2 = colorResourceHelper.m1152getColorWaAFU9c(context, R.color.system_on_primary_light);
        long jM1152getColorWaAFU9c3 = colorResourceHelper.m1152getColorWaAFU9c(context, R.color.system_primary_container_light);
        long jM1152getColorWaAFU9c4 = colorResourceHelper.m1152getColorWaAFU9c(context, R.color.system_on_primary_container_light);
        long jM1152getColorWaAFU9c5 = colorResourceHelper.m1152getColorWaAFU9c(context, R.color.system_primary_dark);
        long jM1152getColorWaAFU9c6 = colorResourceHelper.m1152getColorWaAFU9c(context, R.color.system_secondary_light);
        long jM1152getColorWaAFU9c7 = colorResourceHelper.m1152getColorWaAFU9c(context, R.color.system_on_secondary_light);
        long jM1152getColorWaAFU9c8 = colorResourceHelper.m1152getColorWaAFU9c(context, R.color.system_secondary_container_light);
        long jM1152getColorWaAFU9c9 = colorResourceHelper.m1152getColorWaAFU9c(context, R.color.system_on_secondary_container_light);
        long jM1152getColorWaAFU9c10 = colorResourceHelper.m1152getColorWaAFU9c(context, R.color.system_tertiary_light);
        long jM1152getColorWaAFU9c11 = colorResourceHelper.m1152getColorWaAFU9c(context, R.color.system_on_tertiary_light);
        long jM1152getColorWaAFU9c12 = colorResourceHelper.m1152getColorWaAFU9c(context, R.color.system_tertiary_container_light);
        long jM1152getColorWaAFU9c13 = colorResourceHelper.m1152getColorWaAFU9c(context, R.color.system_on_tertiary_container_light);
        long jM1152getColorWaAFU9c14 = colorResourceHelper.m1152getColorWaAFU9c(context, R.color.system_background_light);
        long jM1152getColorWaAFU9c15 = colorResourceHelper.m1152getColorWaAFU9c(context, R.color.system_on_background_light);
        long jM1152getColorWaAFU9c16 = colorResourceHelper.m1152getColorWaAFU9c(context, R.color.system_surface_light);
        long jM1152getColorWaAFU9c17 = colorResourceHelper.m1152getColorWaAFU9c(context, R.color.system_on_surface_light);
        long jM1152getColorWaAFU9c18 = colorResourceHelper.m1152getColorWaAFU9c(context, R.color.system_surface_variant_light);
        long jM1152getColorWaAFU9c19 = colorResourceHelper.m1152getColorWaAFU9c(context, R.color.system_on_surface_variant_light);
        long jM1152getColorWaAFU9c20 = colorResourceHelper.m1152getColorWaAFU9c(context, R.color.system_surface_dark);
        long jM1152getColorWaAFU9c21 = colorResourceHelper.m1152getColorWaAFU9c(context, R.color.system_on_surface_dark);
        long jM1152getColorWaAFU9c22 = colorResourceHelper.m1152getColorWaAFU9c(context, R.color.system_outline_light);
        long jM1152getColorWaAFU9c23 = colorResourceHelper.m1152getColorWaAFU9c(context, R.color.system_outline_variant_light);
        long jM1152getColorWaAFU9c24 = colorResourceHelper.m1152getColorWaAFU9c(context, R.color.system_surface_bright_light);
        long jM1152getColorWaAFU9c25 = colorResourceHelper.m1152getColorWaAFU9c(context, R.color.system_surface_dim_light);
        return ColorSchemeKt.m1209lightColorScheme_VG5OTI$default(jM1152getColorWaAFU9c, jM1152getColorWaAFU9c2, jM1152getColorWaAFU9c3, jM1152getColorWaAFU9c4, jM1152getColorWaAFU9c5, jM1152getColorWaAFU9c6, jM1152getColorWaAFU9c7, jM1152getColorWaAFU9c8, jM1152getColorWaAFU9c9, jM1152getColorWaAFU9c10, jM1152getColorWaAFU9c11, jM1152getColorWaAFU9c12, jM1152getColorWaAFU9c13, jM1152getColorWaAFU9c14, jM1152getColorWaAFU9c15, jM1152getColorWaAFU9c16, jM1152getColorWaAFU9c17, jM1152getColorWaAFU9c18, jM1152getColorWaAFU9c19, colorResourceHelper.m1152getColorWaAFU9c(context, R.color.system_primary_light), jM1152getColorWaAFU9c20, jM1152getColorWaAFU9c21, 0L, jM1152getColorWaAFU9c22, jM1152getColorWaAFU9c23, 0L, jM1152getColorWaAFU9c24, colorResourceHelper.m1152getColorWaAFU9c(context, R.color.system_surface_container_light), colorResourceHelper.m1152getColorWaAFU9c(context, R.color.system_surface_container_high_light), colorResourceHelper.m1152getColorWaAFU9c(context, R.color.system_surface_container_highest_light), colorResourceHelper.m1152getColorWaAFU9c(context, R.color.system_surface_container_low_light), colorResourceHelper.m1152getColorWaAFU9c(context, R.color.system_surface_container_lowest_light), jM1152getColorWaAFU9c25, colorResourceHelper.m1152getColorWaAFU9c(context, R.color.system_primary_fixed), colorResourceHelper.m1152getColorWaAFU9c(context, R.color.system_primary_fixed_dim), colorResourceHelper.m1152getColorWaAFU9c(context, R.color.system_on_primary_fixed), colorResourceHelper.m1152getColorWaAFU9c(context, R.color.system_on_primary_fixed_variant), colorResourceHelper.m1152getColorWaAFU9c(context, R.color.system_secondary_fixed), colorResourceHelper.m1152getColorWaAFU9c(context, R.color.system_secondary_fixed_dim), colorResourceHelper.m1152getColorWaAFU9c(context, R.color.system_on_secondary_fixed), colorResourceHelper.m1152getColorWaAFU9c(context, R.color.system_on_secondary_fixed_variant), colorResourceHelper.m1152getColorWaAFU9c(context, R.color.system_tertiary_fixed), colorResourceHelper.m1152getColorWaAFU9c(context, R.color.system_tertiary_fixed_dim), colorResourceHelper.m1152getColorWaAFU9c(context, R.color.system_on_tertiary_fixed), colorResourceHelper.m1152getColorWaAFU9c(context, R.color.system_on_tertiary_fixed_variant), 331350016, 0);
    }

    public static final TonalPalette dynamicTonalPalette(Context context) {
        ColorResourceHelper colorResourceHelper = ColorResourceHelper.INSTANCE;
        long jM1152getColorWaAFU9c = colorResourceHelper.m1152getColorWaAFU9c(context, R.color.system_neutral1_0);
        long jM1152getColorWaAFU9c2 = colorResourceHelper.m1152getColorWaAFU9c(context, R.color.system_neutral1_10);
        long jM1254setLuminanceDxMtmZc = m1254setLuminanceDxMtmZc(98.0f, colorResourceHelper.m1152getColorWaAFU9c(context, R.color.system_neutral1_600));
        long jM1254setLuminanceDxMtmZc2 = m1254setLuminanceDxMtmZc(96.0f, colorResourceHelper.m1152getColorWaAFU9c(context, R.color.system_neutral1_600));
        long jM1152getColorWaAFU9c3 = colorResourceHelper.m1152getColorWaAFU9c(context, R.color.system_neutral1_50);
        long jM1254setLuminanceDxMtmZc3 = m1254setLuminanceDxMtmZc(94.0f, colorResourceHelper.m1152getColorWaAFU9c(context, R.color.system_neutral1_600));
        long jM1254setLuminanceDxMtmZc4 = m1254setLuminanceDxMtmZc(92.0f, colorResourceHelper.m1152getColorWaAFU9c(context, R.color.system_neutral1_600));
        long jM1152getColorWaAFU9c4 = colorResourceHelper.m1152getColorWaAFU9c(context, R.color.system_neutral1_100);
        long jM1254setLuminanceDxMtmZc5 = m1254setLuminanceDxMtmZc(87.0f, colorResourceHelper.m1152getColorWaAFU9c(context, R.color.system_neutral1_600));
        long jM1152getColorWaAFU9c5 = colorResourceHelper.m1152getColorWaAFU9c(context, R.color.system_neutral1_200);
        long jM1152getColorWaAFU9c6 = colorResourceHelper.m1152getColorWaAFU9c(context, R.color.system_neutral1_300);
        long jM1152getColorWaAFU9c7 = colorResourceHelper.m1152getColorWaAFU9c(context, R.color.system_neutral1_400);
        long jM1152getColorWaAFU9c8 = colorResourceHelper.m1152getColorWaAFU9c(context, R.color.system_neutral1_500);
        long jM1152getColorWaAFU9c9 = colorResourceHelper.m1152getColorWaAFU9c(context, R.color.system_neutral1_600);
        long jM1152getColorWaAFU9c10 = colorResourceHelper.m1152getColorWaAFU9c(context, R.color.system_neutral1_700);
        long jM1254setLuminanceDxMtmZc6 = m1254setLuminanceDxMtmZc(24.0f, colorResourceHelper.m1152getColorWaAFU9c(context, R.color.system_neutral1_600));
        long jM1254setLuminanceDxMtmZc7 = m1254setLuminanceDxMtmZc(22.0f, colorResourceHelper.m1152getColorWaAFU9c(context, R.color.system_neutral1_600));
        long jM1152getColorWaAFU9c11 = colorResourceHelper.m1152getColorWaAFU9c(context, R.color.system_neutral1_800);
        long jM1254setLuminanceDxMtmZc8 = m1254setLuminanceDxMtmZc(17.0f, colorResourceHelper.m1152getColorWaAFU9c(context, R.color.system_neutral1_600));
        long jM1254setLuminanceDxMtmZc9 = m1254setLuminanceDxMtmZc(12.0f, colorResourceHelper.m1152getColorWaAFU9c(context, R.color.system_neutral1_600));
        long jM1152getColorWaAFU9c12 = colorResourceHelper.m1152getColorWaAFU9c(context, R.color.system_neutral1_900);
        long jM1254setLuminanceDxMtmZc10 = m1254setLuminanceDxMtmZc(6.0f, colorResourceHelper.m1152getColorWaAFU9c(context, R.color.system_neutral1_600));
        long jM1254setLuminanceDxMtmZc11 = m1254setLuminanceDxMtmZc(4.0f, colorResourceHelper.m1152getColorWaAFU9c(context, R.color.system_neutral1_600));
        long jM1152getColorWaAFU9c13 = colorResourceHelper.m1152getColorWaAFU9c(context, R.color.system_neutral1_1000);
        long jM1152getColorWaAFU9c14 = colorResourceHelper.m1152getColorWaAFU9c(context, R.color.system_neutral2_0);
        long jM1152getColorWaAFU9c15 = colorResourceHelper.m1152getColorWaAFU9c(context, R.color.system_neutral2_10);
        long jM1254setLuminanceDxMtmZc12 = m1254setLuminanceDxMtmZc(98.0f, colorResourceHelper.m1152getColorWaAFU9c(context, R.color.system_neutral2_600));
        long jM1254setLuminanceDxMtmZc13 = m1254setLuminanceDxMtmZc(96.0f, colorResourceHelper.m1152getColorWaAFU9c(context, R.color.system_neutral2_600));
        long jM1152getColorWaAFU9c16 = colorResourceHelper.m1152getColorWaAFU9c(context, R.color.system_neutral2_50);
        long jM1254setLuminanceDxMtmZc14 = m1254setLuminanceDxMtmZc(94.0f, colorResourceHelper.m1152getColorWaAFU9c(context, R.color.system_neutral2_600));
        long jM1254setLuminanceDxMtmZc15 = m1254setLuminanceDxMtmZc(92.0f, colorResourceHelper.m1152getColorWaAFU9c(context, R.color.system_neutral2_600));
        long jM1152getColorWaAFU9c17 = colorResourceHelper.m1152getColorWaAFU9c(context, R.color.system_neutral2_100);
        long jM1254setLuminanceDxMtmZc16 = m1254setLuminanceDxMtmZc(87.0f, colorResourceHelper.m1152getColorWaAFU9c(context, R.color.system_neutral2_600));
        long jM1152getColorWaAFU9c18 = colorResourceHelper.m1152getColorWaAFU9c(context, R.color.system_neutral2_200);
        long jM1152getColorWaAFU9c19 = colorResourceHelper.m1152getColorWaAFU9c(context, R.color.system_neutral2_300);
        long jM1152getColorWaAFU9c20 = colorResourceHelper.m1152getColorWaAFU9c(context, R.color.system_neutral2_400);
        long jM1152getColorWaAFU9c21 = colorResourceHelper.m1152getColorWaAFU9c(context, R.color.system_neutral2_500);
        long jM1152getColorWaAFU9c22 = colorResourceHelper.m1152getColorWaAFU9c(context, R.color.system_neutral2_600);
        long jM1152getColorWaAFU9c23 = colorResourceHelper.m1152getColorWaAFU9c(context, R.color.system_neutral2_700);
        long jM1254setLuminanceDxMtmZc17 = m1254setLuminanceDxMtmZc(24.0f, colorResourceHelper.m1152getColorWaAFU9c(context, R.color.system_neutral2_600));
        long jM1254setLuminanceDxMtmZc18 = m1254setLuminanceDxMtmZc(22.0f, colorResourceHelper.m1152getColorWaAFU9c(context, R.color.system_neutral2_600));
        long jM1152getColorWaAFU9c24 = colorResourceHelper.m1152getColorWaAFU9c(context, R.color.system_neutral2_800);
        long jM1254setLuminanceDxMtmZc19 = m1254setLuminanceDxMtmZc(17.0f, colorResourceHelper.m1152getColorWaAFU9c(context, R.color.system_neutral2_600));
        long jM1254setLuminanceDxMtmZc20 = m1254setLuminanceDxMtmZc(12.0f, colorResourceHelper.m1152getColorWaAFU9c(context, R.color.system_neutral2_600));
        long jM1152getColorWaAFU9c25 = colorResourceHelper.m1152getColorWaAFU9c(context, R.color.system_neutral2_900);
        long jM1254setLuminanceDxMtmZc21 = m1254setLuminanceDxMtmZc(6.0f, colorResourceHelper.m1152getColorWaAFU9c(context, R.color.system_neutral2_600));
        long jM1254setLuminanceDxMtmZc22 = m1254setLuminanceDxMtmZc(4.0f, colorResourceHelper.m1152getColorWaAFU9c(context, R.color.system_neutral2_600));
        long jM1152getColorWaAFU9c26 = colorResourceHelper.m1152getColorWaAFU9c(context, R.color.system_neutral2_1000);
        long jM1152getColorWaAFU9c27 = colorResourceHelper.m1152getColorWaAFU9c(context, R.color.system_accent1_0);
        long jM1152getColorWaAFU9c28 = colorResourceHelper.m1152getColorWaAFU9c(context, R.color.system_accent1_10);
        long jM1152getColorWaAFU9c29 = colorResourceHelper.m1152getColorWaAFU9c(context, R.color.system_accent1_50);
        long jM1152getColorWaAFU9c30 = colorResourceHelper.m1152getColorWaAFU9c(context, R.color.system_accent1_100);
        long jM1152getColorWaAFU9c31 = colorResourceHelper.m1152getColorWaAFU9c(context, R.color.system_accent1_200);
        long jM1152getColorWaAFU9c32 = colorResourceHelper.m1152getColorWaAFU9c(context, R.color.system_accent1_300);
        long jM1152getColorWaAFU9c33 = colorResourceHelper.m1152getColorWaAFU9c(context, R.color.system_accent1_400);
        long jM1152getColorWaAFU9c34 = colorResourceHelper.m1152getColorWaAFU9c(context, R.color.system_accent1_500);
        long jM1152getColorWaAFU9c35 = colorResourceHelper.m1152getColorWaAFU9c(context, R.color.system_accent1_600);
        long jM1152getColorWaAFU9c36 = colorResourceHelper.m1152getColorWaAFU9c(context, R.color.system_accent1_700);
        long jM1152getColorWaAFU9c37 = colorResourceHelper.m1152getColorWaAFU9c(context, R.color.system_accent1_800);
        long jM1152getColorWaAFU9c38 = colorResourceHelper.m1152getColorWaAFU9c(context, R.color.system_accent1_900);
        long jM1152getColorWaAFU9c39 = colorResourceHelper.m1152getColorWaAFU9c(context, R.color.system_accent1_1000);
        long jM1152getColorWaAFU9c40 = colorResourceHelper.m1152getColorWaAFU9c(context, R.color.system_accent2_0);
        long jM1152getColorWaAFU9c41 = colorResourceHelper.m1152getColorWaAFU9c(context, R.color.system_accent2_10);
        long jM1152getColorWaAFU9c42 = colorResourceHelper.m1152getColorWaAFU9c(context, R.color.system_accent2_50);
        long jM1152getColorWaAFU9c43 = colorResourceHelper.m1152getColorWaAFU9c(context, R.color.system_accent2_100);
        long jM1152getColorWaAFU9c44 = colorResourceHelper.m1152getColorWaAFU9c(context, R.color.system_accent2_200);
        long jM1152getColorWaAFU9c45 = colorResourceHelper.m1152getColorWaAFU9c(context, R.color.system_accent2_300);
        long jM1152getColorWaAFU9c46 = colorResourceHelper.m1152getColorWaAFU9c(context, R.color.system_accent2_400);
        long jM1152getColorWaAFU9c47 = colorResourceHelper.m1152getColorWaAFU9c(context, R.color.system_accent2_500);
        long jM1152getColorWaAFU9c48 = colorResourceHelper.m1152getColorWaAFU9c(context, R.color.system_accent2_600);
        long jM1152getColorWaAFU9c49 = colorResourceHelper.m1152getColorWaAFU9c(context, R.color.system_accent2_700);
        long jM1152getColorWaAFU9c50 = colorResourceHelper.m1152getColorWaAFU9c(context, R.color.system_accent2_800);
        long jM1152getColorWaAFU9c51 = colorResourceHelper.m1152getColorWaAFU9c(context, R.color.system_accent2_900);
        long jM1152getColorWaAFU9c52 = colorResourceHelper.m1152getColorWaAFU9c(context, R.color.system_accent2_1000);
        long jM1152getColorWaAFU9c53 = colorResourceHelper.m1152getColorWaAFU9c(context, R.color.system_accent3_0);
        long jM1152getColorWaAFU9c54 = colorResourceHelper.m1152getColorWaAFU9c(context, R.color.system_accent3_10);
        long jM1152getColorWaAFU9c55 = colorResourceHelper.m1152getColorWaAFU9c(context, R.color.system_accent3_50);
        long jM1152getColorWaAFU9c56 = colorResourceHelper.m1152getColorWaAFU9c(context, R.color.system_accent3_100);
        long jM1152getColorWaAFU9c57 = colorResourceHelper.m1152getColorWaAFU9c(context, R.color.system_accent3_200);
        long jM1152getColorWaAFU9c58 = colorResourceHelper.m1152getColorWaAFU9c(context, R.color.system_accent3_300);
        long jM1152getColorWaAFU9c59 = colorResourceHelper.m1152getColorWaAFU9c(context, R.color.system_accent3_400);
        long jM1152getColorWaAFU9c60 = colorResourceHelper.m1152getColorWaAFU9c(context, R.color.system_accent3_500);
        long jM1152getColorWaAFU9c61 = colorResourceHelper.m1152getColorWaAFU9c(context, R.color.system_accent3_600);
        long jM1152getColorWaAFU9c62 = colorResourceHelper.m1152getColorWaAFU9c(context, R.color.system_accent3_700);
        long jM1152getColorWaAFU9c63 = colorResourceHelper.m1152getColorWaAFU9c(context, R.color.system_accent3_800);
        long jM1152getColorWaAFU9c64 = colorResourceHelper.m1152getColorWaAFU9c(context, R.color.system_accent3_900);
        long jM1152getColorWaAFU9c65 = colorResourceHelper.m1152getColorWaAFU9c(context, R.color.system_accent3_1000);
        TonalPalette tonalPalette = new TonalPalette();
        tonalPalette.neutral100 = jM1152getColorWaAFU9c;
        tonalPalette.neutral99 = jM1152getColorWaAFU9c2;
        tonalPalette.neutral98 = jM1254setLuminanceDxMtmZc;
        tonalPalette.neutral96 = jM1254setLuminanceDxMtmZc2;
        tonalPalette.neutral95 = jM1152getColorWaAFU9c3;
        tonalPalette.neutral94 = jM1254setLuminanceDxMtmZc3;
        tonalPalette.neutral92 = jM1254setLuminanceDxMtmZc4;
        tonalPalette.neutral90 = jM1152getColorWaAFU9c4;
        tonalPalette.neutral87 = jM1254setLuminanceDxMtmZc5;
        tonalPalette.neutral80 = jM1152getColorWaAFU9c5;
        tonalPalette.neutral70 = jM1152getColorWaAFU9c6;
        tonalPalette.neutral60 = jM1152getColorWaAFU9c7;
        tonalPalette.neutral50 = jM1152getColorWaAFU9c8;
        tonalPalette.neutral40 = jM1152getColorWaAFU9c9;
        tonalPalette.neutral30 = jM1152getColorWaAFU9c10;
        tonalPalette.neutral24 = jM1254setLuminanceDxMtmZc6;
        tonalPalette.neutral22 = jM1254setLuminanceDxMtmZc7;
        tonalPalette.neutral20 = jM1152getColorWaAFU9c11;
        tonalPalette.neutral17 = jM1254setLuminanceDxMtmZc8;
        tonalPalette.neutral12 = jM1254setLuminanceDxMtmZc9;
        tonalPalette.neutral10 = jM1152getColorWaAFU9c12;
        tonalPalette.neutral6 = jM1254setLuminanceDxMtmZc10;
        tonalPalette.neutral4 = jM1254setLuminanceDxMtmZc11;
        tonalPalette.neutral0 = jM1152getColorWaAFU9c13;
        tonalPalette.neutralVariant100 = jM1152getColorWaAFU9c14;
        tonalPalette.neutralVariant99 = jM1152getColorWaAFU9c15;
        tonalPalette.neutralVariant98 = jM1254setLuminanceDxMtmZc12;
        tonalPalette.neutralVariant96 = jM1254setLuminanceDxMtmZc13;
        tonalPalette.neutralVariant95 = jM1152getColorWaAFU9c16;
        tonalPalette.neutralVariant94 = jM1254setLuminanceDxMtmZc14;
        tonalPalette.neutralVariant92 = jM1254setLuminanceDxMtmZc15;
        tonalPalette.neutralVariant90 = jM1152getColorWaAFU9c17;
        tonalPalette.neutralVariant87 = jM1254setLuminanceDxMtmZc16;
        tonalPalette.neutralVariant80 = jM1152getColorWaAFU9c18;
        tonalPalette.neutralVariant70 = jM1152getColorWaAFU9c19;
        tonalPalette.neutralVariant60 = jM1152getColorWaAFU9c20;
        tonalPalette.neutralVariant50 = jM1152getColorWaAFU9c21;
        tonalPalette.neutralVariant40 = jM1152getColorWaAFU9c22;
        tonalPalette.neutralVariant30 = jM1152getColorWaAFU9c23;
        tonalPalette.neutralVariant24 = jM1254setLuminanceDxMtmZc17;
        tonalPalette.neutralVariant22 = jM1254setLuminanceDxMtmZc18;
        tonalPalette.neutralVariant20 = jM1152getColorWaAFU9c24;
        tonalPalette.neutralVariant17 = jM1254setLuminanceDxMtmZc19;
        tonalPalette.neutralVariant12 = jM1254setLuminanceDxMtmZc20;
        tonalPalette.neutralVariant10 = jM1152getColorWaAFU9c25;
        tonalPalette.neutralVariant6 = jM1254setLuminanceDxMtmZc21;
        tonalPalette.neutralVariant4 = jM1254setLuminanceDxMtmZc22;
        tonalPalette.neutralVariant0 = jM1152getColorWaAFU9c26;
        tonalPalette.primary100 = jM1152getColorWaAFU9c27;
        tonalPalette.primary99 = jM1152getColorWaAFU9c28;
        tonalPalette.primary95 = jM1152getColorWaAFU9c29;
        tonalPalette.primary90 = jM1152getColorWaAFU9c30;
        tonalPalette.primary80 = jM1152getColorWaAFU9c31;
        tonalPalette.primary70 = jM1152getColorWaAFU9c32;
        tonalPalette.primary60 = jM1152getColorWaAFU9c33;
        tonalPalette.primary50 = jM1152getColorWaAFU9c34;
        tonalPalette.primary40 = jM1152getColorWaAFU9c35;
        tonalPalette.primary30 = jM1152getColorWaAFU9c36;
        tonalPalette.primary20 = jM1152getColorWaAFU9c37;
        tonalPalette.primary10 = jM1152getColorWaAFU9c38;
        tonalPalette.primary0 = jM1152getColorWaAFU9c39;
        tonalPalette.secondary100 = jM1152getColorWaAFU9c40;
        tonalPalette.secondary99 = jM1152getColorWaAFU9c41;
        tonalPalette.secondary95 = jM1152getColorWaAFU9c42;
        tonalPalette.secondary90 = jM1152getColorWaAFU9c43;
        tonalPalette.secondary80 = jM1152getColorWaAFU9c44;
        tonalPalette.secondary70 = jM1152getColorWaAFU9c45;
        tonalPalette.secondary60 = jM1152getColorWaAFU9c46;
        tonalPalette.secondary50 = jM1152getColorWaAFU9c47;
        tonalPalette.secondary40 = jM1152getColorWaAFU9c48;
        tonalPalette.secondary30 = jM1152getColorWaAFU9c49;
        tonalPalette.secondary20 = jM1152getColorWaAFU9c50;
        tonalPalette.secondary10 = jM1152getColorWaAFU9c51;
        tonalPalette.secondary0 = jM1152getColorWaAFU9c52;
        tonalPalette.tertiary100 = jM1152getColorWaAFU9c53;
        tonalPalette.tertiary99 = jM1152getColorWaAFU9c54;
        tonalPalette.tertiary95 = jM1152getColorWaAFU9c55;
        tonalPalette.tertiary90 = jM1152getColorWaAFU9c56;
        tonalPalette.tertiary80 = jM1152getColorWaAFU9c57;
        tonalPalette.tertiary70 = jM1152getColorWaAFU9c58;
        tonalPalette.tertiary60 = jM1152getColorWaAFU9c59;
        tonalPalette.tertiary50 = jM1152getColorWaAFU9c60;
        tonalPalette.tertiary40 = jM1152getColorWaAFU9c61;
        tonalPalette.tertiary30 = jM1152getColorWaAFU9c62;
        tonalPalette.tertiary20 = jM1152getColorWaAFU9c63;
        tonalPalette.tertiary10 = jM1152getColorWaAFU9c64;
        tonalPalette.tertiary0 = jM1152getColorWaAFU9c65;
        VarHandle.storeStoreFence();
        return tonalPalette;
    }

    /* renamed from: setLuminance-DxMtmZc, reason: not valid java name */
    public static final long m1254setLuminanceDxMtmZc(float f, long j) {
        int iIntFromLstar;
        float f2;
        boolean z;
        double d = f;
        boolean z2 = true;
        if ((d < 1.0E-4d) || (d > 99.9999d)) {
            CamUtils.INSTANCE.getClass();
            return ColorKt.Color(CamUtils.argbFromLstar(d));
        }
        Cam.Companion companion = Cam.Companion;
        Cam camFromInt = companion.fromInt(ColorKt.m3041toArgb8_81llA(j));
        float hue = camFromInt.getHue();
        float chroma = camFromInt.getChroma();
        Frame.Companion companion2 = Frame.Companion;
        Frame frame = companion2.getDefault();
        if (Intrinsics.areEqual(frame, companion2.getDefault())) {
            HctSolver.INSTANCE.getClass();
            iIntFromLstar = HctSolver.solveToInt(hue, chroma, d);
        } else if (chroma < 1.0d || Math.round(f) <= 0.0d || Math.round(f) >= 100.0d) {
            CamUtils.INSTANCE.getClass();
            iIntFromLstar = CamUtils.intFromLstar(f);
        } else {
            float f3 = 0.0f;
            float fMin = hue < 0.0f ? 0.0f : Math.min(360.0f, hue);
            float f4 = 0.0f;
            float fM = chroma;
            Cam cam = null;
            while (true) {
                if (Math.abs(f4 - chroma) >= 0.4000000059604645d) {
                    float f5 = 100.0f;
                    float f6 = 1000.0f;
                    float f7 = f3;
                    float f8 = 1000.0f;
                    Cam cam2 = null;
                    while (true) {
                        f2 = f3;
                        float f9 = fMin;
                        if (Math.abs(f7 - f5) <= 0.009999999776482582d) {
                            fMin = f9;
                            z = z2;
                            break;
                        }
                        float fM2 = ChangeSize$$ExternalSyntheticOutline0.m(f5, f7, 2.0f, f7);
                        fMin = f9;
                        int iViewed = Cam.Companion.fromJch(fM2, fM, fMin).viewed(Frame.Companion.getDefault());
                        CamUtils.INSTANCE.getClass();
                        float fLstarFromInt = CamUtils.lstarFromInt(iViewed);
                        z = z2;
                        float fAbs = (float) Math.abs(f - fLstarFromInt);
                        if (fAbs < 0.2f) {
                            Cam camFromInt2 = companion.fromInt(iViewed);
                            float fDistance = camFromInt2.distance(Cam.Companion.fromJch(camFromInt2.getJ(), camFromInt2.getChroma(), fMin));
                            if (fDistance <= 1.0f) {
                                f6 = fAbs;
                                cam2 = camFromInt2;
                                f8 = fDistance;
                            }
                        }
                        if (f6 == f2 && f8 == f2) {
                            break;
                        }
                        if (fLstarFromInt < f) {
                            f3 = f2;
                            z2 = z;
                            f7 = fM2;
                        } else {
                            f3 = f2;
                            z2 = z;
                            f5 = fM2;
                        }
                    }
                    Cam cam3 = cam2;
                    if (!z) {
                        if (cam3 == null) {
                            chroma = fM;
                        } else {
                            cam = cam3;
                            f4 = fM;
                        }
                        fM = ChangeSize$$ExternalSyntheticOutline0.m(chroma, f4, 2.0f, f4);
                        f3 = f2;
                        z2 = z;
                    } else {
                        if (cam3 != null) {
                            iIntFromLstar = cam3.viewed(frame);
                            break;
                        }
                        fM = ChangeSize$$ExternalSyntheticOutline0.m(chroma, f4, 2.0f, f4);
                        z2 = false;
                        f3 = f2;
                    }
                } else if (cam == null) {
                    CamUtils.INSTANCE.getClass();
                    iIntFromLstar = CamUtils.intFromLstar(f);
                } else {
                    iIntFromLstar = cam.viewed(frame);
                }
            }
        }
        return ColorKt.Color(iIntFromLstar);
    }
}
