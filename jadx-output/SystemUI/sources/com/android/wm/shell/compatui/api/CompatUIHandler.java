package com.android.wm.shell.compatui.api;

import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface CompatUIHandler {
    void onCompatInfoChanged(CompatUIInfo compatUIInfo);

    void sendCompatUIRequest(CompatUIRequest compatUIRequest);

    void setCallback(Consumer<CompatUIEvent> consumer);
}
