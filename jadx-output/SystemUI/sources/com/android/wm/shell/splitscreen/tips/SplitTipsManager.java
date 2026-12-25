package com.android.wm.shell.splitscreen.tips;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Rect;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import android.widget.PopupWindow;
import androidx.preference.PreferenceManager;
import com.android.wm.shell.R;
import com.coui.appcompat.tooltips.COUIToolTips;
import com.oplus.splitscreen.ReflectionHelper;
import com.oplus.splitscreen.observer.DisplayFoldObserver;
import com.oplus.splitscreen.util.LogUtil;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class SplitTipsManager {
    public static final String AUTO_SHOW_SPLIT_TIP = "split_tip";
    private static final int MSG_HIDE_SPLIT_TIPS = 2;
    private static final int MSG_SHOW_SPLIT_TIPS = 1;
    private static final String TAG = "TipsManager";
    private static SplitTipsManager sDefaultTipsManager;
    private int mBarHeight;
    private Rect mBounds;
    private Context mContext;
    private PopupWindow.OnDismissListener mDismissListener;
    private ViewTreeObserver.OnGlobalLayoutListener mGlobalLayoutListener;
    private Handler mHandler;
    private float mPositionX;
    private float mPositionY;
    private String mText;
    private COUIToolTips mTips;
    private SplitTipsContainerView mTipsContainerView;
    private int mTipsDerection;
    private WindowManager mWM;
    private int mTaskId = -1;
    private boolean mShouldRecord = false;

    private SplitTipsManager(Context context) {
        SplitTipsManager$$ExternalSyntheticLambda0 splitTipsManager$$ExternalSyntheticLambda0 = new SplitTipsManager$$ExternalSyntheticLambda0();
        splitTipsManager$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.mDismissListener = splitTipsManager$$ExternalSyntheticLambda0;
        this.mHandler = new Handler() { // from class: com.android.wm.shell.splitscreen.tips.SplitTipsManager.1
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                super.handleMessage(message);
                int i = message.what;
                if (i == 1) {
                    SplitTipsManager.this.showTips();
                } else {
                    if (i != 2) {
                        return;
                    }
                    SplitTipsManager.this.hideTips();
                }
            }
        };
        this.mGlobalLayoutListener = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.android.wm.shell.splitscreen.tips.SplitTipsManager.2
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                LogUtil.debugD(SplitTipsManager.TAG, "TipsManager: onGlobalLayout");
                SplitTipsManager.this.showTipsImpl();
            }
        };
        this.mContext = context;
        this.mWM = (WindowManager) context.getSystemService("window");
    }

    private void addTipsContainerView() {
        createView();
        LogUtil.debugD(TAG, "TipsContainerView addView");
        SplitTipsContainerView splitTipsContainerView = this.mTipsContainerView;
        if (splitTipsContainerView != null) {
            this.mWM.addView(splitTipsContainerView.getView(), this.mTipsContainerView.getWindowParams());
        }
    }

    private void computePosition(Rect rect) {
        if (this.mTipsContainerView == null) {
            LogUtil.debugD(TAG, "mTipsContainerView null, computePosition error");
        }
        this.mText = this.mContext.getString(R.string.oplus_split_control_bar_hint);
        setPosition((rect.width() / 2) + rect.left, (this.mBarHeight * 0.8f) + rect.top);
        this.mTipsDerection = 128;
    }

    private SplitTipsContainerView createView() {
        COUIToolTips cOUIToolTips = new COUIToolTips(this.mContext);
        this.mTips = cOUIToolTips;
        cOUIToolTips.setOnDismissListener(this.mDismissListener);
        SplitTipsContainerView splitTipsContainerView = new SplitTipsContainerView(this.mContext);
        this.mTipsContainerView = splitTipsContainerView;
        splitTipsContainerView.setTipsManager(this);
        LogUtil.debugD(TAG, "TipsContainerView createView start" + this.mTipsContainerView);
        return this.mTipsContainerView;
    }

    private void deleteTipsContainerView() {
        LogUtil.debugD(TAG, "TipsContainerView removeView");
        SplitTipsContainerView splitTipsContainerView = this.mTipsContainerView;
        if (splitTipsContainerView != null && splitTipsContainerView.getTipsView() != null && this.mTipsContainerView.getTipsView().isAttachedToWindow()) {
            this.mTipsContainerView.getTipsView().removeAllViews();
        }
        removeView();
    }

    public static SplitTipsManager getInstance(Context context) {
        SplitTipsManager splitTipsManager;
        synchronized (SplitTipsManager.class) {
            try {
                if (sDefaultTipsManager == null) {
                    sDefaultTipsManager = new SplitTipsManager(context);
                }
                splitTipsManager = sDefaultTipsManager;
            } catch (Throwable th) {
                throw th;
            }
        }
        return splitTipsManager;
    }

    private boolean isFirstShow() {
        return PreferenceManager.getDefaultSharedPreferences(this.mContext).getInt(AUTO_SHOW_SPLIT_TIP, 0) == 0;
    }

    private boolean isLeftOrTopBounds(Rect rect) {
        return rect.left == 0 && rect.top == 0;
    }

    private void removeView() {
        if (this.mTipsContainerView == null) {
            return;
        }
        LogUtil.debugD(TAG, "removeView() WM removes view : " + this.mTipsContainerView.getView());
        this.mWM.removeView(this.mTipsContainerView.getView());
        this.mTipsContainerView.getTipsView().getViewTreeObserver().removeOnGlobalLayoutListener(this.mGlobalLayoutListener);
        this.mTipsContainerView = null;
    }

    private void setPosition(float f, float f2) {
        this.mPositionX = f;
        this.mPositionY = f2;
        SplitTipsContainerView splitTipsContainerView = this.mTipsContainerView;
        if (splitTipsContainerView != null) {
            splitTipsContainerView.getTipsView().setX(this.mPositionX);
            this.mTipsContainerView.getTipsView().setY(this.mPositionY);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: tipsDismiss, reason: merged with bridge method [inline-methods] */
    public void lambda$new$0() {
        this.mShouldRecord = true;
        recordSharedPrefenceData(AUTO_SHOW_SPLIT_TIP, 1);
        hideTips();
    }

    public void hideTips() {
        try {
            if (this.mTipsContainerView != null) {
                LogUtil.debugD(TAG, "hideTips final dismiss caller" + Log.getStackTraceString(new Throwable()));
                if (!this.mShouldRecord) {
                    this.mTips.setOnDismissListener(null);
                }
                this.mTips.dismiss();
                deleteTipsContainerView();
            }
        } catch (Exception e) {
            LogUtil.debugE(TAG, "hideTips error, e = " + e);
            deleteTipsContainerView();
        }
    }

    public void hideTipsIfNeed(boolean z) {
        if (isFirstShow()) {
            this.mShouldRecord = z;
            if (z) {
                recordSharedPrefenceData(AUTO_SHOW_SPLIT_TIP, 1);
            }
            this.mHandler.sendEmptyMessage(2);
        }
    }

    public void onAttachedToWindow() {
        SplitTipsContainerView splitTipsContainerView = this.mTipsContainerView;
        if (splitTipsContainerView == null || splitTipsContainerView.getView() == null) {
            return;
        }
        this.mTipsContainerView.getView().getViewTreeObserver().addOnGlobalLayoutListener(this.mGlobalLayoutListener);
    }

    public void onDetachedFromWindow() {
        LogUtil.debugD(TAG, "onDetachedFromWindow");
    }

    public void recordSharedPrefenceData(String str, int i) {
        SharedPreferences.Editor editorEdit = PreferenceManager.getDefaultSharedPreferences(this.mContext).edit();
        editorEdit.putInt(str, i);
        editorEdit.commit();
    }

    public void setBarHeight(int i) {
        this.mBarHeight = i;
    }

    public void showTips() {
        if (this.mTipsContainerView == null) {
            LogUtil.debugD(TAG, "showTips, mTipsContainerView need create");
            addTipsContainerView();
            computePosition(this.mBounds);
        } else {
            LogUtil.debugD(TAG, "showTips, mTipsContainerView != null, removeView");
            if (this.mTips.isShowing()) {
                return;
            }
            removeView();
        }
    }

    public void showTipsIfNeed(Rect rect, Rect rect2, int i, int i2) {
        if (isFirstShow()) {
            if (isLeftOrTopBounds(rect)) {
                this.mBounds = rect;
                this.mTaskId = i;
            }
            if (isLeftOrTopBounds(rect2)) {
                this.mBounds = rect2;
                this.mTaskId = i2;
            }
            this.mHandler.sendEmptyMessage(1);
        }
    }

    public void showTipsImpl() {
        if (DisplayFoldObserver.getInstance().mDisplayFolded) {
            LogUtil.debugD(TAG, "showTipsImpl return if fold");
            return;
        }
        if (ReflectionHelper.FlexibleWindowManager_isInPocketStudio()) {
            LogUtil.debugD(TAG, "showTipsImpl return if in pocket studio");
            return;
        }
        if (this.mTipsContainerView == null) {
            return;
        }
        this.mTips.setContent(this.mText);
        if (this.mTipsContainerView.getTipsView() != null) {
            this.mTips.showWithDirection(this.mTipsContainerView.getTipsView(), this.mTipsDerection, true);
            LogUtil.debugD(TAG, "showTipsImpl");
        }
    }
}
