package com.android.wm.shell.startingsurface;

import android.graphics.drawable.Drawable;
import com.android.wm.shell.startingsurface.SplashscreenIconDrawableFactory;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class SplashscreenIconDrawableFactory$ImmobileIconDrawable$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ SplashscreenIconDrawableFactory.ImmobileIconDrawable f$0;
    public /* synthetic */ Drawable f$1;
    public /* synthetic */ int f$2;

    public /* synthetic */ SplashscreenIconDrawableFactory$ImmobileIconDrawable$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                this.f$0.lambda$new$0(this.f$1, this.f$2);
                break;
            default:
                this.f$0.lambda$new$1(this.f$1, this.f$2);
                break;
        }
    }
}
