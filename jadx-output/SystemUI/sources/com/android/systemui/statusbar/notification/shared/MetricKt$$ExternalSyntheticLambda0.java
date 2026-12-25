package com.android.systemui.statusbar.notification.shared;

import android.R;
import android.app.Notification;
import android.content.Context;
import android.text.TextUtils;
import com.android.systemui.statusbar.notification.shared.Metric;
import java.time.Duration;
import java.time.Instant;
import kotlin.jvm.functions.Function1;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class MetricKt$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ Context f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Context context = this.f$0;
        Notification.Metric metric = (Notification.Metric) obj;
        Notification.Metric.TimeDifference value = metric.getValue();
        Notification.Metric.MetricValue.ValueString valueString = value.toValueString(context);
        CharSequence string = !TextUtils.isEmpty(valueString.subtext()) ? context.getString(R.string.permlab_accessLocationExtraCommands, metric.getLabel(), valueString.subtext()) : metric.getLabel();
        string.getClass();
        if (!(value instanceof Notification.Metric.TimeDifference)) {
            return new Metric.Text(valueString.textVariants(), string);
        }
        Notification.Metric.TimeDifference timeDifference = value;
        boolean z = timeDifference.getFormat() == 1;
        boolean zIsTimer = timeDifference.isTimer();
        if (timeDifference.getZeroTime() != null) {
            Instant zeroTime = timeDifference.getZeroTime();
            if (zeroTime != null) {
                return new Metric.TimeDifference.Instant(zeroTime, zIsTimer, z, string);
            }
            Path$$ExternalSyntheticBUOutline0.m$1("Required value was null.");
            return null;
        }
        if (timeDifference.getZeroElapsedRealtime() != null) {
            Long zeroElapsedRealtime = timeDifference.getZeroElapsedRealtime();
            if (zeroElapsedRealtime != null) {
                return new Metric.TimeDifference.ElapsedRealtime(zeroElapsedRealtime.longValue(), zIsTimer, z, string);
            }
            Path$$ExternalSyntheticBUOutline0.m$1("Required value was null.");
            return null;
        }
        if (timeDifference.getPausedDuration() == null) {
            return new Metric.Text(valueString.textVariants(), string);
        }
        Duration pausedDuration = timeDifference.getPausedDuration();
        if (pausedDuration != null) {
            return new Metric.TimeDifference.Paused(pausedDuration, zIsTimer, z, string);
        }
        Path$$ExternalSyntheticBUOutline0.m$1("Required value was null.");
        return null;
    }
}
