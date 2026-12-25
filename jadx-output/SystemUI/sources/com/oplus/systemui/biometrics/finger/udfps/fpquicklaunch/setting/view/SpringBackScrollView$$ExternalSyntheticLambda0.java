package com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.view;

import android.graphics.Rect;
import android.view.View;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class SpringBackScrollView$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ SpringBackScrollView f$0;

    public /* synthetic */ SpringBackScrollView$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        SpringBackScrollView springBackScrollView = this.f$0;
        switch (i) {
            case 0:
                int i2 = SpringBackScrollView.$r8$clinit;
                springBackScrollView.updateInnerMinHeight();
                View view = springBackScrollView.mInner;
                SpringBackScrollView$$ExternalSyntheticLambda0 springBackScrollView$$ExternalSyntheticLambda0 = new SpringBackScrollView$$ExternalSyntheticLambda0(1);
                springBackScrollView$$ExternalSyntheticLambda0.f$0 = springBackScrollView;
                VarHandle.storeStoreFence();
                view.post(springBackScrollView$$ExternalSyntheticLambda0);
                break;
            default:
                int i3 = SpringBackScrollView.$r8$clinit;
                Rect rect = new Rect();
                springBackScrollView.mInner.getGlobalVisibleRect(rect);
                springBackScrollView.mChildOriginVisibleHeight = Math.max(rect.height(), springBackScrollView.mChildOriginVisibleHeight);
                break;
        }
    }
}
