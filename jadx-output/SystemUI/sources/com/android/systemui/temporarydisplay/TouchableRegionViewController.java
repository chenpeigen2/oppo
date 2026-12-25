package com.android.systemui.temporarydisplay;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewTreeObserver;
import com.android.systemui.util.ViewController;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class TouchableRegionViewController extends ViewController {
    private final ViewTreeObserver.OnComputeInternalInsetsListener internalInsetsListener;
    private final Rect tempRect;

    public TouchableRegionViewController(View view, Function2 function2) {
        super(view);
        this.tempRect = new Rect();
        TouchableRegionViewController$internalInsetsListener$1 touchableRegionViewController$internalInsetsListener$1 = new TouchableRegionViewController$internalInsetsListener$1();
        touchableRegionViewController$internalInsetsListener$1.this$0 = this;
        touchableRegionViewController$internalInsetsListener$1.$touchableRegionSetter = function2;
        VarHandle.storeStoreFence();
        this.internalInsetsListener = touchableRegionViewController$internalInsetsListener$1;
    }

    @Override // com.android.systemui.util.ViewController
    public final void onViewAttached() {
        this.mView.getViewTreeObserver().addOnComputeInternalInsetsListener(this.internalInsetsListener);
    }

    @Override // com.android.systemui.util.ViewController
    public final void onViewDetached() {
        this.mView.getViewTreeObserver().removeOnComputeInternalInsetsListener(this.internalInsetsListener);
    }
}
