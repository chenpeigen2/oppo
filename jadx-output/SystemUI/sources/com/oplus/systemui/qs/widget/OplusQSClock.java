package com.oplus.systemui.qs.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import com.android.systemui.R;
import com.android.systemui.statusbar.policy.Clock;
import com.oplusos.systemui.common.typeface.SystemTypefaceHelper;
import java.lang.invoke.VarHandle;
import java.util.Objects;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public class OplusQSClock extends Clock implements SystemTypefaceHelper.SystemUIFontCallback {
    public int mPaddingEnd;

    public OplusQSClock(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mPaddingEnd = 0;
    }

    public final float calculateMinutesTextWidth() throws Resources.NotFoundException {
        int dimensionPixelSize = ((TextView) this).mContext.getResources().getDimensionPixelSize(R.dimen.stat_clock_size);
        CharSequence text = getText();
        String string = text == null ? "" : text.toString();
        TextPaint paint = getPaint();
        paint.setTextSize(dimensionPixelSize);
        return paint.measureText(string);
    }

    @Override // com.android.systemui.statusbar.policy.Clock
    public int getSecondsWidthExtraPadding() {
        return this.mPaddingEnd;
    }

    @Override // com.android.systemui.statusbar.policy.Clock, android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        this.mPaddingEnd = ((TextView) this).mContext.getResources().getDimensionPixelSize(R.dimen.qs_footer_clock_margin_end);
        super.onAttachedToWindow();
        SystemTypefaceHelper.Companion companion = SystemTypefaceHelper.Companion;
        SystemTypefaceHelper companion2 = companion.getInstance(((TextView) this).mContext);
        SystemTypefaceHelper companion3 = companion.getInstance(((TextView) this).mContext);
        Objects.requireNonNull(companion3);
        OplusQSClock$$ExternalSyntheticLambda0 oplusQSClock$$ExternalSyntheticLambda0 = new OplusQSClock$$ExternalSyntheticLambda0();
        oplusQSClock$$ExternalSyntheticLambda0.f$0 = companion3;
        VarHandle.storeStoreFence();
        companion2.addCallback(this, oplusQSClock$$ExternalSyntheticLambda0);
    }

    @Override // com.android.systemui.statusbar.policy.Clock, android.widget.TextView, android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        if (getResources().getConfiguration().fontScale != configuration.fontScale) {
            Resources resources = getResources();
            getResources();
            resources.updateConfiguration(configuration, Resources.getSystem().getDisplayMetrics());
        }
        setTextSize(0, ((TextView) this).mContext.getResources().getDimensionPixelSize(R.dimen.stat_clock_size));
        this.mPaddingEnd = ((TextView) this).mContext.getResources().getDimensionPixelSize(R.dimen.qs_footer_clock_margin_end);
        super.onConfigurationChanged(configuration);
    }

    @Override // com.android.systemui.statusbar.policy.Clock, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        SystemTypefaceHelper.Companion.getInstance(((TextView) this).mContext).removeCallback(this);
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        setTextSize(0, ((TextView) this).mContext.getResources().getDimensionPixelSize(R.dimen.stat_clock_size));
    }

    @Override // com.android.systemui.statusbar.policy.Clock, android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i2) {
        if (this.mShowSeconds) {
            super.onMeasure(i, i2);
        } else {
            updateMinWidth();
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(getMinimumWidth(), 1073741824), i2);
        }
    }

    @Override // com.android.systemui.statusbar.policy.Clock
    public final void reloadDimens() {
        setTextSize(0, ((TextView) this).mContext.getResources().getDimensionPixelSize(R.dimen.stat_clock_size));
        this.mPaddingEnd = ((TextView) this).mContext.getResources().getDimensionPixelSize(R.dimen.qs_footer_clock_margin_end);
        refreshWidth();
    }

    public void updateMinWidth() {
        if (this.mShowSeconds) {
            return;
        }
        int iCalculateMinutesTextWidth = (int) (calculateMinutesTextWidth() + this.mPaddingEnd);
        if (getMinimumWidth() != iCalculateMinutesTextWidth) {
            setMinimumWidth(iCalculateMinutesTextWidth);
        }
    }

    public OplusQSClock(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mPaddingEnd = 0;
    }
}
