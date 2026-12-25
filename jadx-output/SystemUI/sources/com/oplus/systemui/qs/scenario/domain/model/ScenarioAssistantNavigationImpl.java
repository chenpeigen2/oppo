package com.oplus.systemui.qs.scenario.domain.model;

import android.annotation.SuppressLint;
import android.app.ActivityOptions;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.UserHandle;
import android.util.Log;
import android.view.View;
import com.android.systemui.application.impl.SystemUIApplicationImpl$$ExternalSyntheticOutline0;
import com.android.systemui.brightness.data.repository.BrightnessMirrorShowingRepository;
import com.android.systemui.plugins.ActivityStarter;
import com.oplus.systemui.plugins.scenario.ScenarioAssistantNavigation;
import com.oplus.systemui.qs.anim.OplusQSActivityStarter;
import com.oplus.systemui.scenario.host.impl.domain.viewmodel.PrivacyScenarioDialogViewModel;
import com.oplus.systemui.separate.OplusSeparateQSManager;
import com.oplus.wrapper.app.ActivityManager;
import com.oplus.zoomwindow.OplusZoomWindowManager;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.viewdialog.model.DialogPage;
import com.oplusos.systemui.viewdialog.domain.SysUIViewDialogInteractor;
import dagger.Lazy;
import java.util.Collection;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class ScenarioAssistantNavigationImpl implements ScenarioAssistantNavigation {
    public static final Companion Companion = new Companion();
    private static final String TAG = "PrivacyScenarioNavigationDelegate";
    private final MutableStateFlow _pageStack;
    private final Lazy activityStarter;
    private final BrightnessMirrorShowingRepository brightnessMirrorShowingRepository;
    private final Context context;
    private final PrivacyScenarioDialogViewModel dialogViewModel;
    private final CoroutineScope mainScope;
    private final Lazy oplusActivityStarter;
    private final StateFlow pageStack;
    private final OplusSeparateQSManager separateQSManager;
    private final SysUIViewDialogInteractor viewDialogInteractor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface Factory {
        ScenarioAssistantNavigationImpl create(PrivacyScenarioDialogViewModel privacyScenarioDialogViewModel);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.qs.scenario.domain.model.ScenarioAssistantNavigationImpl$collapseQSPanel$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ boolean $force;
        final /* synthetic */ boolean $shouldAnimate;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(boolean z, boolean z2, Continuation continuation) {
            super(2, continuation);
            this.$shouldAnimate = z;
            this.$force = z2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return ScenarioAssistantNavigationImpl.this.new AnonymousClass1(this.$shouldAnimate, this.$force, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            boolean z = this.$shouldAnimate;
            boolean z2 = this.$force;
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                Log.d("SystemUi--QuickSettings", SystemUIApplicationImpl$$ExternalSyntheticOutline0.m("collapseQSPanel: shouldAnimate = ", ", force = ", "PrivacyScenarioNavigationDelegate-->", z, z2));
            }
            OplusSeparateQSManager.collapseQSPanel$default(ScenarioAssistantNavigationImpl.this.separateQSManager, this.$shouldAnimate, this.$force, false, null, 12);
            return Unit.INSTANCE;
        }
    }

    public ScenarioAssistantNavigationImpl(CoroutineScope coroutineScope, Context context, PrivacyScenarioDialogViewModel privacyScenarioDialogViewModel, OplusSeparateQSManager oplusSeparateQSManager, Lazy lazy, Lazy lazy2, SysUIViewDialogInteractor sysUIViewDialogInteractor, BrightnessMirrorShowingRepository brightnessMirrorShowingRepository) {
        this.mainScope = coroutineScope;
        this.context = context;
        this.dialogViewModel = privacyScenarioDialogViewModel;
        this.separateQSManager = oplusSeparateQSManager;
        this.activityStarter = lazy;
        this.oplusActivityStarter = lazy2;
        this.viewDialogInteractor = sysUIViewDialogInteractor;
        this.brightnessMirrorShowingRepository = brightnessMirrorShowingRepository;
        MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(CollectionsKt__CollectionsKt.emptyList());
        this._pageStack = MutableStateFlow;
        this.pageStack = FlowKt.asStateFlow(MutableStateFlow);
    }

    public final void collapseQSPanel() {
        BuildersKt.launch$default(this.mainScope, Dispatchers.getMain().getImmediate(), null, new AnonymousClass1(true, true, null), 2);
    }

    public final void dismissDialog() {
        this.viewDialogInteractor.dismissDialog("animate");
    }

    @Override // com.oplus.systemui.plugins.scenario.ScenarioAssistantNavigation, com.oplusos.systemui.common.viewdialog.model.ViewDialogNavigation
    public StateFlow getPageStack() {
        return this.pageStack;
    }

    public final boolean navigateBack() {
        List list = (List) this._pageStack.getValue();
        boolean zIsEmpty = list.isEmpty();
        boolean z = !zIsEmpty;
        if (!zIsEmpty) {
            this._pageStack.setValue(CollectionsKt___CollectionsKt.dropLast(list, 1));
        }
        return z;
    }

    @Override // com.oplus.systemui.plugins.scenario.ScenarioAssistantNavigation, com.oplusos.systemui.common.viewdialog.model.ViewDialogNavigation
    public void navigateTo(DialogPage dialogPage) {
        MutableStateFlow mutableStateFlow = this._pageStack;
        mutableStateFlow.setValue(CollectionsKt___CollectionsKt.plus((Collection<? extends DialogPage>) mutableStateFlow.getValue(), dialogPage));
    }

    @Override // com.oplus.systemui.plugins.scenario.ScenarioAssistantNavigation
    public void postStartActivityDismissingKeyguard(Intent intent, int i, View view) {
        if (view != null) {
            ((OplusQSActivityStarter) this.oplusActivityStarter.get()).onAnimationButtonClicked(view, intent, OplusQSActivityStarter.QSTransitionAnimator.QUICKENTRANCE);
        } else {
            ((ActivityStarter) this.activityStarter.get()).startActivity(intent, true);
        }
    }

    @Override // com.oplus.systemui.plugins.scenario.ScenarioAssistantNavigation
    public void setMirrorShowing(boolean z) {
        this.brightnessMirrorShowingRepository.setMirrorShowing(z);
    }

    @Override // com.oplus.systemui.plugins.scenario.ScenarioAssistantNavigation
    public void showHeaderTips(String str) {
        this.dialogViewModel.showHeaderTips(str);
    }

    @Override // com.oplus.systemui.plugins.scenario.ScenarioAssistantNavigation
    public void startActivityByZoonWindow(Intent intent) {
        Bundle bundle = ActivityOptions.makeBasic().setLaunchDisplayId(0).toBundle();
        bundle.putInt("extra_window_mode", 100);
        OplusZoomWindowManager.getInstance().startZoomWindow(intent, bundle, ActivityManager.getCurrentUser(), this.context.getPackageName());
    }

    @Override // com.oplus.systemui.plugins.scenario.ScenarioAssistantNavigation
    @SuppressLint({"MissingPermission"})
    public void startService(Intent intent) {
        this.context.startForegroundServiceAsUser(intent, new UserHandle(ActivityManager.getCurrentUser()));
    }
}
