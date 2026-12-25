package com.oplus.drs.statistics.data;

import android.content.Context;
import com.oplus.keyguard.security.view.OplusKeyguardSimInputViewController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public class DynamicEventBean extends TrackEvent {
    private static final String EVENT_BODY = "eventBody";
    private static final String UPLOAD_MODE = "uploadMode";
    private String mBody;
    private int mUploadMode;

    public DynamicEventBean(Context context, int i, String str) {
        super(context);
        this.mUploadMode = i;
        this.mBody = str;
        addTrackInfo(UPLOAD_MODE, i);
        addTrackInfo(EVENT_BODY, this.mBody);
    }

    public String getBody() {
        return this.mBody;
    }

    @Override // com.oplus.drs.statistics.data.TrackEvent
    public int getEventType() {
        return 1007;
    }

    public int getUploadMode() {
        return this.mUploadMode;
    }

    public void setBody(String str) {
        this.mBody = str;
        addTrackInfo(EVENT_BODY, str);
    }

    public void setUploadMode(int i) {
        this.mUploadMode = i;
        addTrackInfo(UPLOAD_MODE, i);
    }

    public String toString() {
        return "uploadMode is :" + this.mUploadMode + "\nbody is :" + getBody() + OplusKeyguardSimInputViewController.LINE_BREAKS;
    }
}
