package com.oplus.systemui.qs;

import android.view.View;
import com.airbnb.lottie.compose.LottieAnimationKt$$ExternalSyntheticLambda3;
import com.oplus.systemui.qs.base.background.BaseBackgroundProxy;
import com.oplus.systemui.qs.base.res.StdQSResPool;
import com.oplus.systemui.qs.base.res.model.QSDrawableBuilder;
import com.oplusos.systemui.common.outline.RoundRectOutlineProvider;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusQSFooterBackgroundProxy extends BaseBackgroundProxy {
    private final View bgView;
    private final RoundRectOutlineProvider outlineProvider;
    private final Float weight;

    public OplusQSFooterBackgroundProxy(View view, Float f, float f2) {
        LottieAnimationKt$$ExternalSyntheticLambda3 lottieAnimationKt$$ExternalSyntheticLambda3 = new LottieAnimationKt$$ExternalSyntheticLambda3();
        lottieAnimationKt$$ExternalSyntheticLambda3.f$0 = f2;
        VarHandle.storeStoreFence();
        super(view, f, lottieAnimationKt$$ExternalSyntheticLambda3);
        this.bgView = view;
        this.weight = f;
        this.outlineProvider = new RoundRectOutlineProvider(f2, (Float) null);
    }

    @Override // com.oplus.systemui.qs.base.background.BaseBackgroundProxy
    public RoundRectOutlineProvider getOutlineProvider() {
        return this.outlineProvider;
    }

    @Override // com.oplus.systemui.qs.base.background.BaseBackgroundProxy
    public final void refreshViewBackground() {
        this.bgView.setBackground(getBgDrawable());
        getBgDrawable().setDrawable(QSDrawableBuilder.build$default((QSDrawableBuilder) StdQSResPool.quickEntranceDrawable.getValue(), this.bgView, true, 4));
        if (getBgDrawable().getPathProvider() != getOutlineProvider()) {
            getBgDrawable().setPathProvider(getOutlineProvider());
        } else {
            getBgDrawable().invalidatePath();
        }
    }
}
