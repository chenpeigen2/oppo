package com.google.android.setupdesign;

import com.google.android.setupcompat.util.Logger;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class GlifLayout$$ExternalSyntheticLambda2 implements Runnable {
    public /* synthetic */ GlifLayout f$0;

    @Override // java.lang.Runnable
    public final void run() {
        GlifLayout glifLayout = this.f$0;
        Logger logger = GlifLayout.LOG;
        glifLayout.updateBackgroundColor(!((Boolean) glifLayout.canWholeViewsScrollDown().orElse(Boolean.FALSE)).booleanValue());
    }
}
