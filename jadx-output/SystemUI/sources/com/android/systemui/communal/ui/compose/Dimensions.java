package com.android.systemui.communal.ui.compose;

import android.content.Context;
import android.content.res.Configuration;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.ui.unit.Dp;
import com.android.systemui.communal.util.DensityUtils;
import com.android.systemui.communal.util.WindowSizeUtils;
import com.oplus.onehanded.OneHandedConstant;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class Dimensions {
    private static final PaddingValues ButtonPadding;
    public static final Companion Companion;
    public static final float IconSize;
    public static final float SlideOffsetY;
    private final Configuration config;
    private final Context context;
    public final float toolbarBottomPadding = Dp.m4514constructorimpl(0.0f);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: getToolbarButtonPaddingHorizontal-D9Ej5fM, reason: not valid java name */
        public final float m5624getToolbarButtonPaddingHorizontalD9Ej5fM() {
            return DensityUtils.Companion.m5671getAdjustedDpu2uoSUM(24);
        }

        /* renamed from: getToolbarButtonPaddingVertical-D9Ej5fM, reason: not valid java name */
        private final float m5625getToolbarButtonPaddingVerticalD9Ej5fM() {
            return DensityUtils.Companion.m5671getAdjustedDpu2uoSUM(16);
        }

        public final PaddingValues getButtonPadding() {
            return Dimensions.ButtonPadding;
        }

        /* renamed from: getCardHeightFull-D9Ej5fM, reason: not valid java name */
        public final float m5626getCardHeightFullD9Ej5fM() {
            return DensityUtils.Companion.m5671getAdjustedDpu2uoSUM(530);
        }

        /* renamed from: getCardHeightHalf-D9Ej5fM, reason: not valid java name */
        public final float m5627getCardHeightHalfD9Ej5fM() {
            return Dp.m4514constructorimpl(Dp.m4514constructorimpl(m5626getCardHeightFullD9Ej5fM() - m5631getItemSpacingD9Ej5fM()) / 2.0f);
        }

        /* renamed from: getCardHeightThird-D9Ej5fM, reason: not valid java name */
        public final float m5628getCardHeightThirdD9Ej5fM() {
            return Dp.m4514constructorimpl(Dp.m4514constructorimpl(m5626getCardHeightFullD9Ej5fM() - Dp.m4514constructorimpl(m5631getItemSpacingD9Ej5fM() * 2.0f)) / 3.0f);
        }

        /* renamed from: getCardWidth-D9Ej5fM, reason: not valid java name */
        public final float m5629getCardWidthD9Ej5fM() {
            return DensityUtils.Companion.m5671getAdjustedDpu2uoSUM(360);
        }

        /* renamed from: getIconSize-D9Ej5fM, reason: not valid java name */
        public final float m5630getIconSizeD9Ej5fM() {
            return Dimensions.IconSize;
        }

        /* renamed from: getItemSpacing-D9Ej5fM, reason: not valid java name */
        public final float m5631getItemSpacingD9Ej5fM() {
            return DensityUtils.Companion.m5671getAdjustedDpu2uoSUM(32);
        }

        /* renamed from: getItemSpacingCompact-D9Ej5fM, reason: not valid java name */
        public final float m5632getItemSpacingCompactD9Ej5fM() {
            return DensityUtils.Companion.m5671getAdjustedDpu2uoSUM(16);
        }

        /* renamed from: getSlideOffsetY-D9Ej5fM, reason: not valid java name */
        public final float m5633getSlideOffsetYD9Ej5fM() {
            return Dimensions.SlideOffsetY;
        }

        /* renamed from: getSpacing-D9Ej5fM, reason: not valid java name */
        public final float m5634getSpacingD9Ej5fM() {
            return Dp.m4514constructorimpl(m5631getItemSpacingD9Ej5fM() / 2.0f);
        }

        /* renamed from: getToolbarHeight-D9Ej5fM, reason: not valid java name */
        public final float m5635getToolbarHeightD9Ej5fM() {
            return Dp.m4514constructorimpl(40.0f);
        }

        /* renamed from: getToolbarPaddingHorizontal-D9Ej5fM, reason: not valid java name */
        public final float m5636getToolbarPaddingHorizontalD9Ej5fM() {
            return m5631getItemSpacingD9Ej5fM();
        }

        /* renamed from: getToolbarPaddingTop-D9Ej5fM, reason: not valid java name */
        public final float m5637getToolbarPaddingTopD9Ej5fM() {
            return DensityUtils.Companion.m5671getAdjustedDpu2uoSUM(12);
        }

        /* renamed from: getWidgetOutlinePadding-D9Ej5fM, reason: not valid java name */
        public final float m5638getWidgetOutlinePaddingD9Ej5fM() {
            return Dp.m4514constructorimpl(0.0f);
        }
    }

    static {
        Companion companion = new Companion();
        Companion = companion;
        ButtonPadding = PaddingKt.m459PaddingValuesYgX7TsA(companion.m5624getToolbarButtonPaddingHorizontalD9Ej5fM(), Dp.m4514constructorimpl(0.0f));
        DensityUtils.Companion companion2 = DensityUtils.Companion;
        IconSize = companion2.m5671getAdjustedDpu2uoSUM(40);
        SlideOffsetY = companion2.m5671getAdjustedDpu2uoSUM(30);
    }

    public Dimensions(Context context, Configuration configuration) {
        this.context = context;
        this.config = configuration;
    }

    public final Configuration getConfig() {
        return this.config;
    }

    public final Context getContext() {
        return this.context;
    }

    /* renamed from: getEmptyStatePadding-D9Ej5fM, reason: not valid java name */
    public final float m5617getEmptyStatePaddingD9Ej5fM() {
        return WindowSizeUtils.getWindowSizeCategory(this.context) == WindowSizeUtils.WindowSizeCategory.MOBILE_PORTRAIT ? DensityUtils.Companion.m5671getAdjustedDpu2uoSUM(24) : DensityUtils.Companion.m5671getAdjustedDpu2uoSUM(OneHandedConstant.ARROW_BITMAP_WIDTH);
    }

    /* renamed from: getGridHeight-D9Ej5fM, reason: not valid java name */
    public final float m5618getGridHeightD9Ej5fM() {
        return Dp.m4514constructorimpl(m5619getGridTopSpacingD9Ej5fM() + Companion.m5626getCardHeightFullD9Ej5fM());
    }

    /* renamed from: getGridTopSpacing-D9Ej5fM, reason: not valid java name */
    public final float m5619getGridTopSpacingD9Ej5fM() {
        return Dp.m4514constructorimpl(114.0f);
    }

    /* renamed from: getItemSpacingMedium-D9Ej5fM, reason: not valid java name */
    public final float m5620getItemSpacingMediumD9Ej5fM() {
        return this.config.orientation == 2 ? Companion.m5632getItemSpacingCompactD9Ej5fM() : Companion.m5631getItemSpacingD9Ej5fM();
    }

    /* renamed from: getToolbarBottomPadding-D9Ej5fM, reason: not valid java name */
    public final float m5621getToolbarBottomPaddingD9Ej5fM() {
        return this.toolbarBottomPadding;
    }

    /* renamed from: getToolbarHorizontalPadding-D9Ej5fM, reason: not valid java name */
    public final float m5622getToolbarHorizontalPaddingD9Ej5fM() {
        return WindowSizeUtils.getWindowSizeCategory(this.context) == WindowSizeUtils.WindowSizeCategory.TABLET ? this.config.orientation == 2 ? DensityUtils.Companion.m5671getAdjustedDpu2uoSUM(18) : DensityUtils.Companion.m5671getAdjustedDpu2uoSUM(12) : DensityUtils.Companion.m5671getAdjustedDpu2uoSUM(9);
    }
}
