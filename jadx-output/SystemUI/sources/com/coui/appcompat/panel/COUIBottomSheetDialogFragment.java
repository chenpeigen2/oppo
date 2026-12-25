package com.coui.appcompat.panel;

import android.app.Dialog;
import android.content.DialogInterface;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.FrameLayout;
import androidx.fragment.app.BackStackRecord;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.Fragment$5$$ExternalSyntheticOutline0;
import androidx.fragment.app.FragmentManager;
import com.android.systemui.R;
import com.coui.appcompat.log.COUILog;
import com.coui.appcompat.panel.COUIBottomSheetDialog;
import com.coui.appcompat.panel.COUIPanelFragment;
import com.coui.appcompat.uiutil.COUIBackgroundBlurBuilder;
import com.coui.appcompat.uiutil.UIUtil;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class COUIBottomSheetDialogFragment extends BottomSheetDialogFragment {
    private static final float PHYSICS_UNSET = Float.MIN_VALUE;
    private static final String SAVE_ALWAY_BLUR_KEY = "SAVE_ALWAY_BLUR_KEY";
    private static final String SAVE_BLUR_BACKGROUND_KEY = "SAVE_BLUR_BACKGROUND_KEY";
    private static final String SAVE_CAN_PULL_UP_KEY = "SAVE_CAN_PULL_UP_KEY_DRAGGABLE_KEY";
    private static final String SAVE_DRAGGABLE_KEY = "SAVE_DRAGGABLE_KEY";
    private static final String SAVE_FIRST_SHOW_COLLAPSED_KEY = "SAVE_FIRST_SHOW_COLLAPSED_KEY";
    private static final String SAVE_FOLLOW_HAND_FALLBACK_BOTTOM_CENTER_KEY = "SAVE_FOLLOW_HAND_FALLBACK_BOTTOM_CENTER_KEY";
    private static final String SAVE_FOLLOW_HAND_PLACEMENT_ALLOWED_FLAGS_KEY = "SAVE_FOLLOW_HAND_PLACEMENT_ALLOWED_FLAGS_KEY";
    private static final String SAVE_FOLLOW_HAND_USE_ANCHOR_ACTUAL_DISPLAY_RECT_KEY = "SAVE_FOLLOW_HAND_USE_ANCHOR_ACTUAL_DISPLAY_RECT_KEY";
    private static final String SAVE_FRAME_RATE_KEY = "SAVE_FRAME_RATE_KEY";
    private static final String SAVE_HAS_SET_PEEK_HEIGHT_KEY = "SAVE_HAS_SET_PEEK_HEIGHT_KEY";
    private static final String SAVE_HAS_SET_SKIP_COLLAPSED_KEY = "SAVE_HAS_SET_SKIP_COLLAPSED_KEY";
    private static final String SAVE_IS_HANDLE_PANEL_KEY = "SAVE_IS_HANDLE_PANEL_KEY";
    private static final String SAVE_IS_IN_TINY_SCREEN_PANEL_KEY = "SAVE_IS_IN_TINY_SCREEN_PANEL_KEY";
    private static final String SAVE_MANUAL_APPEARANCE_LIGHT_NAVIGATION_BAR = "SAVE_MANUAL_APPEARANCE_LIGHT_NAVIGATION_BAR";
    private static final String SAVE_PANEL_EDGE_TO_EDGE = "SAVE_PANEL_EDGE_TO_EDGE";
    private static final String SAVE_PANEL_HEIGHT_KEY = "SAVE_PANEL_HEIGHT_KEY";
    private static final String SAVE_PANEL_WIDTH_KEY = "SAVE_PANEL_WIDTH_KEY";
    private static final String SAVE_PEEK_HEIGHT_KEY = "SAVE_PEEK_HEIGHT_KEY";
    private static final String SAVE_REGISTER_CONFIGURATION_KEY = "SAVE_REGISTER_CONFIGURATION_KEY";
    private static final String SAVE_SHOW_IN_MAX_HEIGHT_KEY = "SAVE_SHOW_IN_MAX_HEIGHT_KEY";
    private static final String SAVE_SKIP_COLLAPSED_KEY = "SAVE_SKIP_COLLAPSED_KEY";
    private static final String SAVE_SUPPORT_EXIT_BLOCKING_ANIMATION = "SAVE_SUPPORT_EXIT_BLOCKING_ANIMATION";
    private static final String SAVE_USE_NORMAL_SMOOTH_CORNER = "SAVE_USE_NORMAL_SMOOTH_CORNER";
    private static final String TAG = "COUIBottomSheetDialogFragment";
    private static final int UNSET_WIDTH = -1;

    @Deprecated
    private long mAlphaAnimDuration;
    private boolean mAlwayBlur;
    private View mAnchorView;
    private boolean mBackgroundBlur;
    private BottomSheetBehavior<FrameLayout> mBehavior;
    private boolean mBluring;
    private COUIBottomSheetDialog mBottomSheetDialog;
    private COUIBottomSheetDialog.BottomSheetDialogAnimatorListener mBottomSheetDialogAnimatorListener;
    private boolean mCanPullUp;
    private boolean mCouiPanelEdgeToEdgeEnable;
    private COUIPanelFragment mCurrentPanelFragment;
    private int mCurrentPanelHeight;
    private View mDialogFragmentView;
    private boolean mDisableSubExpand;

    @Deprecated
    private int mFinalNavColorAfterDismiss;
    private boolean mFirstShowCollapsed;
    private boolean mFollowHandFallbackVerticalEdgeWhenInsufficientSpace;
    private int mFollowHandPlacementAllowedFlags;
    private boolean mFollowHandUseAnchorActualDisplayRect;
    private boolean mFrameRate;
    private boolean mGlobalDrag;
    private boolean mHasSetPeekHeight;
    private boolean mHasSetSkipCollapsed;
    private int mHideDragViewHeight;
    private InputMethodManager mInputMethodManager;
    private boolean mIsDraggable;

    @Deprecated
    private boolean mIsExecuteNavColorAnimAfterDismiss;
    private boolean mIsFullScreenInTinyScreen;
    private boolean mIsGestureNavigation;
    private boolean mIsHandlePanel;
    private boolean mIsInTinyScreen;
    private boolean mIsSavedInstanceState;
    private boolean mIsShowInMaxHeight;
    private boolean mManualAppearanceLightNavigationBars;
    private OnDismissListener mOnDismissListener;
    private View mOutSideView;
    private ViewGroup mPanelContainer;
    private int mPanelHeight;
    private int mPanelWidth;
    private int mPeekHeight;
    private float mPhysicsDampingRatio;
    private float mPhysicsFrequency;
    private int mPreferWidth;
    private boolean mRegisterConfigurationChangeCallBack;
    private boolean mShouldRegisterWindowInsetsListener;
    private boolean mSkipCollapsed;
    private boolean mSkipStatusBarTransparentAndFont;
    private boolean mSupportExitBlockingAnimation;
    private boolean mUseNormalSmoothCorner;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface OnDismissListener {
        void onDismiss();
    }

    public COUIBottomSheetDialogFragment() {
        this.mAlphaAnimDuration = 100L;
        this.mIsSavedInstanceState = false;
        this.mPeekHeight = 0;
        this.mSkipCollapsed = true;
        this.mFirstShowCollapsed = false;
        this.mIsDraggable = true;
        this.mCanPullUp = true;
        this.mIsShowInMaxHeight = false;
        this.mBackgroundBlur = false;
        this.mAlwayBlur = false;
        this.mBluring = false;
        this.mRegisterConfigurationChangeCallBack = true;
        this.mPhysicsFrequency = PHYSICS_UNSET;
        this.mPhysicsDampingRatio = PHYSICS_UNSET;
        this.mAnchorView = null;
        this.mFollowHandPlacementAllowedFlags = 15;
        this.mBottomSheetDialogAnimatorListener = null;
        this.mDisableSubExpand = false;
        this.mShouldRegisterWindowInsetsListener = true;
        this.mSkipStatusBarTransparentAndFont = false;
        this.mPreferWidth = -1;
        this.mHasSetPeekHeight = false;
        this.mHasSetSkipCollapsed = false;
        this.mIsHandlePanel = false;
        this.mHideDragViewHeight = 0;
        this.mFrameRate = true;
        this.mManualAppearanceLightNavigationBars = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getFragmentHeight(Fragment fragment) {
        if (fragment == null || fragment.getView() == null) {
            return 0;
        }
        return fragment.getView().getHeight();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void hideKeyboard(View view) {
        InputMethodManager inputMethodManager = this.mInputMethodManager;
        if (inputMethodManager == null || !inputMethodManager.isActive()) {
            return;
        }
        this.mInputMethodManager.hideSoftInputFromWindow(view.getWindowToken(), 0);
    }

    private void initBottomSheetDialogSize() {
        int i = this.mPanelWidth;
        if (i != 0) {
            this.mBottomSheetDialog.setWidth(i);
        }
        int i2 = this.mPanelHeight;
        if (i2 != 0) {
            this.mBottomSheetDialog.setHeight(i2);
            setCurrentPanelHeight(this.mPanelHeight);
        }
    }

    private void initFragment() {
        COUIPanelFragment cOUIPanelFragment = this.mCurrentPanelFragment;
        if (cOUIPanelFragment != null) {
            cOUIPanelFragment.setIsBluring(this.mBluring);
            if (!this.mIsSavedInstanceState) {
                FragmentManager childFragmentManager = getChildFragmentManager();
                childFragmentManager.getClass();
                BackStackRecord backStackRecord = new BackStackRecord(childFragmentManager);
                backStackRecord.replace(R.id.first_panel_container, this.mCurrentPanelFragment, null);
                backStackRecord.commitNow();
            }
            COUIPanelFragment cOUIPanelFragment2 = this.mCurrentPanelFragment;
            Boolean bool = Boolean.TRUE;
            cOUIPanelFragment2.setShowOnFirstPanel(bool);
            this.mCurrentPanelFragment.onAdd(bool);
            setUpViewHeight(this.mPanelContainer, this.mIsShowInMaxHeight);
        }
        ViewGroup viewGroup = this.mPanelContainer;
        if (viewGroup != null) {
            viewGroup.post(new Runnable() { // from class: com.coui.appcompat.panel.COUIBottomSheetDialogFragment.2
                @Override // java.lang.Runnable
                public void run() {
                    if (COUIBottomSheetDialogFragment.this.mCurrentPanelFragment == null || COUIBottomSheetDialogFragment.this.mBottomSheetDialog == null) {
                        return;
                    }
                    COUIBottomSheetDialogFragment cOUIBottomSheetDialogFragment = COUIBottomSheetDialogFragment.this;
                    cOUIBottomSheetDialogFragment.mOutSideView = cOUIBottomSheetDialogFragment.mBottomSheetDialog.findViewById(R.id.touch_outside);
                    if (COUIBottomSheetDialogFragment.this.mOutSideView != null) {
                        COUIBottomSheetDialogFragment.this.mOutSideView.setOnTouchListener(new View.OnTouchListener() { // from class: com.coui.appcompat.panel.COUIBottomSheetDialogFragment.2.1
                            @Override // android.view.View.OnTouchListener
                            public boolean onTouch(View view, MotionEvent motionEvent) {
                                if (motionEvent != null && motionEvent.getAction() == 1) {
                                    COUIBottomSheetDialogFragment.this.mBottomSheetDialog.dismiss();
                                }
                                return true;
                            }
                        });
                    }
                    COUIBottomSheetDialogFragment.this.mIsSavedInstanceState = false;
                    COUIBottomSheetDialogFragment cOUIBottomSheetDialogFragment2 = COUIBottomSheetDialogFragment.this;
                    cOUIBottomSheetDialogFragment2.setPanelListener(cOUIBottomSheetDialogFragment2.mCurrentPanelFragment);
                    COUIBottomSheetDialogFragment.this.mBottomSheetDialog.setDragableLinearLayout(COUIBottomSheetDialogFragment.this.mCurrentPanelFragment.getDraggableLinearLayout(), false);
                    COUIBottomSheetDialogFragment.this.mCurrentPanelFragment.onShow(Boolean.TRUE);
                }
            });
        }
    }

    private void preShowPanel(COUIPanelFragment cOUIPanelFragment) {
        cOUIPanelFragment.setIsBluring(this.mBluring);
        if (getChildFragmentManager().getFragments().contains(cOUIPanelFragment) || cOUIPanelFragment.isAdded()) {
            FragmentManager childFragmentManager = getChildFragmentManager();
            childFragmentManager.getClass();
            BackStackRecord backStackRecord = new BackStackRecord(childFragmentManager);
            int i = COUIPanelFragment.CUSTOM_ANIMATION_EXIT;
            backStackRecord.mEnterAnim = R.anim.coui_open_panel_fragment_enter;
            backStackRecord.mExitAnim = i;
            backStackRecord.mPopEnterAnim = R.anim.coui_close_panel_fragment_enter;
            backStackRecord.mPopExitAnim = R.anim.coui_close_panel_fragment_exit;
            backStackRecord.hide(this.mCurrentPanelFragment);
            backStackRecord.show(cOUIPanelFragment);
            if (!backStackRecord.mAllowAddToBackStack) {
                Path$$ExternalSyntheticBUOutline0.m$1("This FragmentTransaction is not allowed to be added to the back stack.");
                return;
            } else {
                backStackRecord.mAddToBackStack = true;
                backStackRecord.mName = null;
                backStackRecord.commit();
            }
        } else {
            FragmentManager childFragmentManager2 = getChildFragmentManager();
            childFragmentManager2.getClass();
            BackStackRecord backStackRecord2 = new BackStackRecord(childFragmentManager2);
            int i2 = COUIPanelFragment.CUSTOM_ANIMATION_EXIT;
            backStackRecord2.mEnterAnim = R.anim.coui_open_panel_fragment_enter;
            backStackRecord2.mExitAnim = i2;
            backStackRecord2.mPopEnterAnim = R.anim.coui_close_panel_fragment_enter;
            backStackRecord2.mPopExitAnim = R.anim.coui_close_panel_fragment_exit;
            backStackRecord2.hide(this.mCurrentPanelFragment);
            backStackRecord2.doAddOp(R.id.first_panel_container, cOUIPanelFragment, null, 1);
            backStackRecord2.commit();
            cOUIPanelFragment.onAdd(Boolean.FALSE);
        }
        FragmentManager childFragmentManager3 = getChildFragmentManager();
        childFragmentManager3.execPendingActions(true);
        childFragmentManager3.forcePostponedTransactions();
        if (!cOUIPanelFragment.isAdded() || cOUIPanelFragment.getView() == null) {
            COUILog.e(TAG, "isAdded:" + cOUIPanelFragment.isAdded() + ",view:" + cOUIPanelFragment.getView());
            return;
        }
        if (this.mBottomSheetDialog.getAdjustResizeHelper() != null) {
            this.mBottomSheetDialog.getAdjustResizeHelper().recoveryScrollingParentViewPaddingBottom(this.mCurrentPanelFragment.getDraggableLinearLayout());
        }
        COUIPanelFragment cOUIPanelFragment2 = this.mCurrentPanelFragment;
        cOUIPanelFragment2.onHide(cOUIPanelFragment2.getShowOnFirstPanel());
        this.mCurrentPanelFragment = cOUIPanelFragment;
        this.mBottomSheetDialog.setDragableLinearLayout(cOUIPanelFragment.getDraggableLinearLayout(), true);
        this.mCurrentPanelFragment.onShow(Boolean.FALSE);
        setPanelListener(this.mCurrentPanelFragment);
    }

    private void setDialogOnKeyListener(DialogInterface.OnKeyListener onKeyListener) {
        COUIBottomSheetDialog cOUIBottomSheetDialog = this.mBottomSheetDialog;
        if (cOUIBottomSheetDialog != null) {
            cOUIBottomSheetDialog.setOnKeyListener(onKeyListener);
        }
    }

    private void setOnBackInvokedLocalListener(COUIBottomSheetDialog.OnBackInvokedLocalListener onBackInvokedLocalListener) {
        COUIBottomSheetDialog cOUIBottomSheetDialog = this.mBottomSheetDialog;
        if (cOUIBottomSheetDialog != null) {
            cOUIBottomSheetDialog.setOnBackInvokedLocalListener(onBackInvokedLocalListener);
        }
    }

    private void setOnTouchOutSideViewListener(View.OnTouchListener onTouchListener) {
        COUIBottomSheetDialog cOUIBottomSheetDialog = this.mBottomSheetDialog;
        if (cOUIBottomSheetDialog != null) {
            cOUIBottomSheetDialog.setOutSideViewTouchListener(onTouchListener);
        }
    }

    private void setPanelDragListener(COUIPanelDragListener cOUIPanelDragListener) {
        COUIBottomSheetDialog cOUIBottomSheetDialog = this.mBottomSheetDialog;
        if (cOUIBottomSheetDialog == null || !(cOUIBottomSheetDialog.getBehavior() instanceof COUIBottomSheetBehavior)) {
            return;
        }
        ((COUIBottomSheetBehavior) this.mBottomSheetDialog.getBehavior()).setPanelDragListener(cOUIPanelDragListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPanelListener(COUIPanelFragment cOUIPanelFragment) {
        if (cOUIPanelFragment != null) {
            setPanelDragListener(cOUIPanelFragment.getDragPanelListener());
            setOnTouchOutSideViewListener(cOUIPanelFragment.getOutSideViewOnTouchListener());
            setDialogOnKeyListener(cOUIPanelFragment.getDialogOnKeyListener());
            setOnBackInvokedLocalListener(cOUIPanelFragment.getOnBackInvokedLocalListener());
        }
    }

    private void setUpViewHeight(View view, boolean z) {
        if (view != null) {
            int i = (z || this.mPanelHeight != 0) ? -1 : -2;
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            layoutParams.height = i;
            view.setLayoutParams(layoutParams);
        }
    }

    public void backToFirstPanel() {
        if (this.mCurrentPanelFragment != null) {
            setCancelable(false);
            hideKeyboard(this.mDialogFragmentView);
            int iIndexOf = getChildFragmentManager().getFragments().indexOf(this.mCurrentPanelFragment);
            final COUIPanelFragment cOUIPanelFragment = this.mCurrentPanelFragment;
            if (iIndexOf > 0) {
                COUIPanelFragment cOUIPanelFragment2 = (COUIPanelFragment) getChildFragmentManager().getFragments().get(iIndexOf - 1);
                FragmentManager childFragmentManager = getChildFragmentManager();
                childFragmentManager.getClass();
                BackStackRecord backStackRecord = new BackStackRecord(childFragmentManager);
                backStackRecord.mEnterAnim = COUIPanelFragment.CUSTOM_ANIMATION_ENTER;
                backStackRecord.mExitAnim = R.anim.coui_close_panel_fragment_exit;
                backStackRecord.mPopEnterAnim = 0;
                backStackRecord.mPopExitAnim = 0;
                backStackRecord.hide(this.mCurrentPanelFragment);
                backStackRecord.show(cOUIPanelFragment2);
                backStackRecord.commitNow();
                COUIPanelContentLayout draggableLinearLayout = this.mCurrentPanelFragment.getDraggableLinearLayout();
                if (this.mBottomSheetDialog.getAdjustResizeHelper() != null) {
                    this.mBottomSheetDialog.getAdjustResizeHelper().recoveryScrollingParentViewPaddingBottom(draggableLinearLayout);
                }
                this.mCurrentPanelFragment.onHide(Boolean.FALSE);
                this.mCurrentPanelFragment = cOUIPanelFragment2;
                cOUIPanelFragment2.setIsBluring(this.mBluring);
                this.mBottomSheetDialog.setDragableLinearLayout(this.mCurrentPanelFragment.getDraggableLinearLayout(), true);
                COUIPanelFragment cOUIPanelFragment3 = this.mCurrentPanelFragment;
                cOUIPanelFragment3.onShow(cOUIPanelFragment3.getShowOnFirstPanel());
                setPanelListener(this.mCurrentPanelFragment);
                this.mCurrentPanelFragment.setPanelFragmentAnimationListener(new COUIPanelFragment.PanelFragmentAnimationListener() { // from class: com.coui.appcompat.panel.COUIBottomSheetDialogFragment.3
                    @Override // com.coui.appcompat.panel.COUIPanelFragment.PanelFragmentAnimationListener
                    public void onAnimationEnd() {
                        if (cOUIPanelFragment.isAdded()) {
                            cOUIPanelFragment.onAbandon(Boolean.FALSE);
                            FragmentManager childFragmentManager2 = COUIBottomSheetDialogFragment.this.getChildFragmentManager();
                            childFragmentManager2.getClass();
                            BackStackRecord backStackRecord2 = new BackStackRecord(childFragmentManager2);
                            backStackRecord2.remove(cOUIPanelFragment);
                            backStackRecord2.commitInternal(true, true);
                        }
                    }
                });
            }
            ViewGroup viewGroup = this.mPanelContainer;
            if (viewGroup != null) {
                viewGroup.post(new Runnable() { // from class: com.coui.appcompat.panel.COUIBottomSheetDialogFragment.4
                    @Override // java.lang.Runnable
                    public void run() {
                        COUIBottomSheetDialogFragment.this.setCancelable(true);
                    }
                });
            }
        }
    }

    public void delPreferWidth() {
        this.mPreferWidth = -1;
        COUIBottomSheetDialog cOUIBottomSheetDialog = this.mBottomSheetDialog;
        if (cOUIBottomSheetDialog != null) {
            cOUIBottomSheetDialog.delPreferWidth();
        }
        Log.d(TAG, "delPreferWidth");
    }

    public void dismiss() {
        COUIBottomSheetDialog cOUIBottomSheetDialog = this.mBottomSheetDialog;
        if (cOUIBottomSheetDialog != null) {
            cOUIBottomSheetDialog.dismiss();
            if (this.mPreferWidth != -1) {
                this.mBottomSheetDialog.delPreferWidth();
                return;
            }
            return;
        }
        try {
            if (tryDismissWithAnimation(false)) {
                return;
            }
            dismissInternal(false, false, false);
        } catch (Exception e) {
            Log.e(TAG, e.getMessage(), e);
        }
    }

    public void doFeedbackAnimation() {
        COUIBottomSheetDialog cOUIBottomSheetDialog = this.mBottomSheetDialog;
        if (cOUIBottomSheetDialog != null) {
            cOUIBottomSheetDialog.doFeedbackAnimation();
        }
    }

    @Deprecated
    public long getAlphaAnimDuration() {
        return this.mAlphaAnimDuration;
    }

    public COUIBottomSheetDialog getBottomSheetDialog() {
        return this.mBottomSheetDialog;
    }

    public int getCurrentPanelHeight() {
        return this.mCurrentPanelHeight;
    }

    public boolean getIsHandlePanel() {
        return this.mIsHandlePanel;
    }

    public int getPeekHeight() {
        return this.mPeekHeight;
    }

    public boolean isFirstShowCollapsed() {
        return this.mFirstShowCollapsed;
    }

    public boolean isSkipCollapsed() {
        return this.mSkipCollapsed;
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) throws Resources.NotFoundException {
        super.onConfigurationChanged(configuration);
        if (this.mBottomSheetDialog == null || this.mCurrentPanelHeight == 0 || getContext() == null) {
            return;
        }
        this.mBottomSheetDialog.setHeight(Math.min(this.mCurrentPanelHeight, COUIPanelMultiWindowUtils.getPanelMaxHeight(getContext(), configuration)));
        this.mBottomSheetDialog.updateLayoutWhileConfigChange(configuration);
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        if (bundle != null) {
            this.mIsSavedInstanceState = true;
            this.mIsInTinyScreen = bundle.getBoolean(SAVE_IS_IN_TINY_SCREEN_PANEL_KEY, false);
            this.mIsDraggable = bundle.getBoolean(SAVE_DRAGGABLE_KEY, true);
            this.mPeekHeight = bundle.getInt(SAVE_PEEK_HEIGHT_KEY, 0);
            this.mSkipCollapsed = bundle.getBoolean(SAVE_SKIP_COLLAPSED_KEY, true);
            this.mFirstShowCollapsed = bundle.getBoolean(SAVE_FIRST_SHOW_COLLAPSED_KEY, false);
            this.mCanPullUp = bundle.getBoolean(SAVE_CAN_PULL_UP_KEY, true);
            this.mIsShowInMaxHeight = bundle.getBoolean(SAVE_SHOW_IN_MAX_HEIGHT_KEY, false);
            this.mBackgroundBlur = bundle.getBoolean(SAVE_BLUR_BACKGROUND_KEY, false);
            this.mAlwayBlur = bundle.getBoolean(SAVE_ALWAY_BLUR_KEY, false);
            this.mRegisterConfigurationChangeCallBack = bundle.getBoolean(SAVE_REGISTER_CONFIGURATION_KEY, true);
            this.mIsHandlePanel = bundle.getBoolean(SAVE_IS_HANDLE_PANEL_KEY, false);
            this.mHasSetPeekHeight = bundle.getBoolean(SAVE_HAS_SET_PEEK_HEIGHT_KEY, false);
            this.mHasSetSkipCollapsed = bundle.getBoolean(SAVE_HAS_SET_SKIP_COLLAPSED_KEY, false);
            this.mFrameRate = bundle.getBoolean(SAVE_FRAME_RATE_KEY, true);
            this.mCouiPanelEdgeToEdgeEnable = bundle.getBoolean(SAVE_PANEL_EDGE_TO_EDGE, false);
            this.mSupportExitBlockingAnimation = bundle.getBoolean(SAVE_SUPPORT_EXIT_BLOCKING_ANIMATION, false);
            this.mUseNormalSmoothCorner = bundle.getBoolean(SAVE_USE_NORMAL_SMOOTH_CORNER, false);
            this.mManualAppearanceLightNavigationBars = bundle.getBoolean(SAVE_MANUAL_APPEARANCE_LIGHT_NAVIGATION_BAR, false);
            this.mFollowHandFallbackVerticalEdgeWhenInsufficientSpace = bundle.getBoolean(SAVE_FOLLOW_HAND_FALLBACK_BOTTOM_CENTER_KEY, false);
            this.mFollowHandUseAnchorActualDisplayRect = bundle.getBoolean(SAVE_FOLLOW_HAND_USE_ANCHOR_ACTUAL_DISPLAY_RECT_KEY, false);
            this.mFollowHandPlacementAllowedFlags = bundle.getInt(SAVE_FOLLOW_HAND_PLACEMENT_ALLOWED_FLAGS_KEY, 15);
        }
        boolean z = COUINavigationBarUtil.isGestureNavigation(requireContext()) || UIUtil.isInFreeFormModeWindowMode(requireContext());
        this.mIsGestureNavigation = z;
        if (this.mIsHandlePanel) {
            if (!this.mHasSetPeekHeight) {
                if (z) {
                    this.mPeekHeight = getContext().getResources().getDimensionPixelOffset(R.dimen.coui_panel_default_peek_height_in_gesture);
                } else {
                    this.mPeekHeight = getContext().getResources().getDimensionPixelOffset(R.dimen.coui_panel_default_peek_height);
                }
            }
            if (!this.mHasSetSkipCollapsed) {
                this.mSkipCollapsed = false;
            }
        }
        if (getActivity() != null) {
            COUIBottomSheetDialog cOUIBottomSheetDialog = new COUIBottomSheetDialog(getActivity(), R.style.DefaultBottomSheetDialog, this.mPhysicsFrequency, this.mPhysicsDampingRatio);
            this.mBottomSheetDialog = cOUIBottomSheetDialog;
            View view = this.mAnchorView;
            if (view != null) {
                cOUIBottomSheetDialog.setAnchorView(view);
            }
            this.mBottomSheetDialog.setIsInTinyScreen(this.mIsInTinyScreen, this.mIsFullScreenInTinyScreen);
            this.mBottomSheetDialog.setDisableSubExpand(this.mDisableSubExpand);
            this.mBottomSheetDialog.setBottomSheetDialogAnimatorListener(this.mBottomSheetDialogAnimatorListener);
            this.mBottomSheetDialog.setShouldRegisterWindowInsetsListener(this.mShouldRegisterWindowInsetsListener);
            this.mBottomSheetDialog.setSkipStatusBarTransparentAndFont(this.mSkipStatusBarTransparentAndFont);
            this.mBottomSheetDialog.setShowInDialogFragment(true);
            this.mBottomSheetDialog.setPeekHeight(this.mPeekHeight);
            this.mBottomSheetDialog.setIsHandlePanel(this.mIsHandlePanel);
            this.mBottomSheetDialog.setSkipCollapsed(this.mSkipCollapsed);
            this.mBottomSheetDialog.setFirstShowCollapsed(this.mFirstShowCollapsed);
            this.mBottomSheetDialog.setCanPullUp(this.mCanPullUp);
            this.mBottomSheetDialog.setIsShowInMaxHeight(this.mIsShowInMaxHeight);
            if (this.mBackgroundBlur) {
                this.mBottomSheetDialog.setBlurryStateChangeListener(new COUIBackgroundBlurBuilder.OnBlurryStateChangeListener() { // from class: com.coui.appcompat.panel.COUIBottomSheetDialogFragment.1
                    @Override // com.coui.appcompat.uiutil.COUIBackgroundBlurBuilder.OnBlurryStateChangeListener
                    public void onBlurryStateChanged(boolean z2) {
                        if (COUIBottomSheetDialogFragment.this.mBluring != z2) {
                            COUIBottomSheetDialogFragment.this.mBluring = z2;
                        }
                        if (COUIBottomSheetDialogFragment.this.mCurrentPanelFragment != null) {
                            COUIBottomSheetDialogFragment.this.mCurrentPanelFragment.setIsBluring(z2);
                        }
                    }
                });
            }
            this.mBottomSheetDialog.setBackgroundBlur(this.mBackgroundBlur);
            this.mBottomSheetDialog.setFrameRate(this.mFrameRate);
            this.mBottomSheetDialog.setCouiPanelEdgeToEdgeEnable(this.mCouiPanelEdgeToEdgeEnable);
            this.mBottomSheetDialog.setSupportExitBlockingAnimation(this.mSupportExitBlockingAnimation);
            this.mBottomSheetDialog.setUseNormalSmoothCorner(this.mUseNormalSmoothCorner);
            if (this.mManualAppearanceLightNavigationBars) {
                this.mBottomSheetDialog.setNavigationBarIconFollowPanel();
            }
            this.mBottomSheetDialog.setRegisterConfigurationChangeCallBack(this.mRegisterConfigurationChangeCallBack);
            this.mBottomSheetDialog.setFollowHandVerticalEdgeWhenInsufficientSpace(this.mFollowHandFallbackVerticalEdgeWhenInsufficientSpace);
            this.mBottomSheetDialog.setFollowHandUseAnchorActualDisplayRect(this.mFollowHandUseAnchorActualDisplayRect);
            this.mBottomSheetDialog.setFollowHandPlacementAllowedFlags(this.mFollowHandPlacementAllowedFlags);
            this.mBottomSheetDialog.setHideDragViewHeight(this.mHideDragViewHeight);
            int i = this.mPreferWidth;
            if (i != -1) {
                this.mBottomSheetDialog.setPreferWidth(i);
            }
            initBottomSheetDialogSize();
            BottomSheetBehavior<FrameLayout> behavior = this.mBottomSheetDialog.getBehavior();
            this.mBehavior = behavior;
            behavior.setDraggable(this.mIsDraggable);
            BottomSheetBehavior<FrameLayout> bottomSheetBehavior = this.mBehavior;
            if (bottomSheetBehavior instanceof COUIBottomSheetBehavior) {
                ((COUIBottomSheetBehavior) bottomSheetBehavior).setGlobalDrag(this.mGlobalDrag);
            }
        }
        return this.mBottomSheetDialog;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        if (this.mIsShowInMaxHeight) {
            this.mDialogFragmentView = View.inflate(getActivity(), R.layout.coui_bottom_sheet_dialog_max_height, null);
        } else {
            this.mDialogFragmentView = View.inflate(getActivity(), R.layout.coui_bottom_sheet_dialog, null);
        }
        return this.mDialogFragmentView;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        COUIPanelFragment cOUIPanelFragment = this.mCurrentPanelFragment;
        if (cOUIPanelFragment != null) {
            cOUIPanelFragment.onAbandon(cOUIPanelFragment.getShowOnFirstPanel());
        }
        COUIBottomSheetDialog cOUIBottomSheetDialog = this.mBottomSheetDialog;
        if (cOUIBottomSheetDialog != null) {
            cOUIBottomSheetDialog.setOnKeyListener(null);
            this.mBottomSheetDialog.setOnBackInvokedLocalListener(null);
            this.mBottomSheetDialog.setOutSideViewTouchListener(null);
            OnDismissListener onDismissListener = this.mOnDismissListener;
            if (onDismissListener != null) {
                onDismissListener.onDismiss();
            }
        }
        BottomSheetBehavior<FrameLayout> bottomSheetBehavior = this.mBehavior;
        if (bottomSheetBehavior instanceof COUIBottomSheetBehavior) {
            ((COUIBottomSheetBehavior) bottomSheetBehavior).setPanelDragListener(null);
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putInt(SAVE_PANEL_HEIGHT_KEY, this.mPanelHeight);
        bundle.putInt(SAVE_PANEL_WIDTH_KEY, this.mPanelWidth);
        bundle.putBoolean(SAVE_DRAGGABLE_KEY, this.mIsDraggable);
        bundle.putInt(SAVE_PEEK_HEIGHT_KEY, this.mPeekHeight);
        bundle.putBoolean(SAVE_SKIP_COLLAPSED_KEY, this.mSkipCollapsed);
        bundle.putBoolean(SAVE_FIRST_SHOW_COLLAPSED_KEY, this.mFirstShowCollapsed);
        bundle.putBoolean(SAVE_CAN_PULL_UP_KEY, this.mCanPullUp);
        bundle.putBoolean(SAVE_SHOW_IN_MAX_HEIGHT_KEY, this.mIsShowInMaxHeight);
        bundle.putBoolean(SAVE_BLUR_BACKGROUND_KEY, this.mBackgroundBlur);
        bundle.putBoolean(SAVE_ALWAY_BLUR_KEY, this.mAlwayBlur);
        bundle.putBoolean(SAVE_IS_IN_TINY_SCREEN_PANEL_KEY, this.mIsInTinyScreen);
        bundle.putBoolean(SAVE_REGISTER_CONFIGURATION_KEY, this.mRegisterConfigurationChangeCallBack);
        bundle.putBoolean(SAVE_IS_HANDLE_PANEL_KEY, this.mIsHandlePanel);
        bundle.putBoolean(SAVE_HAS_SET_PEEK_HEIGHT_KEY, this.mHasSetPeekHeight);
        bundle.putBoolean(SAVE_HAS_SET_SKIP_COLLAPSED_KEY, this.mHasSetSkipCollapsed);
        bundle.putBoolean(SAVE_FRAME_RATE_KEY, this.mFrameRate);
        bundle.putBoolean(SAVE_PANEL_EDGE_TO_EDGE, this.mCouiPanelEdgeToEdgeEnable);
        bundle.putBoolean(SAVE_SUPPORT_EXIT_BLOCKING_ANIMATION, this.mSupportExitBlockingAnimation);
        bundle.putBoolean(SAVE_USE_NORMAL_SMOOTH_CORNER, this.mUseNormalSmoothCorner);
        bundle.putBoolean(SAVE_MANUAL_APPEARANCE_LIGHT_NAVIGATION_BAR, this.mManualAppearanceLightNavigationBars);
        bundle.putBoolean(SAVE_FOLLOW_HAND_FALLBACK_BOTTOM_CENTER_KEY, this.mFollowHandFallbackVerticalEdgeWhenInsufficientSpace);
        bundle.putBoolean(SAVE_FOLLOW_HAND_USE_ANCHOR_ACTUAL_DISPLAY_RECT_KEY, this.mFollowHandUseAnchorActualDisplayRect);
        bundle.putInt(SAVE_FOLLOW_HAND_PLACEMENT_ALLOWED_FLAGS_KEY, this.mFollowHandPlacementAllowedFlags);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        BottomSheetBehavior<FrameLayout> bottomSheetBehavior = this.mBehavior;
        if (bottomSheetBehavior instanceof COUIBottomSheetBehavior) {
            bottomSheetBehavior.addBottomSheetCallback(new BottomSheetBehavior.BottomSheetCallback() { // from class: com.coui.appcompat.panel.COUIBottomSheetDialogFragment.5
                @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
                public void onSlide(View view, float f) {
                }

                @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
                public void onStateChanged(View view, int i) {
                    if (i == 5) {
                        COUIBottomSheetDialogFragment.this.dismissAllowingStateLoss();
                    }
                    if (i == 2 && ((COUIBottomSheetBehavior) COUIBottomSheetDialogFragment.this.mBehavior).isCanHideKeyboard()) {
                        COUIBottomSheetDialogFragment cOUIBottomSheetDialogFragment = COUIBottomSheetDialogFragment.this;
                        cOUIBottomSheetDialogFragment.hideKeyboard(cOUIBottomSheetDialogFragment.mDialogFragmentView);
                    }
                }
            });
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        if (getActivity() != null) {
            this.mInputMethodManager = (InputMethodManager) getActivity().getSystemService("input_method");
        }
        ViewGroup viewGroup = (ViewGroup) this.mDialogFragmentView.findViewById(R.id.first_panel_container);
        this.mPanelContainer = viewGroup;
        if (viewGroup == null) {
            return;
        }
        if (bundle != null) {
            this.mIsSavedInstanceState = true;
            this.mPanelHeight = bundle.getInt(SAVE_PANEL_HEIGHT_KEY, 0);
            this.mPanelWidth = bundle.getInt(SAVE_PANEL_WIDTH_KEY, 0);
            initBottomSheetDialogSize();
        }
        initFragment();
    }

    public void replacePanelFragment(COUIPanelFragment cOUIPanelFragment) {
        if (cOUIPanelFragment == null || this.mPanelContainer == null) {
            return;
        }
        if (this.mBottomSheetDialog.getAdjustResizeHelper() != null) {
            this.mBottomSheetDialog.getAdjustResizeHelper().setIgnoreHideKeyboardAnim(true);
        }
        hideKeyboard(this.mDialogFragmentView);
        preShowPanel(cOUIPanelFragment);
    }

    @Deprecated
    public void setAlphaAnimDuration(long j) {
        this.mAlphaAnimDuration = j;
    }

    public void setAnchorView(View view) {
        this.mAnchorView = view;
        COUIBottomSheetDialog cOUIBottomSheetDialog = this.mBottomSheetDialog;
        if (cOUIBottomSheetDialog == null || view == null) {
            return;
        }
        cOUIBottomSheetDialog.setAnchorView(view);
    }

    public void setBlurBackground(boolean z, boolean z2) {
        this.mBackgroundBlur = z;
        this.mAlwayBlur = z2;
    }

    public void setBottomSheetDialogAnimatorListener(COUIBottomSheetDialog.BottomSheetDialogAnimatorListener bottomSheetDialogAnimatorListener) {
        this.mBottomSheetDialogAnimatorListener = bottomSheetDialogAnimatorListener;
    }

    public void setCanPullUp(boolean z) {
        this.mCanPullUp = z;
        COUIBottomSheetDialog cOUIBottomSheetDialog = this.mBottomSheetDialog;
        if (cOUIBottomSheetDialog != null) {
            cOUIBottomSheetDialog.setCanPullUp(z);
        }
    }

    public void setCouiPanelEdgeToEdgeEnable(boolean z) {
        this.mCouiPanelEdgeToEdgeEnable = z;
    }

    public void setCurrentPanelHeight(int i) {
        this.mCurrentPanelHeight = i;
    }

    public void setDisableSubExpand(boolean z) {
        this.mDisableSubExpand = z;
    }

    public void setDraggable(boolean z) {
        if (this.mIsDraggable != z) {
            this.mIsDraggable = z;
            BottomSheetBehavior<FrameLayout> bottomSheetBehavior = this.mBehavior;
            if (bottomSheetBehavior != null) {
                bottomSheetBehavior.setDraggable(z);
            }
        }
    }

    @Deprecated
    public void setExecuteNavColorAnimAfterDismiss(boolean z) {
        this.mIsExecuteNavColorAnimAfterDismiss = z;
        if (getDialog() instanceof COUIBottomSheetDialog) {
            ((COUIBottomSheetDialog) getDialog()).setExecuteNavColorAnimAfterDismiss(z);
        }
    }

    @Deprecated
    public void setFinalNavColorAfterDismiss(int i) {
        this.mFinalNavColorAfterDismiss = i;
        if (getDialog() instanceof COUIBottomSheetDialog) {
            ((COUIBottomSheetDialog) getDialog()).setFinalNavColorAfterDismiss(i);
        }
    }

    public void setFirstShowCollapsed(boolean z) {
        this.mFirstShowCollapsed = z;
    }

    public void setFollowHandPlacementAllowedFlags(int i) {
        this.mFollowHandPlacementAllowedFlags = i;
        COUIBottomSheetDialog cOUIBottomSheetDialog = this.mBottomSheetDialog;
        if (cOUIBottomSheetDialog != null) {
            cOUIBottomSheetDialog.setFollowHandPlacementAllowedFlags(i);
        }
    }

    public void setFollowHandUseAnchorActualDisplayRect(boolean z) {
        this.mFollowHandUseAnchorActualDisplayRect = z;
        COUIBottomSheetDialog cOUIBottomSheetDialog = this.mBottomSheetDialog;
        if (cOUIBottomSheetDialog != null) {
            cOUIBottomSheetDialog.setFollowHandUseAnchorActualDisplayRect(z);
        }
    }

    public void setFollowHandVerticalEdgeWhenInsufficientSpace(boolean z) {
        this.mFollowHandFallbackVerticalEdgeWhenInsufficientSpace = z;
        COUIBottomSheetDialog cOUIBottomSheetDialog = this.mBottomSheetDialog;
        if (cOUIBottomSheetDialog != null) {
            cOUIBottomSheetDialog.setFollowHandVerticalEdgeWhenInsufficientSpace(z);
        }
    }

    public void setFrameRate(boolean z) {
        this.mFrameRate = z;
    }

    public void setGlobalDrag(boolean z) {
        this.mGlobalDrag = z;
    }

    public void setHeight(int i) {
        this.mPanelHeight = i;
        if (this.mBottomSheetDialog != null) {
            initBottomSheetDialogSize();
        }
        if (this.mCurrentPanelFragment != null) {
            setUpViewHeight(this.mPanelContainer, this.mIsShowInMaxHeight);
        }
    }

    public void setHideDragViewHeight(int i) {
        this.mHideDragViewHeight = i;
        COUIBottomSheetDialog cOUIBottomSheetDialog = this.mBottomSheetDialog;
        if (cOUIBottomSheetDialog != null) {
            cOUIBottomSheetDialog.setHideDragViewHeight(i);
        }
    }

    public void setIsHandlePanel(boolean z) {
        this.mIsHandlePanel = z;
    }

    public void setIsInTinyScreen(boolean z, boolean z2) {
        this.mIsInTinyScreen = z;
        this.mIsFullScreenInTinyScreen = z2;
        if (z) {
            setIsShowInMaxHeight(true);
        }
    }

    public void setIsShowInMaxHeight(boolean z) {
        this.mIsShowInMaxHeight = z;
    }

    public void setMainPanelFragment(COUIPanelFragment cOUIPanelFragment) {
        this.mCurrentPanelFragment = cOUIPanelFragment;
        cOUIPanelFragment.setIsBluring(this.mBluring);
    }

    public void setNavigationBarIconFollowPanel() {
        this.mManualAppearanceLightNavigationBars = true;
        COUIBottomSheetDialog cOUIBottomSheetDialog = this.mBottomSheetDialog;
        if (cOUIBottomSheetDialog != null) {
            cOUIBottomSheetDialog.setNavigationBarIconFollowPanel();
        }
    }

    public void setOnDismissListener(OnDismissListener onDismissListener) {
        this.mOnDismissListener = onDismissListener;
    }

    public void setPanelFragment(final COUIPanelFragment cOUIPanelFragment, Boolean bool) {
        this.mCurrentPanelFragment = cOUIPanelFragment;
        cOUIPanelFragment.setIsBluring(this.mBluring);
        COUIBottomSheetDialog cOUIBottomSheetDialog = this.mBottomSheetDialog;
        if (cOUIBottomSheetDialog != null) {
            cOUIBottomSheetDialog.setDragableLinearLayout(this.mCurrentPanelFragment.getDraggableLinearLayout(), true);
        }
        ViewGroup viewGroup = this.mPanelContainer;
        if (viewGroup != null) {
            viewGroup.post(new Runnable() { // from class: com.coui.appcompat.panel.COUIBottomSheetDialogFragment.6
                @Override // java.lang.Runnable
                public void run() {
                    COUIBottomSheetDialogFragment cOUIBottomSheetDialogFragment = COUIBottomSheetDialogFragment.this;
                    cOUIBottomSheetDialogFragment.mCurrentPanelHeight = cOUIBottomSheetDialogFragment.getFragmentHeight(cOUIPanelFragment);
                }
            });
            setUpViewHeight(this.mPanelContainer, this.mIsShowInMaxHeight);
        }
    }

    public void setPeekHeight(int i) {
        this.mPeekHeight = i;
        this.mHasSetPeekHeight = true;
    }

    public void setPreferWidth(int i) {
        this.mPreferWidth = i;
        Fragment$5$$ExternalSyntheticOutline0.m(this.mPreferWidth, TAG, new StringBuilder("setPreferWidth =："));
    }

    public void setShouldRegisterWindowInsetsListener(boolean z) {
        this.mShouldRegisterWindowInsetsListener = z;
    }

    public void setSkipCollapsed(boolean z) {
        this.mSkipCollapsed = z;
        this.mHasSetSkipCollapsed = true;
    }

    public void setSkipStatusBarTransparentAndFont(boolean z) {
        this.mSkipStatusBarTransparentAndFont = z;
        COUIBottomSheetDialog cOUIBottomSheetDialog = this.mBottomSheetDialog;
        if (cOUIBottomSheetDialog != null) {
            cOUIBottomSheetDialog.setSkipStatusBarTransparentAndFont(z);
        }
    }

    public void setSupportExitBlockingAnimation(boolean z) {
        if (this.mSupportExitBlockingAnimation != z) {
            this.mSupportExitBlockingAnimation = z;
            COUIBottomSheetDialog cOUIBottomSheetDialog = this.mBottomSheetDialog;
            if (cOUIBottomSheetDialog != null) {
                cOUIBottomSheetDialog.setSupportExitBlockingAnimation(z);
            }
        }
    }

    public void setUseNormalSmoothCorner(boolean z) {
        this.mUseNormalSmoothCorner = z;
    }

    public void setWidth(int i) {
        this.mPanelWidth = i;
        if (this.mBottomSheetDialog != null) {
            initBottomSheetDialogSize();
        }
    }

    public void show(FragmentManager fragmentManager, String str, View view) {
        COUIBottomSheetDialog cOUIBottomSheetDialog;
        if (isAdded()) {
            return;
        }
        int i = this.mPreferWidth;
        if (i != -1 && (cOUIBottomSheetDialog = this.mBottomSheetDialog) != null) {
            cOUIBottomSheetDialog.setPreferWidth(i);
        }
        if (this.mCurrentPanelFragment == null) {
            this.mCurrentPanelFragment = new COUIPanelFragment();
        }
        this.mCurrentPanelFragment.setIsBluring(this.mBluring);
        this.mCurrentPanelFragment.setIsInTinyScreen(this.mIsInTinyScreen);
        this.mAnchorView = view;
        super.show(fragmentManager, str);
    }

    public boolean updateFollowHandPanelLocation() {
        COUIBottomSheetDialog cOUIBottomSheetDialog = this.mBottomSheetDialog;
        if (cOUIBottomSheetDialog == null) {
            return false;
        }
        return cOUIBottomSheetDialog.updateFollowHandPanelLocation();
    }

    public void setBlurBackground(boolean z) {
        this.mBackgroundBlur = z;
    }

    public void dismiss(boolean z) {
        COUIBottomSheetDialog cOUIBottomSheetDialog = this.mBottomSheetDialog;
        if (cOUIBottomSheetDialog != null) {
            cOUIBottomSheetDialog.dismiss(z);
            if (this.mPreferWidth != -1) {
                this.mBottomSheetDialog.delPreferWidth();
                return;
            }
            return;
        }
        try {
            if (tryDismissWithAnimation(false)) {
                return;
            }
            dismissInternal(false, false, false);
        } catch (Exception e) {
            Log.e(TAG, e.getMessage(), e);
        }
    }

    @Override // androidx.fragment.app.DialogFragment
    public void show(FragmentManager fragmentManager, String str) {
        show(fragmentManager, str, null);
    }

    public COUIBottomSheetDialogFragment(float f, float f2) {
        this.mAlphaAnimDuration = 100L;
        this.mIsSavedInstanceState = false;
        this.mPeekHeight = 0;
        this.mSkipCollapsed = true;
        this.mFirstShowCollapsed = false;
        this.mIsDraggable = true;
        this.mCanPullUp = true;
        this.mIsShowInMaxHeight = false;
        this.mBackgroundBlur = false;
        this.mAlwayBlur = false;
        this.mBluring = false;
        this.mRegisterConfigurationChangeCallBack = true;
        this.mAnchorView = null;
        this.mFollowHandPlacementAllowedFlags = 15;
        this.mBottomSheetDialogAnimatorListener = null;
        this.mDisableSubExpand = false;
        this.mShouldRegisterWindowInsetsListener = true;
        this.mSkipStatusBarTransparentAndFont = false;
        this.mPreferWidth = -1;
        this.mHasSetPeekHeight = false;
        this.mHasSetSkipCollapsed = false;
        this.mIsHandlePanel = false;
        this.mHideDragViewHeight = 0;
        this.mFrameRate = true;
        this.mManualAppearanceLightNavigationBars = false;
        this.mPhysicsFrequency = f;
        this.mPhysicsDampingRatio = f2;
    }
}
