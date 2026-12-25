package com.android.systemui.statusbar.ui.viewmodel;

import android.graphics.Rect;
import androidx.compose.runtime.State;
import com.android.compose.animation.scene.SceneKey;
import com.android.systemui.desktop.domain.interactor.DesktopInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardInteractor;
import com.android.systemui.lifecycle.HydratedActivatable;
import com.android.systemui.scene.domain.interactor.SceneInteractor;
import com.android.systemui.scene.shared.model.Overlays;
import com.android.systemui.scene.shared.model.Scenes;
import com.android.systemui.shade.domain.interactor.ShadeStatusBarComponentsInteractor;
import com.android.systemui.statusbar.domain.interactor.KeyguardStatusBarInteractor;
import com.android.systemui.statusbar.events.shared.model.SystemEventAnimationState;
import com.android.systemui.statusbar.phone.domain.interactor.IsAreaDark;
import com.android.systemui.statusbar.phone.domain.interactor.ShadeDarkIconInteractor;
import com.android.systemui.statusbar.pipeline.shared.domain.interactor.HomeStatusBarIconBlockListInteractor;
import com.android.systemui.statusbar.pipeline.shared.ui.model.SystemInfoCombinedVisibilityModel;
import com.android.systemui.statusbar.pipeline.shared.ui.model.VisibilityModel;
import java.lang.invoke.VarHandle;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class KeyguardStatusBarViewModel extends HydratedActivatable {
    private final State isAreaDark$delegate;
    private final Flow isKeyguardUserSwitcherEnabled;
    private final Flow isSystemInfoVisible;
    private final StateFlow isVisible;
    private final HomeStatusBarIconBlockListInteractor statusBarIconBlockListInteractor;
    private final Flow systemEventAnimationState;
    private final State systemInfoCombinedVis$delegate;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory {
        KeyguardStatusBarViewModel create();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.ui.viewmodel.KeyguardStatusBarViewModel$isAreaDark$2, reason: invalid class name */
    public final class AnonymousClass2 implements IsAreaDark {
        public static final AnonymousClass2 INSTANCE = new AnonymousClass2();

        @Override // com.android.systemui.statusbar.phone.domain.interactor.IsAreaDark
        public final boolean isDarkTheme(Rect rect) {
            return true;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.ui.viewmodel.KeyguardStatusBarViewModel$isVisible$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function5 {
        /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        /* synthetic */ boolean Z$0;
        /* synthetic */ boolean Z$1;
        int label;

        @Override // kotlin.jvm.functions.Function5
        public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            boolean zBooleanValue2 = ((Boolean) obj4).booleanValue();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(5, (Continuation) obj5);
            anonymousClass1.Z$0 = zBooleanValue;
            anonymousClass1.L$0 = (SceneKey) obj2;
            anonymousClass1.L$1 = (Set) obj3;
            anonymousClass1.Z$1 = zBooleanValue2;
            return anonymousClass1.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z = this.Z$0;
            SceneKey sceneKey = (SceneKey) this.L$0;
            Set set = (Set) this.L$1;
            boolean z2 = this.Z$1;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return Boxing.boxBoolean((z || (!Intrinsics.areEqual(sceneKey, Scenes.Lockscreen) && !Intrinsics.areEqual(sceneKey, Scenes.Communal)) || set.contains(Overlays.NotificationsShade) || set.contains(Overlays.QuickSettingsShade) || set.contains(Overlays.Bouncer) || z2) ? false : true);
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    public KeyguardStatusBarViewModel(CoroutineScope coroutineScope, DesktopInteractor desktopInteractor, SceneInteractor sceneInteractor, KeyguardInteractor keyguardInteractor, KeyguardStatusBarInteractor keyguardStatusBarInteractor, ShadeStatusBarComponentsInteractor shadeStatusBarComponentsInteractor, ShadeDarkIconInteractor shadeDarkIconInteractor, HomeStatusBarIconBlockListInteractor homeStatusBarIconBlockListInteractor) {
        super(2, null, true);
        this.statusBarIconBlockListInteractor = homeStatusBarIconBlockListInteractor;
        this.isVisible = FlowKt.stateIn(FlowKt.combine(desktopInteractor.getUseDesktopStatusBar(), sceneInteractor.getCurrentScene(), sceneInteractor.getCurrentOverlays(), keyguardInteractor.isDozing(), new AnonymousClass1(5, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(SharingStarted.Companion, 0L, 3), Boolean.FALSE);
        this.isAreaDark$delegate = hydratedStateOf(shadeDarkIconInteractor.isShadeAreaDark(), "areaDark", AnonymousClass2.INSTANCE);
        Flow flowTransformLatest = FlowKt.transformLatest(shadeStatusBarComponentsInteractor.getSystemStatusEventAnimationInteractor(), new KeyguardStatusBarViewModel$special$$inlined$flatMapLatest$1(3, null));
        this.systemEventAnimationState = flowTransformLatest;
        StateFlow disableFlags = shadeStatusBarComponentsInteractor.getDisableFlags();
        KeyguardStatusBarViewModel$special$$inlined$map$1 keyguardStatusBarViewModel$special$$inlined$map$1 = new KeyguardStatusBarViewModel$special$$inlined$map$1();
        keyguardStatusBarViewModel$special$$inlined$map$1.$this_unsafeTransform$inlined = disableFlags;
        VarHandle.storeStoreFence();
        this.isSystemInfoVisible = keyguardStatusBarViewModel$special$$inlined$map$1;
        this.systemInfoCombinedVis$delegate = hydratedStateOf(FlowKt.distinctUntilChanged(FlowKt.combine(keyguardStatusBarViewModel$special$$inlined$map$1, flowTransformLatest, new KeyguardStatusBarViewModel$systemInfoCombinedVis$2(3, null))), "systemInfoCombinedVis", new SystemInfoCombinedVisibilityModel(new VisibilityModel(4, false), SystemEventAnimationState.Idle));
        this.isKeyguardUserSwitcherEnabled = keyguardStatusBarInteractor.isKeyguardUserSwitcherEnabled();
    }

    public final HomeStatusBarIconBlockListInteractor getStatusBarIconBlockListInteractor() {
        return this.statusBarIconBlockListInteractor;
    }

    public final SystemInfoCombinedVisibilityModel getSystemInfoCombinedVis() {
        return (SystemInfoCombinedVisibilityModel) this.systemInfoCombinedVis$delegate.getValue();
    }

    public final IsAreaDark isAreaDark() {
        return (IsAreaDark) this.isAreaDark$delegate.getValue();
    }

    public final Flow isKeyguardUserSwitcherEnabled() {
        return this.isKeyguardUserSwitcherEnabled;
    }

    public final StateFlow isVisible() {
        return this.isVisible;
    }
}
