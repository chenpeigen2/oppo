package com.android.systemui.statusbar.quickactions.popups.ui.viewmodel;

import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import com.android.systemui.lifecycle.HydratedActivatable;
import com.android.systemui.statusbar.pipeline.shared.domain.interactor.StatusBarVisibilityInteractor;
import com.android.systemui.statusbar.quickactions.assistant.ui.viewmodel.AssistantIconViewModel;
import com.android.systemui.statusbar.quickactions.av.ui.viewmodel.AvControlsChipViewModel;
import com.android.systemui.statusbar.quickactions.domain.interactor.QuickActionsInteractor;
import com.android.systemui.statusbar.quickactions.ime.ui.viewmodel.ImeIndicatorChipViewModel;
import com.android.systemui.statusbar.quickactions.media.ui.viewmodel.MediaControlChipViewModel;
import com.android.systemui.statusbar.quickactions.screenrecord.ui.viewmodel.LargeScreenRecordingChipViewModel;
import com.android.systemui.statusbar.quickactions.shared.model.QuickActionChipId;
import com.android.systemui.statusbar.quickactions.shared.model.QuickActionChipModel;
import com.android.systemui.statusbar.quickactions.shared.model.QuickActionPanelModel;
import com.android.systemui.statusbar.quickactions.sharescreen.ui.viewmodel.ShareScreenPrivacyIndicatorViewModel;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class StatusBarPopupChipsViewModel extends HydratedActivatable {
    private final Lazy assistantIcon$delegate;
    private final Lazy avControlsChip$delegate;
    public final int displayId;
    private final Lazy imeIndicatorChip$delegate;
    private final State incomingQuickActionChipBundle$delegate;
    private final State isShadeWindowOnThisDisplay$delegate;
    private final Lazy largeScreenRecordingChip$delegate;
    private final Lazy mediaControlChip$delegate;
    private final QuickActionsInteractor quickActionsInteractor;
    private final Lazy shareScreenPrivacyIndicator$delegate;
    private final State shownQuickActionChips$delegate;
    private final StatusBarVisibilityInteractor statusBarVisibilityInteractor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface Factory {
        StatusBarPopupChipsViewModel create(int i);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class QuickActionChipBundle {
        private final QuickActionChipModel assistant;
        private final QuickActionChipModel ime;
        private final QuickActionChipModel largeScreenRecording;
        private final QuickActionChipModel media;
        private final QuickActionChipModel privacy;
        private final QuickActionChipModel shareScreen;

        public QuickActionChipBundle(QuickActionChipModel quickActionChipModel, QuickActionChipModel quickActionChipModel2, QuickActionChipModel quickActionChipModel3, QuickActionChipModel quickActionChipModel4, QuickActionChipModel quickActionChipModel5, QuickActionChipModel quickActionChipModel6) {
            this.media = quickActionChipModel;
            this.privacy = quickActionChipModel2;
            this.shareScreen = quickActionChipModel3;
            this.assistant = quickActionChipModel4;
            this.ime = quickActionChipModel5;
            this.largeScreenRecording = quickActionChipModel6;
        }

        public final QuickActionChipModel component1() {
            return this.media;
        }

        public final QuickActionChipModel component2() {
            return this.privacy;
        }

        public final QuickActionChipModel component3() {
            return this.shareScreen;
        }

        public final QuickActionChipModel component4() {
            return this.assistant;
        }

        public final QuickActionChipModel component5() {
            return this.ime;
        }

        public final QuickActionChipModel component6() {
            return this.largeScreenRecording;
        }

        public final QuickActionChipBundle copy(QuickActionChipModel quickActionChipModel, QuickActionChipModel quickActionChipModel2, QuickActionChipModel quickActionChipModel3, QuickActionChipModel quickActionChipModel4, QuickActionChipModel quickActionChipModel5, QuickActionChipModel quickActionChipModel6) {
            return new QuickActionChipBundle(quickActionChipModel, quickActionChipModel2, quickActionChipModel3, quickActionChipModel4, quickActionChipModel5, quickActionChipModel6);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof QuickActionChipBundle)) {
                return false;
            }
            QuickActionChipBundle quickActionChipBundle = (QuickActionChipBundle) obj;
            return Intrinsics.areEqual(this.media, quickActionChipBundle.media) && Intrinsics.areEqual(this.privacy, quickActionChipBundle.privacy) && Intrinsics.areEqual(this.shareScreen, quickActionChipBundle.shareScreen) && Intrinsics.areEqual(this.assistant, quickActionChipBundle.assistant) && Intrinsics.areEqual(this.ime, quickActionChipBundle.ime) && Intrinsics.areEqual(this.largeScreenRecording, quickActionChipBundle.largeScreenRecording);
        }

        public final List<QuickActionChipModel> getAsList() {
            return CollectionsKt__CollectionsKt.listOf((Object[]) new QuickActionChipModel[]{this.media, this.privacy, this.shareScreen, this.assistant, this.ime, this.largeScreenRecording});
        }

        public final QuickActionChipModel getAssistant() {
            return this.assistant;
        }

        public final QuickActionChipModel getIme() {
            return this.ime;
        }

        public final QuickActionChipModel getLargeScreenRecording() {
            return this.largeScreenRecording;
        }

        public final QuickActionChipModel getMedia() {
            return this.media;
        }

        public final QuickActionChipModel getPrivacy() {
            return this.privacy;
        }

        public final QuickActionChipModel getShareScreen() {
            return this.shareScreen;
        }

        public final int hashCode() {
            return this.largeScreenRecording.hashCode() + ((this.ime.hashCode() + ((this.assistant.hashCode() + ((this.shareScreen.hashCode() + ((this.privacy.hashCode() + (this.media.hashCode() * 31)) * 31)) * 31)) * 31)) * 31);
        }

        public String toString() {
            return "QuickActionChipBundle(media=" + this.media + ", privacy=" + this.privacy + ", shareScreen=" + this.shareScreen + ", assistant=" + this.assistant + ", ime=" + this.ime + ", largeScreenRecording=" + this.largeScreenRecording + ")";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.quickactions.popups.ui.viewmodel.StatusBarPopupChipsViewModel$onActivated$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.statusbar.quickactions.popups.ui.viewmodel.StatusBarPopupChipsViewModel$onActivated$2$1, reason: invalid class name */
        final class AnonymousClass1 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ StatusBarPopupChipsViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(StatusBarPopupChipsViewModel statusBarPopupChipsViewModel, Continuation continuation) {
                super(2, continuation);
                this.this$0 = statusBarPopupChipsViewModel;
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
                    AvControlsChipViewModel avControlsChip = this.this$0.getAvControlsChip();
                    this.label = 1;
                    if (avControlsChip.activate(this) == coroutine_suspended) {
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
        /* renamed from: com.android.systemui.statusbar.quickactions.popups.ui.viewmodel.StatusBarPopupChipsViewModel$onActivated$2$2, reason: invalid class name and collision with other inner class name */
        final class C05742 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ StatusBarPopupChipsViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C05742(StatusBarPopupChipsViewModel statusBarPopupChipsViewModel, Continuation continuation) {
                super(2, continuation);
                this.this$0 = statusBarPopupChipsViewModel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C05742(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C05742) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    MediaControlChipViewModel mediaControlChip = this.this$0.getMediaControlChip();
                    this.label = 1;
                    if (mediaControlChip.activate(this) == coroutine_suspended) {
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
        /* renamed from: com.android.systemui.statusbar.quickactions.popups.ui.viewmodel.StatusBarPopupChipsViewModel$onActivated$2$3, reason: invalid class name */
        final class AnonymousClass3 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ StatusBarPopupChipsViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass3(StatusBarPopupChipsViewModel statusBarPopupChipsViewModel, Continuation continuation) {
                super(2, continuation);
                this.this$0 = statusBarPopupChipsViewModel;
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
                    ShareScreenPrivacyIndicatorViewModel shareScreenPrivacyIndicator = this.this$0.getShareScreenPrivacyIndicator();
                    this.label = 1;
                    if (shareScreenPrivacyIndicator.activate(this) == coroutine_suspended) {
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
        /* renamed from: com.android.systemui.statusbar.quickactions.popups.ui.viewmodel.StatusBarPopupChipsViewModel$onActivated$2$4, reason: invalid class name */
        final class AnonymousClass4 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ StatusBarPopupChipsViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass4(StatusBarPopupChipsViewModel statusBarPopupChipsViewModel, Continuation continuation) {
                super(2, continuation);
                this.this$0 = statusBarPopupChipsViewModel;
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
                    LargeScreenRecordingChipViewModel largeScreenRecordingChip = this.this$0.getLargeScreenRecordingChip();
                    this.label = 1;
                    if (largeScreenRecordingChip.activate(this) == coroutine_suspended) {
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
        /* renamed from: com.android.systemui.statusbar.quickactions.popups.ui.viewmodel.StatusBarPopupChipsViewModel$onActivated$2$6, reason: invalid class name */
        final class AnonymousClass6 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ StatusBarPopupChipsViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass6(StatusBarPopupChipsViewModel statusBarPopupChipsViewModel, Continuation continuation) {
                super(2, continuation);
                this.this$0 = statusBarPopupChipsViewModel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass6(this.this$0, continuation);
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
                    ImeIndicatorChipViewModel imeIndicatorChip = this.this$0.getImeIndicatorChip();
                    this.label = 1;
                    if (imeIndicatorChip.activate(this) == coroutine_suspended) {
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
        /* renamed from: com.android.systemui.statusbar.quickactions.popups.ui.viewmodel.StatusBarPopupChipsViewModel$onActivated$2$7, reason: invalid class name */
        final class AnonymousClass7 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ StatusBarPopupChipsViewModel this$0;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.android.systemui.statusbar.quickactions.popups.ui.viewmodel.StatusBarPopupChipsViewModel$onActivated$2$7$3, reason: invalid class name */
            public final class AnonymousClass3 implements FlowCollector {
                public /* synthetic */ StatusBarPopupChipsViewModel this$0;

                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    ((Boolean) obj).getClass();
                    this.this$0.quickActionsInteractor.close();
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass7(StatusBarPopupChipsViewModel statusBarPopupChipsViewModel, Continuation continuation) {
                super(2, continuation);
                this.this$0 = statusBarPopupChipsViewModel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass7(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass7) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                int i2 = 1;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    StatusBarPopupChipsViewModel statusBarPopupChipsViewModel = this.this$0;
                    StatusBarPopupChipsViewModel$$ExternalSyntheticLambda6 statusBarPopupChipsViewModel$$ExternalSyntheticLambda6 = new StatusBarPopupChipsViewModel$$ExternalSyntheticLambda6(i2);
                    statusBarPopupChipsViewModel$$ExternalSyntheticLambda6.f$0 = statusBarPopupChipsViewModel;
                    VarHandle.storeStoreFence();
                    Flow flowSnapshotFlow = SnapshotStateKt.snapshotFlow(statusBarPopupChipsViewModel$$ExternalSyntheticLambda6);
                    StatusBarPopupChipsViewModel$onActivated$2$7$invokeSuspend$$inlined$filter$1 statusBarPopupChipsViewModel$onActivated$2$7$invokeSuspend$$inlined$filter$1 = new StatusBarPopupChipsViewModel$onActivated$2$7$invokeSuspend$$inlined$filter$1();
                    statusBarPopupChipsViewModel$onActivated$2$7$invokeSuspend$$inlined$filter$1.$this_unsafeTransform$inlined = flowSnapshotFlow;
                    VarHandle.storeStoreFence();
                    StatusBarPopupChipsViewModel statusBarPopupChipsViewModel2 = this.this$0;
                    AnonymousClass3 anonymousClass3 = new AnonymousClass3();
                    anonymousClass3.this$0 = statusBarPopupChipsViewModel2;
                    VarHandle.storeStoreFence();
                    this.label = 1;
                    if (statusBarPopupChipsViewModel$onActivated$2$7$invokeSuspend$$inlined$filter$1.collect(anonymousClass3, this) == coroutine_suspended) {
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

        public AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = StatusBarPopupChipsViewModel.this.new AnonymousClass2(continuation);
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
            BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass1(StatusBarPopupChipsViewModel.this, null), 3);
            BuildersKt.launch$default(coroutineScope, null, null, new C05742(StatusBarPopupChipsViewModel.this, null), 3);
            BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass3(StatusBarPopupChipsViewModel.this, null), 3);
            BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass4(StatusBarPopupChipsViewModel.this, null), 3);
            BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass6(StatusBarPopupChipsViewModel.this, null), 3);
            return BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass7(StatusBarPopupChipsViewModel.this, null), 3);
        }
    }

    /* renamed from: $r8$lambda$F2KQJdz9j0N2KIoQa-s_AQa077Y, reason: not valid java name */
    public static QuickActionChipBundle m6870$r8$lambda$F2KQJdz9j0N2KIoQas_AQa077Y(StatusBarPopupChipsViewModel statusBarPopupChipsViewModel) {
        return new QuickActionChipBundle(statusBarPopupChipsViewModel.getMediaControlChip().getChip(), statusBarPopupChipsViewModel.getAvControlsChip().getChip(), statusBarPopupChipsViewModel.getShareScreenPrivacyIndicator().getChip(), statusBarPopupChipsViewModel.getAssistantIcon().getChip(), statusBarPopupChipsViewModel.getImeIndicatorChip().getChip(), statusBarPopupChipsViewModel.getLargeScreenRecordingChip().getChip());
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    public StatusBarPopupChipsViewModel(int i, QuickActionsInteractor quickActionsInteractor, StatusBarVisibilityInteractor statusBarVisibilityInteractor, MediaControlChipViewModel.Factory factory, AvControlsChipViewModel.Factory factory2, ShareScreenPrivacyIndicatorViewModel.Factory factory3, AssistantIconViewModel.Factory factory4, ImeIndicatorChipViewModel.Factory factory5, LargeScreenRecordingChipViewModel.Factory factory6) {
        int i2 = 3;
        super(i2, null, false);
        this.displayId = i;
        this.quickActionsInteractor = quickActionsInteractor;
        this.statusBarVisibilityInteractor = statusBarVisibilityInteractor;
        StatusBarPopupChipsViewModel$$ExternalSyntheticLambda0 statusBarPopupChipsViewModel$$ExternalSyntheticLambda0 = new StatusBarPopupChipsViewModel$$ExternalSyntheticLambda0(0 == true ? 1 : 0);
        statusBarPopupChipsViewModel$$ExternalSyntheticLambda0.f$0 = factory;
        VarHandle.storeStoreFence();
        this.mediaControlChip$delegate = LazyKt__LazyJVMKt.lazy(statusBarPopupChipsViewModel$$ExternalSyntheticLambda0);
        StatusBarPopupChipsViewModel$$ExternalSyntheticLambda0 statusBarPopupChipsViewModel$$ExternalSyntheticLambda02 = new StatusBarPopupChipsViewModel$$ExternalSyntheticLambda0(1);
        statusBarPopupChipsViewModel$$ExternalSyntheticLambda02.f$0 = factory2;
        VarHandle.storeStoreFence();
        this.avControlsChip$delegate = LazyKt__LazyJVMKt.lazy(statusBarPopupChipsViewModel$$ExternalSyntheticLambda02);
        StatusBarPopupChipsViewModel$$ExternalSyntheticLambda0 statusBarPopupChipsViewModel$$ExternalSyntheticLambda03 = new StatusBarPopupChipsViewModel$$ExternalSyntheticLambda0(2);
        statusBarPopupChipsViewModel$$ExternalSyntheticLambda03.f$0 = factory3;
        VarHandle.storeStoreFence();
        this.shareScreenPrivacyIndicator$delegate = LazyKt__LazyJVMKt.lazy(statusBarPopupChipsViewModel$$ExternalSyntheticLambda03);
        StatusBarPopupChipsViewModel$$ExternalSyntheticLambda0 statusBarPopupChipsViewModel$$ExternalSyntheticLambda04 = new StatusBarPopupChipsViewModel$$ExternalSyntheticLambda0(i2);
        statusBarPopupChipsViewModel$$ExternalSyntheticLambda04.f$0 = factory4;
        VarHandle.storeStoreFence();
        this.assistantIcon$delegate = LazyKt__LazyJVMKt.lazy(statusBarPopupChipsViewModel$$ExternalSyntheticLambda04);
        StatusBarPopupChipsViewModel$$ExternalSyntheticLambda4 statusBarPopupChipsViewModel$$ExternalSyntheticLambda4 = new StatusBarPopupChipsViewModel$$ExternalSyntheticLambda4();
        statusBarPopupChipsViewModel$$ExternalSyntheticLambda4.f$0 = factory5;
        statusBarPopupChipsViewModel$$ExternalSyntheticLambda4.f$1 = this;
        VarHandle.storeStoreFence();
        this.imeIndicatorChip$delegate = LazyKt__LazyJVMKt.lazy(statusBarPopupChipsViewModel$$ExternalSyntheticLambda4);
        StatusBarPopupChipsViewModel$$ExternalSyntheticLambda0 statusBarPopupChipsViewModel$$ExternalSyntheticLambda05 = new StatusBarPopupChipsViewModel$$ExternalSyntheticLambda0(4);
        statusBarPopupChipsViewModel$$ExternalSyntheticLambda05.f$0 = factory6;
        VarHandle.storeStoreFence();
        this.largeScreenRecordingChip$delegate = LazyKt__LazyJVMKt.lazy(statusBarPopupChipsViewModel$$ExternalSyntheticLambda05);
        this.isShadeWindowOnThisDisplay$delegate = hydratedStateOf(statusBarVisibilityInteractor.isShadeWindowOnThisDisplay(), "isShadeWindowOnThisDisplay");
        StatusBarPopupChipsViewModel$$ExternalSyntheticLambda6 statusBarPopupChipsViewModel$$ExternalSyntheticLambda6 = new StatusBarPopupChipsViewModel$$ExternalSyntheticLambda6(0 == true ? 1 : 0);
        statusBarPopupChipsViewModel$$ExternalSyntheticLambda6.f$0 = this;
        VarHandle.storeStoreFence();
        this.incomingQuickActionChipBundle$delegate = SnapshotStateKt.derivedStateOf(statusBarPopupChipsViewModel$$ExternalSyntheticLambda6);
        StatusBarPopupChipsViewModel$$ExternalSyntheticLambda7 statusBarPopupChipsViewModel$$ExternalSyntheticLambda7 = new StatusBarPopupChipsViewModel$$ExternalSyntheticLambda7();
        VarHandle.storeStoreFence();
        this.shownQuickActionChips$delegate = SnapshotStateKt.derivedStateOf(statusBarPopupChipsViewModel$$ExternalSyntheticLambda7);
    }

    private final AssistantIconViewModel getAssistantIcon() {
        return (AssistantIconViewModel) this.assistantIcon$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AvControlsChipViewModel getAvControlsChip() {
        return (AvControlsChipViewModel) this.avControlsChip$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final QuickActionChipId getCurrentActiveQuickActionId() {
        QuickActionPanelModel activePanel = this.quickActionsInteractor.getActivePanel();
        QuickActionChipId chipId = activePanel != null ? activePanel.getChipId() : null;
        if (((Boolean) this.isShadeWindowOnThisDisplay$delegate.getValue()).booleanValue()) {
            return chipId;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ImeIndicatorChipViewModel getImeIndicatorChip() {
        return (ImeIndicatorChipViewModel) this.imeIndicatorChip$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final QuickActionChipBundle getIncomingQuickActionChipBundle() {
        return (QuickActionChipBundle) this.incomingQuickActionChipBundle$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final LargeScreenRecordingChipViewModel getLargeScreenRecordingChip() {
        return (LargeScreenRecordingChipViewModel) this.largeScreenRecordingChip$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MediaControlChipViewModel getMediaControlChip() {
        return (MediaControlChipViewModel) this.mediaControlChip$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ShareScreenPrivacyIndicatorViewModel getShareScreenPrivacyIndicator() {
        return (ShareScreenPrivacyIndicatorViewModel) this.shareScreenPrivacyIndicator$delegate.getValue();
    }

    public final List<QuickActionChipModel> getShownQuickActionChips() {
        return (List) this.shownQuickActionChips$delegate.getValue();
    }

    @Override // com.android.systemui.lifecycle.HydratedActivatable
    public Object onActivated(Continuation continuation) {
        Object objCoroutineScope = CoroutineScopeKt.coroutineScope(new AnonymousClass2(null), continuation);
        return objCoroutineScope == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCoroutineScope : Unit.INSTANCE;
    }
}
