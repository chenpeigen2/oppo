package com.coui.appcompat;

import android.animation.ArgbEvaluator;
import android.content.Context;
import android.graphics.BlendMode;
import android.graphics.BlendModeColorFilter;
import android.graphics.Color;
import android.graphics.RenderEffect;
import android.graphics.Shader;
import android.view.View;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class COUIMaterialBlurEffect {
    private static final BlurEffectParams CONTENT_SECONDARY_BUTTON_PARAMS_DARK;
    private static final BlurEffectParams CONTENT_SECONDARY_BUTTON_PARAMS_LIGHT;
    private static final BlurEffectParams CONTENT_SEGMENT_BUTTON_PARAMS_DARK;
    private static final BlurEffectParams CONTENT_SEGMENT_BUTTON_PARAMS_LIGHT;
    private static final BlurEffectParams CONTENT_TRANSPARENT_BUTTON_PARAMS_DARK;
    private static final BlurEffectParams CONTENT_TRANSPARENT_BUTTON_PARAMS_LIGHT;
    private static final BlurEffectParams FRAMEWORK_BOTTOM_BAR_PARAMS_DARK;
    private static final BlurEffectParams FRAMEWORK_BOTTOM_BAR_PARAMS_LIGHT;
    private static final BlurEffectParams FRAMEWORK_SEARCH_BAR_NO_MATERIAL_DARK;
    private static final BlurEffectParams FRAMEWORK_SEARCH_BAR_NO_MATERIAL_LIGHT;
    private static final BlurEffectParams FRAMEWORK_TOP_BAR_BLUR_PARAMS_DARK;
    private static final BlurEffectParams FRAMEWORK_TOP_BAR_BLUR_PARAMS_LIGHT;
    private static final BlurEffectParams FRAMEWORK_TOP_BAR_PARAMS1;
    private static final BlurEffectParams FRAMEWORK_TOP_BAR_PARAMS_DARK;
    private static final BlurEffectParams FRAMEWORK_TOP_BAR_PARAMS_LIGHT;
    private static final BlurEffectParams NO_EFFECT;
    private static final BlurEffectParams TYPE_CONTENT_CHIP_TAB_NO_BLUR_PARAMS_DARK;
    private static final BlurEffectParams TYPE_CONTENT_CHIP_TAB_NO_BLUR_PARAMS_LIGHT;
    private static final BlurEffectParams TYPE_CONTENT_CHIP_TAB_PARAMS_DARK;
    private static final BlurEffectParams TYPE_CONTENT_CHIP_TAB_PARAMS_LIGHT;
    private static final BlurEffectParams TYPE_CONTENT_CHIP_TAB_SELECTED_NO_BLUR_PARAMS_DARK;
    private static final BlurEffectParams TYPE_CONTENT_CHIP_TAB_SELECTED_NO_BLUR_PARAMS_LIGHT;
    private static final BlurEffectParams TYPE_CONTENT_CHIP_TAB_SELECTED_PARAMS_DARK;
    private static final BlurEffectParams TYPE_CONTENT_CHIP_TAB_SELECTED_PARAMS_LIGHT;
    public static final Companion Companion = new Companion();
    private static final ArgbEvaluator argbEvaluator = new ArgbEvaluator();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public abstract class BaseBlurEffectParams {
        private final BlendMode blendModeLayer1;
        private final BlendMode blendModeLayer2;
        public final float blurRadius;

        public BaseBlurEffectParams(float f, BlendMode blendMode, BlendMode blendMode2) {
            this.blurRadius = f;
            this.blendModeLayer1 = blendMode;
            this.blendModeLayer2 = blendMode2;
        }

        public final BlendMode getBlendModeLayer1() {
            return this.blendModeLayer1;
        }

        public final BlendMode getBlendModeLayer2() {
            return this.blendModeLayer2;
        }

        public final float getBlurRadius(Context context) {
            return this.blurRadius;
        }

        public abstract int getColorLayer1(Context context);

        public abstract int getColorLayer2(Context context);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class BlurEffectParams extends BaseBlurEffectParams {
        private final BlendMode blendModeLayer1;
        private final BlendMode blendModeLayer2;
        public final float blurRadius;
        private final String colorLayer1;
        private final String colorLayer2;

        public BlurEffectParams(float f, String str, BlendMode blendMode, String str2, BlendMode blendMode2) {
            super(f, blendMode, blendMode2);
            this.blurRadius = f;
            this.colorLayer1 = str;
            this.blendModeLayer1 = blendMode;
            this.colorLayer2 = str2;
            this.blendModeLayer2 = blendMode2;
        }

        public final BlurEffectParams copy(float f, String str, BlendMode blendMode, String str2, BlendMode blendMode2) {
            return new BlurEffectParams(f, str, blendMode, str2, blendMode2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof BlurEffectParams)) {
                return false;
            }
            BlurEffectParams blurEffectParams = (BlurEffectParams) obj;
            return Float.compare(this.blurRadius, blurEffectParams.blurRadius) == 0 && Intrinsics.areEqual(this.colorLayer1, blurEffectParams.colorLayer1) && this.blendModeLayer1 == blurEffectParams.blendModeLayer1 && Intrinsics.areEqual(this.colorLayer2, blurEffectParams.colorLayer2) && this.blendModeLayer2 == blurEffectParams.blendModeLayer2;
        }

        @Override // com.coui.appcompat.COUIMaterialBlurEffect.BaseBlurEffectParams
        public int getColorLayer1(Context context) {
            return Color.parseColor(this.colorLayer1);
        }

        @Override // com.coui.appcompat.COUIMaterialBlurEffect.BaseBlurEffectParams
        public int getColorLayer2(Context context) {
            return Color.parseColor(this.colorLayer2);
        }

        public final int hashCode() {
            return this.blendModeLayer2.hashCode() + PropertyValuesHolder2D$$ExternalSyntheticOutline0.m((this.blendModeLayer1.hashCode() + PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(Float.hashCode(this.blurRadius) * 31, 31, this.colorLayer1)) * 31, 31, this.colorLayer2);
        }

        public String toString() {
            return "BlurEffectParams(blurRadius=" + this.blurRadius + ", colorLayer1=" + this.colorLayer1 + ", blendModeLayer1=" + this.blendModeLayer1 + ", colorLayer2=" + this.colorLayer2 + ", blendModeLayer2=" + this.blendModeLayer2 + ')';
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class BlurEffectType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ BlurEffectType[] $VALUES;
        public static final BlurEffectType TYPE_CONTENT_SECONDARY_BUTTON;
        public static final BlurEffectType TYPE_CONTENT_SEGMENT_BUTTON;
        public static final BlurEffectType TYPE_CONTENT_TRANSPARENT_BUTTON;
        public static final BlurEffectType TYPE_FRAMEWORK_TOP_BAR;
        public static final BlurEffectType TYPE_FRAMEWORK_TOP_BAR1;
        public static final BlurEffectType TYPE_FRAMEWORK_TOP_BAR_BLUR;
        public static final BlurEffectType TYPE_NO_EFFECT;

        static {
            BlurEffectType blurEffectType = new BlurEffectType("TYPE_NO_EFFECT", 0);
            TYPE_NO_EFFECT = blurEffectType;
            BlurEffectType blurEffectType2 = new BlurEffectType("TYPE_FRAMEWORK_TOP_BAR", 1);
            TYPE_FRAMEWORK_TOP_BAR = blurEffectType2;
            BlurEffectType blurEffectType3 = new BlurEffectType("TYPE_SEARCH_BAR_NO_MATERIAL", 2);
            BlurEffectType blurEffectType4 = new BlurEffectType("TYPE_FRAMEWORK_TOP_BAR_BLUR", 3);
            TYPE_FRAMEWORK_TOP_BAR_BLUR = blurEffectType4;
            BlurEffectType blurEffectType5 = new BlurEffectType("TYPE_FRAMEWORK_TOP_BAR1", 4);
            TYPE_FRAMEWORK_TOP_BAR1 = blurEffectType5;
            BlurEffectType blurEffectType6 = new BlurEffectType("TYPE_FRAMEWORK_BOTTOM_BAR", 5);
            BlurEffectType blurEffectType7 = new BlurEffectType("TYPE_CONTENT_SECONDARY_BUTTON", 6);
            TYPE_CONTENT_SECONDARY_BUTTON = blurEffectType7;
            BlurEffectType blurEffectType8 = new BlurEffectType("TYPE_CONTENT_TRANSPARENT_BUTTON", 7);
            TYPE_CONTENT_TRANSPARENT_BUTTON = blurEffectType8;
            BlurEffectType blurEffectType9 = new BlurEffectType("TYPE_CONTENT_SEGMENT_BUTTON", 8);
            TYPE_CONTENT_SEGMENT_BUTTON = blurEffectType9;
            BlurEffectType[] blurEffectTypeArr = {blurEffectType, blurEffectType2, blurEffectType3, blurEffectType4, blurEffectType5, blurEffectType6, blurEffectType7, blurEffectType8, blurEffectType9, new BlurEffectType("TYPE_CONTENT_CHIP_TAB", 9), new BlurEffectType("TYPE_CONTENT_CHIP_TAB_SELECTED", 10), new BlurEffectType("TYPE_CONTENT_CHIP_TAB_NO_BLUR", 11), new BlurEffectType("TYPE_CONTENT_CHIP_TAB_SELECTED_NO_BLUR", 12)};
            $VALUES = blurEffectTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(blurEffectTypeArr);
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static BlurEffectType valueOf(String str) {
            return (BlurEffectType) Enum.valueOf(BlurEffectType.class, str);
        }

        public static BlurEffectType[] values() {
            return (BlurEffectType[]) $VALUES.clone();
        }
    }

    static {
        BlendMode blendMode = BlendMode.SRC_OVER;
        NO_EFFECT = new BlurEffectParams(0.0f, "#00000000", blendMode, "#00000000", blendMode);
        BlendMode blendMode2 = BlendMode.COLOR_DODGE;
        BlendMode blendMode3 = BlendMode.LUMINOSITY;
        FRAMEWORK_TOP_BAR_PARAMS_LIGHT = new BlurEffectParams(0.0f, "#66333333", blendMode2, "#99F5F5F5", blendMode3);
        FRAMEWORK_SEARCH_BAR_NO_MATERIAL_LIGHT = new BlurEffectParams(0.0f, "#D6333333", blendMode2, "#66F5F5F5", blendMode3);
        FRAMEWORK_TOP_BAR_BLUR_PARAMS_LIGHT = new BlurEffectParams(20.0f, "#66333333", blendMode2, "#99F5F5F5", blendMode3);
        FRAMEWORK_BOTTOM_BAR_PARAMS_LIGHT = new BlurEffectParams(25.0f, "#B3666666", blendMode2, "#99F5F5F5", blendMode3);
        FRAMEWORK_TOP_BAR_PARAMS1 = new BlurEffectParams(25.0f, "#1A6E6E6E", blendMode2, "#24F1F1F1", blendMode3);
        CONTENT_SECONDARY_BUTTON_PARAMS_LIGHT = new BlurEffectParams(25.0f, "#CCFFFFFF", blendMode, "#00FFFFFF", blendMode);
        BlendMode blendMode4 = BlendMode.OVERLAY;
        CONTENT_TRANSPARENT_BUTTON_PARAMS_LIGHT = new BlurEffectParams(25.0f, "#3F333333", blendMode4, "#3FFFFFFF", blendMode3);
        CONTENT_SEGMENT_BUTTON_PARAMS_LIGHT = new BlurEffectParams(25.0f, "#7F333333", blendMode2, "#99EFEFEF", blendMode3);
        TYPE_CONTENT_CHIP_TAB_SELECTED_PARAMS_LIGHT = new BlurEffectParams(40.0f, "#66A3A1A1", blendMode2, "#99F5F5F5", blendMode3);
        TYPE_CONTENT_CHIP_TAB_PARAMS_LIGHT = new BlurEffectParams(40.0f, "#144E4E4E", blendMode2, "#14606060", blendMode3);
        TYPE_CONTENT_CHIP_TAB_SELECTED_NO_BLUR_PARAMS_LIGHT = new BlurEffectParams(0.0f, "#66A3A3A3", blendMode2, "#CEF5F5F5", blendMode3);
        TYPE_CONTENT_CHIP_TAB_NO_BLUR_PARAMS_LIGHT = new BlurEffectParams(0.0f, "#9A9B9B9B", blendMode2, "#9ACECECE", blendMode3);
        FRAMEWORK_TOP_BAR_PARAMS_DARK = new BlurEffectParams(0.0f, "#CC262626", blendMode, "#B37F7F7F", blendMode4);
        FRAMEWORK_SEARCH_BAR_NO_MATERIAL_DARK = new BlurEffectParams(0.0f, "#CC262626", blendMode, "#B37F7F7F", blendMode4);
        FRAMEWORK_TOP_BAR_BLUR_PARAMS_DARK = new BlurEffectParams(20.0f, "#CC262626", blendMode, "#B37F7F7F", blendMode4);
        FRAMEWORK_BOTTOM_BAR_PARAMS_DARK = new BlurEffectParams(25.0f, "#80666666", blendMode4, "#B3262626", blendMode3);
        CONTENT_SECONDARY_BUTTON_PARAMS_DARK = new BlurEffectParams(25.0f, "#33FFFFFF", blendMode, "#00FFFFFF", blendMode);
        CONTENT_TRANSPARENT_BUTTON_PARAMS_DARK = new BlurEffectParams(25.0f, "#3F333333", blendMode4, "#3FFFFFFF", blendMode3);
        CONTENT_SEGMENT_BUTTON_PARAMS_DARK = new BlurEffectParams(25.0f, "#7F7F7F7F", blendMode4, "#99262626", blendMode3);
        TYPE_CONTENT_CHIP_TAB_SELECTED_PARAMS_DARK = new BlurEffectParams(40.0f, "#A6505050", blendMode3, "#4CA7A7A7", blendMode4);
        TYPE_CONTENT_CHIP_TAB_PARAMS_DARK = new BlurEffectParams(40.0f, "#33B2B2B2", blendMode3, "#33303030", blendMode4);
        TYPE_CONTENT_CHIP_TAB_SELECTED_NO_BLUR_PARAMS_DARK = new BlurEffectParams(0.0f, "#DA888888", blendMode3, "#80A8A8A8", blendMode4);
        TYPE_CONTENT_CHIP_TAB_NO_BLUR_PARAMS_DARK = new BlurEffectParams(0.0f, "#EE474747", blendMode3, "#CE8D8D8D", blendMode4);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static boolean isNoEffect(Context context, BaseBlurEffectParams baseBlurEffectParams) {
            return baseBlurEffectParams.getBlurRadius(context) == 0.0f && baseBlurEffectParams.getColorLayer1(context) == 0 && baseBlurEffectParams.getColorLayer2(context) == 0;
        }

        public final void clearBlurEffect$coui_support_effect_release(View view) {
            COUIMaterialEffect.setBackgroundRenderEffect(null, view);
        }

        public final BlurEffectParams getBlurParamsByType$coui_support_effect_release(Context context, BlurEffectType blurEffectType) {
            switch (blurEffectType.ordinal()) {
                case 0:
                    return COUIMaterialBlurEffect.NO_EFFECT;
                case 1:
                    return COUIDarkModeUtil.isCOUIDarkThemeOrNightMode(context) ? COUIMaterialBlurEffect.FRAMEWORK_TOP_BAR_PARAMS_DARK : COUIMaterialBlurEffect.FRAMEWORK_TOP_BAR_PARAMS_LIGHT;
                case 2:
                    return COUIDarkModeUtil.isCOUIDarkThemeOrNightMode(context) ? COUIMaterialBlurEffect.FRAMEWORK_SEARCH_BAR_NO_MATERIAL_DARK : COUIMaterialBlurEffect.FRAMEWORK_SEARCH_BAR_NO_MATERIAL_LIGHT;
                case 3:
                    return COUIDarkModeUtil.isCOUIDarkThemeOrNightMode(context) ? COUIMaterialBlurEffect.FRAMEWORK_TOP_BAR_BLUR_PARAMS_DARK : COUIMaterialBlurEffect.FRAMEWORK_TOP_BAR_BLUR_PARAMS_LIGHT;
                case 4:
                    return COUIMaterialBlurEffect.FRAMEWORK_TOP_BAR_PARAMS1;
                case 5:
                    return COUIDarkModeUtil.isCOUIDarkThemeOrNightMode(context) ? COUIMaterialBlurEffect.FRAMEWORK_BOTTOM_BAR_PARAMS_DARK : COUIMaterialBlurEffect.FRAMEWORK_BOTTOM_BAR_PARAMS_LIGHT;
                case 6:
                    return COUIDarkModeUtil.isCOUIDarkThemeOrNightMode(context) ? COUIMaterialBlurEffect.CONTENT_SECONDARY_BUTTON_PARAMS_DARK : COUIMaterialBlurEffect.CONTENT_SECONDARY_BUTTON_PARAMS_LIGHT;
                case 7:
                    return COUIDarkModeUtil.isCOUIDarkThemeOrNightMode(context) ? COUIMaterialBlurEffect.CONTENT_TRANSPARENT_BUTTON_PARAMS_DARK : COUIMaterialBlurEffect.CONTENT_TRANSPARENT_BUTTON_PARAMS_LIGHT;
                case 8:
                    return COUIDarkModeUtil.isCOUIDarkThemeOrNightMode(context) ? COUIMaterialBlurEffect.CONTENT_SEGMENT_BUTTON_PARAMS_DARK : COUIMaterialBlurEffect.CONTENT_SEGMENT_BUTTON_PARAMS_LIGHT;
                case 9:
                    return COUIDarkModeUtil.isCOUIDarkThemeOrNightMode(context) ? COUIMaterialBlurEffect.TYPE_CONTENT_CHIP_TAB_PARAMS_DARK : COUIMaterialBlurEffect.TYPE_CONTENT_CHIP_TAB_PARAMS_LIGHT;
                case 10:
                    return COUIDarkModeUtil.isCOUIDarkThemeOrNightMode(context) ? COUIMaterialBlurEffect.TYPE_CONTENT_CHIP_TAB_SELECTED_PARAMS_DARK : COUIMaterialBlurEffect.TYPE_CONTENT_CHIP_TAB_SELECTED_PARAMS_LIGHT;
                case 11:
                    return COUIDarkModeUtil.isCOUIDarkThemeOrNightMode(context) ? COUIMaterialBlurEffect.TYPE_CONTENT_CHIP_TAB_NO_BLUR_PARAMS_DARK : COUIMaterialBlurEffect.TYPE_CONTENT_CHIP_TAB_NO_BLUR_PARAMS_LIGHT;
                case 12:
                    return COUIDarkModeUtil.isCOUIDarkThemeOrNightMode(context) ? COUIMaterialBlurEffect.TYPE_CONTENT_CHIP_TAB_SELECTED_NO_BLUR_PARAMS_DARK : COUIMaterialBlurEffect.TYPE_CONTENT_CHIP_TAB_SELECTED_NO_BLUR_PARAMS_LIGHT;
                default:
                    LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                    return null;
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:9:0x001f, code lost:
        
            if (isNoEffect(r0, r13) != false) goto L10;
         */
        /* JADX WARN: Removed duplicated region for block: B:6:0x0012  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void setViewBlurEffect$coui_support_effect_release(android.view.View r11, com.coui.appcompat.COUIMaterialBlurEffect.BaseBlurEffectParams r12, com.coui.appcompat.COUIMaterialBlurEffect.BaseBlurEffectParams r13, com.coui.appcompat.COUIMaterialBlurEffect.BaseBlurEffectParams r14, float r15) {
            /*
                r10 = this;
                android.content.Context r0 = r11.getContext()
                r1 = 0
                int r1 = (r15 > r1 ? 1 : (r15 == r1 ? 0 : -1))
                if (r1 != 0) goto L12
                r0.getClass()
                boolean r1 = isNoEffect(r0, r12)
                if (r1 != 0) goto L21
            L12:
                r1 = 1065353216(0x3f800000, float:1.0)
                int r1 = (r15 > r1 ? 1 : (r15 == r1 ? 0 : -1))
                if (r1 != 0) goto L26
                r0.getClass()
                boolean r1 = isNoEffect(r0, r13)
                if (r1 == 0) goto L26
            L21:
                r10 = 0
                com.coui.appcompat.COUIMaterialEffect.setBackgroundRenderEffect(r10, r11)
                return
            L26:
                r0.getClass()
                float r1 = r12.getBlurRadius(r0)
                float r2 = r13.getBlurRadius(r0)
                float r3 = r12.getBlurRadius(r0)
                float r2 = r2 - r3
                float r2 = r2 * r15
                float r5 = r2 + r1
                android.animation.ArgbEvaluator r1 = com.coui.appcompat.COUIMaterialBlurEffect.access$getArgbEvaluator$cp()
                int r2 = r12.getColorLayer1(r0)
                java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
                int r3 = r13.getColorLayer1(r0)
                java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
                java.lang.Object r1 = r1.evaluate(r15, r2, r3)
                java.lang.Integer r1 = (java.lang.Integer) r1
                int r6 = r1.intValue()
                android.animation.ArgbEvaluator r1 = com.coui.appcompat.COUIMaterialBlurEffect.access$getArgbEvaluator$cp()
                int r12 = r12.getColorLayer2(r0)
                java.lang.Integer r12 = java.lang.Integer.valueOf(r12)
                int r13 = r13.getColorLayer2(r0)
                java.lang.Integer r13 = java.lang.Integer.valueOf(r13)
                java.lang.Object r12 = r1.evaluate(r15, r12, r13)
                java.lang.Integer r12 = (java.lang.Integer) r12
                int r8 = r12.intValue()
                android.graphics.BlendMode r7 = r14.getBlendModeLayer1()
                android.graphics.BlendMode r9 = r14.getBlendModeLayer2()
                r3 = r10
                r4 = r11
                r3.setViewBlurEffect$coui_support_effect_release(r4, r5, r6, r7, r8, r9)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.coui.appcompat.COUIMaterialBlurEffect.Companion.setViewBlurEffect$coui_support_effect_release(android.view.View, com.coui.appcompat.COUIMaterialBlurEffect$BaseBlurEffectParams, com.coui.appcompat.COUIMaterialBlurEffect$BaseBlurEffectParams, com.coui.appcompat.COUIMaterialBlurEffect$BaseBlurEffectParams, float):void");
        }

        public final void setViewBlurEffect$coui_support_effect_release(View view, BaseBlurEffectParams baseBlurEffectParams) {
            if (isNoEffect(view.getContext(), baseBlurEffectParams)) {
                COUIMaterialEffect.setBackgroundRenderEffect(null, view);
            } else {
                setViewBlurEffect$coui_support_effect_release(view, baseBlurEffectParams.getBlurRadius(view.getContext()), baseBlurEffectParams.getColorLayer1(view.getContext()), baseBlurEffectParams.getBlendModeLayer1(), baseBlurEffectParams.getColorLayer2(view.getContext()), baseBlurEffectParams.getBlendModeLayer2());
            }
        }

        public final void setViewBlurEffect$coui_support_effect_release(View view, BlurEffectType blurEffectType) {
            setViewBlurEffect$coui_support_effect_release(view, getBlurParamsByType$coui_support_effect_release(view.getContext(), blurEffectType));
        }

        public final void setViewBlurEffect$coui_support_effect_release(View view, float f, int i, BlendMode blendMode, int i2, BlendMode blendMode2) {
            COUIMaterialEffect cOUIMaterialEffect = COUIMaterialEffect.INSTANCE;
            if (!COUIEffectVersionUtil.checkOPlusViewSubSDK(33, 34) || COUIMaterialStateManager.INSTANCE.isLowAnimationLevel()) {
                return;
            }
            COUIMaterialEffect.setBackgroundRenderEffect(RenderEffect.createColorFilterEffect(new BlendModeColorFilter(i2, blendMode2), RenderEffect.createColorFilterEffect(new BlendModeColorFilter(i, blendMode), RenderEffect.createBlurEffect(f, f, Shader.TileMode.MIRROR))), view);
        }
    }
}
