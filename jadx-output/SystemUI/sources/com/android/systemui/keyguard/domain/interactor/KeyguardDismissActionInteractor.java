package com.android.systemui.keyguard.domain.interactor;

import com.android.keyguard.logging.KeyguardLogger;
import com.android.systemui.bouncer.domain.interactor.PrimaryBouncerInteractor;
import com.android.systemui.flags.RefactorFlagUtils;
import com.android.systemui.keyguard.data.repository.KeyguardRepository;
import com.android.systemui.keyguard.shared.model.DismissAction;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.lifecycle.ExclusiveActivatable;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.scene.domain.interactor.SceneBackInteractor;
import com.android.systemui.scene.shared.model.Scenes;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class KeyguardDismissActionInteractor extends ExclusiveActivatable {
    public static final Companion Companion = new Companion();
    private static final String TAG = "KeyguardDismissAction";
    private final CoroutineScope applicationScope;
    private final Lazy deviceUnlockedInteractor;
    private final Flow dismissAction;
    private final KeyguardDismissInteractor dismissInteractor;
    private final Flow finishedTransitionToGone;
    private final KeyguardLogger keyguardLogger;
    private final Flow message;
    private final PrimaryBouncerInteractor primaryBouncerInteractor;
    private final KeyguardRepository repository;
    private final Flow unlockedWhileShadeOpen;
    private final StateFlow willAnimateDismissActionOnLockscreen;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.domain.interactor.KeyguardDismissActionInteractor$onActivated$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.keyguard.domain.interactor.KeyguardDismissActionInteractor$onActivated$2$1, reason: invalid class name */
        final class AnonymousClass1 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ KeyguardDismissActionInteractor this$0;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.android.systemui.keyguard.domain.interactor.KeyguardDismissActionInteractor$onActivated$2$1$1, reason: invalid class name and collision with other inner class name */
            public final class C02111 implements FlowCollector {
                public final /* synthetic */ int $r8$classId;
                public /* synthetic */ KeyguardDismissActionInteractor this$0;

                public /* synthetic */ C02111(int i) {
                    this.$r8$classId = i;
                }

                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    switch (this.$r8$classId) {
                        case 0:
                            KeyguardDismissActionInteractor keyguardDismissActionInteractor = this.this$0;
                            KeyguardDismissActionInteractor.access$log(keyguardDismissActionInteractor, "finishedTransitionToGone");
                            Object objAccess$runDismissAction = KeyguardDismissActionInteractor.access$runDismissAction(keyguardDismissActionInteractor, continuation);
                            if (objAccess$runDismissAction != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                                break;
                            }
                            break;
                        case 1:
                            KeyguardDismissActionInteractor keyguardDismissActionInteractor2 = this.this$0;
                            KeyguardDismissActionInteractor.access$log(keyguardDismissActionInteractor2, "unlockedWhileShadeOpen");
                            Object objAccess$runDismissAction2 = KeyguardDismissActionInteractor.access$runDismissAction(keyguardDismissActionInteractor2, continuation);
                            if (objAccess$runDismissAction2 != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                                break;
                            }
                            break;
                        case 2:
                            KeyguardDismissActionInteractor keyguardDismissActionInteractor3 = this.this$0;
                            KeyguardDismissActionInteractor.access$log(keyguardDismissActionInteractor3, "eventsThatRequireKeyguardDismissal");
                            Object objAccess$runDismissAction3 = KeyguardDismissActionInteractor.access$runDismissAction(keyguardDismissActionInteractor3, continuation);
                            if (objAccess$runDismissAction3 != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                                break;
                            }
                            break;
                        default:
                            KeyguardDismissActionInteractor.access$log(this.this$0, "updatedDismissAction=" + ((DismissAction) obj));
                            break;
                    }
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(KeyguardDismissActionInteractor keyguardDismissActionInteractor, Continuation continuation) {
                super(2, continuation);
                this.this$0 = keyguardDismissActionInteractor;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass1(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Flow flow = this.this$0.finishedTransitionToGone;
                    KeyguardDismissActionInteractor keyguardDismissActionInteractor = this.this$0;
                    C02111 c02111 = new C02111(0);
                    c02111.this$0 = keyguardDismissActionInteractor;
                    VarHandle.storeStoreFence();
                    this.label = 1;
                    if (flow.collect(c02111, this) == coroutine_suspended) {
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
        /* renamed from: com.android.systemui.keyguard.domain.interactor.KeyguardDismissActionInteractor$onActivated$2$2, reason: invalid class name and collision with other inner class name */
        final class C02122 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ KeyguardDismissActionInteractor this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C02122(KeyguardDismissActionInteractor keyguardDismissActionInteractor, Continuation continuation) {
                super(2, continuation);
                this.this$0 = keyguardDismissActionInteractor;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C02122(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C02122) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                int i2 = 1;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Flow flow = this.this$0.unlockedWhileShadeOpen;
                    KeyguardDismissActionInteractor keyguardDismissActionInteractor = this.this$0;
                    AnonymousClass1.C02111 c02111 = new AnonymousClass1.C02111(i2);
                    c02111.this$0 = keyguardDismissActionInteractor;
                    VarHandle.storeStoreFence();
                    this.label = 1;
                    if (flow.collect(c02111, this) == coroutine_suspended) {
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
        /* renamed from: com.android.systemui.keyguard.domain.interactor.KeyguardDismissActionInteractor$onActivated$2$3, reason: invalid class name */
        final class AnonymousClass3 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ KeyguardDismissActionInteractor this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass3(KeyguardDismissActionInteractor keyguardDismissActionInteractor, Continuation continuation) {
                super(2, continuation);
                this.this$0 = keyguardDismissActionInteractor;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass3(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass3) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Flow dismissKeyguardRequestWithImmediateDismissAction = this.this$0.getDismissInteractor().getDismissKeyguardRequestWithImmediateDismissAction();
                    KeyguardDismissActionInteractor keyguardDismissActionInteractor = this.this$0;
                    AnonymousClass1.C02111 c02111 = new AnonymousClass1.C02111(2);
                    c02111.this$0 = keyguardDismissActionInteractor;
                    VarHandle.storeStoreFence();
                    this.label = 1;
                    if (dismissKeyguardRequestWithImmediateDismissAction.collect(c02111, this) == coroutine_suspended) {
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
        /* renamed from: com.android.systemui.keyguard.domain.interactor.KeyguardDismissActionInteractor$onActivated$2$4, reason: invalid class name */
        final class AnonymousClass4 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ KeyguardDismissActionInteractor this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass4(KeyguardDismissActionInteractor keyguardDismissActionInteractor, Continuation continuation) {
                super(2, continuation);
                this.this$0 = keyguardDismissActionInteractor;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass4(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass4) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    StateFlow dismissAction = this.this$0.repository.getDismissAction();
                    KeyguardDismissActionInteractor keyguardDismissActionInteractor = this.this$0;
                    AnonymousClass1.C02111 c02111 = new AnonymousClass1.C02111(3);
                    c02111.this$0 = keyguardDismissActionInteractor;
                    VarHandle.storeStoreFence();
                    this.label = 1;
                    if (dismissAction.collect(c02111, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.throwOnFailure(obj);
                }
                Regex$$ExternalSyntheticBUOutline0.m$1();
                return null;
            }
        }

        public AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = KeyguardDismissActionInteractor.this.new AnonymousClass2(continuation);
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
            BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass1(KeyguardDismissActionInteractor.this, null), 3);
            BuildersKt.launch$default(coroutineScope, null, null, new C02122(KeyguardDismissActionInteractor.this, null), 3);
            BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass3(KeyguardDismissActionInteractor.this, null), 3);
            return BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass4(KeyguardDismissActionInteractor.this, null), 3);
        }
    }

    public KeyguardDismissActionInteractor(KeyguardRepository keyguardRepository, KeyguardTransitionInteractor keyguardTransitionInteractor, KeyguardDismissInteractor keyguardDismissInteractor, CoroutineScope coroutineScope, Lazy lazy, Lazy lazy2, Lazy lazy3, SceneBackInteractor sceneBackInteractor, KeyguardLogger keyguardLogger, PrimaryBouncerInteractor primaryBouncerInteractor) {
        this.repository = keyguardRepository;
        this.dismissInteractor = keyguardDismissInteractor;
        this.applicationScope = coroutineScope;
        this.deviceUnlockedInteractor = lazy;
        this.keyguardLogger = keyguardLogger;
        this.primaryBouncerInteractor = primaryBouncerInteractor;
        StateFlow dismissAction = keyguardRepository.getDismissAction();
        this.dismissAction = dismissAction;
        KeyguardDismissActionInteractor$special$$inlined$map$1 keyguardDismissActionInteractor$special$$inlined$map$1 = new KeyguardDismissActionInteractor$special$$inlined$map$1(0);
        keyguardDismissActionInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = dismissAction;
        VarHandle.storeStoreFence();
        this.message = keyguardDismissActionInteractor$special$$inlined$map$1;
        KeyguardDismissActionInteractor$special$$inlined$map$1 keyguardDismissActionInteractor$special$$inlined$map$12 = new KeyguardDismissActionInteractor$special$$inlined$map$1(1);
        keyguardDismissActionInteractor$special$$inlined$map$12.$this_unsafeTransform$inlined = dismissAction;
        VarHandle.storeStoreFence();
        this.willAnimateDismissActionOnLockscreen = FlowKt.stateIn(keyguardDismissActionInteractor$special$$inlined$map$12, coroutineScope, SharingStarted.Companion.getEagerly(), Boolean.FALSE);
        Flow flowIsFinishedIn = keyguardTransitionInteractor.isFinishedIn(Scenes.Gone, KeyguardState.GONE);
        KeyguardDismissActionInteractor$special$$inlined$map$5 keyguardDismissActionInteractor$special$$inlined$map$5 = new KeyguardDismissActionInteractor$special$$inlined$map$5(1);
        keyguardDismissActionInteractor$special$$inlined$map$5.$this_unsafeTransform$inlined = flowIsFinishedIn;
        VarHandle.storeStoreFence();
        KeyguardDismissActionInteractor$special$$inlined$map$5 keyguardDismissActionInteractor$special$$inlined$map$52 = new KeyguardDismissActionInteractor$special$$inlined$map$5(0);
        keyguardDismissActionInteractor$special$$inlined$map$52.$this_unsafeTransform$inlined = keyguardDismissActionInteractor$special$$inlined$map$5;
        VarHandle.storeStoreFence();
        this.finishedTransitionToGone = keyguardDismissActionInteractor$special$$inlined$map$52;
        this.unlockedWhileShadeOpen = FlowKt.flow(new KeyguardDismissActionInteractor$unlockedWhileShadeOpen$5(2, null));
    }

    public static final void access$log(KeyguardDismissActionInteractor keyguardDismissActionInteractor, String str) {
        keyguardDismissActionInteractor.keyguardLogger.log(TAG, LogLevel.DEBUG, str, (Throwable) null);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object access$runDismissAction(com.android.systemui.keyguard.domain.interactor.KeyguardDismissActionInteractor r6, kotlin.coroutines.Continuation r7) {
        /*
            r6.getClass()
            boolean r0 = r7 instanceof com.android.systemui.keyguard.domain.interactor.KeyguardDismissActionInteractor$runDismissAction$1
            if (r0 == 0) goto L16
            r0 = r7
            com.android.systemui.keyguard.domain.interactor.KeyguardDismissActionInteractor$runDismissAction$1 r0 = (com.android.systemui.keyguard.domain.interactor.KeyguardDismissActionInteractor$runDismissAction$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.label = r1
            goto L1b
        L16:
            com.android.systemui.keyguard.domain.interactor.KeyguardDismissActionInteractor$runDismissAction$1 r0 = new com.android.systemui.keyguard.domain.interactor.KeyguardDismissActionInteractor$runDismissAction$1
            r0.<init>(r6, r7)
        L1b:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L3b
            if (r2 != r3) goto L34
            java.lang.Object r1 = r0.L$1
            com.android.systemui.keyguard.shared.model.KeyguardDone r1 = (com.android.systemui.keyguard.shared.model.KeyguardDone) r1
            java.lang.Object r0 = r0.L$0
            com.android.systemui.keyguard.shared.model.DismissAction r0 = (com.android.systemui.keyguard.shared.model.DismissAction) r0
            kotlin.ResultKt.throwOnFailure(r7)
            goto L6c
        L34:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r6)
            r6 = 0
            return r6
        L3b:
            kotlin.ResultKt.throwOnFailure(r7)
            com.android.systemui.keyguard.data.repository.KeyguardRepository r7 = r6.repository
            com.android.systemui.keyguard.shared.model.DismissAction$None r2 = com.android.systemui.keyguard.shared.model.DismissAction.None.INSTANCE
            com.android.systemui.keyguard.shared.model.DismissAction r7 = r7.setDismissAction(r2)
            com.android.systemui.keyguard.shared.model.KeyguardDone r4 = com.android.systemui.keyguard.shared.model.KeyguardDone.IMMEDIATE
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r7, r2)
            if (r2 != 0) goto L73
            kotlin.jvm.functions.Function0 r2 = r7.getOnDismissAction()
            java.lang.Object r2 = r2.invoke()
            com.android.systemui.keyguard.shared.model.KeyguardDone r2 = (com.android.systemui.keyguard.shared.model.KeyguardDone) r2
            com.android.systemui.keyguard.domain.interactor.KeyguardDismissInteractor r4 = r6.dismissInteractor
            r0.L$0 = r7
            java.lang.Object r5 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r2)
            r0.L$1 = r5
            r0.label = r3
            java.lang.Object r0 = r4.setKeyguardDone(r2, r0)
            if (r0 != r1) goto L6b
            return r1
        L6b:
            r0 = r7
        L6c:
            java.lang.Runnable r7 = r0.getOnCancelAction()
            r7.run()
        L73:
            com.android.systemui.bouncer.domain.interactor.PrimaryBouncerInteractor r6 = r6.primaryBouncerInteractor
            r6.notifyKeyguardAuthenticatedHandled()
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.domain.interactor.KeyguardDismissActionInteractor.access$runDismissAction(com.android.systemui.keyguard.domain.interactor.KeyguardDismissActionInteractor, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Lazy getDeviceUnlockedInteractor() {
        return this.deviceUnlockedInteractor;
    }

    public final KeyguardDismissInteractor getDismissInteractor() {
        return this.dismissInteractor;
    }

    public final Flow getMessage() {
        return this.message;
    }

    public final StateFlow getWillAnimateDismissActionOnLockscreen() {
        return this.willAnimateDismissActionOnLockscreen;
    }

    @Override // com.android.systemui.lifecycle.ExclusiveActivatable
    public Object onActivated(Continuation continuation) {
        Object objCoroutineScope = CoroutineScopeKt.coroutineScope(new AnonymousClass2(null), continuation);
        return objCoroutineScope == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCoroutineScope : Unit.INSTANCE;
    }

    public final void runAfterKeyguardGone(Runnable runnable) {
        RefactorFlagUtils.INSTANCE.assertOnEngBuild("New code path expects SceneContainerFlag to be enabled.");
    }

    public final void setDismissAction(DismissAction dismissAction) {
        RefactorFlagUtils.INSTANCE.assertOnEngBuild("New code path expects SceneContainerFlag to be enabled.");
    }
}
