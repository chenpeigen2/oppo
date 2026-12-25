package com.android.wm.shell.compatui.letterbox.events;

import com.android.wm.shell.dagger.WMSingleton;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
@WMSingleton
/* loaded from: classes4.dex */
public final class LetterboxState {
    private volatile int lastInputSourceId = -1;

    public final int getLastInputSourceId() {
        return this.lastInputSourceId;
    }

    public final void setLastInputSourceId(int i) {
        this.lastInputSourceId = i;
    }
}
