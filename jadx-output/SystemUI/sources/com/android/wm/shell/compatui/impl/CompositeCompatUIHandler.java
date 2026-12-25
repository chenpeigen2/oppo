package com.android.wm.shell.compatui.impl;

import com.android.wm.shell.compatui.api.CompatUIEvent;
import com.android.wm.shell.compatui.api.CompatUIHandler;
import com.android.wm.shell.compatui.api.CompatUIHandlerKt;
import com.android.wm.shell.compatui.api.CompatUIInfo;
import com.android.wm.shell.compatui.api.CompatUIRequest;
import com.android.wm.shell.compatui.api.CompatUISharedStateHandler;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class CompositeCompatUIHandler implements CompatUIHandler {
    private final /* synthetic */ CompatUIHandler $$delegate_0;

    public CompositeCompatUIHandler(CompatUISharedStateHandler compatUISharedStateHandler, DefaultCompatUIHandler defaultCompatUIHandler) {
        this.$$delegate_0 = CompatUIHandlerKt.append(compatUISharedStateHandler, defaultCompatUIHandler);
    }

    @Override // com.android.wm.shell.compatui.api.CompatUIHandler
    public void onCompatInfoChanged(CompatUIInfo compatUIInfo) {
        this.$$delegate_0.onCompatInfoChanged(compatUIInfo);
    }

    @Override // com.android.wm.shell.compatui.api.CompatUIHandler
    public void sendCompatUIRequest(CompatUIRequest compatUIRequest) {
        this.$$delegate_0.sendCompatUIRequest(compatUIRequest);
    }

    @Override // com.android.wm.shell.compatui.api.CompatUIHandler
    public void setCallback(Consumer<CompatUIEvent> consumer) {
        this.$$delegate_0.setCallback(consumer);
    }
}
