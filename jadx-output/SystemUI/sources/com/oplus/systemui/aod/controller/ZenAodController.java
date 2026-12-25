package com.oplus.systemui.aod.controller;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.widget.FrameLayout;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import com.android.settingslib.volume.MediaSessions$MediaControllerRecord$$ExternalSyntheticOutline0;
import com.android.systemui.Dependency;
import com.android.systemui.R;
import com.android.systemui.keyguard.ScreenLifecycle;
import com.oplus.systemui.aod.aodclock.off.BaseRootLayout;
import com.oplus.systemui.aod.aodclock.off.battery.BatteryStatus;
import com.oplus.systemui.aod.aodclock.util.CommonUtils;
import com.oplus.systemui.aod.common.DreamHelper;
import com.oplus.systemui.aod.controller.BaseAodController;
import com.oplus.systemui.aod.display.AODDisplayUtil;
import com.oplus.systemui.aod.display.SmoothTransitionController;
import com.oplus.systemui.aod.receiver.AodUpdateReceiver;
import com.oplus.systemui.aod.utils.OplusOSAodManager;
import com.oplus.systemui.aod.zenmode.ZenAodData;
import com.oplus.systemui.aod.zenmode.ZenAodLayout;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class ZenAodController extends BaseAodController implements OplusOSAodManager.IAodDisplayStateChange {
    public int updateCount;
    private final ZenAodData zenAodData;
    private ZenAodLayout zenAodLayout;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.aod.controller.ZenAodController$startShow$1, reason: invalid class name */
    /* loaded from: classes8.dex */
    public final class AnonymousClass1 implements Runnable {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ ZenAodController this$0;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            BaseRootLayout rootLayout;
            switch (this.$r8$classId) {
                case 0:
                    if (this.this$0.getDreamingStarted() && (rootLayout = this.this$0.getRootLayout()) != null) {
                        rootLayout.setBackgroundColor(this.this$0.getContext().getColor(R.color.aod_clock_black));
                        break;
                    }
                    break;
                default:
                    int screenState = ((ScreenLifecycle) Dependency.sDependency.getDependencyInner(ScreenLifecycle.class)).getScreenState();
                    ZenAodController zenAodController = this.this$0;
                    if (screenState == 0) {
                        String tag = zenAodController.getTAG();
                        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
                            MediaSessions$MediaControllerRecord$$ExternalSyntheticOutline0.m(tag, "-->updateRootBgColor set background aod_clock_black.", "SystemUi--Aod");
                        }
                        BaseRootLayout rootLayout2 = this.this$0.getRootLayout();
                        if (rootLayout2 != null) {
                            rootLayout2.setBackgroundColor(this.this$0.getContext().getColor(R.color.aod_clock_black));
                            break;
                        }
                    } else {
                        String tag2 = zenAodController.getTAG();
                        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
                            MediaSessions$MediaControllerRecord$$ExternalSyntheticOutline0.m(tag2, "-->updateRootBgColor set background transparent.", "SystemUi--Aod");
                        }
                        BaseRootLayout rootLayout3 = this.this$0.getRootLayout();
                        if (rootLayout3 != null) {
                            rootLayout3.setBackgroundColor(0);
                            break;
                        }
                    }
                    break;
            }
        }
    }

    public ZenAodController(Context context) {
        super(context);
        this.zenAodData = ZenAodData.Companion.getInstance(context);
        this.updateCount = -1;
    }

    public final BatteryStatus getAodBatteryStatus() {
        return getBatteryStatus();
    }

    public final int getUpdateCount() {
        return this.updateCount;
    }

    @Override // com.oplus.systemui.aod.controller.BaseAodController
    public void handleAodShowingStateChange(Message message) {
        int i = message.what;
        if (i != 0) {
            if (i == 1) {
                ZenAodLayout zenAodLayout = this.zenAodLayout;
                if (zenAodLayout != null) {
                    zenAodLayout.showClock(i);
                    return;
                }
                return;
            }
            if (i != 3) {
                return;
            }
        }
        ZenAodLayout zenAodLayout2 = this.zenAodLayout;
        if (zenAodLayout2 != null) {
            zenAodLayout2.hideClock(i);
        }
    }

    @Override // com.oplus.systemui.aod.controller.BaseAodController
    public final void initPrivateComponent(boolean z) {
        if (z) {
            LogUtil.i$default(LogUtil.TAG_AOD, getTAG(), "initPrivateComponent, byWakeupReceiver: true", null, 8);
            return;
        }
        ZenAodLayout zenAodLayout = new ZenAodLayout(getContext().getApplicationContext(), null, this, 8, 0);
        this.zenAodLayout = zenAodLayout;
        zenAodLayout.setVisibility(8);
        BaseRootLayout rootLayout = getRootLayout();
        if (rootLayout != null) {
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
            layoutParams.gravity = 1;
            ZenAodLayout zenAodLayout2 = this.zenAodLayout;
            if (zenAodLayout2 != null) {
                rootLayout.addView(zenAodLayout2, layoutParams);
            }
        }
        LogUtil.i$default(LogUtil.TAG_AOD, getTAG(), "initDreamComponent, showZenClock", null, 8);
    }

    @Override // com.oplus.systemui.aod.controller.BaseAodController, com.oplus.systemui.aod.lifecycle.AodLifecycle.Observer
    public final void onDreamingStopped() {
        super.onDreamingStopped();
        BaseAodController.AodControllerUpdateReceiver updateReceiver = getUpdateReceiver();
        if (updateReceiver != null) {
            AodUpdateReceiver.getInstance().removeListener(updateReceiver);
        }
        ZenAodLayout zenAodLayout = this.zenAodLayout;
        if (zenAodLayout != null) {
            zenAodLayout.onZenAodLayoutDestroy();
        }
    }

    @Override // com.oplus.systemui.aod.utils.OplusOSAodManager.IAodDisplayStateChange
    public final void onEnergySavingNotifyHide() {
        if (!getOplusOsAodManager().mAodIsShow) {
            LogUtil.i$default(LogUtil.TAG_AOD, getTAG(), "onEnergySavingNotifyHide: return for aod is not displayed", null, 8);
            return;
        }
        BatteryStatus batteryStatus = getBatteryStatus();
        if (batteryStatus == null || !batteryStatus.isLowBattery()) {
            return;
        }
        LogUtil.i$default(LogUtil.TAG_AOD, getTAG(), "onEnergySavingNotifyHide", null, 8);
        getDisplayStateChangeHandler().sendEmptyMessage(3);
    }

    @Override // com.oplus.systemui.aod.utils.OplusOSAodManager.IAodDisplayStateChange
    public final void onNearStateChange(int i) {
        if (getAodData().mAodOptionsMgr.isCurrentAodEnableTimeOpen() && !CommonUtils.checkInDuration(getContext()) && SmoothTransitionController.Companion.getInstance(getContext()).isSupportPanoramicAllDay) {
            LogUtil.i$default(LogUtil.TAG_AOD, getTAG(), "onNearStateChange: checkInDuration false", null, 8);
            return;
        }
        LogUtil.i$default(LogUtil.TAG_AOD, getTAG(), ListPopupWindow$$ExternalSyntheticOutline0.m(i, "onNearStateChange: state = "), null, 8);
        if (i == 0 || i == 1) {
            getDisplayStateChangeHandler().sendEmptyMessage(i);
        }
    }

    @Override // com.oplus.systemui.aod.utils.OplusOSAodManager.IAodDisplayStateChange
    public final void onOrientationUpsideDown(int i) {
    }

    @Override // com.oplus.systemui.aod.controller.BaseAodController
    public final void performAodUpdate() {
        ZenAodLayout zenAodLayout = this.zenAodLayout;
        if (zenAodLayout != null) {
            zenAodLayout.performAodUpdate(false);
        }
    }

    public final void setUpdateCount(int i) {
        this.updateCount = i;
    }

    @Override // com.oplus.systemui.aod.controller.BaseAodController
    public final void startShow(boolean z) {
        super.startShow(z);
        Handler displayStateChangeHandler = getDisplayStateChangeHandler();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(0);
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        displayStateChangeHandler.post(anonymousClass1);
        DreamHelper.getInstance().mDreamPolicy = this;
        BaseAodController.AodControllerUpdateReceiver updateReceiver = getUpdateReceiver();
        if (updateReceiver != null) {
            AodUpdateReceiver.getInstance().addListener(updateReceiver);
        }
        ZenAodLayout zenAodLayout = this.zenAodLayout;
        if (zenAodLayout != null) {
            zenAodLayout.startDelayShowZenAod();
        }
    }

    @Override // com.oplus.systemui.aod.controller.BaseAodController, com.oplus.systemui.aod.common.IDreamPolicy
    public final void updateNextPosition(int i) {
        getAodDisplayUtil().getClass();
        LogUtil.i$default(LogUtil.TAG_AOD, getTAG(), ListPopupWindow$$ExternalSyntheticOutline0.m(i, "updateNextPosition position:"), null, 8);
        ZenAodLayout zenAodLayout = this.zenAodLayout;
        if (zenAodLayout != null) {
            zenAodLayout.setTranslationY(i);
        }
        AODDisplayUtil aodDisplayUtil = getAodDisplayUtil();
        if (aodDisplayUtil.mIsRamlessAOD) {
            aodDisplayUtil.updateViewLocation();
        }
    }

    @Override // com.oplus.systemui.aod.controller.BaseAodController, com.oplus.systemui.aod.common.IDreamPolicy
    public final void updateRootBgColor() {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(1);
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        if (Intrinsics.areEqual(Looper.myLooper(), Looper.getMainLooper())) {
            anonymousClass1.run();
        } else {
            getDisplayStateChangeHandler().post(anonymousClass1);
        }
    }
}
