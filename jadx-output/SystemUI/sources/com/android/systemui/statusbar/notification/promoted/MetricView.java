package com.android.systemui.statusbar.notification.promoted;

import android.view.View;
import android.widget.Chronometer;
import android.widget.TextView;
import com.android.internal.widget.NotificationMetricTextView;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class MetricView {
    private final Chronometer chronometer;
    private final View container;
    private final TextView label;
    private final NotificationMetricTextView textValue;

    public MetricView(View view, TextView textView, NotificationMetricTextView notificationMetricTextView, Chronometer chronometer) {
        this.container = view;
        this.label = textView;
        this.textValue = notificationMetricTextView;
        this.chronometer = chronometer;
    }

    public final Chronometer getChronometer() {
        return this.chronometer;
    }

    public final View getContainer() {
        return this.container;
    }

    public final TextView getLabel() {
        return this.label;
    }

    public final NotificationMetricTextView getTextValue() {
        return this.textValue;
    }
}
