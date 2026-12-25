package com.android.systemui.communal.domain.interactor;

import android.content.pm.UserInfo;
import com.android.systemui.communal.data.repository.CommunalPrefsRepository;
import com.android.systemui.log.table.DiffableExtensionsKt;
import com.android.systemui.log.table.TableLogBuffer;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.user.domain.interactor.SelectedUserInteractor;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class CommunalPrefsInteractor {
    private static final Companion Companion = new Companion();

    @Deprecated
    public static final String TAG = "CommunalPrefsInteractor";
    private final CoroutineScope bgScope;
    private final Flow isCtaDismissed;
    private final Flow isDreamButtonTooltipDismissed;
    private final Flow isHubOnboardingDismissed;
    private final CommunalPrefsRepository repository;
    private final UserTracker userTracker;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.communal.domain.interactor.CommunalPrefsInteractor$setDreamButtonTooltipDismissed$1, reason: invalid class name */
    /* loaded from: classes6.dex */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ UserInfo $user;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(UserInfo userInfo, Continuation continuation) {
            super(2, continuation);
            this.$user = userInfo;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return CommunalPrefsInteractor.this.new AnonymousClass1(this.$user, continuation);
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
                CommunalPrefsRepository communalPrefsRepository = CommunalPrefsInteractor.this.repository;
                UserInfo userInfo = this.$user;
                this.label = 1;
                if (communalPrefsRepository.setDreamButtonTooltipDismissed(userInfo, this) == coroutine_suspended) {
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
    /* renamed from: com.android.systemui.communal.domain.interactor.CommunalPrefsInteractor$setHubOnboardingDismissed$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes6.dex */
    final class C12731 extends SuspendLambda implements Function2 {
        final /* synthetic */ UserInfo $user;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12731(UserInfo userInfo, Continuation continuation) {
            super(2, continuation);
            this.$user = userInfo;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return CommunalPrefsInteractor.this.new C12731(this.$user, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C12731) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CommunalPrefsRepository communalPrefsRepository = CommunalPrefsInteractor.this.repository;
                UserInfo userInfo = this.$user;
                this.label = 1;
                if (communalPrefsRepository.setHubOnboardingDismissed(userInfo, this) == coroutine_suspended) {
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

    public CommunalPrefsInteractor(CoroutineScope coroutineScope, CommunalPrefsRepository communalPrefsRepository, SelectedUserInteractor selectedUserInteractor, UserTracker userTracker, TableLogBuffer tableLogBuffer) {
        this.bgScope = coroutineScope;
        this.repository = communalPrefsRepository;
        this.userTracker = userTracker;
        Flow flowLogDiffsForTable = DiffableExtensionsKt.logDiffsForTable(FlowKt.transformLatest(selectedUserInteractor.getSelectedUserInfo(), new CommunalPrefsInteractor$special$$inlined$flatMapLatest$1(this, null)), tableLogBuffer, "", "isCtaDismissed", false);
        SharingStarted.Companion companion = SharingStarted.Companion;
        SharingStarted sharingStartedWhileSubscribed$default = SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3);
        Boolean bool = Boolean.FALSE;
        this.isCtaDismissed = FlowKt.stateIn(flowLogDiffsForTable, coroutineScope, sharingStartedWhileSubscribed$default, bool);
        this.isHubOnboardingDismissed = FlowKt.stateIn(DiffableExtensionsKt.logDiffsForTable(FlowKt.transformLatest(selectedUserInteractor.getSelectedUserInfo(), new CommunalPrefsInteractor$special$$inlined$flatMapLatest$2(this, null)), tableLogBuffer, "", "isHubOnboardingDismissed", false), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), bool);
        this.isDreamButtonTooltipDismissed = FlowKt.stateIn(DiffableExtensionsKt.logDiffsForTable(FlowKt.transformLatest(selectedUserInteractor.getSelectedUserInfo(), new CommunalPrefsInteractor$special$$inlined$flatMapLatest$3(this, null)), tableLogBuffer, "", "isDreamButtonTooltipDismissed", false), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), bool);
    }

    public final Flow isCtaDismissed() {
        return this.isCtaDismissed;
    }

    public final Flow isDreamButtonTooltipDismissed() {
        return this.isDreamButtonTooltipDismissed;
    }

    public final Flow isHubOnboardingDismissed() {
        return this.isHubOnboardingDismissed;
    }

    public final Object setCtaDismissed(UserInfo userInfo, Continuation continuation) {
        Object ctaDismissed = this.repository.setCtaDismissed(userInfo, continuation);
        return ctaDismissed == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? ctaDismissed : Unit.INSTANCE;
    }

    public final Job setDreamButtonTooltipDismissed(UserInfo userInfo) {
        return BuildersKt.launch$default(this.bgScope, null, null, new AnonymousClass1(userInfo, null), 3);
    }

    public final Job setHubOnboardingDismissed(UserInfo userInfo) {
        return BuildersKt.launch$default(this.bgScope, null, null, new C12731(userInfo, null), 3);
    }
}
