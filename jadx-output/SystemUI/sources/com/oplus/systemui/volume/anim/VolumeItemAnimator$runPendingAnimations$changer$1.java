package com.oplus.systemui.volume.anim;

import com.oplus.systemui.volume.anim.VolumeItemAnimator;
import java.util.ArrayList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class VolumeItemAnimator$runPendingAnimations$changer$1 implements Runnable {
    public /* synthetic */ ArrayList $changes;
    public /* synthetic */ VolumeItemAnimator this$0;

    @Override // java.lang.Runnable
    public final void run() {
        ArrayList arrayList = this.$changes;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            VolumeItemAnimator.access$animateChangeImpl(this.this$0, (VolumeItemAnimator.ChangeInfo) obj);
        }
        this.$changes.clear();
        this.this$0.getMChangesList().remove(this.$changes);
    }
}
