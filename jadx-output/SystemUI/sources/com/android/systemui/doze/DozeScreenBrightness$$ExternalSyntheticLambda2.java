package com.android.systemui.doze;

import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class DozeScreenBrightness$$ExternalSyntheticLambda2 implements Consumer {
    public /* synthetic */ DozeScreenBrightness f$0;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        DozeScreenBrightness dozeScreenBrightness = this.f$0;
        int i = DozeScreenBrightness.$r8$clinit;
        dozeScreenBrightness.mWallpaperSupportsAmbientMode = ((Boolean) obj).booleanValue();
    }
}
