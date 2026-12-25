package com.android.systemui.bouncer.ui.composable;

import androidx.compose.runtime.State;
import com.android.systemui.bouncer.ui.viewmodel.BouncerMessageViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import platform.test.motion.compose.values.MotionTestValueScope;
import platform.test.motion.compose.values.MotionTestValues;
import platform.test.motion.compose.values.MotionTestValuesProviderNode;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class BouncerContentKt$$ExternalSyntheticLambda28 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        Object obj2 = this.f$0;
        switch (i) {
            case 0:
                ((BouncerMessageViewModel) obj2).showDefaultMessage$2();
                return new BouncerContentKt$StatusMessage$lambda$58$lambda$57$$inlined$onDispose$1();
            default:
                ((MotionTestValuesProviderNode.AnonymousClass1) ((MotionTestValueScope) obj)).exportAs(Float.valueOf(BouncerContentKt.animatedAlpha(((Number) ((State) obj2).getValue()).floatValue())), MotionTestValues.INSTANCE.getAlpha());
                return Unit.INSTANCE;
        }
    }
}
