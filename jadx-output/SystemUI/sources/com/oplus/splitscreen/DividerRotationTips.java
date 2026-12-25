package com.oplus.splitscreen;

import android.content.Context;
import android.graphics.Rect;
import android.os.Handler;
import android.view.SurfaceControl;
import android.view.View;
import android.view.ViewRootImpl;
import com.android.wm.shell.splitscreen.tips.SplitTipsContainerView;
import com.coui.appcompat.tooltips.COUIToolTips;
import com.oplus.splitscreen.observer.CloseSystemDialogObserver;
import com.oplus.splitscreen.observer.DisplayConfigurationObserver;
import com.oplus.splitscreen.util.StackDividerSharedPreferenceHelper;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class DividerRotationTips implements CloseSystemDialogObserver.OnCloseSystemDialogListener, DisplayConfigurationObserver.OnDisplayConfigChangeListener {
    public final Context mContext;
    public boolean mIsShowing;
    public final Handler mMainHandler;
    public COUIToolTips mTips;
    public SplitTipsContainerView mTipsAnchorView;
    public SurfaceControl mTipsWindowContainerLayer;

    /* renamed from: $r8$lambda$Vd9Z-pAMz_f5uJUG_Cn_caoDuhk, reason: not valid java name */
    public static /* synthetic */ void m10127$r8$lambda$Vd9ZpAMz_f5uJUG_Cn_caoDuhk(DividerRotationTips dividerRotationTips, SurfaceControl surfaceControl, View view, int i, Rect rect, int i2) {
        SurfaceControl tipsWindowSurfaceControl;
        View rootView;
        dividerRotationTips.getClass();
        if (surfaceControl == null || !surfaceControl.isValid() || (tipsWindowSurfaceControl = dividerRotationTips.getTipsWindowSurfaceControl()) == null || (rootView = view.getRootView()) == null) {
            return;
        }
        SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
        transaction.reparent(dividerRotationTips.mTipsWindowContainerLayer, surfaceControl);
        transaction.setPosition(dividerRotationTips.mTipsWindowContainerLayer, (i - (rootView.getWidth() / 2)) - rect.left, i2 - rootView.getHeight());
        transaction.show(dividerRotationTips.mTipsWindowContainerLayer);
        transaction.reparent(tipsWindowSurfaceControl, dividerRotationTips.mTipsWindowContainerLayer);
        transaction.apply();
    }

    public DividerRotationTips(Context context) {
        this.mContext = context;
        this.mMainHandler = new Handler(context.getMainLooper());
    }

    private SurfaceControl getTipsWindowSurfaceControl() {
        ViewRootImpl viewRootImpl;
        SurfaceControl surfaceControl;
        COUIToolTips cOUIToolTips = this.mTips;
        if (cOUIToolTips == null || cOUIToolTips.getContentView() == null || (viewRootImpl = this.mTips.getContentView().getViewRootImpl()) == null || (surfaceControl = viewRootImpl.getSurfaceControl()) == null || !surfaceControl.isValid()) {
            return null;
        }
        return surfaceControl;
    }

    public final void hide() {
        if (this.mTips == null) {
            return;
        }
        DividerRotationTips$$ExternalSyntheticLambda1 dividerRotationTips$$ExternalSyntheticLambda1 = new DividerRotationTips$$ExternalSyntheticLambda1();
        dividerRotationTips$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        this.mMainHandler.post(dividerRotationTips$$ExternalSyntheticLambda1);
    }

    public final boolean hideInner() {
        if (!this.mIsShowing) {
            return false;
        }
        if (this.mTipsWindowContainerLayer != null) {
            SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
            transaction.remove(this.mTipsWindowContainerLayer);
            transaction.apply();
            this.mTipsWindowContainerLayer = null;
        }
        CloseSystemDialogObserver.getInstance().removeListener(this);
        DisplayConfigurationObserver.getInstance().removeListener(this);
        COUIToolTips cOUIToolTips = this.mTips;
        if (cOUIToolTips != null && cOUIToolTips.isShowing()) {
            this.mTips.dismiss();
        }
        this.mTips = null;
        this.mIsShowing = false;
        return true;
    }

    @Override // com.oplus.splitscreen.observer.CloseSystemDialogObserver.OnCloseSystemDialogListener
    public final void onCloseSystemDialog() {
        hide();
    }

    @Override // com.oplus.splitscreen.observer.DisplayConfigurationObserver.OnDisplayConfigChangeListener
    public final void onDisplayRotationChange(int i, int i2) {
        if (Math.abs(i - i2) != 2) {
            hide();
        }
    }

    public final void setHasSeenTipsIfNeed() {
        if (this.mTips == null) {
            return;
        }
        StackDividerSharedPreferenceHelper.getInstance(this.mContext).mSharedPreference.edit().putInt("has_seen_split_screen_rotate_tips_count", StackDividerSharedPreferenceHelper.getInstance(this.mContext).mSharedPreference.getInt("has_seen_split_screen_rotate_tips_count", 0) + 1).apply();
    }
}
