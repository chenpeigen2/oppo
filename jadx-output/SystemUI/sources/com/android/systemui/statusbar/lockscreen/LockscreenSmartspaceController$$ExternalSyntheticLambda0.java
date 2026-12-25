package com.android.systemui.statusbar.lockscreen;

import android.app.smartspace.SmartspaceSession;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class LockscreenSmartspaceController$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ LockscreenSmartspaceController f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        LockscreenSmartspaceController lockscreenSmartspaceController = this.f$0;
        switch (i) {
            case 0:
                SmartspaceSession session = lockscreenSmartspaceController.getSession();
                if (session != null) {
                    session.requestSmartspaceUpdate();
                }
                break;
            default:
                lockscreenSmartspaceController.updateTextColorFromRegionSampler();
                break;
        }
        return Unit.INSTANCE;
    }
}
