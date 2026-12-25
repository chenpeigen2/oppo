package com.android.wm.shell.splitscreen.tv;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.WindowManager;
import com.android.internal.protolog.ProtoLogImpl_938057023;
import com.android.wm.shell.R;
import com.android.wm.shell.common.SystemWindows;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.shared.split.SplitScreenConstants;
import com.android.wm.shell.splitscreen.tv.TvSplitMenuView;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class TvSplitMenuController implements TvSplitMenuView.Listener {
    private static final String ACTION_SHOW_MENU = "com.android.wm.shell.splitscreen.SHOW_MENU";
    private static final String SYSTEMUI_PERMISSION = "com.android.systemui.permission.SELF";
    private static final String TAG = "TvSplitMenuController";
    private final ActionBroadcastReceiver mActionBroadcastReceiver;
    private final Context mContext;
    private final Handler mMainHandler;
    private final TvSplitMenuView mSplitMenuView;
    private final StageController mStageController;
    private final SystemWindows mSystemWindows;
    private final int mTvButtonFadeAnimationDuration;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    interface StageController {
        void exitStage(@SplitScreenConstants.SplitPosition int i);

        void grantFocusToStage(@SplitScreenConstants.SplitPosition int i);

        void swapStages();
    }

    public TvSplitMenuController(Context context, StageController stageController, SystemWindows systemWindows, Handler handler) {
        this.mContext = context;
        this.mMainHandler = handler;
        this.mStageController = stageController;
        this.mSystemWindows = systemWindows;
        this.mTvButtonFadeAnimationDuration = context.getResources().getInteger(R.integer.tv_window_menu_fade_animation_duration);
        TvSplitMenuView tvSplitMenuView = (TvSplitMenuView) LayoutInflater.from(context).inflate(R.layout.tv_split_menu_view, (ViewGroup) null);
        this.mSplitMenuView = tvSplitMenuView;
        tvSplitMenuView.setListener(this);
        this.mActionBroadcastReceiver = new ActionBroadcastReceiver(this, 0);
    }

    private void applyMenuVisibility(boolean z) {
        float f = z ? 1.0f : 0.0f;
        if (this.mSplitMenuView.getAlpha() == f) {
            return;
        }
        ViewPropertyAnimator duration = this.mSplitMenuView.animate().alpha(f).setDuration(this.mTvButtonFadeAnimationDuration);
        TvSplitMenuController$$ExternalSyntheticLambda0 tvSplitMenuController$$ExternalSyntheticLambda0 = new TvSplitMenuController$$ExternalSyntheticLambda0(0);
        tvSplitMenuController$$ExternalSyntheticLambda0.f$0 = this;
        tvSplitMenuController$$ExternalSyntheticLambda0.f$1 = f;
        VarHandle.storeStoreFence();
        ViewPropertyAnimator viewPropertyAnimatorWithStartAction = duration.withStartAction(tvSplitMenuController$$ExternalSyntheticLambda0);
        TvSplitMenuController$$ExternalSyntheticLambda0 tvSplitMenuController$$ExternalSyntheticLambda02 = new TvSplitMenuController$$ExternalSyntheticLambda0(1);
        tvSplitMenuController$$ExternalSyntheticLambda02.f$0 = this;
        tvSplitMenuController$$ExternalSyntheticLambda02.f$1 = f;
        VarHandle.storeStoreFence();
        viewPropertyAnimatorWithStartAction.withEndAction(tvSplitMenuController$$ExternalSyntheticLambda02);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$applyMenuVisibility$0(float f) {
        if (f != 0.0f) {
            this.mSplitMenuView.setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$applyMenuVisibility$1(float f) {
        if (f == 0.0f) {
            this.mSplitMenuView.setVisibility(4);
        }
    }

    private void setMenuFocus(boolean z) {
        if (this.mSystemWindows.requestInputFocus(this.mSplitMenuView, z) || !ProtoLogImpl_938057023.Cache.WM_SHELL_SPLIT_SCREEN_enabled[4]) {
            return;
        }
        ProtoLogImpl_938057023.e(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, 8535888358815906521L, 0L, String.valueOf(TAG));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setMenuVisibility(boolean z) {
        applyMenuVisibility(z);
        setMenuFocus(z);
    }

    public void addSplitMenuViewToSystemWindows() {
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(this.mContext.getResources().getDisplayMetrics().widthPixels, this.mContext.getResources().getDisplayMetrics().heightPixels, 2034, 16, -3);
        layoutParams.privateFlags |= 536870976;
        this.mSplitMenuView.setAlpha(0.0f);
        this.mSystemWindows.addView(this.mSplitMenuView, layoutParams, 0, 0);
    }

    @Override // com.android.wm.shell.splitscreen.tv.TvSplitMenuView.Listener
    public void onBackPress() {
        setMenuVisibility(false);
    }

    @Override // com.android.wm.shell.splitscreen.tv.TvSplitMenuView.Listener
    public void onCloseStage(@SplitScreenConstants.SplitPosition int i) {
        setMenuVisibility(false);
        this.mStageController.exitStage(i);
    }

    @Override // com.android.wm.shell.splitscreen.tv.TvSplitMenuView.Listener
    public void onFocusStage(@SplitScreenConstants.SplitPosition int i) {
        setMenuVisibility(false);
        this.mStageController.grantFocusToStage(i);
    }

    @Override // com.android.wm.shell.splitscreen.tv.TvSplitMenuView.Listener
    public void onSwapPress() {
        this.mStageController.swapStages();
    }

    public void registerBroadcastReceiver() {
        this.mActionBroadcastReceiver.register();
    }

    public void removeSplitMenuViewFromSystemWindows() {
        this.mSystemWindows.removeView(this.mSplitMenuView);
    }

    public void unregisterBroadcastReceiver() {
        this.mActionBroadcastReceiver.unregister();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    class ActionBroadcastReceiver extends BroadcastReceiver {
        final IntentFilter mIntentFilter;
        boolean mRegistered;

        private ActionBroadcastReceiver() {
            IntentFilter intentFilter = new IntentFilter();
            this.mIntentFilter = intentFilter;
            intentFilter.addAction(TvSplitMenuController.ACTION_SHOW_MENU);
            this.mRegistered = false;
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (TvSplitMenuController.ACTION_SHOW_MENU.equals(intent.getAction())) {
                TvSplitMenuController.this.setMenuVisibility(true);
            }
        }

        public void register() {
            if (this.mRegistered) {
                return;
            }
            TvSplitMenuController.this.mContext.registerReceiverForAllUsers(this, this.mIntentFilter, "com.android.systemui.permission.SELF", TvSplitMenuController.this.mMainHandler);
            this.mRegistered = true;
        }

        public void unregister() {
            if (this.mRegistered) {
                TvSplitMenuController.this.mContext.unregisterReceiver(this);
                this.mRegistered = false;
            }
        }

        public /* synthetic */ ActionBroadcastReceiver(TvSplitMenuController tvSplitMenuController, int i) {
            this();
        }
    }
}
