package com.android.wm.shell.hidedisplaycutout;

import android.view.SurfaceControl;
import android.window.WindowContainerToken;
import android.window.WindowContainerTransaction;
import java.util.function.BiConsumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class HideDisplayCutoutOrganizer$$ExternalSyntheticLambda0 implements BiConsumer {
    public /* synthetic */ HideDisplayCutoutOrganizer f$0;
    public /* synthetic */ WindowContainerTransaction f$1;
    public /* synthetic */ SurfaceControl.Transaction f$2;

    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        this.f$0.lambda$applyAllBoundsAndOffsets$0(this.f$1, this.f$2, (WindowContainerToken) obj, (SurfaceControl) obj2);
    }
}
