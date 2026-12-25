package com.oplus.drs.statistics.data;

import android.content.Context;
import com.oplus.keyguard.security.view.OplusKeyguardSimInputViewController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public class PageVisitBean extends TrackEvent {
    private static final String PAGE_VISIT_ACTIVIES = "activities";
    private static final String PAGE_VISIT_DURATION = "duration";
    private static final String PAGE_VISIT_TIME = "time";
    private String mActivities;
    private long mDuration;
    private String mTime;

    public PageVisitBean(Context context) {
        super(context);
    }

    public String getActivities() {
        return this.mActivities;
    }

    public long getDuration() {
        return this.mDuration;
    }

    @Override // com.oplus.drs.statistics.data.TrackEvent
    public int getEventType() {
        return 1003;
    }

    public String getTime() {
        return this.mTime;
    }

    public void setActivities(String str) {
        this.mActivities = str;
        addTrackInfo(PAGE_VISIT_ACTIVIES, str);
    }

    public void setDuration(long j) {
        this.mDuration = j;
        addTrackInfo(PAGE_VISIT_DURATION, j);
    }

    public void setTime(String str) {
        this.mTime = str;
        addTrackInfo(PAGE_VISIT_TIME, str);
    }

    public String toString() {
        return "time is :" + getTime() + "\nduration is :" + getDuration() + "\nactivities is :" + getActivities() + OplusKeyguardSimInputViewController.LINE_BREAKS;
    }
}
