package com.coui.appcompat.toolbar;

import com.coui.appcompat.toolbar.COUIToolbar;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class COUIToolbar$$ExternalSyntheticLambda1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ COUIToolbar$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                ((COUIToolbar) obj).lambda$schedulePhaseInIncomingMenuTransition$8();
                break;
            case 1:
                ((COUIToolbar.AnonymousClass4) obj).lambda$onPreDraw$0();
                break;
            default:
                ((COUIToolbar.AnonymousClass4) obj).lambda$onPreDraw$1();
                break;
        }
    }
}
