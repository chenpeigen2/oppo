package com.android.wm.shell.windowdecor;

import android.app.ActivityManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.database.ContentObserver;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.UserHandle;
import android.provider.Settings;
import android.util.Slog;
import android.view.SurfaceControl;
import android.view.View;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0;
import androidx.preference.PreferenceManager;
import androidx.slice.widget.RowView$$ExternalSyntheticOutline0;
import com.android.compose.nestedscroll.PriorityNestedScrollConnection$$ExternalSyntheticOutline0;
import com.android.internal.view.OneShotPreDrawListener;
import com.android.systemui.inputmethod.ui.viewmodel.ImeSwitcherMenuViewModel$MenuItem$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.notification.row.RowInflaterTask$$ExternalSyntheticOutline0;
import com.android.wm.shell.R;
import com.android.wm.shell.splitscreen.tips.SplitTipsContainerView;
import com.coui.appcompat.tooltips.COUIImageBubbleStyleImpl;
import com.coui.appcompat.tooltips.COUIToolTips;
import com.oplus.flexibletask.utils.FlexibleUtils;
import com.oplus.foldswitch.ReflectionHelper;
import com.oplus.splitscreen.DividerUtils;
import com.oplus.splitscreen.SplitToggleHelper;
import com.oplus.systemui.notification.mcs.OplusNotificationCommercializeControl;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class FullScreenCornerGuideTipManager {
    private static final String CORNER_TIPS_TITLE = "FullScreenCornerTips";
    private static final String DARK_MODE = "dark_mode_state";
    private static final Uri DARK_MODE_ENABLED_URI = Settings.Global.getUriFor(DARK_MODE);
    private static final int KEY_SET_EXCLUDING_LAYER_FOR_SF = 110;
    private static final int MSG_HIDE_TIPS = 2;
    private static final int MSG_SHOW_TIPS = 1;
    private static final String PREFERENCE_WINDOW_CORNER_DISABLED = "fullscreen_window_corner_guide_disabled";
    private static final int RESULT_FAILED_BY_BOUNDS_ERROR = -1;
    private static final int RESULT_FAILED_BY_EXCEPTION = -5;
    private static final int RESULT_FAILED_BY_NO_TIP_SURFACE = -3;
    private static final int RESULT_FAILED_BY_NO_TIP_TOKEN = -2;
    private static final int RESULT_FAILED_BY_REPARENT_FAILED = -4;
    private static final int RESULT_SUCCESS = 0;
    private static final String TAG = "FullScreenCornerGuideTipManager";
    private static final int WINDOWING_MODE_COMPACTWINDOW = 120;
    private static FullScreenCornerGuideTipManager sInstance;
    private Context mContext;
    private OneShotPreDrawListener mOneShotPreDrawListener;
    private COUIToolTips mTips;
    private SplitTipsContainerView mTipsContainerView;
    private TipsHandler mTipsHandler;
    private WindowManager mWM;
    private boolean sCornerGuideDisabled = false;
    private boolean mIsInit = false;
    private boolean mIsMiniSplit = false;
    private boolean mIsSplitScreenMode = false;
    private int mTaskId = -1;
    private boolean mIsShowing = false;
    private CornerTaskInfo mCornerTaskInfo = null;
    private final Object mCornerTaskInfoLock = new Object();
    private SurfaceControl mTipSurfaceControl = null;
    private SurfaceControl mTaskSurfaceControl = null;
    private TipObserver mTipObserver = null;
    private FullscreenTaskImageView mImageView = null;
    private final PopupWindow.OnDismissListener mDismissListener = new PopupWindow.OnDismissListener() { // from class: com.android.wm.shell.windowdecor.FullScreenCornerGuideTipManager.1
        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            FullScreenCornerGuideTipManager.this.logD("onDismiss ");
            FullScreenCornerGuideTipManager.this.hideTipsInner(0);
        }
    };
    private final Runnable mBindSurfaceToTaskRunnable = new Runnable() { // from class: com.android.wm.shell.windowdecor.FullScreenCornerGuideTipManager.2
        @Override // java.lang.Runnable
        public void run() {
            try {
                if (FullScreenCornerGuideTipManager.this.mTipsContainerView != null && FullScreenCornerGuideTipManager.this.mTaskSurfaceControl != null) {
                    IBinder windowToken = FullScreenCornerGuideTipManager.this.mTipsContainerView.getWindowToken();
                    FullScreenCornerGuideTipManager fullScreenCornerGuideTipManager = FullScreenCornerGuideTipManager.this;
                    if (windowToken == null) {
                        fullScreenCornerGuideTipManager.logD("mBindSurfaceToTaskRunnable:run no token");
                        FullScreenCornerGuideTipManager.this.hideTipsInner(-2);
                        return;
                    }
                    fullScreenCornerGuideTipManager.mTipSurfaceControl = new SurfaceControl();
                    FullScreenCornerGuideTipManager fullScreenCornerGuideTipManager2 = FullScreenCornerGuideTipManager.this;
                    fullScreenCornerGuideTipManager2.mTipSurfaceControl = ReflectionHelper.OplusWindowManager_getSurfaceControlByToken(windowToken, fullScreenCornerGuideTipManager2.mTipSurfaceControl);
                    if (FullScreenCornerGuideTipManager.this.mTipSurfaceControl != null && FullScreenCornerGuideTipManager.this.mTipSurfaceControl.isValid()) {
                        FullScreenCornerGuideTipManager fullScreenCornerGuideTipManager3 = FullScreenCornerGuideTipManager.this;
                        if (fullScreenCornerGuideTipManager3.reparentSurfaceToTask(fullScreenCornerGuideTipManager3.mTipSurfaceControl, FullScreenCornerGuideTipManager.this.mTaskSurfaceControl)) {
                            return;
                        }
                        FullScreenCornerGuideTipManager.this.logD("mBindSurfaceToTaskRunnable:run  reparent failed.");
                        FullScreenCornerGuideTipManager.this.hideTipsInner(-4);
                        return;
                    }
                    FullScreenCornerGuideTipManager.this.logD("mBindSurfaceToTaskRunnable:run no mTipSurfaceControl");
                    FullScreenCornerGuideTipManager.this.hideTipsInner(-3);
                    return;
                }
                FullScreenCornerGuideTipManager.this.logD("mBindSurfaceToTaskRunnable:run no View or Surface:" + FullScreenCornerGuideTipManager.this.mTaskSurfaceControl);
            } catch (Exception e) {
                FullScreenCornerGuideTipManager.this.logD("mBindSurfaceToTaskRunnable:run  exception:" + e);
            }
        }
    };

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public class CornerTaskInfo {
        private FullScreenCornerCoeAnimator mAnimator;
        private FullscreenTaskWindowDecoration mDecoration;
        private ActivityManager.RunningTaskInfo mTaskInfo;

        public CornerTaskInfo(ActivityManager.RunningTaskInfo runningTaskInfo, FullscreenTaskWindowDecoration fullscreenTaskWindowDecoration, FullScreenCornerCoeAnimator fullScreenCornerCoeAnimator) {
            this.mTaskInfo = runningTaskInfo;
            this.mDecoration = fullscreenTaskWindowDecoration;
            this.mAnimator = fullScreenCornerCoeAnimator;
        }

        public boolean isCoePlaying() {
            FullScreenCornerCoeAnimator fullScreenCornerCoeAnimator = this.mAnimator;
            return fullScreenCornerCoeAnimator != null && fullScreenCornerCoeAnimator.isPlaying();
        }

        public void startAnimator() {
            FullScreenCornerCoeAnimator fullScreenCornerCoeAnimator = this.mAnimator;
            if (fullScreenCornerCoeAnimator != null) {
                fullScreenCornerCoeAnimator.postStart();
            }
        }

        public void stopAnimator() {
            FullScreenCornerCoeAnimator fullScreenCornerCoeAnimator = this.mAnimator;
            if (fullScreenCornerCoeAnimator != null) {
                fullScreenCornerCoeAnimator.postInterrupt("tipHide");
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    class TipObserver extends ContentObserver {
        public TipObserver(Handler handler) {
            super(handler);
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z, Uri uri) {
            if (FullScreenCornerGuideTipManager.DARK_MODE_ENABLED_URI.equals(uri)) {
                FullScreenCornerGuideTipManager.this.postHideTips("onDarkModeChanged");
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    class TipsHandler extends Handler {
        public TipsHandler(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i = message.what;
            if (i != 1) {
                if (i != 2) {
                    return;
                }
                FullScreenCornerGuideTipManager.this.hideTipsInner(message.arg1);
            } else {
                Object obj = message.obj;
                if (obj != null) {
                    FullScreenCornerGuideTipManager.this.showTipsInner((CornerTaskInfo) obj);
                }
            }
        }
    }

    private COUIImageBubbleStyleImpl getBubbleStyle(int i) throws Resources.NotFoundException {
        Resources resources = this.mContext.getResources();
        String string = resources.getString(R.string.gesture_corner_to_flexible_bubble_tips_title);
        String string2 = resources.getString(R.string.gesture_corner_to_flexible_bubble_tips_sub_title);
        String string3 = resources.getString(R.string.gesture_corner_to_flexible_bubble_tips_ok);
        COUIImageBubbleStyleImpl.Builder builder = new COUIImageBubbleStyleImpl.Builder();
        builder.mMediaResourceWithEdges = true;
        COUIImageBubbleStyleImpl.Builder mediaResourceWithEdges = builder.setMediaResourceWithEdges(true);
        mediaResourceWithEdges.mAnimResId = i;
        COUIImageBubbleStyleImpl.Builder dismissText = mediaResourceWithEdges.setTitle(string).setContentText(string2).setDismissText(string3);
        dismissText.getClass();
        COUIImageBubbleStyleImpl cOUIImageBubbleStyleImpl = new COUIImageBubbleStyleImpl();
        cOUIImageBubbleStyleImpl.mDefStyleParams = new int[2];
        cOUIImageBubbleStyleImpl.mMediaResourceWithEdges = dismissText.mMediaResourceWithEdges;
        cOUIImageBubbleStyleImpl.mAnimResId = dismissText.mAnimResId;
        cOUIImageBubbleStyleImpl.mTitle = dismissText.mTitle;
        cOUIImageBubbleStyleImpl.mContentText = dismissText.mContentText;
        cOUIImageBubbleStyleImpl.mDismissText = dismissText.mDismissText;
        cOUIImageBubbleStyleImpl.mTitleResId = dismissText.mTitleResId;
        cOUIImageBubbleStyleImpl.mContentTextResId = dismissText.mContentTextResId;
        cOUIImageBubbleStyleImpl.mDismissTextResId = dismissText.mDismissTextResId;
        return cOUIImageBubbleStyleImpl;
    }

    public static FullScreenCornerGuideTipManager getsInstance() {
        if (sInstance == null) {
            sInstance = new FullScreenCornerGuideTipManager();
        }
        return sInstance;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void hideTipsInner(int i) {
        StringBuilder sbM = ListPopupWindow$$ExternalSyntheticOutline0.m(i, "hideTipsInner reason:", ",mIsShowing:");
        sbM.append(this.mIsShowing);
        logD(sbM.toString());
        if (this.mIsShowing) {
            try {
                synchronized (this.mCornerTaskInfoLock) {
                    try {
                        CornerTaskInfo cornerTaskInfo = this.mCornerTaskInfo;
                        if (cornerTaskInfo != null) {
                            cornerTaskInfo.stopAnimator();
                            this.mCornerTaskInfo = null;
                        }
                    } finally {
                    }
                }
                if (i == 0) {
                    this.sCornerGuideDisabled = true;
                    SharedPreferences.Editor editorEdit = PreferenceManager.getDefaultSharedPreferences(this.mContext).edit();
                    editorEdit.putBoolean(PREFERENCE_WINDOW_CORNER_DISABLED, true);
                    editorEdit.apply();
                }
                SurfaceControl surfaceControl = this.mTipSurfaceControl;
                if (surfaceControl != null) {
                    reparentSurfaceToTask(surfaceControl, null);
                    this.mTipSurfaceControl.release();
                }
                OneShotPreDrawListener oneShotPreDrawListener = this.mOneShotPreDrawListener;
                if (oneShotPreDrawListener != null) {
                    oneShotPreDrawListener.removeListener();
                }
                COUIToolTips cOUIToolTips = this.mTips;
                if (cOUIToolTips != null) {
                    cOUIToolTips.dismiss();
                }
                SplitTipsContainerView splitTipsContainerView = this.mTipsContainerView;
                if (splitTipsContainerView != null) {
                    splitTipsContainerView.removeCallbacks(this.mBindSurfaceToTaskRunnable);
                    this.mWM.removeView(this.mTipsContainerView);
                }
                if (this.mTipObserver != null) {
                    this.mContext.getContentResolver().unregisterContentObserver(this.mTipObserver);
                }
                logD("hideTipsInner  removeView");
            } catch (Exception e) {
                logD(RowInflaterTask$$ExternalSyntheticOutline0.m("hideTipsInner exception ", e));
            }
            this.mTips = null;
            this.mOneShotPreDrawListener = null;
            this.mTaskSurfaceControl = null;
            this.mTipsContainerView = null;
            this.mTipSurfaceControl = null;
            this.mIsShowing = false;
            FullscreenTaskImageView fullscreenTaskImageView = this.mImageView;
            if (fullscreenTaskImageView != null) {
                fullscreenTaskImageView.postSetAlphaByAnimation();
            }
            this.mTaskId = -1;
            this.mImageView = null;
        }
    }

    private boolean isEnable() {
        return this.mIsInit;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$showTipsInner$0(View view) {
        COUIToolTips cOUIToolTips = this.mTips;
        if (cOUIToolTips != null) {
            cOUIToolTips.showWithDirection(view, 256, true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void logD(String str) {
        Slog.d(TAG, str);
    }

    private synchronized void postShowTips(CornerTaskInfo cornerTaskInfo) {
        if (this.mIsShowing) {
            return;
        }
        logD("postShowTips  info:" + cornerTaskInfo);
        this.mTipsHandler.removeMessages(1);
        this.mTipsHandler.sendMessage(this.mTipsHandler.obtainMessage(1, cornerTaskInfo));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean reparentSurfaceToTask(SurfaceControl surfaceControl, SurfaceControl surfaceControl2) {
        boolean z;
        if (surfaceControl == null || !surfaceControl.isValid()) {
            z = false;
        } else {
            try {
                SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
                transaction.reparent(surfaceControl, surfaceControl2);
                z = true;
                if (surfaceControl2 != null) {
                    transaction.setLayer(surfaceControl, Integer.MAX_VALUE);
                    transaction.setMetadata(surfaceControl, 110, 1);
                }
                transaction.apply();
            } catch (Exception e) {
                logD(RowInflaterTask$$ExternalSyntheticOutline0.m("reparentSurfaceToTask exception:", e));
            }
        }
        logD("reparentSurfaceToTask res:" + z + " reparent " + surfaceControl + " to " + surfaceControl2);
        return z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showTipsInner(CornerTaskInfo cornerTaskInfo) {
        this.mIsShowing = true;
        try {
            synchronized (this.mCornerTaskInfoLock) {
                if (cornerTaskInfo != null) {
                    try {
                        if (cornerTaskInfo.mTaskInfo != null && cornerTaskInfo.mDecoration != null) {
                            this.mCornerTaskInfo = cornerTaskInfo;
                            this.mTaskId = cornerTaskInfo.mTaskInfo.taskId;
                            Rect bounds = this.mCornerTaskInfo.mTaskInfo.getConfiguration().windowConfiguration.getBounds();
                            this.mTaskSurfaceControl = this.mCornerTaskInfo.mDecoration != null ? this.mCornerTaskInfo.mDecoration.getLeash() : null;
                            this.mCornerTaskInfo.startAnimator();
                            int i = R.raw.gesture_corner_to_flexible_bubble_animal_for_fold;
                            if (SplitToggleHelper.getInstance().mIsTabletDevice) {
                                i = R.raw.gesture_corner_to_flexible_bubble_animal_for_pad;
                            }
                            COUIToolTips cOUIToolTips = new COUIToolTips(this.mContext, 0, getBubbleStyle(i));
                            this.mTips = cOUIToolTips;
                            cOUIToolTips.setOnDismissListener(this.mDismissListener);
                            SplitTipsContainerView splitTipsContainerView = new SplitTipsContainerView(this.mContext);
                            this.mTipsContainerView = splitTipsContainerView;
                            WindowManager.LayoutParams windowParams = splitTipsContainerView.getWindowParams();
                            windowParams.setTitle(CORNER_TIPS_TITLE);
                            if (bounds == null) {
                                logD("showTipsInner  taskBounds is null." + bounds);
                                hideTipsInner(-1);
                                return;
                            }
                            windowParams.width = (bounds.right - DividerUtils.dpToPx(50.0f, this.mContext.getResources())) - bounds.left;
                            FrameLayout tipsView = this.mTipsContainerView.getTipsView();
                            tipsView.setX(bounds.right);
                            tipsView.setY(bounds.bottom - DividerUtils.dpToPx(36.0f, this.mContext.getResources()));
                            FullScreenCornerGuideTipManager$$ExternalSyntheticLambda0 fullScreenCornerGuideTipManager$$ExternalSyntheticLambda0 = new FullScreenCornerGuideTipManager$$ExternalSyntheticLambda0();
                            fullScreenCornerGuideTipManager$$ExternalSyntheticLambda0.f$0 = this;
                            fullScreenCornerGuideTipManager$$ExternalSyntheticLambda0.f$1 = tipsView;
                            VarHandle.storeStoreFence();
                            this.mOneShotPreDrawListener = OneShotPreDrawListener.add(tipsView, fullScreenCornerGuideTipManager$$ExternalSyntheticLambda0);
                            this.mWM.addView(this.mTipsContainerView, windowParams);
                            this.mTipsContainerView.post(this.mBindSurfaceToTaskRunnable);
                            this.mTipObserver = new TipObserver(this.mTipsHandler);
                            this.mContext.getContentResolver().registerContentObserverAsUser(DARK_MODE_ENABLED_URI, true, this.mTipObserver, UserHandle.CURRENT);
                            logD("showTipsInner taskBounds:" + bounds + ",taskId:" + this.mTaskId + ",params.width:" + windowParams.width);
                            return;
                        }
                    } finally {
                    }
                }
                this.mIsShowing = false;
                logD("showTipsInner  info un valid:" + cornerTaskInfo);
            }
        } catch (Exception e) {
            logD(RowInflaterTask$$ExternalSyntheticOutline0.m("showTipsInner failed.", e));
            hideTipsInner(-5);
        }
    }

    public boolean getTipsShowingState() {
        return this.mIsShowing;
    }

    public void init(Context context) {
        this.mContext = context;
        this.mWM = (WindowManager) context.getSystemService("window");
        this.mTipsHandler = new TipsHandler(this.mContext.getMainLooper());
        this.mIsInit = true;
    }

    public boolean isCoePlaying() {
        if (!isEnable() || this.sCornerGuideDisabled) {
            return false;
        }
        if (this.mTipsHandler.hasMessages(1)) {
            logD("isCoePlaying  hasMessages:MSG_SHOW_TIPS");
            return true;
        }
        synchronized (this.mCornerTaskInfoLock) {
            try {
                if (this.mCornerTaskInfo == null) {
                    return false;
                }
                logD("isCoePlaying  isCoePlaying:" + this.mCornerTaskInfo.isCoePlaying());
                return this.mCornerTaskInfo.isCoePlaying();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void onKeyguardVisibilityChanged(boolean z, boolean z2) {
        if (isEnable()) {
            logD(PriorityNestedScrollConnection$$ExternalSyntheticOutline0.m("onKeyguardVisibilityChanged  lastShow:", ",keyguardShow:", z, z2));
            if (z2) {
                postHideTips(OplusNotificationCommercializeControl.KEY_KEYGUARD_SHOWING);
            }
        }
    }

    public void onSplitStateChanged(boolean z, boolean z2) {
        this.mIsMiniSplit = z;
        this.mIsSplitScreenMode = z2;
        logD(PriorityNestedScrollConnection$$ExternalSyntheticOutline0.m("onTaskInfoChanged  isMinimized:", ",isSplitScreenMode=", z, z2));
        if (this.mIsMiniSplit || this.mIsSplitScreenMode) {
            postHideTips("onSplitStateChanged");
        }
    }

    public void onTaskInfoChanged(ActivityManager.RunningTaskInfo runningTaskInfo) {
        if (isEnable() && runningTaskInfo != null && runningTaskInfo.taskId == this.mTaskId) {
            boolean zIsFlexibleTaskAndHasCaption = FlexibleUtils.isFlexibleTaskAndHasCaption(runningTaskInfo);
            boolean z = runningTaskInfo.isVisibleRequested;
            StringBuilder sbM = TextFieldImplKt$$ExternalSyntheticOutline0.m("onTaskInfoChanged  visible:", ",flex:", ",", z, zIsFlexibleTaskAndHasCaption);
            sbM.append(this.mTaskId);
            logD(sbM.toString());
            if (!z || zIsFlexibleTaskAndHasCaption) {
                postHideTips("onTaskInfoChanged");
            }
        }
    }

    public synchronized void postHideTips(String str) {
        if (isEnable()) {
            if (this.mIsShowing) {
                logD("postHideTips  reason:" + str);
                this.mTipsHandler.removeMessages(2);
                this.mTipsHandler.obtainMessage(2, 0, 0).sendToTarget();
            }
        }
    }

    public void showGuideIfNeeded(View view, FullscreenTaskWindowDecoration fullscreenTaskWindowDecoration, FullscreenTaskImageView fullscreenTaskImageView, ActivityManager.RunningTaskInfo runningTaskInfo, ActivityManager.RunningTaskInfo runningTaskInfo2, boolean z) {
        FullscreenTaskImageView fullscreenTaskImageView2;
        if (!isEnable() || runningTaskInfo2 == null || fullscreenTaskImageView == null || fullscreenTaskWindowDecoration == null) {
            return;
        }
        int i = runningTaskInfo2.displayId;
        if (i == 0 || !FlexibleUtils.isExternalDisplay(i, this.mContext)) {
            boolean z2 = false;
            if (!this.sCornerGuideDisabled) {
                this.sCornerGuideDisabled = PreferenceManager.getDefaultSharedPreferences(this.mContext).getBoolean(PREFERENCE_WINDOW_CORNER_DISABLED, false);
            }
            if (this.sCornerGuideDisabled) {
                return;
            }
            int taskId = runningTaskInfo != null ? runningTaskInfo.getTaskId() : -1;
            boolean z3 = runningTaskInfo != null && runningTaskInfo.isVisible;
            Rect bounds = runningTaskInfo != null ? runningTaskInfo.getConfiguration().windowConfiguration.getBounds() : null;
            int windowingMode = runningTaskInfo2.getConfiguration().windowConfiguration.getWindowingMode();
            int taskId2 = runningTaskInfo2.getTaskId();
            boolean z4 = runningTaskInfo2.isVisible;
            boolean z5 = view.getVisibility() == 0;
            Rect bounds2 = runningTaskInfo2.getConfiguration().windowConfiguration.getBounds();
            boolean zIsFlexibleTaskAndHasCaption = FlexibleUtils.isFlexibleTaskAndHasCaption(runningTaskInfo2);
            if (z4 && z5 && !zIsFlexibleTaskAndHasCaption && z && (windowingMode == 1 || windowingMode == 120)) {
                z2 = true;
            }
            StringBuilder sbM = RowView$$ExternalSyntheticOutline0.m("showGuideIfNeeded  needShow:", ",isShowing:", z2);
            sbM.append(this.mIsShowing);
            sbM.append(",mTaskId:");
            ImeSwitcherMenuViewModel$MenuItem$$ExternalSyntheticOutline0.m(this.mTaskId, ",rootVisible:", ",isFlexible:", sbM, z5);
            sbM.append(zIsFlexibleTaskAndHasCaption);
            sbM.append(",taskRect:");
            sbM.append(bounds);
            sbM.append("->");
            sbM.append(bounds2);
            sbM.append(",taskId:");
            sbM.append(taskId);
            sbM.append("->");
            ImeSwitcherMenuViewModel$MenuItem$$ExternalSyntheticOutline0.m(taskId2, ",visible:", "->", sbM, z3);
            sbM.append(z4);
            logD(sbM.toString());
            if (!this.mIsShowing) {
                if (z2) {
                    fullscreenTaskImageView2 = fullscreenTaskImageView;
                    postShowTips(new CornerTaskInfo(runningTaskInfo2, fullscreenTaskWindowDecoration, new FullScreenCornerCoeAnimator(view, this.mContext, fullscreenTaskImageView2, this, fullscreenTaskWindowDecoration)));
                }
                this.mImageView = fullscreenTaskImageView2;
            }
            if (this.mTaskId != taskId2 || !z2) {
                postHideTips("hide");
            }
            fullscreenTaskImageView2 = fullscreenTaskImageView;
            this.mImageView = fullscreenTaskImageView2;
        }
    }
}
