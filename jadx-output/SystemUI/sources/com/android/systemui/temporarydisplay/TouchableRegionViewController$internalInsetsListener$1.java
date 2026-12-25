package com.android.systemui.temporarydisplay;

import android.view.ViewTreeObserver;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class TouchableRegionViewController$internalInsetsListener$1 implements ViewTreeObserver.OnComputeInternalInsetsListener {
    public /* synthetic */ Function2 $touchableRegionSetter;
    public /* synthetic */ TouchableRegionViewController this$0;

    public final void onComputeInternalInsets(ViewTreeObserver.InternalInsetsInfo internalInsetsInfo) {
        internalInsetsInfo.setTouchableInsets(3);
        this.this$0.tempRect.setEmpty();
        Function2 function2 = this.$touchableRegionSetter;
        TouchableRegionViewController touchableRegionViewController = this.this$0;
        function2.invoke(touchableRegionViewController.mView, touchableRegionViewController.tempRect);
        internalInsetsInfo.touchableRegion.set(this.this$0.tempRect);
    }
}
