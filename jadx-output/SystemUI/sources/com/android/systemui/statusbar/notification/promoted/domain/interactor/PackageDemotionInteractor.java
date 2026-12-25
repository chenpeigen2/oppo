package com.android.systemui.statusbar.notification.promoted.domain.interactor;

import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class PackageDemotionInteractor {
    private Function2 demotionSignalHandler;

    public final void onPackageDemoted(String str, int i) {
        Function2 function2 = this.demotionSignalHandler;
        if (function2 != null) {
            function2.invoke(str, Integer.valueOf(i));
        }
    }

    public final void setOnPackageDemotionHandler(Function2 function2) {
        this.demotionSignalHandler = function2;
    }
}
