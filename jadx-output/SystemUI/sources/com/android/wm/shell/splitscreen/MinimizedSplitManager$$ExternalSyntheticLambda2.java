package com.android.wm.shell.splitscreen;

import com.android.wm.shell.splitscreen.MinimizedSplitManager;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class MinimizedSplitManager$$ExternalSyntheticLambda2 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ MinimizedSplitManager$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                ((MinimizedSplitManager) obj).lambda$needInterceptInMinimized$1();
                break;
            case 1:
                ((MinimizedSplitManager) obj).lambda$needInterceptInMinimized$2();
                break;
            case 2:
                ((MinimizedSplitManager) obj).releaseSplitNormalDecor();
                break;
            default:
                ((MinimizedSplitManager.NormalSplitDecorManager) obj).lambda$release$2();
                break;
        }
    }
}
