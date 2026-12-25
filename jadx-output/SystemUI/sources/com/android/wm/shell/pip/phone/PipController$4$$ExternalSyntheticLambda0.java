package com.android.wm.shell.pip.phone;

import com.android.wm.shell.pip.phone.PipController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class PipController$4$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ PipController$4$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                ((PipController.AnonymousClass4) obj).lambda$insetsChanged$0();
                break;
            case 1:
                ((PipController.PipImpl) obj).lambda$expandPip$0();
                break;
            default:
                ((PipController.PipImpl) obj).lambda$showPictureInPictureMenu$6();
                break;
        }
    }
}
