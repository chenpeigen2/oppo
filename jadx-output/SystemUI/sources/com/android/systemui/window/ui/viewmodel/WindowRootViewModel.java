package com.android.systemui.window.ui.viewmodel;

import android.os.Build;
import android.util.Log;
import com.android.systemui.communal.domain.interactor.CommunalSceneInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardTransitionInteractor;
import com.android.systemui.keyguard.ui.transitions.GlanceableHubTransition;
import com.android.systemui.keyguard.ui.transitions.PrimaryBouncerTransition;
import com.android.systemui.shade.domain.interactor.ShadeInteractor;
import com.android.systemui.wallpapers.domain.interactor.WallpaperInteractor;
import com.android.systemui.window.domain.interactor.WindowRootViewBlurInteractor;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.SpreadBuilder;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WindowRootViewModel {

    @Deprecated
    public static final String TAG = "WindowRootViewModel";
    private final Flow _blurRadius;
    private final Flow _blurScale;
    private final WindowRootViewBlurInteractor blurInteractor;
    private final Flow blurRadius;
    private final Flow blurScale;
    private final List<Flow> bouncerBlurRadiusFlows = CollectionsKt__CollectionsKt.emptyList();
    private final List<Flow> glanceableHubBlurRadiusFlows;
    private final Flow glanceableHubBlurScale;
    private final List<Flow> glanceableHubBlurScaleFlows;
    private final Flow isPersistentEarlyWakeupRequired;
    private final Flow isSurfaceOpaque;
    private final KeyguardInteractor keyguardInteractor;
    private final KeyguardTransitionInteractor keyguardTransitionInteractor;
    private final Flow reEmitBlurRadius;
    private final ShadeInteractor shadeInteractor;
    private final WallpaperInteractor wallpaperInteractor;
    private static final Companion Companion = new Companion();
    public static final boolean isLoggable = Build.IS_ENG;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final <T> Flow logIfPossible(Flow flow, String str) {
            return FlowKt.onEach(flow, new WindowRootViewModel$Companion$logIfPossible$1(str, null));
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory {
        WindowRootViewModel create();
    }

    public WindowRootViewModel(Set<PrimaryBouncerTransition> set, Set<GlanceableHubTransition> set2, CommunalSceneInteractor communalSceneInteractor, WindowRootViewBlurInteractor windowRootViewBlurInteractor, KeyguardInteractor keyguardInteractor, KeyguardTransitionInteractor keyguardTransitionInteractor, WallpaperInteractor wallpaperInteractor, ShadeInteractor shadeInteractor) {
        this.blurInteractor = windowRootViewBlurInteractor;
        this.keyguardInteractor = keyguardInteractor;
        this.keyguardTransitionInteractor = keyguardTransitionInteractor;
        this.wallpaperInteractor = wallpaperInteractor;
        this.shadeInteractor = shadeInteractor;
        Set<GlanceableHubTransition> set3 = set2;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(set3, 10));
        for (GlanceableHubTransition glanceableHubTransition : set3) {
            arrayList.add(Companion.logIfPossible(glanceableHubTransition.getWindowBlurRadius(), glanceableHubTransition.getClass().getName()));
        }
        this.glanceableHubBlurRadiusFlows = arrayList;
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(set3, 10));
        for (GlanceableHubTransition glanceableHubTransition2 : set3) {
            Companion companion = Companion;
            Flow zoomOut = glanceableHubTransition2.getZoomOut();
            WindowRootViewModel$glanceableHubBlurScaleFlows$lambda$3$$inlined$map$1 windowRootViewModel$glanceableHubBlurScaleFlows$lambda$3$$inlined$map$1 = new WindowRootViewModel$glanceableHubBlurScaleFlows$lambda$3$$inlined$map$1();
            windowRootViewModel$glanceableHubBlurScaleFlows$lambda$3$$inlined$map$1.$this_unsafeTransform$inlined = zoomOut;
            VarHandle.storeStoreFence();
            arrayList2.add(companion.logIfPossible(windowRootViewModel$glanceableHubBlurScaleFlows$lambda$3$$inlined$map$1, glanceableHubTransition2.getClass().getName()));
        }
        this.glanceableHubBlurScaleFlows = arrayList2;
        Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(FlowKt.combine(communalSceneInteractor.isCommunalVisible(), FlowKt.merge(arrayList2), new WindowRootViewModel$glanceableHubBlurScale$1(3, null)));
        this.glanceableHubBlurScale = flowDistinctUntilChanged;
        SpreadBuilder spreadBuilder = new SpreadBuilder(3);
        spreadBuilder.addSpread(this.bouncerBlurRadiusFlows.toArray(new Flow[0]));
        spreadBuilder.addSpread(this.glanceableHubBlurRadiusFlows.toArray(new Flow[0]));
        Companion companion2 = Companion;
        spreadBuilder.add(companion2.logIfPossible(this.blurInteractor.getBlurRadiusRequestedByShade(), "ShadeBlur"));
        this._blurRadius = FlowKt.merge(CollectionsKt__CollectionsKt.listOf(spreadBuilder.list.toArray(new Flow[spreadBuilder.list.size()])));
        this._blurScale = FlowKt.merge(this.blurInteractor.getBlurScaleRequestedByShade(), flowDistinctUntilChanged);
        this.reEmitBlurRadius = FlowKt.transformLatest(this.wallpaperInteractor.getWallpaperSupportsAmbientMode(), new WindowRootViewModel$special$$inlined$flatMapLatest$1(null, this));
        this.blurRadius = FlowKt.transformLatest(this.blurInteractor.isBlurCurrentlySupported(), new WindowRootViewModel$special$$inlined$flatMapLatest$2(null, this));
        this.blurScale = FlowKt.transformLatest(this.blurInteractor.isBlurCurrentlySupported(), new WindowRootViewModel$special$$inlined$flatMapLatest$3(null, this));
        this.isPersistentEarlyWakeupRequired = companion2.logIfPossible(FlowKt.distinctUntilChanged(FlowKt.transformLatest(this.blurInteractor.isBlurCurrentlySupported(), new WindowRootViewModel$special$$inlined$flatMapLatest$4(null, this))), "isPersistentEarlyWakeupRequired");
        this.isSurfaceOpaque = FlowKt.flowOf(Boolean.FALSE);
    }

    public final Flow getBlurRadius() {
        return this.blurRadius;
    }

    public final Flow getBlurScale() {
        return this.blurScale;
    }

    public final Flow isPersistentEarlyWakeupRequired() {
        return this.isPersistentEarlyWakeupRequired;
    }

    public final Flow isSurfaceOpaque() {
        return this.isSurfaceOpaque;
    }

    public final void onBlurApplied(int i) {
        if (isLoggable) {
            Log.d(TAG, "blur applied for radius blurRadius: " + i + ", isSurfaceOpaque: false");
        }
        this.blurInteractor.onBlurApplied(i);
    }
}
