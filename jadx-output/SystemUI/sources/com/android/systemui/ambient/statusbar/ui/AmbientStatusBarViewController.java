package com.android.systemui.ambient.statusbar.ui;

import android.app.AlarmManager;
import android.content.res.Resources;
import android.text.format.DateFormat;
import android.view.View;
import com.android.app.displaylib.PerDisplayInstanceRepositoryImpl;
import com.android.app.displaylib.PerDisplayRepository;
import com.android.systemui.R;
import com.android.systemui.ambient.statusbar.ui.AmbientStatusBarViewModel;
import com.android.systemui.communal.domain.interactor.CommunalSceneInteractor;
import com.android.systemui.display.dagger.SystemUIDisplaySubcomponent;
import com.android.systemui.dreams.DreamLogger;
import com.android.systemui.dreams.DreamOverlayStateController;
import com.android.systemui.dreams.DreamOverlayStatusBarItemsProvider;
import com.android.systemui.dreams.DreamOverlayStatusBarItemsProvider$$ExternalSyntheticLambda0;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.privacy.PrivacyItemController;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.statusbar.notification.icon.ui.viewbinder.ConnectedDisplaysStatusBarNotificationIconViewStore;
import com.android.systemui.statusbar.pipeline.wifi.domain.interactor.WifiInteractor;
import com.android.systemui.statusbar.policy.IndividualSensorPrivacyController;
import com.android.systemui.statusbar.policy.IndividualSensorPrivacyControllerImpl;
import com.android.systemui.statusbar.policy.NextAlarmController;
import com.android.systemui.statusbar.policy.NextAlarmControllerImpl;
import com.android.systemui.statusbar.policy.ZenModeController;
import com.android.systemui.statusbar.policy.ZenModeControllerImpl;
import com.android.systemui.statusbar.window.StatusBarWindowStateController;
import com.android.systemui.util.ViewController;
import com.android.systemui.util.kotlin.JavaAdapterKt;
import com.android.systemui.util.time.DateFormatUtil;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Optional;
import java.util.concurrent.Executor;
import kotlinx.coroutines.DisposableHandle;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public class AmbientStatusBarViewController extends ViewController {
    public final AlarmManager mAlarmManager;
    public final CommunalSceneInteractor mCommunalSceneInteractor;
    public boolean mCommunalVisible;
    public final DateFormatUtil mDateFormatUtil;
    public final Optional mDreamOverlayNotificationCountProvider;
    public final DreamOverlayStateController.Callback mDreamOverlayStateCallback;
    public final DreamOverlayStateController mDreamOverlayStateController;
    public boolean mEntryAnimationsFinished;
    public final List mExtraStatusBarItems;
    public final ArrayList mFlows;
    public boolean mIsAttached;
    public final DreamLogger mLogger;
    public final Executor mMainExecutor;
    public final AmbientStatusBarViewController$$ExternalSyntheticLambda6 mNextAlarmCallback;
    public final NextAlarmController mNextAlarmController;
    public final PrivacyItemController mPrivacyItemController;
    public final PrivacyItemController.Callback mPrivacyItemControllerCallback;
    public final Resources mResources;
    public final AmbientStatusBarViewController$$ExternalSyntheticLambda5 mSensorCallback;
    public final IndividualSensorPrivacyController mSensorPrivacyController;
    public final DreamOverlayStatusBarItemsProvider mStatusBarItemsProvider;
    public final AmbientStatusBarViewController$$ExternalSyntheticLambda7 mStatusBarItemsProviderCallback;
    public final StatusBarWindowStateController mStatusBarWindowStateController;
    public final AmbientStatusBarViewController$$ExternalSyntheticLambda8 mStatusBarWindowStateListener;
    public final UserTracker mUserTracker;
    public final WifiInteractor mWifiInteractor;
    public final AnonymousClass2 mZenModeCallback;
    public final ZenModeController mZenModeController;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.ambient.statusbar.ui.AmbientStatusBarViewController$1, reason: invalid class name */
    public final class AnonymousClass1 implements DreamOverlayStateController.Callback {
        public /* synthetic */ AmbientStatusBarViewController this$0;

        @Override // com.android.systemui.dreams.DreamOverlayStateController.Callback
        public final void onStateChanged() throws Resources.NotFoundException {
            AmbientStatusBarViewController ambientStatusBarViewController = this.this$0;
            DreamOverlayStateController dreamOverlayStateController = ambientStatusBarViewController.mDreamOverlayStateController;
            ambientStatusBarViewController.mEntryAnimationsFinished = dreamOverlayStateController.containsState(4);
            ambientStatusBarViewController.updateVisibility$7();
            ambientStatusBarViewController.showIcon(6, R.string.assistant_attention_content_description, dreamOverlayStateController.containsState(16));
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.ambient.statusbar.ui.AmbientStatusBarViewController$2, reason: invalid class name */
    public final class AnonymousClass2 implements ZenModeController.Callback {
        public /* synthetic */ AmbientStatusBarViewController this$0;

        @Override // com.android.systemui.statusbar.policy.ZenModeController.Callback
        public final void onZenChanged(int i) throws Resources.NotFoundException {
            AmbientStatusBarViewController ambientStatusBarViewController = this.this$0;
            ambientStatusBarViewController.showIcon(5, R.string.priority_mode_dream_overlay_content_description, ambientStatusBarViewController.mZenModeController.getZen() != 0);
        }
    }

    public AmbientStatusBarViewController(AmbientStatusBarView ambientStatusBarView, Resources resources, Executor executor, AlarmManager alarmManager, NextAlarmController nextAlarmController, DateFormatUtil dateFormatUtil, IndividualSensorPrivacyController individualSensorPrivacyController, Optional<Object> optional, ZenModeController zenModeController, PerDisplayRepository perDisplayRepository, DreamOverlayStatusBarItemsProvider dreamOverlayStatusBarItemsProvider, DreamOverlayStateController dreamOverlayStateController, UserTracker userTracker, WifiInteractor wifiInteractor, PrivacyItemController privacyItemController, CommunalSceneInteractor communalSceneInteractor, AmbientStatusBarViewModel.Factory factory, ConnectedDisplaysStatusBarNotificationIconViewStore.Factory factory2, LogBuffer logBuffer, PerDisplayRepository perDisplayRepository2) {
        super(ambientStatusBarView);
        this.mExtraStatusBarItems = new ArrayList();
        this.mEntryAnimationsFinished = false;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mDreamOverlayStateCallback = anonymousClass1;
        AmbientStatusBarViewController$$ExternalSyntheticLambda5 ambientStatusBarViewController$$ExternalSyntheticLambda5 = new AmbientStatusBarViewController$$ExternalSyntheticLambda5();
        ambientStatusBarViewController$$ExternalSyntheticLambda5.f$0 = this;
        VarHandle.storeStoreFence();
        this.mSensorCallback = ambientStatusBarViewController$$ExternalSyntheticLambda5;
        AmbientStatusBarViewController$$ExternalSyntheticLambda6 ambientStatusBarViewController$$ExternalSyntheticLambda6 = new AmbientStatusBarViewController$$ExternalSyntheticLambda6();
        ambientStatusBarViewController$$ExternalSyntheticLambda6.f$0 = this;
        VarHandle.storeStoreFence();
        this.mNextAlarmCallback = ambientStatusBarViewController$$ExternalSyntheticLambda6;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        this.mZenModeCallback = anonymousClass2;
        AmbientStatusBarViewController$$ExternalSyntheticLambda7 ambientStatusBarViewController$$ExternalSyntheticLambda7 = new AmbientStatusBarViewController$$ExternalSyntheticLambda7();
        ambientStatusBarViewController$$ExternalSyntheticLambda7.f$0 = this;
        VarHandle.storeStoreFence();
        this.mStatusBarItemsProviderCallback = ambientStatusBarViewController$$ExternalSyntheticLambda7;
        AmbientStatusBarViewController$$ExternalSyntheticLambda8 ambientStatusBarViewController$$ExternalSyntheticLambda8 = new AmbientStatusBarViewController$$ExternalSyntheticLambda8();
        ambientStatusBarViewController$$ExternalSyntheticLambda8.f$0 = this;
        VarHandle.storeStoreFence();
        this.mStatusBarWindowStateListener = ambientStatusBarViewController$$ExternalSyntheticLambda8;
        AmbientStatusBarViewController$$ExternalSyntheticLambda9 ambientStatusBarViewController$$ExternalSyntheticLambda9 = new AmbientStatusBarViewController$$ExternalSyntheticLambda9();
        ambientStatusBarViewController$$ExternalSyntheticLambda9.f$0 = this;
        VarHandle.storeStoreFence();
        this.mPrivacyItemControllerCallback = ambientStatusBarViewController$$ExternalSyntheticLambda9;
        this.mFlows = new ArrayList();
        this.mResources = resources;
        this.mMainExecutor = executor;
        this.mAlarmManager = alarmManager;
        this.mNextAlarmController = nextAlarmController;
        this.mDateFormatUtil = dateFormatUtil;
        this.mSensorPrivacyController = individualSensorPrivacyController;
        this.mDreamOverlayNotificationCountProvider = optional;
        this.mStatusBarWindowStateController = ((SystemUIDisplaySubcomponent) ((PerDisplayInstanceRepositoryImpl) perDisplayRepository).getOrDefault(ambientStatusBarView.getContext().getDisplayId())).getStatusBarWindowStateController();
        this.mStatusBarItemsProvider = dreamOverlayStatusBarItemsProvider;
        this.mZenModeController = zenModeController;
        this.mDreamOverlayStateController = dreamOverlayStateController;
        this.mUserTracker = userTracker;
        this.mWifiInteractor = wifiInteractor;
        this.mPrivacyItemController = privacyItemController;
        this.mCommunalSceneInteractor = communalSceneInteractor;
        this.mLogger = new DreamLogger(logBuffer, "DreamStatusBarCtrl");
    }

    @Override // com.android.systemui.util.ViewController
    public final void destroy() {
        this.mPrivacyItemController.removeCallback(this.mPrivacyItemControllerCallback);
        this.mStatusBarWindowStateController.removeListener(this.mStatusBarWindowStateListener);
        super.destroy();
    }

    @Override // com.android.systemui.util.ViewController
    public final void onInit() {
        this.mStatusBarWindowStateController.addListener(this.mStatusBarWindowStateListener);
        this.mPrivacyItemController.addCallback(this.mPrivacyItemControllerCallback);
    }

    @Override // com.android.systemui.util.ViewController
    public final void onViewAttached() throws Resources.NotFoundException {
        this.mIsAttached = true;
        ArrayList arrayList = this.mFlows;
        View view = this.mView;
        Flow wifiNetwork = this.mWifiInteractor.getWifiNetwork();
        AmbientStatusBarViewController$$ExternalSyntheticLambda0 ambientStatusBarViewController$$ExternalSyntheticLambda0 = new AmbientStatusBarViewController$$ExternalSyntheticLambda0(1 == true ? 1 : 0);
        ambientStatusBarViewController$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        arrayList.add(JavaAdapterKt.collectFlow(view, wifiNetwork, ambientStatusBarViewController$$ExternalSyntheticLambda0));
        ArrayList arrayList2 = this.mFlows;
        View view2 = this.mView;
        StateFlow stateFlowIsCommunalVisible = this.mCommunalSceneInteractor.isCommunalVisible();
        AmbientStatusBarViewController$$ExternalSyntheticLambda0 ambientStatusBarViewController$$ExternalSyntheticLambda02 = new AmbientStatusBarViewController$$ExternalSyntheticLambda0(2);
        ambientStatusBarViewController$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        arrayList2.add(JavaAdapterKt.collectFlow(view2, stateFlowIsCommunalVisible, ambientStatusBarViewController$$ExternalSyntheticLambda02));
        ((NextAlarmControllerImpl) this.mNextAlarmController).addCallback(this.mNextAlarmCallback);
        updateAlarmStatusIcon();
        AmbientStatusBarViewController$$ExternalSyntheticLambda5 ambientStatusBarViewController$$ExternalSyntheticLambda5 = this.mSensorCallback;
        IndividualSensorPrivacyController individualSensorPrivacyController = this.mSensorPrivacyController;
        ((IndividualSensorPrivacyControllerImpl) individualSensorPrivacyController).addCallback(ambientStatusBarViewController$$ExternalSyntheticLambda5);
        IndividualSensorPrivacyControllerImpl individualSensorPrivacyControllerImpl = (IndividualSensorPrivacyControllerImpl) individualSensorPrivacyController;
        boolean zIsSensorBlocked = individualSensorPrivacyControllerImpl.isSensorBlocked(1);
        int i = 3;
        showIcon(3, R.string.camera_blocked_dream_overlay_content_description, individualSensorPrivacyControllerImpl.isSensorBlocked(2));
        showIcon(4, R.string.microphone_blocked_dream_overlay_content_description, zIsSensorBlocked);
        AnonymousClass2 anonymousClass2 = this.mZenModeCallback;
        ZenModeController zenModeController = this.mZenModeController;
        ((ZenModeControllerImpl) zenModeController).addCallback(anonymousClass2);
        int zen = zenModeController.getZen();
        int i2 = 0;
        showIcon(5, R.string.priority_mode_dream_overlay_content_description, zen != 0);
        Optional optional = this.mDreamOverlayNotificationCountProvider;
        AmbientStatusBarViewController$$ExternalSyntheticLambda0 ambientStatusBarViewController$$ExternalSyntheticLambda03 = new AmbientStatusBarViewController$$ExternalSyntheticLambda0(i);
        ambientStatusBarViewController$$ExternalSyntheticLambda03.f$0 = this;
        VarHandle.storeStoreFence();
        optional.ifPresent(ambientStatusBarViewController$$ExternalSyntheticLambda03);
        DreamOverlayStatusBarItemsProvider dreamOverlayStatusBarItemsProvider = this.mStatusBarItemsProvider;
        Executor executor = dreamOverlayStatusBarItemsProvider.mExecutor;
        DreamOverlayStatusBarItemsProvider$$ExternalSyntheticLambda0 dreamOverlayStatusBarItemsProvider$$ExternalSyntheticLambda0 = new DreamOverlayStatusBarItemsProvider$$ExternalSyntheticLambda0(i2);
        dreamOverlayStatusBarItemsProvider$$ExternalSyntheticLambda0.f$0 = dreamOverlayStatusBarItemsProvider;
        dreamOverlayStatusBarItemsProvider$$ExternalSyntheticLambda0.f$1 = this.mStatusBarItemsProviderCallback;
        VarHandle.storeStoreFence();
        executor.execute(dreamOverlayStatusBarItemsProvider$$ExternalSyntheticLambda0);
        this.mDreamOverlayStateController.addCallback(this.mDreamOverlayStateCallback);
    }

    @Override // com.android.systemui.util.ViewController
    public final void onViewDetached() {
        ((ZenModeControllerImpl) this.mZenModeController).removeCallback(this.mZenModeCallback);
        ((IndividualSensorPrivacyControllerImpl) this.mSensorPrivacyController).removeCallback(this.mSensorCallback);
        ((NextAlarmControllerImpl) this.mNextAlarmController).removeCallback(this.mNextAlarmCallback);
        Optional optional = this.mDreamOverlayNotificationCountProvider;
        AmbientStatusBarViewController$$ExternalSyntheticLambda0 ambientStatusBarViewController$$ExternalSyntheticLambda0 = new AmbientStatusBarViewController$$ExternalSyntheticLambda0(0);
        ambientStatusBarViewController$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        optional.ifPresent(ambientStatusBarViewController$$ExternalSyntheticLambda0);
        DreamOverlayStatusBarItemsProvider dreamOverlayStatusBarItemsProvider = this.mStatusBarItemsProvider;
        Executor executor = dreamOverlayStatusBarItemsProvider.mExecutor;
        DreamOverlayStatusBarItemsProvider$$ExternalSyntheticLambda0 dreamOverlayStatusBarItemsProvider$$ExternalSyntheticLambda0 = new DreamOverlayStatusBarItemsProvider$$ExternalSyntheticLambda0(1);
        dreamOverlayStatusBarItemsProvider$$ExternalSyntheticLambda0.f$0 = dreamOverlayStatusBarItemsProvider;
        dreamOverlayStatusBarItemsProvider$$ExternalSyntheticLambda0.f$1 = this.mStatusBarItemsProviderCallback;
        VarHandle.storeStoreFence();
        executor.execute(dreamOverlayStatusBarItemsProvider$$ExternalSyntheticLambda0);
        ((AmbientStatusBarView) this.mView).mExtraSystemStatusViewGroup.removeAllViews();
        DreamOverlayStateController dreamOverlayStateController = this.mDreamOverlayStateController;
        dreamOverlayStateController.setDreamOverlayStatusBarVisible(false);
        dreamOverlayStateController.removeCallback(this.mDreamOverlayStateCallback);
        ArrayList arrayList = this.mFlows;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((DisposableHandle) obj).dispose();
        }
        this.mFlows.clear();
        this.mIsAttached = false;
    }

    public void setTranslationY(float f) {
        ((AmbientStatusBarView) this.mView).setTranslationY(f);
    }

    public final void showIcon(int i, int i2, boolean z) throws Resources.NotFoundException {
        String string = this.mResources.getString(i2);
        Executor executor = this.mMainExecutor;
        AmbientStatusBarViewController$$ExternalSyntheticLambda4 ambientStatusBarViewController$$ExternalSyntheticLambda4 = new AmbientStatusBarViewController$$ExternalSyntheticLambda4();
        ambientStatusBarViewController$$ExternalSyntheticLambda4.f$0 = this;
        ambientStatusBarViewController$$ExternalSyntheticLambda4.f$1 = z;
        ambientStatusBarViewController$$ExternalSyntheticLambda4.f$2 = i;
        ambientStatusBarViewController$$ExternalSyntheticLambda4.f$3 = string;
        VarHandle.storeStoreFence();
        executor.execute(ambientStatusBarViewController$$ExternalSyntheticLambda4);
    }

    public final void updateAlarmStatusIcon() throws Resources.NotFoundException {
        String string;
        AlarmManager.AlarmClockInfo nextAlarmClock = this.mAlarmManager.getNextAlarmClock(this.mUserTracker.getUserId());
        boolean z = nextAlarmClock != null && nextAlarmClock.getTriggerTime() > 0;
        if (z) {
            string = this.mResources.getString(R.string.accessibility_quick_settings_alarm, DateFormat.format(DateFormat.getBestDateTimePattern(Locale.getDefault(), this.mDateFormatUtil.is24HourFormat() ? "EHm" : "Ehma"), nextAlarmClock.getTriggerTime()).toString());
        } else {
            string = null;
        }
        Executor executor = this.mMainExecutor;
        AmbientStatusBarViewController$$ExternalSyntheticLambda4 ambientStatusBarViewController$$ExternalSyntheticLambda4 = new AmbientStatusBarViewController$$ExternalSyntheticLambda4();
        ambientStatusBarViewController$$ExternalSyntheticLambda4.f$0 = this;
        ambientStatusBarViewController$$ExternalSyntheticLambda4.f$1 = z;
        ambientStatusBarViewController$$ExternalSyntheticLambda4.f$2 = 2;
        ambientStatusBarViewController$$ExternalSyntheticLambda4.f$3 = string;
        VarHandle.storeStoreFence();
        executor.execute(ambientStatusBarViewController$$ExternalSyntheticLambda4);
    }

    public final void updateVisibility$7() {
        int visibility = ((AmbientStatusBarView) this.mView).getVisibility();
        DreamOverlayStateController dreamOverlayStateController = this.mDreamOverlayStateController;
        int i = ((dreamOverlayStateController.containsState(2) || this.mStatusBarWindowStateController.windowState == 0) && !this.mCommunalVisible) ? 4 : 0;
        if (visibility == i) {
            return;
        }
        ((AmbientStatusBarView) this.mView).setVisibility(i);
        dreamOverlayStateController.setDreamOverlayStatusBarVisible(i == 0);
    }

    public void updateWifiUnavailableStatusIcon(boolean z) throws Resources.NotFoundException {
        showIcon(1, R.string.wifi_unavailable_dream_overlay_content_description, !z);
    }
}
