package com.android.systemui.util.time;

import android.content.Context;
import android.text.format.DateFormat;
import com.android.systemui.settings.UserTracker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class DateFormatUtil {
    public final Context mContext;
    public final UserTracker mUserTracker;

    public DateFormatUtil(Context context, UserTracker userTracker) {
        this.mContext = context;
        this.mUserTracker = userTracker;
    }

    public final boolean is24HourFormat() {
        return DateFormat.is24HourFormat(this.mContext, this.mUserTracker.getUserId());
    }
}
