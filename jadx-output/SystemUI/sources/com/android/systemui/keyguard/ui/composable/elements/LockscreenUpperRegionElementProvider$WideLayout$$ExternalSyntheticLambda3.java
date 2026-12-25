package com.android.systemui.keyguard.ui.composable.elements;

import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.android.compose.animation.scene.SceneKey;
import com.android.systemui.keyguard.ui.composable.elements.LockscreenUpperRegionElementProvider;
import com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenMovableParentKeys;
import com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenScope;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class LockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda3 implements Function1 {
    public /* synthetic */ LockscreenUpperRegionElementProvider.WideLayout f$0;
    public /* synthetic */ LockscreenUpperRegionElementProvider f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LockscreenUpperRegionElementProvider.WideLayout wideLayout = this.f$0;
        LockscreenUpperRegionElementProvider lockscreenUpperRegionElementProvider = this.f$1;
        LockscreenScope.NestedSceneScope nestedSceneScope = (LockscreenScope.NestedSceneScope) obj;
        SceneKey centeredClock = LockscreenMovableParentKeys.UpperRegion.WideLayout.INSTANCE.getCenteredClock();
        LockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda4 lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda4 = new LockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda4(0);
        lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda4.f$0 = wideLayout;
        lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda4.f$1 = lockscreenUpperRegionElementProvider;
        VarHandle.storeStoreFence();
        nestedSceneScope.scene(centeredClock, ComposableLambdaKt.composableLambdaInstance(1065819341, true, lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda4));
        LockscreenMovableParentKeys.UpperRegion.WideLayout.TwoColumn twoColumn = LockscreenMovableParentKeys.UpperRegion.WideLayout.TwoColumn.INSTANCE;
        SceneKey largeClock = twoColumn.getLargeClock();
        LockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda4 lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda42 = new LockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda4(1);
        lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda42.f$0 = wideLayout;
        lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda42.f$1 = lockscreenUpperRegionElementProvider;
        VarHandle.storeStoreFence();
        nestedSceneScope.scene(largeClock, ComposableLambdaKt.composableLambdaInstance(-1282026684, true, lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda42));
        SceneKey smallClock = twoColumn.getSmallClock();
        LockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda4 lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda43 = new LockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda4(2);
        lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda43.f$0 = wideLayout;
        lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda43.f$1 = lockscreenUpperRegionElementProvider;
        VarHandle.storeStoreFence();
        nestedSceneScope.scene(smallClock, ComposableLambdaKt.composableLambdaInstance(-1793038843, true, lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda43));
        return Unit.INSTANCE;
    }
}
