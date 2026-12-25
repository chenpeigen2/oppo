package com.android.wm.shell.pip.tv;

import android.view.View;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class TvPipMenuView$$ExternalSyntheticLambda3 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ float f$0;
    public /* synthetic */ View f$1;

    public /* synthetic */ TvPipMenuView$$ExternalSyntheticLambda3(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                TvPipMenuView.lambda$animateAlphaTo$1(this.f$0, this.f$1);
                break;
            default:
                TvPipMenuView.lambda$animateAlphaTo$2(this.f$0, this.f$1);
                break;
        }
    }
}
