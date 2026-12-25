package com.android.systemui.deviceentry.domain.interactor;

import com.android.compose.animation.scene.SceneKey;
import com.android.compose.animation.scene.UserActionResult;
import com.android.systemui.bouncer.domain.interactor.SimBouncerInteractor;
import com.android.systemui.power.domain.interactor.PowerInteractor;
import com.android.systemui.power.shared.model.WakefulnessModel;
import com.android.systemui.scene.domain.interactor.SceneInteractor;
import com.android.systemui.scene.shared.model.Overlays;
import com.android.systemui.scene.shared.model.Scenes;
import dagger.Lazy;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class RestrictedModeInteractor {
    private final StateFlow isActive;
    private final PowerInteractor powerInteractor;
    private final Lazy sceneInteractor;
    private final Lazy simBouncerInteractor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.deviceentry.domain.interactor.RestrictedModeInteractor$filteredUserActions$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function3 {
        /* synthetic */ Object L$0;
        /* synthetic */ boolean Z$0;
        int label;

        public AnonymousClass1(Continuation continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            AnonymousClass1 anonymousClass1 = RestrictedModeInteractor.this.new AnonymousClass1((Continuation) obj3);
            anonymousClass1.Z$0 = zBooleanValue;
            anonymousClass1.L$0 = (Map) obj2;
            return anonymousClass1.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z = this.Z$0;
            Map map = (Map) this.L$0;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            if (!z) {
                return map;
            }
            RestrictedModeInteractor restrictedModeInteractor = RestrictedModeInteractor.this;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : map.entrySet()) {
                UserActionResult userActionResult = (UserActionResult) entry.getValue();
                if (!(userActionResult instanceof UserActionResult.HideOverlay) || !Intrinsics.areEqual(((UserActionResult.HideOverlay) userActionResult).getOverlay(), Overlays.Bouncer) || !Intrinsics.areEqual(((SceneInteractor) restrictedModeInteractor.sceneInteractor.get()).getTransitionState().getCurrentScene(), Scenes.Lockscreen)) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            return linkedHashMap;
        }
    }

    public RestrictedModeInteractor(Lazy lazy, Lazy lazy2, PowerInteractor powerInteractor) {
        this.simBouncerInteractor = lazy;
        this.sceneInteractor = lazy2;
        this.powerInteractor = powerInteractor;
        this.isActive = ((SimBouncerInteractor) lazy.get()).isAnySimSecure();
    }

    public final Flow filteredUserActions(Flow flow) {
        return FlowKt.combine(this.isActive, flow, new AnonymousClass1(null));
    }

    public final StateFlow isActive() {
        return this.isActive;
    }

    public final void modifyOverlaysOnSceneChange(SceneKey sceneKey) {
        if (((Boolean) this.isActive.getValue()).booleanValue()) {
            if (Intrinsics.areEqual(sceneKey, Scenes.Lockscreen) && ((WakefulnessModel) this.powerInteractor.getDetailedWakefulness().getValue()).isAwake()) {
                ((SceneInteractor) this.sceneInteractor.get()).showOverlay(Overlays.Bouncer, "RestrictedMode active", null);
            } else if (Intrinsics.areEqual(sceneKey, Scenes.Occluded) || Intrinsics.areEqual(sceneKey, Scenes.Dream) || ((WakefulnessModel) this.powerInteractor.getDetailedWakefulness().getValue()).isAsleep()) {
                ((SceneInteractor) this.sceneInteractor.get()).hideOverlay(Overlays.Bouncer, "dreaming or occluded, hiding bouncer", null);
            }
        }
    }
}
