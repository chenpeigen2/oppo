package com.android.systemui.statusbar.pipeline.mobile.data.repository.prod;

import com.android.systemui.kairos.BuildScope;
import com.android.systemui.kairos.BuildScopeKt;
import com.android.systemui.kairos.EventsKt;
import com.android.systemui.kairos.FilterKt;
import com.android.systemui.kairos.StateKt;
import com.android.systemui.kairos.util.TaggingKt;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import kotlin.TuplesKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class MobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda5 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ MobileConnectionsRepositoryKairosImpl f$0;

    public /* synthetic */ MobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda5(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        MobileConnectionsRepositoryKairosImpl mobileConnectionsRepositoryKairosImpl = this.f$0;
        BuildScope buildScope = (BuildScope) obj;
        switch (i) {
            case 0:
                return MobileConnectionsRepositoryKairosImpl.$r8$lambda$dwmYxbDY6y36vKb2gCJIjWWcOIU(mobileConnectionsRepositoryKairosImpl, buildScope);
            case 1:
                return FilterKt.filterNotNull(buildScope.mapAsyncLatest(EventsKt.mapNotNull(StateKt.getTransitions(mobileConnectionsRepositoryKairosImpl.getActiveMobileDataSubscriptionId()), new MobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda10(11)), TaggingKt.nameTag("MobileConnectionsRepositoryKairosImpl.activeSubChangedInGroupEvent"), new MobileConnectionsRepositoryKairosImpl$activeSubChangedInGroupEvent$1$2(mobileConnectionsRepositoryKairosImpl, null)));
            case 2:
                return BuildScopeKt.asyncEvent(buildScope, TaggingKt.nameTag("MobileConnectionsRepositoryKairosImpl.doAnyModemsSupportEmergencyCalls"), new MobileConnectionsRepositoryKairosImpl$isDeviceEmergencyCallCapable$1$1$1(mobileConnectionsRepositoryKairosImpl, null));
            case 3:
                return BuildScopeKt.asyncEvent(buildScope, TaggingKt.nameTag("MobileConnectionsRepositoryKairosImpl.fetchSubscriptionModels"), new MobileConnectionsRepositoryKairosImpl$subscriptions$1$1$1(mobileConnectionsRepositoryKairosImpl, null));
            case 4:
                return buildScope.toEvents(FlowKt.flowOn(FlowConflatedKt.conflatedCallbackFlow(new MobileConnectionsRepositoryKairosImpl$mobileSubscriptionsChangeEvent$1$1(mobileConnectionsRepositoryKairosImpl, null)), mobileConnectionsRepositoryKairosImpl.bgDispatcher), TaggingKt.nameTag("MobileConnectionsRepositoryKairosImpl.mobileSubscriptionsChangeEvent"));
            case 5:
                return MobileConnectionsRepositoryKairosImpl.m6813$r8$lambda$fb5sgC0Ll88lC2Qryuq4ytjXV4(mobileConnectionsRepositoryKairosImpl, buildScope);
            case 6:
                return MobileConnectionsRepositoryKairosImpl.$r8$lambda$tA9mqkn3IC5OObqYhMpQ5jGgB3A(mobileConnectionsRepositoryKairosImpl, buildScope);
            case 7:
                return MobileConnectionsRepositoryKairosImpl.$r8$lambda$d_8JfLNQLqSJTDMi8L0FQa0AAos(mobileConnectionsRepositoryKairosImpl, buildScope);
            case 8:
                return buildScope.scanToState(FlowKt.flowOn(FlowKt.callbackFlow(new MobileConnectionsRepositoryKairosImpl$telephonyManagerState$1$1(mobileConnectionsRepositoryKairosImpl, null)), mobileConnectionsRepositoryKairosImpl.bgDispatcher), (Flow) TuplesKt.to(null, SetsKt__SetsKt.emptySet()), TaggingKt.nameTag("MobileConnectionsRepositoryKairosImpl.telephonyManagerState"));
            case 9:
                return MobileConnectionsRepositoryKairosImpl.$r8$lambda$Y06AGbQz6d4HE2DfppbBEGxmpzs(mobileConnectionsRepositoryKairosImpl, buildScope);
            default:
                return MobileConnectionsRepositoryKairosImpl.m6811$r8$lambda$FPEmtl96cA5pkUiVpSRbuG5NOs(mobileConnectionsRepositoryKairosImpl, buildScope);
        }
    }
}
