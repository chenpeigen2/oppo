package com.android.systemui.scene.domain.interactor;

import android.util.Log;
import com.android.compose.animation.scene.OverlayKey;
import com.android.settingslib.volume.MediaSessions$MediaControllerRecord$$ExternalSyntheticOutline0;
import com.android.systemui.scene.domain.model.DualShadeEducationModel;
import com.android.systemui.scene.shared.model.Overlays;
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
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class DualShadeEducationInteractor$showTooltipsAsNeeded$2 extends SuspendLambda implements Function1 {
    int label;
    final /* synthetic */ DualShadeEducationInteractor this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.scene.domain.interactor.DualShadeEducationInteractor$showTooltipsAsNeeded$2$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ DualShadeEducationInteractor this$0;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.scene.domain.interactor.DualShadeEducationInteractor$showTooltipsAsNeeded$2$1$1, reason: invalid class name and collision with other inner class name */
        final class C03851 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ DualShadeEducationInteractor this$0;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.android.systemui.scene.domain.interactor.DualShadeEducationInteractor$showTooltipsAsNeeded$2$1$1$1, reason: invalid class name and collision with other inner class name */
            final class C03861 extends SuspendLambda implements Function1 {
                int label;
                final /* synthetic */ DualShadeEducationInteractor this$0;

                /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                /* renamed from: com.android.systemui.scene.domain.interactor.DualShadeEducationInteractor$showTooltipsAsNeeded$2$1$1$1$1, reason: invalid class name and collision with other inner class name */
                final class C03871 extends SuspendLambda implements Function1 {
                    int label;
                    final /* synthetic */ DualShadeEducationInteractor this$0;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C03871(DualShadeEducationInteractor dualShadeEducationInteractor, Continuation continuation) {
                        super(1, continuation);
                        this.this$0 = dualShadeEducationInteractor;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation create(Continuation continuation) {
                        return new C03871(this.this$0, continuation);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ((C03871) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
                    }

                    /* JADX WARN: Code restructure failed: missing block: B:14:0x003b, code lost:
                    
                        if (com.android.systemui.scene.domain.interactor.DualShadeEducationInteractor.access$showTooltip(r5, r1, r3, r4) == r0) goto L15;
                     */
                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                        /*
                            r4 = this;
                            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                            int r1 = r4.label
                            r2 = 2
                            r3 = 1
                            if (r1 == 0) goto L1d
                            if (r1 == r3) goto L19
                            if (r1 != r2) goto L12
                            kotlin.ResultKt.throwOnFailure(r5)
                            goto L3e
                        L12:
                            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                            okio.Path$$ExternalSyntheticBUOutline0.m$1(r4)
                            r4 = 0
                            return r4
                        L19:
                            kotlin.ResultKt.throwOnFailure(r5)
                            goto L2f
                        L1d:
                            kotlin.ResultKt.throwOnFailure(r5)
                            com.android.systemui.scene.domain.interactor.DualShadeEducationInteractor r5 = r4.this$0
                            com.android.systemui.scene.data.repository.DualShadeEducationRepository r5 = com.android.systemui.scene.domain.interactor.DualShadeEducationInteractor.access$getRepository$p(r5)
                            r4.label = r3
                            java.lang.Object r5 = r5.setEverShownQuickSettingsShade(r3, r4)
                            if (r5 != r0) goto L2f
                            goto L3d
                        L2f:
                            com.android.systemui.scene.domain.interactor.DualShadeEducationInteractor r5 = r4.this$0
                            com.android.compose.animation.scene.OverlayKey r1 = com.android.systemui.scene.shared.model.Overlays.QuickSettingsShade
                            com.android.compose.animation.scene.OverlayKey r3 = com.android.systemui.scene.shared.model.Overlays.NotificationsShade
                            r4.label = r2
                            java.lang.Object r4 = com.android.systemui.scene.domain.interactor.DualShadeEducationInteractor.access$showTooltip(r5, r1, r3, r4)
                            if (r4 != r0) goto L3e
                        L3d:
                            return r0
                        L3e:
                            kotlin.Unit r4 = kotlin.Unit.INSTANCE
                            return r4
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.scene.domain.interactor.DualShadeEducationInteractor$showTooltipsAsNeeded$2.AnonymousClass1.C03851.C03861.C03871.invokeSuspend(java.lang.Object):java.lang.Object");
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C03861(DualShadeEducationInteractor dualShadeEducationInteractor, Continuation continuation) {
                    super(1, continuation);
                    this.this$0 = dualShadeEducationInteractor;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Continuation continuation) {
                    return new C03861(this.this$0, continuation);
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ((C03861) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        DualShadeEducationInteractor dualShadeEducationInteractor = this.this$0;
                        OverlayKey overlayKey = Overlays.QuickSettingsShade;
                        C03871 c03871 = new C03871(dualShadeEducationInteractor, null);
                        this.label = 1;
                        if (DualShadeEducationInteractor.access$repeatWhenOverlayShown(dualShadeEducationInteractor, overlayKey, c03871, this) == coroutine_suspended) {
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
            public C03851(DualShadeEducationInteractor dualShadeEducationInteractor, Continuation continuation) {
                super(2, continuation);
                this.this$0 = dualShadeEducationInteractor;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C03851(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C03851) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    DualShadeEducationInteractor dualShadeEducationInteractor = this.this$0;
                    OverlayKey overlayKey = Overlays.NotificationsShade;
                    C03861 c03861 = new C03861(dualShadeEducationInteractor, null);
                    this.label = 1;
                    if (DualShadeEducationInteractor.access$repeatWhenTooltipStillNeedsToBeShown(dualShadeEducationInteractor, overlayKey, c03861, this) == coroutine_suspended) {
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
        /* renamed from: com.android.systemui.scene.domain.interactor.DualShadeEducationInteractor$showTooltipsAsNeeded$2$1$2, reason: invalid class name */
        final class AnonymousClass2 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ DualShadeEducationInteractor this$0;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.android.systemui.scene.domain.interactor.DualShadeEducationInteractor$showTooltipsAsNeeded$2$1$2$1, reason: invalid class name and collision with other inner class name */
            final class C03881 extends SuspendLambda implements Function1 {
                int label;
                final /* synthetic */ DualShadeEducationInteractor this$0;

                /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                /* renamed from: com.android.systemui.scene.domain.interactor.DualShadeEducationInteractor$showTooltipsAsNeeded$2$1$2$1$1, reason: invalid class name and collision with other inner class name */
                final class C03891 extends SuspendLambda implements Function1 {
                    int label;
                    final /* synthetic */ DualShadeEducationInteractor this$0;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C03891(DualShadeEducationInteractor dualShadeEducationInteractor, Continuation continuation) {
                        super(1, continuation);
                        this.this$0 = dualShadeEducationInteractor;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation create(Continuation continuation) {
                        return new C03891(this.this$0, continuation);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ((C03891) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
                    }

                    /* JADX WARN: Code restructure failed: missing block: B:14:0x003b, code lost:
                    
                        if (com.android.systemui.scene.domain.interactor.DualShadeEducationInteractor.access$showTooltip(r5, r1, r3, r4) == r0) goto L15;
                     */
                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                        /*
                            r4 = this;
                            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                            int r1 = r4.label
                            r2 = 2
                            r3 = 1
                            if (r1 == 0) goto L1d
                            if (r1 == r3) goto L19
                            if (r1 != r2) goto L12
                            kotlin.ResultKt.throwOnFailure(r5)
                            goto L3e
                        L12:
                            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                            okio.Path$$ExternalSyntheticBUOutline0.m$1(r4)
                            r4 = 0
                            return r4
                        L19:
                            kotlin.ResultKt.throwOnFailure(r5)
                            goto L2f
                        L1d:
                            kotlin.ResultKt.throwOnFailure(r5)
                            com.android.systemui.scene.domain.interactor.DualShadeEducationInteractor r5 = r4.this$0
                            com.android.systemui.scene.data.repository.DualShadeEducationRepository r5 = com.android.systemui.scene.domain.interactor.DualShadeEducationInteractor.access$getRepository$p(r5)
                            r4.label = r3
                            java.lang.Object r5 = r5.setEverShownNotificationsShade(r3, r4)
                            if (r5 != r0) goto L2f
                            goto L3d
                        L2f:
                            com.android.systemui.scene.domain.interactor.DualShadeEducationInteractor r5 = r4.this$0
                            com.android.compose.animation.scene.OverlayKey r1 = com.android.systemui.scene.shared.model.Overlays.NotificationsShade
                            com.android.compose.animation.scene.OverlayKey r3 = com.android.systemui.scene.shared.model.Overlays.QuickSettingsShade
                            r4.label = r2
                            java.lang.Object r4 = com.android.systemui.scene.domain.interactor.DualShadeEducationInteractor.access$showTooltip(r5, r1, r3, r4)
                            if (r4 != r0) goto L3e
                        L3d:
                            return r0
                        L3e:
                            kotlin.Unit r4 = kotlin.Unit.INSTANCE
                            return r4
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.scene.domain.interactor.DualShadeEducationInteractor$showTooltipsAsNeeded$2.AnonymousClass1.AnonymousClass2.C03881.C03891.invokeSuspend(java.lang.Object):java.lang.Object");
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C03881(DualShadeEducationInteractor dualShadeEducationInteractor, Continuation continuation) {
                    super(1, continuation);
                    this.this$0 = dualShadeEducationInteractor;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Continuation continuation) {
                    return new C03881(this.this$0, continuation);
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ((C03881) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        DualShadeEducationInteractor dualShadeEducationInteractor = this.this$0;
                        OverlayKey overlayKey = Overlays.NotificationsShade;
                        C03891 c03891 = new C03891(dualShadeEducationInteractor, null);
                        this.label = 1;
                        if (DualShadeEducationInteractor.access$repeatWhenOverlayShown(dualShadeEducationInteractor, overlayKey, c03891, this) == coroutine_suspended) {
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
            public AnonymousClass2(DualShadeEducationInteractor dualShadeEducationInteractor, Continuation continuation) {
                super(2, continuation);
                this.this$0 = dualShadeEducationInteractor;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass2(this.this$0, continuation);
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
                    DualShadeEducationInteractor dualShadeEducationInteractor = this.this$0;
                    OverlayKey overlayKey = Overlays.QuickSettingsShade;
                    C03881 c03881 = new C03881(dualShadeEducationInteractor, null);
                    this.label = 1;
                    if (DualShadeEducationInteractor.access$repeatWhenTooltipStillNeedsToBeShown(dualShadeEducationInteractor, overlayKey, c03881, this) == coroutine_suspended) {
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
        /* renamed from: com.android.systemui.scene.domain.interactor.DualShadeEducationInteractor$showTooltipsAsNeeded$2$1$3, reason: invalid class name */
        final class AnonymousClass3 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ DualShadeEducationInteractor this$0;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.android.systemui.scene.domain.interactor.DualShadeEducationInteractor$showTooltipsAsNeeded$2$1$3$1, reason: invalid class name and collision with other inner class name */
            final class C03901 extends SuspendLambda implements Function1 {
                int label;
                final /* synthetic */ DualShadeEducationInteractor this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C03901(DualShadeEducationInteractor dualShadeEducationInteractor, Continuation continuation) {
                    super(1, continuation);
                    this.this$0 = dualShadeEducationInteractor;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Continuation continuation) {
                    return new C03901(this.this$0, continuation);
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ((C03901) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.throwOnFailure(obj);
                    if (this.this$0.getEducation() == DualShadeEducationModel.ForQuickSettingsShade) {
                        if (Log.isLoggable("DualShadeEducation", 3)) {
                            MediaSessions$MediaControllerRecord$$ExternalSyntheticOutline0.m(Overlays.NotificationsShade.getDebugName(), " hidden while the tooltip for the other overlay is still showing, hiding tooltip", "DualShadeEducation");
                        }
                        this.this$0.dismissEducation();
                    }
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass3(DualShadeEducationInteractor dualShadeEducationInteractor, Continuation continuation) {
                super(2, continuation);
                this.this$0 = dualShadeEducationInteractor;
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
                    DualShadeEducationInteractor dualShadeEducationInteractor = this.this$0;
                    OverlayKey overlayKey = Overlays.NotificationsShade;
                    C03901 c03901 = new C03901(dualShadeEducationInteractor, null);
                    this.label = 1;
                    if (DualShadeEducationInteractor.access$repeatWhenOverlayBecomesHidden(dualShadeEducationInteractor, overlayKey, c03901, this) == coroutine_suspended) {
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
        /* renamed from: com.android.systemui.scene.domain.interactor.DualShadeEducationInteractor$showTooltipsAsNeeded$2$1$4, reason: invalid class name */
        final class AnonymousClass4 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ DualShadeEducationInteractor this$0;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.android.systemui.scene.domain.interactor.DualShadeEducationInteractor$showTooltipsAsNeeded$2$1$4$1, reason: invalid class name and collision with other inner class name */
            final class C03911 extends SuspendLambda implements Function1 {
                int label;
                final /* synthetic */ DualShadeEducationInteractor this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C03911(DualShadeEducationInteractor dualShadeEducationInteractor, Continuation continuation) {
                    super(1, continuation);
                    this.this$0 = dualShadeEducationInteractor;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Continuation continuation) {
                    return new C03911(this.this$0, continuation);
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ((C03911) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.throwOnFailure(obj);
                    if (this.this$0.getEducation() == DualShadeEducationModel.ForNotificationsShade) {
                        if (Log.isLoggable("DualShadeEducation", 3)) {
                            MediaSessions$MediaControllerRecord$$ExternalSyntheticOutline0.m(Overlays.QuickSettingsShade.getDebugName(), " hidden while the tooltip for the other overlay is still showing, hiding tooltip", "DualShadeEducation");
                        }
                        this.this$0.dismissEducation();
                    }
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass4(DualShadeEducationInteractor dualShadeEducationInteractor, Continuation continuation) {
                super(2, continuation);
                this.this$0 = dualShadeEducationInteractor;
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
                    DualShadeEducationInteractor dualShadeEducationInteractor = this.this$0;
                    OverlayKey overlayKey = Overlays.QuickSettingsShade;
                    C03911 c03911 = new C03911(dualShadeEducationInteractor, null);
                    this.label = 1;
                    if (DualShadeEducationInteractor.access$repeatWhenOverlayBecomesHidden(dualShadeEducationInteractor, overlayKey, c03911, this) == coroutine_suspended) {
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
        public AnonymousClass1(DualShadeEducationInteractor dualShadeEducationInteractor, Continuation continuation) {
            super(2, continuation);
            this.this$0 = dualShadeEducationInteractor;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, continuation);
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
            BuildersKt.launch$default(coroutineScope, null, null, new C03851(this.this$0, null), 3);
            BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass2(this.this$0, null), 3);
            BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass3(this.this$0, null), 3);
            BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass4(this.this$0, null), 3);
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DualShadeEducationInteractor$showTooltipsAsNeeded$2(DualShadeEducationInteractor dualShadeEducationInteractor, Continuation continuation) {
        super(1, continuation);
        this.this$0 = dualShadeEducationInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Continuation continuation) {
        return new DualShadeEducationInteractor$showTooltipsAsNeeded$2(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((DualShadeEducationInteractor$showTooltipsAsNeeded$2) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, null);
            this.label = 1;
            if (CoroutineScopeKt.coroutineScope(anonymousClass1, this) == coroutine_suspended) {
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
