package com.android.systemui.qs.footer.ui.viewmodel;

import android.content.Context;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwner;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.globalactions.GlobalActionsDialogLite;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.plugins.FalsingManager;
import com.android.systemui.qs.footer.domain.interactor.FooterActionsInteractor;
import com.android.systemui.qs.panels.domain.interactor.TextFeedbackInteractor;
import com.android.systemui.user.domain.interactor.SelectedUserInteractor;
import java.lang.invoke.VarHandle;
import javax.inject.Provider;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class FooterActionsViewModel {
    private final MutableStateFlow _alpha;
    private final MutableStateFlow _backgroundAlpha;
    private final StateFlow alpha;
    private final StateFlow backgroundAlpha;
    private final Flow foregroundServices;
    private final Function2 observeDeviceMonitoringDialogRequests;
    private final FooterActionsButtonViewModel power;
    private final Flow security;
    private final Flow settings;
    private final Flow textFeedback;
    private final Flow userSwitcher;

    public FooterActionsViewModel(Flow flow, Flow flow2, Flow flow3, Flow flow4, FooterActionsButtonViewModel footerActionsButtonViewModel, Flow flow5, Function2 function2) {
        this.security = flow;
        this.foregroundServices = flow2;
        this.userSwitcher = flow3;
        this.settings = flow4;
        this.power = footerActionsButtonViewModel;
        this.textFeedback = flow5;
        this.observeDeviceMonitoringDialogRequests = function2;
        Float fValueOf = Float.valueOf(1.0f);
        MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(fValueOf);
        this._alpha = MutableStateFlow;
        this.alpha = FlowKt.asStateFlow(MutableStateFlow);
        MutableStateFlow MutableStateFlow2 = StateFlowKt.MutableStateFlow(fValueOf);
        this._backgroundAlpha = MutableStateFlow2;
        this.backgroundAlpha = FlowKt.asStateFlow(MutableStateFlow2);
    }

    public final StateFlow getAlpha() {
        return this.alpha;
    }

    public final StateFlow getBackgroundAlpha() {
        return this.backgroundAlpha;
    }

    public final Flow getForegroundServices() {
        return this.foregroundServices;
    }

    public final Function2 getObserveDeviceMonitoringDialogRequests() {
        return this.observeDeviceMonitoringDialogRequests;
    }

    public final FooterActionsButtonViewModel getPower() {
        return this.power;
    }

    public final Flow getSecurity() {
        return this.security;
    }

    public final Flow getSettings() {
        return this.settings;
    }

    public final Flow getTextFeedback() {
        return this.textFeedback;
    }

    public final Flow getUserSwitcher() {
        return this.userSwitcher;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Factory {
        private final ActivityStarter activityStarter;
        private final Context context;
        private final FalsingManager falsingManager;
        private final FooterActionsInteractor footerActionsInteractor;
        private final Provider globalActionsDialogLiteProvider;
        private final SelectedUserInteractor selectedUserInteractor;
        public final boolean showPowerButton;
        private final TextFeedbackInteractor textFeedbackInteractor;

        public Factory(Context context, FalsingManager falsingManager, FooterActionsInteractor footerActionsInteractor, Provider provider, ActivityStarter activityStarter, TextFeedbackInteractor textFeedbackInteractor, SelectedUserInteractor selectedUserInteractor, boolean z) {
            this.context = context;
            this.falsingManager = falsingManager;
            this.footerActionsInteractor = footerActionsInteractor;
            this.globalActionsDialogLiteProvider = provider;
            this.activityStarter = activityStarter;
            this.textFeedbackInteractor = textFeedbackInteractor;
            this.selectedUserInteractor = selectedUserInteractor;
            this.showPowerButton = z;
        }

        public final FooterActionsViewModel create(LifecycleOwner lifecycleOwner) {
            GlobalActionsDialogLite globalActionsDialogLite = (GlobalActionsDialogLite) this.globalActionsDialogLiteProvider.get();
            if (lifecycleOwner.getLifecycle().getCurrentState() == Lifecycle.State.DESTROYED) {
                globalActionsDialogLite.destroy();
            } else {
                Lifecycle lifecycle = lifecycleOwner.getLifecycle();
                FooterActionsViewModel$Factory$create$1 footerActionsViewModel$Factory$create$1 = new FooterActionsViewModel$Factory$create$1();
                footerActionsViewModel$Factory$create$1.$globalActionsDialogLite = globalActionsDialogLite;
                VarHandle.storeStoreFence();
                lifecycle.addObserver(footerActionsViewModel$Factory$create$1);
            }
            Context context = this.context;
            FooterActionsInteractor footerActionsInteractor = this.footerActionsInteractor;
            TextFeedbackInteractor textFeedbackInteractor = this.textFeedbackInteractor;
            FalsingManager falsingManager = this.falsingManager;
            globalActionsDialogLite.getClass();
            return FooterActionsViewModelKt.createFooterActionsViewModel(context, footerActionsInteractor, textFeedbackInteractor, falsingManager, globalActionsDialogLite, this.activityStarter, this.showPowerButton, this.selectedUserInteractor);
        }

        public final FooterActionsViewModel create(LifecycleCoroutineScope lifecycleCoroutineScope) {
            GlobalActionsDialogLite globalActionsDialogLite = (GlobalActionsDialogLite) this.globalActionsDialogLiteProvider.get();
            if (CoroutineScopeKt.isActive(lifecycleCoroutineScope)) {
                CoroutineTracingKt.launchTraced$default(lifecycleCoroutineScope, null, null, CoroutineStart.ATOMIC, new FooterActionsViewModel$Factory$create$2(globalActionsDialogLite, null), 3);
            } else {
                globalActionsDialogLite.destroy();
            }
            Context context = this.context;
            FooterActionsInteractor footerActionsInteractor = this.footerActionsInteractor;
            TextFeedbackInteractor textFeedbackInteractor = this.textFeedbackInteractor;
            FalsingManager falsingManager = this.falsingManager;
            globalActionsDialogLite.getClass();
            return FooterActionsViewModelKt.createFooterActionsViewModel(context, footerActionsInteractor, textFeedbackInteractor, falsingManager, globalActionsDialogLite, this.activityStarter, this.showPowerButton, this.selectedUserInteractor);
        }
    }
}
