package com.google.android.material.appbar;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class COUICollapsingToolbarLayout$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ COUICollapsingToolbarLayout$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                ((COUICollapsingToolbarLayout) this.f$0).lambda$startParallelTitleExitForEditMode$4((Runnable) this.f$1);
                break;
            case 1:
                COUICollapsingToolbarLayout.lambda$performEditModeTransition$2((boolean[]) this.f$0, (Runnable) this.f$1);
                break;
            default:
                ((COUICollapsingToolbarLayout) this.f$0).lambda$performEditModeTransition$3((CharSequence) this.f$1);
                break;
        }
    }
}
