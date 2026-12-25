package com.android.systemui.shade;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ShadeControllerImpl$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ShadeControllerImpl f$0;

    public /* synthetic */ ShadeControllerImpl$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        ShadeControllerImpl shadeControllerImpl = this.f$0;
        switch (i) {
            case 0:
                shadeControllerImpl.animateCollapseShade(1.0f, 0, true, false);
                break;
            case 1:
                shadeControllerImpl.getNpvc().animateCollapseQs(false);
                break;
            case 2:
                shadeControllerImpl.animateCollapseShade(0);
                break;
            case 3:
                shadeControllerImpl.collapseShadeInternal();
                break;
            case 4:
                shadeControllerImpl.runPostCollapseActions();
                break;
            default:
                shadeControllerImpl.animateExpandQs();
                break;
        }
    }
}
