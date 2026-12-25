package com.android.systemui.statusbar.policy;

import com.android.systemui.statusbar.policy.Clock;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.TimeZone;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class Clock$2$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ Clock.AnonymousClass2 f$0;
    public /* synthetic */ String f$1;

    @Override // java.lang.Runnable
    public final void run() {
        Clock.AnonymousClass2 anonymousClass2 = this.f$0;
        String str = this.f$1;
        anonymousClass2.this$0.mCalendar = Calendar.getInstance(TimeZone.getTimeZone(str));
        Clock clock = anonymousClass2.this$0;
        SimpleDateFormat simpleDateFormat = clock.mClockFormat;
        if (simpleDateFormat != null) {
            simpleDateFormat.setTimeZone(clock.mCalendar.getTimeZone());
        }
        Clock clock2 = anonymousClass2.this$0;
        SimpleDateFormat simpleDateFormat2 = clock2.mContentDescriptionFormat;
        if (simpleDateFormat2 != null) {
            simpleDateFormat2.setTimeZone(clock2.mCalendar.getTimeZone());
        }
    }
}
