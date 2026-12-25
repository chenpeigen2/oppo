package com.oplus.drs.statistics.data;

import android.content.Context;
import com.oplus.keyguard.security.view.OplusKeyguardSimInputViewController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public class AppLogBean extends TrackEvent {
    private static final String EVENT_BODY = "eventBody";
    private static final String EVENT_TYPE = "eventType";
    private String mBody;
    private String mType;

    public AppLogBean(Context context, String str, String str2) {
        super(context);
        this.mType = str;
        this.mBody = str2;
        addTrackInfo("eventType", str);
        addTrackInfo(EVENT_BODY, this.mBody);
    }

    public String getBody() {
        return this.mBody;
    }

    @Override // com.oplus.drs.statistics.data.TrackEvent
    public int getEventType() {
        return 1002;
    }

    public String getType() {
        return this.mType;
    }

    public void setAppLog(String str) {
        this.mBody = str;
        addTrackInfo(EVENT_BODY, str);
    }

    public void setType(String str) {
        this.mType = str;
        addTrackInfo("eventType", str);
    }

    public String toString() {
        return "type is :" + getEventType() + "\nbody is :" + getBody() + OplusKeyguardSimInputViewController.LINE_BREAKS;
    }
}
