package com.android.systemui.keyguard.ui.composable.elements;

import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.graphics.ReusableGraphicsLayerScope;
import com.android.compose.animation.scene.PropertyTransformationBuilder;
import com.android.compose.animation.scene.SceneKey;
import com.android.compose.animation.scene.SceneTransitionsBuilder;
import com.android.compose.animation.scene.TransitionBuilder;
import com.android.systemui.keyguard.ui.composable.elements.LockscreenUpperRegionElementProvider;
import com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenMovableParentKeys;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class LockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda2 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ LockscreenUpperRegionElementProvider.WideLayout f$0;

    public /* synthetic */ LockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        LockscreenUpperRegionElementProvider.WideLayout wideLayout = this.f$0;
        switch (i) {
            case 0:
                SceneTransitionsBuilder sceneTransitionsBuilder = (SceneTransitionsBuilder) obj;
                LockscreenMovableParentKeys.UpperRegion.WideLayout wideLayout2 = LockscreenMovableParentKeys.UpperRegion.WideLayout.INSTANCE;
                SceneKey centeredClock = wideLayout2.getCenteredClock();
                LockscreenMovableParentKeys.UpperRegion.WideLayout.TwoColumn twoColumn = LockscreenMovableParentKeys.UpperRegion.WideLayout.TwoColumn.INSTANCE;
                SceneKey largeClock = twoColumn.getLargeClock();
                LockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda2 lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda2 = new LockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda2(12);
                lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda2.f$0 = wideLayout;
                VarHandle.storeStoreFence();
                SceneTransitionsBuilder.from$default(sceneTransitionsBuilder, centeredClock, largeClock, null, null, null, null, lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda2, 124);
                SceneKey largeClock2 = twoColumn.getLargeClock();
                SceneKey centeredClock2 = wideLayout2.getCenteredClock();
                LockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda2 lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda22 = new LockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda2(13);
                lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda22.f$0 = wideLayout;
                VarHandle.storeStoreFence();
                SceneTransitionsBuilder.from$default(sceneTransitionsBuilder, largeClock2, centeredClock2, null, null, null, null, lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda22, 124);
                SceneKey centeredClock3 = wideLayout2.getCenteredClock();
                SceneKey smallClock = twoColumn.getSmallClock();
                LockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda2 lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda23 = new LockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda2(14);
                lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda23.f$0 = wideLayout;
                VarHandle.storeStoreFence();
                SceneTransitionsBuilder.from$default(sceneTransitionsBuilder, centeredClock3, smallClock, null, null, null, null, lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda23, 124);
                SceneKey smallClock2 = twoColumn.getSmallClock();
                SceneKey centeredClock4 = wideLayout2.getCenteredClock();
                LockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda2 lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda24 = new LockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda2(1);
                lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda24.f$0 = wideLayout;
                VarHandle.storeStoreFence();
                SceneTransitionsBuilder.from$default(sceneTransitionsBuilder, smallClock2, centeredClock4, null, null, null, null, lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda24, 124);
                SceneKey largeClock3 = twoColumn.getLargeClock();
                SceneKey smallClock3 = twoColumn.getSmallClock();
                LockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda2 lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda25 = new LockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda2(2);
                lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda25.f$0 = wideLayout;
                VarHandle.storeStoreFence();
                SceneTransitionsBuilder.from$default(sceneTransitionsBuilder, largeClock3, smallClock3, null, null, null, null, lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda25, 124);
                SceneKey smallClock4 = twoColumn.getSmallClock();
                SceneKey largeClock4 = twoColumn.getLargeClock();
                LockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda2 lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda26 = new LockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda2(3);
                lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda26.f$0 = wideLayout;
                VarHandle.storeStoreFence();
                SceneTransitionsBuilder.from$default(sceneTransitionsBuilder, smallClock4, largeClock4, null, null, null, null, lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda26, 124);
                break;
            case 1:
                LockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda2 lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda27 = new LockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda2(6);
                lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda27.f$0 = wideLayout;
                VarHandle.storeStoreFence();
                LockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda2 lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda28 = new LockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda2(7);
                lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda28.f$0 = wideLayout;
                VarHandle.storeStoreFence();
                wideLayout.configureClockSwitchTransition((TransitionBuilder) obj, lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda27, lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda28);
                break;
            case 2:
                LockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda2 lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda29 = new LockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda2(8);
                lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda29.f$0 = wideLayout;
                VarHandle.storeStoreFence();
                LockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda2 lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda210 = new LockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda2(9);
                lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda210.f$0 = wideLayout;
                VarHandle.storeStoreFence();
                wideLayout.configureClockSwitchTransition((TransitionBuilder) obj, lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda29, lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda210);
                break;
            case 3:
                LockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda2 lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda211 = new LockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda2(4);
                lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda211.f$0 = wideLayout;
                VarHandle.storeStoreFence();
                LockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda2 lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda212 = new LockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda2(5);
                lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda212.f$0 = wideLayout;
                VarHandle.storeStoreFence();
                wideLayout.configureClockSwitchTransition((TransitionBuilder) obj, lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda211, lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda212);
                break;
            case 4:
                wideLayout.fadeLargeClock((PropertyTransformationBuilder) obj);
                break;
            case 5:
                wideLayout.fadeSmallClock((PropertyTransformationBuilder) obj);
                break;
            case 6:
                wideLayout.fadeLargeClock((PropertyTransformationBuilder) obj);
                break;
            case 7:
                wideLayout.fadeSmallClock((PropertyTransformationBuilder) obj);
                break;
            case 8:
                wideLayout.fadeSmallClock((PropertyTransformationBuilder) obj);
                break;
            case 9:
                wideLayout.fadeLargeClock((PropertyTransformationBuilder) obj);
                break;
            case 10:
                wideLayout.fadeSmallClock((PropertyTransformationBuilder) obj);
                break;
            case 11:
                wideLayout.fadeLargeClock((PropertyTransformationBuilder) obj);
                break;
            case 12:
                wideLayout.configureClockCenteringTransition((TransitionBuilder) obj);
                break;
            case 13:
                wideLayout.configureClockCenteringTransition((TransitionBuilder) obj);
                break;
            case 14:
                LockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda2 lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda213 = new LockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda2(10);
                lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda213.f$0 = wideLayout;
                VarHandle.storeStoreFence();
                LockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda2 lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda214 = new LockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda2(11);
                lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda214.f$0 = wideLayout;
                VarHandle.storeStoreFence();
                wideLayout.configureClockSwitchTransition((TransitionBuilder) obj, lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda213, lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda214);
                break;
            case 15:
                ((ReusableGraphicsLayerScope) ((GraphicsLayerScope) obj)).setTranslationX(wideLayout.getViewModel().getUnfoldTranslations().getStart());
                break;
            default:
                ((ReusableGraphicsLayerScope) ((GraphicsLayerScope) obj)).setTranslationX(wideLayout.getViewModel().getUnfoldTranslations().getEnd());
                break;
        }
        return Unit.INSTANCE;
    }
}
