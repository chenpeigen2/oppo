package com.android.systemui.statusbar.notification.ui.viewbinder;

import android.graphics.RectF;
import androidx.compose.foundation.gestures.DefaultDraggableAnchors$$ExternalSyntheticOutline0;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.shade.domain.interactor.ShadeStatusBarComponentsInteractor;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.shared.HeadsUpRowKey;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout;
import com.android.systemui.statusbar.notification.stack.ui.viewmodel.NotificationListViewModel;
import com.android.systemui.util.kotlin.FlowKt;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.collections.SetsKt___SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class HeadsUpNotificationViewBinder {
    private final ShadeStatusBarComponentsInteractor shadeStatusBarComponentsInteractor;
    private final NotificationListViewModel viewModel;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.ui.viewbinder.HeadsUpNotificationViewBinder$bindHeadsUpNotifications$2, reason: invalid class name */
    /* loaded from: classes7.dex */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ NotificationStackScrollLayout $parentView;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ HeadsUpNotificationViewBinder this$0;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.statusbar.notification.ui.viewbinder.HeadsUpNotificationViewBinder$bindHeadsUpNotifications$2$1, reason: invalid class name */
        final class AnonymousClass1 extends SuspendLambda implements Function2 {
            final /* synthetic */ NotificationStackScrollLayout $parentView;
            Object L$0;
            int label;
            final /* synthetic */ HeadsUpNotificationViewBinder this$0;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.android.systemui.statusbar.notification.ui.viewbinder.HeadsUpNotificationViewBinder$bindHeadsUpNotifications$2$1$3, reason: invalid class name */
            final /* synthetic */ class AnonymousClass3 extends AdaptedFunctionReference implements Function4 {
                public static final AnonymousClass3 INSTANCE = new AnonymousClass3();

                public AnonymousClass3() {
                    super(4, Triple.class, "<init>", "<init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V", 4);
                }

                @Override // kotlin.jvm.functions.Function4
                public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                    return new Triple((Set) obj, (Set) obj2, (Map) obj3);
                }
            }

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.android.systemui.statusbar.notification.ui.viewbinder.HeadsUpNotificationViewBinder$bindHeadsUpNotifications$2$1$6, reason: invalid class name */
            final /* synthetic */ class AnonymousClass6 extends AdaptedFunctionReference implements Function3 {
                public static final AnonymousClass6 INSTANCE = new AnonymousClass6();

                public AnonymousClass6() {
                    super(3, Pair.class, "<init>", "<init>(Ljava/lang/Object;Ljava/lang/Object;)V", 4);
                }

                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return new Pair((Triple) obj, Boxing.boxBoolean(((Boolean) obj2).booleanValue()));
                }
            }

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.android.systemui.statusbar.notification.ui.viewbinder.HeadsUpNotificationViewBinder$bindHeadsUpNotifications$2$1$7, reason: invalid class name */
            public final class AnonymousClass7 implements FlowCollector {
                public /* synthetic */ NotificationStackScrollLayout $parentView;
                public /* synthetic */ Ref$ObjectRef $previousKeys;
                public /* synthetic */ HeadsUpNotificationViewBinder this$0;

                /* JADX WARN: Type inference failed for: r2v1, types: [T, java.util.Set] */
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    Pair pair = (Pair) obj;
                    NotificationStackScrollLayout notificationStackScrollLayout = this.$parentView;
                    HeadsUpNotificationViewBinder headsUpNotificationViewBinder = this.this$0;
                    Triple triple = (Triple) pair.component1();
                    boolean zBooleanValue = ((Boolean) pair.component2()).booleanValue();
                    ?? r2 = (Set) triple.getFirst();
                    Set set = (Set) triple.getSecond();
                    Map map = (Map) triple.getThird();
                    Iterable iterable = (Iterable) r2;
                    Set setUnion = CollectionsKt___CollectionsKt.union(set, iterable);
                    Ref$ObjectRef ref$ObjectRef = this.$previousKeys;
                    Set setMinus = SetsKt___SetsKt.minus(setUnion, (Iterable) ref$ObjectRef.element);
                    Set setMinus2 = SetsKt___SetsKt.minus((Set) ref$ObjectRef.element, iterable);
                    ref$ObjectRef.element = r2;
                    if (zBooleanValue) {
                        Iterator it = setMinus.iterator();
                        while (it.hasNext()) {
                            ExpandableNotificationRow expandableNotificationRowAccess$obtainView = HeadsUpNotificationViewBinder.access$obtainView(headsUpNotificationViewBinder, (HeadsUpRowKey) it.next());
                            notificationStackScrollLayout.generateHeadsUpAnimation(expandableNotificationRowAccess$obtainView, true, (RectF) map.get(expandableNotificationRowAccess$obtainView.getKey()));
                        }
                        Iterator it2 = setMinus2.iterator();
                        while (it2.hasNext()) {
                            ExpandableNotificationRow expandableNotificationRowAccess$obtainView2 = HeadsUpNotificationViewBinder.access$obtainView(headsUpNotificationViewBinder, (HeadsUpRowKey) it2.next());
                            RectF rectF = (RectF) map.get(expandableNotificationRowAccess$obtainView2.getKey());
                            if (!notificationStackScrollLayout.mIsBeingDragged) {
                                notificationStackScrollLayout.generateHeadsUpAnimation(expandableNotificationRowAccess$obtainView2, false, rectF);
                            }
                            expandableNotificationRowAccess$obtainView2.markHeadsUpSeen();
                        }
                    }
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(NotificationStackScrollLayout notificationStackScrollLayout, HeadsUpNotificationViewBinder headsUpNotificationViewBinder, Continuation continuation) {
                super(2, continuation);
                this.this$0 = headsUpNotificationViewBinder;
                this.$parentView = notificationStackScrollLayout;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass1(this.$parentView, this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            /* JADX WARN: Type inference failed for: r1v1, types: [T, java.util.Set] */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    Ref$ObjectRef ref$ObjectRefM = DefaultDraggableAnchors$$ExternalSyntheticOutline0.m(obj);
                    ref$ObjectRefM.element = SetsKt__SetsKt.emptySet();
                    Flow flowSample = FlowKt.sample(kotlinx.coroutines.flow.FlowKt.combine(this.this$0.viewModel.getPinnedHeadsUpRowKeys(), this.this$0.viewModel.getActiveHeadsUpRowKeys(), HeadsUpNotificationViewBinder.access$visibleNotificationChipsWithBounds(this.this$0), AnonymousClass3.INSTANCE), this.this$0.viewModel.getHeadsUpAnimationsEnabled(), AnonymousClass6.INSTANCE);
                    HeadsUpNotificationViewBinder headsUpNotificationViewBinder = this.this$0;
                    NotificationStackScrollLayout notificationStackScrollLayout = this.$parentView;
                    AnonymousClass7 anonymousClass7 = new AnonymousClass7();
                    anonymousClass7.$previousKeys = ref$ObjectRefM;
                    anonymousClass7.this$0 = headsUpNotificationViewBinder;
                    anonymousClass7.$parentView = notificationStackScrollLayout;
                    VarHandle.storeStoreFence();
                    this.L$0 = SpillingKt.nullOutSpilledVariable(ref$ObjectRefM);
                    this.label = 1;
                    if (flowSample.collect(anonymousClass7, this) == coroutine_suspended) {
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
        /* renamed from: com.android.systemui.statusbar.notification.ui.viewbinder.HeadsUpNotificationViewBinder$bindHeadsUpNotifications$2$2, reason: invalid class name and collision with other inner class name */
        final class C04982 extends SuspendLambda implements Function2 {
            final /* synthetic */ NotificationStackScrollLayout $parentView;
            int label;
            final /* synthetic */ HeadsUpNotificationViewBinder this$0;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.android.systemui.statusbar.notification.ui.viewbinder.HeadsUpNotificationViewBinder$bindHeadsUpNotifications$2$2$1, reason: invalid class name */
            public final class AnonymousClass1 implements FlowCollector {
                public /* synthetic */ NotificationStackScrollLayout $parentView;
                public /* synthetic */ HeadsUpNotificationViewBinder this$0;

                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    HeadsUpRowKey headsUpRowKey = (HeadsUpRowKey) obj;
                    this.$parentView.setTopHeadsUpRow(headsUpRowKey != null ? HeadsUpNotificationViewBinder.access$obtainView(this.this$0, headsUpRowKey) : null);
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C04982(NotificationStackScrollLayout notificationStackScrollLayout, HeadsUpNotificationViewBinder headsUpNotificationViewBinder, Continuation continuation) {
                super(2, continuation);
                this.this$0 = headsUpNotificationViewBinder;
                this.$parentView = notificationStackScrollLayout;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C04982(this.$parentView, this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C04982) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Flow topHeadsUpRow = this.this$0.viewModel.getTopHeadsUpRow();
                    NotificationStackScrollLayout notificationStackScrollLayout = this.$parentView;
                    HeadsUpNotificationViewBinder headsUpNotificationViewBinder = this.this$0;
                    AnonymousClass1 anonymousClass1 = new AnonymousClass1();
                    anonymousClass1.$parentView = notificationStackScrollLayout;
                    anonymousClass1.this$0 = headsUpNotificationViewBinder;
                    VarHandle.storeStoreFence();
                    this.label = 1;
                    if (topHeadsUpRow.collect(anonymousClass1, this) == coroutine_suspended) {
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
        /* renamed from: com.android.systemui.statusbar.notification.ui.viewbinder.HeadsUpNotificationViewBinder$bindHeadsUpNotifications$2$3, reason: invalid class name */
        final class AnonymousClass3 extends SuspendLambda implements Function2 {
            final /* synthetic */ NotificationStackScrollLayout $parentView;
            int label;
            final /* synthetic */ HeadsUpNotificationViewBinder this$0;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.android.systemui.statusbar.notification.ui.viewbinder.HeadsUpNotificationViewBinder$bindHeadsUpNotifications$2$3$1, reason: invalid class name */
            public final class AnonymousClass1 implements FlowCollector {
                public /* synthetic */ Object $parentView;
                public final /* synthetic */ int $r8$classId;

                public /* synthetic */ AnonymousClass1(int i) {
                    this.$r8$classId = i;
                }

                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    switch (this.$r8$classId) {
                        case 0:
                            ((NotificationStackScrollLayout) this.$parentView).setInHeadsUpPinnedMode(((Boolean) obj).booleanValue());
                            break;
                        default:
                            ((HeadsUpNotificationViewBinder) this.$parentView).viewModel.setHeadsUpAnimatingAway(((Boolean) obj).booleanValue());
                            break;
                    }
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass3(NotificationStackScrollLayout notificationStackScrollLayout, HeadsUpNotificationViewBinder headsUpNotificationViewBinder, Continuation continuation) {
                super(2, continuation);
                this.this$0 = headsUpNotificationViewBinder;
                this.$parentView = notificationStackScrollLayout;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass3(this.$parentView, this.this$0, continuation);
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
                    Flow hasPinnedHeadsUpRow = this.this$0.viewModel.getHasPinnedHeadsUpRow();
                    NotificationStackScrollLayout notificationStackScrollLayout = this.$parentView;
                    AnonymousClass1 anonymousClass1 = new AnonymousClass1(0);
                    anonymousClass1.$parentView = notificationStackScrollLayout;
                    VarHandle.storeStoreFence();
                    this.label = 1;
                    if (hasPinnedHeadsUpRow.collect(anonymousClass1, this) == coroutine_suspended) {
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
        /* renamed from: com.android.systemui.statusbar.notification.ui.viewbinder.HeadsUpNotificationViewBinder$bindHeadsUpNotifications$2$4, reason: invalid class name */
        final class AnonymousClass4 extends SuspendLambda implements Function2 {
            final /* synthetic */ NotificationStackScrollLayout $parentView;
            int label;
            final /* synthetic */ HeadsUpNotificationViewBinder this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass4(NotificationStackScrollLayout notificationStackScrollLayout, HeadsUpNotificationViewBinder headsUpNotificationViewBinder, Continuation continuation) {
                super(2, continuation);
                this.$parentView = notificationStackScrollLayout;
                this.this$0 = headsUpNotificationViewBinder;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass4(this.$parentView, this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass4) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                int i2 = 1;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Flow flowConflatedCallbackFlow = FlowConflatedKt.conflatedCallbackFlow(new HeadsUpNotificationViewBinderKt$isHeadsUpAnimatingAway$1(this.$parentView, null));
                    HeadsUpNotificationViewBinder headsUpNotificationViewBinder = this.this$0;
                    AnonymousClass3.AnonymousClass1 anonymousClass1 = new AnonymousClass3.AnonymousClass1(i2);
                    anonymousClass1.$parentView = headsUpNotificationViewBinder;
                    VarHandle.storeStoreFence();
                    this.label = 1;
                    if (flowConflatedCallbackFlow.collect(anonymousClass1, this) == coroutine_suspended) {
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
        public AnonymousClass2(NotificationStackScrollLayout notificationStackScrollLayout, HeadsUpNotificationViewBinder headsUpNotificationViewBinder, Continuation continuation) {
            super(2, continuation);
            this.this$0 = headsUpNotificationViewBinder;
            this.$parentView = notificationStackScrollLayout;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$parentView, this.this$0, continuation);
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
            CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass1(this.$parentView, this.this$0, null), 7);
            CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new C04982(this.$parentView, this.this$0, null), 7);
            CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass3(this.$parentView, this.this$0, null), 7);
            CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass4(this.$parentView, this.this$0, null), 7);
            return Unit.INSTANCE;
        }
    }

    public HeadsUpNotificationViewBinder(NotificationListViewModel notificationListViewModel, ShadeStatusBarComponentsInteractor shadeStatusBarComponentsInteractor) {
        this.viewModel = notificationListViewModel;
        this.shadeStatusBarComponentsInteractor = shadeStatusBarComponentsInteractor;
    }

    public static final ExpandableNotificationRow access$obtainView(HeadsUpNotificationViewBinder headsUpNotificationViewBinder, HeadsUpRowKey headsUpRowKey) {
        return (ExpandableNotificationRow) headsUpNotificationViewBinder.viewModel.elementKeyFor(headsUpRowKey);
    }

    public static final Flow access$visibleNotificationChipsWithBounds(HeadsUpNotificationViewBinder headsUpNotificationViewBinder) {
        return kotlinx.coroutines.flow.FlowKt.transformLatest(headsUpNotificationViewBinder.shadeStatusBarComponentsInteractor.getOngoingActivityChipsViewModel(), new HeadsUpNotificationViewBinder$visibleNotificationChipsWithBounds$$inlined$flatMapLatest$1(3, null));
    }

    public Object bindHeadsUpNotifications(NotificationStackScrollLayout notificationStackScrollLayout, Continuation continuation) {
        Object objCoroutineScope = CoroutineScopeKt.coroutineScope(new AnonymousClass2(notificationStackScrollLayout, this, null), continuation);
        return objCoroutineScope == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCoroutineScope : Unit.INSTANCE;
    }
}
