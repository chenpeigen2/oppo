package com.android.systemui.screenshot.appclips;

import android.content.pm.PackageManager;
import android.view.View;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class AppClipsActivity$$ExternalSyntheticLambda5 implements View.OnLayoutChangeListener {
    public /* synthetic */ AppClipsActivity f$0;

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        AppClipsActivity appClipsActivity = this.f$0;
        PackageManager.ApplicationInfoFlags applicationInfoFlags = AppClipsActivity.APPLICATION_INFO_FLAGS;
        appClipsActivity.updateImageDimensions();
    }
}
