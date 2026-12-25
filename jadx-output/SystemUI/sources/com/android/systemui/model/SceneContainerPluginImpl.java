package com.android.systemui.model;

import com.android.compose.animation.scene.SceneKey;
import com.android.systemui.model.SceneContainerPlugin;
import com.android.systemui.model.SceneContainerPluginImpl;
import com.android.systemui.scene.shared.model.Overlays;
import com.android.systemui.scene.shared.model.Scenes;
import com.android.systemui.shade.shared.model.ShadeMode;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import java.util.Map;
import java.util.Set;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class SceneContainerPluginImpl implements SceneContainerPlugin {
    public static final Companion Companion = new Companion();
    private static final Map<Long, Function1> EvaluatorByFlag;
    private final Set<Long> flagsHandledBySceneContainerForAllDisplays = SetsKt__SetsKt.setOf((Object[]) new Long[]{8L, 64L, 512L});
    private final Lazy sceneBackInteractor;
    private final Lazy sceneInteractor;
    private final kotlin.Lazy shadeDisplayId$delegate;
    private final Lazy shadeDisplaysRepository;
    private final Lazy shadeModeInteractor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class Companion {
        public final Map<Long, Function1> getEvaluatorByFlag() {
            return SceneContainerPluginImpl.EvaluatorByFlag;
        }
    }

    static {
        final int i = 0;
        Pair pair = TuplesKt.to(1073741824L, new Function1() { // from class: com.android.systemui.model.SceneContainerPluginImpl$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                SceneKey sceneBehind;
                boolean z = false;
                SceneContainerPlugin.SceneContainerPluginState sceneContainerPluginState = (SceneContainerPlugin.SceneContainerPluginState) obj;
                switch (i) {
                    case 0:
                        SceneContainerPluginImpl.Companion companion = SceneContainerPluginImpl.Companion;
                        if (sceneContainerPluginState.isVisible && (sceneContainerPluginState.getOverlays().contains(Overlays.NotificationsShade) || sceneContainerPluginState.getOverlays().contains(Overlays.QuickSettingsShade) || ((!Intrinsics.areEqual(sceneContainerPluginState.getScene(), Scenes.Lockscreen) || !sceneContainerPluginState.getOverlays().contains(Overlays.Bouncer)) && !SceneContainerPluginKt.access$isOccluded(sceneContainerPluginState.getScene()) && !Intrinsics.areEqual(sceneContainerPluginState.getScene(), Scenes.Gone)))) {
                            z = true;
                        }
                        return Boolean.valueOf(z);
                    case 1:
                        SceneContainerPluginImpl.Companion companion2 = SceneContainerPluginImpl.Companion;
                        if (sceneContainerPluginState.isVisible && ((Intrinsics.areEqual(sceneContainerPluginState.getScene(), Scenes.Shade) && !(sceneContainerPluginState.getShadeMode() instanceof ShadeMode.Split)) || sceneContainerPluginState.getOverlays().contains(Overlays.NotificationsShade) || (Intrinsics.areEqual(sceneContainerPluginState.getScene(), Scenes.Lockscreen) && !sceneContainerPluginState.getOverlays().contains(Overlays.Bouncer) && !sceneContainerPluginState.getOverlays().contains(Overlays.QuickSettingsShade)))) {
                            z = true;
                        }
                        return Boolean.valueOf(z);
                    case 2:
                        SceneContainerPluginImpl.Companion companion3 = SceneContainerPluginImpl.Companion;
                        if (sceneContainerPluginState.isVisible && (Intrinsics.areEqual(sceneContainerPluginState.getScene(), Scenes.QuickSettings) || ((Intrinsics.areEqual(sceneContainerPluginState.getScene(), Scenes.Shade) && (sceneContainerPluginState.getShadeMode() instanceof ShadeMode.Split)) || sceneContainerPluginState.getOverlays().contains(Overlays.QuickSettingsShade)))) {
                            z = true;
                        }
                        return Boolean.valueOf(z);
                    case 3:
                        SceneContainerPluginImpl.Companion companion4 = SceneContainerPluginImpl.Companion;
                        if (sceneContainerPluginState.isVisible && sceneContainerPluginState.getOverlays().contains(Overlays.Bouncer)) {
                            z = true;
                        }
                        return Boolean.valueOf(z);
                    case 4:
                        SceneContainerPluginImpl.Companion companion5 = SceneContainerPluginImpl.Companion;
                        if (sceneContainerPluginState.isVisible) {
                            SceneKey scene = sceneContainerPluginState.getScene();
                            SceneKey sceneKey = Scenes.Lockscreen;
                            if (Intrinsics.areEqual(scene, sceneKey) || Intrinsics.areEqual(sceneContainerPluginState.getSceneBehind(), sceneKey) || sceneContainerPluginState.getOverlays().contains(Overlays.Bouncer)) {
                                z = true;
                            }
                        }
                        return Boolean.valueOf(z);
                    case 5:
                        SceneContainerPluginImpl.Companion companion6 = SceneContainerPluginImpl.Companion;
                        if (SceneContainerPluginKt.access$isOccluded(sceneContainerPluginState.getScene()) || ((sceneBehind = sceneContainerPluginState.getSceneBehind()) != null && SceneContainerPluginKt.access$isOccluded(sceneBehind))) {
                            z = true;
                        }
                        return Boolean.valueOf(z);
                    default:
                        SceneContainerPluginImpl.Companion companion7 = SceneContainerPluginImpl.Companion;
                        if (sceneContainerPluginState.isVisible && Intrinsics.areEqual(sceneContainerPluginState.getScene(), Scenes.Communal)) {
                            z = true;
                        }
                        return Boolean.valueOf(z);
                }
            }
        });
        final int i2 = 1;
        Pair pair2 = TuplesKt.to(4L, new Function1() { // from class: com.android.systemui.model.SceneContainerPluginImpl$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                SceneKey sceneBehind;
                boolean z = false;
                SceneContainerPlugin.SceneContainerPluginState sceneContainerPluginState = (SceneContainerPlugin.SceneContainerPluginState) obj;
                switch (i2) {
                    case 0:
                        SceneContainerPluginImpl.Companion companion = SceneContainerPluginImpl.Companion;
                        if (sceneContainerPluginState.isVisible && (sceneContainerPluginState.getOverlays().contains(Overlays.NotificationsShade) || sceneContainerPluginState.getOverlays().contains(Overlays.QuickSettingsShade) || ((!Intrinsics.areEqual(sceneContainerPluginState.getScene(), Scenes.Lockscreen) || !sceneContainerPluginState.getOverlays().contains(Overlays.Bouncer)) && !SceneContainerPluginKt.access$isOccluded(sceneContainerPluginState.getScene()) && !Intrinsics.areEqual(sceneContainerPluginState.getScene(), Scenes.Gone)))) {
                            z = true;
                        }
                        return Boolean.valueOf(z);
                    case 1:
                        SceneContainerPluginImpl.Companion companion2 = SceneContainerPluginImpl.Companion;
                        if (sceneContainerPluginState.isVisible && ((Intrinsics.areEqual(sceneContainerPluginState.getScene(), Scenes.Shade) && !(sceneContainerPluginState.getShadeMode() instanceof ShadeMode.Split)) || sceneContainerPluginState.getOverlays().contains(Overlays.NotificationsShade) || (Intrinsics.areEqual(sceneContainerPluginState.getScene(), Scenes.Lockscreen) && !sceneContainerPluginState.getOverlays().contains(Overlays.Bouncer) && !sceneContainerPluginState.getOverlays().contains(Overlays.QuickSettingsShade)))) {
                            z = true;
                        }
                        return Boolean.valueOf(z);
                    case 2:
                        SceneContainerPluginImpl.Companion companion3 = SceneContainerPluginImpl.Companion;
                        if (sceneContainerPluginState.isVisible && (Intrinsics.areEqual(sceneContainerPluginState.getScene(), Scenes.QuickSettings) || ((Intrinsics.areEqual(sceneContainerPluginState.getScene(), Scenes.Shade) && (sceneContainerPluginState.getShadeMode() instanceof ShadeMode.Split)) || sceneContainerPluginState.getOverlays().contains(Overlays.QuickSettingsShade)))) {
                            z = true;
                        }
                        return Boolean.valueOf(z);
                    case 3:
                        SceneContainerPluginImpl.Companion companion4 = SceneContainerPluginImpl.Companion;
                        if (sceneContainerPluginState.isVisible && sceneContainerPluginState.getOverlays().contains(Overlays.Bouncer)) {
                            z = true;
                        }
                        return Boolean.valueOf(z);
                    case 4:
                        SceneContainerPluginImpl.Companion companion5 = SceneContainerPluginImpl.Companion;
                        if (sceneContainerPluginState.isVisible) {
                            SceneKey scene = sceneContainerPluginState.getScene();
                            SceneKey sceneKey = Scenes.Lockscreen;
                            if (Intrinsics.areEqual(scene, sceneKey) || Intrinsics.areEqual(sceneContainerPluginState.getSceneBehind(), sceneKey) || sceneContainerPluginState.getOverlays().contains(Overlays.Bouncer)) {
                                z = true;
                            }
                        }
                        return Boolean.valueOf(z);
                    case 5:
                        SceneContainerPluginImpl.Companion companion6 = SceneContainerPluginImpl.Companion;
                        if (SceneContainerPluginKt.access$isOccluded(sceneContainerPluginState.getScene()) || ((sceneBehind = sceneContainerPluginState.getSceneBehind()) != null && SceneContainerPluginKt.access$isOccluded(sceneBehind))) {
                            z = true;
                        }
                        return Boolean.valueOf(z);
                    default:
                        SceneContainerPluginImpl.Companion companion7 = SceneContainerPluginImpl.Companion;
                        if (sceneContainerPluginState.isVisible && Intrinsics.areEqual(sceneContainerPluginState.getScene(), Scenes.Communal)) {
                            z = true;
                        }
                        return Boolean.valueOf(z);
                }
            }
        });
        final int i3 = 2;
        Pair pair3 = TuplesKt.to(2048L, new Function1() { // from class: com.android.systemui.model.SceneContainerPluginImpl$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                SceneKey sceneBehind;
                boolean z = false;
                SceneContainerPlugin.SceneContainerPluginState sceneContainerPluginState = (SceneContainerPlugin.SceneContainerPluginState) obj;
                switch (i3) {
                    case 0:
                        SceneContainerPluginImpl.Companion companion = SceneContainerPluginImpl.Companion;
                        if (sceneContainerPluginState.isVisible && (sceneContainerPluginState.getOverlays().contains(Overlays.NotificationsShade) || sceneContainerPluginState.getOverlays().contains(Overlays.QuickSettingsShade) || ((!Intrinsics.areEqual(sceneContainerPluginState.getScene(), Scenes.Lockscreen) || !sceneContainerPluginState.getOverlays().contains(Overlays.Bouncer)) && !SceneContainerPluginKt.access$isOccluded(sceneContainerPluginState.getScene()) && !Intrinsics.areEqual(sceneContainerPluginState.getScene(), Scenes.Gone)))) {
                            z = true;
                        }
                        return Boolean.valueOf(z);
                    case 1:
                        SceneContainerPluginImpl.Companion companion2 = SceneContainerPluginImpl.Companion;
                        if (sceneContainerPluginState.isVisible && ((Intrinsics.areEqual(sceneContainerPluginState.getScene(), Scenes.Shade) && !(sceneContainerPluginState.getShadeMode() instanceof ShadeMode.Split)) || sceneContainerPluginState.getOverlays().contains(Overlays.NotificationsShade) || (Intrinsics.areEqual(sceneContainerPluginState.getScene(), Scenes.Lockscreen) && !sceneContainerPluginState.getOverlays().contains(Overlays.Bouncer) && !sceneContainerPluginState.getOverlays().contains(Overlays.QuickSettingsShade)))) {
                            z = true;
                        }
                        return Boolean.valueOf(z);
                    case 2:
                        SceneContainerPluginImpl.Companion companion3 = SceneContainerPluginImpl.Companion;
                        if (sceneContainerPluginState.isVisible && (Intrinsics.areEqual(sceneContainerPluginState.getScene(), Scenes.QuickSettings) || ((Intrinsics.areEqual(sceneContainerPluginState.getScene(), Scenes.Shade) && (sceneContainerPluginState.getShadeMode() instanceof ShadeMode.Split)) || sceneContainerPluginState.getOverlays().contains(Overlays.QuickSettingsShade)))) {
                            z = true;
                        }
                        return Boolean.valueOf(z);
                    case 3:
                        SceneContainerPluginImpl.Companion companion4 = SceneContainerPluginImpl.Companion;
                        if (sceneContainerPluginState.isVisible && sceneContainerPluginState.getOverlays().contains(Overlays.Bouncer)) {
                            z = true;
                        }
                        return Boolean.valueOf(z);
                    case 4:
                        SceneContainerPluginImpl.Companion companion5 = SceneContainerPluginImpl.Companion;
                        if (sceneContainerPluginState.isVisible) {
                            SceneKey scene = sceneContainerPluginState.getScene();
                            SceneKey sceneKey = Scenes.Lockscreen;
                            if (Intrinsics.areEqual(scene, sceneKey) || Intrinsics.areEqual(sceneContainerPluginState.getSceneBehind(), sceneKey) || sceneContainerPluginState.getOverlays().contains(Overlays.Bouncer)) {
                                z = true;
                            }
                        }
                        return Boolean.valueOf(z);
                    case 5:
                        SceneContainerPluginImpl.Companion companion6 = SceneContainerPluginImpl.Companion;
                        if (SceneContainerPluginKt.access$isOccluded(sceneContainerPluginState.getScene()) || ((sceneBehind = sceneContainerPluginState.getSceneBehind()) != null && SceneContainerPluginKt.access$isOccluded(sceneBehind))) {
                            z = true;
                        }
                        return Boolean.valueOf(z);
                    default:
                        SceneContainerPluginImpl.Companion companion7 = SceneContainerPluginImpl.Companion;
                        if (sceneContainerPluginState.isVisible && Intrinsics.areEqual(sceneContainerPluginState.getScene(), Scenes.Communal)) {
                            z = true;
                        }
                        return Boolean.valueOf(z);
                }
            }
        });
        final int i4 = 3;
        Pair pair4 = TuplesKt.to(8L, new Function1() { // from class: com.android.systemui.model.SceneContainerPluginImpl$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                SceneKey sceneBehind;
                boolean z = false;
                SceneContainerPlugin.SceneContainerPluginState sceneContainerPluginState = (SceneContainerPlugin.SceneContainerPluginState) obj;
                switch (i4) {
                    case 0:
                        SceneContainerPluginImpl.Companion companion = SceneContainerPluginImpl.Companion;
                        if (sceneContainerPluginState.isVisible && (sceneContainerPluginState.getOverlays().contains(Overlays.NotificationsShade) || sceneContainerPluginState.getOverlays().contains(Overlays.QuickSettingsShade) || ((!Intrinsics.areEqual(sceneContainerPluginState.getScene(), Scenes.Lockscreen) || !sceneContainerPluginState.getOverlays().contains(Overlays.Bouncer)) && !SceneContainerPluginKt.access$isOccluded(sceneContainerPluginState.getScene()) && !Intrinsics.areEqual(sceneContainerPluginState.getScene(), Scenes.Gone)))) {
                            z = true;
                        }
                        return Boolean.valueOf(z);
                    case 1:
                        SceneContainerPluginImpl.Companion companion2 = SceneContainerPluginImpl.Companion;
                        if (sceneContainerPluginState.isVisible && ((Intrinsics.areEqual(sceneContainerPluginState.getScene(), Scenes.Shade) && !(sceneContainerPluginState.getShadeMode() instanceof ShadeMode.Split)) || sceneContainerPluginState.getOverlays().contains(Overlays.NotificationsShade) || (Intrinsics.areEqual(sceneContainerPluginState.getScene(), Scenes.Lockscreen) && !sceneContainerPluginState.getOverlays().contains(Overlays.Bouncer) && !sceneContainerPluginState.getOverlays().contains(Overlays.QuickSettingsShade)))) {
                            z = true;
                        }
                        return Boolean.valueOf(z);
                    case 2:
                        SceneContainerPluginImpl.Companion companion3 = SceneContainerPluginImpl.Companion;
                        if (sceneContainerPluginState.isVisible && (Intrinsics.areEqual(sceneContainerPluginState.getScene(), Scenes.QuickSettings) || ((Intrinsics.areEqual(sceneContainerPluginState.getScene(), Scenes.Shade) && (sceneContainerPluginState.getShadeMode() instanceof ShadeMode.Split)) || sceneContainerPluginState.getOverlays().contains(Overlays.QuickSettingsShade)))) {
                            z = true;
                        }
                        return Boolean.valueOf(z);
                    case 3:
                        SceneContainerPluginImpl.Companion companion4 = SceneContainerPluginImpl.Companion;
                        if (sceneContainerPluginState.isVisible && sceneContainerPluginState.getOverlays().contains(Overlays.Bouncer)) {
                            z = true;
                        }
                        return Boolean.valueOf(z);
                    case 4:
                        SceneContainerPluginImpl.Companion companion5 = SceneContainerPluginImpl.Companion;
                        if (sceneContainerPluginState.isVisible) {
                            SceneKey scene = sceneContainerPluginState.getScene();
                            SceneKey sceneKey = Scenes.Lockscreen;
                            if (Intrinsics.areEqual(scene, sceneKey) || Intrinsics.areEqual(sceneContainerPluginState.getSceneBehind(), sceneKey) || sceneContainerPluginState.getOverlays().contains(Overlays.Bouncer)) {
                                z = true;
                            }
                        }
                        return Boolean.valueOf(z);
                    case 5:
                        SceneContainerPluginImpl.Companion companion6 = SceneContainerPluginImpl.Companion;
                        if (SceneContainerPluginKt.access$isOccluded(sceneContainerPluginState.getScene()) || ((sceneBehind = sceneContainerPluginState.getSceneBehind()) != null && SceneContainerPluginKt.access$isOccluded(sceneBehind))) {
                            z = true;
                        }
                        return Boolean.valueOf(z);
                    default:
                        SceneContainerPluginImpl.Companion companion7 = SceneContainerPluginImpl.Companion;
                        if (sceneContainerPluginState.isVisible && Intrinsics.areEqual(sceneContainerPluginState.getScene(), Scenes.Communal)) {
                            z = true;
                        }
                        return Boolean.valueOf(z);
                }
            }
        });
        final int i5 = 4;
        Pair pair5 = TuplesKt.to(64L, new Function1() { // from class: com.android.systemui.model.SceneContainerPluginImpl$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                SceneKey sceneBehind;
                boolean z = false;
                SceneContainerPlugin.SceneContainerPluginState sceneContainerPluginState = (SceneContainerPlugin.SceneContainerPluginState) obj;
                switch (i5) {
                    case 0:
                        SceneContainerPluginImpl.Companion companion = SceneContainerPluginImpl.Companion;
                        if (sceneContainerPluginState.isVisible && (sceneContainerPluginState.getOverlays().contains(Overlays.NotificationsShade) || sceneContainerPluginState.getOverlays().contains(Overlays.QuickSettingsShade) || ((!Intrinsics.areEqual(sceneContainerPluginState.getScene(), Scenes.Lockscreen) || !sceneContainerPluginState.getOverlays().contains(Overlays.Bouncer)) && !SceneContainerPluginKt.access$isOccluded(sceneContainerPluginState.getScene()) && !Intrinsics.areEqual(sceneContainerPluginState.getScene(), Scenes.Gone)))) {
                            z = true;
                        }
                        return Boolean.valueOf(z);
                    case 1:
                        SceneContainerPluginImpl.Companion companion2 = SceneContainerPluginImpl.Companion;
                        if (sceneContainerPluginState.isVisible && ((Intrinsics.areEqual(sceneContainerPluginState.getScene(), Scenes.Shade) && !(sceneContainerPluginState.getShadeMode() instanceof ShadeMode.Split)) || sceneContainerPluginState.getOverlays().contains(Overlays.NotificationsShade) || (Intrinsics.areEqual(sceneContainerPluginState.getScene(), Scenes.Lockscreen) && !sceneContainerPluginState.getOverlays().contains(Overlays.Bouncer) && !sceneContainerPluginState.getOverlays().contains(Overlays.QuickSettingsShade)))) {
                            z = true;
                        }
                        return Boolean.valueOf(z);
                    case 2:
                        SceneContainerPluginImpl.Companion companion3 = SceneContainerPluginImpl.Companion;
                        if (sceneContainerPluginState.isVisible && (Intrinsics.areEqual(sceneContainerPluginState.getScene(), Scenes.QuickSettings) || ((Intrinsics.areEqual(sceneContainerPluginState.getScene(), Scenes.Shade) && (sceneContainerPluginState.getShadeMode() instanceof ShadeMode.Split)) || sceneContainerPluginState.getOverlays().contains(Overlays.QuickSettingsShade)))) {
                            z = true;
                        }
                        return Boolean.valueOf(z);
                    case 3:
                        SceneContainerPluginImpl.Companion companion4 = SceneContainerPluginImpl.Companion;
                        if (sceneContainerPluginState.isVisible && sceneContainerPluginState.getOverlays().contains(Overlays.Bouncer)) {
                            z = true;
                        }
                        return Boolean.valueOf(z);
                    case 4:
                        SceneContainerPluginImpl.Companion companion5 = SceneContainerPluginImpl.Companion;
                        if (sceneContainerPluginState.isVisible) {
                            SceneKey scene = sceneContainerPluginState.getScene();
                            SceneKey sceneKey = Scenes.Lockscreen;
                            if (Intrinsics.areEqual(scene, sceneKey) || Intrinsics.areEqual(sceneContainerPluginState.getSceneBehind(), sceneKey) || sceneContainerPluginState.getOverlays().contains(Overlays.Bouncer)) {
                                z = true;
                            }
                        }
                        return Boolean.valueOf(z);
                    case 5:
                        SceneContainerPluginImpl.Companion companion6 = SceneContainerPluginImpl.Companion;
                        if (SceneContainerPluginKt.access$isOccluded(sceneContainerPluginState.getScene()) || ((sceneBehind = sceneContainerPluginState.getSceneBehind()) != null && SceneContainerPluginKt.access$isOccluded(sceneBehind))) {
                            z = true;
                        }
                        return Boolean.valueOf(z);
                    default:
                        SceneContainerPluginImpl.Companion companion7 = SceneContainerPluginImpl.Companion;
                        if (sceneContainerPluginState.isVisible && Intrinsics.areEqual(sceneContainerPluginState.getScene(), Scenes.Communal)) {
                            z = true;
                        }
                        return Boolean.valueOf(z);
                }
            }
        });
        final int i6 = 5;
        Pair pair6 = TuplesKt.to(512L, new Function1() { // from class: com.android.systemui.model.SceneContainerPluginImpl$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                SceneKey sceneBehind;
                boolean z = false;
                SceneContainerPlugin.SceneContainerPluginState sceneContainerPluginState = (SceneContainerPlugin.SceneContainerPluginState) obj;
                switch (i6) {
                    case 0:
                        SceneContainerPluginImpl.Companion companion = SceneContainerPluginImpl.Companion;
                        if (sceneContainerPluginState.isVisible && (sceneContainerPluginState.getOverlays().contains(Overlays.NotificationsShade) || sceneContainerPluginState.getOverlays().contains(Overlays.QuickSettingsShade) || ((!Intrinsics.areEqual(sceneContainerPluginState.getScene(), Scenes.Lockscreen) || !sceneContainerPluginState.getOverlays().contains(Overlays.Bouncer)) && !SceneContainerPluginKt.access$isOccluded(sceneContainerPluginState.getScene()) && !Intrinsics.areEqual(sceneContainerPluginState.getScene(), Scenes.Gone)))) {
                            z = true;
                        }
                        return Boolean.valueOf(z);
                    case 1:
                        SceneContainerPluginImpl.Companion companion2 = SceneContainerPluginImpl.Companion;
                        if (sceneContainerPluginState.isVisible && ((Intrinsics.areEqual(sceneContainerPluginState.getScene(), Scenes.Shade) && !(sceneContainerPluginState.getShadeMode() instanceof ShadeMode.Split)) || sceneContainerPluginState.getOverlays().contains(Overlays.NotificationsShade) || (Intrinsics.areEqual(sceneContainerPluginState.getScene(), Scenes.Lockscreen) && !sceneContainerPluginState.getOverlays().contains(Overlays.Bouncer) && !sceneContainerPluginState.getOverlays().contains(Overlays.QuickSettingsShade)))) {
                            z = true;
                        }
                        return Boolean.valueOf(z);
                    case 2:
                        SceneContainerPluginImpl.Companion companion3 = SceneContainerPluginImpl.Companion;
                        if (sceneContainerPluginState.isVisible && (Intrinsics.areEqual(sceneContainerPluginState.getScene(), Scenes.QuickSettings) || ((Intrinsics.areEqual(sceneContainerPluginState.getScene(), Scenes.Shade) && (sceneContainerPluginState.getShadeMode() instanceof ShadeMode.Split)) || sceneContainerPluginState.getOverlays().contains(Overlays.QuickSettingsShade)))) {
                            z = true;
                        }
                        return Boolean.valueOf(z);
                    case 3:
                        SceneContainerPluginImpl.Companion companion4 = SceneContainerPluginImpl.Companion;
                        if (sceneContainerPluginState.isVisible && sceneContainerPluginState.getOverlays().contains(Overlays.Bouncer)) {
                            z = true;
                        }
                        return Boolean.valueOf(z);
                    case 4:
                        SceneContainerPluginImpl.Companion companion5 = SceneContainerPluginImpl.Companion;
                        if (sceneContainerPluginState.isVisible) {
                            SceneKey scene = sceneContainerPluginState.getScene();
                            SceneKey sceneKey = Scenes.Lockscreen;
                            if (Intrinsics.areEqual(scene, sceneKey) || Intrinsics.areEqual(sceneContainerPluginState.getSceneBehind(), sceneKey) || sceneContainerPluginState.getOverlays().contains(Overlays.Bouncer)) {
                                z = true;
                            }
                        }
                        return Boolean.valueOf(z);
                    case 5:
                        SceneContainerPluginImpl.Companion companion6 = SceneContainerPluginImpl.Companion;
                        if (SceneContainerPluginKt.access$isOccluded(sceneContainerPluginState.getScene()) || ((sceneBehind = sceneContainerPluginState.getSceneBehind()) != null && SceneContainerPluginKt.access$isOccluded(sceneBehind))) {
                            z = true;
                        }
                        return Boolean.valueOf(z);
                    default:
                        SceneContainerPluginImpl.Companion companion7 = SceneContainerPluginImpl.Companion;
                        if (sceneContainerPluginState.isVisible && Intrinsics.areEqual(sceneContainerPluginState.getScene(), Scenes.Communal)) {
                            z = true;
                        }
                        return Boolean.valueOf(z);
                }
            }
        });
        final int i7 = 6;
        EvaluatorByFlag = MapsKt__MapsKt.mapOf(pair, pair2, pair3, pair4, pair5, pair6, TuplesKt.to(34359738368L, new Function1() { // from class: com.android.systemui.model.SceneContainerPluginImpl$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                SceneKey sceneBehind;
                boolean z = false;
                SceneContainerPlugin.SceneContainerPluginState sceneContainerPluginState = (SceneContainerPlugin.SceneContainerPluginState) obj;
                switch (i7) {
                    case 0:
                        SceneContainerPluginImpl.Companion companion = SceneContainerPluginImpl.Companion;
                        if (sceneContainerPluginState.isVisible && (sceneContainerPluginState.getOverlays().contains(Overlays.NotificationsShade) || sceneContainerPluginState.getOverlays().contains(Overlays.QuickSettingsShade) || ((!Intrinsics.areEqual(sceneContainerPluginState.getScene(), Scenes.Lockscreen) || !sceneContainerPluginState.getOverlays().contains(Overlays.Bouncer)) && !SceneContainerPluginKt.access$isOccluded(sceneContainerPluginState.getScene()) && !Intrinsics.areEqual(sceneContainerPluginState.getScene(), Scenes.Gone)))) {
                            z = true;
                        }
                        return Boolean.valueOf(z);
                    case 1:
                        SceneContainerPluginImpl.Companion companion2 = SceneContainerPluginImpl.Companion;
                        if (sceneContainerPluginState.isVisible && ((Intrinsics.areEqual(sceneContainerPluginState.getScene(), Scenes.Shade) && !(sceneContainerPluginState.getShadeMode() instanceof ShadeMode.Split)) || sceneContainerPluginState.getOverlays().contains(Overlays.NotificationsShade) || (Intrinsics.areEqual(sceneContainerPluginState.getScene(), Scenes.Lockscreen) && !sceneContainerPluginState.getOverlays().contains(Overlays.Bouncer) && !sceneContainerPluginState.getOverlays().contains(Overlays.QuickSettingsShade)))) {
                            z = true;
                        }
                        return Boolean.valueOf(z);
                    case 2:
                        SceneContainerPluginImpl.Companion companion3 = SceneContainerPluginImpl.Companion;
                        if (sceneContainerPluginState.isVisible && (Intrinsics.areEqual(sceneContainerPluginState.getScene(), Scenes.QuickSettings) || ((Intrinsics.areEqual(sceneContainerPluginState.getScene(), Scenes.Shade) && (sceneContainerPluginState.getShadeMode() instanceof ShadeMode.Split)) || sceneContainerPluginState.getOverlays().contains(Overlays.QuickSettingsShade)))) {
                            z = true;
                        }
                        return Boolean.valueOf(z);
                    case 3:
                        SceneContainerPluginImpl.Companion companion4 = SceneContainerPluginImpl.Companion;
                        if (sceneContainerPluginState.isVisible && sceneContainerPluginState.getOverlays().contains(Overlays.Bouncer)) {
                            z = true;
                        }
                        return Boolean.valueOf(z);
                    case 4:
                        SceneContainerPluginImpl.Companion companion5 = SceneContainerPluginImpl.Companion;
                        if (sceneContainerPluginState.isVisible) {
                            SceneKey scene = sceneContainerPluginState.getScene();
                            SceneKey sceneKey = Scenes.Lockscreen;
                            if (Intrinsics.areEqual(scene, sceneKey) || Intrinsics.areEqual(sceneContainerPluginState.getSceneBehind(), sceneKey) || sceneContainerPluginState.getOverlays().contains(Overlays.Bouncer)) {
                                z = true;
                            }
                        }
                        return Boolean.valueOf(z);
                    case 5:
                        SceneContainerPluginImpl.Companion companion6 = SceneContainerPluginImpl.Companion;
                        if (SceneContainerPluginKt.access$isOccluded(sceneContainerPluginState.getScene()) || ((sceneBehind = sceneContainerPluginState.getSceneBehind()) != null && SceneContainerPluginKt.access$isOccluded(sceneBehind))) {
                            z = true;
                        }
                        return Boolean.valueOf(z);
                    default:
                        SceneContainerPluginImpl.Companion companion7 = SceneContainerPluginImpl.Companion;
                        if (sceneContainerPluginState.isVisible && Intrinsics.areEqual(sceneContainerPluginState.getScene(), Scenes.Communal)) {
                            z = true;
                        }
                        return Boolean.valueOf(z);
                }
            }
        }));
    }

    public SceneContainerPluginImpl(Lazy lazy, Lazy lazy2, Lazy lazy3, Lazy lazy4) {
        this.sceneInteractor = lazy;
        this.sceneBackInteractor = lazy2;
        this.shadeDisplaysRepository = lazy3;
        this.shadeModeInteractor = lazy4;
        SceneContainerPluginImpl$$ExternalSyntheticLambda7 sceneContainerPluginImpl$$ExternalSyntheticLambda7 = new SceneContainerPluginImpl$$ExternalSyntheticLambda7();
        sceneContainerPluginImpl$$ExternalSyntheticLambda7.f$0 = this;
        VarHandle.storeStoreFence();
        this.shadeDisplayId$delegate = LazyKt__LazyJVMKt.lazy(sceneContainerPluginImpl$$ExternalSyntheticLambda7);
    }

    private final StateFlow getShadeDisplayId() {
        return (StateFlow) this.shadeDisplayId$delegate.getValue();
    }

    @Override // com.android.systemui.model.SceneContainerPlugin
    public Boolean flagValueOverride(long j, int i) {
        return null;
    }
}
