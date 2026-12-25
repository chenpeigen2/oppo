package com.android.systemui.scene.domain.interactor;

import android.util.Log;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.ui.unit.IntRect;
import androidx.fragment.app.Fragment$5$$ExternalSyntheticOutline0;
import com.android.compose.animation.scene.OverlayKey;
import com.android.settingslib.bluetooth.BluetoothUtils$$ExternalSyntheticOutline0;
import com.android.systemui.CoreStartable;
import com.android.systemui.lifecycle.ExclusiveActivatable;
import com.android.systemui.scene.data.repository.DualShadeEducationRepository;
import com.android.systemui.scene.domain.model.DualShadeEducationModel;
import com.android.systemui.scene.shared.model.DualShadeEducationElement;
import com.android.systemui.shade.domain.interactor.ShadeModeInteractor;
import com.android.systemui.user.domain.interactor.SelectedUserInteractor;
import java.lang.invoke.VarHandle;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class DualShadeEducationInteractor extends ExclusiveActivatable implements CoreStartable {
    public static final Companion Companion = new Companion();
    private static final String TAG = "DualShadeEducation";
    private final CoroutineScope backgroundScope;
    private final DualShadeEducationRepository repository;
    private final SceneInteractor sceneInteractor;
    private final SelectedUserInteractor selectedUserInteractor;
    private final ShadeModeInteractor shadeModeInteractor;
    private final MutableState isEducationInProgress$delegate = SnapshotStateKt.mutableStateOf(Boolean.FALSE, SnapshotStateKt.structuralEqualityPolicy());
    private final MutableState education$delegate = SnapshotStateKt.mutableStateOf(DualShadeEducationModel.None, SnapshotStateKt.structuralEqualityPolicy());

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static /* synthetic */ void getTOOLTIP_APPEARANCE_DELAY_MS$annotations() {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.scene.domain.interactor.DualShadeEducationInteractor$dismissNotificationsShadeTooltip$2, reason: invalid class name */
    /* loaded from: classes6.dex */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return DualShadeEducationInteractor.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            if (DualShadeEducationInteractor.this.getEducation() == DualShadeEducationModel.ForNotificationsShade) {
                DualShadeEducationInteractor.this.dismissEducation();
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.scene.domain.interactor.DualShadeEducationInteractor$dismissQuickSettingsShadeTooltip$2, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes6.dex */
    final class C15332 extends SuspendLambda implements Function2 {
        int label;

        public C15332(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return DualShadeEducationInteractor.this.new C15332(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C15332) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            if (DualShadeEducationInteractor.this.getEducation() == DualShadeEducationModel.ForQuickSettingsShade) {
                DualShadeEducationInteractor.this.dismissEducation();
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.scene.domain.interactor.DualShadeEducationInteractor$onActivated$2, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes6.dex */
    final class C15342 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.scene.domain.interactor.DualShadeEducationInteractor$onActivated$2$1, reason: invalid class name */
        final class AnonymousClass1 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ DualShadeEducationInteractor this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(DualShadeEducationInteractor dualShadeEducationInteractor, Continuation continuation) {
                super(2, continuation);
                this.this$0 = dualShadeEducationInteractor;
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
                    DualShadeEducationInteractor dualShadeEducationInteractor = this.this$0;
                    this.label = 1;
                    if (DualShadeEducationInteractor.access$hydrateRepository(dualShadeEducationInteractor, this) == coroutine_suspended) {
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
        /* renamed from: com.android.systemui.scene.domain.interactor.DualShadeEducationInteractor$onActivated$2$2, reason: invalid class name and collision with other inner class name */
        final class C03842 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ DualShadeEducationInteractor this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C03842(DualShadeEducationInteractor dualShadeEducationInteractor, Continuation continuation) {
                super(2, continuation);
                this.this$0 = dualShadeEducationInteractor;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C03842(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C03842) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    DualShadeEducationInteractor dualShadeEducationInteractor = this.this$0;
                    this.label = 1;
                    if (DualShadeEducationInteractor.access$showTooltipsAsNeeded(dualShadeEducationInteractor, this) == coroutine_suspended) {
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

        public C15342(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C15342 c15342 = DualShadeEducationInteractor.this.new C15342(continuation);
            c15342.L$0 = obj;
            return c15342;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C15342) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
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
            BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass1(DualShadeEducationInteractor.this, null), 3);
            return BuildersKt.launch$default(coroutineScope, null, null, new C03842(DualShadeEducationInteractor.this, null), 3);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.scene.domain.interactor.DualShadeEducationInteractor$recordNotificationsShadeTooltipImpression$2, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes6.dex */
    final class C15352 extends SuspendLambda implements Function2 {
        int label;

        public C15352(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return DualShadeEducationInteractor.this.new C15352(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C15352) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                DualShadeEducationRepository dualShadeEducationRepository = DualShadeEducationInteractor.this.repository;
                this.label = 1;
                if (dualShadeEducationRepository.setEverShownNotificationsTooltip(true, this) == coroutine_suspended) {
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
    /* renamed from: com.android.systemui.scene.domain.interactor.DualShadeEducationInteractor$recordQuickSettingsShadeTooltipImpression$2, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes6.dex */
    final class C15362 extends SuspendLambda implements Function2 {
        int label;

        public C15362(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return DualShadeEducationInteractor.this.new C15362(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C15362) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                DualShadeEducationRepository dualShadeEducationRepository = DualShadeEducationInteractor.this.repository;
                this.label = 1;
                if (dualShadeEducationRepository.setEverShownQuickSettingsTooltip(true, this) == coroutine_suspended) {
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

    public DualShadeEducationInteractor(CoroutineScope coroutineScope, SceneInteractor sceneInteractor, ShadeModeInteractor shadeModeInteractor, SelectedUserInteractor selectedUserInteractor, DualShadeEducationRepository dualShadeEducationRepository) {
        this.backgroundScope = coroutineScope;
        this.sceneInteractor = sceneInteractor;
        this.shadeModeInteractor = shadeModeInteractor;
        this.selectedUserInteractor = selectedUserInteractor;
        this.repository = dualShadeEducationRepository;
    }

    public static final Object access$hydrateRepository(DualShadeEducationInteractor dualShadeEducationInteractor, Continuation continuation) {
        dualShadeEducationInteractor.getClass();
        DualShadeEducationInteractor$hydrateRepository$2 dualShadeEducationInteractor$hydrateRepository$2 = new DualShadeEducationInteractor$hydrateRepository$2(dualShadeEducationInteractor, null);
        if (Log.isLoggable(TAG, 3)) {
            Log.d(TAG, "Monitoring selected user");
        }
        Object objCollectLatest = FlowKt.collectLatest(dualShadeEducationInteractor.selectedUserInteractor.getSelectedUser(), new DualShadeEducationInteractor$repeatWhenUserSelected$3(dualShadeEducationInteractor$hydrateRepository$2, null), continuation);
        if (objCollectLatest != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            objCollectLatest = Unit.INSTANCE;
        }
        return objCollectLatest == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollectLatest : Unit.INSTANCE;
    }

    public static final Object access$repeatWhenOverlayBecomesHidden(DualShadeEducationInteractor dualShadeEducationInteractor, OverlayKey overlayKey, Function1 function1, SuspendLambda suspendLambda) {
        StateFlow currentOverlays = dualShadeEducationInteractor.sceneInteractor.getCurrentOverlays();
        DualShadeEducationInteractor$repeatWhenOverlayShown$$inlined$map$1 dualShadeEducationInteractor$repeatWhenOverlayShown$$inlined$map$1 = new DualShadeEducationInteractor$repeatWhenOverlayShown$$inlined$map$1(1);
        dualShadeEducationInteractor$repeatWhenOverlayShown$$inlined$map$1.$this_unsafeTransform$inlined = currentOverlays;
        dualShadeEducationInteractor$repeatWhenOverlayShown$$inlined$map$1.$overlay$inlined = overlayKey;
        VarHandle.storeStoreFence();
        Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(dualShadeEducationInteractor$repeatWhenOverlayShown$$inlined$map$1);
        DualShadeEducationInteractor$repeatWhenOverlayBecomesHidden$3 dualShadeEducationInteractor$repeatWhenOverlayBecomesHidden$3 = new DualShadeEducationInteractor$repeatWhenOverlayBecomesHidden$3();
        dualShadeEducationInteractor$repeatWhenOverlayBecomesHidden$3.$cancellable = function1;
        VarHandle.storeStoreFence();
        Object objCollect = flowDistinctUntilChanged.collect(dualShadeEducationInteractor$repeatWhenOverlayBecomesHidden$3, suspendLambda);
        return objCollect == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
    }

    public static final Object access$repeatWhenOverlayShown(DualShadeEducationInteractor dualShadeEducationInteractor, OverlayKey overlayKey, Function1 function1, SuspendLambda suspendLambda) {
        if (Log.isLoggable(TAG, 3)) {
            dualShadeEducationInteractor.getClass();
            BluetoothUtils$$ExternalSyntheticOutline0.m("Waiting for overlay ", overlayKey.getDebugName(), " to be shown", TAG);
        }
        StateFlow currentOverlays = dualShadeEducationInteractor.sceneInteractor.getCurrentOverlays();
        DualShadeEducationInteractor$repeatWhenOverlayShown$$inlined$map$1 dualShadeEducationInteractor$repeatWhenOverlayShown$$inlined$map$1 = new DualShadeEducationInteractor$repeatWhenOverlayShown$$inlined$map$1(0);
        dualShadeEducationInteractor$repeatWhenOverlayShown$$inlined$map$1.$this_unsafeTransform$inlined = currentOverlays;
        dualShadeEducationInteractor$repeatWhenOverlayShown$$inlined$map$1.$overlay$inlined = overlayKey;
        VarHandle.storeStoreFence();
        Object objCollectLatest = FlowKt.collectLatest(FlowKt.distinctUntilChanged(dualShadeEducationInteractor$repeatWhenOverlayShown$$inlined$map$1), new DualShadeEducationInteractor$repeatWhenOverlayShown$4(function1, overlayKey, null), suspendLambda);
        return objCollectLatest == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollectLatest : Unit.INSTANCE;
    }

    public static final Object access$repeatWhenTooltipStillNeedsToBeShown(DualShadeEducationInteractor dualShadeEducationInteractor, OverlayKey overlayKey, Function1 function1, SuspendLambda suspendLambda) {
        dualShadeEducationInteractor.getClass();
        if (Log.isLoggable(TAG, 3)) {
            Fragment$5$$ExternalSyntheticOutline0.m("Monitoring impressions for ", overlayKey.getDebugName(), TAG);
        }
        DualShadeEducationInteractor$$ExternalSyntheticLambda0 dualShadeEducationInteractor$$ExternalSyntheticLambda0 = new DualShadeEducationInteractor$$ExternalSyntheticLambda0();
        dualShadeEducationInteractor$$ExternalSyntheticLambda0.f$0 = dualShadeEducationInteractor;
        VarHandle.storeStoreFence();
        Flow flowSnapshotFlow = SnapshotStateKt.snapshotFlow(dualShadeEducationInteractor$$ExternalSyntheticLambda0);
        DualShadeEducationInteractor$repeatWhenOverlayShown$$inlined$map$1 dualShadeEducationInteractor$repeatWhenOverlayShown$$inlined$map$1 = new DualShadeEducationInteractor$repeatWhenOverlayShown$$inlined$map$1(2);
        dualShadeEducationInteractor$repeatWhenOverlayShown$$inlined$map$1.$this_unsafeTransform$inlined = flowSnapshotFlow;
        dualShadeEducationInteractor$repeatWhenOverlayShown$$inlined$map$1.$overlay$inlined = overlayKey;
        VarHandle.storeStoreFence();
        Object objCollectLatest = FlowKt.collectLatest(FlowKt.distinctUntilChanged(dualShadeEducationInteractor$repeatWhenOverlayShown$$inlined$map$1), new DualShadeEducationInteractor$repeatWhenTooltipStillNeedsToBeShown$5(function1, null), suspendLambda);
        return objCollectLatest == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollectLatest : Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object access$showTooltip(com.android.systemui.scene.domain.interactor.DualShadeEducationInteractor r8, com.android.compose.animation.scene.OverlayKey r9, com.android.compose.animation.scene.OverlayKey r10, kotlin.coroutines.jvm.internal.ContinuationImpl r11) {
        /*
            r8.getClass()
            java.lang.String r0 = "Done waiting 5000ms, showing tooltip for "
            boolean r1 = r11 instanceof com.android.systemui.scene.domain.interactor.DualShadeEducationInteractor$showTooltip$1
            if (r1 == 0) goto L18
            r1 = r11
            com.android.systemui.scene.domain.interactor.DualShadeEducationInteractor$showTooltip$1 r1 = (com.android.systemui.scene.domain.interactor.DualShadeEducationInteractor$showTooltip$1) r1
            int r2 = r1.label
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L18
            int r2 = r2 - r3
            r1.label = r2
            goto L1d
        L18:
            com.android.systemui.scene.domain.interactor.DualShadeEducationInteractor$showTooltip$1 r1 = new com.android.systemui.scene.domain.interactor.DualShadeEducationInteractor$showTooltip$1
            r1.<init>(r8, r11)
        L1d:
            java.lang.Object r11 = r1.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r3 = r1.label
            r4 = 3
            java.lang.String r5 = "DualShadeEducation"
            r6 = 1
            if (r3 == 0) goto L41
            if (r3 != r6) goto L3a
            java.lang.Object r9 = r1.L$1
            r10 = r9
            com.android.compose.animation.scene.OverlayKey r10 = (com.android.compose.animation.scene.OverlayKey) r10
            java.lang.Object r9 = r1.L$0
            com.android.compose.animation.scene.OverlayKey r9 = (com.android.compose.animation.scene.OverlayKey) r9
            kotlin.ResultKt.throwOnFailure(r11)     // Catch: java.util.concurrent.CancellationException -> Lb6
            goto L7f
        L3a:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r8)
            r8 = 0
            return r8
        L41:
            kotlin.ResultKt.throwOnFailure(r11)
            boolean r11 = android.util.Log.isLoggable(r5, r4)     // Catch: java.util.concurrent.CancellationException -> Lb6
            if (r11 == 0) goto L69
            java.lang.String r11 = r9.getDebugName()     // Catch: java.util.concurrent.CancellationException -> Lb6
            java.lang.String r3 = r10.getDebugName()     // Catch: java.util.concurrent.CancellationException -> Lb6
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch: java.util.concurrent.CancellationException -> Lb6
            r7.<init>()     // Catch: java.util.concurrent.CancellationException -> Lb6
            r7.append(r11)     // Catch: java.util.concurrent.CancellationException -> Lb6
            java.lang.String r11 = " shown, waiting 5000ms before starting to educate about "
            r7.append(r11)     // Catch: java.util.concurrent.CancellationException -> Lb6
            r7.append(r3)     // Catch: java.util.concurrent.CancellationException -> Lb6
            java.lang.String r11 = r7.toString()     // Catch: java.util.concurrent.CancellationException -> Lb6
            android.util.Log.d(r5, r11)     // Catch: java.util.concurrent.CancellationException -> Lb6
        L69:
            r8.setEducationInProgress(r6)     // Catch: java.util.concurrent.CancellationException -> Lb6
            java.lang.Object r9 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r9)     // Catch: java.util.concurrent.CancellationException -> Lb6
            r1.L$0 = r9     // Catch: java.util.concurrent.CancellationException -> Lb6
            r1.L$1 = r10     // Catch: java.util.concurrent.CancellationException -> Lb6
            r1.label = r6     // Catch: java.util.concurrent.CancellationException -> Lb6
            r6 = 5000(0x1388, double:2.4703E-320)
            java.lang.Object r9 = kotlinx.coroutines.DelayKt.delay(r6, r1)     // Catch: java.util.concurrent.CancellationException -> Lb6
            if (r9 != r2) goto L7f
            return r2
        L7f:
            boolean r9 = android.util.Log.isLoggable(r5, r4)     // Catch: java.util.concurrent.CancellationException -> Lb6
            if (r9 == 0) goto L98
            java.lang.String r9 = r10.getDebugName()     // Catch: java.util.concurrent.CancellationException -> Lb6
            java.lang.StringBuilder r11 = new java.lang.StringBuilder     // Catch: java.util.concurrent.CancellationException -> Lb6
            r11.<init>(r0)     // Catch: java.util.concurrent.CancellationException -> Lb6
            r11.append(r9)     // Catch: java.util.concurrent.CancellationException -> Lb6
            java.lang.String r9 = r11.toString()     // Catch: java.util.concurrent.CancellationException -> Lb6
            android.util.Log.d(r5, r9)     // Catch: java.util.concurrent.CancellationException -> Lb6
        L98:
            com.android.systemui.scene.domain.model.DualShadeEducationModel r9 = com.android.systemui.scene.domain.model.DualShadeEducationModel.None     // Catch: java.util.concurrent.CancellationException -> Lb6
            r8.setEducation(r9)     // Catch: java.util.concurrent.CancellationException -> Lb6
            com.android.compose.animation.scene.OverlayKey r11 = com.android.systemui.scene.shared.model.Overlays.NotificationsShade     // Catch: java.util.concurrent.CancellationException -> Lb6
            boolean r11 = kotlin.jvm.internal.Intrinsics.areEqual(r10, r11)     // Catch: java.util.concurrent.CancellationException -> Lb6
            if (r11 == 0) goto La8
            com.android.systemui.scene.domain.model.DualShadeEducationModel r9 = com.android.systemui.scene.domain.model.DualShadeEducationModel.ForNotificationsShade     // Catch: java.util.concurrent.CancellationException -> Lb6
            goto Lb2
        La8:
            com.android.compose.animation.scene.OverlayKey r11 = com.android.systemui.scene.shared.model.Overlays.QuickSettingsShade     // Catch: java.util.concurrent.CancellationException -> Lb6
            boolean r11 = kotlin.jvm.internal.Intrinsics.areEqual(r10, r11)     // Catch: java.util.concurrent.CancellationException -> Lb6
            if (r11 == 0) goto Lb2
            com.android.systemui.scene.domain.model.DualShadeEducationModel r9 = com.android.systemui.scene.domain.model.DualShadeEducationModel.ForQuickSettingsShade     // Catch: java.util.concurrent.CancellationException -> Lb6
        Lb2:
            r8.setEducation(r9)     // Catch: java.util.concurrent.CancellationException -> Lb6
            goto Lca
        Lb6:
            boolean r9 = android.util.Log.isLoggable(r5, r4)
            if (r9 == 0) goto Lc7
            java.lang.String r9 = r10.getDebugName()
            java.lang.String r10 = "Canceled education for "
            java.lang.String r11 = ", resetting state"
            com.android.settingslib.bluetooth.BluetoothUtils$$ExternalSyntheticOutline0.m(r10, r9, r11, r5)
        Lc7:
            r8.dismissEducation()
        Lca:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.scene.domain.interactor.DualShadeEducationInteractor.access$showTooltip(com.android.systemui.scene.domain.interactor.DualShadeEducationInteractor, com.android.compose.animation.scene.OverlayKey, com.android.compose.animation.scene.OverlayKey, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public static final Object access$showTooltipsAsNeeded(DualShadeEducationInteractor dualShadeEducationInteractor, Continuation continuation) {
        dualShadeEducationInteractor.getClass();
        DualShadeEducationInteractor$showTooltipsAsNeeded$2 dualShadeEducationInteractor$showTooltipsAsNeeded$2 = new DualShadeEducationInteractor$showTooltipsAsNeeded$2(dualShadeEducationInteractor, null);
        if (Log.isLoggable(TAG, 3)) {
            Log.d(TAG, "Monitoring dual shade mode");
        }
        StateFlow shadeMode = dualShadeEducationInteractor.shadeModeInteractor.getShadeMode();
        DualShadeEducationInteractor$repeatWhenDualShadeMode$$inlined$map$1 dualShadeEducationInteractor$repeatWhenDualShadeMode$$inlined$map$1 = new DualShadeEducationInteractor$repeatWhenDualShadeMode$$inlined$map$1();
        dualShadeEducationInteractor$repeatWhenDualShadeMode$$inlined$map$1.$this_unsafeTransform$inlined = shadeMode;
        VarHandle.storeStoreFence();
        Object objCollectLatest = FlowKt.collectLatest(FlowKt.distinctUntilChanged(dualShadeEducationInteractor$repeatWhenDualShadeMode$$inlined$map$1), new DualShadeEducationInteractor$repeatWhenDualShadeMode$4(dualShadeEducationInteractor$showTooltipsAsNeeded$2, null), continuation);
        if (objCollectLatest != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            objCollectLatest = Unit.INSTANCE;
        }
        return objCollectLatest == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollectLatest : Unit.INSTANCE;
    }

    private final void setEducation(DualShadeEducationModel dualShadeEducationModel) {
        this.education$delegate.setValue(dualShadeEducationModel);
    }

    private final void setEducationInProgress(boolean z) {
        this.isEducationInProgress$delegate.setValue(Boolean.valueOf(z));
    }

    public final void dismissEducation() {
        setEducationInProgress(false);
        setEducation(DualShadeEducationModel.None);
    }

    public final void dismissNotificationsShadeTooltip() {
        if (Log.isLoggable(TAG, 3)) {
            Log.d(TAG, "marking notification shade tooltip as dismissed");
        }
        BuildersKt.launch$default(this.backgroundScope, null, null, new AnonymousClass2(null), 3);
    }

    public final void dismissQuickSettingsShadeTooltip() {
        if (Log.isLoggable(TAG, 3)) {
            Log.d(TAG, "marking quick settings shade tooltip as dismissed");
        }
        BuildersKt.launch$default(this.backgroundScope, null, null, new C15332(null), 3);
    }

    public final DualShadeEducationModel getEducation() {
        return (DualShadeEducationModel) this.education$delegate.getValue();
    }

    public final Map<DualShadeEducationElement, IntRect> getElementBounds() {
        return this.repository.getElementBounds();
    }

    public final boolean isEducationInProgress() {
        return ((Boolean) this.isEducationInProgress$delegate.getValue()).booleanValue();
    }

    @Override // com.android.systemui.lifecycle.ExclusiveActivatable
    public Object onActivated(Continuation continuation) {
        Object objCoroutineScope = CoroutineScopeKt.coroutineScope(new C15342(null), continuation);
        return objCoroutineScope == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCoroutineScope : Unit.INSTANCE;
    }

    public final void onDualShadeEducationElementBoundsChange(DualShadeEducationElement dualShadeEducationElement, IntRect intRect) {
        this.repository.setElementBounds(dualShadeEducationElement, intRect);
    }

    public final void recordNotificationsShadeTooltipImpression() {
        if (Log.isLoggable(TAG, 3)) {
            Log.d(TAG, "recording notification shade tooltip impression");
        }
        BuildersKt.launch$default(this.backgroundScope, null, null, new C15352(null), 3);
    }

    public final void recordQuickSettingsShadeTooltipImpression() {
        if (Log.isLoggable(TAG, 3)) {
            Log.d(TAG, "recording quick settings shade tooltip impression");
        }
        BuildersKt.launch$default(this.backgroundScope, null, null, new C15362(null), 3);
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
    }
}
