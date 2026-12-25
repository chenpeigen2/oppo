package com.android.systemui.util.view;

import android.view.ViewTreeObserver;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class ViewTreeObserverExtKt$listenToComputeInternalInsets$2$listener$1 implements ViewTreeObserver.OnComputeInternalInsetsListener {
    public /* synthetic */ Function1 $fillBounds;

    public final void onComputeInternalInsets(ViewTreeObserver.InternalInsetsInfo internalInsetsInfo) {
        Function1 function1 = this.$fillBounds;
        internalInsetsInfo.getClass();
        function1.invoke(internalInsetsInfo);
    }
}
