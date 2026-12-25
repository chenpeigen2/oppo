package com.oplus.drs.statistics.data;

import android.content.Context;
import com.oplus.keyguard.security.view.OplusKeyguardSimInputViewController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public class AppStartBean extends TrackEvent {
    private static final String LOGIN_TIME = "loginTime";
    private String mTime;

    public AppStartBean(Context context, String str) {
        super(context);
        this.mTime = str;
        addTrackInfo(LOGIN_TIME, str);
    }

    @Override // com.oplus.drs.statistics.data.TrackEvent
    public int getEventType() {
        return 1000;
    }

    public String getTime() {
        return this.mTime;
    }

    public void setTime(String str) {
        this.mTime = str;
        addTrackInfo(LOGIN_TIME, str);
    }

    public String toString() {
        return "loginTime is :" + getTime() + OplusKeyguardSimInputViewController.LINE_BREAKS;
    }
}
