package com.android.wm.shell.startingsurface;

import android.content.Context;
import android.graphics.drawable.Drawable;
import java.util.function.IntSupplier;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class SplashscreenContentDrawer$$ExternalSyntheticLambda6 implements IntSupplier {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ SplashscreenContentDrawer f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ SplashscreenContentDrawer$$ExternalSyntheticLambda6(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.IntSupplier
    public final int getAsInt() {
        switch (this.$r8$classId) {
            case 0:
                return this.f$0.lambda$makeSplashScreenContentView$3((Drawable) this.f$1);
            default:
                return this.f$0.lambda$makeSplashScreenContentView$4((Context) this.f$1);
        }
    }
}
