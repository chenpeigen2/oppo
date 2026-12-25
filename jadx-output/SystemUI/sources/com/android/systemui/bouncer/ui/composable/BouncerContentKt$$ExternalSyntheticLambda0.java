package com.android.systemui.bouncer.ui.composable;

import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import com.android.compose.animation.scene.SceneTransitionsBuilder;
import com.android.compose.animation.scene.TransitionBuilder;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class BouncerContentKt$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ BouncerContentKt$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                SceneKeys sceneKeys = SceneKeys.INSTANCE;
                SceneTransitionsBuilder.from$default((SceneTransitionsBuilder) obj, sceneKeys.getContiguousSceneKey(), sceneKeys.getSplitSceneKey(), null, null, null, null, new BouncerContentKt$$ExternalSyntheticLambda0(1), 124);
                break;
            case 1:
                ((TransitionBuilder) obj).setSpec(AnimationSpecKt.tween$default(0, 0, null, 7));
                break;
            default:
                SemanticsPropertiesKt.m4091setRolekuIjeqM((SemanticsPropertyReceiver) obj, Role.Companion.m4074getButtono7Vup1c());
                break;
        }
        return Unit.INSTANCE;
    }
}
