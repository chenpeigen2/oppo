package com.android.wm.shell.startingsurface;

import android.window.SplashScreenView;
import com.android.wm.shell.startingsurface.WindowlessSplashWindowCreator;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class WindowlessSplashWindowCreator$$ExternalSyntheticLambda0 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ WindowlessSplashWindowCreator.SplashScreenViewSupplier f$0;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.$r8$classId;
        WindowlessSplashWindowCreator.SplashScreenViewSupplier splashScreenViewSupplier = this.f$0;
        switch (i) {
            case 0:
                splashScreenViewSupplier.setView((SplashScreenView) obj);
                break;
            default:
                splashScreenViewSupplier.setUiThreadInitTask((Runnable) obj);
                break;
        }
    }
}
