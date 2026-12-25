package com.android.systemui.shared.navigationbar;

import android.graphics.Point;
import android.graphics.Rect;
import android.os.Handler;
import android.os.SystemProperties;
import android.util.Log;
import android.view.CompositionSamplingListener;
import android.view.SurfaceControl;
import android.view.View;
import android.view.ViewRootImpl;
import android.view.ViewTreeObserver;
import androidx.recyclerview.widget.ChildHelper$$ExternalSyntheticOutline0;
import com.android.systemui.navigationbar.views.NavigationBar;
import com.android.systemui.navigationbar.views.NavigationBarView;
import com.android.systemui.shared.system.QuickStepContract;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import java.util.Objects;
import java.util.concurrent.Executor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class RegionSamplingHelper implements View.OnAttachStateChangeListener, View.OnLayoutChangeListener {
    public static final boolean IS_INVERT_COLOR_DISABLED = SystemProperties.getBoolean("persist.sysui.disableInvertColor", true);
    public static final boolean IS_LUMA_LOG_ENABLE = SystemProperties.getBoolean("persist.sys.lumalog.enable", false);
    public final Executor mBackgroundExecutor;
    public final SamplingCallback mCallback;
    public final SysuiCompositionSamplingListener mCompositionSamplingListener;
    public float mCurrentMedianLuma;
    public boolean mFirstSamplingAfterStart;
    public boolean mIsDestroyed;
    public float mLastMedianLuma;
    public volatile boolean mNeedRestrainInvertColorWhenAnimation;
    public final AnonymousClass2 mRemoveDrawRunnable;
    public final View mSampledView;
    public final AnonymousClass3 mSamplingListener;
    public final AnonymousClass1 mUpdateOnDraw;
    public boolean mWaitingOnDraw;
    public boolean mWindowHasBlurs;
    public boolean mWindowVisible;
    public float mLumaThreshold = 0.5f;
    public final Handler mHandler = new Handler();
    public final Rect mSamplingRequestBounds = new Rect();
    public final Rect mRegisteredSamplingBounds = new Rect();
    public boolean mSamplingEnabled = false;
    public boolean mSamplingListenerRegistered = false;
    public SurfaceControl mRegisteredStopLayer = null;
    public SurfaceControl mWrappedStopLayer = null;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.shared.navigationbar.RegionSamplingHelper$1, reason: invalid class name */
    /* loaded from: classes3.dex */
    public final class AnonymousClass1 implements ViewTreeObserver.OnDrawListener {
        public /* synthetic */ RegionSamplingHelper this$0;

        @Override // android.view.ViewTreeObserver.OnDrawListener
        public final void onDraw() {
            RegionSamplingHelper regionSamplingHelper = this.this$0;
            regionSamplingHelper.mHandler.post(regionSamplingHelper.mRemoveDrawRunnable);
            RegionSamplingHelper regionSamplingHelper2 = this.this$0;
            if (regionSamplingHelper2.mWaitingOnDraw) {
                regionSamplingHelper2.mWaitingOnDraw = false;
                regionSamplingHelper2.updateSamplingListener();
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.shared.navigationbar.RegionSamplingHelper$2, reason: invalid class name */
    /* loaded from: classes3.dex */
    public final class AnonymousClass2 implements Runnable {
        public /* synthetic */ RegionSamplingHelper this$0;

        @Override // java.lang.Runnable
        public final void run() {
            this.this$0.mSampledView.getViewTreeObserver().removeOnDrawListener(this.this$0.mUpdateOnDraw);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public interface SamplingCallback {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public class SysuiCompositionSamplingListener {
    }

    /* JADX WARN: Type inference failed for: r5v1, types: [com.android.systemui.shared.navigationbar.RegionSamplingHelper$3] */
    public RegionSamplingHelper(View view, SamplingCallback samplingCallback, Executor executor, Executor executor2, SysuiCompositionSamplingListener sysuiCompositionSamplingListener) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mUpdateOnDraw = anonymousClass1;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        this.mRemoveDrawRunnable = anonymousClass2;
        this.mBackgroundExecutor = executor2;
        this.mCompositionSamplingListener = sysuiCompositionSamplingListener;
        this.mSamplingListener = new CompositionSamplingListener(executor) { // from class: com.android.systemui.shared.navigationbar.RegionSamplingHelper.3
            public final void onSampleCollected(float f) {
                RegionSamplingHelper regionSamplingHelper = RegionSamplingHelper.this;
                if (regionSamplingHelper.mSamplingEnabled) {
                    regionSamplingHelper.mCurrentMedianLuma = f;
                    if (RegionSamplingHelper.IS_LUMA_LOG_ENABLE) {
                        StringBuilder sb = new StringBuilder("mCurrentMedianLuma: ");
                        sb.append(regionSamplingHelper.mCurrentMedianLuma);
                        sb.append(" ,mLastMedianLuma: ");
                        ChildHelper$$ExternalSyntheticOutline0.m(regionSamplingHelper.mLastMedianLuma, "updateMedianLuma", sb);
                    }
                    if (Math.abs(regionSamplingHelper.mCurrentMedianLuma - regionSamplingHelper.mLastMedianLuma) > 0.05f) {
                        ((NavigationBar.AnonymousClass3) regionSamplingHelper.mCallback).onRegionDarknessChanged(f < regionSamplingHelper.mLumaThreshold);
                        regionSamplingHelper.mLastMedianLuma = f;
                    }
                }
            }
        };
        this.mSampledView = view;
        view.addOnAttachStateChangeListener(this);
        view.addOnLayoutChangeListener(this);
        this.mCallback = samplingCallback;
    }

    public SamplingCallback getCallback() {
        return this.mCallback;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        updateSamplingRect();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        updateSamplingListener();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        stop();
        Executor executor = this.mBackgroundExecutor;
        AnonymousClass3 anonymousClass3 = this.mSamplingListener;
        Objects.requireNonNull(anonymousClass3);
        RegionSamplingHelper$$ExternalSyntheticLambda1 regionSamplingHelper$$ExternalSyntheticLambda1 = new RegionSamplingHelper$$ExternalSyntheticLambda1();
        regionSamplingHelper$$ExternalSyntheticLambda1.f$0 = anonymousClass3;
        VarHandle.storeStoreFence();
        executor.execute(regionSamplingHelper$$ExternalSyntheticLambda1);
        this.mIsDestroyed = true;
    }

    public void setLumaThreshold(boolean z) {
        this.mLumaThreshold = z ? 0.5f : 0.65f;
    }

    public void setWindowHasBlurs(boolean z) {
        this.mWindowHasBlurs = z;
        updateSamplingListener();
    }

    public void setWindowVisible(boolean z) {
        this.mWindowVisible = z;
        updateSamplingListener();
    }

    public final void start(Rect rect) {
        NavigationBar navigationBar = ((NavigationBar.AnonymousClass3) this.mCallback).this$0;
        if (navigationBar.getUtilsStaticToolsEx().canSamplingRegionMode(navigationBar.mNavigationBarTransitions.getMode())) {
            if (rect != null) {
                this.mSamplingRequestBounds.set(rect);
            }
            this.mSamplingEnabled = true;
            this.mLastMedianLuma = -1.0f;
            this.mFirstSamplingAfterStart = true;
            updateSamplingListener();
        }
    }

    public final void stop() {
        this.mSamplingEnabled = false;
        updateSamplingListener();
    }

    public final void unregisterSamplingListener() {
        if (this.mSamplingListenerRegistered) {
            this.mSamplingListenerRegistered = false;
            SurfaceControl surfaceControl = this.mWrappedStopLayer;
            this.mRegisteredStopLayer = null;
            this.mWrappedStopLayer = null;
            this.mRegisteredSamplingBounds.setEmpty();
            Executor executor = this.mBackgroundExecutor;
            RegionSamplingHelper$$ExternalSyntheticLambda2 regionSamplingHelper$$ExternalSyntheticLambda2 = new RegionSamplingHelper$$ExternalSyntheticLambda2();
            regionSamplingHelper$$ExternalSyntheticLambda2.f$0 = this;
            regionSamplingHelper$$ExternalSyntheticLambda2.f$1 = surfaceControl;
            VarHandle.storeStoreFence();
            executor.execute(regionSamplingHelper$$ExternalSyntheticLambda2);
        }
    }

    public final void updateSamplingListener() {
        boolean z = this.mSamplingEnabled && !this.mSamplingRequestBounds.isEmpty() && this.mWindowVisible && !this.mWindowHasBlurs && (this.mSampledView.isAttachedToWindow() || this.mFirstSamplingAfterStart);
        if (this.mNeedRestrainInvertColorWhenAnimation) {
            Log.d("RegionSamplingHelper", "animation scene, no need register sampling listener");
            z = false;
        }
        if (!z) {
            unregisterSamplingListener();
            return;
        }
        ViewRootImpl viewRootImpl = this.mSampledView.getViewRootImpl();
        SurfaceControl surfaceControl = null;
        SurfaceControl surfaceControl2 = viewRootImpl != null ? viewRootImpl.getSurfaceControl() : null;
        if (surfaceControl2 != null && surfaceControl2.isValid()) {
            surfaceControl = surfaceControl2;
        } else if (!this.mWaitingOnDraw) {
            this.mWaitingOnDraw = true;
            if (this.mHandler.hasCallbacks(this.mRemoveDrawRunnable)) {
                this.mHandler.removeCallbacks(this.mRemoveDrawRunnable);
            } else {
                this.mSampledView.getViewTreeObserver().addOnDrawListener(this.mUpdateOnDraw);
            }
        }
        if (!this.mSamplingRequestBounds.equals(this.mRegisteredSamplingBounds) || this.mRegisteredStopLayer != surfaceControl) {
            unregisterSamplingListener();
            this.mSamplingListenerRegistered = true;
            SurfaceControl surfaceControlWrap = wrap(surfaceControl);
            Rect rect = new Rect(this.mSamplingRequestBounds);
            Executor executor = this.mBackgroundExecutor;
            RegionSamplingHelper$$ExternalSyntheticLambda0 regionSamplingHelper$$ExternalSyntheticLambda0 = new RegionSamplingHelper$$ExternalSyntheticLambda0();
            regionSamplingHelper$$ExternalSyntheticLambda0.f$0 = this;
            regionSamplingHelper$$ExternalSyntheticLambda0.f$1 = surfaceControlWrap;
            regionSamplingHelper$$ExternalSyntheticLambda0.f$2 = rect;
            VarHandle.storeStoreFence();
            executor.execute(regionSamplingHelper$$ExternalSyntheticLambda0);
            this.mRegisteredSamplingBounds.set(this.mSamplingRequestBounds);
            this.mRegisteredStopLayer = surfaceControl;
            this.mWrappedStopLayer = surfaceControlWrap;
        }
        this.mFirstSamplingAfterStart = false;
    }

    public final void updateSamplingRect() {
        NavigationBar navigationBar = ((NavigationBar.AnonymousClass3) this.mCallback).this$0;
        Rect rect = navigationBar.mOrientedHandleSamplingRegion;
        if (rect == null) {
            navigationBar.mSamplingBounds.setEmpty();
            View currentView = ((NavigationBarView) navigationBar.mView).getHomeHandle().getCurrentView();
            if (!QuickStepContract.isGesturalMode(navigationBar.mNavBarMode)) {
                currentView = navigationBar.mView;
            }
            if (currentView != null) {
                int[] iArr = new int[2];
                currentView.getLocationOnScreen(iArr);
                Rect rect2 = new Rect();
                if (QuickStepContract.isGesturalMode(navigationBar.mNavBarMode)) {
                    Point point = new Point();
                    currentView.getContext().getDisplay().getRealSize(point);
                    rect2.left = 0;
                    rect2.top = point.y - ((NavigationBarView) navigationBar.mView).getNavBarHeight();
                    rect2.right = point.x;
                    rect2.bottom = point.y;
                } else {
                    rect2.left = iArr[0] - ((int) currentView.getTranslationX());
                    rect2.top = iArr[1] - ((int) currentView.getTranslationY());
                    rect2.right = currentView.getWidth() + rect2.left;
                    rect2.bottom = currentView.getHeight() + rect2.top;
                }
                if (!rect2.isEmpty()) {
                    navigationBar.mSamplingBounds.set(rect2);
                    if (LogUtil.getNormalDebug()) {
                        LogUtil.d(LogUtil.TAG_NAVBAR, "NavigationBar", "getSamplingBounds: samplingBounds = " + rect2);
                    }
                }
            }
            rect = navigationBar.mSamplingBounds;
        }
        if (this.mSamplingRequestBounds.equals(rect)) {
            return;
        }
        this.mSamplingRequestBounds.set(rect);
        updateSamplingListener();
    }

    public SurfaceControl wrap(SurfaceControl surfaceControl) {
        if (surfaceControl == null) {
            return null;
        }
        return new SurfaceControl(surfaceControl, "regionSampling");
    }
}
