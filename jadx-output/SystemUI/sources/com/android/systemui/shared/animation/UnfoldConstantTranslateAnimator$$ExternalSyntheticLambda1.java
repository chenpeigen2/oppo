package com.android.systemui.shared.animation;

import android.view.View;
import android.view.ViewGroup;
import com.android.systemui.shared.animation.UnfoldConstantTranslateAnimator;
import java.lang.ref.WeakReference;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class UnfoldConstantTranslateAnimator$$ExternalSyntheticLambda1 implements Function1 {
    public /* synthetic */ ViewGroup f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        UnfoldConstantTranslateAnimator.ViewIdToTranslate viewIdToTranslate = (UnfoldConstantTranslateAnimator.ViewIdToTranslate) obj;
        View viewFindViewById = this.f$0.findViewById(viewIdToTranslate.getViewId());
        if (viewFindViewById != null) {
            return new UnfoldConstantTranslateAnimator.ViewToTranslate(new WeakReference(viewFindViewById), viewIdToTranslate.getDirection(), viewIdToTranslate.getTranslateFunc());
        }
        return null;
    }
}
