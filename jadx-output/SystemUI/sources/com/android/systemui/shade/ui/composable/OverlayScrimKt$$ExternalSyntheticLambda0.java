package com.android.systemui.shade.ui.composable;

import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import com.android.compose.animation.scene.ContentScope;
import com.android.systemui.shade.ui.composable.OverlayShade;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import platform.test.motion.compose.values.MotionTestValueScope;
import platform.test.motion.compose.values.MotionTestValuesProviderNode;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class OverlayScrimKt$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ OverlayScrimKt$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        Object obj2 = this.f$0;
        switch (i) {
            case 0:
                MotionTestValueScope motionTestValueScope = (MotionTestValueScope) obj;
                Float fCurrentAlpha = ((ContentScope) obj2).currentAlpha(OverlayShade.Elements.INSTANCE.getScrim());
                if (fCurrentAlpha != null) {
                    ((MotionTestValuesProviderNode.AnonymousClass1) motionTestValueScope).exportAs(Float.valueOf(fCurrentAlpha.floatValue()), OverlayShadeMotionTestKeys.INSTANCE.getScrimAlpha());
                }
                break;
            default:
                SemanticsPropertiesKt.setContentDescription((SemanticsPropertyReceiver) obj, (String) obj2);
                break;
        }
        return Unit.INSTANCE;
    }
}
