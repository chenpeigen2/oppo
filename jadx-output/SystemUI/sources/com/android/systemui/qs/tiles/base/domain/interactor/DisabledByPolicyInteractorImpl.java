package com.android.systemui.qs.tiles.base.domain.interactor;

import android.content.Context;
import android.os.UserHandle;
import com.android.settingslib.RestrictedLockUtils;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.qs.tiles.base.domain.interactor.DisabledByPolicyInteractor;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class DisabledByPolicyInteractorImpl implements DisabledByPolicyInteractor {
    private final ActivityStarter activityStarter;
    private final CoroutineDispatcher backgroundDispatcher;
    private final Context context;
    private final RestrictedLockProxy restrictedLockProxy;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.tiles.base.domain.interactor.DisabledByPolicyInteractorImpl$isDisabled$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ UserHandle $user;
        final /* synthetic */ String $userRestriction;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(UserHandle userHandle, String str, Continuation continuation) {
            super(2, continuation);
            this.$user = userHandle;
            this.$userRestriction = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return DisabledByPolicyInteractorImpl.this.new AnonymousClass2(this.$user, this.$userRestriction, continuation);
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
            RestrictedLockUtils.EnforcedAdmin enforcedAdmin = DisabledByPolicyInteractorImpl.this.restrictedLockProxy.getEnforcedAdmin(this.$user.getIdentifier(), this.$userRestriction);
            if (enforcedAdmin != null && !DisabledByPolicyInteractorImpl.this.restrictedLockProxy.hasBaseUserRestriction(this.$user.getIdentifier(), this.$userRestriction)) {
                return new DisabledByPolicyInteractor.PolicyResult.TileDisabled(enforcedAdmin);
            }
            return DisabledByPolicyInteractor.PolicyResult.TileEnabled.INSTANCE;
        }
    }

    public DisabledByPolicyInteractorImpl(Context context, ActivityStarter activityStarter, RestrictedLockProxy restrictedLockProxy, CoroutineDispatcher coroutineDispatcher) {
        this.context = context;
        this.activityStarter = activityStarter;
        this.restrictedLockProxy = restrictedLockProxy;
        this.backgroundDispatcher = coroutineDispatcher;
    }

    @Override // com.android.systemui.qs.tiles.base.domain.interactor.DisabledByPolicyInteractor
    public boolean handlePolicyResult(DisabledByPolicyInteractor.PolicyResult policyResult) {
        if (policyResult instanceof DisabledByPolicyInteractor.PolicyResult.TileEnabled) {
            return false;
        }
        if (!(policyResult instanceof DisabledByPolicyInteractor.PolicyResult.TileDisabled)) {
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
            return false;
        }
        this.activityStarter.postStartActivityDismissingKeyguard(RestrictedLockUtils.getShowAdminSupportDetailsIntent$1(((DisabledByPolicyInteractor.PolicyResult.TileDisabled) policyResult).getAdmin()), 0);
        return true;
    }

    @Override // com.android.systemui.qs.tiles.base.domain.interactor.DisabledByPolicyInteractor
    public Object isDisabled(UserHandle userHandle, String str, Continuation continuation) {
        return BuildersKt.withContext(this.backgroundDispatcher, new AnonymousClass2(userHandle, str, null), continuation);
    }
}
