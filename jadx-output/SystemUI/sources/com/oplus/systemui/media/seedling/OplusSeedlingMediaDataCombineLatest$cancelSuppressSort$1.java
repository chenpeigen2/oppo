package com.oplus.systemui.media.seedling;

import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusSeedlingMediaDataCombineLatest$cancelSuppressSort$1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ OplusSeedlingMediaDataCombineLatest this$0;

    public /* synthetic */ OplusSeedlingMediaDataCombineLatest$cancelSuppressSort$1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                this.this$0.setSuppressMediaListSort(false);
                break;
            default:
                this.this$0.setSuppressSeekBarUpdate(false);
                Function0 function0 = this.this$0.onSeekBarSuppressEnd;
                if (function0 != null) {
                    function0.invoke();
                }
                this.this$0.onSeekBarSuppressEnd = null;
                break;
        }
    }
}
