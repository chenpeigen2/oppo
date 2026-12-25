package com.oplus.systemui.qs.res.domain.util;

import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import com.android.systemui.qs.deprecated.QSPanelController;
import com.android.systemui.qs.deprecated.QuickQSPanelController;
import com.oplus.systemui.qs.OplusQSBottomViewController;
import com.oplus.systemui.qs.OplusQSFooterImpl;
import com.oplus.systemui.qs.OplusQSFooterViewController;
import com.oplus.systemui.qs.OplusQSTileMediaContainerController;
import com.oplus.systemui.qs.base.res.BaseQSResPool;
import com.oplus.systemui.qs.base.res.StdQSResPool;
import com.oplus.systemui.qs.base.res.model.QSDrawableBuilder;
import com.oplus.systemui.qs.base.res.model.ShapeConfig;
import com.oplus.systemui.qs.base.res.model.TileIconColorState;
import com.oplus.systemui.qs.base.res.util.QSConstant;
import com.oplusos.systemui.common.model.SpanSize;
import com.oplusos.systemui.common.outline.CornerOutlineProvider;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class StdQSTileViewBinder {
    public static final StdQSTileViewBinder INSTANCE = new StdQSTileViewBinder();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.qs.res.domain.util.StdQSTileViewBinder$collectFooterButton$1, reason: invalid class name */
    /* loaded from: classes8.dex */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ OplusQSFooterViewController $footer;
        private /* synthetic */ Object L$0;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.oplus.systemui.qs.res.domain.util.StdQSTileViewBinder$collectFooterButton$1$1, reason: invalid class name and collision with other inner class name */
        final class C08551 extends SuspendLambda implements Function2 {
            final /* synthetic */ OplusQSFooterViewController $footer;
            int label;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.oplus.systemui.qs.res.domain.util.StdQSTileViewBinder$collectFooterButton$1$1$1, reason: invalid class name and collision with other inner class name */
            final class C08561 extends SuspendLambda implements Function2 {
                final /* synthetic */ OplusQSFooterViewController $footer;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C08561(OplusQSFooterViewController oplusQSFooterViewController, Continuation continuation) {
                    super(2, continuation);
                    this.$footer = oplusQSFooterViewController;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new C08561(this.$footer, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((C08561) create((QSDrawableBuilder) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.throwOnFailure(obj);
                    ((OplusQSFooterImpl) this.$footer.mView).refreshFooterButtonBackground();
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C08551(OplusQSFooterViewController oplusQSFooterViewController, Continuation continuation) {
                super(2, continuation);
                this.$footer = oplusQSFooterViewController;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C08551(this.$footer, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C08551) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    StateFlow stateFlow = StdQSResPool.quickEntranceDrawable;
                    C08561 c08561 = new C08561(this.$footer, null);
                    this.label = 1;
                    if (FlowKt.collectLatest(stateFlow, c08561, this) == coroutine_suspended) {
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
        /* renamed from: com.oplus.systemui.qs.res.domain.util.StdQSTileViewBinder$collectFooterButton$1$2, reason: invalid class name */
        final class AnonymousClass2 extends SuspendLambda implements Function2 {
            final /* synthetic */ OplusQSFooterViewController $footer;
            int label;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.oplus.systemui.qs.res.domain.util.StdQSTileViewBinder$collectFooterButton$1$2$1, reason: invalid class name and collision with other inner class name */
            final class C08571 extends SuspendLambda implements Function2 {
                final /* synthetic */ OplusQSFooterViewController $footer;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C08571(OplusQSFooterViewController oplusQSFooterViewController, Continuation continuation) {
                    super(2, continuation);
                    this.$footer = oplusQSFooterViewController;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new C08571(this.$footer, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((C08571) create((TileIconColorState) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.throwOnFailure(obj);
                    ((OplusQSFooterImpl) this.$footer.mView).refreshFooterButtonIconColor();
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(OplusQSFooterViewController oplusQSFooterViewController, Continuation continuation) {
                super(2, continuation);
                this.$footer = oplusQSFooterViewController;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass2(this.$footer, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    StateFlow stateFlow = StdQSResPool.tileIconColorState;
                    C08571 c08571 = new C08571(this.$footer, null);
                    this.label = 1;
                    if (FlowKt.collectLatest(stateFlow, c08571, this) == coroutine_suspended) {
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
        public AnonymousClass1(OplusQSFooterViewController oplusQSFooterViewController, Continuation continuation) {
            super(2, continuation);
            this.$footer = oplusQSFooterViewController;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$footer, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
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
            BuildersKt.launch$default(coroutineScope, null, null, new C08551(this.$footer, null), 3);
            BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass2(this.$footer, null), 3);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.qs.res.domain.util.StdQSTileViewBinder$collectMediaPanelRes$1, reason: invalid class name and case insensitive filesystem */
    final class C22281 extends SuspendLambda implements Function2 {
        final /* synthetic */ OplusQSTileMediaContainerController $mediaPanelController;
        private /* synthetic */ Object L$0;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.oplus.systemui.qs.res.domain.util.StdQSTileViewBinder$collectMediaPanelRes$1$1, reason: invalid class name and collision with other inner class name */
        final class C08581 extends SuspendLambda implements Function2 {
            final /* synthetic */ OplusQSTileMediaContainerController $mediaPanelController;
            int label;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.oplus.systemui.qs.res.domain.util.StdQSTileViewBinder$collectMediaPanelRes$1$1$1, reason: invalid class name and collision with other inner class name */
            final class C08591 extends SuspendLambda implements Function2 {
                final /* synthetic */ OplusQSTileMediaContainerController $mediaPanelController;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C08591(OplusQSTileMediaContainerController oplusQSTileMediaContainerController, Continuation continuation) {
                    super(2, continuation);
                    this.$mediaPanelController = oplusQSTileMediaContainerController;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new C08591(this.$mediaPanelController, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((C08591) create((CornerOutlineProvider) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.throwOnFailure(obj);
                    this.$mediaPanelController.updateMediaPanelOutline();
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C08581(OplusQSTileMediaContainerController oplusQSTileMediaContainerController, Continuation continuation) {
                super(2, continuation);
                this.$mediaPanelController = oplusQSTileMediaContainerController;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C08581(this.$mediaPanelController, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C08581) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    StateFlow mediaPanelOutline = StdQSResPool.INSTANCE.getMediaPanelOutline();
                    C08591 c08591 = new C08591(this.$mediaPanelController, null);
                    this.label = 1;
                    if (FlowKt.collectLatest(mediaPanelOutline, c08591, this) == coroutine_suspended) {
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
        /* renamed from: com.oplus.systemui.qs.res.domain.util.StdQSTileViewBinder$collectMediaPanelRes$1$2, reason: invalid class name */
        final class AnonymousClass2 extends SuspendLambda implements Function2 {
            final /* synthetic */ OplusQSTileMediaContainerController $mediaPanelController;
            int label;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.oplus.systemui.qs.res.domain.util.StdQSTileViewBinder$collectMediaPanelRes$1$2$1, reason: invalid class name and collision with other inner class name */
            final class C08601 extends SuspendLambda implements Function2 {
                final /* synthetic */ OplusQSTileMediaContainerController $mediaPanelController;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C08601(OplusQSTileMediaContainerController oplusQSTileMediaContainerController, Continuation continuation) {
                    super(2, continuation);
                    this.$mediaPanelController = oplusQSTileMediaContainerController;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new C08601(this.$mediaPanelController, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((C08601) create((QSDrawableBuilder) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.throwOnFailure(obj);
                    this.$mediaPanelController.updateMediaPanelDrawable();
                    this.$mediaPanelController.updateSliderCornerRadius();
                    this.$mediaPanelController.onThemeApplied(BaseQSResPool.globalThemeApplied());
                    this.$mediaPanelController.updateColor();
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(OplusQSTileMediaContainerController oplusQSTileMediaContainerController, Continuation continuation) {
                super(2, continuation);
                this.$mediaPanelController = oplusQSTileMediaContainerController;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass2(this.$mediaPanelController, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    StateFlow stateFlow = StdQSResPool.mediaPanelDrawable;
                    C08601 c08601 = new C08601(this.$mediaPanelController, null);
                    this.label = 1;
                    if (FlowKt.collectLatest(stateFlow, c08601, this) == coroutine_suspended) {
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
        /* renamed from: com.oplus.systemui.qs.res.domain.util.StdQSTileViewBinder$collectMediaPanelRes$1$3, reason: invalid class name */
        final class AnonymousClass3 extends SuspendLambda implements Function2 {
            final /* synthetic */ OplusQSTileMediaContainerController $mediaPanelController;
            int label;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.oplus.systemui.qs.res.domain.util.StdQSTileViewBinder$collectMediaPanelRes$1$3$1, reason: invalid class name and collision with other inner class name */
            final class C08611 extends SuspendLambda implements Function2 {
                final /* synthetic */ OplusQSTileMediaContainerController $mediaPanelController;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C08611(OplusQSTileMediaContainerController oplusQSTileMediaContainerController, Continuation continuation) {
                    super(2, continuation);
                    this.$mediaPanelController = oplusQSTileMediaContainerController;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new C08611(this.$mediaPanelController, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((C08611) create((ShapeConfig) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.throwOnFailure(obj);
                    this.$mediaPanelController.updateSliderCornerRadius();
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass3(OplusQSTileMediaContainerController oplusQSTileMediaContainerController, Continuation continuation) {
                super(2, continuation);
                this.$mediaPanelController = oplusQSTileMediaContainerController;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass3(this.$mediaPanelController, continuation);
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
                    StateFlow stateFlow = StdQSResPool.tileShapeConfig;
                    C08611 c08611 = new C08611(this.$mediaPanelController, null);
                    this.label = 1;
                    if (FlowKt.collectLatest(stateFlow, c08611, this) == coroutine_suspended) {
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
        /* renamed from: com.oplus.systemui.qs.res.domain.util.StdQSTileViewBinder$collectMediaPanelRes$1$4, reason: invalid class name */
        /* loaded from: classes8.dex */
        final class AnonymousClass4 extends SuspendLambda implements Function2 {
            final /* synthetic */ OplusQSTileMediaContainerController $mediaPanelController;
            int label;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.oplus.systemui.qs.res.domain.util.StdQSTileViewBinder$collectMediaPanelRes$1$4$1, reason: invalid class name and collision with other inner class name */
            final class C08621 extends SuspendLambda implements Function2 {
                final /* synthetic */ OplusQSTileMediaContainerController $mediaPanelController;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C08621(OplusQSTileMediaContainerController oplusQSTileMediaContainerController, Continuation continuation) {
                    super(2, continuation);
                    this.$mediaPanelController = oplusQSTileMediaContainerController;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new C08621(this.$mediaPanelController, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Boolean bool = (Boolean) obj;
                    bool.booleanValue();
                    return ((C08621) create(bool, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.throwOnFailure(obj);
                    this.$mediaPanelController.updateSliderCornerRadius();
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass4(OplusQSTileMediaContainerController oplusQSTileMediaContainerController, Continuation continuation) {
                super(2, continuation);
                this.$mediaPanelController = oplusQSTileMediaContainerController;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass4(this.$mediaPanelController, continuation);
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
                    StateFlow highlightDefaultShape = StdQSResPool.INSTANCE.getHighlightDefaultShape();
                    C08621 c08621 = new C08621(this.$mediaPanelController, null);
                    this.label = 1;
                    if (FlowKt.collectLatest(highlightDefaultShape, c08621, this) == coroutine_suspended) {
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
        /* renamed from: com.oplus.systemui.qs.res.domain.util.StdQSTileViewBinder$collectMediaPanelRes$1$5, reason: invalid class name */
        /* loaded from: classes8.dex */
        final class AnonymousClass5 extends SuspendLambda implements Function2 {
            final /* synthetic */ OplusQSTileMediaContainerController $mediaPanelController;
            int label;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.oplus.systemui.qs.res.domain.util.StdQSTileViewBinder$collectMediaPanelRes$1$5$1, reason: invalid class name and collision with other inner class name */
            final class C08631 extends SuspendLambda implements Function2 {
                final /* synthetic */ OplusQSTileMediaContainerController $mediaPanelController;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C08631(OplusQSTileMediaContainerController oplusQSTileMediaContainerController, Continuation continuation) {
                    super(2, continuation);
                    this.$mediaPanelController = oplusQSTileMediaContainerController;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new C08631(this.$mediaPanelController, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Boolean bool = (Boolean) obj;
                    bool.booleanValue();
                    return ((C08631) create(bool, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.throwOnFailure(obj);
                    this.$mediaPanelController.updateSliderCornerRadius();
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass5(OplusQSTileMediaContainerController oplusQSTileMediaContainerController, Continuation continuation) {
                super(2, continuation);
                this.$mediaPanelController = oplusQSTileMediaContainerController;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass5(this.$mediaPanelController, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass5) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    StateFlow supportStrokeCorner = StdQSResPool.INSTANCE.getSupportStrokeCorner();
                    C08631 c08631 = new C08631(this.$mediaPanelController, null);
                    this.label = 1;
                    if (FlowKt.collectLatest(supportStrokeCorner, c08631, this) == coroutine_suspended) {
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
        /* renamed from: com.oplus.systemui.qs.res.domain.util.StdQSTileViewBinder$collectMediaPanelRes$1$6, reason: invalid class name */
        /* loaded from: classes8.dex */
        final class AnonymousClass6 extends SuspendLambda implements Function2 {
            final /* synthetic */ OplusQSTileMediaContainerController $mediaPanelController;
            int label;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.oplus.systemui.qs.res.domain.util.StdQSTileViewBinder$collectMediaPanelRes$1$6$1, reason: invalid class name and collision with other inner class name */
            final class C08641 extends SuspendLambda implements Function2 {
                final /* synthetic */ OplusQSTileMediaContainerController $mediaPanelController;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C08641(OplusQSTileMediaContainerController oplusQSTileMediaContainerController, Continuation continuation) {
                    super(2, continuation);
                    this.$mediaPanelController = oplusQSTileMediaContainerController;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new C08641(this.$mediaPanelController, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((C08641) create(Float.valueOf(((Number) obj).floatValue()), (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.throwOnFailure(obj);
                    this.$mediaPanelController.updateSliderCornerRadius();
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass6(OplusQSTileMediaContainerController oplusQSTileMediaContainerController, Continuation continuation) {
                super(2, continuation);
                this.$mediaPanelController = oplusQSTileMediaContainerController;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass6(this.$mediaPanelController, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass6) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    StateFlow mirrorScaleValue = BaseQSResPool.INSTANCE.getMirrorScaleValue();
                    C08641 c08641 = new C08641(this.$mediaPanelController, null);
                    this.label = 1;
                    if (FlowKt.collectLatest(mirrorScaleValue, c08641, this) == coroutine_suspended) {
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
        /* renamed from: com.oplus.systemui.qs.res.domain.util.StdQSTileViewBinder$collectMediaPanelRes$1$7, reason: invalid class name */
        /* loaded from: classes8.dex */
        final class AnonymousClass7 extends SuspendLambda implements Function2 {
            final /* synthetic */ OplusQSTileMediaContainerController $mediaPanelController;
            int label;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.oplus.systemui.qs.res.domain.util.StdQSTileViewBinder$collectMediaPanelRes$1$7$1, reason: invalid class name and collision with other inner class name */
            final class C08651 extends SuspendLambda implements Function2 {
                final /* synthetic */ OplusQSTileMediaContainerController $mediaPanelController;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C08651(OplusQSTileMediaContainerController oplusQSTileMediaContainerController, Continuation continuation) {
                    super(2, continuation);
                    this.$mediaPanelController = oplusQSTileMediaContainerController;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new C08651(this.$mediaPanelController, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Boolean bool = (Boolean) obj;
                    bool.booleanValue();
                    return ((C08651) create(bool, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.throwOnFailure(obj);
                    this.$mediaPanelController.updateColor();
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass7(OplusQSTileMediaContainerController oplusQSTileMediaContainerController, Continuation continuation) {
                super(2, continuation);
                this.$mediaPanelController = oplusQSTileMediaContainerController;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass7(this.$mediaPanelController, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass7) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    StateFlow stateFlowIsFluidGlassEnable = StdQSResPool.INSTANCE.isFluidGlassEnable();
                    C08651 c08651 = new C08651(this.$mediaPanelController, null);
                    this.label = 1;
                    if (FlowKt.collectLatest(stateFlowIsFluidGlassEnable, c08651, this) == coroutine_suspended) {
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
        public C22281(OplusQSTileMediaContainerController oplusQSTileMediaContainerController, Continuation continuation) {
            super(2, continuation);
            this.$mediaPanelController = oplusQSTileMediaContainerController;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C22281 c22281 = new C22281(this.$mediaPanelController, continuation);
            c22281.L$0 = obj;
            return c22281;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C22281) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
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
            BuildersKt.launch$default(coroutineScope, null, null, new C08581(this.$mediaPanelController, null), 3);
            BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass2(this.$mediaPanelController, null), 3);
            BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass3(this.$mediaPanelController, null), 3);
            BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass4(this.$mediaPanelController, null), 3);
            BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass5(this.$mediaPanelController, null), 3);
            BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass6(this.$mediaPanelController, null), 3);
            BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass7(this.$mediaPanelController, null), 3);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.qs.res.domain.util.StdQSTileViewBinder$collectSecurityFooter$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes8.dex */
    final class C22291 extends SuspendLambda implements Function2 {
        final /* synthetic */ OplusQSBottomViewController $bottom;
        private /* synthetic */ Object L$0;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.oplus.systemui.qs.res.domain.util.StdQSTileViewBinder$collectSecurityFooter$1$1, reason: invalid class name and collision with other inner class name */
        final class C08661 extends SuspendLambda implements Function2 {
            final /* synthetic */ OplusQSBottomViewController $bottom;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C08661(OplusQSBottomViewController oplusQSBottomViewController, Continuation continuation) {
                super(2, continuation);
                this.$bottom = oplusQSBottomViewController;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C08661(this.$bottom, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C08661) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    OplusQSBottomViewController oplusQSBottomViewController = this.$bottom;
                    this.label = 1;
                    if (oplusQSBottomViewController.collectSecurityVisible(this) == coroutine_suspended) {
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
        /* renamed from: com.oplus.systemui.qs.res.domain.util.StdQSTileViewBinder$collectSecurityFooter$1$2, reason: invalid class name */
        final class AnonymousClass2 extends SuspendLambda implements Function2 {
            final /* synthetic */ OplusQSBottomViewController $bottom;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(OplusQSBottomViewController oplusQSBottomViewController, Continuation continuation) {
                super(2, continuation);
                this.$bottom = oplusQSBottomViewController;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass2(this.$bottom, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    OplusQSBottomViewController oplusQSBottomViewController = this.$bottom;
                    this.label = 1;
                    if (oplusQSBottomViewController.collectSecurityText(this) == coroutine_suspended) {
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
        /* renamed from: com.oplus.systemui.qs.res.domain.util.StdQSTileViewBinder$collectSecurityFooter$1$3, reason: invalid class name */
        final class AnonymousClass3 extends SuspendLambda implements Function2 {
            final /* synthetic */ OplusQSBottomViewController $bottom;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass3(OplusQSBottomViewController oplusQSBottomViewController, Continuation continuation) {
                super(2, continuation);
                this.$bottom = oplusQSBottomViewController;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass3(this.$bottom, continuation);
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
                    OplusQSBottomViewController oplusQSBottomViewController = this.$bottom;
                    this.label = 1;
                    if (oplusQSBottomViewController.collectSecurityIcon(this) == coroutine_suspended) {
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
        public C22291(OplusQSBottomViewController oplusQSBottomViewController, Continuation continuation) {
            super(2, continuation);
            this.$bottom = oplusQSBottomViewController;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C22291 c22291 = new C22291(this.$bottom, continuation);
            c22291.L$0 = obj;
            return c22291;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C22291) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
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
            BuildersKt.launch$default(coroutineScope, null, null, new C08661(this.$bottom, null), 3);
            BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass2(this.$bottom, null), 3);
            BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass3(this.$bottom, null), 3);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.qs.res.domain.util.StdQSTileViewBinder$collectTileViewRes$1, reason: invalid class name and case insensitive filesystem */
    final class C22301 extends SuspendLambda implements Function2 {
        final /* synthetic */ QuickQSPanelController $qqsPanelController;
        final /* synthetic */ QSPanelController $qsPanelController;
        private /* synthetic */ Object L$0;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.oplus.systemui.qs.res.domain.util.StdQSTileViewBinder$collectTileViewRes$1$1, reason: invalid class name and collision with other inner class name */
        final class C08671 extends SuspendLambda implements Function2 {
            final /* synthetic */ QuickQSPanelController $qqsPanelController;
            final /* synthetic */ QSPanelController $qsPanelController;
            int label;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.oplus.systemui.qs.res.domain.util.StdQSTileViewBinder$collectTileViewRes$1$1$1, reason: invalid class name and collision with other inner class name */
            final class C08681 extends SuspendLambda implements Function2 {
                final /* synthetic */ QuickQSPanelController $qqsPanelController;
                final /* synthetic */ QSPanelController $qsPanelController;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C08681(QSPanelController qSPanelController, QuickQSPanelController quickQSPanelController, Continuation continuation) {
                    super(2, continuation);
                    this.$qsPanelController = qSPanelController;
                    this.$qqsPanelController = quickQSPanelController;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new C08681(this.$qsPanelController, this.$qqsPanelController, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((C08681) create((QSDrawableBuilder) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.throwOnFailure(obj);
                    QSPanelController qSPanelController = this.$qsPanelController;
                    List<SpanSize> list = QSConstant.tileType;
                    qSPanelController.updateDrawable(list);
                    this.$qqsPanelController.updateDrawable(list);
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C08671(QSPanelController qSPanelController, QuickQSPanelController quickQSPanelController, Continuation continuation) {
                super(2, continuation);
                this.$qsPanelController = qSPanelController;
                this.$qqsPanelController = quickQSPanelController;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C08671(this.$qsPanelController, this.$qqsPanelController, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C08671) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    StateFlow stateFlow = StdQSResPool.tileViewDrawable;
                    C08681 c08681 = new C08681(this.$qsPanelController, this.$qqsPanelController, null);
                    this.label = 1;
                    if (FlowKt.collectLatest(stateFlow, c08681, this) == coroutine_suspended) {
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
        /* renamed from: com.oplus.systemui.qs.res.domain.util.StdQSTileViewBinder$collectTileViewRes$1$2, reason: invalid class name */
        final class AnonymousClass2 extends SuspendLambda implements Function2 {
            final /* synthetic */ QuickQSPanelController $qqsPanelController;
            final /* synthetic */ QSPanelController $qsPanelController;
            int label;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.oplus.systemui.qs.res.domain.util.StdQSTileViewBinder$collectTileViewRes$1$2$1, reason: invalid class name and collision with other inner class name */
            final class C08691 extends SuspendLambda implements Function2 {
                final /* synthetic */ QuickQSPanelController $qqsPanelController;
                final /* synthetic */ QSPanelController $qsPanelController;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C08691(QSPanelController qSPanelController, QuickQSPanelController quickQSPanelController, Continuation continuation) {
                    super(2, continuation);
                    this.$qsPanelController = qSPanelController;
                    this.$qqsPanelController = quickQSPanelController;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new C08691(this.$qsPanelController, this.$qqsPanelController, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((C08691) create((CornerOutlineProvider) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.throwOnFailure(obj);
                    QSPanelController qSPanelController = this.$qsPanelController;
                    List<SpanSize> list = QSConstant.tileType;
                    qSPanelController.updateOutline(list);
                    this.$qqsPanelController.updateOutline(list);
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(QSPanelController qSPanelController, QuickQSPanelController quickQSPanelController, Continuation continuation) {
                super(2, continuation);
                this.$qsPanelController = qSPanelController;
                this.$qqsPanelController = quickQSPanelController;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass2(this.$qsPanelController, this.$qqsPanelController, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    StateFlow stateFlow = StdQSResPool.tileOutline;
                    C08691 c08691 = new C08691(this.$qsPanelController, this.$qqsPanelController, null);
                    this.label = 1;
                    if (FlowKt.collectLatest(stateFlow, c08691, this) == coroutine_suspended) {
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
        /* renamed from: com.oplus.systemui.qs.res.domain.util.StdQSTileViewBinder$collectTileViewRes$1$3, reason: invalid class name */
        final class AnonymousClass3 extends SuspendLambda implements Function2 {
            final /* synthetic */ QuickQSPanelController $qqsPanelController;
            final /* synthetic */ QSPanelController $qsPanelController;
            int label;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.oplus.systemui.qs.res.domain.util.StdQSTileViewBinder$collectTileViewRes$1$3$1, reason: invalid class name and collision with other inner class name */
            final class C08701 extends SuspendLambda implements Function2 {
                final /* synthetic */ QuickQSPanelController $qqsPanelController;
                final /* synthetic */ QSPanelController $qsPanelController;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C08701(QSPanelController qSPanelController, QuickQSPanelController quickQSPanelController, Continuation continuation) {
                    super(2, continuation);
                    this.$qsPanelController = qSPanelController;
                    this.$qqsPanelController = quickQSPanelController;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new C08701(this.$qsPanelController, this.$qqsPanelController, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((C08701) create((TileIconColorState) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.throwOnFailure(obj);
                    this.$qsPanelController.updateIconTint();
                    this.$qqsPanelController.updateIconTint();
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass3(QSPanelController qSPanelController, QuickQSPanelController quickQSPanelController, Continuation continuation) {
                super(2, continuation);
                this.$qsPanelController = qSPanelController;
                this.$qqsPanelController = quickQSPanelController;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass3(this.$qsPanelController, this.$qqsPanelController, continuation);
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
                    StateFlow stateFlow = StdQSResPool.tileIconColorState;
                    C08701 c08701 = new C08701(this.$qsPanelController, this.$qqsPanelController, null);
                    this.label = 1;
                    if (FlowKt.collectLatest(stateFlow, c08701, this) == coroutine_suspended) {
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
        /* renamed from: com.oplus.systemui.qs.res.domain.util.StdQSTileViewBinder$collectTileViewRes$1$4, reason: invalid class name */
        final class AnonymousClass4 extends SuspendLambda implements Function2 {
            final /* synthetic */ QuickQSPanelController $qqsPanelController;
            final /* synthetic */ QSPanelController $qsPanelController;
            int label;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.oplus.systemui.qs.res.domain.util.StdQSTileViewBinder$collectTileViewRes$1$4$1, reason: invalid class name and collision with other inner class name */
            final class C08711 extends SuspendLambda implements Function2 {
                final /* synthetic */ QuickQSPanelController $qqsPanelController;
                final /* synthetic */ QSPanelController $qsPanelController;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C08711(QSPanelController qSPanelController, QuickQSPanelController quickQSPanelController, Continuation continuation) {
                    super(2, continuation);
                    this.$qsPanelController = qSPanelController;
                    this.$qqsPanelController = quickQSPanelController;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new C08711(this.$qsPanelController, this.$qqsPanelController, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((C08711) create((QSDrawableBuilder) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.throwOnFailure(obj);
                    QSPanelController qSPanelController = this.$qsPanelController;
                    List<SpanSize> list = QSConstant.highlightTileType;
                    qSPanelController.updateDrawable(list);
                    this.$qqsPanelController.updateDrawable(list);
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass4(QSPanelController qSPanelController, QuickQSPanelController quickQSPanelController, Continuation continuation) {
                super(2, continuation);
                this.$qsPanelController = qSPanelController;
                this.$qqsPanelController = quickQSPanelController;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass4(this.$qsPanelController, this.$qqsPanelController, continuation);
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
                    StateFlow stateFlow = StdQSResPool.highlightTileViewDrawable;
                    C08711 c08711 = new C08711(this.$qsPanelController, this.$qqsPanelController, null);
                    this.label = 1;
                    if (FlowKt.collectLatest(stateFlow, c08711, this) == coroutine_suspended) {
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
        /* renamed from: com.oplus.systemui.qs.res.domain.util.StdQSTileViewBinder$collectTileViewRes$1$5, reason: invalid class name */
        final class AnonymousClass5 extends SuspendLambda implements Function2 {
            final /* synthetic */ QuickQSPanelController $qqsPanelController;
            final /* synthetic */ QSPanelController $qsPanelController;
            int label;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.oplus.systemui.qs.res.domain.util.StdQSTileViewBinder$collectTileViewRes$1$5$1, reason: invalid class name and collision with other inner class name */
            final class C08721 extends SuspendLambda implements Function2 {
                final /* synthetic */ QuickQSPanelController $qqsPanelController;
                final /* synthetic */ QSPanelController $qsPanelController;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C08721(QSPanelController qSPanelController, QuickQSPanelController quickQSPanelController, Continuation continuation) {
                    super(2, continuation);
                    this.$qsPanelController = qSPanelController;
                    this.$qqsPanelController = quickQSPanelController;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new C08721(this.$qsPanelController, this.$qqsPanelController, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((C08721) create((CornerOutlineProvider) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.throwOnFailure(obj);
                    QSPanelController qSPanelController = this.$qsPanelController;
                    List<SpanSize> list = QSConstant.highlightTileType;
                    qSPanelController.updateOutline(list);
                    this.$qqsPanelController.updateOutline(list);
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass5(QSPanelController qSPanelController, QuickQSPanelController quickQSPanelController, Continuation continuation) {
                super(2, continuation);
                this.$qsPanelController = qSPanelController;
                this.$qqsPanelController = quickQSPanelController;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass5(this.$qsPanelController, this.$qqsPanelController, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass5) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    StateFlow stateFlow = StdQSResPool.highLightTileOutline;
                    C08721 c08721 = new C08721(this.$qsPanelController, this.$qqsPanelController, null);
                    this.label = 1;
                    if (FlowKt.collectLatest(stateFlow, c08721, this) == coroutine_suspended) {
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
        public C22301(QSPanelController qSPanelController, QuickQSPanelController quickQSPanelController, Continuation continuation) {
            super(2, continuation);
            this.$qsPanelController = qSPanelController;
            this.$qqsPanelController = quickQSPanelController;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C22301 c22301 = new C22301(this.$qsPanelController, this.$qqsPanelController, continuation);
            c22301.L$0 = obj;
            return c22301;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C22301) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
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
            BuildersKt.launch$default(coroutineScope, null, null, new C08671(this.$qsPanelController, this.$qqsPanelController, null), 3);
            BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass2(this.$qsPanelController, this.$qqsPanelController, null), 3);
            BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass3(this.$qsPanelController, this.$qqsPanelController, null), 3);
            BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass4(this.$qsPanelController, this.$qqsPanelController, null), 3);
            BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass5(this.$qsPanelController, this.$qqsPanelController, null), 3);
            return Unit.INSTANCE;
        }
    }

    public static final void collectFooterButton(OplusQSFooterViewController oplusQSFooterViewController, LifecycleOwner lifecycleOwner) {
        if (oplusQSFooterViewController == null) {
            return;
        }
        BuildersKt.launch$default(LifecycleOwnerKt.getLifecycleScope(lifecycleOwner), null, null, new AnonymousClass1(oplusQSFooterViewController, null), 3);
    }

    public static final void collectMediaPanelRes(OplusQSTileMediaContainerController oplusQSTileMediaContainerController, LifecycleOwner lifecycleOwner) {
        if (oplusQSTileMediaContainerController == null) {
            return;
        }
        BuildersKt.launch$default(LifecycleOwnerKt.getLifecycleScope(lifecycleOwner), null, null, new C22281(oplusQSTileMediaContainerController, null), 3);
    }

    public static final void collectSecurityFooter(OplusQSBottomViewController oplusQSBottomViewController, LifecycleOwner lifecycleOwner) {
        BuildersKt.launch$default(LifecycleOwnerKt.getLifecycleScope(lifecycleOwner), null, null, new C22291(oplusQSBottomViewController, null), 3);
    }

    public static final void collectTileViewRes(QSPanelController qSPanelController, QuickQSPanelController quickQSPanelController, LifecycleOwner lifecycleOwner) {
        BuildersKt.launch$default(LifecycleOwnerKt.getLifecycleScope(lifecycleOwner), null, null, new C22301(qSPanelController, quickQSPanelController, null), 3);
    }
}
