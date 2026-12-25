package com.oplus.systemui.plugins.qs.customize.view.tile;

import android.content.Context;
import android.util.Log;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import com.android.mechanics.haptics.SegmentHaptics$SpringTension$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.android.systemui.biometrics.udfps.NormalizedTouchData$$ExternalSyntheticOutline0;
import com.android.systemui.keyguard.KeyguardService$$ExternalSyntheticOutline0;
import com.oplus.keyguard.KeyguardVFXController$$ExternalSyntheticOutline0;
import com.oplus.systemui.plugins.qs.CellCalculatorManager;
import com.oplus.systemui.qs.base.util.SpecialLanguageTextScaleHelper;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.ranges.RangesKt___RangesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class TextSizeConfig {
    public static final Companion Companion = new Companion();
    private static final String TAG = "TextSizeConfig";
    private static volatile TextSizeConfig instance;
    private final Context context;
    public float defaultCellSizeTotalScale;
    private final OneXOneConfig oneXOneConfig;
    private final PreviewConfig previewConfig;
    public float smallCellSizeTotalScale;
    private final SpecialLanguageTextScaleHelper specialLanguageTextScaleHelper = new SpecialLanguageTextScaleHelper();
    private final List<ITextStyle> textStyleList;
    public float twoXOneCellSizeTotalScale;
    private final TwoXOneLabelConfig twoXOneLabelConfig;
    private final TwoXOneLabelDescConfig twoXOneLabelDescConfig;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final TextSizeConfig getInstance(Context context) {
            TextSizeConfig textSizeConfig;
            TextSizeConfig textSizeConfig2 = TextSizeConfig.instance;
            if (textSizeConfig2 != null) {
                return textSizeConfig2;
            }
            synchronized (this) {
                textSizeConfig = TextSizeConfig.instance;
                if (textSizeConfig == null) {
                    textSizeConfig = new TextSizeConfig(context.getApplicationContext());
                    TextSizeConfig.instance = textSizeConfig;
                }
            }
            return textSizeConfig;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class OneXOneConfig implements ITextStyle {
        public int lineHeight;
        public float textSize;
        public /* synthetic */ TextSizeConfig this$0;

        private final float getOneXOneScale() {
            CellCalculatorManager.Companion companion = CellCalculatorManager.Companion;
            TextSizeConfig textSizeConfig = this.this$0;
            float initialDensity = companion.getInitialDensity(textSizeConfig.context);
            int cellHeight = companion.getInstance(textSizeConfig.context).getCellSize(false).getCellHeight() / companion.getInitialDensity(textSizeConfig.context);
            textSizeConfig.getSpecialLanguageTextScaleHelper().getClass();
            float minScale = SpecialLanguageTextScaleHelper.getMinScale(initialDensity);
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                KeyguardVFXController$$ExternalSyntheticOutline0.m(NormalizedTouchData$$ExternalSyntheticOutline0.m(minScale, cellHeight, "[getOneXOneScale] currentHeight=", ", minScale=", ", initialDensity="), initialDensity, "TextSizeConfig-->", "SystemUi--QuickSettings");
            }
            float f = textSizeConfig.smallCellSizeTotalScale;
            return cellHeight >= 90 ? RangesKt___RangesKt.coerceIn(f, minScale, 1.15f) : RangesKt___RangesKt.coerceIn(f, minScale, 1.08f);
        }

        @Override // com.oplus.systemui.plugins.qs.customize.view.tile.ITextStyle
        public int getTextLineHeight() {
            return this.lineHeight;
        }

        @Override // com.oplus.systemui.plugins.qs.customize.view.tile.ITextStyle
        public float getTextSize() {
            return this.textSize;
        }

        @Override // com.oplus.systemui.plugins.qs.customize.view.tile.ITextStyle
        public final void updateTextStyle() {
            CellCalculatorManager.Companion companion = CellCalculatorManager.Companion;
            TextSizeConfig textSizeConfig = this.this$0;
            this.lineHeight = (int) Math.ceil(companion.lockDpi(textSizeConfig.context, R.dimen.qs_one_x_one_label_line_height) * getOneXOneScale());
            int i = textSizeConfig.getSpecialLanguageTextScaleHelper().isSpecialHeightLanguage() ? R.dimen.qs_one_x_one_label_special_text_size : textSizeConfig.getSpecialLanguageTextScaleHelper().isSecondSpecialHeightLanguage() ? R.dimen.qs_one_x_one_second_label_text_size : R.dimen.qs_one_x_one_label_text_size;
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                KeyguardService$$ExternalSyntheticOutline0.m(i, "[calculateLabelTextSize] textSize=", "TextSizeConfig-->", "SystemUi--QuickSettings");
            }
            this.textSize = companion.lockDpi(textSizeConfig.context, i) * getOneXOneScale();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class PreviewConfig implements ITextStyle {
        public int lineHeight;
        public float textSize;
        public /* synthetic */ TextSizeConfig this$0;

        @Override // com.oplus.systemui.plugins.qs.customize.view.tile.ITextStyle
        public int getTextLineHeight() {
            return this.lineHeight;
        }

        @Override // com.oplus.systemui.plugins.qs.customize.view.tile.ITextStyle
        public float getTextSize() {
            return this.textSize;
        }

        @Override // com.oplus.systemui.plugins.qs.customize.view.tile.ITextStyle
        public final void updateTextStyle() {
            CellCalculatorManager.Companion companion = CellCalculatorManager.Companion;
            TextSizeConfig textSizeConfig = this.this$0;
            this.lineHeight = (int) (companion.lockDpi(textSizeConfig.context, R.dimen.qs_add_tile_item_preview_label_line_height) * textSizeConfig.defaultCellSizeTotalScale);
            this.textSize = companion.lockDpi(textSizeConfig.context, R.dimen.qs_add_tile_item_preview_label_size) * textSizeConfig.defaultCellSizeTotalScale;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes2.dex */
    public final class TwoXOneLabelConfig implements ITextStyle {
        public int lineHeight;
        public float textSize;
        public /* synthetic */ TextSizeConfig this$0;

        @Override // com.oplus.systemui.plugins.qs.customize.view.tile.ITextStyle
        public int getTextLineHeight() {
            return this.lineHeight;
        }

        @Override // com.oplus.systemui.plugins.qs.customize.view.tile.ITextStyle
        public float getTextSize() {
            return this.textSize;
        }

        @Override // com.oplus.systemui.plugins.qs.customize.view.tile.ITextStyle
        public final void updateTextStyle() {
            TextSizeConfig textSizeConfig = this.this$0;
            if (!textSizeConfig.getSpecialLanguageTextScaleHelper().isSpecialHeightLanguage()) {
                textSizeConfig.getSpecialLanguageTextScaleHelper().isSecondSpecialHeightLanguage();
            }
            CellCalculatorManager.Companion companion = CellCalculatorManager.Companion;
            this.lineHeight = (int) (companion.lockDpi(textSizeConfig.context, R.dimen.qs_highlight_tile_label_line_height) * textSizeConfig.twoXOneCellSizeTotalScale);
            this.textSize = companion.lockDpi(textSizeConfig.context, textSizeConfig.getSpecialLanguageTextScaleHelper().isSpecialHeightLanguage() ? R.dimen.qs_hl_tile_label_special_text_size : textSizeConfig.getSpecialLanguageTextScaleHelper().isSecondSpecialHeightLanguage() ? R.dimen.qs_two_x_one_second_label_text_size : R.dimen.qs_hl_tile_label_text_size) * textSizeConfig.twoXOneCellSizeTotalScale;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes2.dex */
    public final class TwoXOneLabelDescConfig implements ITextStyle {
        public int lineHeight;
        public float textSize;
        public /* synthetic */ TextSizeConfig this$0;

        @Override // com.oplus.systemui.plugins.qs.customize.view.tile.ITextStyle
        public int getTextLineHeight() {
            return this.lineHeight;
        }

        @Override // com.oplus.systemui.plugins.qs.customize.view.tile.ITextStyle
        public float getTextSize() {
            return this.textSize;
        }

        @Override // com.oplus.systemui.plugins.qs.customize.view.tile.ITextStyle
        public final void updateTextStyle() {
            TextSizeConfig textSizeConfig = this.this$0;
            boolean zIsSpecialHeightLanguage = textSizeConfig.getSpecialLanguageTextScaleHelper().isSpecialHeightLanguage();
            int i = R.dimen.qs_highlight_tile_label_line_height;
            if (!zIsSpecialHeightLanguage && !textSizeConfig.getSpecialLanguageTextScaleHelper().isSecondSpecialHeightLanguage()) {
                i = R.dimen.qs_highlight_tile_label_desc_line_height;
            }
            CellCalculatorManager.Companion companion = CellCalculatorManager.Companion;
            this.lineHeight = (int) (companion.lockDpi(textSizeConfig.context, i) * textSizeConfig.twoXOneCellSizeTotalScale);
            this.textSize = companion.lockDpi(textSizeConfig.context, textSizeConfig.getSpecialLanguageTextScaleHelper().isSpecialHeightLanguage() ? R.dimen.qs_hl_tile_label_desc_special_text_size : textSizeConfig.getSpecialLanguageTextScaleHelper().isSecondSpecialHeightLanguage() ? R.dimen.qs_two_x_one_second_label_desc_text_size : R.dimen.qs_highlight_tile_text_desc_size) * textSizeConfig.twoXOneCellSizeTotalScale;
        }
    }

    public TextSizeConfig(Context context) {
        this.context = context;
        TwoXOneLabelConfig twoXOneLabelConfig = new TwoXOneLabelConfig();
        twoXOneLabelConfig.this$0 = this;
        VarHandle.storeStoreFence();
        this.twoXOneLabelConfig = twoXOneLabelConfig;
        TwoXOneLabelDescConfig twoXOneLabelDescConfig = new TwoXOneLabelDescConfig();
        twoXOneLabelDescConfig.this$0 = this;
        VarHandle.storeStoreFence();
        this.twoXOneLabelDescConfig = twoXOneLabelDescConfig;
        OneXOneConfig oneXOneConfig = new OneXOneConfig();
        oneXOneConfig.this$0 = this;
        VarHandle.storeStoreFence();
        this.oneXOneConfig = oneXOneConfig;
        PreviewConfig previewConfig = new PreviewConfig();
        previewConfig.this$0 = this;
        VarHandle.storeStoreFence();
        this.previewConfig = previewConfig;
        this.textStyleList = CollectionsKt__CollectionsKt.listOf((Object[]) new ITextStyle[]{twoXOneLabelConfig, twoXOneLabelDescConfig, oneXOneConfig, previewConfig});
        this.defaultCellSizeTotalScale = 1.0f;
        this.twoXOneCellSizeTotalScale = 1.0f;
        this.smallCellSizeTotalScale = 1.0f;
    }

    public static final TextSizeConfig getInstance(Context context) {
        return Companion.getInstance(context);
    }

    public final OneXOneConfig getOneXOneConfig() {
        return this.oneXOneConfig;
    }

    public final PreviewConfig getPreviewConfig() {
        return this.previewConfig;
    }

    public final SpecialLanguageTextScaleHelper getSpecialLanguageTextScaleHelper() {
        return this.specialLanguageTextScaleHelper;
    }

    public final void updateScale(float f) {
        SpecialLanguageTextScaleHelper specialLanguageTextScaleHelper = this.specialLanguageTextScaleHelper;
        float initialDensity = CellCalculatorManager.Companion.getInitialDensity(this.context);
        specialLanguageTextScaleHelper.getClass();
        float minScale = SpecialLanguageTextScaleHelper.getMinScale(initialDensity);
        this.defaultCellSizeTotalScale = RangesKt___RangesKt.coerceIn(f, minScale, 1.15f);
        this.twoXOneCellSizeTotalScale = RangesKt___RangesKt.coerceIn(f, minScale, 1.13f);
        this.smallCellSizeTotalScale = f;
        Iterator<T> it = this.textStyleList.iterator();
        while (it.hasNext()) {
            ((ITextStyle) it.next()).updateTextStyle();
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            Log.d("SystemUi--QuickSettings", "TextSizeConfig-->".concat(SegmentHaptics$SpringTension$$ExternalSyntheticOutline0.m(MonoSpline$$ExternalSyntheticOutline0.m("[calculatorSystemScale] currentFontScale=", f, ", defaultCellSizeTotalScale=", this.defaultCellSizeTotalScale, ", twoXOneCellSizeTotalScale="), this.twoXOneCellSizeTotalScale, ", smallCellSizeTotalScale=", this.smallCellSizeTotalScale, ", ")));
        }
    }

    public final void updateTwoXOneTextStyleInfo(CellCalculatorManager.TwoXOneTextStyleInfo twoXOneTextStyleInfo) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            Log.d("SystemUi--QuickSettings", "TextSizeConfig-->[updateTwoXOneTextStyleInfo] tryUpdateInfo refresh fontScale");
        }
        twoXOneTextStyleInfo.setTwoXOneLabelTextSize(this.twoXOneLabelConfig.getTextSize());
        twoXOneTextStyleInfo.setTwoXOneLabelDescTextSize(this.twoXOneLabelDescConfig.getTextSize());
        twoXOneTextStyleInfo.setTwoXOneLabelLineHeight(this.twoXOneLabelConfig.getTextLineHeight());
        twoXOneTextStyleInfo.setTwoXOneLabelDescLineHeight(this.twoXOneLabelDescConfig.getTextLineHeight());
    }
}
