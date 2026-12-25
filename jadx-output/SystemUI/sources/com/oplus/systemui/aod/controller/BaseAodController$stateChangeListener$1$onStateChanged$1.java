package com.oplus.systemui.aod.controller;

import com.android.systemui.aod.OplusDozeServiceEx;
import com.oplus.systemui.aod.utils.OplusOSAodManager;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class BaseAodController$stateChangeListener$1$onStateChanged$1 implements Runnable {
    public /* synthetic */ OplusDozeServiceEx $service;
    public /* synthetic */ BaseAodController this$0;

    @Override // java.lang.Runnable
    public final void run() {
        if (this.$service.isDozing()) {
            OplusOSAodManager.getInstance().setAodIsShow(true);
            this.$service.onDreamingStarted(true);
            LogUtil.i$default(LogUtil.TAG_AOD, this.this$0.getTAG(), "show sub display aod from state changed", null, 8);
        }
    }
}
