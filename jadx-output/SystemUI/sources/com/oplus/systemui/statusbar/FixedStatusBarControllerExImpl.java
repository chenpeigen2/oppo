package com.oplus.systemui.statusbar;

import android.content.Context;
import android.util.Log;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.android.internal.policy.SystemBarUtils;
import com.android.systemui.application.impl.SystemUIApplicationImpl$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.phone.KeyguardStatusBarView;
import com.android.systemui.statusbar.phone.PhoneStatusBarView;
import com.oplus.systemui.keyguard.OplusKeyguardViewMediatorExImpl$$ExternalSyntheticOutline0;
import com.oplus.systemui.statusbar.phone.StatusBarPaddingProvider;
import com.oplus.systemui.statusbar.widget.FixedKeyguardStatusBarView;
import com.oplus.systemui.statusbar.widget.FixedStatusBarView;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.SystemUIThreadUtil;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class FixedStatusBarControllerExImpl implements FixedStatusBarControllerEx {
    public static final Companion Companion = new Companion();
    private static final String TAG = "FixedStatusBarController";
    private final Context context;
    public boolean fixedModeEnabled;
    private final ArrayList<FixedStatusBarView> fixedStatusBarViewList = new ArrayList<>();
    public boolean panelExpanded;
    private final StatusBarPaddingProvider statusBarPaddingProvider;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    public FixedStatusBarControllerExImpl(Context context, StatusBarPaddingProvider statusBarPaddingProvider) {
        this.context = context;
        this.statusBarPaddingProvider = statusBarPaddingProvider;
    }

    public final Context getContext() {
        return this.context;
    }

    public final void onPanelExpandedChanged(boolean z) {
        if (!this.fixedModeEnabled) {
            this.panelExpanded = z;
            return;
        }
        if (this.panelExpanded == z) {
            return;
        }
        this.panelExpanded = z;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_STATUSBAR)) {
            Log.d("SystemUi--Statusbar", SystemUIApplicationImpl$$ExternalSyntheticOutline0.m(" onPanelExpandedChanged: isExpanded=", ", fixedModeEnabled=", "FixedStatusBarController-->", z, this.fixedModeEnabled));
        }
        int i = (this.fixedModeEnabled && this.panelExpanded) ? 8 : 0;
        FixedStatusBarControllerExImpl$applyFixedStatusBarVisibility$1 fixedStatusBarControllerExImpl$applyFixedStatusBarVisibility$1 = new FixedStatusBarControllerExImpl$applyFixedStatusBarVisibility$1();
        fixedStatusBarControllerExImpl$applyFixedStatusBarVisibility$1.this$0 = this;
        fixedStatusBarControllerExImpl$applyFixedStatusBarVisibility$1.$visibility = i;
        VarHandle.storeStoreFence();
        SystemUIThreadUtil.runOnUiThread(fixedStatusBarControllerExImpl$applyFixedStatusBarVisibility$1);
    }

    public final void removeFixedStatusBar() {
        ArrayList<FixedStatusBarView> arrayList = this.fixedStatusBarViewList;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            FixedStatusBarView fixedStatusBarView = arrayList.get(i);
            i++;
            FixedStatusBarView fixedStatusBarView2 = fixedStatusBarView;
            ((ViewGroup) fixedStatusBarView2.getParent()).removeView(fixedStatusBarView2);
        }
        this.fixedStatusBarViewList.clear();
    }

    @Override // com.oplus.systemui.statusbar.FixedStatusBarControllerEx
    public void updateFixedKeyguardStatusBarView(boolean z, KeyguardStatusBarView keyguardStatusBarView, String str) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_STATUSBAR)) {
            Log.d("SystemUi--Statusbar", OplusKeyguardViewMediatorExImpl$$ExternalSyntheticOutline0.m(" updateFixedKeyguardStatusBarView:", ", fixedTime:", str, z, "FixedStatusBarController-->"));
        }
        int i = 0;
        if (!z) {
            this.fixedModeEnabled = false;
            removeFixedStatusBar();
            return;
        }
        removeFixedStatusBar();
        this.fixedModeEnabled = true;
        Context context = keyguardStatusBarView.getContext();
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, context.getResources().getDimensionPixelSize(17105798));
        FixedKeyguardStatusBarView fixedKeyguardStatusBarView = new FixedKeyguardStatusBarView(context, this.statusBarPaddingProvider, null, 0, str, 12);
        if (this.fixedModeEnabled && this.panelExpanded) {
            i = 8;
        }
        fixedKeyguardStatusBarView.setVisibility(i);
        if (keyguardStatusBarView.getParent() != null) {
            ((ViewGroup) keyguardStatusBarView.getParent()).addView(fixedKeyguardStatusBarView, layoutParams);
        }
        this.fixedStatusBarViewList.add(fixedKeyguardStatusBarView);
    }

    @Override // com.oplus.systemui.statusbar.FixedStatusBarControllerEx
    public void updateFixedStatusBarView(boolean z, PhoneStatusBarView phoneStatusBarView, String str) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_STATUSBAR)) {
            Log.d("SystemUi--Statusbar", OplusKeyguardViewMediatorExImpl$$ExternalSyntheticOutline0.m(" updateFixedStatusBarView:", ", fixedTime:", str, z, "FixedStatusBarController-->"));
        }
        int i = 0;
        if (!z) {
            this.fixedModeEnabled = false;
            removeFixedStatusBar();
            return;
        }
        removeFixedStatusBar();
        this.fixedModeEnabled = true;
        Context context = phoneStatusBarView.getContext();
        ViewGroup.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, SystemBarUtils.getStatusBarHeight(context));
        FixedStatusBarView fixedStatusBarView = new FixedStatusBarView(context, this.statusBarPaddingProvider, null, 0, str, 12);
        if (this.fixedModeEnabled && this.panelExpanded) {
            i = 8;
        }
        fixedStatusBarView.setVisibility(i);
        phoneStatusBarView.addView(fixedStatusBarView, layoutParams);
        this.fixedStatusBarViewList.add(fixedStatusBarView);
    }
}
