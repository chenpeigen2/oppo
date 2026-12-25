package com.android.wm.shell.pip2.phone;

import android.app.ActivityManager;
import android.graphics.Rect;
import com.android.wm.shell.pip2.phone.PipController;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class PipController$IPipImpl$$ExternalSyntheticLambda4 implements Consumer {
    public /* synthetic */ Rect[] f$0;
    public /* synthetic */ ActivityManager.RunningTaskInfo f$1;
    public /* synthetic */ int f$2;
    public /* synthetic */ Rect f$3;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        PipController.IPipImpl.lambda$startSwipePipToHome$2(this.f$0, this.f$1, this.f$2, this.f$3, (PipController) obj);
    }
}
