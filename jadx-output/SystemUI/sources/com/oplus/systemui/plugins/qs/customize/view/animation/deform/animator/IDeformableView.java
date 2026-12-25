package com.oplus.systemui.plugins.qs.customize.view.animation.deform.animator;

import android.view.ViewGroup;
import com.oplus.systemui.plugins.qs.customize.view.animation.deform.IDeformationAnimationController;
import com.oplusos.systemui.common.model.SpanSize;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface IDeformableView {
    void executeSizeTransformAnimation(SpanSize spanSize, Function1 function1);

    IDeformationAnimationController getController();

    ViewGroup getHostView();

    SpanSize getSpanSize();

    void sizeAnimContinue(IDeformationAnimationController iDeformationAnimationController, ViewGroup viewGroup, Function1 function1);
}
