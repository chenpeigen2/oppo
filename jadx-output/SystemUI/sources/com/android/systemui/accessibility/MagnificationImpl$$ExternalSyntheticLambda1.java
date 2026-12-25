package com.android.systemui.accessibility;

import com.android.systemui.accessibility.MagnificationImpl;
import com.android.systemui.accessibility.MagnificationModeSwitch;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class MagnificationImpl$$ExternalSyntheticLambda1 implements MagnificationModeSwitch.ClickListener {
    public /* synthetic */ MagnificationImpl f$0;

    @Override // com.android.systemui.accessibility.MagnificationModeSwitch.ClickListener
    public final void onClick(int i) {
        MagnificationImpl magnificationImpl = this.f$0;
        MagnificationImpl.AnonymousClass1 anonymousClass1 = magnificationImpl.mHandler;
        MagnificationImpl$$ExternalSyntheticLambda2 magnificationImpl$$ExternalSyntheticLambda2 = new MagnificationImpl$$ExternalSyntheticLambda2(0);
        magnificationImpl$$ExternalSyntheticLambda2.f$0 = magnificationImpl;
        magnificationImpl$$ExternalSyntheticLambda2.f$1 = i;
        VarHandle.storeStoreFence();
        anonymousClass1.post(magnificationImpl$$ExternalSyntheticLambda2);
    }
}
