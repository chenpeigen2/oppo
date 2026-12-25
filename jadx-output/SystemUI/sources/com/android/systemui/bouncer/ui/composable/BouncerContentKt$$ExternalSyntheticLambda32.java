package com.android.systemui.bouncer.ui.composable;

import androidx.compose.animation.core.Animatable;
import androidx.compose.runtime.State;
import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.graphics.ReusableGraphicsLayerScope;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import platform.test.motion.compose.values.MotionTestValueScope;
import platform.test.motion.compose.values.MotionTestValuesProviderNode;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class BouncerContentKt$$ExternalSyntheticLambda32 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Animatable f$0;
    public /* synthetic */ State f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                Animatable animatable = this.f$0;
                ReusableGraphicsLayerScope reusableGraphicsLayerScope = (ReusableGraphicsLayerScope) ((GraphicsLayerScope) obj);
                reusableGraphicsLayerScope.setTranslationY(((Number) this.f$1.getValue()).floatValue());
                reusableGraphicsLayerScope.setAlpha(((Number) animatable.getValue()).floatValue());
                break;
            default:
                Animatable animatable2 = this.f$0;
                State state = this.f$1;
                Object value = animatable2.getValue();
                BouncerMotionTestKeys bouncerMotionTestKeys = BouncerMotionTestKeys.INSTANCE;
                MotionTestValuesProviderNode.AnonymousClass1 anonymousClass1 = (MotionTestValuesProviderNode.AnonymousClass1) ((MotionTestValueScope) obj);
                anonymousClass1.exportAs(value, bouncerMotionTestKeys.getBouncerActionButtonAlpha());
                anonymousClass1.exportAs(Float.valueOf(((Number) state.getValue()).floatValue()), bouncerMotionTestKeys.getBouncerActionButtonTranslationY());
                break;
        }
        return Unit.INSTANCE;
    }
}
