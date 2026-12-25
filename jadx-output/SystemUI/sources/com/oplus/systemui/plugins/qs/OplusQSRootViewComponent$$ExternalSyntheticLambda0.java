package com.oplus.systemui.plugins.qs;

import android.util.DisplayMetrics;
import com.android.systemui.R;
import com.oplus.systemui.plugins.qs.OplusQSRootViewComponent;
import com.oplus.systemui.plugins.qs.util.FlingAnimationUtils;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class OplusQSRootViewComponent$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ OplusQSRootViewComponent f$0;

    public /* synthetic */ OplusQSRootViewComponent$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        OplusQSRootViewComponent oplusQSRootViewComponent = this.f$0;
        switch (i) {
            case 0:
                OplusQSRootViewComponent.Companion companion = OplusQSRootViewComponent.Companion;
                return Integer.valueOf(oplusQSRootViewComponent.getContext().getResources().getDimensionPixelSize(R.dimen.qs_privacy_bottom_margin));
            case 1:
                OplusQSRootViewComponent.Companion companion2 = OplusQSRootViewComponent.Companion;
                DisplayMetrics displayMetrics = new DisplayMetrics();
                oplusQSRootViewComponent.getContext().getDisplay().getMetrics(displayMetrics);
                DisplayMetrics displayMetrics2 = new FlingAnimationUtils.Builder(displayMetrics).setMaxLengthSeconds(0.5f).setSpeedUpFactor(0.1f).mDisplayMetrics;
                FlingAnimationUtils flingAnimationUtils = new FlingAnimationUtils();
                float f = displayMetrics2.density;
                flingAnimationUtils.mMinVelocityPxPerSecond = 250.0f * f;
                flingAnimationUtils.mHighVelocityPxPerSecond = f * 3000.0f;
                VarHandle.storeStoreFence();
                return flingAnimationUtils;
            case 2:
                return Float.valueOf(oplusQSRootViewComponent.panelNegY);
            default:
                return OplusQSRootViewComponent.$r8$lambda$CZFCS0XhN003hG2l4EpGkKXImho(oplusQSRootViewComponent);
        }
    }
}
