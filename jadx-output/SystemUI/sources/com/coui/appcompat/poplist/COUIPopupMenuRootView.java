package com.coui.appcompat.poplist;

import android.R;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.os.SystemClock;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ListView;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.anim.ability.COUIPopupTouchMotionAnimator;
import com.coui.appcompat.grid.COUIResponsiveUtils;
import com.coui.appcompat.log.COUILog;
import com.coui.appcompat.poplist.BasePopupMenuAnimationController;
import com.coui.appcompat.poplist.COUIPopupListWindow;
import com.coui.appcompat.spotlight.COUISpotLightEffectDrawable;
import com.coui.appcompat.state.COUIMaskEffectDrawable;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class COUIPopupMenuRootView extends FrameLayout {
    public static final boolean DEBUG_DRAW;
    public BasePopupMenuAnimationController mController;
    public Paint mDebugPaint;
    public DefaultScreenAnimationController mDefaultScreenController;
    public boolean mDelayedMainAreaDismissEnabled;
    public PopupMenuDomain mDomain;
    public Rect mDrawingRect;
    public boolean mHasSentDownToSubMenu;
    public long mMainAreaDismissDelayMs;
    public COUIPopupMenuRootView$$ExternalSyntheticLambda0 mMainAreaDismissRunnable;
    public boolean mMainAreaDismissRunnablePosted;
    public float mMainAreaDownX;
    public float mMainAreaDownY;
    public int mMainAreaSlideTouchSlop;
    public boolean mMainAreaSlideTracking;
    public int mMainMenuHeight;
    public RoundFrameLayout mMainMenuRootView;
    public int mMainMenuWidth;
    public OnMenuStateChangedListener mMenuStateChangedListener;
    public boolean mNeedReDispatchDownForNextEvent;
    public AnonymousClass1 mOnSubMenuStateChangedListener;
    public COUIPopupListWindow.WindowAnimationDismissRunnable mPendingDismissRunnable;
    public boolean mPendingMainMenuTouchEventRestore;
    public RegionBasedLongPressDetector mRegionBasedLongPressDetector;
    public Runnable mShowSubMenuAfterAnimationSkipped;
    public SmallScreenAnimationController mSmallScreenController;
    public boolean mSubMenuEntered;
    public View.OnClickListener mSubMenuHeaderClickListener;
    public int mSubMenuHeight;
    public RoundFrameLayout mSubMenuRootView;
    public float[] mSubMenuTransformCoords;
    public int mSubMenuWidth;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.coui.appcompat.poplist.COUIPopupMenuRootView$1, reason: invalid class name */
    public final class AnonymousClass1 implements BasePopupMenuAnimationController.OnMenuStateChangedListener {
        public COUIPopupMenuRootView$1$$ExternalSyntheticLambda0 mCancelSubMenuEnterAndStartExit;
        public COUIPopupMenuRootView$1$$ExternalSyntheticLambda0 mCancelSubMenuExitAndStartEnter;
        public /* synthetic */ COUIPopupMenuRootView this$0;

        public final void onMainMenuAnimationCanceled() {
            OnMenuStateChangedListener onMenuStateChangedListener = this.this$0.mMenuStateChangedListener;
            if (onMenuStateChangedListener != null) {
                COUIPopupListWindow cOUIPopupListWindow = ((COUIPopupListWindow.AnonymousClass6) onMenuStateChangedListener).this$0;
                cOUIPopupListWindow.mIsDismissing = false;
                cOUIPopupListWindow.mSubMenuAnchorView = null;
                cOUIPopupListWindow.mLocateHelper.getClass();
                try {
                    super/*android.widget.PopupWindow*/.dismiss();
                } catch (IllegalArgumentException e) {
                    COUILog.w("COUIPopupListWindow", "Failed to dismiss popup window, view may be detached: " + e.getMessage());
                }
            }
        }

        public final void onMainMenuEntered() {
            View childAt;
            COUITouchRecyclerView cOUITouchRecyclerView;
            View view;
            OnMenuStateChangedListener onMenuStateChangedListener = this.this$0.mMenuStateChangedListener;
            if (onMenuStateChangedListener != null) {
                COUIPopupListWindow cOUIPopupListWindow = ((COUIPopupListWindow.AnonymousClass6) onMenuStateChangedListener).this$0;
                if (!cOUIPopupListWindow.mUseRecyclerView || (cOUITouchRecyclerView = cOUIPopupListWindow.mMainRecyclerView) == null) {
                    ListView listView = cOUIPopupListWindow.mMainListView;
                    if (listView == null || (childAt = listView.getChildAt(0)) == null) {
                        return;
                    }
                    childAt.performAccessibilityAction(64, null);
                    return;
                }
                RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = cOUITouchRecyclerView.findViewHolderForAdapterPosition(0);
                if (viewHolderFindViewHolderForAdapterPosition == null || (view = viewHolderFindViewHolderForAdapterPosition.itemView) == null) {
                    return;
                }
                view.performAccessibilityAction(64, null);
            }
        }

        public final void onMainMenuExited() {
            OnMenuStateChangedListener onMenuStateChangedListener = this.this$0.mMenuStateChangedListener;
            if (onMenuStateChangedListener != null) {
                COUIPopupListWindow cOUIPopupListWindow = ((COUIPopupListWindow.AnonymousClass6) onMenuStateChangedListener).this$0;
                cOUIPopupListWindow.mIsDismissing = false;
                cOUIPopupListWindow.mSubMenuAnchorView = null;
                COUIPopupListWindow.setAnchorHoveredState(cOUIPopupListWindow.mAnchorView, false);
                cOUIPopupListWindow.mMainMenuWidth = 0;
                cOUIPopupListWindow.mMainMenuHeight = 0;
                cOUIPopupListWindow.mLocateHelper.getClass();
                try {
                    super/*android.widget.PopupWindow*/.dismiss();
                } catch (IllegalArgumentException e) {
                    COUILog.w("COUIPopupListWindow", "Failed to dismiss popup window, view may be detached: " + e.getMessage());
                }
            }
        }

        public final void onMainMenuStartToEnter() {
            boolean z;
            OnMenuStateChangedListener onMenuStateChangedListener = this.this$0.mMenuStateChangedListener;
            if (onMenuStateChangedListener != null) {
                COUIPopupListWindow cOUIPopupListWindow = ((COUIPopupListWindow.AnonymousClass6) onMenuStateChangedListener).this$0;
                cOUIPopupListWindow.mIsDismissing = false;
                boolean z2 = true;
                if (cOUIPopupListWindow.mIfNeedResetTouchableToTrue) {
                    cOUIPopupListWindow.setTouchable(true);
                    cOUIPopupListWindow.mIfNeedResetTouchableToTrue = false;
                    z = true;
                } else {
                    z = false;
                }
                if (cOUIPopupListWindow.mIfNeedResetFocusableToTrue) {
                    cOUIPopupListWindow.setFocusable(true);
                    cOUIPopupListWindow.mIfNeedResetTouchableToTrue = false;
                } else {
                    z2 = z;
                }
                if (z2) {
                    cOUIPopupListWindow.update();
                }
            }
        }

        public final void onSubMenuEntered() {
            View childAt;
            COUITouchRecyclerView cOUITouchRecyclerView;
            View view;
            COUIPopupMenuRootView cOUIPopupMenuRootView = this.this$0;
            cOUIPopupMenuRootView.mSubMenuEntered = true;
            RegionBasedLongPressDetector regionBasedLongPressDetector = cOUIPopupMenuRootView.mRegionBasedLongPressDetector;
            if (regionBasedLongPressDetector != null) {
                regionBasedLongPressDetector.setSubMenuJustEntered(true);
            }
            OnMenuStateChangedListener onMenuStateChangedListener = cOUIPopupMenuRootView.mMenuStateChangedListener;
            if (onMenuStateChangedListener != null) {
                COUIPopupListWindow cOUIPopupListWindow = ((COUIPopupListWindow.AnonymousClass6) onMenuStateChangedListener).this$0;
                if (!cOUIPopupListWindow.mUseRecyclerView || (cOUITouchRecyclerView = cOUIPopupListWindow.mSubRecyclerView) == null) {
                    ListView listView = cOUIPopupListWindow.mSubListView;
                    if (listView != null && (childAt = listView.getChildAt(0)) != null) {
                        childAt.performAccessibilityAction(64, null);
                    }
                } else {
                    RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = cOUITouchRecyclerView.findViewHolderForAdapterPosition(0);
                    if (viewHolderFindViewHolderForAdapterPosition != null && (view = viewHolderFindViewHolderForAdapterPosition.itemView) != null) {
                        view.performAccessibilityAction(64, null);
                    }
                }
            }
            RoundFrameLayout roundFrameLayout = cOUIPopupMenuRootView.mSubMenuRootView;
            if (roundFrameLayout != null) {
                roundFrameLayout.mOverrideRect.setEmpty();
                roundFrameLayout.mOutlineAlpha = 1.0f;
                roundFrameLayout.invalidateOutline();
            }
        }

        public final void onSubMenuExited() {
            RoundFrameLayout roundFrameLayout;
            COUITouchRecyclerView cOUITouchRecyclerView;
            View view;
            COUITouchRecyclerView cOUITouchRecyclerView2;
            COUIPopupMenuRootView cOUIPopupMenuRootView = this.this$0;
            RegionBasedLongPressDetector regionBasedLongPressDetector = cOUIPopupMenuRootView.mRegionBasedLongPressDetector;
            if (regionBasedLongPressDetector != null) {
                regionBasedLongPressDetector.setSubMenuJustEntered(false);
                RegionBasedLongPressDetector regionBasedLongPressDetector2 = cOUIPopupMenuRootView.mRegionBasedLongPressDetector;
                regionBasedLongPressDetector2.mLastTriggeredParent = null;
                regionBasedLongPressDetector2.mLastTriggeredPositionDataIndex = -1;
                regionBasedLongPressDetector2.mLastTriggeredIsSubMenuAnchor = false;
            }
            cOUIPopupMenuRootView.mNeedReDispatchDownForNextEvent = false;
            RoundFrameLayout roundFrameLayout2 = cOUIPopupMenuRootView.mSubMenuRootView;
            if (roundFrameLayout2 != null) {
                roundFrameLayout2.setAllowDispatchEvent(true);
            }
            RoundFrameLayout roundFrameLayout3 = cOUIPopupMenuRootView.mMainMenuRootView;
            if (roundFrameLayout3 != null) {
                roundFrameLayout3.setSpotLightTouchEnabled(true);
            }
            OnMenuStateChangedListener onMenuStateChangedListener = cOUIPopupMenuRootView.mMenuStateChangedListener;
            if (onMenuStateChangedListener != null) {
                COUIPopupListWindow cOUIPopupListWindow = ((COUIPopupListWindow.AnonymousClass6) onMenuStateChangedListener).this$0;
                if (cOUIPopupListWindow.mUseRecyclerView && (cOUITouchRecyclerView2 = cOUIPopupListWindow.mSubRecyclerView) != null) {
                    COUIMaskEffectDrawable cOUIMaskEffectDrawable = cOUITouchRecyclerView2.mSharedMaskDrawable;
                    if (cOUIMaskEffectDrawable != null) {
                        cOUIMaskEffectDrawable.setStateLocked(R.attr.state_hovered, false, false, false);
                        cOUITouchRecyclerView2.mSharedMaskDrawable.setStateLocked(1, false, false, false);
                    }
                    cOUITouchRecyclerView2.clearSharedMask(false);
                }
                if (cOUIPopupListWindow.mSubMenuAnchorView != null) {
                    if (!cOUIPopupListWindow.mUseRecyclerView || (cOUITouchRecyclerView = cOUIPopupListWindow.mSubRecyclerView) == null) {
                        ListView listView = cOUIPopupListWindow.mSubListView;
                        if (listView != null && listView.getChildAt(0) != null) {
                            cOUIPopupListWindow.mSubListView.getChildAt(0).setBackground(null);
                        }
                    } else {
                        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = cOUITouchRecyclerView.findViewHolderForAdapterPosition(0);
                        if (viewHolderFindViewHolderForAdapterPosition != null && (view = viewHolderFindViewHolderForAdapterPosition.itemView) != null) {
                            view.setBackground(null);
                        }
                    }
                    cOUIPopupListWindow.mSubMenuAnchorView = null;
                }
            }
            if (cOUIPopupMenuRootView.mPendingMainMenuTouchEventRestore && (roundFrameLayout = cOUIPopupMenuRootView.mMainMenuRootView) != null) {
                COUIPopupMenuRootView.allowListViewDispatchTouchEvent(roundFrameLayout, true);
                cOUIPopupMenuRootView.mPendingMainMenuTouchEventRestore = false;
            }
            COUIPopupMenuRootView.allowListViewScroll(cOUIPopupMenuRootView.mMainMenuRootView, true);
            cOUIPopupMenuRootView.mSubMenuHeaderClickListener = null;
            cOUIPopupMenuRootView.removeSubMenuView();
            Runnable runnable = cOUIPopupMenuRootView.mShowSubMenuAfterAnimationSkipped;
            if (runnable != null) {
                cOUIPopupMenuRootView.mShowSubMenuAfterAnimationSkipped = null;
                runnable.run();
            }
        }

        public final void onSubMenuStartToEnter() {
            COUISpotLightEffectDrawable cOUISpotLightEffectDrawable;
            COUIPopupMenuRootView$1$$ExternalSyntheticLambda0 cOUIPopupMenuRootView$1$$ExternalSyntheticLambda0 = this.mCancelSubMenuEnterAndStartExit;
            COUIPopupMenuRootView cOUIPopupMenuRootView = this.this$0;
            cOUIPopupMenuRootView.mNeedReDispatchDownForNextEvent = false;
            cOUIPopupMenuRootView.mHasSentDownToSubMenu = false;
            cOUIPopupMenuRootView.mSubMenuEntered = false;
            RoundFrameLayout roundFrameLayout = cOUIPopupMenuRootView.mSubMenuRootView;
            if (roundFrameLayout != null) {
                roundFrameLayout.setAllowDispatchEvent(true);
            }
            OnMenuStateChangedListener onMenuStateChangedListener = cOUIPopupMenuRootView.mMenuStateChangedListener;
            if (onMenuStateChangedListener != null) {
                COUIPopupListWindow cOUIPopupListWindow = ((COUIPopupListWindow.AnonymousClass6) onMenuStateChangedListener).this$0;
                cOUIPopupListWindow.setSubMenuGroupItemActivation(true);
                if (cOUIPopupListWindow.mUseRecyclerView) {
                    COUITouchRecyclerView cOUITouchRecyclerView = cOUIPopupListWindow.mMainRecyclerView;
                    if (cOUITouchRecyclerView != null) {
                        cOUITouchRecyclerView.setFocusable(false);
                        for (int i = 0; i < cOUITouchRecyclerView.getChildCount(); i++) {
                            cOUITouchRecyclerView.getChildAt(i).setFocusable(false);
                        }
                    }
                } else {
                    ListView listView = cOUIPopupListWindow.mMainListView;
                    if (listView != null) {
                        listView.setFocusable(false);
                        for (int i2 = 0; i2 < listView.getChildCount(); i2++) {
                            listView.getChildAt(i2).setFocusable(false);
                        }
                    }
                }
            }
            RoundFrameLayout roundFrameLayout2 = cOUIPopupMenuRootView.mMainMenuRootView;
            if (roundFrameLayout2 != null) {
                if (roundFrameLayout2.mBackgroundBlurBuilder.mUseBackgroundBlur && (cOUISpotLightEffectDrawable = roundFrameLayout2.mSpotLight) != null) {
                    cOUISpotLightEffectDrawable.extinguish();
                }
                cOUIPopupMenuRootView.mMainMenuRootView.setSpotLightTouchEnabled(false);
                COUIPopupMenuRootView.allowListViewDispatchTouchEvent(cOUIPopupMenuRootView.mMainMenuRootView, false);
                COUIPopupMenuRootView.allowListViewScroll(cOUIPopupMenuRootView.mMainMenuRootView, false);
                cOUIPopupMenuRootView.cancelMainAreaDismissRunnable();
                cOUIPopupMenuRootView.mMainMenuRootView.setOnClickListener(cOUIPopupMenuRootView$1$$ExternalSyntheticLambda0);
                COUIPopupMenuRootView.allowListViewScroll(cOUIPopupMenuRootView.mSubMenuRootView, true);
                cOUIPopupMenuRootView.mSubMenuHeaderClickListener = cOUIPopupMenuRootView$1$$ExternalSyntheticLambda0;
            }
        }

        public final void onSubMenuStartToExit() {
            COUISpotLightEffectDrawable cOUISpotLightEffectDrawable;
            COUIPopupMenuRootView cOUIPopupMenuRootView = this.this$0;
            cOUIPopupMenuRootView.mNeedReDispatchDownForNextEvent = true;
            cOUIPopupMenuRootView.mHasSentDownToSubMenu = false;
            cOUIPopupMenuRootView.mSubMenuEntered = false;
            RoundFrameLayout roundFrameLayout = cOUIPopupMenuRootView.mSubMenuRootView;
            if (roundFrameLayout != null) {
                roundFrameLayout.setAllowDispatchEvent(false);
            }
            OnMenuStateChangedListener onMenuStateChangedListener = cOUIPopupMenuRootView.mMenuStateChangedListener;
            if (onMenuStateChangedListener != null) {
                COUIPopupListWindow cOUIPopupListWindow = ((COUIPopupListWindow.AnonymousClass6) onMenuStateChangedListener).this$0;
                cOUIPopupListWindow.setSubMenuGroupItemActivation(false);
                if (cOUIPopupListWindow.mUseRecyclerView) {
                    COUITouchRecyclerView cOUITouchRecyclerView = cOUIPopupListWindow.mMainRecyclerView;
                    if (cOUITouchRecyclerView != null) {
                        cOUITouchRecyclerView.setFocusable(false);
                        for (int i = 0; i < cOUITouchRecyclerView.getChildCount(); i++) {
                            cOUITouchRecyclerView.getChildAt(i).setFocusable(true);
                        }
                    }
                    COUITouchRecyclerView cOUITouchRecyclerView2 = cOUIPopupListWindow.mSubRecyclerView;
                    if (cOUITouchRecyclerView2 != null) {
                        cOUITouchRecyclerView2.clearSharedMask(true);
                    }
                } else {
                    ListView listView = cOUIPopupListWindow.mMainListView;
                    if (listView != null) {
                        listView.setFocusable(false);
                        for (int i2 = 0; i2 < listView.getChildCount(); i2++) {
                            listView.getChildAt(i2).setFocusable(true);
                        }
                    }
                }
            }
            RoundFrameLayout roundFrameLayout2 = cOUIPopupMenuRootView.mMainMenuRootView;
            if (roundFrameLayout2 != null) {
                roundFrameLayout2.setFocusable(false);
                cOUIPopupMenuRootView.mMainMenuRootView.setClickable(false);
                cOUIPopupMenuRootView.mMainMenuRootView.setOnClickListener(null);
                if (!cOUIPopupMenuRootView.mPendingMainMenuTouchEventRestore) {
                    COUIPopupMenuRootView.allowListViewDispatchTouchEvent(cOUIPopupMenuRootView.mMainMenuRootView, true);
                }
                COUIPopupMenuRootView.allowListViewScroll(cOUIPopupMenuRootView.mSubMenuRootView, false);
                cOUIPopupMenuRootView.mSubMenuHeaderClickListener = this.mCancelSubMenuExitAndStartEnter;
            }
            RoundFrameLayout roundFrameLayout3 = cOUIPopupMenuRootView.mSubMenuRootView;
            if (roundFrameLayout3 == null || !roundFrameLayout3.mBackgroundBlurBuilder.mUseBackgroundBlur || (cOUISpotLightEffectDrawable = roundFrameLayout3.mSpotLight) == null) {
                return;
            }
            cOUISpotLightEffectDrawable.extinguish();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface OnMenuStateChangedListener {
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    final class PopupMenuTouchDispatchResult {
        public static final /* synthetic */ PopupMenuTouchDispatchResult[] $VALUES;
        public static final PopupMenuTouchDispatchResult NOT_APPLICABLE;
        public static final PopupMenuTouchDispatchResult RETURN_FALSE;
        public static final PopupMenuTouchDispatchResult RETURN_TRUE;

        static {
            PopupMenuTouchDispatchResult popupMenuTouchDispatchResult = new PopupMenuTouchDispatchResult("NOT_APPLICABLE", 0);
            NOT_APPLICABLE = popupMenuTouchDispatchResult;
            PopupMenuTouchDispatchResult popupMenuTouchDispatchResult2 = new PopupMenuTouchDispatchResult("RETURN_TRUE", 1);
            RETURN_TRUE = popupMenuTouchDispatchResult2;
            PopupMenuTouchDispatchResult popupMenuTouchDispatchResult3 = new PopupMenuTouchDispatchResult("RETURN_FALSE", 2);
            RETURN_FALSE = popupMenuTouchDispatchResult3;
            $VALUES = new PopupMenuTouchDispatchResult[]{popupMenuTouchDispatchResult, popupMenuTouchDispatchResult2, popupMenuTouchDispatchResult3};
        }

        public static PopupMenuTouchDispatchResult valueOf(String str) {
            return (PopupMenuTouchDispatchResult) Enum.valueOf(PopupMenuTouchDispatchResult.class, str);
        }

        public static PopupMenuTouchDispatchResult[] values() {
            return (PopupMenuTouchDispatchResult[]) $VALUES.clone();
        }
    }

    static {
        DEBUG_DRAW = COUILog.LOG_DEBUG || Log.isLoggable("COUIPopupMenuRootView", 3);
    }

    public static void allowListViewDispatchTouchEvent(ViewGroup viewGroup, boolean z) {
        if (viewGroup != null) {
            View childAt = viewGroup.getChildAt(0);
            if (childAt instanceof COUITouchListView) {
                ((COUITouchListView) childAt).mAllowDispatchEvent = z;
            } else if (childAt instanceof COUITouchRecyclerView) {
                ((COUITouchRecyclerView) childAt).mAllowDispatchEvent = z;
            }
        }
    }

    public static void allowListViewScroll(ViewGroup viewGroup, boolean z) {
        if (viewGroup != null) {
            View childAt = viewGroup.getChildAt(0);
            if (childAt instanceof COUITouchListView) {
                ((COUITouchListView) childAt).mAllowScroll = z;
            } else if (childAt instanceof COUITouchRecyclerView) {
                ((COUITouchRecyclerView) childAt).mAllowScroll = z;
            }
        }
    }

    public final void cancelMainAreaDismissRunnable() {
        removeCallbacks(this.mMainAreaDismissRunnable);
        this.mMainAreaDismissRunnablePosted = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:144:0x025e  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0260 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0261 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0262 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0165  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean dispatchTouchEvent(android.view.MotionEvent r20) {
        /*
            Method dump skipped, instructions count: 611
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.coui.appcompat.poplist.COUIPopupMenuRootView.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    public final void hideSubMenu(boolean z) {
        cancelMainAreaDismissRunnable();
        RoundFrameLayout roundFrameLayout = this.mSubMenuRootView;
        if (roundFrameLayout != null) {
            if (z && this.mSubMenuEntered) {
                this.mPendingMainMenuTouchEventRestore = true;
            }
            if (!z) {
                this.mController.startSubMenuExit(false);
                return;
            }
            View childAt = roundFrameLayout.getChildAt(0);
            if (childAt instanceof COUITouchListView) {
                ((COUITouchListView) childAt).smoothScrollToPosition(0);
            }
            this.mController.startSubMenuExit(true);
        }
    }

    public final void hideSubMenuFromLongPress() {
        if (this.mSubMenuRootView != null) {
            long jUptimeMillis = SystemClock.uptimeMillis();
            MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, this.mSubMenuRootView.getWidth() * 0.5f, this.mSubMenuRootView.getHeight() * 0.5f, 0);
            this.mSubMenuRootView.dispatchTouchEvent(motionEventObtain);
            motionEventObtain.recycle();
            this.mHasSentDownToSubMenu = false;
        }
        hideSubMenu(true);
    }

    public final boolean isPointInMainMenuExclusiveForDelayedDismiss(float f, float f2) {
        PopupMenuDomain popupMenuDomain;
        if (this.mMainMenuRootView == null || (popupMenuDomain = this.mDomain) == null) {
            return false;
        }
        Rect rect = popupMenuDomain.mMainMenu;
        return f >= ((float) rect.left) && f <= ((float) rect.right) && f2 >= ((float) rect.top) && f2 <= ((float) rect.bottom) && !isPointInSubMenu(f, f2);
    }

    public final boolean isPointInSubMenu(float f, float f2) {
        PopupMenuDomain popupMenuDomain;
        if (this.mSubMenuRootView == null || (popupMenuDomain = this.mDomain) == null) {
            return false;
        }
        Rect rect = popupMenuDomain.mSubMenu;
        return f >= ((float) rect.left) && f <= ((float) rect.right) && f2 >= ((float) rect.top) && f2 <= ((float) rect.bottom);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        setVisibility(0);
        RoundFrameLayout roundFrameLayout = this.mMainMenuRootView;
        if (roundFrameLayout == null || this.mDomain == null) {
            return;
        }
        roundFrameLayout.setVisibility(8);
        this.mController.startMainMenuEnter$1();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        cancelMainAreaDismissRunnable();
        COUIPopupListWindow.WindowAnimationDismissRunnable windowAnimationDismissRunnable = this.mPendingDismissRunnable;
        if (windowAnimationDismissRunnable != null) {
            removeCallbacks(windowAnimationDismissRunnable);
            this.mPendingDismissRunnable = null;
        }
        BasePopupMenuAnimationController basePopupMenuAnimationController = this.mController;
        if (basePopupMenuAnimationController != null) {
            basePopupMenuAnimationController.stopAllAnimation();
        }
        this.mMainMenuRootView.setFocusable(false);
        this.mMainMenuRootView.setClickable(false);
        this.mMainMenuRootView.setOnClickListener(null);
        allowListViewDispatchTouchEvent(this.mMainMenuRootView, true);
        allowListViewScroll(this.mSubMenuRootView, false);
        this.mSubMenuHeaderClickListener = null;
        removeSubMenuView();
        this.mShowSubMenuAfterAnimationSkipped = null;
        BasePopupMenuAnimationController basePopupMenuAnimationController2 = this.mController;
        if (basePopupMenuAnimationController2 != null) {
            basePopupMenuAnimationController2.stopAllAnimation();
            COUIPopupTouchMotionAnimator cOUIPopupTouchMotionAnimator = basePopupMenuAnimationController2.mMainMenuTouchAnimator;
            if (cOUIPopupTouchMotionAnimator != null) {
                cOUIPopupTouchMotionAnimator.mAnimationEndListener = null;
                cOUIPopupTouchMotionAnimator.dispose();
                basePopupMenuAnimationController2.mMainMenuTouchAnimator = null;
            }
            COUIPopupTouchMotionAnimator cOUIPopupTouchMotionAnimator2 = basePopupMenuAnimationController2.mSubMenuTouchAnimator;
            if (cOUIPopupTouchMotionAnimator2 != null) {
                cOUIPopupTouchMotionAnimator2.mAnimationEndListener = null;
                cOUIPopupTouchMotionAnimator2.dispose();
                basePopupMenuAnimationController2.mSubMenuTouchAnimator = null;
            }
            basePopupMenuAnimationController2.mMainMenuUpdateCallback = null;
            basePopupMenuAnimationController2.mSubMenuUpdateCallback = null;
            basePopupMenuAnimationController2.mMenuTransitionUnit = null;
            basePopupMenuAnimationController2.mSubMenuTransitionUnit = null;
            basePopupMenuAnimationController2.mParentInfluenceUnit = null;
            basePopupMenuAnimationController2.mRootView = null;
            basePopupMenuAnimationController2.mMainMenuRoot = null;
            basePopupMenuAnimationController2.mSubMenuRoot = null;
            basePopupMenuAnimationController2.mMenuStateChangedListener = null;
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (DEBUG_DRAW && this.mDomain != null) {
            RoundFrameLayout roundFrameLayout = this.mMainMenuRootView;
            if (roundFrameLayout != null) {
                roundFrameLayout.setAlpha(0.2f);
            }
            RoundFrameLayout roundFrameLayout2 = this.mSubMenuRootView;
            if (roundFrameLayout2 != null) {
                roundFrameLayout2.setAlpha(0.2f);
            }
            this.mDebugPaint.setColor(Color.parseColor("#33FF0000"));
            canvas.save();
            this.mDomain.getAvailableRect(this.mDrawingRect);
            canvas.clipOutRect(this.mDrawingRect);
            canvas.drawRect(this.mDomain.mWindow, this.mDebugPaint);
            canvas.restore();
            this.mDebugPaint.setColor(Color.parseColor("#330000FF"));
            canvas.save();
            this.mDrawingRect.set(this.mDomain.mAnchor);
            canvas.clipOutRect(this.mDrawingRect);
            this.mDomain.getAnchorRealRect(this.mDrawingRect);
            canvas.drawRect(this.mDrawingRect, this.mDebugPaint);
            canvas.restore();
            this.mDebugPaint.setColor(Color.parseColor("#3300FF00"));
            this.mDrawingRect.set(this.mDomain.mAnchor);
            canvas.drawRect(this.mDrawingRect, this.mDebugPaint);
            this.mDebugPaint.setColor(Color.parseColor("#33FF00FF"));
            this.mDrawingRect.set(this.mDomain.mMainMenu);
            canvas.drawRect(this.mDrawingRect, this.mDebugPaint);
            this.mDebugPaint.setColor(Color.parseColor("#33FFFF00"));
            this.mDrawingRect.set(this.mDomain.mSubMenuAnchor);
            canvas.drawRect(this.mDrawingRect, this.mDebugPaint);
            this.mDebugPaint.setColor(Color.parseColor("#3300FFFF"));
            this.mDrawingRect.set(this.mDomain.mMainMenuRelocated);
            canvas.drawRect(this.mDrawingRect, this.mDebugPaint);
            this.mDebugPaint.setColor(Color.parseColor("#33000000"));
            this.mDrawingRect.set(this.mDomain.mSubMenu);
            canvas.drawRect(this.mDrawingRect, this.mDebugPaint);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        RoundFrameLayout roundFrameLayout = this.mMainMenuRootView;
        if (roundFrameLayout != null) {
            Rect rect = this.mDomain.mMainMenu;
            roundFrameLayout.layout(rect.left, rect.top, rect.right, rect.bottom);
        }
        RoundFrameLayout roundFrameLayout2 = this.mSubMenuRootView;
        if (roundFrameLayout2 != null) {
            Rect rect2 = this.mDomain.mSubMenu;
            roundFrameLayout2.layout(rect2.left, rect2.top, rect2.right, rect2.bottom);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        RoundFrameLayout roundFrameLayout = this.mMainMenuRootView;
        if (roundFrameLayout != null) {
            roundFrameLayout.measure(View.MeasureSpec.makeMeasureSpec(this.mMainMenuWidth, 1073741824), View.MeasureSpec.makeMeasureSpec(this.mMainMenuHeight, 1073741824));
            BasePopupMenuAnimationController basePopupMenuAnimationController = this.mController;
            if (basePopupMenuAnimationController != null) {
                basePopupMenuAnimationController.setMainMenuSize(this.mMainMenuWidth, this.mMainMenuHeight);
            }
        }
        RoundFrameLayout roundFrameLayout2 = this.mSubMenuRootView;
        if (roundFrameLayout2 != null) {
            roundFrameLayout2.measure(View.MeasureSpec.makeMeasureSpec(this.mSubMenuWidth, 1073741824), View.MeasureSpec.makeMeasureSpec(this.mSubMenuHeight, 1073741824));
            BasePopupMenuAnimationController basePopupMenuAnimationController2 = this.mController;
            if (basePopupMenuAnimationController2 != null) {
                basePopupMenuAnimationController2.setSubMenuSize(this.mSubMenuWidth, this.mSubMenuHeight);
            }
        }
        setMeasuredDimension(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
    }

    public final void removeSubMenuView() {
        RoundFrameLayout roundFrameLayout = this.mSubMenuRootView;
        if (roundFrameLayout != null) {
            removeView(roundFrameLayout);
            this.mSubMenuRootView = null;
            this.mController.detach();
            this.mController.setSubMenuView(null);
            this.mNeedReDispatchDownForNextEvent = true;
            this.mHasSentDownToSubMenu = false;
            this.mSubMenuEntered = false;
            RegionBasedLongPressDetector regionBasedLongPressDetector = this.mRegionBasedLongPressDetector;
            if (regionBasedLongPressDetector != null) {
                regionBasedLongPressDetector.setSubMenuJustEntered(false);
            }
        }
    }

    public void setDomain(PopupMenuDomain popupMenuDomain) {
        this.mDomain = popupMenuDomain;
        if (COUIResponsiveUtils.isSmallScreen(getContext(), this.mDomain.mWindow.width())) {
            if (this.mSmallScreenController == null) {
                Context context = getContext();
                SmallScreenAnimationController smallScreenAnimationController = new SmallScreenAnimationController();
                smallScreenAnimationController.mDynamicSubmenuAnchorBounds = new Rect();
                smallScreenAnimationController.mMainMenuSubTranslation = 0.0f;
                smallScreenAnimationController.mLastRealProgress = 0.0f;
                smallScreenAnimationController.mMinGapBetweenMainAndSubMenu = context.getResources().getDimensionPixelOffset(com.android.systemui.R.dimen.coui_popup_list_window_min_gap_to_top);
                smallScreenAnimationController.mMenuInnerPaddingVertical = context.getResources().getDimensionPixelOffset(com.android.systemui.R.dimen.coui_popup_list_padding_vertical);
                VarHandle.storeStoreFence();
                this.mSmallScreenController = smallScreenAnimationController;
            }
            this.mController = this.mSmallScreenController;
        } else {
            if (this.mDefaultScreenController == null) {
                DefaultScreenAnimationController defaultScreenAnimationController = new DefaultScreenAnimationController();
                defaultScreenAnimationController.mSubMenuManuallyHidden = false;
                defaultScreenAnimationController.mSubMenuPivotCompensationEnabled = false;
                defaultScreenAnimationController.mSubMenuPivotDeltaX = 0.0f;
                defaultScreenAnimationController.mSubMenuPivotDeltaY = 0.0f;
                defaultScreenAnimationController.mMainMenuScalePercent = 0.9f;
                defaultScreenAnimationController.mMainMenuAlphaPercent = 0.7f;
                this.mDefaultScreenController = defaultScreenAnimationController;
            }
            this.mController = this.mDefaultScreenController;
        }
        this.mController.setDomain(this.mDomain);
        invalidate();
    }

    public void setOnSubMenuStateChangedListener(OnMenuStateChangedListener onMenuStateChangedListener) {
        this.mMenuStateChangedListener = onMenuStateChangedListener;
    }

    public void setRegionBasedLongPressDetector(RegionBasedLongPressDetector regionBasedLongPressDetector) {
        this.mRegionBasedLongPressDetector = regionBasedLongPressDetector;
    }

    public final float[] transformToSubMenuCoords(float f, float f2) {
        PopupMenuDomain popupMenuDomain;
        if (this.mSubMenuRootView == null || (popupMenuDomain = this.mDomain) == null) {
            float[] fArr = this.mSubMenuTransformCoords;
            fArr[0] = f;
            fArr[1] = f2;
            return fArr;
        }
        float[] fArr2 = this.mSubMenuTransformCoords;
        Rect rect = popupMenuDomain.mSubMenu;
        fArr2[0] = f - rect.left;
        fArr2[1] = f2 - rect.top;
        return fArr2;
    }
}
