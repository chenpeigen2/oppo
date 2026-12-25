package com.android.systemui.keyguard.ui.composable.elements;

import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.android.compose.animation.scene.PropertyTransformationBuilder;
import com.android.compose.animation.scene.SceneKey;
import com.android.compose.animation.scene.SceneTransitionsBuilder;
import com.android.compose.animation.scene.TransitionBuilder;
import com.android.systemui.keyguard.ui.composable.elements.LockscreenUpperRegionElementProvider;
import com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenMovableParentKeys;
import com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenScope;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class LockscreenUpperRegionElementProvider$NarrowLayout$$ExternalSyntheticLambda1 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ LockscreenUpperRegionElementProvider.NarrowLayout f$0;

    public /* synthetic */ LockscreenUpperRegionElementProvider$NarrowLayout$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        int i2 = 1;
        int i3 = 5;
        LockscreenUpperRegionElementProvider.NarrowLayout narrowLayout = this.f$0;
        switch (i) {
            case 0:
                SceneTransitionsBuilder sceneTransitionsBuilder = (SceneTransitionsBuilder) obj;
                LockscreenMovableParentKeys.UpperRegion.NarrowLayout narrowLayout2 = LockscreenMovableParentKeys.UpperRegion.NarrowLayout.INSTANCE;
                SceneKey smallClock = narrowLayout2.getSmallClock();
                SceneKey largeClock = narrowLayout2.getLargeClock();
                LockscreenUpperRegionElementProvider$NarrowLayout$$ExternalSyntheticLambda1 lockscreenUpperRegionElementProvider$NarrowLayout$$ExternalSyntheticLambda1 = new LockscreenUpperRegionElementProvider$NarrowLayout$$ExternalSyntheticLambda1(3);
                lockscreenUpperRegionElementProvider$NarrowLayout$$ExternalSyntheticLambda1.f$0 = narrowLayout;
                VarHandle.storeStoreFence();
                SceneTransitionsBuilder.from$default(sceneTransitionsBuilder, smallClock, largeClock, null, null, null, null, lockscreenUpperRegionElementProvider$NarrowLayout$$ExternalSyntheticLambda1, 124);
                SceneKey largeClock2 = narrowLayout2.getLargeClock();
                SceneKey smallClock2 = narrowLayout2.getSmallClock();
                LockscreenUpperRegionElementProvider$NarrowLayout$$ExternalSyntheticLambda1 lockscreenUpperRegionElementProvider$NarrowLayout$$ExternalSyntheticLambda12 = new LockscreenUpperRegionElementProvider$NarrowLayout$$ExternalSyntheticLambda1(4);
                lockscreenUpperRegionElementProvider$NarrowLayout$$ExternalSyntheticLambda12.f$0 = narrowLayout;
                VarHandle.storeStoreFence();
                SceneTransitionsBuilder.from$default(sceneTransitionsBuilder, largeClock2, smallClock2, null, null, null, null, lockscreenUpperRegionElementProvider$NarrowLayout$$ExternalSyntheticLambda12, 124);
                break;
            case 1:
                narrowLayout.fadeSmallClock((PropertyTransformationBuilder) obj);
                break;
            case 2:
                LockscreenScope.NestedSceneScope nestedSceneScope = (LockscreenScope.NestedSceneScope) obj;
                LockscreenMovableParentKeys.UpperRegion.NarrowLayout narrowLayout3 = LockscreenMovableParentKeys.UpperRegion.NarrowLayout.INSTANCE;
                nestedSceneScope.scene(narrowLayout3.getLargeClock(), ComposableSingletons$LockscreenUpperRegionElementProviderKt.INSTANCE.getLambda$862111813$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core());
                SceneKey smallClock3 = narrowLayout3.getSmallClock();
                LockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda38 lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda38 = new LockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda38(5);
                lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda38.f$0 = narrowLayout;
                VarHandle.storeStoreFence();
                nestedSceneScope.scene(smallClock3, ComposableLambdaKt.composableLambdaInstance(-560087812, true, lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda38));
                break;
            case 3:
                LockscreenUpperRegionElementProvider$NarrowLayout$$ExternalSyntheticLambda1 lockscreenUpperRegionElementProvider$NarrowLayout$$ExternalSyntheticLambda13 = new LockscreenUpperRegionElementProvider$NarrowLayout$$ExternalSyntheticLambda1(7);
                lockscreenUpperRegionElementProvider$NarrowLayout$$ExternalSyntheticLambda13.f$0 = narrowLayout;
                VarHandle.storeStoreFence();
                LockscreenUpperRegionElementProvider$NarrowLayout$$ExternalSyntheticLambda1 lockscreenUpperRegionElementProvider$NarrowLayout$$ExternalSyntheticLambda14 = new LockscreenUpperRegionElementProvider$NarrowLayout$$ExternalSyntheticLambda1(i2);
                lockscreenUpperRegionElementProvider$NarrowLayout$$ExternalSyntheticLambda14.f$0 = narrowLayout;
                VarHandle.storeStoreFence();
                narrowLayout.configureClockSwitchTransition((TransitionBuilder) obj, lockscreenUpperRegionElementProvider$NarrowLayout$$ExternalSyntheticLambda13, lockscreenUpperRegionElementProvider$NarrowLayout$$ExternalSyntheticLambda14);
                break;
            case 4:
                LockscreenUpperRegionElementProvider$NarrowLayout$$ExternalSyntheticLambda1 lockscreenUpperRegionElementProvider$NarrowLayout$$ExternalSyntheticLambda15 = new LockscreenUpperRegionElementProvider$NarrowLayout$$ExternalSyntheticLambda1(i3);
                lockscreenUpperRegionElementProvider$NarrowLayout$$ExternalSyntheticLambda15.f$0 = narrowLayout;
                VarHandle.storeStoreFence();
                LockscreenUpperRegionElementProvider$NarrowLayout$$ExternalSyntheticLambda1 lockscreenUpperRegionElementProvider$NarrowLayout$$ExternalSyntheticLambda16 = new LockscreenUpperRegionElementProvider$NarrowLayout$$ExternalSyntheticLambda1(6);
                lockscreenUpperRegionElementProvider$NarrowLayout$$ExternalSyntheticLambda16.f$0 = narrowLayout;
                VarHandle.storeStoreFence();
                narrowLayout.configureClockSwitchTransition((TransitionBuilder) obj, lockscreenUpperRegionElementProvider$NarrowLayout$$ExternalSyntheticLambda15, lockscreenUpperRegionElementProvider$NarrowLayout$$ExternalSyntheticLambda16);
                break;
            case 5:
                narrowLayout.fadeSmallClock((PropertyTransformationBuilder) obj);
                break;
            case 6:
                narrowLayout.fadeLargeClock((PropertyTransformationBuilder) obj);
                break;
            default:
                narrowLayout.fadeLargeClock((PropertyTransformationBuilder) obj);
                break;
        }
        return Unit.INSTANCE;
    }
}
