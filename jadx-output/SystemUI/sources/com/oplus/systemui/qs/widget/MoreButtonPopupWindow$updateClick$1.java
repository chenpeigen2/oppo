package com.oplus.systemui.qs.widget;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.provider.Settings;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import com.android.keyguard.OplusKeyguardDependencyEx;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.Dependency;
import com.android.systemui.DependencyEx;
import com.android.systemui.media.controls.shared.model.MediaData;
import com.android.systemui.media.dialog.MediaOutputDialogManager;
import com.android.systemui.oplusutils.OsBinderCacheUtils;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.qs.deprecated.QSPanelController;
import com.android.systemui.qs.deprecated.QSPanelController$$ExternalSyntheticLambda0;
import com.android.systemui.shade.NotificationPanelViewController;
import com.android.systemui.shade.NotificationShadeWindowView;
import com.android.systemui.statusbar.phone.CentralSurfaces;
import com.oplus.systemui.keyguard.OplusKeyguardViewMediatorExImpl$$ExternalSyntheticOutline0;
import com.oplus.systemui.qs.anim.OplusQSActivityStarter;
import com.oplus.systemui.qs.media.OplusQsMediaUtil;
import com.oplus.systemui.statusbar.notification.dependence.NotificationDependOnCommonImpl;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.SystemUIThreadUtil;
import com.oplusos.systemui.notification.logger.OplusNotificationLogger;
import com.oplusos.systemui.qs.util.QsStatisticUtil;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class MoreButtonPopupWindow$updateClick$1 implements AdapterView.OnItemClickListener {
    public /* synthetic */ MoreButtonPopupWindow this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.qs.widget.MoreButtonPopupWindow$updateClick$1$3, reason: invalid class name */
    public final class AnonymousClass3 implements Runnable {
        public /* synthetic */ int $currentUser;
        public /* synthetic */ MoreButtonPopupWindow this$0;

        @Override // java.lang.Runnable
        public final void run() {
            int currentUserId = OsBinderCacheUtils.getCurrentUserId();
            int i = this.$currentUser;
            MoreButtonPopupWindow moreButtonPopupWindow = this.this$0;
            if (currentUserId != i) {
                if (moreButtonPopupWindow.mShadeViewController instanceof NotificationPanelViewController) {
                    ((NotificationPanelViewController) this.this$0.mShadeViewController).getQsController().closeQsCustomizer();
                    return;
                }
                return;
            }
            if (((NotificationDependOnCommonImpl) moreButtonPopupWindow.notificationDependOnCommon).isFullyCollapsed()) {
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG)) {
                    Log.d("SystemUi--SystemUi--", "MoreButtonPopupWindow-->qs is not isExpanded, return");
                    return;
                }
                return;
            }
            QSPanelController qSPanelController = this.this$0.qsPanelController;
            CentralSurfaces centralSurfaces = this.this$0.statusBar;
            NotificationShadeWindowView notificationShadeWindowView = centralSurfaces != null ? centralSurfaces.getNotificationShadeWindowView() : null;
            qSPanelController.getClass();
            QSPanelController$$ExternalSyntheticLambda0 qSPanelController$$ExternalSyntheticLambda0 = new QSPanelController$$ExternalSyntheticLambda0();
            qSPanelController$$ExternalSyntheticLambda0.f$0 = qSPanelController;
            qSPanelController$$ExternalSyntheticLambda0.f$1 = notificationShadeWindowView;
            VarHandle.storeStoreFence();
            notificationShadeWindowView.post(qSPanelController$$ExternalSyntheticLambda0);
            ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusBiometricAuthController().showOrHideFingerprintIconTemporarily(false, "MoreButtonPopupWindow, Edit QS");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.qs.widget.MoreButtonPopupWindow$updateClick$1$7, reason: invalid class name */
    public final class AnonymousClass7 implements Runnable {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ Object this$0;

        public /* synthetic */ AnonymousClass7(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            switch (this.$r8$classId) {
                case 0:
                    OplusFgsManagerController oplusFgsManagerController = ((MoreButtonPopupWindow) this.this$0).mOplusFgsManagerController;
                    if (oplusFgsManagerController != null) {
                        oplusFgsManagerController.showDetail();
                        break;
                    }
                    break;
                case 1:
                    Settings.Secure.putStringForUser(((MoreButtonPopupWindow) this.this$0).mContext.getContentResolver(), "qs_settings_has_open", "true", -2);
                    break;
                default:
                    ((ActivityStarter) DependencyEx.sDependency.getDependency(ActivityStarter.class)).startActivity((Intent) this.this$0, true, true, 536870912);
                    break;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        int id = this.this$0.getItemList().get(i).getCustomItemView().getId();
        View view2 = this.this$0.myDeviceLayout;
        Object[] objArr = 0;
        int i2 = 1;
        if (view2 != null && id == view2.getId()) {
            OplusNotificationLogger.logDevicePanel("MoreButtonPopupWindow", "device panel clicked");
            if (!this.this$0.isDevicePanelLandSpace()) {
                MoreButtonPopupWindow moreButtonPopupWindow = this.this$0;
                boolean z = moreButtonPopupWindow.mDeviceShow;
                moreButtonPopupWindow.mDeviceShow = !z;
                String str = !z ? "true" : "false";
                Context context = moreButtonPopupWindow.mContext;
                Settings.Secure.putStringForUser(context != null ? context.getContentResolver() : null, "qs_device_space", str, -2);
                this.this$0.updateDevice();
                return;
            }
            Intent intent = new Intent("com.oplus.mydevices.ACTION_DEVICE_CARD_HOME_ACTIVITY");
            intent.putExtra("event_enter_from", 1);
            this.this$0.mShadeViewController.collapse(false, 1.0f, "click");
            Handler handler = (Handler) Dependency.sDependency.getDependencyInner(Dependency.MAIN_HANDLER);
            AnonymousClass7 anonymousClass7 = new AnonymousClass7(2);
            anonymousClass7.this$0 = intent;
            VarHandle.storeStoreFence();
            handler.postDelayed(anonymousClass7, 400L);
            this.this$0.dismiss();
            return;
        }
        View view3 = this.this$0.editButton;
        if (view3 != null && id == view3.getId()) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_STATUSBAR)) {
                Log.d("SystemUi--Statusbar", "MoreButtonPopupWindow-->show Edit Switches");
            }
            int currentUserId = OsBinderCacheUtils.getCurrentUserId();
            ActivityStarter activityStarter = (ActivityStarter) DependencyEx.sDependency.getDependency(ActivityStarter.class);
            MoreButtonPopupWindow moreButtonPopupWindow2 = this.this$0;
            AnonymousClass3 anonymousClass3 = new AnonymousClass3();
            anonymousClass3.$currentUser = currentUserId;
            anonymousClass3.this$0 = moreButtonPopupWindow2;
            VarHandle.storeStoreFence();
            activityStarter.postQSRunnableDismissingKeyguard(anonymousClass3);
            this.this$0.dismiss();
            QsStatisticUtil.collectEditTitleTypeEvent(this.this$0.mContext, "edit_tile_click");
            return;
        }
        View view4 = this.this$0.outSwitchButton;
        if (view4 != null && id == view4.getId()) {
            MediaOutputDialogManager mediaOutputDialogManager = (MediaOutputDialogManager) DependencyEx.sDependency.getDependency(MediaOutputDialogManager.class);
            MediaData mediaDataSelectPlayingOnes = OplusQsMediaUtil.selectPlayingOnes();
            String packageName = mediaDataSelectPlayingOnes != null ? mediaDataSelectPlayingOnes.getPackageName() : null;
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                Log.d("SystemUi--QuickSettings", OplusKeyguardViewMediatorExImpl$$ExternalSyntheticOutline0.m("media output switch: mediaDataEmpty=", ", pkg=", packageName, mediaDataSelectPlayingOnes == null, "MoreButtonPopupWindow-->"));
            }
            MediaOutputDialogManager.create$default(mediaOutputDialogManager, packageName, true, null, true, false, mediaDataSelectPlayingOnes != null ? mediaDataSelectPlayingOnes.getToken() : null, false, 160);
            QsStatisticUtil.collectMediaPanelActionClick(this.this$0.mContext, "6");
            this.this$0.dismiss();
            return;
        }
        View view5 = this.this$0.settingsView;
        if (view5 == null || id != view5.getId()) {
            View view6 = this.this$0.fgsButton;
            if (view6 == null || id != view6.getId()) {
                return;
            }
            this.this$0.mView.setShowPoPWindows(true);
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_STATUSBAR)) {
                Log.d("SystemUi--Statusbar", "MoreButtonPopupWindow-->show fgsButton");
            }
            ActivityStarter activityStarter2 = (ActivityStarter) DependencyEx.sDependency.getDependency(ActivityStarter.class);
            MoreButtonPopupWindow moreButtonPopupWindow3 = this.this$0;
            AnonymousClass7 anonymousClass72 = new AnonymousClass7(objArr == true ? 1 : 0);
            anonymousClass72.this$0 = moreButtonPopupWindow3;
            VarHandle.storeStoreFence();
            activityStarter2.postQSRunnableDismissingKeyguard(anonymousClass72);
            this.this$0.dismiss();
            QsStatisticUtil.collectShortcutsCenterEvent$default(this.this$0.mContext, "fgs_manager_click", null, 12);
            return;
        }
        boolean zBooleanValue = ((Boolean) this.this$0.separateNotificationAndQSState.getEnableSeparateNotificationAndQS().getValue()).booleanValue();
        LogUtil.i$default(LogUtil.TAG_QS, "MoreButtonPopupWindow", KeyguardLogger$$ExternalSyntheticOutline0.m("handleQSSettingsOnClick isSeparateNotiAndQsEnable: ", zBooleanValue), null, 8);
        Intent intent2 = new Intent("com.oplus.notificationmanager.action.QS_CENTER_SHOW");
        intent2.addFlags(603979776);
        intent2.putExtra("key_separate_mode", zBooleanValue);
        try {
            View view7 = this.this$0.moreIcon;
            if (view7 != null) {
                this.this$0.oplusQSActivityStarter.onAnimationButtonClicked(view7, intent2, OplusQSActivityStarter.QSTransitionAnimator.SETTINGS);
            }
            LogUtil.i$default(LogUtil.TAG_QS, "MoreButtonPopupWindow", "start QsCenterActivity success", null, 8);
            QsStatisticUtil.collectSettingsClickEvent(this.this$0.mContext);
        } catch (ActivityNotFoundException e) {
            Log.e("MoreButtonPopupWindow", "Activity not found: " + e.getMessage());
        }
        MoreButtonPopupWindow moreButtonPopupWindow4 = this.this$0;
        Handler workHandler = SystemUIThreadUtil.getWorkHandler();
        AnonymousClass7 anonymousClass73 = new AnonymousClass7(i2);
        anonymousClass73.this$0 = moreButtonPopupWindow4;
        VarHandle.storeStoreFence();
        workHandler.post(anonymousClass73);
        this.this$0.dismiss();
    }
}
