package com.android.wm.shell.startingsurface;

import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import java.util.function.UnaryOperator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class SplashscreenContentDrawer$$ExternalSyntheticLambda1 implements UnaryOperator {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ TypedArray f$0;

    public /* synthetic */ SplashscreenContentDrawer$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        int i = this.$r8$classId;
        TypedArray typedArray = this.f$0;
        switch (i) {
            case 0:
                return SplashscreenContentDrawer.lambda$getWindowAttrs$5(typedArray, (Integer) obj);
            case 1:
                return SplashscreenContentDrawer.lambda$getWindowAttrs$6(typedArray, (Drawable) obj);
            case 2:
                return SplashscreenContentDrawer.lambda$getWindowAttrs$7(typedArray, (Drawable) obj);
            case 3:
                return SplashscreenContentDrawer.lambda$getWindowAttrs$8(typedArray, (Integer) obj);
            default:
                return SplashscreenContentDrawer.lambda$peekLegacySplashscreenContent$2(typedArray, (Integer) obj);
        }
    }
}
