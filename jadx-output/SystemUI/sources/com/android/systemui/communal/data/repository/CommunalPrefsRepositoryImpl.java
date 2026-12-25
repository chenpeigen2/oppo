package com.android.systemui.communal.data.repository;

import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.content.pm.UserInfo;
import android.os.UserHandle;
import com.android.systemui.backup.BackupHelper;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.Logger;
import com.android.systemui.settings.UserFileManager;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class CommunalPrefsRepositoryImpl implements CommunalPrefsRepository {
    public static final String CTA_DISMISSED_STATE = "cta_dismissed";
    public static final Companion Companion = new Companion();
    public static final String DREAM_BUTTON_TOOLTIP_DISMISSED_STATE = "dream_button_tooltip_dismissed_state";
    public static final String FILE_NAME = "communal_hub_prefs";
    public static final String HUB_ONBOARDING_DISMISSED_STATE = "hub_onboarding_dismissed";
    public static final String TAG = "CommunalPrefsRepository";
    private final Flow backupRestorationEvents;
    private final CoroutineDispatcher bgDispatcher;
    private final Lazy logger$delegate;
    private final UserFileManager userFileManager;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.communal.data.repository.CommunalPrefsRepositoryImpl$setBooleanKeyValueForUser$2, reason: invalid class name */
    /* loaded from: classes6.dex */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ String $key;
        final /* synthetic */ String $logMsg;
        final /* synthetic */ UserInfo $user;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(UserInfo userInfo, String str, String str2, Continuation continuation) {
            super(2, continuation);
            this.$user = userInfo;
            this.$key = str;
            this.$logMsg = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return CommunalPrefsRepositoryImpl.this.new AnonymousClass2(this.$user, this.$key, this.$logMsg, continuation);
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
            CommunalPrefsRepositoryImpl.access$getSharedPrefsForUser(CommunalPrefsRepositoryImpl.this, this.$user).edit().putBoolean(this.$key, true).apply();
            Logger.i$default(CommunalPrefsRepositoryImpl.this.getLogger(), this.$logMsg, null, 2, null);
            return Unit.INSTANCE;
        }
    }

    public CommunalPrefsRepositoryImpl(CoroutineDispatcher coroutineDispatcher, UserFileManager userFileManager, BroadcastDispatcher broadcastDispatcher, LogBuffer logBuffer) {
        this.bgDispatcher = coroutineDispatcher;
        this.userFileManager = userFileManager;
        CommunalPrefsRepositoryImpl$$ExternalSyntheticLambda0 communalPrefsRepositoryImpl$$ExternalSyntheticLambda0 = new CommunalPrefsRepositoryImpl$$ExternalSyntheticLambda0();
        communalPrefsRepositoryImpl$$ExternalSyntheticLambda0.f$0 = logBuffer;
        VarHandle.storeStoreFence();
        this.logger$delegate = LazyKt__LazyJVMKt.lazy(communalPrefsRepositoryImpl$$ExternalSyntheticLambda0);
        this.backupRestorationEvents = FlowKt.onStart(FlowKt.onEach(BroadcastDispatcher.broadcastFlow$default(broadcastDispatcher, new IntentFilter(BackupHelper.ACTION_RESTORE_FINISHED), (UserHandle) null, 4, "com.android.systemui.permission.SELF", 2), new CommunalPrefsRepositoryImpl$backupRestorationEvents$1(this, null)), new CommunalPrefsRepositoryImpl$special$$inlined$emitOnStart$1(2, null));
    }

    public static final SharedPreferences access$getSharedPrefsForUser(CommunalPrefsRepositoryImpl communalPrefsRepositoryImpl, UserInfo userInfo) {
        return communalPrefsRepositoryImpl.userFileManager.getSharedPreferences(FILE_NAME, 0, userInfo.id);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Logger getLogger() {
        return (Logger) this.logger$delegate.getValue();
    }

    @Override // com.android.systemui.communal.data.repository.CommunalPrefsRepository
    public Flow isCtaDismissed(UserInfo userInfo) {
        return readKeyForUser(userInfo, CTA_DISMISSED_STATE);
    }

    @Override // com.android.systemui.communal.data.repository.CommunalPrefsRepository
    public Flow isDreamButtonTooltipDismissed(UserInfo userInfo) {
        return readKeyForUser(userInfo, DREAM_BUTTON_TOOLTIP_DISMISSED_STATE);
    }

    @Override // com.android.systemui.communal.data.repository.CommunalPrefsRepository
    public Flow isHubOnboardingDismissed(UserInfo userInfo) {
        return readKeyForUser(userInfo, HUB_ONBOARDING_DISMISSED_STATE);
    }

    public final Flow readKeyForUser(UserInfo userInfo, String str) {
        return FlowKt.flowOn(FlowKt.transformLatest(this.backupRestorationEvents, new CommunalPrefsRepositoryImpl$readKeyForUser$$inlined$flatMapLatest$1(null, this, userInfo, str)), this.bgDispatcher);
    }

    public final Object setBooleanKeyValueForUser(UserInfo userInfo, String str, String str2, Continuation continuation) {
        Object objWithContext = BuildersKt.withContext(this.bgDispatcher, new AnonymousClass2(userInfo, str, str2, null), continuation);
        return objWithContext == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    @Override // com.android.systemui.communal.data.repository.CommunalPrefsRepository
    public Object setCtaDismissed(UserInfo userInfo, Continuation continuation) {
        Object booleanKeyValueForUser = setBooleanKeyValueForUser(userInfo, CTA_DISMISSED_STATE, "Dismissed CTA tile", continuation);
        return booleanKeyValueForUser == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? booleanKeyValueForUser : Unit.INSTANCE;
    }

    @Override // com.android.systemui.communal.data.repository.CommunalPrefsRepository
    public Object setDreamButtonTooltipDismissed(UserInfo userInfo, Continuation continuation) {
        Object booleanKeyValueForUser = setBooleanKeyValueForUser(userInfo, DREAM_BUTTON_TOOLTIP_DISMISSED_STATE, "Dismissed dream button tooltip", continuation);
        return booleanKeyValueForUser == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? booleanKeyValueForUser : Unit.INSTANCE;
    }

    @Override // com.android.systemui.communal.data.repository.CommunalPrefsRepository
    public Object setHubOnboardingDismissed(UserInfo userInfo, Continuation continuation) {
        Object booleanKeyValueForUser = setBooleanKeyValueForUser(userInfo, HUB_ONBOARDING_DISMISSED_STATE, "Dismissed hub onboarding", continuation);
        return booleanKeyValueForUser == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? booleanKeyValueForUser : Unit.INSTANCE;
    }
}
