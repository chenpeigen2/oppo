package com.android.wm.shell.compatui.api;

import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class CompatUIHandlerKt {
    public static final CompatUIHandler append(final CompatUIHandler compatUIHandler, final CompatUIHandler compatUIHandler2) {
        return new CompatUIHandler() { // from class: com.android.wm.shell.compatui.api.CompatUIHandlerKt.append.1
            @Override // com.android.wm.shell.compatui.api.CompatUIHandler
            public void onCompatInfoChanged(CompatUIInfo compatUIInfo) {
                compatUIHandler.onCompatInfoChanged(compatUIInfo);
                compatUIHandler2.onCompatInfoChanged(compatUIInfo);
            }

            @Override // com.android.wm.shell.compatui.api.CompatUIHandler
            public void sendCompatUIRequest(CompatUIRequest compatUIRequest) {
                compatUIHandler.sendCompatUIRequest(compatUIRequest);
                compatUIHandler2.sendCompatUIRequest(compatUIRequest);
            }

            @Override // com.android.wm.shell.compatui.api.CompatUIHandler
            public void setCallback(Consumer<CompatUIEvent> consumer) {
                compatUIHandler.setCallback(consumer);
                compatUIHandler2.setCallback(consumer);
            }
        };
    }
}
