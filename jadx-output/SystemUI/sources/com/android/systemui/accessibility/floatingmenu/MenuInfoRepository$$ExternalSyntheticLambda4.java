package com.android.systemui.accessibility.floatingmenu;

import android.os.Handler;
import android.os.Trace;
import com.android.internal.accessibility.dialog.AccessibilityTargetHelper;
import java.lang.invoke.VarHandle;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class MenuInfoRepository$$ExternalSyntheticLambda4 implements Runnable {
    public /* synthetic */ MenuInfoRepository f$0;

    @Override // java.lang.Runnable
    public final void run() {
        MenuInfoRepository menuInfoRepository = this.f$0;
        Trace.traceBegin(8L, "MenuInfoRepository#onTargetFeaturesChanged");
        int i = 1;
        List targets = AccessibilityTargetHelper.getTargets(menuInfoRepository.mContext, 1);
        Trace.traceEnd(8L);
        if (menuInfoRepository.mSettingsContentsCallback == null) {
            return;
        }
        Handler handler = menuInfoRepository.mHandler;
        MenuInfoRepository$$ExternalSyntheticLambda2 menuInfoRepository$$ExternalSyntheticLambda2 = new MenuInfoRepository$$ExternalSyntheticLambda2(i);
        menuInfoRepository$$ExternalSyntheticLambda2.f$0 = menuInfoRepository;
        menuInfoRepository$$ExternalSyntheticLambda2.f$1 = targets;
        VarHandle.storeStoreFence();
        handler.post(menuInfoRepository$$ExternalSyntheticLambda2);
    }
}
