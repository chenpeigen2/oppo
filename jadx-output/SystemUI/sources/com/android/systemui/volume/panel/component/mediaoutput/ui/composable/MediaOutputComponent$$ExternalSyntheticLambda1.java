package com.android.systemui.volume.panel.component.mediaoutput.ui.composable;

import androidx.compose.runtime.State;
import com.android.systemui.animation.Expandable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import platform.test.motion.compose.values.MotionTestValueScope;
import platform.test.motion.compose.values.MotionTestValuesProviderNode;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class MediaOutputComponent$$ExternalSyntheticLambda1 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ MediaOutputComponent$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        Object obj2 = this.f$0;
        switch (i) {
            case 0:
                return MediaOutputComponent.$r8$lambda$ZsoDiju1RCtE3PF3pCkym_Sy5CQ((MediaOutputComponent) obj2, (Expandable) obj);
            default:
                Boolean bool = (Boolean) ((State) obj2).getValue();
                bool.booleanValue();
                ((MotionTestValuesProviderNode.AnonymousClass1) ((MotionTestValueScope) obj)).exportAs(bool, MediaOutputComponentMotionTestKeys.INSTANCE.isIconTransitionIdle());
                return Unit.INSTANCE;
        }
    }
}
