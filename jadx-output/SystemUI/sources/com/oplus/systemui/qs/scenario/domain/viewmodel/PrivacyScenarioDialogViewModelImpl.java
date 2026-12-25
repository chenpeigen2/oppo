package com.oplus.systemui.qs.scenario.domain.viewmodel;

import android.content.Context;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.android.systemui.qs.QSSecurityFooterUtils;
import com.android.systemui.security.SecurityReposityExKt;
import com.android.systemui.security.data.model.SecurityModel;
import com.android.systemui.settings.UserTracker;
import com.oplus.systemui.qs.policy.OplusQSSecurityViewInteractor;
import com.oplus.systemui.qs.scenario.data.repository.OplusQSPrivacyRepository;
import com.oplus.systemui.scenario.host.api.data.model.ScenarioInfo;
import com.oplus.systemui.scenario.host.api.data.repository.ScenarioAssistantRepository;
import com.oplus.systemui.scenario.host.impl.domain.viewmodel.PrivacyScenarioDialogViewModel;
import com.oplusos.systemui.common.util.LogUtil;
import java.util.Collection;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class PrivacyScenarioDialogViewModelImpl implements PrivacyScenarioDialogViewModel {
    public static final Companion Companion = new Companion();
    private static final String TAG = "PrivacyScenarioDialogViewModel";
    private final MutableSharedFlow _headerTips;
    private final Context context;
    public final boolean hasPrivacy;
    private final SharedFlow headerTips;
    private final OplusQSSecurityViewInteractor oplusQSSecurityViewInteractor;
    private final OplusQSPrivacyRepository privacyRepository;
    public final int privacySectionTitleRes;
    private final QSSecurityFooterUtils qsSecurityFooterUtils;
    private final StateFlow realTimeScenarioInfo;
    private final ScenarioInfo scenarioInfo;
    private final ScenarioAssistantRepository scenarioRepository;
    private final CoroutineScope scope;
    private final String securityBody;
    private final String securityTitle;
    public final boolean showSecurity;
    private final UserTracker userTracker;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface Factory {
        PrivacyScenarioDialogViewModelImpl create(ScenarioInfo scenarioInfo);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.qs.scenario.domain.viewmodel.PrivacyScenarioDialogViewModelImpl$showHeaderTips$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ String $tips;
        int label;
        final /* synthetic */ PrivacyScenarioDialogViewModelImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(String str, PrivacyScenarioDialogViewModelImpl privacyScenarioDialogViewModelImpl, Continuation continuation) {
            super(2, continuation);
            this.$tips = str;
            this.this$0 = privacyScenarioDialogViewModelImpl;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.$tips, this.this$0, continuation);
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
                LogUtil.i$default(LogUtil.TAG_QS, PrivacyScenarioDialogViewModelImpl.TAG, Bundler$$ExternalSyntheticOutline0.m("showHeaderTips: show tips[", this.$tips, "]"), null, 8);
                MutableSharedFlow mutableSharedFlow = this.this$0._headerTips;
                String str = this.$tips;
                this.label = 1;
                if (mutableSharedFlow.emit(str, this) == coroutine_suspended) {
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

    public PrivacyScenarioDialogViewModelImpl(ScenarioInfo scenarioInfo, OplusQSPrivacyRepository oplusQSPrivacyRepository, ScenarioAssistantRepository scenarioAssistantRepository, OplusQSSecurityViewInteractor oplusQSSecurityViewInteractor, QSSecurityFooterUtils qSSecurityFooterUtils, UserTracker userTracker, Context context, CoroutineScope coroutineScope) {
        this.scenarioInfo = scenarioInfo;
        this.privacyRepository = oplusQSPrivacyRepository;
        this.scenarioRepository = scenarioAssistantRepository;
        this.oplusQSSecurityViewInteractor = oplusQSSecurityViewInteractor;
        this.qsSecurityFooterUtils = qSSecurityFooterUtils;
        this.userTracker = userTracker;
        this.context = context;
        this.scope = coroutineScope;
        this.showSecurity = SecurityReposityExKt.isSecurityDisclosureVisible((SecurityModel) oplusQSSecurityViewInteractor.getSecurityModel().getValue(), context, userTracker) && !SecurityReposityExKt.isVpnMode((SecurityModel) oplusQSSecurityViewInteractor.getSecurityModel().getValue());
        this.hasPrivacy = !((Collection) oplusQSPrivacyRepository.getPrivacyElementList().getValue()).isEmpty();
        this.securityTitle = SecurityReposityExKt.contentText((SecurityModel) oplusQSSecurityViewInteractor.getSecurityModel().getValue(), context);
        this.securityBody = SecurityReposityExKt.securityBody((SecurityModel) oplusQSSecurityViewInteractor.getSecurityModel().getValue(), context, qSSecurityFooterUtils);
        this.privacySectionTitleRes = (getShowSecurity() && getHasPrivacy()) ? R.string.oplus_qs_vpn_privary_dialog_title : getShowSecurity() ? R.string.oplus_qs_vpn_dialog_title : R.string.oplus_qs_privary_dialog_title;
        MutableSharedFlow mutableSharedFlowMutableSharedFlow$default = SharedFlowKt.MutableSharedFlow$default(0, 0, null, 7);
        this._headerTips = mutableSharedFlowMutableSharedFlow$default;
        this.headerTips = FlowKt.asSharedFlow(mutableSharedFlowMutableSharedFlow$default);
        this.realTimeScenarioInfo = scenarioAssistantRepository.getScenarioInfo();
    }

    @Override // com.oplus.systemui.scenario.host.impl.domain.viewmodel.PrivacyScenarioDialogViewModel
    public boolean getHasPrivacy() {
        return this.hasPrivacy;
    }

    @Override // com.oplus.systemui.scenario.host.impl.domain.viewmodel.PrivacyScenarioDialogViewModel
    public SharedFlow getHeaderTips() {
        return this.headerTips;
    }

    @Override // com.oplus.systemui.scenario.host.impl.domain.viewmodel.PrivacyScenarioDialogViewModel
    public int getPrivacySectionTitleRes() {
        return this.privacySectionTitleRes;
    }

    @Override // com.oplus.systemui.scenario.host.impl.domain.viewmodel.PrivacyScenarioDialogViewModel
    public StateFlow getRealTimeScenarioInfo() {
        return this.realTimeScenarioInfo;
    }

    @Override // com.oplus.systemui.scenario.host.impl.domain.viewmodel.PrivacyScenarioDialogViewModel
    public ScenarioInfo getScenarioInfo() {
        return this.scenarioInfo;
    }

    @Override // com.oplus.systemui.scenario.host.impl.domain.viewmodel.PrivacyScenarioDialogViewModel
    public String getSecurityBody() {
        return this.securityBody;
    }

    @Override // com.oplus.systemui.scenario.host.impl.domain.viewmodel.PrivacyScenarioDialogViewModel
    public String getSecurityTitle() {
        return this.securityTitle;
    }

    @Override // com.oplus.systemui.scenario.host.impl.domain.viewmodel.PrivacyScenarioDialogViewModel
    public boolean getShowSecurity() {
        return this.showSecurity;
    }

    @Override // com.oplus.systemui.scenario.host.impl.domain.viewmodel.PrivacyScenarioDialogViewModel
    public void showHeaderTips(String str) {
        BuildersKt.launch$default(this.scope, null, null, new AnonymousClass1(str, this, null), 3);
    }
}
