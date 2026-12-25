package com.android.systemui.scene.domain.interactor;

import _COROUTINE.CoroutineDebuggingKt$$ExternalSyntheticOutline0;
import android.util.IndentingPrintWriter;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import com.android.app.tracing.coroutines.flow.FlowExtKt;
import com.android.compose.animation.scene.ContentKey;
import com.android.compose.animation.scene.OverlayKey;
import com.android.compose.animation.scene.SceneKey;
import com.android.compose.animation.scene.TransitionKey;
import com.android.compose.animation.scene.content.state.TransitionState;
import com.android.mechanics.impl.Computations$$ExternalSyntheticBUOutline0;
import com.android.systemui.authentication.domain.interactor.AuthenticationInteractor;
import com.android.systemui.authentication.shared.model.AuthenticationMethodModel;
import com.android.systemui.deviceentry.domain.interactor.DeviceUnlockedInteractor;
import com.android.systemui.deviceentry.domain.interactor.RestrictedModeInteractor;
import com.android.systemui.deviceentry.shared.model.DeviceUnlockStatus;
import com.android.systemui.keyguard.domain.interactor.KeyguardEnabledInteractor;
import com.android.systemui.keyguard.domain.interactor.scenetransition.LockscreenSceneTransitionInteractor;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.log.table.Diffable;
import com.android.systemui.log.table.TableLogBuffer;
import com.android.systemui.log.table.TableRowLogger;
import com.android.systemui.scene.data.repository.SceneContainerRepository;
import com.android.systemui.scene.domain.resolver.SceneResolver;
import com.android.systemui.scene.shared.logger.SceneLogger;
import com.android.systemui.scene.shared.model.Overlays;
import com.android.systemui.scene.shared.model.Scenes;
import com.android.systemui.shade.domain.interactor.ShadeModeInteractor;
import com.android.systemui.statusbar.disableflags.shared.model.DisableFlagsModel;
import com.android.systemui.util.DumpUtilsKt;
import com.android.systemui.util.kotlin.FlowKt;
import com.android.systemui.util.kotlin.WithPrev;
import com.oplus.flexibleactivity.FlexibleActivityTransitionHandler;
import dagger.Lazy;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import kotlin.Deprecated;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.collections.SetsKt___SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.JobSupport$$ExternalSyntheticBUOutline0;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class SceneInteractor {
    private final List<ContentKey> allContentKeys;
    private final CoroutineScope applicationScope;
    private final Lazy authenticationInteractor;
    private final StateFlow currentOverlays;
    private final StateFlow currentScene;
    private final Lazy deviceUnlockedInteractor;
    private final DisabledContentInteractor disabledContentInteractor;
    private final StateFlow isRemoteUserInteractionOngoing;
    private final StateFlow isSceneContainerUserInputOngoing;
    private final StateFlow isTransitionUserInputOngoing;
    private final State isVisible$delegate;
    private final StateFlow isVisibleFlow;
    private final Lazy keyguardEnabledInteractor;
    private final Lazy lockscreenSceneTransitionInteractor;
    private final SceneLogger logger;
    private IsVisibleWithLoggingReason previouslyLoggedIsVisible;
    private final SceneContainerRepository repository;
    private final Lazy restrictedModeInteractor;
    private final Lazy sceneFamilyResolvers;
    private final ShadeModeInteractor shadeModeInteractor;
    private final StateFlow topmostContent;
    private final StateFlow transitionStateFlow;
    private final StateFlow transitioningTo;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class DiffableOverlayKeys implements Diffable {
        private final Set<OverlayKey> keys;

        public DiffableOverlayKeys(Set<OverlayKey> set) {
            this.keys = set;
        }

        @Override // com.android.systemui.log.table.Diffable
        public void logDiffs(DiffableOverlayKeys diffableOverlayKeys, TableRowLogger tableRowLogger) {
            tableRowLogger.logChange("currentOverlays", CollectionsKt___CollectionsKt.joinToString$default(this.keys, null, null, null, new SceneInteractor$$ExternalSyntheticLambda0(1), 31));
        }

        @Override // com.android.systemui.log.table.Diffable
        public /* bridge */ /* synthetic */ void logFull(TableRowLogger tableRowLogger) {
            super.logFull(tableRowLogger);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class DiffableSceneKey implements Diffable {
        private final SceneKey key;

        public DiffableSceneKey(SceneKey sceneKey) {
            this.key = sceneKey;
        }

        @Override // com.android.systemui.log.table.Diffable
        public void logDiffs(DiffableSceneKey diffableSceneKey, TableRowLogger tableRowLogger) {
            tableRowLogger.logChange("currentScene", this.key.getDebugName());
        }

        @Override // com.android.systemui.log.table.Diffable
        public /* bridge */ /* synthetic */ void logFull(TableRowLogger tableRowLogger) {
            super.logFull(tableRowLogger);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public interface Event {

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* loaded from: classes6.dex */
        public final class IdleSceneEnteredComposition implements Event {
            private final SceneKey scene;

            public IdleSceneEnteredComposition(SceneKey sceneKey) {
                this.scene = sceneKey;
            }

            public final SceneKey component1() {
                return this.scene;
            }

            public final IdleSceneEnteredComposition copy(SceneKey sceneKey) {
                return new IdleSceneEnteredComposition(sceneKey);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof IdleSceneEnteredComposition) && Intrinsics.areEqual(this.scene, ((IdleSceneEnteredComposition) obj).scene);
            }

            public final SceneKey getScene() {
                return this.scene;
            }

            public final int hashCode() {
                return this.scene.hashCode();
            }

            public String toString() {
                return "IdleSceneEnteredComposition(scene=" + this.scene + ")";
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class IdleSceneExitedComposition implements Event {
            private final SceneKey scene;

            public IdleSceneExitedComposition(SceneKey sceneKey) {
                this.scene = sceneKey;
            }

            public final SceneKey component1() {
                return this.scene;
            }

            public final IdleSceneExitedComposition copy(SceneKey sceneKey) {
                return new IdleSceneExitedComposition(sceneKey);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof IdleSceneExitedComposition) && Intrinsics.areEqual(this.scene, ((IdleSceneExitedComposition) obj).scene);
            }

            public final SceneKey getScene() {
                return this.scene;
            }

            public final int hashCode() {
                return this.scene.hashCode();
            }

            public String toString() {
                return "IdleSceneExitedComposition(scene=" + this.scene + ")";
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* loaded from: classes6.dex */
        public final class RemoteUserInputStart implements Event {
            private final String loggingReason;

            public RemoteUserInputStart(String str) {
                this.loggingReason = str;
            }

            public final String component1() {
                return this.loggingReason;
            }

            public final RemoteUserInputStart copy(String str) {
                return new RemoteUserInputStart(str);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof RemoteUserInputStart) && Intrinsics.areEqual(this.loggingReason, ((RemoteUserInputStart) obj).loggingReason);
            }

            public final String getLoggingReason() {
                return this.loggingReason;
            }

            public final int hashCode() {
                return this.loggingReason.hashCode();
            }

            public String toString() {
                return Bundler$$ExternalSyntheticOutline0.m("RemoteUserInputStart(loggingReason=", this.loggingReason, ")");
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* loaded from: classes6.dex */
        public final class SceneContainerUserInputStart implements Event {
            public static final SceneContainerUserInputStart INSTANCE = new SceneContainerUserInputStart();

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof SceneContainerUserInputStart);
            }

            public final int hashCode() {
                return -1844836895;
            }

            public String toString() {
                return "SceneContainerUserInputStart";
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* loaded from: classes6.dex */
        public final class TransitionAnimationCancel implements Event {
            public static final TransitionAnimationCancel INSTANCE = new TransitionAnimationCancel();

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof TransitionAnimationCancel);
            }

            public final int hashCode() {
                return -547752608;
            }

            public String toString() {
                return "TransitionAnimationCancel";
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* loaded from: classes6.dex */
        public final class TransitionAnimationEnd implements Event {
            public static final TransitionAnimationEnd INSTANCE = new TransitionAnimationEnd();

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof TransitionAnimationEnd);
            }

            public final int hashCode() {
                return 1785961397;
            }

            public String toString() {
                return "TransitionAnimationEnd";
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* loaded from: classes6.dex */
        public final class TransitionAnimationStart implements Event {
            public static final TransitionAnimationStart INSTANCE = new TransitionAnimationStart();

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof TransitionAnimationStart);
            }

            public final int hashCode() {
                return -1664907076;
            }

            public String toString() {
                return "TransitionAnimationStart";
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* loaded from: classes6.dex */
        public final class UserInputEnd implements Event {
            public static final UserInputEnd INSTANCE = new UserInputEnd();

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof UserInputEnd);
            }

            public final int hashCode() {
                return 253961189;
            }

            public String toString() {
                return "UserInputEnd";
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class IsVisibleWithLoggingReason {
        private final String loggingReason;
        public final boolean value;

        public IsVisibleWithLoggingReason(boolean z, String str) {
            this.value = z;
            this.loggingReason = str;
        }

        public final String component2() {
            return this.loggingReason;
        }

        public final IsVisibleWithLoggingReason copy(boolean z, String str) {
            return new IsVisibleWithLoggingReason(z, str);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof IsVisibleWithLoggingReason)) {
                return false;
            }
            IsVisibleWithLoggingReason isVisibleWithLoggingReason = (IsVisibleWithLoggingReason) obj;
            return this.value == isVisibleWithLoggingReason.value && Intrinsics.areEqual(this.loggingReason, isVisibleWithLoggingReason.loggingReason);
        }

        public final String getLoggingReason() {
            return this.loggingReason;
        }

        public final boolean getValue() {
            return this.value;
        }

        public final int hashCode() {
            return this.loggingReason.hashCode() + (Boolean.hashCode(this.value) * 31);
        }

        public String toString() {
            return "IsVisibleWithLoggingReason(value=" + this.value + ", loggingReason=" + this.loggingReason + ")";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.scene.domain.interactor.SceneInteractor$hydrateTableLogBuffer$2, reason: invalid class name */
    /* loaded from: classes6.dex */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ TableLogBuffer $tableLogBuffer;
        private /* synthetic */ Object L$0;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.scene.domain.interactor.SceneInteractor$hydrateTableLogBuffer$2$1, reason: invalid class name */
        final class AnonymousClass1 extends SuspendLambda implements Function2 {
            final /* synthetic */ TableLogBuffer $tableLogBuffer;
            int label;
            final /* synthetic */ SceneInteractor this$0;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.android.systemui.scene.domain.interactor.SceneInteractor$hydrateTableLogBuffer$2$1$2, reason: invalid class name and collision with other inner class name */
            public final class C03922 implements FlowCollector {
                public final /* synthetic */ int $r8$classId;
                public /* synthetic */ TableLogBuffer $tableLogBuffer;

                public /* synthetic */ C03922(int i) {
                    this.$r8$classId = i;
                }

                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    switch (this.$r8$classId) {
                        case 0:
                            WithPrev withPrev = (WithPrev) obj;
                            this.$tableLogBuffer.logDiffs("", (DiffableSceneKey) withPrev.previousValue, (DiffableSceneKey) withPrev.newValue);
                            break;
                        default:
                            WithPrev withPrev2 = (WithPrev) obj;
                            this.$tableLogBuffer.logDiffs("", (DiffableOverlayKeys) withPrev2.previousValue, (DiffableOverlayKeys) withPrev2.newValue);
                            break;
                    }
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(SceneInteractor sceneInteractor, TableLogBuffer tableLogBuffer, Continuation continuation) {
                super(2, continuation);
                this.this$0 = sceneInteractor;
                this.$tableLogBuffer = tableLogBuffer;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass1(this.this$0, this.$tableLogBuffer, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                int i2 = 1;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    StateFlow currentScene = this.this$0.getCurrentScene();
                    SceneInteractor$special$$inlined$map$1 sceneInteractor$special$$inlined$map$1 = new SceneInteractor$special$$inlined$map$1(i2);
                    sceneInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = currentScene;
                    VarHandle.storeStoreFence();
                    Flow flowPairwise = FlowKt.pairwise(sceneInteractor$special$$inlined$map$1);
                    TableLogBuffer tableLogBuffer = this.$tableLogBuffer;
                    C03922 c03922 = new C03922(0);
                    c03922.$tableLogBuffer = tableLogBuffer;
                    VarHandle.storeStoreFence();
                    this.label = 1;
                    if (flowPairwise.collect(c03922, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.scene.domain.interactor.SceneInteractor$hydrateTableLogBuffer$2$2, reason: invalid class name and collision with other inner class name */
        final class C03932 extends SuspendLambda implements Function2 {
            final /* synthetic */ TableLogBuffer $tableLogBuffer;
            int label;
            final /* synthetic */ SceneInteractor this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C03932(SceneInteractor sceneInteractor, TableLogBuffer tableLogBuffer, Continuation continuation) {
                super(2, continuation);
                this.this$0 = sceneInteractor;
                this.$tableLogBuffer = tableLogBuffer;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C03932(this.this$0, this.$tableLogBuffer, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C03932) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                int i2 = 1;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    SceneInteractor sceneInteractor = this.this$0;
                    SceneInteractor$$ExternalSyntheticLambda1 sceneInteractor$$ExternalSyntheticLambda1 = new SceneInteractor$$ExternalSyntheticLambda1(4);
                    sceneInteractor$$ExternalSyntheticLambda1.f$0 = sceneInteractor;
                    VarHandle.storeStoreFence();
                    Flow flowSnapshotFlow = SnapshotStateKt.snapshotFlow(sceneInteractor$$ExternalSyntheticLambda1);
                    SceneInteractor$transitionProgress$lambda$7$$inlined$map$1 sceneInteractor$transitionProgress$lambda$7$$inlined$map$1 = new SceneInteractor$transitionProgress$lambda$7$$inlined$map$1(i2);
                    sceneInteractor$transitionProgress$lambda$7$$inlined$map$1.$this_unsafeTransform$inlined = flowSnapshotFlow;
                    VarHandle.storeStoreFence();
                    Flow flowPairwise = FlowKt.pairwise(sceneInteractor$transitionProgress$lambda$7$$inlined$map$1);
                    TableLogBuffer tableLogBuffer = this.$tableLogBuffer;
                    AnonymousClass1.C03922 c03922 = new AnonymousClass1.C03922(i2);
                    c03922.$tableLogBuffer = tableLogBuffer;
                    VarHandle.storeStoreFence();
                    this.label = 1;
                    if (flowPairwise.collect(c03922, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(TableLogBuffer tableLogBuffer, Continuation continuation) {
            super(2, continuation);
            this.$tableLogBuffer = tableLogBuffer;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = SceneInteractor.this.new AnonymousClass2(this.$tableLogBuffer, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass1(SceneInteractor.this, this.$tableLogBuffer, null), 3);
            return BuildersKt.launch$default(coroutineScope, null, null, new C03932(SceneInteractor.this, this.$tableLogBuffer, null), 3);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.scene.domain.interactor.SceneInteractor$resolveSceneFamily$1, reason: invalid class name */
    /* loaded from: classes6.dex */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ SceneKey $sceneKey;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(SceneKey sceneKey, Continuation continuation) {
            super(2, continuation);
            this.$sceneKey = sceneKey;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = SceneInteractor.this.new AnonymousClass1(this.$sceneKey, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((FlowCollector) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            FlowCollector flowCollector = (FlowCollector) this.L$0;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Flow flowResolveSceneFamilyOrNull = SceneInteractor.this.resolveSceneFamilyOrNull(this.$sceneKey);
                if (flowResolveSceneFamilyOrNull == null) {
                    flowResolveSceneFamilyOrNull = kotlinx.coroutines.flow.FlowKt.flowOf(this.$sceneKey);
                }
                this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
                this.label = 1;
                if (kotlinx.coroutines.flow.FlowKt.emitAll(flowCollector, flowResolveSceneFamilyOrNull, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    public static boolean $r8$lambda$D_krOZMZRKyhU6LmHxND4UgagXk(SceneInteractor sceneInteractor) {
        IsVisibleWithLoggingReason isVisibleWithLoggingReason = sceneInteractor.isVisibleWithLoggingReason();
        if (!isVisibleWithLoggingReason.equals(sceneInteractor.previouslyLoggedIsVisible)) {
            IsVisibleWithLoggingReason isVisibleWithLoggingReason2 = sceneInteractor.previouslyLoggedIsVisible;
            if (isVisibleWithLoggingReason2 == null || isVisibleWithLoggingReason.getValue() != isVisibleWithLoggingReason2.getValue()) {
                SceneLogger sceneLogger = sceneInteractor.logger;
                IsVisibleWithLoggingReason isVisibleWithLoggingReason3 = sceneInteractor.previouslyLoggedIsVisible;
                sceneLogger.logVisibilityChange(isVisibleWithLoggingReason3 != null ? isVisibleWithLoggingReason3.getValue() : true, isVisibleWithLoggingReason.getValue(), isVisibleWithLoggingReason.getLoggingReason());
            } else {
                sceneInteractor.logger.logVisibilityRejection(isVisibleWithLoggingReason.getValue(), isVisibleWithLoggingReason.getLoggingReason());
            }
            sceneInteractor.previouslyLoggedIsVisible = isVisibleWithLoggingReason;
        }
        return isVisibleWithLoggingReason.getValue();
    }

    public SceneInteractor(CoroutineScope coroutineScope, SceneContainerRepository sceneContainerRepository, SceneLogger sceneLogger, Lazy lazy, Lazy lazy2, Lazy lazy3, Lazy lazy4, DisabledContentInteractor disabledContentInteractor, ShadeModeInteractor shadeModeInteractor, Lazy lazy5, Lazy lazy6) {
        this.applicationScope = coroutineScope;
        this.repository = sceneContainerRepository;
        this.logger = sceneLogger;
        this.sceneFamilyResolvers = lazy;
        this.deviceUnlockedInteractor = lazy2;
        this.keyguardEnabledInteractor = lazy3;
        this.restrictedModeInteractor = lazy4;
        this.disabledContentInteractor = disabledContentInteractor;
        this.shadeModeInteractor = shadeModeInteractor;
        this.authenticationInteractor = lazy5;
        this.lockscreenSceneTransitionInteractor = lazy6;
        this.allContentKeys = sceneContainerRepository.getAllContentKeys();
        StateFlow currentScene = sceneContainerRepository.getCurrentScene();
        this.currentScene = currentScene;
        StateFlow currentOverlays = sceneContainerRepository.getCurrentOverlays();
        this.currentOverlays = currentOverlays;
        Flow flowOnEach = kotlinx.coroutines.flow.FlowKt.onEach(sceneContainerRepository.getTransitionStateFlow(), new SceneInteractor$transitionStateFlow$1(this, null));
        SharingStarted.Companion companion = SharingStarted.Companion;
        StateFlow stateFlowStateInTraced = FlowExtKt.stateInTraced(flowOnEach, "transitionState", coroutineScope, companion.getEagerly(), sceneContainerRepository.getTransitionStateFlow().getValue());
        this.transitionStateFlow = stateFlowStateInTraced;
        int i = 0;
        SceneInteractor$special$$inlined$map$1 sceneInteractor$special$$inlined$map$1 = new SceneInteractor$special$$inlined$map$1(i);
        sceneInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = stateFlowStateInTraced;
        VarHandle.storeStoreFence();
        this.transitioningTo = FlowExtKt.stateInTraced(sceneInteractor$special$$inlined$map$1, "transitioningTo", coroutineScope, companion.getEagerly(), null);
        this.isTransitionUserInputOngoing = FlowExtKt.stateInTraced(kotlinx.coroutines.flow.FlowKt.transformLatest(stateFlowStateInTraced, new SceneInteractor$special$$inlined$flatMapLatest$1(3, null)), "isTransitionUserInputOngoing", coroutineScope, companion.getEagerly(), Boolean.FALSE);
        SceneInteractor$$ExternalSyntheticLambda1 sceneInteractor$$ExternalSyntheticLambda1 = new SceneInteractor$$ExternalSyntheticLambda1(i);
        sceneInteractor$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        this.isVisible$delegate = SnapshotStateKt.derivedStateOf(sceneInteractor$$ExternalSyntheticLambda1);
        SceneInteractor$$ExternalSyntheticLambda1 sceneInteractor$$ExternalSyntheticLambda12 = new SceneInteractor$$ExternalSyntheticLambda1(1);
        sceneInteractor$$ExternalSyntheticLambda12.f$0 = this;
        VarHandle.storeStoreFence();
        this.isVisibleFlow = FlowExtKt.stateInTraced(SnapshotStateKt.snapshotFlow(sceneInteractor$$ExternalSyntheticLambda12), FlexibleActivityTransitionHandler.ACTIVITY_VISIBLE, coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), Boolean.valueOf(isVisible()));
        SceneInteractor$$ExternalSyntheticLambda1 sceneInteractor$$ExternalSyntheticLambda13 = new SceneInteractor$$ExternalSyntheticLambda1(2);
        sceneInteractor$$ExternalSyntheticLambda13.f$0 = this;
        VarHandle.storeStoreFence();
        this.isRemoteUserInteractionOngoing = FlowExtKt.stateInTraced(SnapshotStateKt.snapshotFlow(sceneInteractor$$ExternalSyntheticLambda13), "isRemoteUserInteractorOngoing", coroutineScope, companion.getEagerly(), Boolean.valueOf(sceneContainerRepository.isRemoteUserInputOngoing()));
        SceneInteractor$$ExternalSyntheticLambda1 sceneInteractor$$ExternalSyntheticLambda14 = new SceneInteractor$$ExternalSyntheticLambda1(3);
        sceneInteractor$$ExternalSyntheticLambda14.f$0 = this;
        VarHandle.storeStoreFence();
        this.isSceneContainerUserInputOngoing = FlowExtKt.stateInTraced(SnapshotStateKt.snapshotFlow(sceneInteractor$$ExternalSyntheticLambda14), "isSceneContainerUserInputOngoing", coroutineScope, companion.getEagerly(), Boolean.valueOf(sceneContainerRepository.isSceneContainerUserInputOngoing()));
        this.topmostContent = FlowExtKt.stateInTraced(kotlinx.coroutines.flow.FlowKt.combine(currentScene, currentOverlays, new SceneInteractor$topmostContent$1(3, this, SceneInteractor.class, "determineTopmostContent", "determineTopmostContent(Lcom/android/compose/animation/scene/SceneKey;Ljava/util/Set;)Lcom/android/compose/animation/scene/ContentKey;", 4)), "topmostContent", coroutineScope, companion.getEagerly(), determineTopmostContent((SceneKey) currentScene.getValue(), (Set) currentOverlays.getValue()));
    }

    public static /* synthetic */ void changeScene$default(SceneInteractor sceneInteractor, SceneKey sceneKey, String str, TransitionKey transitionKey, KeyguardState keyguardState, boolean z, HideOverlayCommand hideOverlayCommand, int i) {
        if ((i & 4) != 0) {
            transitionKey = null;
        }
        if ((i & 8) != 0) {
            keyguardState = null;
        }
        if ((i & 16) != 0) {
            z = false;
        }
        if ((i & 32) != 0) {
            hideOverlayCommand = HideOverlayCommand.HideAll.INSTANCE;
        }
        sceneInteractor.changeScene(sceneKey, str, transitionKey, keyguardState, z, hideOverlayCommand);
    }

    @Deprecated
    public static /* synthetic */ void getCurrentOverlays$annotations() {
    }

    @Deprecated
    public static /* synthetic */ void getTopmostContent$annotations() {
    }

    @Deprecated
    public static /* synthetic */ void getTransitionStateFlow$annotations() {
    }

    public static /* synthetic */ boolean validateOverlayChange$default(SceneInteractor sceneInteractor, OverlayKey overlayKey, OverlayKey overlayKey2, String str, int i) {
        if ((i & 1) != 0) {
            overlayKey = null;
        }
        if ((i & 2) != 0) {
            overlayKey2 = null;
        }
        return sceneInteractor.validateOverlayChange(overlayKey, overlayKey2, str);
    }

    public final void changeScene(SceneKey sceneKey, String str, TransitionKey transitionKey, KeyguardState keyguardState, boolean z, HideOverlayCommand hideOverlayCommand) {
        StateFlow resolvedScene;
        SceneKey sceneKey2;
        if (keyguardState != null) {
            ((LockscreenSceneTransitionInteractor) this.lockscreenSceneTransitionInteractor.get()).setNextLockscreenTargetState(keyguardState);
        }
        SceneKey currentSceneAsState = getCurrentSceneAsState();
        SceneResolver sceneResolver = (SceneResolver) ((Map) this.sceneFamilyResolvers.get()).get(sceneKey);
        SceneKey sceneKey3 = (sceneResolver == null || (resolvedScene = sceneResolver.getResolvedScene()) == null || (sceneKey2 = (SceneKey) resolvedScene.getValue()) == null) ? sceneKey : sceneKey2;
        if (Intrinsics.areEqual(sceneKey3, currentSceneAsState) && z) {
            this.logger.logSceneChangeCancellation(sceneKey3, keyguardState);
            this.repository.freezeAndAnimateToCurrentState();
        }
        if (Intrinsics.areEqual(hideOverlayCommand, HideOverlayCommand.HideAll.INSTANCE)) {
            for (OverlayKey overlayKey : getTransitionState().getCurrentOverlays()) {
                hideOverlay(overlayKey, Bundler$$ExternalSyntheticOutline0.m("Hiding overlay ", overlayKey.getDebugName(), " due to scene change request"), null);
            }
        } else if (hideOverlayCommand instanceof HideOverlayCommand.HideSome) {
            for (OverlayKey overlayKey2 : ((HideOverlayCommand.HideSome) hideOverlayCommand).getOverlays()) {
                hideOverlay(overlayKey2, Bundler$$ExternalSyntheticOutline0.m("Hiding overlay ", overlayKey2.getDebugName(), " due to scene change request"), null);
            }
        } else if (!Intrinsics.areEqual(hideOverlayCommand, HideOverlayCommand.HideNone.INSTANCE)) {
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
            return;
        }
        ((RestrictedModeInteractor) this.restrictedModeInteractor.get()).modifyOverlaysOnSceneChange(sceneKey);
        if (validateSceneChange(currentSceneAsState, sceneKey3, str)) {
            this.logger.logSceneChanged(currentSceneAsState, sceneKey3, keyguardState, str, false);
            this.repository.changeScene(sceneKey3, transitionKey);
        }
    }

    public final ContentKey determineTopmostContent(SceneKey sceneKey, Set set) {
        ContentKey contentKeyPrevious;
        if (set.isEmpty()) {
            return sceneKey;
        }
        List<ContentKey> list = this.allContentKeys;
        ListIterator<ContentKey> listIterator = list.listIterator(list.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                contentKeyPrevious = null;
                break;
            }
            contentKeyPrevious = listIterator.previous();
            if (set.contains(contentKeyPrevious)) {
                break;
            }
        }
        if (contentKeyPrevious != null) {
            return contentKeyPrevious;
        }
        JobSupport$$ExternalSyntheticBUOutline0.m("Could not find unknown content ", set, " in allContentKeys ", this.allContentKeys);
        return null;
    }

    public final void dump(PrintWriter printWriter) {
        IndentingPrintWriter indentingPrintWriterAsIndenting = DumpUtilsKt.asIndenting(printWriter);
        IsVisibleWithLoggingReason isVisibleWithLoggingReason = isVisibleWithLoggingReason();
        DumpUtilsKt.println(indentingPrintWriterAsIndenting, FlexibleActivityTransitionHandler.ACTIVITY_VISIBLE, isVisibleWithLoggingReason.getValue() + " (reason=\"" + isVisibleWithLoggingReason.getLoggingReason() + "\")");
        DumpUtilsKt.println(indentingPrintWriterAsIndenting, "currentScene", getTransitionState().getCurrentScene().getDebugName());
        DumpUtilsKt.println(indentingPrintWriterAsIndenting, "currentOverlays", CollectionsKt___CollectionsKt.joinToString$default(getTransitionState().getCurrentOverlays(), null, null, null, new SceneInteractor$$ExternalSyntheticLambda0(0), 31));
    }

    public final Flow filteredUserActions(Flow flow) {
        return ((RestrictedModeInteractor) this.restrictedModeInteractor.get()).filteredUserActions(this.disabledContentInteractor.filteredUserActions(flow));
    }

    public final List<ContentKey> getAllContentKeys() {
        return this.allContentKeys;
    }

    public final StateFlow getCurrentOverlays() {
        return this.currentOverlays;
    }

    public final StateFlow getCurrentScene() {
        return this.currentScene;
    }

    public final SceneKey getCurrentSceneAsState() {
        return getTransitionState().getCurrentScene();
    }

    public final StateFlow getTopmostContent() {
        return this.topmostContent;
    }

    public final TransitionState getTransitionState() {
        return this.repository.getTransitionState();
    }

    public final StateFlow getTransitionStateFlow() {
        return this.transitionStateFlow;
    }

    public final StateFlow getTransitioningTo() {
        return this.transitioningTo;
    }

    public final void handleEvent(Event event) {
        this.logger.logEvent(event);
        if (event instanceof Event.RemoteUserInputStart) {
            this.logger.logRemoteUserInputStarted(((Event.RemoteUserInputStart) event).getLoggingReason());
            this.repository.setRemoteUserInputOngoing(true);
            return;
        }
        if (Intrinsics.areEqual(event, Event.SceneContainerUserInputStart.INSTANCE)) {
            this.logger.logUserInputFinished(getTransitionState());
            this.repository.setSceneContainerUserInputOngoing(true);
            return;
        }
        if (Intrinsics.areEqual(event, Event.UserInputEnd.INSTANCE)) {
            this.repository.setRemoteUserInputOngoing(false);
            this.repository.setSceneContainerUserInputOngoing(false);
            return;
        }
        if (Intrinsics.areEqual(event, Event.TransitionAnimationStart.INSTANCE)) {
            SceneContainerRepository sceneContainerRepository = this.repository;
            int activeTransitionAnimationCount = sceneContainerRepository.getActiveTransitionAnimationCount();
            sceneContainerRepository.setActiveTransitionAnimationCount(activeTransitionAnimationCount + 1);
            if (activeTransitionAnimationCount < 10) {
                return;
            }
            Path$$ExternalSyntheticBUOutline0.m$1("Number of active transition animations is too high. Something must be calling onTransitionAnimationStart too many times!");
            return;
        }
        if (Intrinsics.areEqual(event, Event.TransitionAnimationEnd.INSTANCE) || Intrinsics.areEqual(event, Event.TransitionAnimationCancel.INSTANCE)) {
            SceneContainerRepository sceneContainerRepository2 = this.repository;
            int activeTransitionAnimationCount2 = sceneContainerRepository2.getActiveTransitionAnimationCount();
            sceneContainerRepository2.setActiveTransitionAnimationCount(activeTransitionAnimationCount2 - 1);
            if (activeTransitionAnimationCount2 >= 0) {
                return;
            }
            Path$$ExternalSyntheticBUOutline0.m$1("Number of active transition animations is negative. Something must be calling onTransitionAnimationEnd or onTransitionAnimationCancelled too many times!");
            return;
        }
        if (event instanceof Event.IdleSceneEnteredComposition) {
            this.repository.setComposedIdleScene(((Event.IdleSceneEnteredComposition) event).getScene());
        } else if (!(event instanceof Event.IdleSceneExitedComposition)) {
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
        } else if (Intrinsics.areEqual(this.repository.getComposedIdleScene(), ((Event.IdleSceneExitedComposition) event).getScene())) {
            this.repository.setComposedIdleScene(null);
        }
    }

    public final void hideOverlay(OverlayKey overlayKey, String str, TransitionKey transitionKey) {
        if (validateOverlayChange$default(this, overlayKey, null, str, 2)) {
            SceneLogger.logOverlayChangeRequested$default(this.logger, overlayKey, null, str, 2);
            this.repository.hideOverlay(overlayKey, transitionKey);
        }
    }

    public final Object hydrateTableLogBuffer(TableLogBuffer tableLogBuffer, Continuation continuation) {
        Object objCoroutineScope = CoroutineScopeKt.coroutineScope(new AnonymousClass2(tableLogBuffer, null), continuation);
        return objCoroutineScope == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCoroutineScope : Unit.INSTANCE;
    }

    public final void instantlyHideOverlay(OverlayKey overlayKey, String str) {
        if (validateOverlayChange$default(this, overlayKey, null, str, 2)) {
            SceneLogger.logOverlayChangeRequested$default(this.logger, overlayKey, null, str, 2);
            this.repository.instantlyTransitionTo(null, SetsKt___SetsKt.minus(getTransitionState().getCurrentOverlays(), overlayKey));
        }
    }

    public final void instantlyShowOverlay(OverlayKey overlayKey, String str) {
        if (validateOverlayChange$default(this, null, overlayKey, str, 1)) {
            SceneLogger.logOverlayChangeRequested$default(this.logger, null, overlayKey, str, 1);
            this.repository.instantlyTransitionTo(null, SetsKt___SetsKt.plus(getTransitionState().getCurrentOverlays(), overlayKey));
        }
    }

    public final StateFlow isRemoteUserInteractionOngoing() {
        return this.isRemoteUserInteractionOngoing;
    }

    public final StateFlow isSceneContainerUserInputOngoing() {
        return this.isSceneContainerUserInputOngoing;
    }

    public final StateFlow isTransitionUserInputOngoing() {
        return this.isTransitionUserInputOngoing;
    }

    public final boolean isVisible() {
        return ((Boolean) this.isVisible$delegate.getValue()).booleanValue();
    }

    public final StateFlow isVisibleFlow() {
        return this.isVisibleFlow;
    }

    public final IsVisibleWithLoggingReason isVisibleWithLoggingReason() {
        if (!this.repository.isDeviceProvisioned() && this.repository.isDeviceUnlocked()) {
            return new IsVisibleWithLoggingReason(false, "device unlocked and not provisioned");
        }
        TransitionState transitionState = getTransitionState();
        SceneKey sceneKey = Scenes.Communal;
        if (transitionState.isTransitioningFromOrTo(sceneKey) || getTransitionState().isIdle(sceneKey)) {
            return new IsVisibleWithLoggingReason(true, "on or transitioning to/from communal");
        }
        if (this.repository.isSurfaceBehindAnimating()) {
            return new IsVisibleWithLoggingReason(true, "animating surface behind");
        }
        if (this.repository.isHeadsUpVisible()) {
            return new IsVisibleWithLoggingReason(true, "showing a HUN");
        }
        if (this.repository.isAlternateBouncerVisible()) {
            return new IsVisibleWithLoggingReason(true, "showing alternate bouncer");
        }
        if (this.repository.isRemoteUserInputOngoing()) {
            return new IsVisibleWithLoggingReason(true, "remote user input ongoing");
        }
        if (this.repository.getActiveTransitionAnimationCount() > 0) {
            return new IsVisibleWithLoggingReason(true, "active transition animation");
        }
        TransitionState transitionState2 = getTransitionState();
        if (!(transitionState2 instanceof TransitionState.Idle)) {
            if (transitionState2 instanceof TransitionState.Transition) {
                return new IsVisibleWithLoggingReason(true, "in transition");
            }
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
            return null;
        }
        SceneKey currentScene = getTransitionState().getCurrentScene();
        if (Intrinsics.areEqual(currentScene, Scenes.Lockscreen) || Intrinsics.areEqual(currentScene, Scenes.QuickSettings) || Intrinsics.areEqual(currentScene, Scenes.Shade) || Intrinsics.areEqual(currentScene, sceneKey)) {
            return new IsVisibleWithLoggingReason(true, "scene has non-transparent content");
        }
        if (Intrinsics.areEqual(currentScene, Scenes.Gone) || Intrinsics.areEqual(currentScene, Scenes.Occluded) || Intrinsics.areEqual(currentScene, Scenes.Dream)) {
            return !getTransitionState().getCurrentOverlays().isEmpty() ? new IsVisibleWithLoggingReason(true, "overlay is shown") : Intrinsics.areEqual(getTransitionState().getCurrentScene(), Scenes.Occluded) ? new IsVisibleWithLoggingReason(false, "occluded") : new IsVisibleWithLoggingReason(false, "scene is Gone");
        }
        Computations$$ExternalSyntheticBUOutline0.m("Scene ", currentScene.getDebugName(), " needs to be added to a branch above!");
        return null;
    }

    public final void onIdleSceneEnteredComposition(SceneKey sceneKey) {
        handleEvent(new Event.IdleSceneEnteredComposition(sceneKey));
    }

    public final void onIdleSceneExitedComposition(SceneKey sceneKey) {
        handleEvent(new Event.IdleSceneExitedComposition(sceneKey));
    }

    public final void onRemoteUserInputStarted(String str) {
        handleEvent(new Event.RemoteUserInputStart(str));
    }

    public final void replaceOverlay(OverlayKey overlayKey, OverlayKey overlayKey2, String str, TransitionKey transitionKey) {
        if (validateOverlayChange(overlayKey, overlayKey2, str)) {
            this.logger.logOverlayChangeRequested(overlayKey, overlayKey2, str);
            this.repository.replaceOverlay(overlayKey, overlayKey2, transitionKey);
        }
    }

    public final Flow resolveSceneFamily(SceneKey sceneKey) {
        return kotlinx.coroutines.flow.FlowKt.flow(new AnonymousClass1(sceneKey, null));
    }

    public final StateFlow resolveSceneFamilyOrNull(SceneKey sceneKey) {
        SceneResolver sceneResolver = (SceneResolver) ((Map) this.sceneFamilyResolvers.get()).get(sceneKey);
        if (sceneResolver != null) {
            return sceneResolver.getResolvedScene();
        }
        return null;
    }

    public final void setTransitionState(Flow flow) {
        this.repository.setTransitionState(flow);
    }

    public final void showOverlay(OverlayKey overlayKey, String str, TransitionKey transitionKey) {
        if (validateOverlayChange$default(this, null, overlayKey, str, 1)) {
            SceneLogger.logOverlayChangeRequested$default(this.logger, null, overlayKey, str, 1);
            this.repository.showOverlay(overlayKey, transitionKey);
        }
    }

    public final void snapToGoneForUnlockedPowerLaunchGesture(String str, HideOverlayCommand hideOverlayCommand, KeyguardState keyguardState) {
        snapToScene(Scenes.Gone, str, hideOverlayCommand, keyguardState, true);
    }

    public final void snapToScene(SceneKey sceneKey, String str, HideOverlayCommand hideOverlayCommand, KeyguardState keyguardState, boolean z) {
        StateFlow resolvedScene;
        SceneKey sceneKey2;
        if (keyguardState != null) {
            ((LockscreenSceneTransitionInteractor) this.lockscreenSceneTransitionInteractor.get()).setNextLockscreenTargetState(keyguardState);
        }
        SceneKey currentSceneAsState = getCurrentSceneAsState();
        SceneResolver sceneResolver = (SceneResolver) ((Map) this.sceneFamilyResolvers.get()).get(sceneKey);
        SceneKey sceneKey3 = (sceneResolver == null || (resolvedScene = sceneResolver.getResolvedScene()) == null || (sceneKey2 = (SceneKey) resolvedScene.getValue()) == null) ? sceneKey : sceneKey2;
        Set<OverlayKey> setMinus = null;
        if (z || validateSceneChange(currentSceneAsState, sceneKey3, str)) {
            this.logger.logSceneChanged(currentSceneAsState, sceneKey3, keyguardState, Bundler$$ExternalSyntheticOutline0.m(str, z ? " - skipped validation" : ""), true);
            if (Intrinsics.areEqual(hideOverlayCommand, HideOverlayCommand.HideAll.INSTANCE)) {
                setMinus = SetsKt__SetsKt.emptySet();
            } else if (!Intrinsics.areEqual(hideOverlayCommand, HideOverlayCommand.HideNone.INSTANCE)) {
                if (!(hideOverlayCommand instanceof HideOverlayCommand.HideSome)) {
                    LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                    return;
                }
                setMinus = SetsKt___SetsKt.minus((Set) getTransitionState().getCurrentOverlays(), (Iterable) CollectionsKt___CollectionsKt.toSet(((HideOverlayCommand.HideSome) hideOverlayCommand).getOverlays()));
            }
            this.repository.instantlyTransitionTo(sceneKey3, setMinus);
            return;
        }
        if (Intrinsics.areEqual(hideOverlayCommand, HideOverlayCommand.HideAll.INSTANCE)) {
            this.repository.instantlyTransitionTo(null, SetsKt__SetsKt.emptySet());
        } else {
            if (Intrinsics.areEqual(hideOverlayCommand, HideOverlayCommand.HideNone.INSTANCE)) {
                return;
            }
            if (hideOverlayCommand instanceof HideOverlayCommand.HideSome) {
                this.repository.instantlyTransitionTo(null, SetsKt___SetsKt.minus((Set) getTransitionState().getCurrentOverlays(), (Iterable) CollectionsKt___CollectionsKt.toSet(((HideOverlayCommand.HideSome) hideOverlayCommand).getOverlays())));
            } else {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
            }
        }
    }

    public final void startTransitionImmediately(TransitionState.Transition transition) {
        this.repository.startTransitionImmediately(transition);
    }

    public final Flow transitionProgress(ContentKey contentKey) {
        return kotlinx.coroutines.flow.FlowKt.transformLatest(this.transitionStateFlow, new SceneInteractor$transitionProgress$$inlined$flatMapLatest$1(null, contentKey));
    }

    public final boolean validateOverlayChange(OverlayKey overlayKey, OverlayKey overlayKey2, String str) {
        if (overlayKey == null && overlayKey2 == null) {
            JobSupport$$ExternalSyntheticBUOutline0.m("No overlay key provided for requested change. Current transition state is ", getTransitionState(), ". Logging reason for overlay change was: ", str);
            return false;
        }
        if (!this.shadeModeInteractor.isDualShade() && (Intrinsics.areEqual(overlayKey2, Overlays.NotificationsShade) || Intrinsics.areEqual(overlayKey2, Overlays.QuickSettingsShade))) {
            Path$$ExternalSyntheticBUOutline0.m((Object) Bundler$$ExternalSyntheticOutline0.m("Can't show overlay ", overlayKey2 != null ? overlayKey2.getDebugName() : null, " when dual shade is off!"));
            return false;
        }
        if (overlayKey2 != null) {
            DisabledContentInteractor disabledContentInteractor = this.disabledContentInteractor;
            if (disabledContentInteractor.isDisabled(overlayKey2, (DisableFlagsModel) disabledContentInteractor.shadeStatusBarComponentsInteractor.getDisableFlags().getValue())) {
                this.logger.logContentChangeRejection(overlayKey, overlayKey2, str, Bundler$$ExternalSyntheticOutline0.m(overlayKey2.getDebugName(), " is currently disabled"));
                return false;
            }
        }
        if (overlayKey2 != null && overlayKey != null && overlayKey2.equals(overlayKey)) {
            this.logger.logContentChangeRejection(overlayKey, overlayKey2, str, CoroutineDebuggingKt$$ExternalSyntheticOutline0.m(overlayKey.getDebugName(), " is the same as ", overlayKey2.getDebugName()));
            return false;
        }
        if (overlayKey2 != null && !this.repository.getAllContentKeys().contains(overlayKey2)) {
            this.logger.logContentChangeRejection(overlayKey, overlayKey2, str, Bundler$$ExternalSyntheticOutline0.m(overlayKey2.getDebugName(), " is not in allContentKeys"));
            return false;
        }
        if (overlayKey != null && !getTransitionState().getCurrentOverlays().contains(overlayKey)) {
            this.logger.logContentChangeRejection(overlayKey, overlayKey2, str, Bundler$$ExternalSyntheticOutline0.m(overlayKey.getDebugName(), " is not a current overlay"));
            return false;
        }
        if (overlayKey2 != null && getTransitionState().getCurrentOverlays().contains(overlayKey2)) {
            this.logger.logContentChangeRejection(overlayKey, overlayKey2, str, Bundler$$ExternalSyntheticOutline0.m(overlayKey2.getDebugName(), " is already a current overlay"));
            return false;
        }
        if (!Intrinsics.areEqual(overlayKey2, Overlays.Bouncer) || !((DeviceUnlockedInteractor) this.deviceUnlockedInteractor.get()).isUnlocked()) {
            return true;
        }
        this.logger.logContentChangeRejection(overlayKey, overlayKey2, str, "Cannot show Bouncer when device already unlocked");
        return false;
    }

    public final boolean validateSceneChange(SceneKey sceneKey, SceneKey sceneKey2, String str) {
        if (this.shadeModeInteractor.isDualShade() && (Intrinsics.areEqual(sceneKey2, Scenes.Shade) || Intrinsics.areEqual(sceneKey2, Scenes.QuickSettings))) {
            Path$$ExternalSyntheticBUOutline0.m((Object) Bundler$$ExternalSyntheticOutline0.m("Can't change scene to ", sceneKey2.getDebugName(), " when dual shade is on!"));
            return false;
        }
        if (this.shadeModeInteractor.isSplitShade() && Intrinsics.areEqual(sceneKey2, Scenes.QuickSettings)) {
            Path$$ExternalSyntheticBUOutline0.m((Object) Bundler$$ExternalSyntheticOutline0.m("Can't change scene to ", sceneKey2.getDebugName(), " in split shade mode!"));
            return false;
        }
        if (Intrinsics.areEqual(sceneKey, sceneKey2)) {
            this.logger.logContentChangeRejection(sceneKey, sceneKey2, str, CoroutineDebuggingKt$$ExternalSyntheticOutline0.m(sceneKey.getDebugName(), " is the same as ", sceneKey2.getDebugName()));
            return false;
        }
        if (!this.repository.getAllContentKeys().contains(sceneKey2)) {
            this.logger.logContentChangeRejection(sceneKey, sceneKey2, str, Bundler$$ExternalSyntheticOutline0.m(sceneKey2.getDebugName(), " isn't present in allContentKeys"));
            return false;
        }
        DisabledContentInteractor disabledContentInteractor = this.disabledContentInteractor;
        if (disabledContentInteractor.isDisabled(sceneKey2, (DisableFlagsModel) disabledContentInteractor.shadeStatusBarComponentsInteractor.getDisableFlags().getValue())) {
            this.logger.logContentChangeRejection(sceneKey, sceneKey2, str, Bundler$$ExternalSyntheticOutline0.m(sceneKey2.getDebugName(), " is currently disabled"));
            return false;
        }
        TransitionState transitionState = getTransitionState();
        SceneKey sceneKey3 = Scenes.Gone;
        boolean zIsTransitioning$default = TransitionState.isTransitioning$default(transitionState, sceneKey3, null, 2);
        if (!Intrinsics.areEqual(sceneKey2, sceneKey3) || zIsTransitioning$default || ((DeviceUnlockStatus) ((DeviceUnlockedInteractor) this.deviceUnlockedInteractor.get()).getDeviceUnlockStatus().getValue()).isUnlocked || !((AuthenticationMethodModel) ((AuthenticationInteractor) this.authenticationInteractor.get()).getAuthenticationMethod().getValue()).isSecure || !((Boolean) ((KeyguardEnabledInteractor) this.keyguardEnabledInteractor.get()).isKeyguardEnabled().getValue()).booleanValue()) {
            return true;
        }
        JobSupport$$ExternalSyntheticBUOutline0.m("Cannot change to the Gone scene while the device is locked/secured and not currently transitioning from Gone. Current transition state is ", getTransitionState(), ". Logging reason for scene change was: ", str);
        return false;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public interface HideOverlayCommand {

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class HideAll implements HideOverlayCommand {
            public static final HideAll INSTANCE = new HideAll();

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof HideAll);
            }

            public final int hashCode() {
                return -276984573;
            }

            public String toString() {
                return "HideAll";
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* loaded from: classes6.dex */
        public final class HideNone implements HideOverlayCommand {
            public static final HideNone INSTANCE = new HideNone();

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof HideNone);
            }

            public final int hashCode() {
                return 3803158;
            }

            public String toString() {
                return "HideNone";
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* loaded from: classes6.dex */
        public final class HideSome implements HideOverlayCommand {
            private final List<OverlayKey> overlays;

            public HideSome(OverlayKey overlayKey) {
                this((List<OverlayKey>) CollectionsKt__CollectionsJVMKt.listOf(overlayKey));
            }

            public final List<OverlayKey> getOverlays() {
                return this.overlays;
            }

            public HideSome(List<OverlayKey> list) {
                this.overlays = list;
            }
        }
    }

    public final void replaceOverlay(OverlayKey overlayKey, OverlayKey overlayKey2, String str) {
        replaceOverlay(overlayKey, overlayKey2, str, null);
    }

    public final void hideOverlay(OverlayKey overlayKey, String str) {
        hideOverlay(overlayKey, str, null);
    }

    public final void showOverlay(OverlayKey overlayKey, String str) {
        showOverlay(overlayKey, str, null);
    }

    public final void changeScene(SceneKey sceneKey, String str, TransitionKey transitionKey) {
        changeScene$default(this, sceneKey, str, transitionKey, null, false, null, 56);
    }

    public final void changeScene(SceneKey sceneKey, String str, TransitionKey transitionKey, KeyguardState keyguardState) {
        changeScene$default(this, sceneKey, str, transitionKey, keyguardState, false, null, 48);
    }

    public final void changeScene(SceneKey sceneKey, String str, TransitionKey transitionKey, KeyguardState keyguardState, boolean z) {
        changeScene$default(this, sceneKey, str, transitionKey, keyguardState, z, null, 32);
    }

    public final void snapToScene(SceneKey sceneKey, String str, HideOverlayCommand hideOverlayCommand, KeyguardState keyguardState) {
        snapToScene(sceneKey, str, hideOverlayCommand, keyguardState, false);
    }

    public final void changeScene(SceneKey sceneKey, String str) {
        changeScene$default(this, sceneKey, str, null, null, false, null, 60);
    }
}
