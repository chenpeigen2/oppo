package com.android.systemui.volume.panel.component.volume.ui.composable;

import androidx.compose.runtime.State;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import platform.test.motion.compose.values.MotionTestValueScope;
import platform.test.motion.compose.values.MotionTestValuesProviderNode;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class ColumnVolumeSlidersKt$$ExternalSyntheticLambda7 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        Object obj2 = this.f$0;
        switch (i) {
            case 0:
                Boolean bool = (Boolean) ((State) obj2).getValue();
                bool.booleanValue();
                ((MotionTestValuesProviderNode.AnonymousClass1) ((MotionTestValueScope) obj)).exportAs(bool, ColumnVolumeSlidersMotionTestKeys.INSTANCE.isSlidersTransitionIdle());
                break;
            default:
                SemanticsPropertyReceiver semanticsPropertyReceiver = (SemanticsPropertyReceiver) obj;
                SemanticsPropertiesKt.m4091setRolekuIjeqM(semanticsPropertyReceiver, Role.Companion.m4080getSwitcho7Vup1c());
                SemanticsPropertiesKt.setStateDescription(semanticsPropertyReceiver, (String) obj2);
                break;
        }
        return Unit.INSTANCE;
    }
}
