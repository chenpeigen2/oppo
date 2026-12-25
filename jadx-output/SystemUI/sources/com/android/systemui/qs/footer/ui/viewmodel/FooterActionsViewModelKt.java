package com.android.systemui.qs.footer.ui.viewmodel;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.ContextThemeWrapper;
import com.android.systemui.R;
import com.android.systemui.common.shared.model.ContentDescription;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.globalactions.GlobalActionsDialogLite;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.plugins.FalsingManager;
import com.android.systemui.qs.footer.data.model.UserSwitcherStatusModel;
import com.android.systemui.qs.footer.domain.interactor.FooterActionsInteractor;
import com.android.systemui.qs.footer.domain.model.SecurityButtonConfig;
import com.android.systemui.qs.footer.ui.viewmodel.FooterActionsButtonViewModel;
import com.android.systemui.qs.panels.domain.interactor.TextFeedbackInteractor;
import com.android.systemui.qs.panels.domain.model.TextFeedbackModel;
import com.android.systemui.user.domain.interactor.SelectedUserInteractor;
import com.android.systemui.util.PluralMessageFormaterKt;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class FooterActionsViewModelKt {
    private static final String TAG = "FooterActionsViewModel";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.footer.ui.viewmodel.FooterActionsViewModelKt$createFooterActionsViewModel$1, reason: invalid class name */
    final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function2 {
        final /* synthetic */ FooterActionsInteractor $footerActionsInteractor;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(FooterActionsInteractor footerActionsInteractor) {
            super(2, Intrinsics.Kotlin.class, "observeDeviceMonitoringDialogRequests", "createFooterActionsViewModel$observeDeviceMonitoringDialogRequests(Lcom/android/systemui/qs/footer/domain/interactor/FooterActionsInteractor;Landroid/content/Context;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
            this.$footerActionsInteractor = footerActionsInteractor;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            FooterActionsInteractor footerActionsInteractor = this.$footerActionsInteractor;
            Flow deviceMonitoringDialogRequests = footerActionsInteractor.getDeviceMonitoringDialogRequests();
            FooterActionsViewModelKt$createFooterActionsViewModel$observeDeviceMonitoringDialogRequests$2 footerActionsViewModelKt$createFooterActionsViewModel$observeDeviceMonitoringDialogRequests$2 = new FooterActionsViewModelKt$createFooterActionsViewModel$observeDeviceMonitoringDialogRequests$2();
            footerActionsViewModelKt$createFooterActionsViewModel$observeDeviceMonitoringDialogRequests$2.$footerActionsInteractor = footerActionsInteractor;
            footerActionsViewModelKt$createFooterActionsViewModel$observeDeviceMonitoringDialogRequests$2.$quickSettingsContext = (Context) obj;
            VarHandle.storeStoreFence();
            Object objCollect = deviceMonitoringDialogRequests.collect(footerActionsViewModelKt$createFooterActionsViewModel$observeDeviceMonitoringDialogRequests$2, (Continuation) obj2);
            return objCollect == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
        }
    }

    public static final FooterActionsViewModel createFooterActionsViewModel(Context context, FooterActionsInteractor footerActionsInteractor, TextFeedbackInteractor textFeedbackInteractor, FalsingManager falsingManager, GlobalActionsDialogLite globalActionsDialogLite, ActivityStarter activityStarter, boolean z, SelectedUserInteractor selectedUserInteractor) {
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, R.style.Theme_SystemUI_QuickSettings);
        Flow securityButtonConfig = footerActionsInteractor.getSecurityButtonConfig();
        FooterActionsViewModelKt$userSwitcherViewModel$$inlined$map$1 footerActionsViewModelKt$userSwitcherViewModel$$inlined$map$1 = new FooterActionsViewModelKt$userSwitcherViewModel$$inlined$map$1(1);
        footerActionsViewModelKt$userSwitcherViewModel$$inlined$map$1.$this_unsafeTransform$inlined = securityButtonConfig;
        footerActionsViewModelKt$userSwitcherViewModel$$inlined$map$1.$themedContext$inlined = falsingManager;
        footerActionsViewModelKt$userSwitcherViewModel$$inlined$map$1.$onUserSwitcherClicked$inlined = footerActionsInteractor;
        VarHandle.storeStoreFence();
        Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(footerActionsViewModelKt$userSwitcherViewModel$$inlined$map$1);
        Flow flowDistinctUntilChanged2 = FlowKt.distinctUntilChanged(FlowKt.combine(footerActionsInteractor.getForegroundServicesCount(), footerActionsInteractor.getHasNewForegroundServices(), flowDistinctUntilChanged, textFeedbackInteractor.getTextFeedback(), new FooterActionsViewModelKt$createFooterActionsViewModel$foregroundServices$1(contextThemeWrapper, falsingManager, activityStarter, footerActionsInteractor, null)));
        Flow flowUserSwitcherViewModel = userSwitcherViewModel(contextThemeWrapper, footerActionsInteractor, new FooterActionsViewModelKt$createFooterActionsViewModel$userSwitcher$1(falsingManager, footerActionsInteractor));
        StateFlow stateFlowIsCurrentUserHeadlessSystemUser = selectedUserInteractor.isCurrentUserHeadlessSystemUser();
        FooterActionsViewModelKt$createFooterActionsViewModel$$inlined$map$2 footerActionsViewModelKt$createFooterActionsViewModel$$inlined$map$2 = new FooterActionsViewModelKt$createFooterActionsViewModel$$inlined$map$2();
        footerActionsViewModelKt$createFooterActionsViewModel$$inlined$map$2.$this_unsafeTransform$inlined = stateFlowIsCurrentUserHeadlessSystemUser;
        footerActionsViewModelKt$createFooterActionsViewModel$$inlined$map$2.$qsThemedContext$inlined = contextThemeWrapper;
        footerActionsViewModelKt$createFooterActionsViewModel$$inlined$map$2.$falsingManager$inlined = falsingManager;
        footerActionsViewModelKt$createFooterActionsViewModel$$inlined$map$2.$footerActionsInteractor$inlined = footerActionsInteractor;
        VarHandle.storeStoreFence();
        Flow flowDistinctUntilChanged3 = FlowKt.distinctUntilChanged(footerActionsViewModelKt$createFooterActionsViewModel$$inlined$map$2);
        FooterActionsButtonViewModel.PowerActionViewModel powerActionViewModel = z ? new FooterActionsButtonViewModel.PowerActionViewModel(contextThemeWrapper, new FooterActionsViewModelKt$createFooterActionsViewModel$power$1(falsingManager, footerActionsInteractor, globalActionsDialogLite)) : null;
        Flow textFeedback = textFeedbackInteractor.getTextFeedback();
        FooterActionsViewModelKt$createFooterActionsViewModel$$inlined$map$3 footerActionsViewModelKt$createFooterActionsViewModel$$inlined$map$3 = new FooterActionsViewModelKt$createFooterActionsViewModel$$inlined$map$3();
        footerActionsViewModelKt$createFooterActionsViewModel$$inlined$map$3.$this_unsafeTransform$inlined = textFeedback;
        footerActionsViewModelKt$createFooterActionsViewModel$$inlined$map$3.$qsThemedContext$inlined = contextThemeWrapper;
        VarHandle.storeStoreFence();
        return new FooterActionsViewModel(flowDistinctUntilChanged, flowDistinctUntilChanged2, flowUserSwitcherViewModel, flowDistinctUntilChanged3, powerActionViewModel, footerActionsViewModelKt$createFooterActionsViewModel$$inlined$map$3, new AnonymousClass1(footerActionsInteractor));
    }

    public static final FooterActionsForegroundServicesButtonViewModel foregroundServicesButtonViewModel(Context context, int i, FooterActionsSecurityButtonViewModel footerActionsSecurityButtonViewModel, TextFeedbackModel textFeedbackModel, boolean z, Function1 function1) {
        String strIcuMessageFormat = PluralMessageFormaterKt.icuMessageFormat(context.getResources(), R.string.fgs_manager_footer_label, i);
        boolean z2 = footerActionsSecurityButtonViewModel == null && Intrinsics.areEqual(textFeedbackModel, TextFeedbackModel.NoFeedback.INSTANCE);
        FooterActionsViewModelKt$$ExternalSyntheticLambda0 footerActionsViewModelKt$$ExternalSyntheticLambda0 = new FooterActionsViewModelKt$$ExternalSyntheticLambda0();
        footerActionsViewModelKt$$ExternalSyntheticLambda0.f$0 = function1;
        VarHandle.storeStoreFence();
        return new FooterActionsForegroundServicesButtonViewModel(strIcuMessageFormat, i, z2, footerActionsViewModelKt$$ExternalSyntheticLambda0, z);
    }

    public static final FooterActionsSecurityButtonViewModel securityButtonViewModel(SecurityButtonConfig securityButtonConfig, Function2 function2) {
        Icon iconComponent1 = securityButtonConfig.component1();
        String strComponent2 = securityButtonConfig.component2();
        if (!securityButtonConfig.isClickable) {
            function2 = null;
        }
        return new FooterActionsSecurityButtonViewModel(strComponent2, iconComponent1, function2);
    }

    public static final FooterActionsButtonViewModel userSwitcherButtonViewModel(Context context, UserSwitcherStatusModel.Enabled enabled, Function1 function1) {
        Drawable currentUserImage = enabled.getCurrentUserImage();
        currentUserImage.getClass();
        String currentUserName = enabled.getCurrentUserName();
        return new FooterActionsButtonViewModel.UserSwitcherViewModel(new Icon.Loaded(currentUserImage, new ContentDescription.Loaded(currentUserName != null ? context.getString(R.string.accessibility_quick_settings_user, currentUserName) : null), (Integer) null, 12), function1);
    }

    public static final Flow userSwitcherViewModel(Context context, FooterActionsInteractor footerActionsInteractor, Function1 function1) {
        Flow userSwitcherStatus = footerActionsInteractor.getUserSwitcherStatus();
        FooterActionsViewModelKt$userSwitcherViewModel$$inlined$map$1 footerActionsViewModelKt$userSwitcherViewModel$$inlined$map$1 = new FooterActionsViewModelKt$userSwitcherViewModel$$inlined$map$1(0);
        footerActionsViewModelKt$userSwitcherViewModel$$inlined$map$1.$this_unsafeTransform$inlined = userSwitcherStatus;
        footerActionsViewModelKt$userSwitcherViewModel$$inlined$map$1.$themedContext$inlined = context;
        footerActionsViewModelKt$userSwitcherViewModel$$inlined$map$1.$onUserSwitcherClicked$inlined = function1;
        VarHandle.storeStoreFence();
        return FlowKt.distinctUntilChanged(footerActionsViewModelKt$userSwitcherViewModel$$inlined$map$1);
    }
}
