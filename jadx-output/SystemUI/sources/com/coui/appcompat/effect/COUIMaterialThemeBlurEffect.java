package com.coui.appcompat.effect;

import android.content.Context;
import android.graphics.BlendMode;
import android.graphics.Color;
import android.view.View;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.coui.appcompat.COUIMaterialBlurEffect;
import com.coui.appcompat.COUIMaterialEffect;
import com.coui.appcompat.contextutil.COUIContextUtil;
import com.coui.appcompat.darkmode.COUIDarkModeUtil;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public abstract class COUIMaterialThemeBlurEffect {
    private static final Companion.ThemeBlurEffectParams CONTENT_DISABLED_PRIMARY_PARAMS_DARK;
    private static final Companion.ThemeBlurEffectParams CONTENT_DISABLED_PRIMARY_PARAMS_LIGHT;
    private static final Companion.ThemeBlurEffectParams CONTENT_PRIMARY_PARAMS_DARK;
    private static final Companion.ThemeBlurEffectParams CONTENT_PRIMARY_PARAMS_LIGHT;
    public static final Companion Companion = new Companion();
    private static final Companion.ThemeBlurEffectParams FRAMEWORK_DISABLED_FAB_DARK;
    private static final Companion.ThemeBlurEffectParams FRAMEWORK_DISABLED_FAB_LIGHT;
    private static final Companion.ThemeBlurEffectParams FRAMEWORK_FAB_PARAMS_DARK;
    private static final Companion.ThemeBlurEffectParams FRAMEWORK_FAB_PARAMS_LIGHT;
    private static final Companion.ThemeBlurEffectParams NO_EFFECT;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ThemeBlurEffectType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ThemeBlurEffectType[] $VALUES;
        public static final ThemeBlurEffectType TYPE_CONTENT_DISABLED_PRIMARY_BUTTON;
        public static final ThemeBlurEffectType TYPE_CONTENT_PRIMARY_BUTTON;

        static {
            ThemeBlurEffectType themeBlurEffectType = new ThemeBlurEffectType("TYPE_NO_EFFECT", 0);
            ThemeBlurEffectType themeBlurEffectType2 = new ThemeBlurEffectType("TYPE_FRAMEWORK_FAB", 1);
            ThemeBlurEffectType themeBlurEffectType3 = new ThemeBlurEffectType("TYPE_FRAMEWORK_DISABLED_FAB", 2);
            ThemeBlurEffectType themeBlurEffectType4 = new ThemeBlurEffectType("TYPE_CONTENT_PRIMARY_BUTTON", 3);
            TYPE_CONTENT_PRIMARY_BUTTON = themeBlurEffectType4;
            ThemeBlurEffectType themeBlurEffectType5 = new ThemeBlurEffectType("TYPE_CONTENT_DISABLED_PRIMARY_BUTTON", 4);
            TYPE_CONTENT_DISABLED_PRIMARY_BUTTON = themeBlurEffectType5;
            ThemeBlurEffectType[] themeBlurEffectTypeArr = {themeBlurEffectType, themeBlurEffectType2, themeBlurEffectType3, themeBlurEffectType4, themeBlurEffectType5};
            $VALUES = themeBlurEffectTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(themeBlurEffectTypeArr);
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static ThemeBlurEffectType valueOf(String str) {
            return (ThemeBlurEffectType) Enum.valueOf(ThemeBlurEffectType.class, str);
        }

        public static ThemeBlurEffectType[] values() {
            return (ThemeBlurEffectType[]) $VALUES.clone();
        }
    }

    static {
        BlendMode blendMode = BlendMode.SRC_OVER;
        NO_EFFECT = new Companion.ThemeBlurEffectParams(0.0f, 0, false, blendMode, 0, false, blendMode, 0);
        int color = Color.parseColor("#1AFFFFFF");
        BlendMode blendMode2 = BlendMode.OVERLAY;
        FRAMEWORK_FAB_PARAMS_LIGHT = new Companion.ThemeBlurEffectParams(10.0f, R.attr.couiColorContainerTheme, true, blendMode, color, false, blendMode2, 229);
        FRAMEWORK_DISABLED_FAB_LIGHT = new Companion.ThemeBlurEffectParams(10.0f, R.attr.couiColorContainerTheme, true, blendMode, Color.parseColor("#19FFFFFF"), false, blendMode2, 77);
        CONTENT_PRIMARY_PARAMS_LIGHT = new Companion.ThemeBlurEffectParams(10.0f, R.attr.couiColorContainerTheme, true, blendMode, Color.parseColor("#00FFFFFF"), false, blendMode2, 229);
        CONTENT_DISABLED_PRIMARY_PARAMS_LIGHT = new Companion.ThemeBlurEffectParams(10.0f, R.attr.couiColorContainerTheme, true, blendMode, Color.parseColor("#19FFFFFF"), false, blendMode2, 77);
        FRAMEWORK_FAB_PARAMS_DARK = new Companion.ThemeBlurEffectParams(10.0f, R.attr.couiColorContainerTheme, true, blendMode, Color.parseColor("#19FFFFFF"), false, blendMode2, 230);
        FRAMEWORK_DISABLED_FAB_DARK = new Companion.ThemeBlurEffectParams(10.0f, R.attr.couiColorContainerTheme, true, blendMode, Color.parseColor("#19FFFFFF"), false, blendMode2, 77);
        CONTENT_PRIMARY_PARAMS_DARK = new Companion.ThemeBlurEffectParams(10.0f, R.attr.couiColorContainerTheme, true, blendMode, Color.parseColor("#19FFFFFF"), false, blendMode2, 230);
        CONTENT_DISABLED_PRIMARY_PARAMS_DARK = new Companion.ThemeBlurEffectParams(10.0f, R.attr.couiColorContainerTheme, true, blendMode, Color.parseColor("#19FFFFFF"), false, blendMode2, 77);
    }

    public static final Companion.ThemeBlurEffectParams getBlurEffectParamsByType(Context context, ThemeBlurEffectType themeBlurEffectType) {
        return Companion.getBlurEffectParamsByType(context, themeBlurEffectType);
    }

    public static final void setViewBlurEffect(View view, COUIMaterialBlurEffect.BaseBlurEffectParams baseBlurEffectParams, COUIMaterialBlurEffect.BaseBlurEffectParams baseBlurEffectParams2, COUIMaterialBlurEffect.BaseBlurEffectParams baseBlurEffectParams3, float f) {
        Companion.setViewBlurEffect(view, baseBlurEffectParams, baseBlurEffectParams2, baseBlurEffectParams3, f);
    }

    public static final View setViewBlurEffectExt(View view, COUIMaterialBlurEffect.BaseBlurEffectParams baseBlurEffectParams, COUIMaterialBlurEffect.BaseBlurEffectParams baseBlurEffectParams2, COUIMaterialBlurEffect.BaseBlurEffectParams baseBlurEffectParams3, float f) {
        return Companion.setViewBlurEffectExt(view, baseBlurEffectParams, baseBlurEffectParams2, baseBlurEffectParams3, f);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class ThemeBlurEffectParams extends COUIMaterialBlurEffect.BaseBlurEffectParams {
            private final BlendMode blendModeLayer1;
            private final BlendMode blendModeLayer2;
            public final float blurRadius;
            public final boolean color1IsAttr;
            public final boolean color2IsAttr;
            public final int colorLayer1;
            public final int colorLayer2;
            public final int themeAlpha;

            public ThemeBlurEffectParams(float f, int i, boolean z, BlendMode blendMode, int i2, boolean z2, BlendMode blendMode2, int i3) {
                super(f, blendMode, blendMode2);
                this.blurRadius = f;
                this.colorLayer1 = i;
                this.color1IsAttr = z;
                this.blendModeLayer1 = blendMode;
                this.colorLayer2 = i2;
                this.color2IsAttr = z2;
                this.blendModeLayer2 = blendMode2;
                this.themeAlpha = i3;
            }

            public final ThemeBlurEffectParams copy(float f, int i, boolean z, BlendMode blendMode, int i2, boolean z2, BlendMode blendMode2, int i3) {
                return new ThemeBlurEffectParams(f, i, z, blendMode, i2, z2, blendMode2, i3);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof ThemeBlurEffectParams)) {
                    return false;
                }
                ThemeBlurEffectParams themeBlurEffectParams = (ThemeBlurEffectParams) obj;
                return Float.compare(this.blurRadius, themeBlurEffectParams.blurRadius) == 0 && this.colorLayer1 == themeBlurEffectParams.colorLayer1 && this.color1IsAttr == themeBlurEffectParams.color1IsAttr && this.blendModeLayer1 == themeBlurEffectParams.blendModeLayer1 && this.colorLayer2 == themeBlurEffectParams.colorLayer2 && this.color2IsAttr == themeBlurEffectParams.color2IsAttr && this.blendModeLayer2 == themeBlurEffectParams.blendModeLayer2 && this.themeAlpha == themeBlurEffectParams.themeAlpha;
            }

            @Override // com.coui.appcompat.COUIMaterialBlurEffect.BaseBlurEffectParams
            public int getColorLayer1(Context context) {
                boolean z = this.color1IsAttr;
                int i = this.colorLayer1;
                if (!z || context == null) {
                    return i;
                }
                int attrColor = COUIContextUtil.getAttrColor(context, i);
                return Color.argb(this.themeAlpha, Color.red(attrColor), Color.green(attrColor), Color.blue(attrColor));
            }

            @Override // com.coui.appcompat.COUIMaterialBlurEffect.BaseBlurEffectParams
            public int getColorLayer2(Context context) {
                boolean z = this.color2IsAttr;
                int i = this.colorLayer2;
                if (!z || context == null) {
                    return i;
                }
                int attrColor = COUIContextUtil.getAttrColor(context, i);
                return Color.argb(this.themeAlpha, Color.red(attrColor), Color.green(attrColor), Color.blue(attrColor));
            }

            public final int hashCode() {
                return Integer.hashCode(this.themeAlpha) + ((this.blendModeLayer2.hashCode() + ChangeSize$$ExternalSyntheticOutline0.m(MonoSpline$$ExternalSyntheticOutline0.m(this.colorLayer2, (this.blendModeLayer1.hashCode() + ChangeSize$$ExternalSyntheticOutline0.m(MonoSpline$$ExternalSyntheticOutline0.m(this.colorLayer1, Float.hashCode(this.blurRadius) * 31, 31), 31, this.color1IsAttr)) * 31, 31), 31, this.color2IsAttr)) * 31);
            }

            public String toString() {
                StringBuilder sb = new StringBuilder("ThemeBlurEffectParams(blurRadius=");
                sb.append(this.blurRadius);
                sb.append(", colorLayer1=");
                sb.append(this.colorLayer1);
                sb.append(", color1IsAttr=");
                sb.append(this.color1IsAttr);
                sb.append(", blendModeLayer1=");
                sb.append(this.blendModeLayer1);
                sb.append(", colorLayer2=");
                sb.append(this.colorLayer2);
                sb.append(", color2IsAttr=");
                sb.append(this.color2IsAttr);
                sb.append(", blendModeLayer2=");
                sb.append(this.blendModeLayer2);
                sb.append(", themeAlpha=");
                return FloatList$$ExternalSyntheticOutline0.m(sb, this.themeAlpha, ')');
            }
        }

        public final ThemeBlurEffectParams getBlurEffectParamsByType(Context context, ThemeBlurEffectType themeBlurEffectType) {
            int iOrdinal = themeBlurEffectType.ordinal();
            if (iOrdinal == 0) {
                return COUIMaterialThemeBlurEffect.NO_EFFECT;
            }
            if (iOrdinal == 1) {
                return COUIDarkModeUtil.isCOUIDarkThemeOrNightMode(context) ? COUIMaterialThemeBlurEffect.FRAMEWORK_FAB_PARAMS_DARK : COUIMaterialThemeBlurEffect.FRAMEWORK_FAB_PARAMS_LIGHT;
            }
            if (iOrdinal == 2) {
                return COUIDarkModeUtil.isCOUIDarkThemeOrNightMode(context) ? COUIMaterialThemeBlurEffect.FRAMEWORK_DISABLED_FAB_DARK : COUIMaterialThemeBlurEffect.FRAMEWORK_DISABLED_FAB_LIGHT;
            }
            if (iOrdinal == 3) {
                return COUIDarkModeUtil.isCOUIDarkThemeOrNightMode(context) ? COUIMaterialThemeBlurEffect.CONTENT_PRIMARY_PARAMS_DARK : COUIMaterialThemeBlurEffect.CONTENT_PRIMARY_PARAMS_LIGHT;
            }
            if (iOrdinal == 4) {
                return COUIDarkModeUtil.isCOUIDarkThemeOrNightMode(context) ? COUIMaterialThemeBlurEffect.CONTENT_DISABLED_PRIMARY_PARAMS_DARK : COUIMaterialThemeBlurEffect.CONTENT_DISABLED_PRIMARY_PARAMS_LIGHT;
            }
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
            return null;
        }

        public final void setViewBlurEffect(View view, ThemeBlurEffectType themeBlurEffectType) {
            COUIMaterialEffect.setViewBlurEffect(view, getBlurEffectParamsByType(view.getContext(), themeBlurEffectType));
        }

        public final View setViewBlurEffectExt(View view, ThemeBlurEffectType themeBlurEffectType) {
            setViewBlurEffect(view, themeBlurEffectType);
            return view;
        }

        public final View setViewBlurEffectExt(View view, COUIMaterialBlurEffect.BaseBlurEffectParams baseBlurEffectParams, COUIMaterialBlurEffect.BaseBlurEffectParams baseBlurEffectParams2, COUIMaterialBlurEffect.BaseBlurEffectParams baseBlurEffectParams3, float f) {
            setViewBlurEffect(view, baseBlurEffectParams, baseBlurEffectParams2, baseBlurEffectParams3, f);
            return view;
        }

        public final void setViewBlurEffect(View view, COUIMaterialBlurEffect.BaseBlurEffectParams baseBlurEffectParams, COUIMaterialBlurEffect.BaseBlurEffectParams baseBlurEffectParams2, COUIMaterialBlurEffect.BaseBlurEffectParams baseBlurEffectParams3, float f) {
            COUIMaterialEffect.setViewBlurEffect(view, baseBlurEffectParams, baseBlurEffectParams2, baseBlurEffectParams3, f);
        }
    }

    public static final void setViewBlurEffect(View view, ThemeBlurEffectType themeBlurEffectType) {
        Companion.setViewBlurEffect(view, themeBlurEffectType);
    }

    public static final View setViewBlurEffectExt(View view, ThemeBlurEffectType themeBlurEffectType) {
        return Companion.setViewBlurEffectExt(view, themeBlurEffectType);
    }
}
