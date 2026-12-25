package com.oplus.systemui.statusbar.pipeline.mobile.utils;

import android.content.Context;
import android.content.res.Resources;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.MetricAffectingSpan;
import android.widget.TextView;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.pipeline.mobile.data.OplusNetworkTypeText;
import com.android.systemui.statusbar.pipeline.mobile.domain.model.OplusNetworkTypeTextModel;
import java.lang.invoke.VarHandle;
import kotlin.math.MathKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusNetworkTypeTextSpanHelper {
    public static final OplusNetworkTypeTextSpanHelper INSTANCE = new OplusNetworkTypeTextSpanHelper();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class BaselineShiftRatioSpan extends MetricAffectingSpan {
        public float ratio;

        @Override // android.text.style.CharacterStyle
        public void updateDrawState(TextPaint textPaint) {
            textPaint.baselineShift -= MathKt.roundToInt(textPaint.getTextSize() * this.ratio);
        }

        @Override // android.text.style.MetricAffectingSpan
        public void updateMeasureState(TextPaint textPaint) {
            textPaint.baselineShift -= MathKt.roundToInt(textPaint.getTextSize() * this.ratio);
        }
    }

    public final void applyToTextView(TextView textView, OplusNetworkTypeTextModel oplusNetworkTypeTextModel, int i, int i2) {
        OplusNetworkTypeText networkTypeText = oplusNetworkTypeTextModel.getNetworkTypeText();
        if (networkTypeText == null) {
            textView.setText((CharSequence) null);
        } else {
            textView.setText(buildSpannable(textView.getContext(), networkTypeText, i, i2));
        }
    }

    public final CharSequence buildSpannable(Context context, OplusNetworkTypeText oplusNetworkTypeText, int i, int i2) throws Resources.NotFoundException {
        String prefix = oplusNetworkTypeText.getPrefix();
        String suffix = oplusNetworkTypeText.getSuffix();
        String strM = Bundler$$ExternalSyntheticOutline0.m(prefix, suffix);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(strM);
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(i);
        if (suffix.length() == 0) {
            spannableStringBuilder.setSpan(new AbsoluteSizeSpan(dimensionPixelSize, false), 0, strM.length(), 33);
            return spannableStringBuilder;
        }
        int dimensionPixelSize2 = context.getResources().getDimensionPixelSize(i2);
        spannableStringBuilder.setSpan(new AbsoluteSizeSpan(dimensionPixelSize, false), 0, prefix.length(), 33);
        spannableStringBuilder.setSpan(new AbsoluteSizeSpan(dimensionPixelSize2, false), prefix.length(), strM.length(), 33);
        if (oplusNetworkTypeText.getBaselineShift() == 0.0f) {
            return spannableStringBuilder;
        }
        float baselineShift = oplusNetworkTypeText.getBaselineShift();
        BaselineShiftRatioSpan baselineShiftRatioSpan = new BaselineShiftRatioSpan();
        baselineShiftRatioSpan.ratio = baselineShift;
        VarHandle.storeStoreFence();
        spannableStringBuilder.setSpan(baselineShiftRatioSpan, prefix.length(), strM.length(), 33);
        return spannableStringBuilder;
    }
}
