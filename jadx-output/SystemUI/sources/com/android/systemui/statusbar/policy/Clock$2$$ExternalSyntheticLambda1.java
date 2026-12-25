package com.android.systemui.statusbar.policy;

import com.android.systemui.statusbar.policy.Clock;
import java.util.Locale;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class Clock$2$$ExternalSyntheticLambda1 implements Runnable {
    public /* synthetic */ Clock.AnonymousClass2 f$0;

    @Override // java.lang.Runnable
    public final void run() {
        Clock.AnonymousClass2 anonymousClass2 = this.f$0;
        Locale locale = anonymousClass2.this$0.getResources().getConfiguration().locale;
        if (locale.equals(anonymousClass2.this$0.mLocale)) {
            return;
        }
        Clock clock = anonymousClass2.this$0;
        clock.mLocale = locale;
        clock.mContentDescriptionFormatString = "";
        clock.mDateTimePatternGenerator = null;
    }
}
