package com.android.systemui.accessibility.floatingmenu;

import android.os.Handler;
import android.os.Trace;
import com.android.internal.accessibility.dialog.AccessibilityTargetHelper;
import java.lang.invoke.VarHandle;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class MenuInfoRepository$$ExternalSyntheticLambda2 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ MenuInfoRepository$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                MenuInfoRepository menuInfoRepository = (MenuInfoRepository) this.f$0;
                MenuViewModel$$ExternalSyntheticLambda2 menuViewModel$$ExternalSyntheticLambda2 = (MenuViewModel$$ExternalSyntheticLambda2) this.f$1;
                menuInfoRepository.getClass();
                Trace.traceBegin(8L, "MenuInfoRepository#loadMenuTargetFeatures");
                List targets = AccessibilityTargetHelper.getTargets(menuInfoRepository.mContext, 1);
                Trace.traceEnd(8L);
                Handler handler = menuInfoRepository.mHandler;
                MenuInfoRepository$$ExternalSyntheticLambda2 menuInfoRepository$$ExternalSyntheticLambda2 = new MenuInfoRepository$$ExternalSyntheticLambda2(2);
                menuInfoRepository$$ExternalSyntheticLambda2.f$1 = menuViewModel$$ExternalSyntheticLambda2;
                menuInfoRepository$$ExternalSyntheticLambda2.f$0 = targets;
                VarHandle.storeStoreFence();
                handler.post(menuInfoRepository$$ExternalSyntheticLambda2);
                break;
            case 1:
                MenuInfoRepository menuInfoRepository2 = (MenuInfoRepository) this.f$0;
                List list = (List) this.f$1;
                Trace.traceBegin(8L, "MenuInfoRepository#mSettingsContentsCallback");
                menuInfoRepository2.mSettingsContentsCallback.mOriginalTargets.setValue(list);
                Trace.traceEnd(8L);
                break;
            default:
                MenuViewModel$$ExternalSyntheticLambda2 menuViewModel$$ExternalSyntheticLambda22 = (MenuViewModel$$ExternalSyntheticLambda2) this.f$1;
                List list2 = (List) this.f$0;
                Trace.traceBegin(8L, "MenuInfoRepository#onReady");
                menuViewModel$$ExternalSyntheticLambda22.onReady(list2);
                Trace.traceEnd(8L);
                break;
        }
    }
}
