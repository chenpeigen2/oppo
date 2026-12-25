package com.android.wm.shell.pip.tv;

import android.content.res.Resources;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class TvPipMenuEduTextDrawer$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ TvPipMenuEduTextDrawer f$0;

    public /* synthetic */ TvPipMenuEduTextDrawer$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() throws Resources.NotFoundException {
        int i = this.$r8$classId;
        TvPipMenuEduTextDrawer tvPipMenuEduTextDrawer = this.f$0;
        switch (i) {
            case 0:
                tvPipMenuEduTextDrawer.closeDrawer();
                break;
            default:
                tvPipMenuEduTextDrawer.startScrollEduText();
                break;
        }
    }
}
