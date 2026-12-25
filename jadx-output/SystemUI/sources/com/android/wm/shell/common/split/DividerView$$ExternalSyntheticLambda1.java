package com.android.wm.shell.common.split;

import com.android.mechanics.view.ViewMotionValue;
import com.android.mechanics.view.ViewMotionValueListener;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class DividerView$$ExternalSyntheticLambda1 implements ViewMotionValueListener {
    public /* synthetic */ DividerView f$0;
    public /* synthetic */ boolean f$1;

    @Override // com.android.mechanics.view.ViewMotionValueListener
    public final void onMotionValueUpdated(ViewMotionValue viewMotionValue) {
        this.f$0.lambda$initSnapOnMove$1(this.f$1, viewMotionValue);
    }
}
