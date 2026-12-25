package com.oplus.flexibletask;

import com.oplus.flexibletask.animation.SurfaceAnimValueHolder;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class OplusFlexibleRotationSpringAnimation$$ExternalSyntheticLambda2 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ OplusFlexibleRotationSpringAnimation f$0;
    public /* synthetic */ SurfaceAnimValueHolder f$1;

    public /* synthetic */ OplusFlexibleRotationSpringAnimation$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                this.f$0.lambda$startFlexibleRotationMultiSpringAnimation$0(this.f$1, (SurfaceAnimValueHolder.SurfaceProperty) obj);
                break;
            default:
                this.f$0.lambda$startSnapshotAlphaAnimationInner$4(this.f$1, (SurfaceAnimValueHolder.SurfaceProperty) obj);
                break;
        }
    }
}
