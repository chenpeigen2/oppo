package com.android.systemui.bouncer.ui.composable;

import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.android.compose.animation.scene.SceneKey;
import com.android.compose.animation.scene.SceneTransitionLayoutScope;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class BouncerContentKt$$ExternalSyntheticLambda24 implements Function1 {
    public /* synthetic */ Function3 f$0;
    public /* synthetic */ Function3 f$1;
    public /* synthetic */ boolean f$2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Function3 function3 = this.f$0;
        Function3 function32 = this.f$1;
        boolean z = this.f$2;
        SceneTransitionLayoutScope sceneTransitionLayoutScope = (SceneTransitionLayoutScope) obj;
        SceneKeys sceneKeys = SceneKeys.INSTANCE;
        SceneKey contiguousSceneKey = sceneKeys.getContiguousSceneKey();
        BouncerContentKt$$ExternalSyntheticLambda14 bouncerContentKt$$ExternalSyntheticLambda14 = new BouncerContentKt$$ExternalSyntheticLambda14(1);
        bouncerContentKt$$ExternalSyntheticLambda14.f$0 = function3;
        bouncerContentKt$$ExternalSyntheticLambda14.f$2 = function32;
        bouncerContentKt$$ExternalSyntheticLambda14.f$1 = z;
        VarHandle.storeStoreFence();
        SceneTransitionLayoutScope.scene$default(sceneTransitionLayoutScope, contiguousSceneKey, null, ComposableLambdaKt.composableLambdaInstance(-115030483, true, bouncerContentKt$$ExternalSyntheticLambda14), 14);
        SceneKey splitSceneKey = sceneKeys.getSplitSceneKey();
        BouncerContentKt$$ExternalSyntheticLambda7 bouncerContentKt$$ExternalSyntheticLambda7 = new BouncerContentKt$$ExternalSyntheticLambda7(2);
        bouncerContentKt$$ExternalSyntheticLambda7.f$0 = function3;
        bouncerContentKt$$ExternalSyntheticLambda7.f$1 = function32;
        VarHandle.storeStoreFence();
        SceneTransitionLayoutScope.scene$default(sceneTransitionLayoutScope, splitSceneKey, null, ComposableLambdaKt.composableLambdaInstance(1610378326, true, bouncerContentKt$$ExternalSyntheticLambda7), 14);
        return Unit.INSTANCE;
    }
}
