package com.oplus.flashback.manager.panel;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Message;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.PathInterpolator;
import android.widget.LinearLayout;
import com.oplus.flashback.animation.FlashPhysicalAnimator;
import com.oplus.flashback.animation.FlashViewAnimatorHelper;
import com.oplus.flashback.manager.panel.FlashViewsWindowManager;
import com.oplus.flashback.utils.FlashViewUtil;
import com.oplus.flashback.utils.LogUtils;
import com.oplus.flashback.view.widget.FlashMoveTopPopup;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public class FlashViewPanelLayout extends LinearLayout {
    public final Rect mArrowRect;
    public View mArrowView;
    public float mDownRawX;
    public float mDownRawY;
    public float mDownX;
    public float mDownY;
    public boolean mSwiping;
    public boolean mTouchInArrowRect;
    public final int mTouchSlop;
    public FlashViewsWindowManager mViewManager;

    public FlashViewPanelLayout(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.mArrowRect = new Rect();
        this.mSwiping = false;
        this.mTouchSlop = ViewConfiguration.get(context).getScaledTouchSlop();
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x000f, code lost:
    
        if (r0 != 3) goto L144;
     */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onInterceptTouchEvent(android.view.MotionEvent r12) {
        /*
            Method dump skipped, instructions count: 638
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.flashback.manager.panel.FlashViewPanelLayout.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        View panelArrowLayout = this.mViewManager.getPanelArrowLayout();
        this.mArrowView = panelArrowLayout;
        if (panelArrowLayout == null || panelArrowLayout.getVisibility() != 0) {
            return;
        }
        this.mArrowRect.set(this.mArrowView.getLeft(), this.mArrowView.getTop(), this.mArrowView.getRight(), this.mArrowView.getBottom());
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        FlashViewsWindowManager flashViewsWindowManager;
        FlashViewsWindowManager flashViewsWindowManager2;
        FlashPhysicalAnimator flashPhysicalAnimator;
        if (!this.mTouchInArrowRect && (flashPhysicalAnimator = this.mViewManager.mFlashPhysicalAnimator) != null) {
            flashPhysicalAnimator.processMotionEvent(motionEvent);
        }
        int action = motionEvent.getAction();
        if (action != 1) {
            if (action != 2) {
                if (action != 3) {
                    if (action == 4) {
                        if (LogUtils.DEBUG_ALL || LogUtils.DEBUG_VIEW_CLICK) {
                            LogUtils.d("FlashViewPanelLayout", "outside event");
                        }
                        FlashViewsWindowManager flashViewsWindowManager3 = this.mViewManager;
                        if (flashViewsWindowManager3 != null && !this.mSwiping) {
                            flashViewsWindowManager3.collapsePanelView();
                            return true;
                        }
                    }
                }
            } else if (!this.mTouchInArrowRect && (flashViewsWindowManager2 = this.mViewManager) != null) {
                int rawX = (int) motionEvent.getRawX();
                motionEvent.getRawY();
                if (!flashViewsWindowManager2.isResourceReleased() && flashViewsWindowManager2.mLayoutParams != null && flashViewsWindowManager2.mPanelView != null) {
                    FlashMoveTopPopup flashMoveTopPopup = flashViewsWindowManager2.mFlashMoveTopPopup;
                    if (flashMoveTopPopup != null && flashMoveTopPopup.isShowing()) {
                        flashViewsWindowManager2.mFlashMoveTopPopup.dismiss();
                    }
                    int iDipToPixel = FlashViewUtil.dipToPixel(40, flashViewsWindowManager2.mContext);
                    Point realSize = FlashViewUtil.getRealSize(flashViewsWindowManager2.mContext);
                    if (rawX < iDipToPixel || rawX > realSize.x - iDipToPixel) {
                        if (!flashViewsWindowManager2.isMoveToEdge) {
                            flashViewsWindowManager2.isMoveToEdge = true;
                            flashViewsWindowManager2.mHandler.sendEmptyMessageDelayed(10006, 0L);
                        }
                    } else if (flashViewsWindowManager2.isMoveToEdge) {
                        flashViewsWindowManager2.isMoveToEdge = false;
                        if (flashViewsWindowManager2.mHandler.hasMessages(10006)) {
                            flashViewsWindowManager2.mHandler.removeMessages(10006);
                        }
                        if (flashViewsWindowManager2.isDelayRemoved) {
                            FlashViewsWindowManager flashViewsWindowManager4 = flashViewsWindowManager2.mDragViewHelper.mFlashViewsWindowManager;
                            StackContainerLayout stackContainerLayout = flashViewsWindowManager4.getStackContainerLayout();
                            if (stackContainerLayout != null) {
                                stackContainerLayout.getFadeImageLayout().showFadeView(flashViewsWindowManager4.getRecyclerViewList().size());
                            }
                            flashViewsWindowManager2.mAnimationHelper.updateAlphaWithAnim(0.6f, 1.0f);
                            flashViewsWindowManager2.isDelayRemoved = false;
                            return true;
                        }
                    }
                }
            }
            return true;
        }
        if (!this.mTouchInArrowRect && (flashViewsWindowManager = this.mViewManager) != null) {
            int rawX2 = (int) motionEvent.getRawX();
            motionEvent.getRawY();
            if (!flashViewsWindowManager.isResourceReleased()) {
                if (flashViewsWindowManager.isMoveToEdge && flashViewsWindowManager.isDelayRemoved) {
                    flashViewsWindowManager.isMoveToEdge = false;
                    flashViewsWindowManager.isDelayRemoved = false;
                    int i = FlashViewUtil.getRealSize(flashViewsWindowManager.mContext).x;
                    if (rawX2 < i / 2) {
                        i = -flashViewsWindowManager.mPanelLayout.getMeasuredWidth();
                    }
                    float f = i;
                    flashViewsWindowManager.mDragViewHelper.hideDragView();
                    FlashViewAnimatorHelper flashViewAnimatorHelper = flashViewsWindowManager.mAnimationHelper;
                    FlashViewsWindowManager.AnonymousClass2 anonymousClass2 = new FlashViewsWindowManager.AnonymousClass2();
                    anonymousClass2.this$0 = flashViewsWindowManager;
                    VarHandle.storeStoreFence();
                    float translationX = flashViewsWindowManager.mPanelView.getTranslationX();
                    if (flashViewAnimatorHelper.mPanelView != null) {
                        ValueAnimator valueAnimator = flashViewAnimatorHelper.mAlphaAnim;
                        if (valueAnimator != null && valueAnimator.isRunning()) {
                            flashViewAnimatorHelper.mAlphaAnim.cancel();
                        }
                        float alpha = flashViewAnimatorHelper.mPanelView.getAlpha();
                        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        flashViewAnimatorHelper.mRemoveAnim = valueAnimatorOfFloat;
                        FlashViewAnimatorHelper.AnonymousClass4 anonymousClass4 = new FlashViewAnimatorHelper.AnonymousClass4();
                        anonymousClass4.this$0 = flashViewAnimatorHelper;
                        anonymousClass4.val$startAlpha = alpha;
                        anonymousClass4.val$startX = translationX;
                        anonymousClass4.val$endX = f;
                        VarHandle.storeStoreFence();
                        valueAnimatorOfFloat.addUpdateListener(anonymousClass4);
                        flashViewAnimatorHelper.mRemoveAnim.addListener(new AnimatorListenerAdapter() { // from class: com.oplus.flashback.animation.FlashViewAnimatorHelper.5
                            public AnonymousClass5() {
                            }

                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public final void onAnimationCancel(Animator animator) {
                                FlashViewsWindowManager flashViewsWindowManager5 = anonymousClass2.this$0;
                                flashViewsWindowManager5.mLastPanelViewPosition = null;
                                Message messageObtain = Message.obtain();
                                messageObtain.what = 10002;
                                messageObtain.arg1 = 1;
                                flashViewsWindowManager5.mHandler.sendMessage(messageObtain);
                            }

                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public final void onAnimationEnd(Animator animator) {
                                FlashViewsWindowManager flashViewsWindowManager5 = anonymousClass2.this$0;
                                flashViewsWindowManager5.mLastPanelViewPosition = null;
                                Message messageObtain = Message.obtain();
                                messageObtain.what = 10002;
                                messageObtain.arg1 = 1;
                                flashViewsWindowManager5.mHandler.sendMessage(messageObtain);
                            }

                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public final void onAnimationStart(Animator animator) {
                                anonymousClass2.this$0.mWindowExitAnimationRunning = true;
                            }
                        });
                        flashViewAnimatorHelper.mRemoveAnim.setDuration(260L);
                        flashViewAnimatorHelper.mRemoveAnim.setInterpolator(new PathInterpolator(0.33f, 0.0f, 0.67f, 1.0f));
                        flashViewAnimatorHelper.mRemoveAnim.start();
                    }
                } else if (flashViewsWindowManager.mHandler.hasMessages(10006)) {
                    flashViewsWindowManager.mHandler.removeMessages(10006);
                }
            }
        }
        this.mTouchInArrowRect = false;
        return true;
    }

    public void setViewManager(FlashViewsWindowManager flashViewsWindowManager) {
        this.mViewManager = flashViewsWindowManager;
    }

    public FlashViewPanelLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public FlashViewPanelLayout(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0);
    }

    public FlashViewPanelLayout(Context context) {
        this(context, null);
    }
}
