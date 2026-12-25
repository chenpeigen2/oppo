package com.oplus.systemui.volume;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class VolumeListAdapter$switchToDataSourceSide$1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object this$0;

    public /* synthetic */ VolumeListAdapter$switchToDataSourceSide$1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                ((VolumeListAdapter) this.this$0).mDiffer.submitList(null, null);
                break;
            default:
                ((VolumeListAdapter$switchToColdPanelExpand$1$$ExternalSyntheticLambda0) this.this$0).invoke();
                break;
        }
    }
}
