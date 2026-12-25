package com.android.systemui.shade;

import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import com.android.internal.logging.UiEventLogger;
import com.android.systemui.ExpandHelper;
import com.android.systemui.assist.AssistManager;
import com.android.systemui.qs.brightness.BrightnessMirrorController;
import com.android.systemui.scene.domain.interactor.SceneInteractor;
import com.android.systemui.scene.shared.model.Scenes;
import com.android.systemui.scene.shared.model.TransitionKeys;
import com.android.systemui.shade.ShadeController;
import com.android.systemui.shade.domain.interactor.ShadeInteractor;
import com.android.systemui.statusbar.CommandQueue;
import com.android.systemui.statusbar.NotificationShadeWindowController;
import com.android.systemui.statusbar.VibratorHelper;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout;
import com.android.systemui.statusbar.phone.CentralSurfacesImpl;
import com.android.systemui.statusbar.phone.StatusBarKeyguardViewManager;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import java.util.Collection;
import kotlin.Deprecated;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ShadeControllerSceneImpl extends BaseShadeControllerImpl {
    private final CoroutineDispatcher mainDispatcher;
    private final NotificationStackScrollLayout notificationStackScrollLayout;
    private final SceneInteractor sceneInteractor;
    private final CoroutineScope scope;
    private final ShadeInteractor shadeInteractor;
    private final VibratorHelper vibratorHelper;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.shade.ShadeControllerSceneImpl$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.shade.ShadeControllerSceneImpl$1$1, reason: invalid class name and collision with other inner class name */
        public final class C04261 implements FlowCollector {
            public /* synthetic */ ShadeControllerSceneImpl this$0;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.android.systemui.shade.ShadeControllerSceneImpl$1$1$1, reason: invalid class name and collision with other inner class name */
            final class C04271 extends SuspendLambda implements Function2 {
                int label;
                final /* synthetic */ ShadeControllerSceneImpl this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C04271(ShadeControllerSceneImpl shadeControllerSceneImpl, Continuation continuation) {
                    super(2, continuation);
                    this.this$0 = shadeControllerSceneImpl;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new C04271(this.this$0, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((C04271) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.throwOnFailure(obj);
                    this.this$0.runPostCollapseActions();
                    return Unit.INSTANCE;
                }
            }

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                Object objWithContext;
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                ShadeControllerSceneImpl shadeControllerSceneImpl = this.this$0;
                return (zBooleanValue || (objWithContext = BuildersKt.withContext(shadeControllerSceneImpl.mainDispatcher, new C04271(shadeControllerSceneImpl, null), continuation)) != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) ? Unit.INSTANCE : objWithContext;
            }
        }

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return ShadeControllerSceneImpl.this.new AnonymousClass1(continuation);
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
                StateFlow stateFlowIsAnyExpanded = ShadeControllerSceneImpl.this.shadeInteractor.isAnyExpanded();
                ShadeControllerSceneImpl shadeControllerSceneImpl = ShadeControllerSceneImpl.this;
                C04261 c04261 = new C04261();
                c04261.this$0 = shadeControllerSceneImpl;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (stateFlowIsAnyExpanded.collect(c04261, this) == coroutine_suspended) {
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

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.shade.ShadeControllerSceneImpl$animateCollapseShade$1, reason: invalid class name and case insensitive filesystem */
    final class C15861 extends SuspendLambda implements Function2 {
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.shade.ShadeControllerSceneImpl$animateCollapseShade$1$1, reason: invalid class name and collision with other inner class name */
        final class C04281 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ ShadeControllerSceneImpl this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C04281(ShadeControllerSceneImpl shadeControllerSceneImpl, Continuation continuation) {
                super(2, continuation);
                this.this$0 = shadeControllerSceneImpl;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C04281(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C04281) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
                this.this$0.animateCollapseShadeInternal();
                return Unit.INSTANCE;
            }
        }

        public C15861(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return ShadeControllerSceneImpl.this.new C15861(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C15861) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x003f, code lost:
        
            if (kotlinx.coroutines.BuildersKt.withContext(r6, r1, r5) == r0) goto L15;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            /*
                r5 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r5.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1d
                if (r1 == r3) goto L19
                if (r1 != r2) goto L12
                kotlin.ResultKt.throwOnFailure(r6)
                goto L42
            L12:
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r5)
                r5 = 0
                return r5
            L19:
                kotlin.ResultKt.throwOnFailure(r6)
                goto L2b
            L1d:
                kotlin.ResultKt.throwOnFailure(r6)
                r5.label = r3
                r3 = 125(0x7d, double:6.2E-322)
                java.lang.Object r6 = kotlinx.coroutines.DelayKt.delay(r3, r5)
                if (r6 != r0) goto L2b
                goto L41
            L2b:
                com.android.systemui.shade.ShadeControllerSceneImpl r6 = com.android.systemui.shade.ShadeControllerSceneImpl.this
                kotlinx.coroutines.CoroutineDispatcher r6 = com.android.systemui.shade.ShadeControllerSceneImpl.access$getMainDispatcher$p(r6)
                com.android.systemui.shade.ShadeControllerSceneImpl$animateCollapseShade$1$1 r1 = new com.android.systemui.shade.ShadeControllerSceneImpl$animateCollapseShade$1$1
                com.android.systemui.shade.ShadeControllerSceneImpl r3 = com.android.systemui.shade.ShadeControllerSceneImpl.this
                r4 = 0
                r1.<init>(r3, r4)
                r5.label = r2
                java.lang.Object r5 = kotlinx.coroutines.BuildersKt.withContext(r6, r1, r5)
                if (r5 != r0) goto L42
            L41:
                return r0
            L42:
                kotlin.Unit r5 = kotlin.Unit.INSTANCE
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.shade.ShadeControllerSceneImpl.C15861.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.shade.ShadeControllerSceneImpl$postAnimateCollapseShade$1, reason: invalid class name and case insensitive filesystem */
    final class C15871 extends SuspendLambda implements Function2 {
        int label;

        public C15871(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return ShadeControllerSceneImpl.this.new C15871(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C15871) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            ShadeControllerSceneImpl.this.animateCollapseShade(0);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.shade.ShadeControllerSceneImpl$postAnimateExpandQs$1, reason: invalid class name and case insensitive filesystem */
    final class C15881 extends SuspendLambda implements Function2 {
        int label;

        public C15881(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return ShadeControllerSceneImpl.this.new C15881(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C15881) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            ShadeControllerSceneImpl.this.expandToQs();
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.shade.ShadeControllerSceneImpl$postAnimateForceCollapseShade$1, reason: invalid class name and case insensitive filesystem */
    final class C15891 extends SuspendLambda implements Function2 {
        int label;

        public C15891(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return ShadeControllerSceneImpl.this.new C15891(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C15891) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            ShadeControllerSceneImpl.this.animateCollapseShade(1.0f, 0, true, false);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.shade.ShadeControllerSceneImpl$postOnShadeExpanded$1, reason: invalid class name and case insensitive filesystem */
    final class C15901 extends SuspendLambda implements Function2 {
        final /* synthetic */ Runnable $action;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.shade.ShadeControllerSceneImpl$postOnShadeExpanded$1$1, reason: invalid class name and collision with other inner class name */
        final class C04291 extends SuspendLambda implements Function2 {
            /* synthetic */ boolean Z$0;
            int label;

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                C04291 c04291 = new C04291(2, continuation);
                c04291.Z$0 = ((Boolean) obj).booleanValue();
                return c04291;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                return ((C04291) create(bool, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                boolean z = this.Z$0;
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    return Boxing.boxBoolean(z);
                }
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C15901(Runnable runnable, Continuation continuation) {
            super(2, continuation);
            this.$action = runnable;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return ShadeControllerSceneImpl.this.new C15901(this.$action, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C15901) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow stateFlowIsAnyFullyExpanded = ShadeControllerSceneImpl.this.shadeInteractor.isAnyFullyExpanded();
                C04291 c04291 = new C04291(2, null);
                this.label = 1;
                if (FlowKt.first(stateFlowIsAnyFullyExpanded, c04291, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            this.$action.run();
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.shade.ShadeControllerSceneImpl$setVisibilityListener$1, reason: invalid class name and case insensitive filesystem */
    final class C15911 extends SuspendLambda implements Function2 {
        final /* synthetic */ ShadeController.ShadeVisibilityListener $listener;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.shade.ShadeControllerSceneImpl$setVisibilityListener$1$1, reason: invalid class name and collision with other inner class name */
        public final class C04301 implements FlowCollector {
            public /* synthetic */ ShadeController.ShadeVisibilityListener $listener;
            public /* synthetic */ ShadeControllerSceneImpl this$0;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.android.systemui.shade.ShadeControllerSceneImpl$setVisibilityListener$1$1$1, reason: invalid class name and collision with other inner class name */
            final class C04311 extends SuspendLambda implements Function2 {
                final /* synthetic */ boolean $isVisible;
                final /* synthetic */ ShadeController.ShadeVisibilityListener $listener;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C04311(ShadeController.ShadeVisibilityListener shadeVisibilityListener, boolean z, Continuation continuation) {
                    super(2, continuation);
                    this.$listener = shadeVisibilityListener;
                    this.$isVisible = z;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new C04311(this.$listener, this.$isVisible, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((C04311) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.throwOnFailure(obj);
                    ShadeController.ShadeVisibilityListener shadeVisibilityListener = this.$listener;
                    boolean z = this.$isVisible;
                    CentralSurfacesImpl centralSurfacesImpl = ((CentralSurfacesImpl.AnonymousClass6) shadeVisibilityListener).this$0;
                    if (z) {
                        centralSurfacesImpl.setInteracting(1, true);
                    } else {
                        UiEventLogger uiEventLogger = CentralSurfacesImpl.sUiEventLogger;
                        centralSurfacesImpl.onExpandedInvisible();
                    }
                    return Unit.INSTANCE;
                }
            }

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                Object objWithContext = BuildersKt.withContext(this.this$0.mainDispatcher, new C04311(this.$listener, ((Boolean) obj).booleanValue(), null), continuation);
                return objWithContext == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C15911(ShadeController.ShadeVisibilityListener shadeVisibilityListener, Continuation continuation) {
            super(2, continuation);
            this.$listener = shadeVisibilityListener;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return ShadeControllerSceneImpl.this.new C15911(this.$listener, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C15911) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow stateFlowIsVisibleFlow = ShadeControllerSceneImpl.this.sceneInteractor.isVisibleFlow();
                ShadeControllerSceneImpl shadeControllerSceneImpl = ShadeControllerSceneImpl.this;
                ShadeController.ShadeVisibilityListener shadeVisibilityListener = this.$listener;
                C04301 c04301 = new C04301();
                c04301.this$0 = shadeControllerSceneImpl;
                c04301.$listener = shadeVisibilityListener;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (stateFlowIsVisibleFlow.collect(c04301, this) == coroutine_suspended) {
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

    public ShadeControllerSceneImpl(CoroutineDispatcher coroutineDispatcher, CoroutineScope coroutineScope, ShadeInteractor shadeInteractor, SceneInteractor sceneInteractor, NotificationStackScrollLayout notificationStackScrollLayout, VibratorHelper vibratorHelper, CommandQueue commandQueue, StatusBarKeyguardViewManager statusBarKeyguardViewManager, NotificationShadeWindowController notificationShadeWindowController, Lazy lazy) {
        super(commandQueue, statusBarKeyguardViewManager, notificationShadeWindowController, lazy);
        this.mainDispatcher = coroutineDispatcher;
        this.scope = coroutineScope;
        this.shadeInteractor = shadeInteractor;
        this.sceneInteractor = sceneInteractor;
        this.notificationStackScrollLayout = notificationStackScrollLayout;
        this.vibratorHelper = vibratorHelper;
        BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass1(null), 3);
    }

    @Override // com.android.systemui.shade.ShadeController
    public final void animateCollapseShade(float f, int i, boolean z, boolean z2) {
        if (!z && !((Boolean) this.shadeInteractor.isAnyExpanded().getValue()).booleanValue()) {
            runPostCollapseActions();
            return;
        }
        if (((Boolean) this.shadeInteractor.isAnyExpanded().getValue()).booleanValue() && (i & 4) == 0) {
            getNotificationShadeWindowController().setNotificationShadeFocusable(false);
            ExpandHelper expandHelper = this.notificationStackScrollLayout.mExpandHelper;
            expandHelper.finishExpanding(0.0f, true, true);
            expandHelper.mResizedView = null;
            expandHelper.mExt.resetExpandTriggerFlag();
            expandHelper.mSGD = new ScaleGestureDetector(expandHelper.mContext, expandHelper.mScaleGestureListener);
            if (z2) {
                BuildersKt.launch$default(this.scope, null, null, new C15861(null), 3);
            } else {
                animateCollapseShadeInternal();
            }
        }
    }

    public final void animateCollapseShadeInternal() {
        this.shadeInteractor.collapseEitherShade("ShadeController.animateCollapseShade", TransitionKeys.INSTANCE.getSlightlyFasterShadeTransition());
    }

    @Override // com.android.systemui.shade.ShadeController
    public final void cancelExpansionAndCollapseShade() {
        animateCollapseShade(0);
    }

    @Override // com.android.systemui.shade.ShadeController
    public final void closeShadeIfOpen() {
        if (((Boolean) this.shadeInteractor.isAnyExpanded().getValue()).booleanValue()) {
            getCommandQueue().animateCollapsePanels(2, true);
            ((AssistManager) getAssistManagerLazy().get()).hideAssist();
        }
    }

    @Override // com.android.systemui.shade.ShadeController
    public final void collapseOnMainThread() {
        animateCollapseShadeForcedDelayed();
    }

    @Override // com.android.systemui.shade.ShadeController
    public final void collapseShade(boolean z) {
        if (z) {
            animateCollapseShade(0);
        } else {
            instantCollapseShade();
        }
    }

    @Override // com.android.systemui.shade.ShadeController
    public final void collapseShadeForActivityStart() {
        if (((Boolean) this.shadeInteractor.isAnyExpanded().getValue()).booleanValue()) {
            animateCollapseShadeForcedDelayed();
        } else {
            runPostCollapseActions();
        }
    }

    @Override // com.android.systemui.shade.ShadeController
    public final void collapseWithDuration(int i) {
        animateCollapseShade(0);
    }

    @Override // com.android.systemui.shade.BaseShadeControllerImpl
    public final void expandToNotifications() {
        this.shadeInteractor.expandNotificationsShade("ShadeController.animateExpandShade", null);
    }

    @Override // com.android.systemui.shade.BaseShadeControllerImpl
    public final void expandToQs() {
        this.shadeInteractor.expandQuickSettingsShade("ShadeController.animateExpandQs", null);
    }

    @Override // com.android.systemui.shade.ShadeController
    public final void instantCollapseShade() {
        ShadeInteractor shadeInteractor = this.shadeInteractor;
        TransitionKeys transitionKeys = TransitionKeys.INSTANCE;
        shadeInteractor.collapseNotificationsShade("ShadeControllerSceneImpl.instantCollapseShade", transitionKeys.getInstant());
        this.shadeInteractor.collapseQuickSettingsShade("ShadeControllerSceneImpl.instantCollapseShade", transitionKeys.getInstant(), true);
    }

    @Override // com.android.systemui.shade.ShadeController
    public final void instantExpandShade() {
    }

    @Override // com.android.systemui.shade.ShadeController
    public final boolean isExpandedVisible() {
        return (Intrinsics.areEqual(this.sceneInteractor.getCurrentScene().getValue(), Scenes.Gone) && ((Collection) this.sceneInteractor.getCurrentOverlays().getValue()).isEmpty()) ? false : true;
    }

    @Override // com.android.systemui.shade.ShadeController
    public final boolean isExpandingOrCollapsing() {
        return ((Boolean) this.shadeInteractor.isUserInteracting().getValue()).booleanValue();
    }

    @Override // com.android.systemui.shade.ShadeController
    public final boolean isShadeEnabled() {
        return ((Boolean) this.shadeInteractor.isShadeEnabled().getValue()).booleanValue();
    }

    @Override // com.android.systemui.shade.ShadeController
    public final boolean isShadeFullyOpen() {
        return ((Boolean) this.shadeInteractor.isAnyFullyExpanded().getValue()).booleanValue();
    }

    @Override // com.android.systemui.shade.ShadeController
    public final void makeExpandedInvisible() {
    }

    @Override // com.android.systemui.shade.ShadeController
    public final void makeExpandedVisible(boolean z) {
    }

    @Override // com.android.systemui.shade.ShadeController
    @Deprecated
    public void onStatusBarTouch(MotionEvent motionEvent) {
        throw new UnsupportedOperationException();
    }

    @Override // com.android.systemui.shade.ShadeController
    public final void performHapticFeedback(int i) {
        VibratorHelper vibratorHelper = this.vibratorHelper;
        NotificationStackScrollLayout notificationStackScrollLayout = this.notificationStackScrollLayout;
        vibratorHelper.getClass();
        notificationStackScrollLayout.performHapticFeedback(12);
    }

    @Override // com.android.systemui.shade.ShadeController
    public final void postAnimateCollapseShade() {
        BuildersKt.launch$default(this.scope, this.mainDispatcher, null, new C15871(null), 2);
    }

    @Override // com.android.systemui.shade.ShadeController
    public final void postAnimateExpandQs() {
        BuildersKt.launch$default(this.scope, this.mainDispatcher, null, new C15881(null), 2);
    }

    @Override // com.android.systemui.shade.ShadeController
    public final void postAnimateForceCollapseShade() {
        BuildersKt.launch$default(this.scope, this.mainDispatcher, null, new C15891(null), 2);
    }

    @Override // com.android.systemui.shade.ShadeController
    public void postOnShadeExpanded(Runnable runnable) {
        BuildersKt.launch$default(this.scope, null, null, new C15901(runnable, null), 3);
    }

    @Override // com.android.systemui.shade.BaseShadeControllerImpl, com.android.systemui.shade.ShadeController
    public /* bridge */ /* synthetic */ void setBrightnessMirrorController(BrightnessMirrorController brightnessMirrorController) {
        super.setBrightnessMirrorController(brightnessMirrorController);
    }

    @Override // com.android.systemui.shade.BaseShadeControllerImpl, com.android.systemui.shade.ShadeController
    public /* bridge */ /* synthetic */ void setBrightnessMirrorVisible(boolean z) {
        super.setBrightnessMirrorVisible(z);
    }

    @Override // com.android.systemui.shade.BaseShadeControllerImpl, com.android.systemui.shade.ShadeController
    public void setVisibilityListener(ShadeController.ShadeVisibilityListener shadeVisibilityListener) {
        BuildersKt.launch$default(this.scope, null, null, new C15911(shadeVisibilityListener, null), 3);
    }

    @Override // com.android.systemui.shade.ShadeController
    public final void collapseShade() {
        animateCollapseShadeForcedDelayed();
    }
}
