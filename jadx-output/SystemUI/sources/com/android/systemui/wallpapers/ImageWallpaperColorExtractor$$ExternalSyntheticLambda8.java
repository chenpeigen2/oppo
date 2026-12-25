package com.android.systemui.wallpapers;

import android.graphics.RectF;
import java.util.Set;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class ImageWallpaperColorExtractor$$ExternalSyntheticLambda8 implements Consumer {
    public /* synthetic */ Set f$0;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        this.f$0.remove((RectF) obj);
    }
}
