package com.android.app.displaylib;

import android.view.Display;
import kotlin.jvm.functions.Function0;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class DisplayRepositoryImpl$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ DisplayRepositoryImpl f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        DisplayRepositoryImpl displayRepositoryImpl = this.f$0;
        String str = DisplayRepositoryImpl.TAG;
        Display displayFromDisplayManager = displayRepositoryImpl.getDisplayFromDisplayManager(0);
        if (displayFromDisplayManager != null) {
            return displayFromDisplayManager;
        }
        Path$$ExternalSyntheticBUOutline0.m$1("Unable to get default display.");
        return null;
    }
}
