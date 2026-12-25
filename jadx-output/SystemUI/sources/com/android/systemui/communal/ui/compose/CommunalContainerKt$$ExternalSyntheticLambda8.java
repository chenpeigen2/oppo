package com.android.systemui.communal.ui.compose;

import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.android.compose.animation.scene.Edge;
import com.android.compose.animation.scene.SceneKey;
import com.android.compose.animation.scene.SceneTransitionLayoutScope;
import com.android.compose.animation.scene.Swipe;
import com.android.compose.animation.scene.UserActionResult;
import com.android.systemui.communal.shared.model.CommunalScenes;
import com.android.systemui.communal.shared.model.CommunalTransitionKeys;
import com.android.systemui.communal.ui.compose.section.AmbientStatusBarSection;
import com.android.systemui.communal.ui.viewmodel.CommunalViewModel;
import com.android.systemui.communal.util.CommunalColors;
import java.lang.invoke.VarHandle;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class CommunalContainerKt$$ExternalSyntheticLambda8 implements Function1 {
    public /* synthetic */ State f$0;
    public /* synthetic */ State f$1;
    public /* synthetic */ CommunalViewModel f$2;
    public /* synthetic */ CommunalColors f$3;
    public /* synthetic */ CommunalContent f$4;
    public /* synthetic */ AmbientStatusBarSection f$5;
    public /* synthetic */ State f$6;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        State state = this.f$0;
        State state2 = this.f$1;
        CommunalViewModel communalViewModel = this.f$2;
        CommunalColors communalColors = this.f$3;
        CommunalContent communalContent = this.f$4;
        AmbientStatusBarSection ambientStatusBarSection = this.f$5;
        State state3 = this.f$6;
        SceneTransitionLayoutScope sceneTransitionLayoutScope = (SceneTransitionLayoutScope) obj;
        SceneKey sceneKey = CommunalScenes.Blank;
        SceneTransitionLayoutScope.scene$default(sceneTransitionLayoutScope, sceneKey, ((Boolean) state.getValue()).booleanValue() ? MapsKt__MapsJVMKt.mapOf(TuplesKt.to(Swipe.Companion.m4919StartloWS4t8(1, null, Edge.End), UserActionResult.Companion.invoke$default(UserActionResult.Companion, CommunalScenes.Communal, CommunalTransitionKeys.INSTANCE.getSwipe(), 4))) : MapsKt__MapsKt.emptyMap(), ComposableSingletons$CommunalContainerKt.INSTANCE.m5607x1db8196c(), 12);
        SceneKey sceneKey2 = CommunalScenes.Communal;
        Swipe.Companion companion = Swipe.Companion;
        Swipe end = companion.getEnd();
        UserActionResult.Companion companion2 = UserActionResult.Companion;
        Map mapMapOf = MapsKt__MapsKt.mapOf(TuplesKt.to(end, UserActionResult.Companion.invoke$default(companion2, sceneKey, ((Boolean) state2.getValue()).booleanValue() ? CommunalTransitionKeys.INSTANCE.getSwipeInLandscape() : CommunalTransitionKeys.INSTANCE.getSwipe(), 4)), TuplesKt.to(companion.getUp(), UserActionResult.Companion.invoke$default(companion2, sceneKey, CommunalTransitionKeys.INSTANCE.getSwipeUp(), 4)));
        CommunalContainerKt$$ExternalSyntheticLambda12 communalContainerKt$$ExternalSyntheticLambda12 = new CommunalContainerKt$$ExternalSyntheticLambda12();
        communalContainerKt$$ExternalSyntheticLambda12.f$0 = communalViewModel;
        communalContainerKt$$ExternalSyntheticLambda12.f$1 = communalColors;
        communalContainerKt$$ExternalSyntheticLambda12.f$2 = communalContent;
        communalContainerKt$$ExternalSyntheticLambda12.f$3 = ambientStatusBarSection;
        communalContainerKt$$ExternalSyntheticLambda12.f$4 = state3;
        VarHandle.storeStoreFence();
        SceneTransitionLayoutScope.scene$default(sceneTransitionLayoutScope, sceneKey2, mapMapOf, ComposableLambdaKt.composableLambdaInstance(-755561403, true, communalContainerKt$$ExternalSyntheticLambda12), 12);
        return Unit.INSTANCE;
    }
}
