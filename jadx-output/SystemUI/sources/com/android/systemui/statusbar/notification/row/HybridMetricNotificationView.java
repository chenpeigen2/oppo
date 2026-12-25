package com.android.systemui.statusbar.notification.row;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.Chronometer;
import android.widget.TextView;
import com.android.systemui.R;
import com.android.systemui.statusbar.ViewTransformationHelper;
import com.android.systemui.statusbar.notification.shared.Metric;
import java.util.List;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class HybridMetricNotificationView extends HybridNotificationView {
    public Chronometer _metricChronometer;
    public TextView _metricLabel;
    public TextView _metricValue;

    public /* synthetic */ HybridMetricNotificationView(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i, (i3 & 8) != 0 ? 0 : i2);
    }

    public final void bind(CharSequence charSequence, Metric metric) {
        if (metric == null) {
            bind(charSequence, null, null);
            return;
        }
        boolean z = charSequence == null || StringsKt__StringsKt.isBlank(charSequence);
        if (z) {
            charSequence = metric.getLabel();
        }
        bind(charSequence, null, null);
        TextView textView = this._metricLabel;
        if (textView == null) {
            textView = null;
        }
        textView.setText(!z ? metric.getLabel() : null);
        TextView textView2 = this._metricLabel;
        if (textView2 == null) {
            textView2 = null;
        }
        textView2.setVisibility(!z ? 0 : 8);
        if (metric instanceof Metric.Text) {
            TextView textView3 = this._metricValue;
            if (textView3 == null) {
                textView3 = null;
            }
            textView3.setText((CharSequence) CollectionsKt___CollectionsKt.first((List) ((Metric.Text) metric).getTextVariants()));
            TextView textView4 = this._metricValue;
            if (textView4 == null) {
                textView4 = null;
            }
            textView4.setVisibility(0);
            Chronometer chronometer = this._metricChronometer;
            (chronometer != null ? chronometer : null).setVisibility(8);
            return;
        }
        if (!(metric instanceof Metric.TimeDifference)) {
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
            return;
        }
        TextView textView5 = this._metricValue;
        if (textView5 == null) {
            textView5 = null;
        }
        textView5.setVisibility(8);
        Chronometer chronometer2 = this._metricChronometer;
        if (chronometer2 == null) {
            chronometer2 = null;
        }
        chronometer2.setVisibility(0);
        Chronometer chronometer3 = this._metricChronometer;
        if (chronometer3 == null) {
            chronometer3 = null;
        }
        Metric.TimeDifference timeDifference = (Metric.TimeDifference) metric;
        chronometer3.setCountDown(timeDifference.isTimer());
        Chronometer chronometer4 = this._metricChronometer;
        if (chronometer4 == null) {
            chronometer4 = null;
        }
        chronometer4.setUseAdaptiveFormat(timeDifference.getUseAdaptiveFormat());
        Chronometer chronometer5 = this._metricChronometer;
        if (chronometer5 == null) {
            chronometer5 = null;
        }
        chronometer5.setFormat(null);
        Chronometer chronometer6 = this._metricChronometer;
        if (chronometer6 == null) {
            chronometer6 = null;
        }
        chronometer6.setStarted(true ^ (metric instanceof Metric.TimeDifference.Paused));
        if (timeDifference instanceof Metric.TimeDifference.ElapsedRealtime) {
            Chronometer chronometer7 = this._metricChronometer;
            (chronometer7 != null ? chronometer7 : null).setBase(((Metric.TimeDifference.ElapsedRealtime) metric).getZeroElapsedRealtime());
        } else if (timeDifference instanceof Metric.TimeDifference.Instant) {
            Chronometer chronometer8 = this._metricChronometer;
            (chronometer8 != null ? chronometer8 : null).setBase(((Metric.TimeDifference.Instant) metric).getZeroTime());
        } else if (!(timeDifference instanceof Metric.TimeDifference.Paused)) {
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
        } else {
            Chronometer chronometer9 = this._metricChronometer;
            (chronometer9 != null ? chronometer9 : null).setPausedDuration(((Metric.TimeDifference.Paused) metric).getPausedDuration());
        }
    }

    public final Chronometer getMetricChronometer() {
        Chronometer chronometer = this._metricChronometer;
        if (chronometer == null) {
            return null;
        }
        return chronometer;
    }

    public final TextView getMetricLabel() {
        TextView textView = this._metricLabel;
        if (textView == null) {
            return null;
        }
        return textView;
    }

    public final TextView getMetricValue() {
        TextView textView = this._metricValue;
        if (textView == null) {
            return null;
        }
        return textView;
    }

    @Override // com.android.systemui.statusbar.notification.row.HybridNotificationView, android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        this._metricLabel = (TextView) requireViewById(R.id.metric_label_0);
        this._metricValue = (TextView) requireViewById(R.id.metric_value_0);
        this._metricChronometer = (Chronometer) requireViewById(R.id.metric_chronometer_0);
        TextView textView = this._metricLabel;
        if (textView == null) {
            textView = null;
        }
        HybridNotificationView.applyTextColor(textView, this.mTextColor);
        TextView textView2 = this._metricValue;
        if (textView2 == null) {
            textView2 = null;
        }
        HybridNotificationView.applyTextColor(textView2, this.mTextColor);
        Chronometer chronometer = this._metricChronometer;
        if (chronometer == null) {
            chronometer = null;
        }
        HybridNotificationView.applyTextColor(chronometer, this.mTextColor);
        ViewTransformationHelper viewTransformationHelper = this.mTransformationHelper;
        TextView textView3 = this._metricLabel;
        if (textView3 == null) {
            textView3 = null;
        }
        viewTransformationHelper.addViewTransformingToSimilar(textView3);
        ViewTransformationHelper viewTransformationHelper2 = this.mTransformationHelper;
        TextView textView4 = this._metricValue;
        if (textView4 == null) {
            textView4 = null;
        }
        viewTransformationHelper2.addViewTransformingToSimilar(textView4);
        ViewTransformationHelper viewTransformationHelper3 = this.mTransformationHelper;
        Chronometer chronometer2 = this._metricChronometer;
        viewTransformationHelper3.addViewTransformingToSimilar(chronometer2 != null ? chronometer2 : null);
    }

    public HybridMetricNotificationView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
    }

    public HybridMetricNotificationView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
    }

    public HybridMetricNotificationView(Context context) {
        this(context, null, 0, 0, 14, null);
    }

    public HybridMetricNotificationView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
    }
}
