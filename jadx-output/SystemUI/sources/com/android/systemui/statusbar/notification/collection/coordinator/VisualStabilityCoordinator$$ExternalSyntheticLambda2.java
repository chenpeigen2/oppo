package com.android.systemui.statusbar.notification.collection.coordinator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class VisualStabilityCoordinator$$ExternalSyntheticLambda2 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ VisualStabilityCoordinator f$0;
    public /* synthetic */ String f$1;

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                VisualStabilityCoordinator visualStabilityCoordinator = this.f$0;
                visualStabilityCoordinator.mEntriesThatCanMoveFreely.remove(this.f$1);
                break;
            default:
                VisualStabilityCoordinator visualStabilityCoordinator2 = this.f$0;
                visualStabilityCoordinator2.mEntriesThatCanChangeSection.remove(this.f$1);
                break;
        }
    }
}
