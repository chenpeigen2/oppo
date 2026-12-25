package com.oplus.splitscreen;

import android.content.Context;
import android.util.Log;
import android.view.View;
import android.view.WindowManager;
import com.oplus.splitscreen.observer.CloseSystemDialogObserver;
import com.oplus.splitscreen.observer.DisplayConfigurationObserver;
import com.oplus.splitscreen.util.LogUtil;
import com.oplus.splitscreen.util.StackDividerStatisticUtils;
import com.oplus.util.OplusTrackProxyUtil;
import java.lang.invoke.VarHandle;
import java.util.HashMap;
import java.util.function.Supplier;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class DividerMenu implements CloseSystemDialogObserver.OnCloseSystemDialogListener, DisplayConfigurationObserver.OnDisplayConfigChangeListener {
    public Context mContext;
    public View mDividerMenuAnchor;
    public DividerMenuPopupListWindow mDividerMenuPopup;
    public AnonymousClass1 mHandler;
    public SplitMenuHandler mMenuHandler;
    public SplitMenuPolicy mMenuPolicy;
    public Supplier mSplitLayoutSupplier;
    public WindowManager mWindowManager;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface SplitMenuHandler {
        void onSaveSplitPair();

        void onSwapDockedTask();

        void toggleDividerOrientation();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface SplitMenuPolicy {
        boolean canSaveSplitPair();

        boolean canToggleDividerOrientation();

        boolean supportToggleDividerOrientation();
    }

    public final void hideMenuIfNeed() {
        LogUtil.debugD("DividerMenu", "hideMenuIfNeed");
        AnonymousClass1 anonymousClass1 = this.mHandler;
        anonymousClass1.removeMessages(1);
        anonymousClass1.removeMessages(3);
        anonymousClass1.removeMessages(2);
        anonymousClass1.sendEmptyMessage(2);
        Context context = this.mContext;
        StackDividerStatisticUtils.SplitScreenMenuOperationInfo splitScreenMenuOperationInfo = StackDividerStatisticUtils.sSplitScreenMenuOperationInfo;
        int i = splitScreenMenuOperationInfo.mOpenSplitMenu;
        int i2 = splitScreenMenuOperationInfo.mSwitchSplitScreen;
        int i3 = splitScreenMenuOperationInfo.mDragSplitLine;
        int i4 = splitScreenMenuOperationInfo.mSaveSplitCombination;
        if (i == 0 && i2 == 0 && i3 == 0 && i4 == 0) {
            return;
        }
        HashMap map = new HashMap();
        map.put("open_split_menu", i + "");
        map.put("close_split_menu", "0");
        map.put("switch_split_screen", i2 + "");
        map.put("drag_split_line", i3 + "");
        if (i4 == 1) {
            map.put("save_split_combination", splitScreenMenuOperationInfo.mPrimaryPkg + "/" + splitScreenMenuOperationInfo.mSecondaryPkg);
        }
        LogUtil.debugD("SplitScreeenStaticsUtils", "onSplitScreenMenuOperation(), eventID:split_screen_menu_operation,logMap" + map);
        try {
            OplusTrackProxyUtil.onCommonSplitScreen(context, "split_screen_menu_operation", map);
        } catch (NoSuchMethodError unused) {
            Log.e("StackDividerStatisticUtils", "OplusTrack no method onCommon!!");
        }
        splitScreenMenuOperationInfo.mOpenSplitMenu = 0;
        splitScreenMenuOperationInfo.mSwitchSplitScreen = 0;
        splitScreenMenuOperationInfo.mDragSplitLine = 0;
        splitScreenMenuOperationInfo.mSaveSplitCombination = 0;
    }

    public final void initDividerMenuPopup() {
        DividerMenuPopupListWindow dividerMenuPopupListWindow = new DividerMenuPopupListWindow(this.mContext);
        this.mDividerMenuPopup = dividerMenuPopupListWindow;
        dividerMenuPopupListWindow.setDismissTouchOutside(true);
        DividerMenuPopupListWindow dividerMenuPopupListWindow2 = this.mDividerMenuPopup;
        DividerMenu$$ExternalSyntheticLambda0 dividerMenu$$ExternalSyntheticLambda0 = new DividerMenu$$ExternalSyntheticLambda0();
        dividerMenu$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        dividerMenuPopupListWindow2.setOnDismissListener(dividerMenu$$ExternalSyntheticLambda0);
        DividerMenuPopupListWindow dividerMenuPopupListWindow3 = this.mDividerMenuPopup;
        DividerMenu$$ExternalSyntheticLambda1 dividerMenu$$ExternalSyntheticLambda1 = new DividerMenu$$ExternalSyntheticLambda1();
        dividerMenu$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        dividerMenuPopupListWindow3.setOnItemClickListener(dividerMenu$$ExternalSyntheticLambda1);
    }

    @Override // com.oplus.splitscreen.observer.CloseSystemDialogObserver.OnCloseSystemDialogListener
    public final void onCloseSystemDialog() {
        hideMenuIfNeed();
    }

    @Override // com.oplus.splitscreen.observer.DisplayConfigurationObserver.OnDisplayConfigChangeListener
    public final void onDisplayRotationChange(int i, int i2) {
    }

    public final void reset$1() {
        try {
            CloseSystemDialogObserver.getInstance().removeListener(this);
            DisplayConfigurationObserver.getInstance().removeListener(this);
            View view = this.mDividerMenuAnchor;
            if (view != null) {
                this.mWindowManager.removeView(view);
                this.mDividerMenuAnchor = null;
            }
        } catch (Exception unused) {
        }
    }
}
