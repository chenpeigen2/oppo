package com.oplus.systemui.keyguard.wallpaper.pictorial.slider;

import android.animation.ArgbEvaluator;
import android.content.ContentResolver;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0;
import androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat;
import com.android.internal.widget.ViewPager;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.KeyguardUpdateMonitorCallback;
import com.android.keyguard.OplusKeyguardDependencyEx;
import com.android.keyguard.OplusLockIconView;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.keyguard.OplusLockIconViewControllerEx;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.Dependency;
import com.android.systemui.DependencyEx;
import com.android.systemui.R;
import com.android.systemui.keyguard.OplusKeyguardViewMediatorEx;
import com.android.systemui.keyguard.ScreenLifecycle;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.shade.NotificationPanelView;
import com.android.systemui.shade.NotificationPanelViewController;
import com.android.systemui.shade.NotificationPanelViewController$$ExternalSyntheticLambda3;
import com.android.systemui.shade.NotificationShadeWindowView;
import com.android.systemui.statusbar.StatusBarStateControllerImpl;
import com.android.systemui.statusbar.SysuiStatusBarStateController;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout;
import com.android.systemui.statusbar.phone.CentralSurfacesImpl;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.oplus.flexibletask.animation.SurfaceAnimValueHolder;
import com.oplus.keyguard.utils.KeyguardUtils;
import com.oplus.systemui.aod.aodclock.constant.AodData;
import com.oplus.systemui.keyguard.view.CustomOplusKeyguardStyleClock;
import com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialFunctionContainer;
import com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialMediator;
import com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialPreloadView;
import com.oplus.systemui.keyguard.wallpaper.uiengine.KeyguardEngineContainer;
import com.oplus.systemui.keyguard.watcher.PictorialStateWatcher;
import com.oplus.systemui.scene.OplusSceneModeObserver;
import com.oplus.systemui.statusbar.widget.SysuiLifecycle;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.observer.ChildrenModeObserver;
import com.oplusos.systemui.common.util.BrandUtils;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class KeyguardSliderLayout extends ViewPager implements PictorialStateWatcher.Observer, ConfigurationController.ConfigurationListener {
    public static final /* synthetic */ int $r8$clinit = 0;
    public final ContentResolver mContentResolver;
    public int mCurOffset;
    public final int mGlanceDark;
    public final KeyguardSliderLayout$$ExternalSyntheticLambda1 mHideSliderLayoutRunnable;
    public boolean mIgnoreSetAlphaOnConfigChanged;
    public float mInitialTouchX;
    public float mInitialTouchY;
    public boolean mIsInSleep;
    public boolean mIsObserverRegistered;
    public boolean mIsPointUp;
    public boolean mIsTouchMoving;
    public KeyguardEngineContainer mKeyguardEngineContainer;
    public final KeyguardSliderAdapter mKeyguardSliderAdapter;
    public int mLastLiveClockRemirrorOffsetPixels;
    public OplusLockIconView mLockIconContainer;
    public boolean mMainPagerSelected;
    public PictorialFunctionContainer mMainSliderPager;
    public int mMainSliderPagerIndex;
    public NotificationPanelView mNotificationPanelView;
    public NotificationStackScrollLayout.OnEmptySpaceClickListener mOnEmptySpaceClickListener;
    public final AnonymousClass3 mOnPageChangeListener;
    public final KeyguardSliderLayout$$ExternalSyntheticLambda3 mOnTipsListener;
    public OplusKeyguardViewMediatorEx mOplusKeyguardViewMediatorEx;
    public OplusLockIconViewControllerEx mOplusLockIconViewController;
    public View mPictorialDynamicView;
    public PictorialMediator mPictorialMediator;
    public PictorialPreloadView mPictorialPreloadViewOnLeft;
    public PictorialPreloadView mPictorialPreloadViewOnRight;
    public boolean mQsExpand;
    public View mQsFrame;
    public final KeyguardSliderLayout$$ExternalSyntheticLambda1 mReloadKeyguardSlideLayoutRunnable;
    public boolean mReseting;
    public boolean mRestoreSlideAlpha;
    public int mScreenHeight;
    public int mScreenWidth;
    public int mSelectPage;
    public float mSlideContentOffset;
    public final List mSlidePagers;
    public boolean mSliding;
    public NotificationStackScrollLayout mStackScrollLayout;
    public final AnonymousClass1 mStateListener;
    public final int mStatusBarHeight;
    public int mStatusBarState;
    public CustomOplusKeyguardStyleClock mStyleClock;
    public boolean mTouchIsClick;
    public final int mTouchSlop;
    public final KeyguardSliderPageTransformer mTransformer;
    public KeyguardUpdateMonitor mUpdateMonitor;
    public final KeyguardUpdateMonitorCallback mUpdateMonitorCallback;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyguard.wallpaper.pictorial.slider.KeyguardSliderLayout$1, reason: invalid class name */
    public final class AnonymousClass1 implements StatusBarStateController.StateListener {
        public /* synthetic */ KeyguardSliderLayout this$0;

        @Override // com.android.systemui.plugins.statusbar.StatusBarStateController.StateListener
        public final void onStateChanged(int i) {
            this.this$0.mStatusBarState = i;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyguard.wallpaper.pictorial.slider.KeyguardSliderLayout$2, reason: invalid class name */
    public final class AnonymousClass2 extends KeyguardUpdateMonitorCallback {
        public /* synthetic */ KeyguardSliderLayout this$0;

        @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
        public final void onDeviceProvisioned() {
            this.this$0.updateSliderPagers(2);
        }

        @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
        public final void onKeyguardOccludeChange(boolean z, boolean z2) {
            OplusLockIconView$$ExternalSyntheticOutline0.m5137m("onKeyguardOccludeChange occluded= ", "KeyguardSliderLayout", z);
            KeyguardSliderLayout keyguardSliderLayout = this.this$0;
            if ((keyguardSliderLayout.mMainPagerSelected && keyguardSliderLayout.mCurOffset == 0) || z) {
                return;
            }
            keyguardSliderLayout.resetPosition();
        }

        @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
        public final void onKeyguardVisibilityChanged(boolean z) {
            KeyguardSliderLayout keyguardSliderLayout = this.this$0;
            if (z) {
                keyguardSliderLayout.removeCallbacks(keyguardSliderLayout.mHideSliderLayoutRunnable);
                keyguardSliderLayout.setVisibility(0);
                keyguardSliderLayout.mMainPagerSelected = true;
                ((ArrayList) keyguardSliderLayout.mSlidePagers).forEach(new KeyguardSliderLayout$$ExternalSyntheticLambda7(1));
                return;
            }
            keyguardSliderLayout.resetPosition();
            if (keyguardSliderLayout.mUpdateMonitor == null || keyguardSliderLayout.mPictorialMediator == null) {
                return;
            }
            if (!keyguardSliderLayout.mSlidePagers.isEmpty()) {
                keyguardSliderLayout.postDelayed(keyguardSliderLayout.mHideSliderLayoutRunnable, 80L);
                return;
            }
            boolean z2 = (keyguardSliderLayout.isKeyguardPictorialEnable() && keyguardSliderLayout.mPictorialMediator.isLeftSwipeDisplaySwitchOn()) || keyguardSliderLayout.mPictorialMediator.isMainSwitchOffAndCanLeftSwipe();
            KeyguardUpdateMonitor keyguardUpdateMonitor = keyguardSliderLayout.mUpdateMonitor;
            if (keyguardUpdateMonitor.mDeviceProvisioned) {
                if (keyguardUpdateMonitor.mUserManager.isUserUnlocked(KeyguardUpdateMonitor.getCurrentUser()) && z2) {
                    KgdLogUtil.i("KeyguardSliderLayout", "check pictorial connect!");
                    keyguardSliderLayout.removeCallbacks(keyguardSliderLayout.mReloadKeyguardSlideLayoutRunnable);
                    keyguardSliderLayout.postDelayed(keyguardSliderLayout.mReloadKeyguardSlideLayoutRunnable, 500L);
                }
            }
        }

        @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
        public final void onStartedGoingToSleep(int i) {
            KeyguardSliderLayout keyguardSliderLayout = this.this$0;
            keyguardSliderLayout.mIsInSleep = true;
            keyguardSliderLayout.mIsTouchMoving = false;
            if (!keyguardSliderLayout.mMainPagerSelected || keyguardSliderLayout.mCurOffset != 0) {
                keyguardSliderLayout.resetPosition();
            }
            keyguardSliderLayout.mMainPagerSelected = true;
        }

        @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
        public final void onStartedWakingUp() {
            this.this$0.mIsInSleep = false;
        }

        @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
        public final void onUserSwitchComplete(int i) {
            this.this$0.updateSliderPagers(4);
        }

        @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
        public final void onUserUnlocked() {
            KeyguardSliderLayout keyguardSliderLayout = this.this$0;
            keyguardSliderLayout.removeCallbacks(keyguardSliderLayout.mReloadKeyguardSlideLayoutRunnable);
            boolean zIsNeedDelayUnlock$1 = keyguardSliderLayout.mPictorialMediator.isNeedDelayUnlock$1();
            KeyguardSliderLayout$$ExternalSyntheticLambda1 keyguardSliderLayout$$ExternalSyntheticLambda1 = keyguardSliderLayout.mReloadKeyguardSlideLayoutRunnable;
            if (zIsNeedDelayUnlock$1) {
                keyguardSliderLayout.postDelayed(keyguardSliderLayout$$ExternalSyntheticLambda1, 2000L);
            } else {
                keyguardSliderLayout.postDelayed(keyguardSliderLayout$$ExternalSyntheticLambda1, 500L);
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyguard.wallpaper.pictorial.slider.KeyguardSliderLayout$3, reason: invalid class name */
    public final class AnonymousClass3 implements ViewPager.OnPageChangeListener {
        public /* synthetic */ KeyguardSliderLayout this$0;

        public final void onPageScrollStateChanged(int i) {
            if (LogUtil.getNormalDebug()) {
                KgdLogUtil.d("KeyguardSliderLayout", "onPageScrollStateChanged:" + i);
            }
            List list = this.this$0.mSlidePagers;
            KeyguardSliderLayout$3$$ExternalSyntheticLambda0 keyguardSliderLayout$3$$ExternalSyntheticLambda0 = new KeyguardSliderLayout$3$$ExternalSyntheticLambda0();
            keyguardSliderLayout$3$$ExternalSyntheticLambda0.f$0 = i;
            VarHandle.storeStoreFence();
            ((ArrayList) list).forEach(keyguardSliderLayout$3$$ExternalSyntheticLambda0);
            this.this$0.mSliding = i == 1 || i == 2;
            if (i == 1) {
                ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusKeyguardBottomAreaController().onSliderPageDragStarted();
            }
            if (i == 0) {
                KeyguardSliderLayout keyguardSliderLayout = this.this$0;
                if (keyguardSliderLayout.mMainPagerSelected && keyguardSliderLayout.mMainSliderPager != null && keyguardSliderLayout.isKeyguardContentHorizontallyOffset()) {
                    KgdLogUtil.i("KeyguardSliderLayout", "onPageScrollStateChanged IDLE with offset, reset position");
                    KeyguardSliderLayout keyguardSliderLayout2 = this.this$0;
                    keyguardSliderLayout2.pageScrolled(keyguardSliderLayout2.mMainSliderPager, 0.0f, 0);
                }
            }
        }

        public final void onPageScrolled(int i, float f, int i2) {
        }

        public final void onPageSelected(int i) {
            KeyguardSliderLayout keyguardSliderLayout = this.this$0;
            List list = keyguardSliderLayout.mSlidePagers;
            IKeyguardSliderPager iKeyguardSliderPager = (list == null || list.isEmpty()) ? null : (IKeyguardSliderPager) ((ArrayList) keyguardSliderLayout.mSlidePagers).get(i);
            if (iKeyguardSliderPager != null) {
                iKeyguardSliderPager.onPageSelected(true);
                for (IKeyguardSliderPager iKeyguardSliderPager2 : this.this$0.mSlidePagers) {
                    if (iKeyguardSliderPager2 != iKeyguardSliderPager) {
                        iKeyguardSliderPager2.onPageSelected(false);
                    }
                }
                this.this$0.mMainPagerSelected = iKeyguardSliderPager.pagerType() == 102;
            }
            this.this$0.mSelectPage = i;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class KeyguardSliderPageTransformer implements ViewPager.PageTransformer {
        public /* synthetic */ KeyguardSliderLayout this$0;

        public final void transformPage(View view, float f) {
            if (view != null && view.getVisibility() == 0) {
                int width = view.getWidth();
                boolean z = view instanceof PictorialFunctionContainer;
                KeyguardSliderLayout keyguardSliderLayout = this.this$0;
                if (z) {
                    KeyguardUpdateMonitor keyguardUpdateMonitor = keyguardSliderLayout.mUpdateMonitor;
                    if ((keyguardUpdateMonitor == null || keyguardUpdateMonitor.isKeyguardVisible$1()) && !keyguardSliderLayout.mIsInSleep) {
                        KeyguardSliderLayout keyguardSliderLayout2 = this.this$0;
                        keyguardSliderLayout2.pageScrolled(keyguardSliderLayout2.mMainSliderPager, f, (int) (width * f));
                        return;
                    } else {
                        KeyguardSliderLayout keyguardSliderLayout3 = this.this$0;
                        keyguardSliderLayout3.pageScrolled(keyguardSliderLayout3.mMainSliderPager, 0.0f, 0);
                        return;
                    }
                }
                if (view == keyguardSliderLayout.mPictorialPreloadViewOnLeft) {
                    KeyguardUtils.Companion.getClass();
                    if (KeyguardUtils.Companion.isFloatEqual(1.0f, f)) {
                        f = -1.0f;
                    }
                    transformView(f, view);
                    KeyguardSliderLayout keyguardSliderLayout4 = this.this$0;
                    keyguardSliderLayout4.pageScrolled(keyguardSliderLayout4.mPictorialPreloadViewOnLeft, f, (int) (width * f));
                    return;
                }
                if (view == keyguardSliderLayout.mPictorialPreloadViewOnRight) {
                    KeyguardUtils.Companion.getClass();
                    if (KeyguardUtils.Companion.isFloatEqual(-1.0f, f)) {
                        f = 1.0f;
                    }
                    transformView(f, view);
                    KeyguardSliderLayout keyguardSliderLayout5 = this.this$0;
                    keyguardSliderLayout5.pageScrolled(keyguardSliderLayout5.mPictorialPreloadViewOnRight, f, (int) (width * f));
                }
            }
        }

        public final void transformView(float f, View view) {
            int measuredWidth = view instanceof PictorialPreloadView ? this.this$0.mScreenWidth : view.getMeasuredWidth();
            if (Math.abs(f) <= 1.0f) {
                view.setTranslationX(((measuredWidth * 0.20000005f) / 2.0f) * f);
                float fAbs = ((1.0f - Math.abs(f)) * (-0.20000005f)) + 1.2f;
                view.setScaleX(fAbs);
                view.setScaleY(fAbs);
            }
        }
    }

    public KeyguardSliderLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mIgnoreSetAlphaOnConfigChanged = false;
        this.mSlideContentOffset = 0.0f;
        this.mRestoreSlideAlpha = false;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mStateListener = anonymousClass1;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        this.mUpdateMonitorCallback = anonymousClass2;
        this.mSlidePagers = new ArrayList();
        this.mReseting = false;
        this.mLastLiveClockRemirrorOffsetPixels = Integer.MIN_VALUE;
        AnonymousClass3 anonymousClass3 = new AnonymousClass3();
        anonymousClass3.this$0 = this;
        VarHandle.storeStoreFence();
        this.mOnPageChangeListener = anonymousClass3;
        KeyguardSliderLayout$$ExternalSyntheticLambda1 keyguardSliderLayout$$ExternalSyntheticLambda1 = new KeyguardSliderLayout$$ExternalSyntheticLambda1(0);
        keyguardSliderLayout$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        this.mHideSliderLayoutRunnable = keyguardSliderLayout$$ExternalSyntheticLambda1;
        KeyguardSliderLayout$$ExternalSyntheticLambda1 keyguardSliderLayout$$ExternalSyntheticLambda12 = new KeyguardSliderLayout$$ExternalSyntheticLambda1(1);
        keyguardSliderLayout$$ExternalSyntheticLambda12.f$0 = this;
        VarHandle.storeStoreFence();
        this.mReloadKeyguardSlideLayoutRunnable = keyguardSliderLayout$$ExternalSyntheticLambda12;
        KeyguardSliderLayout$$ExternalSyntheticLambda3 keyguardSliderLayout$$ExternalSyntheticLambda3 = new KeyguardSliderLayout$$ExternalSyntheticLambda3();
        keyguardSliderLayout$$ExternalSyntheticLambda3.f$0 = this;
        VarHandle.storeStoreFence();
        this.mOnTipsListener = keyguardSliderLayout$$ExternalSyntheticLambda3;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.mGlanceDark = context.getColor(R.color.glance_dark);
        this.mTouchSlop = viewConfiguration.getScaledTouchSlop();
        this.mContentResolver = context.getContentResolver();
        FeatureOption.INSTANCE.getClass();
        int[] defaultScreenSize = (FeatureOption.isFoldDevice() && FeatureOption.isFoldRemapDisabled()) ? KeyguardUtils.Companion.getKeyguardUtils(context).getDefaultScreenSize() : KeyguardUtils.Companion.getKeyguardUtils(context).getRealScreenSize();
        int i = defaultScreenSize[0];
        int i2 = defaultScreenSize[1];
        if (!FeatureOption.isLargeScreenFolding()) {
            this.mScreenWidth = Math.min(i, i2);
            this.mScreenHeight = Math.max(i, i2);
        } else if (FeatureOption.isWhiteSwanFoldDevice()) {
            this.mScreenWidth = i;
            this.mScreenHeight = i2;
        } else {
            int[] iArrNormalizeRealSizeToOrientation = normalizeRealSizeToOrientation(i, i2, context.getResources().getConfiguration().orientation);
            this.mScreenWidth = iArrNormalizeRealSizeToOrientation[0];
            this.mScreenHeight = iArrNormalizeRealSizeToOrientation[1];
        }
        this.mStatusBarHeight = getResources().getDimensionPixelOffset(17105798);
        KeyguardSliderAdapter keyguardSliderAdapter = new KeyguardSliderAdapter();
        keyguardSliderAdapter.mPagers = new ArrayList();
        this.mKeyguardSliderAdapter = keyguardSliderAdapter;
        KeyguardSliderPageTransformer keyguardSliderPageTransformer = new KeyguardSliderPageTransformer();
        keyguardSliderPageTransformer.this$0 = this;
        VarHandle.storeStoreFence();
        this.mTransformer = keyguardSliderPageTransformer;
        setOnPageChangeListener(anonymousClass3);
        setAdapter(this.mKeyguardSliderAdapter);
    }

    private OplusLockIconViewControllerEx getLockIconViewController() {
        synchronized (this) {
            try {
                if (this.mOplusLockIconViewController == null) {
                    this.mOplusLockIconViewController = ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusLockIconViewController();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return this.mOplusLockIconViewController;
    }

    public static boolean isViewHorizontallyOffset(View view) {
        return (view == null || view.getTranslationX() == 0.0f) ? false : true;
    }

    public static int[] normalizeRealSizeToOrientation(int i, int i2, int i3) {
        if (i <= 0 || i2 <= 0) {
            return new int[]{i, i2};
        }
        if (i3 == 1) {
            if (i > i2) {
                StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("normalizeRealSizeToOrientation: portrait, swap ", i, i2, SurfaceAnimValueHolder.PROPERTY_X, " -> ");
                sbM.append(i2);
                sbM.append(SurfaceAnimValueHolder.PROPERTY_X);
                sbM.append(i);
                KgdLogUtil.i("KeyguardSliderLayout", sbM.toString());
                return new int[]{i2, i};
            }
        } else if (i3 == 2 && i < i2) {
            StringBuilder sbM2 = FloatList$$ExternalSyntheticOutline0.m("normalizeRealSizeToOrientation: landscape, swap ", i, i2, SurfaceAnimValueHolder.PROPERTY_X, " -> ");
            sbM2.append(i2);
            sbM2.append(SurfaceAnimValueHolder.PROPERTY_X);
            sbM2.append(i);
            KgdLogUtil.i("KeyguardSliderLayout", sbM2.toString());
            return new int[]{i2, i};
        }
        return new int[]{i, i2};
    }

    public static void setClockDeepSceneTranslationX(int i, View view) {
        if (view == null) {
            return;
        }
        view.setTranslationX(i * (-1));
        if (i == 0) {
            view.setClipBounds(null);
            return;
        }
        Rect rect = new Rect();
        view.getDrawingRect(rect);
        rect.right += i;
        view.setClipBounds(rect);
    }

    private void setStyleClockDeepSceneAlphaTranslationX(int i) {
        CustomOplusKeyguardStyleClock customOplusKeyguardStyleClock = this.mStyleClock;
        if (customOplusKeyguardStyleClock == null) {
            return;
        }
        View view = customOplusKeyguardStyleClock.getKeyguardPlugin().getClockPlugin().getView(4);
        View view2 = this.mStyleClock.getKeyguardPlugin().getClockPlugin().getView(6);
        setClockDeepSceneTranslationX(i, view);
        setClockDeepSceneTranslationX(i, view2);
    }

    public final void ensureSliderSettledAfterTouchCancel() {
        if (!this.mMainPagerSelected || this.mMainSliderPager == null) {
            return;
        }
        if (this.mCurOffset != 0 || isKeyguardContentHorizontallyOffset()) {
            KgdLogUtil.i("KeyguardSliderLayout", "ensureSliderSettledAfterTouchCancel, mCurOffset=" + this.mCurOffset + ", scrollX=" + getScrollX());
            resetPosition();
        }
    }

    public final void entryIcon(boolean z) {
        if (this.mMainSliderPagerIndex == this.mSelectPage) {
            PictorialPreloadView pictorialPreloadView = this.mPictorialPreloadViewOnRight;
            if (pictorialPreloadView == null || !pictorialPreloadView.readyToShow()) {
                KgdLogUtil.i("KeyguardSliderLayout", "onClickEntry no readyToShow, return");
                return;
            }
            setCurrentItem(this.mMainSliderPagerIndex + 1);
            PictorialMediator pictorialMediator = this.mPictorialMediator;
            pictorialMediator.getClass();
            KgdLogUtil.i("PictorialMediator", "actionForClickEntryIcon");
            Bundle bundle = new Bundle();
            bundle.putInt("category", 10001);
            pictorialMediator.mIsUiEngineSwipe = z;
            bundle.putString("eventname", z ? "mag_icon_swipe" : "mag_icon_click");
            pictorialMediator.reportStatisticData(bundle);
        }
    }

    public final boolean forbidLeftSlide() {
        if (this.mUpdateMonitor.getIsSecureLockDeviceEnabled()) {
            return true;
        }
        BrandUtils.INSTANCE.getClass();
        if (BrandUtils.isRealme && ChildrenModeObserver.getInstance().mIsChildrenMode) {
            return true;
        }
        PictorialPreloadView pictorialPreloadView = this.mPictorialPreloadViewOnRight;
        return (pictorialPreloadView == null || pictorialPreloadView.readyToShow()) ? false : true;
    }

    public final boolean forbidRightSlide() {
        if (this.mUpdateMonitor.getIsSecureLockDeviceEnabled()) {
            return true;
        }
        BrandUtils.INSTANCE.getClass();
        if (BrandUtils.isRealme && ChildrenModeObserver.getInstance().mIsChildrenMode) {
            return true;
        }
        PictorialPreloadView pictorialPreloadView = this.mPictorialPreloadViewOnLeft;
        return (pictorialPreloadView == null || pictorialPreloadView.readyToShow()) ? false : true;
    }

    public final boolean goSwipeEntry() {
        boolean zIsLeftSwipeDisplaySwitchOn = this.mPictorialMediator.isLeftSwipeDisplaySwitchOn();
        boolean z = this.mStatusBarState != 1;
        boolean z2 = OplusSceneModeObserver.Companion.getInstance(((ViewPager) this).mContext).isInBrickMode;
        if (this.mMainSliderPager == null || z || this.mQsExpand || z2 || ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusKeyguardBottomAreaController().isLaunchingAffordance() || !zIsLeftSwipeDisplaySwitchOn) {
            return false;
        }
        entryIcon(true);
        KgdLogUtil.i("KeyguardSliderLayout", "goSwipeEntry");
        return true;
    }

    public final void handleEmptySpaceClick(MotionEvent motionEvent) {
        if (this.mStackScrollLayout == null || this.mOnEmptySpaceClickListener == null) {
            return;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 1) {
            if (actionMasked == 2 && this.mTouchIsClick) {
                if (Math.abs(motionEvent.getY() - this.mInitialTouchY) > this.mTouchSlop || Math.abs(motionEvent.getX() - this.mInitialTouchX) > this.mTouchSlop) {
                    this.mTouchIsClick = false;
                    return;
                }
                return;
            }
            return;
        }
        if (this.mStatusBarState == 1 && this.mTouchIsClick && !this.mQsExpand) {
            NotificationStackScrollLayout.OnEmptySpaceClickListener onEmptySpaceClickListener = this.mOnEmptySpaceClickListener;
            float f = this.mInitialTouchX;
            float f2 = this.mInitialTouchY;
            NotificationPanelViewController notificationPanelViewController = ((NotificationPanelViewController$$ExternalSyntheticLambda3) onEmptySpaceClickListener).f$0;
            notificationPanelViewController.mExt.onEmptySpaceClick(f, f2, notificationPanelViewController.mBarState, notificationPanelViewController.mQsController, notificationPanelViewController.mExpandedFraction);
        }
    }

    public final boolean isKeyguardContentHorizontallyOffset() {
        if (isViewHorizontallyOffset(this.mLockIconContainer) || isViewHorizontallyOffset(this.mKeyguardEngineContainer) || isViewHorizontallyOffset(this.mPictorialDynamicView)) {
            return true;
        }
        NotificationPanelView notificationPanelView = this.mNotificationPanelView;
        if (notificationPanelView == null) {
            return false;
        }
        int childCount = notificationPanelView.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = notificationPanelView.getChildAt(i);
            if (childAt != this && isViewHorizontallyOffset(childAt)) {
                return true;
            }
        }
        return false;
    }

    public final boolean isKeyguardPictorialEnable() {
        PictorialMediator pictorialMediator;
        if (this.mUpdateMonitor != null && (pictorialMediator = this.mPictorialMediator) != null && ((pictorialMediator.isMainSwitchOn() || this.mPictorialMediator.isMainSwitchOffAndCanLeftSwipe()) && this.mPictorialMediator.mPictorialExist)) {
            if (this.mUpdateMonitor.mUserManager.isUserUnlocked(KeyguardUpdateMonitor.getCurrentUser()) && this.mUpdateMonitor.mDeviceProvisioned) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (!this.mIsObserverRegistered) {
            PictorialStateWatcher pictorialStateWatcher = PictorialStateWatcher.getInstance();
            SysuiLifecycle.ViewLifecycle viewLifecycleViewAttachLifecycle = SysuiLifecycle.viewAttachLifecycle(this);
            pictorialStateWatcher.getClass();
            pictorialStateWatcher.observe(viewLifecycleViewAttachLifecycle.getLifecycle(), this);
            this.mIsObserverRegistered = true;
        }
        KeyguardUpdateMonitor keyguardUpdateMonitor = (KeyguardUpdateMonitor) Dependency.sDependency.getDependencyInner(KeyguardUpdateMonitor.class);
        this.mUpdateMonitor = keyguardUpdateMonitor;
        keyguardUpdateMonitor.registerCallback(this.mUpdateMonitorCallback);
        this.mPictorialMediator = (PictorialMediator) DependencyEx.sDependency.getDependency(PictorialMediator.class);
        OplusKeyguardDependencyEx oplusKeyguardDependencyEx = (OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class);
        if (oplusKeyguardDependencyEx != null) {
            this.mOplusLockIconViewController = oplusKeyguardDependencyEx.getOplusLockIconViewController();
            this.mOplusKeyguardViewMediatorEx = oplusKeyguardDependencyEx.getOplusKeyguardViewMediatorEx();
        }
        ((StatusBarStateControllerImpl) ((SysuiStatusBarStateController) Dependency.sDependency.getDependencyInner(StatusBarStateController.class))).addCallback(this.mStateListener, 2);
        ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getConfigurationController().addCallback(this);
        setStatusBarWindowView(((CentralSurfacesImpl) DependencyEx.sDependency.getDependency(CentralSurfacesImpl.class)).getNotificationShadeWindowView());
        this.mPictorialMediator.getPictorialFactory().registerFingerprintTipsShowCallback();
        updateSliderPagers(-1);
    }

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public final void onConfigChanged(Configuration configuration) throws IllegalAccessException, NoSuchMethodException, ClassNotFoundException, SecurityException, IllegalArgumentException, InvocationTargetException {
        PictorialPreloadView pictorialPreloadView;
        PictorialPreloadView pictorialPreloadView2;
        int i = ((ViewPager) this).mContext.getApplicationContext().getResources().getDisplayMetrics().widthPixels;
        int iMax = ((ViewPager) this).mContext.getApplicationContext().getResources().getDisplayMetrics().heightPixels;
        FeatureOption.INSTANCE.getClass();
        if (!FeatureOption.isLargeScreenFolding()) {
            int iMin = Math.min(i, iMax);
            iMax = Math.max(i, iMax);
            i = iMin;
        } else if (!FeatureOption.isWhiteSwanFoldDevice()) {
            int[] iArrNormalizeRealSizeToOrientation = normalizeRealSizeToOrientation(i, iMax, configuration.orientation);
            i = iArrNormalizeRealSizeToOrientation[0];
            iMax = iArrNormalizeRealSizeToOrientation[1];
        }
        StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("onConfigChanged widthPixels ", i, iMax, " heightPixels ", " ScreenWidth ");
        sbM.append(this.mScreenWidth);
        sbM.append(" ScreenHeight ");
        sbM.append(this.mScreenHeight);
        sbM.append(" h: ");
        sbM.append(getMeasuredHeight());
        sbM.append(" w: ");
        sbM.append(getMeasuredWidth());
        KgdLogUtil.i("KeyguardSliderLayout", sbM.toString());
        if (this.mScreenWidth == i && this.mScreenHeight == iMax) {
            return;
        }
        KgdLogUtil.i("KeyguardSliderLayout", "Device resolution changed, update views");
        this.mScreenWidth = i;
        this.mScreenHeight = iMax;
        setChildHeight();
        KeyguardSliderPageTransformer keyguardSliderPageTransformer = this.mTransformer;
        if (keyguardSliderPageTransformer != null && (pictorialPreloadView2 = this.mPictorialPreloadViewOnRight) != null) {
            keyguardSliderPageTransformer.transformView(1.0f, pictorialPreloadView2);
        }
        KeyguardSliderPageTransformer keyguardSliderPageTransformer2 = this.mTransformer;
        if (keyguardSliderPageTransformer2 != null && (pictorialPreloadView = this.mPictorialPreloadViewOnLeft) != null) {
            keyguardSliderPageTransformer2.transformView(-1.0f, pictorialPreloadView);
        }
        if (!this.mSliding) {
            this.mIgnoreSetAlphaOnConfigChanged = true;
        }
        resetPosition();
        if (this.mIgnoreSetAlphaOnConfigChanged) {
            this.mIgnoreSetAlphaOnConfigChanged = false;
        }
        requestLayout();
    }

    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.mIsObserverRegistered) {
            PictorialStateWatcher.getInstance().removeCallback((PictorialStateWatcher.Observer) this);
            this.mIsObserverRegistered = false;
        }
        ((StatusBarStateController) Dependency.sDependency.getDependencyInner(StatusBarStateController.class)).removeCallback(this.mStateListener);
        ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getConfigurationController().removeCallback(this);
    }

    public final boolean onHeader() {
        View view = this.mQsFrame;
        if (view != null && this.mInitialTouchX >= view.getX() && this.mInitialTouchX <= this.mQsFrame.getX() + this.mQsFrame.getWidth()) {
            float f = this.mInitialTouchY;
            if (f >= this.mStatusBarHeight && f <= 0.0f) {
                return true;
            }
        }
        return false;
    }

    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z = (this.mPictorialPreloadViewOnLeft == null && this.mPictorialPreloadViewOnRight == null) ? false : true;
        boolean z2 = getChildCount() == 0;
        boolean z3 = this.mStatusBarState != 1;
        boolean z4 = KeyguardUtils.Companion.getKeyguardUtils(((ViewPager) this).mContext).isOplusKeyguardLoad;
        boolean z5 = OplusSceneModeObserver.Companion.getInstance(((ViewPager) this).mContext).isInBrickMode;
        boolean zIsLaunchingAffordance = ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusKeyguardBottomAreaController().isLaunchingAffordance();
        boolean z6 = AodData.getInstance(((ViewPager) this).mContext).mAodIsInShow;
        if (motionEvent.getAction() == 0 && LogUtil.getNormalDebug()) {
            StringBuilder sbM = TextFieldImplKt$$ExternalSyntheticOutline0.m("onInterceptTouchEvent emptyLayout:", ", notKeyguardState:", ", isOplusKeyguardLoad:", z2, z3);
            KeyguardLogger$$ExternalSyntheticOutline0.m(", isInBrickMode:", ", isLaunchingAffordance:", sbM, z4, z5);
            KeyguardLogger$$ExternalSyntheticOutline0.m(", canSwipe:", ", isAodIsInShow:", sbM, zIsLaunchingAffordance, z);
            sbM.append(z6);
            KgdLogUtil.d("KeyguardSliderLayout", sbM.toString());
        }
        if (!z2 && !z3 && !z4 && !z5 && !zIsLaunchingAffordance && z && !z6) {
            if (motionEvent.getAction() == 0) {
                this.mTouchIsClick = true;
                this.mInitialTouchX = motionEvent.getX();
                this.mInitialTouchY = motionEvent.getY();
            }
            if (!onHeader()) {
                try {
                    return super.onInterceptTouchEvent(motionEvent);
                } catch (IllegalArgumentException e) {
                    KgdLogUtil.e("KeyguardSliderLayout", "onInterceptTouchEvent return false invalid event " + e);
                }
            }
        }
        return false;
    }

    public final void onMeasure(int i, int i2) throws IllegalAccessException, NoSuchMethodException, ClassNotFoundException, SecurityException, IllegalArgumentException, InvocationTargetException {
        super.onMeasure(i, i2);
        setPaddingRelative(0, 0, 0, 0);
        setChildHeight();
    }

    @Override // com.oplus.systemui.keyguard.watcher.PictorialStateWatcher.Observer
    public final void onPictorialActivateChange() {
        updateSliderPagers(6);
    }

    @Override // com.oplus.systemui.keyguard.watcher.PictorialStateWatcher.Observer
    public final void onPictorialAppEnableChanged() {
        updateSliderPagers(11);
    }

    @Override // com.oplus.systemui.keyguard.watcher.PictorialStateWatcher.Observer
    public final void onPictorialAppReplace() {
        updateSliderPagers(8);
    }

    @Override // com.oplus.systemui.keyguard.watcher.PictorialStateWatcher.Observer
    public final void onPictorialEnableSwitchChange(boolean z) {
        updateSliderPagers(9);
    }

    @Override // com.oplus.systemui.keyguard.watcher.PictorialStateWatcher.Observer
    public final void onPictorialMainSwitchChange(boolean z) {
        updateSliderPagers(0);
    }

    @Override // com.oplus.systemui.keyguard.watcher.PictorialStateWatcher.Observer
    public final void onPictorialSwipeSwitchChange() {
        updateSliderPagers(7);
    }

    @Override // com.oplus.systemui.keyguard.watcher.PictorialStateWatcher.Observer
    public final void onSuperPowerChanged() {
        updateSliderPagers(10);
    }

    /* JADX WARN: Removed duplicated region for block: B:81:0x015b A[Catch: all -> 0x0029, Exception -> 0x002d, IllegalArgumentException -> 0x0030, TRY_LEAVE, TryCatch #14 {IllegalArgumentException -> 0x0030, Exception -> 0x002d, blocks: (B:5:0x001d, B:7:0x0022, B:18:0x0034, B:22:0x0045, B:25:0x006c, B:28:0x0072, B:34:0x008c, B:36:0x00a2, B:38:0x00a8, B:45:0x00ce, B:47:0x00d4, B:48:0x00e2, B:50:0x00e8, B:55:0x0100, B:79:0x0157, B:81:0x015b, B:87:0x016c, B:97:0x018e, B:103:0x019f, B:62:0x010d, B:69:0x0133, B:73:0x0142, B:75:0x0146, B:76:0x0149, B:77:0x0150, B:108:0x01af), top: B:137:0x001d, outer: #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x016a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r17) {
        /*
            Method dump skipped, instructions count: 555
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.keyguard.wallpaper.pictorial.slider.KeyguardSliderLayout.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public final void onVisibilityChanged(View view, int i) {
        super.onVisibilityChanged(view, i);
        if (getVisibility() == 0 && i == 0 && getParent() == view && this.mUpdateMonitor.isKeyguardVisible$1() && ((ScreenLifecycle) Dependency.sDependency.getDependencyInner(ScreenLifecycle.class)).getScreenState() == 0) {
            requestFocus();
        }
    }

    public final void pageScrolled(IKeyguardSliderPager iKeyguardSliderPager, float f, int i) {
        if (iKeyguardSliderPager != null) {
            iKeyguardSliderPager.onPageScrolled(f, i);
            if (iKeyguardSliderPager.pagerType() == 102) {
                if (this.mIgnoreSetAlphaOnConfigChanged) {
                    KeyguardUtils.Companion.getClass();
                    if (KeyguardUtils.Companion.isFloatEqual(0.0f, f) && !KeyguardUtils.Companion.isFloatEqual(0.0f, this.mSlideContentOffset)) {
                        KgdLogUtil.i("KeyguardSliderLayout", "restore slide alpha, previousOffset=" + this.mSlideContentOffset);
                        this.mIgnoreSetAlphaOnConfigChanged = false;
                        this.mRestoreSlideAlpha = true;
                    }
                }
                if (!this.mPictorialMediator.getPictorialFactory().getPictorialPreloadHelper().isOnlyShowWallpaperOnLockScreen()) {
                    transformViews(this.mPictorialDynamicView, i, 0.0f);
                }
                if (this.mPictorialMediator.isGlanceStyle() || ((this.mPictorialMediator.isTbStyle() && !this.mPictorialMediator.isAutoPlaySwitchOn()) || this.mPictorialMediator.isOplusGLStyle())) {
                    Object[] objArr = {this.mPictorialPreloadViewOnLeft, this.mPictorialPreloadViewOnRight, this.mMainSliderPager};
                    int iIntValue = ((Integer) ArgbEvaluator.getInstance().evaluate(Math.abs(f), 0, Integer.valueOf(this.mGlanceDark))).intValue();
                    for (int i2 = 0; i2 < 3; i2++) {
                        Object obj = objArr[i2];
                        if (obj instanceof View) {
                            View view = (View) obj;
                            if (f == 0.0f) {
                                view.setBackgroundColor(0);
                            } else {
                                view.setBackgroundColor(iIntValue);
                            }
                        }
                    }
                }
                transformViews(this.mLockIconContainer, i, f);
                transformViews(this.mKeyguardEngineContainer, i, f);
                transformNotificationPanel(f, i);
                setStyleClockDeepSceneAlphaTranslationX(i);
                this.mSlideContentOffset = f;
                this.mRestoreSlideAlpha = false;
            }
            this.mCurOffset = i;
        }
    }

    public final void resetPosition() {
        if (LogUtil.getNormalDebug()) {
            KgdLogUtil.d("KeyguardSliderLayout", "resetPosition, getScrollX:" + getScrollX());
        }
        this.mIsTouchMoving = false;
        if (this.mPictorialPreloadViewOnRight != null) {
            this.mReseting = true;
            if (getCurrentItem() == this.mMainSliderPagerIndex) {
                if (LogUtil.getNormalDebug()) {
                    KgdLogUtil.d("KeyguardSliderLayout", "resetByViewPagerItself equal index");
                }
                int iIndexOf = this.mSlidePagers.indexOf(this.mPictorialPreloadViewOnRight);
                this.mPictorialPreloadViewOnRight.mBlockSlideTrigger = true;
                setCurrentItem(iIndexOf, false);
                setCurrentItem(this.mMainSliderPagerIndex, false);
                this.mPictorialPreloadViewOnRight.mBlockSlideTrigger = false;
            } else {
                if (LogUtil.getNormalDebug()) {
                    KgdLogUtil.d("KeyguardSliderLayout", "resetByViewPagerItself");
                }
                setCurrentItem(this.mMainSliderPagerIndex, false);
            }
            this.mReseting = false;
            pageScrolled(this.mMainSliderPager, 0.0f, 0);
        }
        this.mSliding = false;
    }

    public final void setChildHeight() throws IllegalAccessException, NoSuchMethodException, ClassNotFoundException, SecurityException, IllegalArgumentException, InvocationTargetException {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt != null && childAt.getHeight() > this.mStatusBarHeight) {
                try {
                    Class<?> cls = Class.forName(AndroidComposeViewAccessibilityDelegateCompat.ClassName);
                    Class<?> cls2 = Integer.TYPE;
                    Method declaredMethod = cls.getDeclaredMethod("setMeasuredDimensionRaw", cls2, cls2);
                    declaredMethod.setAccessible(true);
                    declaredMethod.invoke(childAt, Integer.valueOf(this.mScreenWidth), Integer.valueOf(this.mScreenHeight));
                } catch (Exception e) {
                    KgdLogUtil.w("KeyguardSliderLayout", "Exception = " + e.getMessage());
                }
                if (childAt.getHeight() < this.mScreenHeight) {
                    ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                    layoutParams.width = this.mScreenWidth;
                    layoutParams.height = this.mScreenHeight;
                    childAt.setLayoutParams(layoutParams);
                }
            }
        }
    }

    public void setCurrentItem(int i) {
        if (LogUtil.getNormalDebug()) {
            KgdLogUtil.d("KeyguardSliderLayout", "setCurrentItem:" + i);
        }
        super.setCurrentItem(i);
        if (this.mMainSliderPagerIndex != i) {
            return;
        }
        Iterator it = this.mSlidePagers.iterator();
        int i2 = 0;
        while (true) {
            boolean z = true;
            if (!it.hasNext()) {
                this.mMainPagerSelected = true;
                return;
            }
            IKeyguardSliderPager iKeyguardSliderPager = (IKeyguardSliderPager) it.next();
            if (i2 != this.mMainSliderPagerIndex) {
                z = false;
            }
            iKeyguardSliderPager.onPageSelected(z);
            i2++;
        }
    }

    public void setImmersive(boolean z) {
        PictorialFunctionContainer pictorialFunctionContainer = this.mMainSliderPager;
        if (pictorialFunctionContainer != null) {
            pictorialFunctionContainer.setImmersive(z);
        }
    }

    public void setLayoutAlpha(float f) {
        PictorialFunctionContainer pictorialFunctionContainer;
        KeyguardUpdateMonitor keyguardUpdateMonitor = this.mUpdateMonitor;
        if (keyguardUpdateMonitor == null || !keyguardUpdateMonitor.isKeyguardVisible$1() || (pictorialFunctionContainer = this.mMainSliderPager) == null) {
            return;
        }
        pictorialFunctionContainer.setProcessY(f);
    }

    public void setOnEmptySpaceClickListener(NotificationStackScrollLayout.OnEmptySpaceClickListener onEmptySpaceClickListener) {
        this.mOnEmptySpaceClickListener = onEmptySpaceClickListener;
    }

    public void setQsExpanded(boolean z) {
        this.mQsExpand = z;
        List list = this.mSlidePagers;
        KeyguardSliderLayout$$ExternalSyntheticLambda0 keyguardSliderLayout$$ExternalSyntheticLambda0 = new KeyguardSliderLayout$$ExternalSyntheticLambda0();
        keyguardSliderLayout$$ExternalSyntheticLambda0.f$0 = z;
        VarHandle.storeStoreFence();
        ((ArrayList) list).forEach(keyguardSliderLayout$$ExternalSyntheticLambda0);
    }

    public void setStatusBarWindowView(NotificationShadeWindowView notificationShadeWindowView) {
        this.mNotificationPanelView = (NotificationPanelView) notificationShadeWindowView.findViewById(R.id.notification_panel);
        this.mStackScrollLayout = (NotificationStackScrollLayout) notificationShadeWindowView.findViewById(R.id.notification_stack_scroller);
        this.mPictorialDynamicView = notificationShadeWindowView.findViewById(R.id.pictorial_dynamic_view);
        this.mLockIconContainer = (OplusLockIconView) notificationShadeWindowView.findViewById(R.id.lock_icon_view);
        this.mKeyguardEngineContainer = (KeyguardEngineContainer) notificationShadeWindowView.findViewById(R.id.keyguard_plugin_container);
        this.mQsFrame = this.mNotificationPanelView.findViewById(R.id.qs_frame);
        this.mStyleClock = (CustomOplusKeyguardStyleClock) this.mNotificationPanelView.findViewById(R.id.keyguard_style_clock);
    }

    public final void transformNotificationPanel(float f, int i) {
        if (LogUtil.getNormalDebug()) {
            KeyguardSliderLayout$$ExternalSyntheticLambda5 keyguardSliderLayout$$ExternalSyntheticLambda5 = new KeyguardSliderLayout$$ExternalSyntheticLambda5();
            keyguardSliderLayout$$ExternalSyntheticLambda5.f$0 = this;
            keyguardSliderLayout$$ExternalSyntheticLambda5.f$1 = f;
            keyguardSliderLayout$$ExternalSyntheticLambda5.f$2 = i;
            VarHandle.storeStoreFence();
            KgdLogUtil.d("KeyguardSliderLayout", "KeyguardSliderLayout", 8, false, keyguardSliderLayout$$ExternalSyntheticLambda5);
        }
        if (Math.abs(i) <= this.mTouchSlop * 3 || this.mReseting) {
            ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusBiometricAuthController().notifyMagazineShowing(false);
        } else {
            ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusBiometricAuthController().notifyMagazineShowing(true);
        }
        NotificationPanelView notificationPanelView = this.mNotificationPanelView;
        if (notificationPanelView != null) {
            int childCount = notificationPanelView.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = notificationPanelView.getChildAt(i2);
                if (childAt != this) {
                    transformViews(childAt, i, f);
                }
            }
        }
        OplusKeyguardViewMediatorEx oplusKeyguardViewMediatorEx = this.mOplusKeyguardViewMediatorEx;
        if (oplusKeyguardViewMediatorEx != null) {
            oplusKeyguardViewMediatorEx.swipeOneShotClockTransXForSliderLayout(i);
        }
        if (i == this.mLastLiveClockRemirrorOffsetPixels) {
            return;
        }
        this.mLastLiveClockRemirrorOffsetPixels = i;
        ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getKeyguardStyleClockController().requestLiveClockMirrorRedraw();
    }

    public final void transformViews(View view, int i, float f) {
        OplusLockIconViewControllerEx lockIconViewController;
        if (view == null) {
            return;
        }
        float f2 = i;
        boolean z = view.getTranslationX() == f2;
        if (!z || this.mRestoreSlideAlpha) {
            if (this.mIgnoreSetAlphaOnConfigChanged) {
                KgdLogUtil.i("KeyguardSliderLayout", "ignore set alpha");
            } else {
                float fAbs = 1.0f - Math.abs(f);
                if (view != this.mLockIconContainer || (lockIconViewController = getLockIconViewController()) == null) {
                    view.setAlpha(fAbs);
                } else {
                    lockIconViewController.setLockIconAlpha(fAbs);
                }
            }
            if (z) {
                return;
            }
            view.setTranslationX(f2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x016d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void updateSliderPagers(int r14) {
        /*
            Method dump skipped, instructions count: 663
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.keyguard.wallpaper.pictorial.slider.KeyguardSliderLayout.updateSliderPagers(int):void");
    }

    public KeyguardSliderLayout(Context context) {
        this(context, null);
    }
}
