package com.android.systemui.scene.ui.viewmodel;

import com.android.compose.animation.scene.ContentKey;
import com.android.compose.animation.scene.OverlayKey;
import com.android.compose.animation.scene.SceneKey;
import com.android.systemui.ExpandHelper$$ExternalSyntheticOutline0;
import com.android.systemui.communal.domain.interactor.CommunalSettingsInteractor;
import com.android.systemui.deviceentry.domain.interactor.DeviceEntryInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardTransitionInteractor;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.keyguard.ui.transitions.BlurConfig;
import com.android.systemui.lifecycle.HydratedActivatable;
import com.android.systemui.lifecycle.Hydrator;
import com.android.systemui.scene.shared.model.Overlays;
import com.android.systemui.scene.shared.model.Scenes;
import com.android.systemui.shade.domain.interactor.ShadeInteractor;
import com.android.systemui.wallpapers.domain.interactor.WallpaperInteractor;
import com.android.systemui.window.domain.interactor.WindowRootViewBlurInteractor;
import com.android.systemui.window.logging.BlurLogger;
import com.android.systemui.window.shared.model.BlurEffect;
import com.android.systemui.window.ui.BlurChoreographer;
import java.lang.invoke.VarHandle;
import java.util.Set;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.Unit;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class SceneTransitionBlurViewModel extends HydratedActivatable {
    public static final /* synthetic */ KProperty[] $$delegatedProperties = {new PropertyReference1Impl(SceneTransitionBlurViewModel.class, "isCommunalBackgroundBlurred", "isCommunalBackgroundBlurred()Z", 0), ExpandHelper$$ExternalSyntheticOutline0.m(Reflection.factory, SceneTransitionBlurViewModel.class, "ambientModeSupported", "getAmbientModeSupported()Z", 0)};
    public static final Companion Companion = new Companion();
    private static final String TAG = "SceneTransitionBlur";
    private final ReadOnlyProperty ambientModeSupported$delegate;
    private final BlurChoreographer blurChoreographer;
    private final BlurConfig blurConfig;
    private final DeviceEntryInteractor deviceEntryInteractor;
    private final Set<OverlayKey> ignoredOverlayChanges;
    private final Set<SceneKey> ignoredSceneChanges;
    private final ReadOnlyProperty isCommunalBackgroundBlurred$delegate;
    private final KeyguardTransitionInteractor keyguardTransitionInteractor;
    private final BlurLogger logger;
    private final ShadeInteractor shadeInteractor;
    private final WindowRootViewBlurInteractor windowRootViewBlurInteractor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory {
        SceneTransitionBlurViewModel create();
    }

    /* renamed from: $r8$lambda$U0DvXQwYjxOdStQbJcQEA5V-Nks, reason: not valid java name */
    public static Unit m6574$r8$lambda$U0DvXQwYjxOdStQbJcQEA5VNks(SceneTransitionBlurViewModel sceneTransitionBlurViewModel, BlurEffect blurEffect) {
        sceneTransitionBlurViewModel.windowRootViewBlurInteractor.onBlurApplied((int) blurEffect.getRadius());
        return Unit.INSTANCE;
    }

    public SceneTransitionBlurViewModel(BlurChoreographer blurChoreographer, WallpaperInteractor wallpaperInteractor, CommunalSettingsInteractor communalSettingsInteractor, WindowRootViewBlurInteractor windowRootViewBlurInteractor, KeyguardTransitionInteractor keyguardTransitionInteractor, BlurConfig blurConfig, ShadeInteractor shadeInteractor, DeviceEntryInteractor deviceEntryInteractor, BlurLogger blurLogger) {
        super(2, null, false);
        this.blurChoreographer = blurChoreographer;
        this.windowRootViewBlurInteractor = windowRootViewBlurInteractor;
        this.keyguardTransitionInteractor = keyguardTransitionInteractor;
        this.blurConfig = blurConfig;
        this.shadeInteractor = shadeInteractor;
        this.deviceEntryInteractor = deviceEntryInteractor;
        this.logger = blurLogger;
        this.ignoredSceneChanges = SetsKt__SetsKt.setOf((Object[]) new SceneKey[]{Scenes.Shade, Scenes.QuickSettings});
        this.ignoredOverlayChanges = SetsKt__SetsKt.setOf((Object[]) new OverlayKey[]{Overlays.QuickSettingsShade, Overlays.NotificationsShade, Overlays.QuickActions});
        Flow communalBackground = communalSettingsInteractor.getCommunalBackground();
        SceneTransitionBlurViewModel$special$$inlined$map$1 sceneTransitionBlurViewModel$special$$inlined$map$1 = new SceneTransitionBlurViewModel$special$$inlined$map$1();
        sceneTransitionBlurViewModel$special$$inlined$map$1.$this_unsafeTransform$inlined = communalBackground;
        VarHandle.storeStoreFence();
        Boolean bool = Boolean.FALSE;
        Hydrator.StateDelegateProvider stateDelegateProviderHydratedStateOf = hydratedStateOf((Flow) sceneTransitionBlurViewModel$special$$inlined$map$1, (SceneTransitionBlurViewModel$special$$inlined$map$1) bool);
        KProperty[] kPropertyArr = $$delegatedProperties;
        this.isCommunalBackgroundBlurred$delegate = stateDelegateProviderHydratedStateOf.provideDelegate(this, kPropertyArr[0]);
        this.ambientModeSupported$delegate = hydratedStateOf(wallpaperInteractor.getWallpaperSupportsAmbientMode(), (Flow) bool).provideDelegate(this, kPropertyArr[1]);
    }

    private final boolean getAmbientModeSupported() {
        return ((Boolean) this.ambientModeSupported$delegate.getValue(this, $$delegatedProperties[1])).booleanValue();
    }

    public final void applyBlur(BlurEffect blurEffect) {
        BlurChoreographer blurChoreographer = this.blurChoreographer;
        if (!((Boolean) this.windowRootViewBlurInteractor.isBlurCurrentlySupported().getValue()).booleanValue()) {
            blurEffect = new BlurEffect(0.0f, 1.0f);
        }
        blurChoreographer.applyBlur(blurEffect);
    }

    public final float blurRadius(ContentKey contentKey) {
        if (!(contentKey instanceof SceneKey)) {
            if (contentKey instanceof OverlayKey) {
                return this.blurConfig.getMaxBlurRadiusPx();
            }
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
            return 0.0f;
        }
        SceneKey sceneKey = (SceneKey) contentKey;
        if (sceneKey.equals(Scenes.Communal)) {
            boolean zBooleanValue = ((Boolean) this.isCommunalBackgroundBlurred$delegate.getValue(this, $$delegatedProperties[0])).booleanValue();
            BlurConfig blurConfig = this.blurConfig;
            return zBooleanValue ? blurConfig.getMaxBlurRadiusPx() : blurConfig.getMinBlurRadiusPx();
        }
        if (sceneKey.equals(Scenes.Lockscreen)) {
            return (getAmbientModeSupported() && this.keyguardTransitionInteractor.getCurrentKeyguardState().getValue() == KeyguardState.AOD) ? this.blurConfig.getMaxBlurRadiusPx() / 2.0f : this.blurConfig.getMinBlurRadiusPx();
        }
        if (!sceneKey.equals(Scenes.QuickSettings) && !sceneKey.equals(Scenes.Shade)) {
            if (!sceneKey.equals(Scenes.Dream) && !sceneKey.equals(Scenes.Gone)) {
                boolean zEquals = sceneKey.equals(Scenes.Occluded);
                BlurConfig blurConfig2 = this.blurConfig;
                return zEquals ? blurConfig2.getMinBlurRadiusPx() : blurConfig2.getMinBlurRadiusPx();
            }
            return this.blurConfig.getMinBlurRadiusPx();
        }
        return this.blurConfig.getMaxBlurRadiusPx();
    }

    public final BlurChoreographer getBlurChoreographer() {
        return this.blurChoreographer;
    }

    @Override // com.android.systemui.lifecycle.HydratedActivatable
    public Object onActivated(Continuation continuation) {
        BlurChoreographer blurChoreographer = this.blurChoreographer;
        SceneTransitionBlurViewModel$$ExternalSyntheticLambda0 sceneTransitionBlurViewModel$$ExternalSyntheticLambda0 = new SceneTransitionBlurViewModel$$ExternalSyntheticLambda0(0);
        sceneTransitionBlurViewModel$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        blurChoreographer.registerOnBlurAppliedListener(sceneTransitionBlurViewModel$$ExternalSyntheticLambda0);
        WindowRootViewBlurInteractor windowRootViewBlurInteractor = this.windowRootViewBlurInteractor;
        SceneTransitionBlurViewModel$$ExternalSyntheticLambda0 sceneTransitionBlurViewModel$$ExternalSyntheticLambda02 = new SceneTransitionBlurViewModel$$ExternalSyntheticLambda0(1);
        sceneTransitionBlurViewModel$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        windowRootViewBlurInteractor.registerShadeBlurChangedListener(sceneTransitionBlurViewModel$$ExternalSyntheticLambda02);
        return Unit.INSTANCE;
    }

    @Override // com.android.systemui.lifecycle.HydratedActivatable
    public Object onDeactivated(Continuation continuation) {
        this.blurChoreographer.clearOnBlurAppliedListener();
        this.windowRootViewBlurInteractor.clearShadeBlurChangedListener();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0042 A[EDGE_INSN: B:121:0x0042->B:17:0x0042 BREAK  A[LOOP:1: B:10:0x0021->B:122:?]] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0045  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void requestWindowBackgroundBlur(com.android.compose.animation.scene.content.state.TransitionState r9, float r10) {
        /*
            Method dump skipped, instructions count: 702
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.scene.ui.viewmodel.SceneTransitionBlurViewModel.requestWindowBackgroundBlur(com.android.compose.animation.scene.content.state.TransitionState, float):void");
    }
}
