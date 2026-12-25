package com.android.systemui.statusbar.phone;

import android.content.Context;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class ScrimStateEx {
    private final Context context;

    public ScrimStateEx(Context context) {
        this.context = context;
    }

    public int adjustBouncerBehindTint(int i) {
        return i;
    }

    public float adjustBouncerNotifAlpha(float f) {
        return f;
    }

    public float adjustBouncerScrimmedFrontAlpha(float f) {
        return f;
    }

    public int adjustBouncerScrimmedFrontTint(int i) {
        return i;
    }

    public float getScrimAlpha() {
        return -1.0f;
    }

    public float getScrimAlphaWhenLeaveOpenOnKeyguard(boolean z) {
        return -1.0f;
    }

    public long getScrimAnimDurationWhileSmoothTransition() {
        return 0L;
    }

    public boolean isOplusLogic() {
        return false;
    }

    public void setQsVisible(boolean z) {
    }

    public boolean shouldShowKGClockWhileEnterAod() {
        return false;
    }
}
