package com.android.wm.shell.startingsurface;

import android.graphics.drawable.AdaptiveIconDrawable;
import android.graphics.drawable.Drawable;
import com.android.wm.shell.startingsurface.SplashscreenContentDrawer;
import java.util.function.Supplier;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class SplashscreenContentDrawer$SplashViewBuilder$$ExternalSyntheticLambda0 implements Supplier {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ SplashscreenContentDrawer$SplashViewBuilder$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                return SplashscreenContentDrawer.SplashViewBuilder.lambda$processAdaptiveIcon$0((Drawable) obj);
            default:
                return SplashscreenContentDrawer.SplashViewBuilder.lambda$processAdaptiveIcon$1((AdaptiveIconDrawable) obj);
        }
    }
}
