package com.android.systemui;

import android.annotation.NonNull;
import android.annotation.Nullable;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PixelFormat;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.hardware.graphics.common.DisplayDecorationSupport;
import android.os.Handler;
import android.os.HandlerExecutor;
import android.os.SystemProperties;
import android.os.Trace;
import android.util.DisplayUtils;
import android.util.Log;
import android.util.Size;
import android.view.Display;
import android.view.DisplayCutout;
import android.view.DisplayInfo;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import android.widget.FrameLayout;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.car.app.model.TimerSpan$$ExternalSyntheticOutline0;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import androidx.compose.foundation.text.input.TextFieldBuffer$$ExternalSyntheticOutline0;
import androidx.slice.widget.RowView$$ExternalSyntheticOutline0;
import com.android.internal.util.Preconditions;
import com.android.settingslib.Utils;
import com.android.systemui.CameraAvailabilityListener;
import com.android.systemui.biometrics.data.repository.FacePropertyRepository;
import com.android.systemui.decor.CutoutDecorProviderFactory;
import com.android.systemui.decor.DebugRoundedCornerDelegate;
import com.android.systemui.decor.DecorProvider;
import com.android.systemui.decor.DecorProviderFactory;
import com.android.systemui.decor.DecorProviderKt;
import com.android.systemui.decor.FaceScanningProviderFactory;
import com.android.systemui.decor.FaceScanningProviderFactoryImpl;
import com.android.systemui.decor.OverlayWindow;
import com.android.systemui.decor.PrivacyDotDecorProviderFactory;
import com.android.systemui.decor.RoundedCornerDecorProviderFactory;
import com.android.systemui.decor.RoundedCornerResDelegateImpl;
import com.android.systemui.decor.ScreenDecorCommand;
import com.android.systemui.keyguard.domain.interactor.KeyguardInteractor;
import com.android.systemui.log.ScreenDecorationsLogger;
import com.android.systemui.qs.UserSettingObserver;
import com.android.systemui.settings.DisplayTracker;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.shade.domain.interactor.ShadeInteractor;
import com.android.systemui.statusbar.OplusPrivacyDotViewController;
import com.android.systemui.statusbar.OplusStatusBarDependencyInstance;
import com.android.systemui.statusbar.commandline.CommandRegistry;
import com.android.systemui.statusbar.events.PrivacyDotViewController;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.systemui.util.DumpUtilsKt;
import com.android.systemui.util.concurrency.DelayableExecutor;
import com.android.systemui.util.concurrency.ExecutorImpl;
import com.android.systemui.util.kotlin.JavaAdapter;
import com.android.systemui.util.settings.SecureSettings;
import com.oplus.flexibletask.animation.SurfaceAnimValueHolder;
import com.oplusos.systemui.common.feature.StatusBarFeatureOption;
import com.oplusos.systemui.common.util.LogUtil;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import kotlin.Pair;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class ScreenDecorations implements CoreStartable, ConfigurationController.ConfigurationListener {
    public CameraAvailabilityListener mCameraListener;
    public final CameraProtectionLoader mCameraProtectionLoader;
    public final AnonymousClass1 mCameraTransitionCallback;
    public AnonymousClass4 mColorInversionSetting;
    public final CommandRegistry mCommandRegistry;
    public final Context mContext;
    public CutoutDecorProviderFactory mCutoutFactory;
    public RoundedCornerDecorProviderFactory mDebugRoundedCornerFactory;
    public DisplayCutout mDisplayCutout;
    DisplayTracker.Callback mDisplayListener;
    public final DisplayTracker mDisplayTracker;
    String mDisplayUniqueId;
    public final PrivacyDotDecorProviderFactory mDotFactory;
    public final PrivacyDotViewController mDotViewController;
    public final DelayableExecutor mExecutor;
    public final FacePropertyRepository mFacePropertyRepository;
    public final FaceScanningProviderFactory mFaceScanningFactory;
    public final int mFaceScanningViewId;
    public final Handler mHandler;
    protected DisplayDecorationSupport mHwcScreenDecorationSupport;
    protected boolean mIsRegistered;
    public final JavaAdapter mJavaAdapter;
    public final ScreenDecorationsLogger mLogger;
    public final OplusPrivacyDotViewController mOplusDotViewController;
    public boolean mPendingConfigChange;
    public boolean mPendingManualConfigUpdate;
    PrivacyDotViewController.ShowingListener mPrivacyDotShowingListener;
    public int mRotation;
    protected DecorProviderFactory mRoundedCornerFactory;
    protected RoundedCornerResDelegateImpl mRoundedCornerResDelegate;
    public final ScreenDecorations$$ExternalSyntheticLambda3 mScreenDecorCommandCallback;
    ScreenDecorHwcLayer mScreenDecorHwcLayer;
    ViewGroup mScreenDecorHwcWindow;
    public final SecureSettings mSecureSettings;
    public final UserTracker.Callback mUserChangedCallback;
    public final UserTracker mUserTracker;
    public final WindowManager mWindowManager;
    public static final boolean DEBUG_DISABLE_SCREEN_DECORATIONS = SystemProperties.getBoolean("debug.disable_screen_decorations", false);
    public static final boolean DEBUG_SCREENSHOT_ROUNDED_CORNERS = SystemProperties.getBoolean("debug.screenshot_rounded_corners", false);
    public static final boolean sToolkitSetFrameRateReadOnly = true;
    public static final int[] DISPLAY_CUTOUT_IDS = {R.id.display_cutout, R.id.display_cutout_left, R.id.display_cutout_right, R.id.display_cutout_bottom};
    public boolean mDebug = DEBUG_SCREENSHOT_ROUNDED_CORNERS;
    public int mDebugColor = -65536;
    protected DebugRoundedCornerDelegate mDebugRoundedCornerDelegate = new DebugRoundedCornerDelegate();
    public int mProviderRefreshToken = 0;
    protected OverlayWindow[] mOverlays = null;
    public int mTintColor = -16777216;
    public final Point mDisplaySize = new Point();
    protected DisplayInfo mDisplayInfo = new DisplayInfo();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.ScreenDecorations$1, reason: invalid class name */
    /* loaded from: classes3.dex */
    public final class AnonymousClass1 implements CameraAvailabilityListener.CameraTransitionCallback {
        public /* synthetic */ ScreenDecorations this$0;

        @Override // com.android.systemui.CameraAvailabilityListener.CameraTransitionCallback
        public final void onApplyCameraProtection(Path path, Rect rect) {
            ScreenDecorations screenDecorations = this.this$0;
            screenDecorations.mLogger.cameraProtectionEvent("onApplyCameraProtection");
            screenDecorations.showCameraProtection(path, rect);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.ScreenDecorations$2, reason: invalid class name */
    /* loaded from: classes3.dex */
    public final class AnonymousClass2 implements PrivacyDotViewController.ShowingListener {
        public /* synthetic */ ScreenDecorations this$0;

        @Override // com.android.systemui.statusbar.events.PrivacyDotViewController.ShowingListener
        public final void onPrivacyDotHidden(View view) {
            this.this$0.updateOverlayWindowVisibilityIfViewExists(view);
        }

        @Override // com.android.systemui.statusbar.events.PrivacyDotViewController.ShowingListener
        public final void onPrivacyDotShown(View view) {
            this.this$0.updateOverlayWindowVisibilityIfViewExists(view);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.ScreenDecorations$3, reason: invalid class name */
    public final class AnonymousClass3 implements DisplayTracker.Callback {
        public /* synthetic */ ScreenDecorations this$0;

        @Override // com.android.systemui.settings.DisplayTracker.Callback
        public final void onDisplayChanged(int i) {
            ScreenDecorations screenDecorations = this.this$0;
            ScreenDecorationsLogger screenDecorationsLogger = screenDecorations.mLogger;
            screenDecorations.mContext.getDisplay().getDisplayInfo(screenDecorations.mDisplayInfo);
            DisplayInfo displayInfo = screenDecorations.mDisplayInfo;
            int i2 = displayInfo.rotation;
            boolean zDisplaySizeChanged = ScreenDecorations.displaySizeChanged(screenDecorations.mDisplaySize, displayInfo);
            if (LogUtil.getNormalDebug()) {
                StringBuilder sbM = RowView$$ExternalSyntheticOutline0.m("onDisplayChanged  isDisplaySizeChanged:", " newSize:", zDisplaySizeChanged);
                sbM.append(screenDecorations.mDisplayInfo.getNaturalWidth());
                sbM.append(",");
                sbM.append(screenDecorations.mDisplayInfo.getNaturalHeight());
                sbM.append(" newRotation:");
                sbM.append(i2);
                sbM.append(" mRotation:");
                sbM.append(screenDecorations.mRotation);
                sbM.append(" newUniqueId:");
                sbM.append(screenDecorations.mDisplayInfo.uniqueId);
                sbM.append(" mDisplayUniqueId:");
                sbM.append(screenDecorations.mDisplayUniqueId);
                LogUtil.d(LogUtil.TAG_STATUSBAR, "ScreenDecorations", sbM.toString());
            }
            if ((screenDecorations.mOverlays != null || screenDecorations.mScreenDecorHwcWindow != null) && (screenDecorations.mRotation != i2 || ScreenDecorations.displaySizeChanged(screenDecorations.mDisplaySize, screenDecorations.mDisplayInfo))) {
                Point point = new Point();
                point.x = screenDecorations.mDisplayInfo.getNaturalWidth();
                point.y = screenDecorations.mDisplayInfo.getNaturalHeight();
                screenDecorations.mPendingConfigChange = true;
                int i3 = screenDecorations.mRotation;
                if (i3 != i2) {
                    screenDecorationsLogger.logRotationChangeDeferred(i3, i2);
                }
                if (!screenDecorations.mDisplaySize.equals(point)) {
                    screenDecorationsLogger.logDisplaySizeChanged(screenDecorations.mDisplaySize, point);
                }
                if (screenDecorations.mOverlays != null) {
                    for (int i4 = 0; i4 < 4; i4++) {
                        OverlayWindow overlayWindow = screenDecorations.mOverlays[i4];
                        if (overlayWindow != null) {
                            ViewGroup rootView = overlayWindow.getRootView();
                            rootView.getViewTreeObserver().addOnPreDrawListener(screenDecorations.new RestartingPreDrawListener(rootView, i4, i2, point));
                            OplusStatusBarDependencyInstance.INSTANCE.getOplusStatusBarDependencyEx().getOplusScreenDecorationsEx().temporarilyHide(rootView, zDisplaySizeChanged);
                        }
                    }
                }
                ViewGroup viewGroup = screenDecorations.mScreenDecorHwcWindow;
                if (viewGroup != null) {
                    viewGroup.getViewTreeObserver().addOnPreDrawListener(screenDecorations.new RestartingPreDrawListener(screenDecorations.mScreenDecorHwcWindow, -1, i2, point));
                }
                ScreenDecorHwcLayer screenDecorHwcLayer = screenDecorations.mScreenDecorHwcLayer;
                if (screenDecorHwcLayer != null) {
                    screenDecorHwcLayer.pendingConfigChange = true;
                }
            }
            if (ScreenDecorations.isOplusPrivacyDotSupported()) {
                OplusPrivacyDotViewController oplusPrivacyDotViewController = screenDecorations.mOplusDotViewController;
                DisplayInfo displayInfo2 = screenDecorations.mDisplayInfo;
                oplusPrivacyDotViewController.onDisplayInfoChanged(displayInfo2.rotation, displayInfo2.getNaturalWidth(), screenDecorations.mDisplayInfo.getNaturalHeight(), screenDecorations.mDisplayInfo.uniqueId);
            }
            String str = screenDecorations.mDisplayInfo.uniqueId;
            if (Objects.equals(str, screenDecorations.mDisplayUniqueId)) {
                return;
            }
            screenDecorations.mDisplayUniqueId = str;
            StatusBarFeatureOption.INSTANCE.getClass();
            DisplayDecorationSupport displayDecorationSupport = (StatusBarFeatureOption.isEnableHardwareRoundCorner() && StatusBarFeatureOption.isRoundCornerSupport()) ? screenDecorations.mContext.getDisplay().getDisplayDecorationSupport() : null;
            screenDecorations.mRoundedCornerResDelegate.updateDisplayUniqueId(str, null);
            if (screenDecorations.hasSameProviders(screenDecorations.getProviders(displayDecorationSupport != null))) {
                DisplayDecorationSupport displayDecorationSupport2 = screenDecorations.mHwcScreenDecorationSupport;
                if (displayDecorationSupport != null ? displayDecorationSupport2 != null && displayDecorationSupport.format == displayDecorationSupport2.format && displayDecorationSupport.alphaInterpretation == displayDecorationSupport2.alphaInterpretation : displayDecorationSupport2 == null) {
                    StringBuilder sb = new StringBuilder("updateOverlay uniqueId:");
                    sb.append(screenDecorations.mDisplayUniqueId);
                    sb.append(", mPendingConfigChange: ");
                    ExpandHelper$$ExternalSyntheticOutline0.m$1(LogUtil.TAG_STATUSBAR, "ScreenDecorations", sb, screenDecorations.mPendingConfigChange);
                    screenDecorations.updateOverlayProviderViews(null);
                    if (screenDecorations.mPendingManualConfigUpdate) {
                        screenDecorations.mPendingManualConfigUpdate = false;
                        screenDecorations.onConfigChanged(screenDecorations.mContext.getResources().getConfiguration());
                        return;
                    }
                    return;
                }
            }
            screenDecorations.mHwcScreenDecorationSupport = displayDecorationSupport;
            LogUtil.i(LogUtil.TAG_STATUSBAR, "ScreenDecorations", "setupDecorations uniqueId:" + screenDecorations.mDisplayUniqueId);
            screenDecorations.removeAllOverlays();
            screenDecorations.setupDecorations();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.ScreenDecorations$5, reason: invalid class name */
    /* loaded from: classes3.dex */
    public final class AnonymousClass5 implements View.OnLayoutChangeListener {
        public /* synthetic */ ViewGroup val$overlayView;

        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            this.val$overlayView.removeOnLayoutChangeListener(this);
            this.val$overlayView.animate().alpha(1.0f).setDuration(1000L).start();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes.dex */
    public class DisplayCutoutView extends DisplayCutoutBaseView {
        public final Rect mBoundingRect;
        public final List mBounds;
        public int mColor;
        public boolean mDebug;
        public final int mInitialPosition;
        public int mPosition;
        public int mRotation;
        public final Rect mTotalBounds;

        public DisplayCutoutView(Context context, int i) {
            super(context);
            this.mBounds = new ArrayList();
            this.mBoundingRect = new Rect();
            this.mTotalBounds = new Rect();
            this.mDebug = false;
            this.mColor = -16777216;
            this.mInitialPosition = i;
            this.paint.setColor(-16777216);
            this.paint.setStyle(Paint.Style.FILL);
            ViewTreeObserver viewTreeObserver = getViewTreeObserver();
            ScreenDecorations$DisplayCutoutView$$ExternalSyntheticLambda0 screenDecorations$DisplayCutoutView$$ExternalSyntheticLambda0 = new ScreenDecorations$DisplayCutoutView$$ExternalSyntheticLambda0();
            screenDecorations$DisplayCutoutView$$ExternalSyntheticLambda0.f$0 = this;
            screenDecorations$DisplayCutoutView$$ExternalSyntheticLambda0.f$1 = i;
            VarHandle.storeStoreFence();
            viewTreeObserver.addOnDrawListener(screenDecorations$DisplayCutoutView$$ExternalSyntheticLambda0);
        }

        public static void boundsFromDirection(int i, Rect rect, DisplayCutout displayCutout) {
            if (i == 3) {
                rect.set(displayCutout.getBoundingRectLeft());
                return;
            }
            if (i == 5) {
                rect.set(displayCutout.getBoundingRectRight());
                return;
            }
            if (i == 48) {
                rect.set(displayCutout.getBoundingRectTop());
            } else if (i != 80) {
                rect.setEmpty();
            } else {
                rect.set(displayCutout.getBoundingRectBottom());
            }
        }

        public final int getGravity(DisplayCutout displayCutout) {
            int i = this.mPosition;
            return i == 0 ? !displayCutout.getBoundingRectLeft().isEmpty() ? 3 : 0 : i == 1 ? !displayCutout.getBoundingRectTop().isEmpty() ? 48 : 0 : i == 3 ? !displayCutout.getBoundingRectBottom().isEmpty() ? 80 : 0 : (i != 2 || displayCutout.getBoundingRectRight().isEmpty()) ? 0 : 5;
        }

        @Override // android.view.View
        public void onMeasure(int i, int i2) {
            if (this.mBounds.isEmpty()) {
                super.onMeasure(i, i2);
                return;
            }
            if (!this.showProtection) {
                setMeasuredDimension(View.resolveSizeAndState(this.mBoundingRect.width(), i, 0), View.resolveSizeAndState(this.mBoundingRect.height(), i2, 0));
                return;
            }
            this.mTotalBounds.set(this.mBoundingRect);
            Rect rect = this.mTotalBounds;
            RectF rectF = this.protectionRect;
            rect.union((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
            setMeasuredDimension(View.resolveSizeAndState(this.mTotalBounds.width(), i, 0), View.resolveSizeAndState(this.mTotalBounds.height(), i2, 0));
        }

        public void setColor(int i) {
            if (i == this.mColor) {
                return;
            }
            this.mColor = i;
            this.paint.setColor(i);
            invalidate();
        }

        public void setDebug(boolean z) {
            this.mDebug = z;
        }

        /* JADX WARN: Removed duplicated region for block: B:25:0x0078  */
        /* JADX WARN: Removed duplicated region for block: B:35:0x00c4  */
        @Override // com.android.systemui.DisplayCutoutBaseView
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void updateCutout() {
            /*
                r5 = this;
                boolean r0 = r5.isAttachedToWindow()
                if (r0 == 0) goto Ld3
                boolean r0 = r5.pendingConfigChange
                if (r0 == 0) goto Lc
                goto Ld3
            Lc:
                int r0 = r5.mInitialPosition
                int r1 = r5.mRotation
                int r0 = com.android.systemui.ScreenDecorations.getBoundPositionFromRotation(r0, r1)
                r5.mPosition = r0
                r5.requestLayout()
                android.view.Display r0 = r5.getDisplay()
                android.view.DisplayInfo r1 = r5.displayInfo
                r0.getDisplayInfo(r1)
                java.util.List r0 = r5.mBounds
                r0.clear()
                android.graphics.Rect r0 = r5.mBoundingRect
                r0.setEmpty()
                android.graphics.Path r0 = r5.cutoutPath
                r0.reset()
                android.content.Context r0 = r5.getContext()
                boolean r0 = com.android.systemui.ScreenDecorations.shouldDrawCutout(r0)
                if (r0 == 0) goto Lc4
                android.view.DisplayInfo r0 = r5.displayInfo
                android.view.DisplayCutout r0 = r0.displayCutout
                r1 = 0
                if (r0 != 0) goto L44
            L42:
                r0 = r1
                goto L76
            L44:
                int r2 = r5.mPosition
                r3 = 1
                if (r2 != 0) goto L53
                android.graphics.Rect r0 = r0.getBoundingRectLeft()
                boolean r0 = r0.isEmpty()
            L51:
                r0 = r0 ^ r3
                goto L76
            L53:
                if (r2 != r3) goto L5e
                android.graphics.Rect r0 = r0.getBoundingRectTop()
                boolean r0 = r0.isEmpty()
                goto L51
            L5e:
                r4 = 3
                if (r2 != r4) goto L6a
                android.graphics.Rect r0 = r0.getBoundingRectBottom()
                boolean r0 = r0.isEmpty()
                goto L51
            L6a:
                r4 = 2
                if (r2 != r4) goto L42
                android.graphics.Rect r0 = r0.getBoundingRectRight()
                boolean r0 = r0.isEmpty()
                goto L51
            L76:
                if (r0 == 0) goto Lc4
                java.util.List r0 = r5.mBounds
                android.view.DisplayInfo r2 = r5.displayInfo
                android.view.DisplayCutout r2 = r2.displayCutout
                java.util.List r2 = r2.getBoundingRects()
                r0.addAll(r2)
                android.graphics.Rect r0 = r5.mBoundingRect
                android.view.DisplayInfo r2 = r5.displayInfo
                android.view.DisplayCutout r2 = r2.displayCutout
                int r3 = r5.getGravity(r2)
                boundsFromDirection(r3, r0, r2)
                android.view.ViewGroup$LayoutParams r0 = r5.getLayoutParams()
                boolean r2 = r0 instanceof android.widget.FrameLayout.LayoutParams
                if (r2 == 0) goto Lad
                android.widget.FrameLayout$LayoutParams r0 = (android.widget.FrameLayout.LayoutParams) r0
                android.view.DisplayInfo r2 = r5.displayInfo
                android.view.DisplayCutout r2 = r2.displayCutout
                int r2 = r5.getGravity(r2)
                int r3 = r0.gravity
                if (r3 == r2) goto Lad
                r0.gravity = r2
                r5.setLayoutParams(r0)
            Lad:
                android.view.DisplayInfo r0 = r5.displayInfo
                android.view.DisplayCutout r0 = r0.displayCutout
                android.graphics.Path r0 = r0.getCutoutPath()
                android.graphics.Path r2 = r5.cutoutPath
                if (r0 == 0) goto Lbd
                r2.set(r0)
                goto Lc0
            Lbd:
                r2.reset()
            Lc0:
                r5.invalidate()
                goto Lc6
            Lc4:
                r1 = 8
            Lc6:
                boolean r0 = r5 instanceof com.android.systemui.FaceScanningOverlay
                if (r0 != 0) goto Ld3
                int r0 = r5.getVisibility()
                if (r1 == r0) goto Ld3
                r5.setVisibility(r1)
            Ld3:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.ScreenDecorations.DisplayCutoutView.updateCutout():void");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class RestartingPreDrawListener implements ViewTreeObserver.OnPreDrawListener {
        public final int mPosition;
        public final Point mTargetDisplaySize;
        public final int mTargetRotation;
        public final View mView;

        public RestartingPreDrawListener(View view, int i, int i2, Point point) {
            this.mView = view;
            this.mTargetRotation = i2;
            this.mTargetDisplaySize = point;
            this.mPosition = i;
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public final boolean onPreDraw() {
            this.mView.getViewTreeObserver().removeOnPreDrawListener(this);
            int i = this.mTargetRotation;
            ScreenDecorations screenDecorations = ScreenDecorations.this;
            if (i == screenDecorations.mRotation && screenDecorations.mDisplaySize.equals(this.mTargetDisplaySize)) {
                int i2 = this.mPosition;
                StringBuilder sbM16m = Bundler$$ExternalSyntheticOutline0.m16m(i2 >= 0 ? ScreenDecorations.getWindowTitleByPos(i2) : "ScreenDecorHwcLayer", " already in target rot ");
                sbM16m.append(this.mTargetRotation);
                sbM16m.append(" and in target resolution ");
                sbM16m.append(this.mTargetDisplaySize.x);
                sbM16m.append(SurfaceAnimValueHolder.PROPERTY_X);
                sbM16m.append(this.mTargetDisplaySize.y);
                sbM16m.append(", allow draw without restarting it");
                Log.i("ScreenDecorations", sbM16m.toString());
                return true;
            }
            ScreenDecorations screenDecorations2 = ScreenDecorations.this;
            screenDecorations2.mPendingConfigChange = false;
            screenDecorations2.updateConfiguration();
            int i3 = this.mPosition;
            StringBuilder sbM16m2 = Bundler$$ExternalSyntheticOutline0.m16m(i3 >= 0 ? ScreenDecorations.getWindowTitleByPos(i3) : "ScreenDecorHwcLayer", " restarting listener fired, restarting draw for rot ");
            sbM16m2.append(ScreenDecorations.this.mRotation);
            sbM16m2.append(", resolution ");
            sbM16m2.append(ScreenDecorations.this.mDisplaySize.x);
            sbM16m2.append(SurfaceAnimValueHolder.PROPERTY_X);
            sbM16m2.append(ScreenDecorations.this.mDisplaySize.y);
            Log.i("ScreenDecorations", sbM16m2.toString());
            this.mView.invalidate();
            return false;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class ValidatingPreDrawListener implements ViewTreeObserver.OnPreDrawListener {
        public final View mView;

        public ValidatingPreDrawListener(View view) {
            this.mView = view;
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public final boolean onPreDraw() {
            ScreenDecorations.this.mContext.getDisplay().getDisplayInfo(ScreenDecorations.this.mDisplayInfo);
            ScreenDecorations screenDecorations = ScreenDecorations.this;
            DisplayInfo displayInfo = screenDecorations.mDisplayInfo;
            int i = displayInfo.rotation;
            if (i == screenDecorations.mRotation && !ScreenDecorations.displaySizeChanged(screenDecorations.mDisplaySize, displayInfo)) {
                return true;
            }
            ScreenDecorations screenDecorations2 = ScreenDecorations.this;
            if (screenDecorations2.mPendingConfigChange) {
                return true;
            }
            if (i != screenDecorations2.mRotation) {
                Log.i("ScreenDecorations", TimerSpan$$ExternalSyntheticOutline0.m(ScreenDecorations.this.mRotation, i, ", but display is at rot ", ". Restarting draw", new StringBuilder("Drawing rot ")));
            }
            ScreenDecorations screenDecorations3 = ScreenDecorations.this;
            if (ScreenDecorations.displaySizeChanged(screenDecorations3.mDisplaySize, screenDecorations3.mDisplayInfo)) {
                Log.i("ScreenDecorations", "Drawing at " + ScreenDecorations.this.mDisplaySize.x + SurfaceAnimValueHolder.PROPERTY_X + ScreenDecorations.this.mDisplaySize.y + ", but display is at " + ScreenDecorations.this.mDisplayInfo.getNaturalWidth() + SurfaceAnimValueHolder.PROPERTY_X + ScreenDecorations.this.mDisplayInfo.getNaturalHeight() + ". Restarting draw");
            }
            this.mView.invalidate();
            return false;
        }
    }

    public ScreenDecorations(Context context, SecureSettings secureSettings, CommandRegistry commandRegistry, UserTracker userTracker, DisplayTracker displayTracker, PrivacyDotViewController privacyDotViewController, PrivacyDotDecorProviderFactory privacyDotDecorProviderFactory, FaceScanningProviderFactory faceScanningProviderFactory, ScreenDecorationsLogger screenDecorationsLogger, FacePropertyRepository facePropertyRepository, JavaAdapter javaAdapter, CameraProtectionLoader cameraProtectionLoader, WindowManager windowManager, ShadeInteractor shadeInteractor, KeyguardInteractor keyguardInteractor, OplusPrivacyDotViewController oplusPrivacyDotViewController, Handler handler, DelayableExecutor delayableExecutor) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mCameraTransitionCallback = anonymousClass1;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        this.mPrivacyDotShowingListener = anonymousClass2;
        ScreenDecorations$$ExternalSyntheticLambda3 screenDecorations$$ExternalSyntheticLambda3 = new ScreenDecorations$$ExternalSyntheticLambda3();
        screenDecorations$$ExternalSyntheticLambda3.f$0 = this;
        VarHandle.storeStoreFence();
        this.mScreenDecorCommandCallback = screenDecorations$$ExternalSyntheticLambda3;
        AnonymousClass6 anonymousClass6 = new AnonymousClass6();
        anonymousClass6.this$0 = this;
        VarHandle.storeStoreFence();
        this.mUserChangedCallback = anonymousClass6;
        this.mContext = context;
        this.mSecureSettings = secureSettings;
        this.mCommandRegistry = commandRegistry;
        this.mUserTracker = userTracker;
        this.mDisplayTracker = displayTracker;
        this.mDotViewController = privacyDotViewController;
        this.mDotFactory = privacyDotDecorProviderFactory;
        this.mFaceScanningFactory = faceScanningProviderFactory;
        this.mCameraProtectionLoader = cameraProtectionLoader;
        this.mFaceScanningViewId = R.id.face_scanning_anim;
        this.mOplusDotViewController = oplusPrivacyDotViewController;
        this.mLogger = screenDecorationsLogger;
        this.mFacePropertyRepository = facePropertyRepository;
        this.mJavaAdapter = javaAdapter;
        this.mWindowManager = windowManager;
        this.mHandler = handler;
        this.mExecutor = delayableExecutor;
    }

    public static boolean displaySizeChanged(Point point, DisplayInfo displayInfo) {
        return (point.x == displayInfo.getNaturalWidth() && point.y == displayInfo.getNaturalHeight()) ? false : true;
    }

    public static int getBoundPositionFromRotation(int i, int i2) {
        int i3 = i - i2;
        return i3 < 0 ? i3 + 4 : i3;
    }

    private WindowManager.LayoutParams getHwcWindowLayoutParams() {
        WindowManager.LayoutParams windowLayoutBaseParams = getWindowLayoutBaseParams();
        windowLayoutBaseParams.width = -1;
        windowLayoutBaseParams.height = -1;
        windowLayoutBaseParams.setTitle("ScreenDecorHwcOverlay");
        if (sToolkitSetFrameRateReadOnly) {
            windowLayoutBaseParams.setFrameRateBoostOnTouchEnabled(false);
            windowLayoutBaseParams.setFrameRatePowerSavingsBalanced(false);
        }
        windowLayoutBaseParams.gravity = 8388659;
        if (!this.mDebug) {
            windowLayoutBaseParams.setColorMode(4);
        }
        return windowLayoutBaseParams;
    }

    public static WindowManager.LayoutParams getWindowLayoutBaseParams() {
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(2024, 536871208, -3);
        int i = layoutParams.privateFlags;
        layoutParams.privateFlags = 536870992 | i;
        if (!DEBUG_SCREENSHOT_ROUNDED_CORNERS) {
            layoutParams.privateFlags = i | 537919568;
        }
        layoutParams.layoutInDisplayCutoutMode = 3;
        layoutParams.setFitInsetsTypes(0);
        layoutParams.privateFlags |= 16777216;
        return layoutParams;
    }

    public static String getWindowTitleByPos(int i) {
        if (i == 0) {
            return "ScreenDecorOverlayLeft";
        }
        if (i == 1) {
            return "ScreenDecorOverlay";
        }
        if (i == 2) {
            return "ScreenDecorOverlayRight";
        }
        if (i == 3) {
            return "ScreenDecorOverlayBottom";
        }
        Path$$ExternalSyntheticBUOutline0.m(ListPopupWindow$$ExternalSyntheticOutline0.m(i, "unknown bound position: "));
        return null;
    }

    public static boolean isOplusDisplaySoftRoundedCornerEnabled(Resources resources, String str) {
        int identifier = resources.getIdentifier("config_oplusDisplaySoftRoundedCornerEnableArray", "array", "oplus");
        int identifier2 = resources.getIdentifier("config_oplusMainDisplaySoftRoundedCornerEnable", "bool", "oplus");
        if (identifier == 0 || identifier2 == 0) {
            LogUtil.w(LogUtil.TAG_STATUSBAR, "ScreenDecorations", TextFieldBuffer$$ExternalSyntheticOutline0.m(identifier, identifier2, "res is null! arrayId=", ", boolId="));
            return true;
        }
        TypedArray typedArray = null;
        try {
            try {
                int displayUniqueIdConfigIndex = DisplayUtils.getDisplayUniqueIdConfigIndex(resources, str);
                TypedArray typedArrayObtainTypedArray = resources.obtainTypedArray(identifier);
                boolean z = (displayUniqueIdConfigIndex < 0 || displayUniqueIdConfigIndex >= typedArrayObtainTypedArray.length()) ? resources.getBoolean(identifier2) : typedArrayObtainTypedArray.getBoolean(displayUniqueIdConfigIndex, true);
                if (typedArrayObtainTypedArray != null) {
                    typedArrayObtainTypedArray.recycle();
                }
                return z;
            } catch (Resources.NotFoundException e) {
                LogUtil.w(LogUtil.TAG_STATUSBAR, "ScreenDecorations", "res not founded! e=" + e);
                if (0 != 0) {
                    typedArray.recycle();
                }
                return true;
            }
        } catch (Throwable th) {
            if (0 != 0) {
                typedArray.recycle();
            }
            throw th;
        }
    }

    public static boolean isOplusPrivacyDotSupported() {
        StatusBarFeatureOption.INSTANCE.getClass();
        return StatusBarFeatureOption.isEnableHardwareRoundCorner() || !StatusBarFeatureOption.isRoundCornerSupport();
    }

    public static boolean shouldDrawCutout(Context context) {
        StatusBarFeatureOption.INSTANCE.getClass();
        return StatusBarFeatureOption.isRoundCornerSupport() && DisplayCutout.getFillBuiltInDisplayCutout(context.getResources(), context.getDisplay().getUniqueId()) && isOplusDisplaySoftRoundedCornerEnabled(context.getResources(), context.getDisplay().getUniqueId());
    }

    @Override // com.android.systemui.CoreStartable, com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        printWriter.println("ScreenDecorations state:");
        PrintWriter printWriterAsIndenting = DumpUtilsKt.asIndenting(printWriter);
        printWriterAsIndenting.increaseIndent();
        StringBuilder sb = new StringBuilder("DEBUG_DISABLE_SCREEN_DECORATIONS:");
        boolean z = DEBUG_DISABLE_SCREEN_DECORATIONS;
        sb.append(z);
        printWriterAsIndenting.println(sb.toString());
        if (z) {
            return;
        }
        printWriterAsIndenting.println("mDebug:" + this.mDebug);
        printWriterAsIndenting.println("mIsPrivacyDotEnabled:" + this.mDotFactory.getHasProviders());
        printWriterAsIndenting.println("shouldOptimizeOverlayVisibility:" + shouldOptimizeVisibility());
        FaceScanningProviderFactory faceScanningProviderFactory = this.mFaceScanningFactory;
        boolean hasProviders = faceScanningProviderFactory.getHasProviders();
        ExpandHelper$$ExternalSyntheticOutline0.m("supportsShowingFaceScanningAnim:", hasProviders, printWriterAsIndenting);
        if (hasProviders) {
            printWriterAsIndenting.increaseIndent();
            StringBuilder sb2 = new StringBuilder("canShowFaceScanningAnim:");
            FaceScanningProviderFactoryImpl faceScanningProviderFactoryImpl = (FaceScanningProviderFactoryImpl) faceScanningProviderFactory;
            sb2.append(faceScanningProviderFactoryImpl.canShowFaceScanningAnim());
            printWriterAsIndenting.println(sb2.toString());
            printWriterAsIndenting.println("shouldShowFaceScanningAnim (at time dump was taken):" + faceScanningProviderFactoryImpl.shouldShowFaceScanningAnim());
            printWriterAsIndenting.decreaseIndent();
        }
        FaceScanningOverlay faceScanningOverlay = (FaceScanningOverlay) getOverlayView(this.mFaceScanningViewId);
        if (faceScanningOverlay != null) {
            faceScanningOverlay.dump(printWriterAsIndenting);
        }
        printWriterAsIndenting.println("mPendingConfigChange:" + this.mPendingConfigChange);
        StringBuilder sb3 = new StringBuilder("softRoundedCornerEnabled:");
        StatusBarFeatureOption.INSTANCE.getClass();
        sb3.append(StatusBarFeatureOption.isRoundCornerSupport());
        printWriterAsIndenting.println(sb3.toString());
        printWriterAsIndenting.println("hardwareRoundedCornerEnabled:" + StatusBarFeatureOption.isEnableHardwareRoundCorner());
        if (this.mHwcScreenDecorationSupport != null) {
            printWriterAsIndenting.increaseIndent();
            printWriterAsIndenting.println("mHwcScreenDecorationSupport:");
            printWriterAsIndenting.increaseIndent();
            printWriterAsIndenting.println("format=" + PixelFormat.formatToString(this.mHwcScreenDecorationSupport.format));
            int i = this.mHwcScreenDecorationSupport.alphaInterpretation;
            printWriterAsIndenting.println("alphaInterpretation=".concat(i != 0 ? i != 1 ? ListPopupWindow$$ExternalSyntheticOutline0.m(i, "Unknown: ") : "MASK" : "COVERAGE"));
            printWriterAsIndenting.decreaseIndent();
            printWriterAsIndenting.decreaseIndent();
        } else {
            printWriterAsIndenting.increaseIndent();
            printWriter.println("mHwcScreenDecorationSupport: null");
            printWriterAsIndenting.decreaseIndent();
        }
        if (this.mScreenDecorHwcLayer != null) {
            printWriterAsIndenting.increaseIndent();
            this.mScreenDecorHwcLayer.dump(printWriterAsIndenting);
            printWriterAsIndenting.decreaseIndent();
        } else {
            printWriterAsIndenting.println("mScreenDecorHwcLayer: null");
        }
        if (this.mOverlays != null) {
            StringBuilder sb4 = new StringBuilder("mOverlays(left,top,right,bottom)=(");
            sb4.append(this.mOverlays[0] != null);
            sb4.append(",");
            sb4.append(this.mOverlays[1] != null);
            sb4.append(",");
            sb4.append(this.mOverlays[2] != null);
            sb4.append(",");
            sb4.append(this.mOverlays[3] != null);
            sb4.append(")");
            printWriterAsIndenting.println(sb4.toString());
            for (int i2 = 0; i2 < 4; i2++) {
                OverlayWindow overlayWindow = this.mOverlays[i2];
                if (overlayWindow != null) {
                    overlayWindow.dump(printWriter, getWindowTitleByPos(i2));
                }
            }
        }
        this.mRoundedCornerResDelegate.dump(printWriter, strArr);
        this.mDebugRoundedCornerDelegate.dump(printWriter);
    }

    public CutoutDecorProviderFactory getCutoutFactory() {
        return OplusStatusBarDependencyInstance.INSTANCE.getOplusStatusBarDependencyEx().getOplusScreenDecorationsEx().getCutoutDecorProviderFactory(this.mContext.getResources(), this.mContext.getDisplay(), this.mRoundedCornerResDelegate);
    }

    @Nullable
    public View getOverlayView(int i) {
        View view;
        OverlayWindow[] overlayWindowArr = this.mOverlays;
        if (overlayWindowArr == null) {
            return null;
        }
        for (OverlayWindow overlayWindow : overlayWindowArr) {
            if (overlayWindow != null && (view = overlayWindow.getView(i)) != null) {
                return view;
            }
        }
        return null;
    }

    public float getPhysicalPixelDisplaySizeRatio() {
        this.mContext.getDisplay().getDisplayInfo(this.mDisplayInfo);
        Display.Mode maximumResolutionDisplayMode = DisplayUtils.getMaximumResolutionDisplayMode(this.mDisplayInfo.supportedModes);
        if (maximumResolutionDisplayMode == null) {
            return 1.0f;
        }
        if (LogUtil.getNormalDebug()) {
            LogUtil.d(LogUtil.TAG_COMMON, "ScreenDecorations", "getPhysicalPixelDisplaySizeRatio, maxDisplayMode：" + maximumResolutionDisplayMode.getPhysicalWidth() + ", " + maximumResolutionDisplayMode.getPhysicalHeight() + ", mDisplayInfo:" + this.mDisplayInfo.getNaturalWidth() + ", " + this.mDisplayInfo.getNaturalHeight());
        }
        return DisplayUtils.getPhysicalPixelDisplaySizeRatio(maximumResolutionDisplayMode.getPhysicalWidth(), maximumResolutionDisplayMode.getPhysicalHeight(), this.mDisplayInfo.getNaturalWidth(), this.mDisplayInfo.getNaturalHeight());
    }

    @NonNull
    public List<DecorProvider> getProviders(boolean z) {
        ArrayList arrayList = new ArrayList(this.mDotFactory.getProviders());
        arrayList.addAll(this.mFaceScanningFactory.getProviders());
        if (!z) {
            if (this.mDebug && this.mDebugRoundedCornerFactory.getHasProviders()) {
                arrayList.addAll(this.mDebugRoundedCornerFactory.getProviders());
            } else {
                arrayList.addAll(this.mRoundedCornerFactory.getProviders());
            }
            arrayList.addAll(this.mCutoutFactory.getProviders());
        }
        arrayList.addAll(OplusStatusBarDependencyInstance.INSTANCE.getOplusStatusBarDependencyEx().getOplusScreenDecorationsEx().getOplusProviders(this.mRoundedCornerResDelegate));
        return arrayList;
    }

    public WindowManager.LayoutParams getWindowLayoutParams(int i) {
        WindowManager.LayoutParams windowLayoutBaseParams = getWindowLayoutBaseParams();
        int boundPositionFromRotation = getBoundPositionFromRotation(i, this.mRotation);
        int i2 = 3;
        windowLayoutBaseParams.width = (boundPositionFromRotation == 1 || boundPositionFromRotation == 3) ? -1 : -2;
        int boundPositionFromRotation2 = getBoundPositionFromRotation(i, this.mRotation);
        windowLayoutBaseParams.height = (boundPositionFromRotation2 == 1 || boundPositionFromRotation2 == 3) ? -2 : -1;
        windowLayoutBaseParams.setTitle(getWindowTitleByPos(i));
        int boundPositionFromRotation3 = getBoundPositionFromRotation(i, this.mRotation);
        if (boundPositionFromRotation3 != 0) {
            if (boundPositionFromRotation3 == 1) {
                i2 = 48;
            } else if (boundPositionFromRotation3 == 2) {
                i2 = 5;
            } else {
                if (boundPositionFromRotation3 != 3) {
                    Path$$ExternalSyntheticBUOutline0.m(ListPopupWindow$$ExternalSyntheticOutline0.m(i, "unknown bound position: "));
                    return null;
                }
                i2 = 80;
            }
        }
        windowLayoutBaseParams.gravity = i2;
        return windowLayoutBaseParams;
    }

    public final int getWindowVisibility(OverlayWindow overlayWindow, boolean z) {
        if (!z) {
            return 0;
        }
        int[] iArr = {R.id.privacy_dot_top_left_container, R.id.privacy_dot_top_right_container, R.id.privacy_dot_bottom_left_container, R.id.privacy_dot_bottom_right_container, this.mFaceScanningViewId};
        for (int i = 0; i < 5; i++) {
            View view = overlayWindow.getView(iArr[i]);
            if (view != null && view.getVisibility() == 0) {
                return 0;
            }
        }
        return 4;
    }

    public boolean hasOverlays() {
        if (this.mOverlays == null) {
            return false;
        }
        for (int i = 0; i < 4; i++) {
            if (this.mOverlays[i] != null) {
                return true;
            }
        }
        this.mOverlays = null;
        return false;
    }

    public boolean hasSameProviders(@NonNull List<DecorProvider> list) {
        ArrayList arrayList = new ArrayList();
        OverlayWindow[] overlayWindowArr = this.mOverlays;
        if (overlayWindowArr != null) {
            for (OverlayWindow overlayWindow : overlayWindowArr) {
                if (overlayWindow != null) {
                    arrayList.addAll(overlayWindow.getViewIds());
                }
            }
        }
        if (arrayList.size() != list.size()) {
            return false;
        }
        Iterator<DecorProvider> it = list.iterator();
        while (it.hasNext()) {
            if (!arrayList.contains(Integer.valueOf(it.next().getViewId()))) {
                return false;
            }
        }
        return true;
    }

    public void hideCameraProtection() {
        FaceScanningOverlay faceScanningOverlay = (FaceScanningOverlay) getOverlayView(this.mFaceScanningViewId);
        if (faceScanningOverlay != null) {
            ScreenDecorations$$ExternalSyntheticLambda4 screenDecorations$$ExternalSyntheticLambda4 = new ScreenDecorations$$ExternalSyntheticLambda4(1);
            screenDecorations$$ExternalSyntheticLambda4.f$0 = this;
            screenDecorations$$ExternalSyntheticLambda4.f$1 = faceScanningOverlay;
            VarHandle.storeStoreFence();
            faceScanningOverlay.setHideOverlayRunnable(screenDecorations$$ExternalSyntheticLambda4);
            faceScanningOverlay.enableShowProtection(false);
        }
        ScreenDecorHwcLayer screenDecorHwcLayer = this.mScreenDecorHwcLayer;
        if (screenDecorHwcLayer != null) {
            screenDecorHwcLayer.enableShowProtection(false);
            return;
        }
        int i = 0;
        for (int i2 : DISPLAY_CUTOUT_IDS) {
            View overlayView = getOverlayView(i2);
            if (overlayView instanceof DisplayCutoutView) {
                i++;
                ((DisplayCutoutView) overlayView).enableShowProtection(false);
            }
        }
        if (i == 0) {
            Log.e("ScreenDecorations", "CutoutView not initialized hideCameraProtection");
        }
    }

    public final void initOverlay(OverlayWindow overlayWindow, List list, boolean z) {
        if (!overlayWindow.hasSameProviders(list)) {
            ScreenDecorations$$ExternalSyntheticLambda5 screenDecorations$$ExternalSyntheticLambda5 = new ScreenDecorations$$ExternalSyntheticLambda5();
            screenDecorations$$ExternalSyntheticLambda5.f$0 = this;
            screenDecorations$$ExternalSyntheticLambda5.f$1 = overlayWindow;
            VarHandle.storeStoreFence();
            list.forEach(screenDecorations$$ExternalSyntheticLambda5);
        }
        overlayWindow.getRootView().setVisibility(getWindowVisibility(overlayWindow, z));
    }

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public final void onConfigChanged(Configuration configuration) {
        if (DEBUG_DISABLE_SCREEN_DECORATIONS) {
            Log.i("ScreenDecorations", "ScreenDecorations is disabled");
            return;
        }
        ScreenDecorations$$ExternalSyntheticLambda1 screenDecorations$$ExternalSyntheticLambda1 = new ScreenDecorations$$ExternalSyntheticLambda1(1);
        screenDecorations$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        ((ExecutorImpl) this.mExecutor).execute(screenDecorations$$ExternalSyntheticLambda1);
    }

    public void onFaceSensorLocationChanged(Point point) {
        this.mLogger.onSensorLocationChanged();
        DelayableExecutor delayableExecutor = this.mExecutor;
        if (delayableExecutor != null) {
            ScreenDecorations$$ExternalSyntheticLambda1 screenDecorations$$ExternalSyntheticLambda1 = new ScreenDecorations$$ExternalSyntheticLambda1(0);
            screenDecorations$$ExternalSyntheticLambda1.f$0 = this;
            VarHandle.storeStoreFence();
            ((ExecutorImpl) delayableExecutor).execute(screenDecorations$$ExternalSyntheticLambda1);
        }
    }

    public final void removeAllOverlays() {
        if (this.mOverlays == null) {
            return;
        }
        for (int i = 0; i < 4; i++) {
            OverlayWindow[] overlayWindowArr = this.mOverlays;
            OverlayWindow overlayWindow = overlayWindowArr[i];
            if (overlayWindow != null && overlayWindowArr != null && overlayWindow != null) {
                this.mWindowManager.removeViewImmediate(overlayWindow.getRootView());
                this.mOverlays[i] = null;
            }
        }
        this.mOverlays = null;
    }

    public final void removeHwcOverlay() {
        ViewGroup viewGroup = this.mScreenDecorHwcWindow;
        if (viewGroup == null) {
            return;
        }
        this.mWindowManager.removeViewImmediate(viewGroup);
        this.mScreenDecorHwcWindow = null;
        this.mScreenDecorHwcLayer = null;
    }

    public void setDebug(boolean z) {
        if (this.mDebug == z) {
            return;
        }
        this.mDebug = z;
        if (!z) {
            this.mDebugRoundedCornerDelegate.removeDebugState();
        }
        ScreenDecorations$$ExternalSyntheticLambda1 screenDecorations$$ExternalSyntheticLambda1 = new ScreenDecorations$$ExternalSyntheticLambda1(3);
        screenDecorations$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        ((ExecutorImpl) this.mExecutor).execute(screenDecorations$$ExternalSyntheticLambda1);
    }

    public void setSize(View view, Size size) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.width = size.getWidth();
        layoutParams.height = size.getHeight();
        view.setLayoutParams(layoutParams);
    }

    /* JADX WARN: Type inference failed for: r0v32, types: [com.android.systemui.ScreenDecorations$4] */
    public final void setupDecorations() {
        View overlayView;
        View overlayView2;
        View overlayView3;
        OverlayWindow[] overlayWindowArr;
        OverlayWindow overlayWindow;
        Trace.beginSection("ScreenDecorations#setupDecorations");
        if (this.mRoundedCornerFactory.getHasProviders() || this.mDebugRoundedCornerFactory.getHasProviders() || this.mCutoutFactory.getHasProviders() || this.mDotFactory.getHasProviders() || this.mFaceScanningFactory.getHasProviders()) {
            List<DecorProvider> providers = getProviders(this.mHwcScreenDecorationSupport != null);
            if (this.mOverlays != null) {
                int[] array = providers.stream().mapToInt(new ScreenDecorations$$ExternalSyntheticLambda11()).toArray();
                for (OverlayWindow overlayWindow2 : this.mOverlays) {
                    if (overlayWindow2 != null) {
                        overlayWindow2.removeRedundantViews(array);
                    }
                }
            }
            if (this.mHwcScreenDecorationSupport == null) {
                removeHwcOverlay();
            } else if (this.mScreenDecorHwcWindow == null) {
                this.mScreenDecorHwcWindow = (ViewGroup) LayoutInflater.from(this.mContext).inflate(R.layout.screen_decor_hwc_layer, (ViewGroup) null);
                ScreenDecorHwcLayer screenDecorHwcLayer = new ScreenDecorHwcLayer(this.mContext, this.mHwcScreenDecorationSupport, this.mDebug);
                this.mScreenDecorHwcLayer = screenDecorHwcLayer;
                this.mScreenDecorHwcWindow.addView(screenDecorHwcLayer, new FrameLayout.LayoutParams(-1, -1, 8388659));
                this.mWindowManager.addView(this.mScreenDecorHwcWindow, getHwcWindowLayoutParams());
                updateHwLayerRoundedCornerExistAndSize();
                updateHwLayerRoundedCornerDrawable();
                ScreenDecorHwcLayer screenDecorHwcLayer2 = this.mScreenDecorHwcLayer;
                if (screenDecorHwcLayer2 != null) {
                    screenDecorHwcLayer2.updateOplusCutoutDrawableExistenceAndSize(shouldDrawCutout(this.mContext), this.mRoundedCornerResDelegate.getTopRoundedSize());
                }
                ScreenDecorHwcLayer screenDecorHwcLayer3 = this.mScreenDecorHwcLayer;
                if (screenDecorHwcLayer3 != null) {
                    screenDecorHwcLayer3.updateOplusCutoutDrawable(this.mRoundedCornerResDelegate.getCutoutDrawable());
                }
                this.mScreenDecorHwcWindow.getViewTreeObserver().addOnPreDrawListener(new ValidatingPreDrawListener(this.mScreenDecorHwcWindow));
            }
            boolean[] zArr = new boolean[4];
            boolean zShouldOptimizeVisibility = shouldOptimizeVisibility();
            while (true) {
                Integer properBound = DecorProviderKt.getProperBound(providers);
                if (properBound == null) {
                    break;
                }
                zArr[properBound.intValue()] = true;
                Pair<List<DecorProvider>, List<DecorProvider>> pairPartitionAlignedBound = DecorProviderKt.partitionAlignedBound(providers, properBound.intValue());
                List<DecorProvider> second = pairPartitionAlignedBound.getSecond();
                int iIntValue = properBound.intValue();
                List<DecorProvider> first = pairPartitionAlignedBound.getFirst();
                if (this.mOverlays == null) {
                    this.mOverlays = new OverlayWindow[4];
                }
                OverlayWindow[] overlayWindowArr2 = this.mOverlays;
                OverlayWindow overlayWindow3 = overlayWindowArr2[iIntValue];
                if (overlayWindow3 != null) {
                    initOverlay(overlayWindow3, first, zShouldOptimizeVisibility);
                } else {
                    overlayWindowArr2[iIntValue] = new OverlayWindow(this.mContext);
                    initOverlay(this.mOverlays[iIntValue], first, zShouldOptimizeVisibility);
                    ViewGroup rootView = this.mOverlays[iIntValue].getRootView();
                    rootView.setSystemUiVisibility(256);
                    rootView.setAlpha(0.0f);
                    rootView.setForceDarkAllowed(false);
                    this.mWindowManager.addView(rootView, getWindowLayoutParams(iIntValue));
                    AnonymousClass5 anonymousClass5 = new AnonymousClass5();
                    anonymousClass5.val$overlayView = rootView;
                    VarHandle.storeStoreFence();
                    rootView.addOnLayoutChangeListener(anonymousClass5);
                    rootView.getRootView().getViewTreeObserver().addOnPreDrawListener(new ValidatingPreDrawListener(rootView.getRootView()));
                }
                providers = second;
            }
            for (int i = 0; i < 4; i++) {
                if (!zArr[i] && (overlayWindowArr = this.mOverlays) != null && (overlayWindow = overlayWindowArr[i]) != null) {
                    this.mWindowManager.removeViewImmediate(overlayWindow.getRootView());
                    this.mOverlays[i] = null;
                }
            }
            OplusStatusBarDependencyInstance.INSTANCE.getOplusStatusBarDependencyEx().getOplusScreenDecorationsEx().setupDecorationsInner(this.mRotation);
            PrivacyDotViewController privacyDotViewController = this.mDotViewController;
            if (!zShouldOptimizeVisibility || isOplusPrivacyDotSupported()) {
                privacyDotViewController.setShowingListener(null);
            } else {
                privacyDotViewController.setShowingListener(this.mPrivacyDotShowingListener);
            }
            View overlayView4 = getOverlayView(R.id.privacy_dot_top_left_container);
            if (overlayView4 != null && (overlayView = getOverlayView(R.id.privacy_dot_top_right_container)) != null && (overlayView2 = getOverlayView(R.id.privacy_dot_bottom_left_container)) != null && (overlayView3 = getOverlayView(R.id.privacy_dot_bottom_right_container)) != null) {
                privacyDotViewController.initialize(overlayView4, overlayView, overlayView2, overlayView3);
            }
        } else {
            removeAllOverlays();
            removeHwcOverlay();
        }
        boolean zHasOverlays = hasOverlays();
        UserTracker userTracker = this.mUserTracker;
        if (!zHasOverlays && this.mScreenDecorHwcWindow == null) {
            AnonymousClass4 anonymousClass4 = this.mColorInversionSetting;
            if (anonymousClass4 != null) {
                anonymousClass4.setListening(false);
            }
            userTracker.removeCallback(this.mUserChangedCallback);
            this.mIsRegistered = false;
        } else if (!this.mIsRegistered) {
            if (this.mColorInversionSetting == null) {
                this.mColorInversionSetting = new UserSettingObserver(this.mSecureSettings, this.mHandler, userTracker.getUserId()) { // from class: com.android.systemui.ScreenDecorations.4
                    @Override // com.android.systemui.qs.UserSettingObserver
                    public final void handleValueChanged(int i2, boolean z) {
                        ScreenDecorations screenDecorations = ScreenDecorations.this;
                        boolean z2 = ScreenDecorations.DEBUG_DISABLE_SCREEN_DECORATIONS;
                        screenDecorations.updateColorInversion(i2);
                    }
                };
            }
            setListening(true);
            onChange(false);
            updateColorInversion(getValue());
            userTracker.addCallback(this.mUserChangedCallback, this.mExecutor);
            this.mIsRegistered = true;
        }
        Trace.endSection();
    }

    public final boolean shouldOptimizeVisibility() {
        if (!this.mDotFactory.getHasProviders() && !this.mFaceScanningFactory.getHasProviders()) {
            return false;
        }
        if (this.mHwcScreenDecorationSupport == null) {
            return (this.mRoundedCornerFactory.getHasProviders() || this.mDebugRoundedCornerFactory.getHasProviders() || this.mCutoutFactory.getHasProviders()) ? false : true;
        }
        return true;
    }

    public void showCameraProtection(@NonNull Path path, @NonNull Rect rect) {
        boolean z = this.mDebug;
        ScreenDecorationsLogger screenDecorationsLogger = this.mLogger;
        if (z || ((FaceScanningProviderFactoryImpl) this.mFaceScanningFactory).shouldShowFaceScanningAnim()) {
            int i = this.mFaceScanningViewId;
            DisplayCutoutView displayCutoutView = (DisplayCutoutView) getOverlayView(i);
            if (displayCutoutView != null) {
                screenDecorationsLogger.cameraProtectionBoundsForScanningOverlay(rect);
                displayCutoutView.setProtection(path, rect);
                displayCutoutView.enableShowProtection(true);
                updateOverlayWindowVisibilityIfViewExists(displayCutoutView.findViewById(i));
                return;
            }
        }
        if (this.mScreenDecorHwcLayer != null) {
            screenDecorationsLogger.hwcLayerCameraProtectionBounds(rect);
            this.mScreenDecorHwcLayer.setProtection(path, rect);
            this.mScreenDecorHwcLayer.enableShowProtection(true);
            return;
        }
        int i2 = 0;
        for (int i3 : DISPLAY_CUTOUT_IDS) {
            View overlayView = getOverlayView(i3);
            if (overlayView instanceof DisplayCutoutView) {
                i2++;
                DisplayCutoutView displayCutoutView2 = (DisplayCutoutView) overlayView;
                screenDecorationsLogger.dcvCameraBounds(i3, rect);
                displayCutoutView2.setProtection(path, rect);
                displayCutoutView2.enableShowProtection(true);
            }
        }
        if (i2 == 0) {
            screenDecorationsLogger.cutoutViewNotInitialized();
        }
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        if (DEBUG_DISABLE_SCREEN_DECORATIONS) {
            Log.i("ScreenDecorations", "ScreenDecorations is disabled");
            return;
        }
        ScreenDecorations$$ExternalSyntheticLambda1 screenDecorations$$ExternalSyntheticLambda1 = new ScreenDecorations$$ExternalSyntheticLambda1(2);
        screenDecorations$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        ((ExecutorImpl) this.mExecutor).execute(screenDecorations$$ExternalSyntheticLambda1);
        ScreenDecorations$$ExternalSyntheticLambda13 screenDecorations$$ExternalSyntheticLambda13 = new ScreenDecorations$$ExternalSyntheticLambda13();
        screenDecorations$$ExternalSyntheticLambda13.f$0 = this;
        VarHandle.storeStoreFence();
        this.mCommandRegistry.registerCommand(ScreenDecorCommand.SCREEN_DECOR_CMD_NAME, screenDecorations$$ExternalSyntheticLambda13);
    }

    public final void startOnScreenDecorationsThread() {
        Trace.beginSection("ScreenDecorations#startOnScreenDecorationsThread");
        this.mContext.getDisplay().getDisplayInfo(this.mDisplayInfo);
        DisplayInfo displayInfo = this.mDisplayInfo;
        this.mRotation = displayInfo.rotation;
        this.mDisplaySize.x = displayInfo.getNaturalWidth();
        this.mDisplaySize.y = this.mDisplayInfo.getNaturalHeight();
        DisplayInfo displayInfo2 = this.mDisplayInfo;
        this.mDisplayUniqueId = displayInfo2.uniqueId;
        this.mDisplayCutout = displayInfo2.displayCutout;
        RoundedCornerResDelegateImpl roundedCornerResDelegateImpl = new RoundedCornerResDelegateImpl(this.mContext.getResources(), this.mDisplayUniqueId);
        this.mRoundedCornerResDelegate = roundedCornerResDelegateImpl;
        roundedCornerResDelegateImpl.setPhysicalPixelDisplaySizeRatio(getPhysicalPixelDisplaySizeRatio());
        OplusStatusBarDependencyInstance oplusStatusBarDependencyInstance = OplusStatusBarDependencyInstance.INSTANCE;
        this.mRoundedCornerFactory = oplusStatusBarDependencyInstance.getOplusStatusBarDependencyEx().getOplusScreenDecorationsEx().getRoundedCornerDecorProviderFactory(this.mRoundedCornerResDelegate);
        this.mDebugRoundedCornerFactory = new RoundedCornerDecorProviderFactory(this.mDebugRoundedCornerDelegate);
        DelayableExecutor delayableExecutor = this.mExecutor;
        if (delayableExecutor != null) {
            oplusStatusBarDependencyInstance.getOplusStatusBarDependencyEx().getOplusScreenDecorationsEx().startOnScreenDecorationsThread(isOplusPrivacyDotSupported());
        }
        this.mCutoutFactory = getCutoutFactory();
        StatusBarFeatureOption.INSTANCE.getClass();
        if (StatusBarFeatureOption.isEnableHardwareRoundCorner() && StatusBarFeatureOption.isRoundCornerSupport()) {
            this.mHwcScreenDecorationSupport = this.mContext.getDisplay().getDisplayDecorationSupport();
        }
        updateHwLayerRoundedCornerDrawable();
        ScreenDecorHwcLayer screenDecorHwcLayer = this.mScreenDecorHwcLayer;
        if (screenDecorHwcLayer != null) {
            screenDecorHwcLayer.updateOplusCutoutDrawable(this.mRoundedCornerResDelegate.getCutoutDrawable());
        }
        setupDecorations();
        if (this.mContext.getResources().getBoolean(R.bool.config_enableDisplayCutoutProtection)) {
            CameraAvailabilityListener cameraAvailabilityListenerBuild = CameraAvailabilityListener.Factory.build(this.mContext, delayableExecutor, this.mCameraProtectionLoader);
            this.mCameraListener = cameraAvailabilityListenerBuild;
            cameraAvailabilityListenerBuild.addTransitionCallback(this.mCameraTransitionCallback);
            this.mCameraListener.startListening();
        }
        AnonymousClass3 anonymousClass3 = new AnonymousClass3();
        anonymousClass3.this$0 = this;
        VarHandle.storeStoreFence();
        this.mDisplayListener = anonymousClass3;
        this.mDisplayTracker.addDisplayChangeCallback(anonymousClass3, new HandlerExecutor(this.mHandler));
        updateConfiguration();
        StateFlow sensorLocation = this.mFacePropertyRepository.getSensorLocation();
        ScreenDecorations$$ExternalSyntheticLambda6 screenDecorations$$ExternalSyntheticLambda6 = new ScreenDecorations$$ExternalSyntheticLambda6();
        screenDecorations$$ExternalSyntheticLambda6.f$0 = this;
        VarHandle.storeStoreFence();
        this.mJavaAdapter.alwaysCollectFlow(sensorLocation, screenDecorations$$ExternalSyntheticLambda6);
        Trace.endSection();
    }

    public final void updateColorInversion(int i) {
        OplusStatusBarDependencyInstance.INSTANCE.getOplusStatusBarDependencyEx().getOplusScreenDecorationsEx().updateColorInversion(i);
        this.mTintColor = i == 1 ? -1 : -16777216;
        if (this.mDebug) {
            int i2 = this.mDebugColor;
            this.mTintColor = i2;
            this.mDebugRoundedCornerDelegate.setColor(i2);
        }
        updateOverlayProviderViews(new Integer[]{Integer.valueOf(this.mFaceScanningViewId), Integer.valueOf(R.id.display_cutout), Integer.valueOf(R.id.display_cutout_left), Integer.valueOf(R.id.display_cutout_right), Integer.valueOf(R.id.display_cutout_bottom), Integer.valueOf(R.id.rounded_corner_top_left), Integer.valueOf(R.id.rounded_corner_top_right), Integer.valueOf(R.id.rounded_corner_bottom_left), Integer.valueOf(R.id.rounded_corner_bottom_right), Integer.valueOf(R.id.one_px_top), Integer.valueOf(R.id.one_px_bottom)});
    }

    public void updateConfiguration() {
        Handler handler = this.mHandler;
        Preconditions.checkState(handler.getLooper().getThread() == Thread.currentThread(), "must call on " + handler.getLooper().getThread() + ", but was " + Thread.currentThread());
        this.mContext.getDisplay().getDisplayInfo(this.mDisplayInfo);
        int i = this.mDisplayInfo.rotation;
        if (this.mRotation != i && !isOplusPrivacyDotSupported()) {
            this.mDotViewController.setNewRotation(i);
        }
        DisplayInfo displayInfo = this.mDisplayInfo;
        DisplayCutout displayCutout = displayInfo.displayCutout;
        if (!this.mPendingConfigChange && (i != this.mRotation || displaySizeChanged(this.mDisplaySize, displayInfo) || !Objects.equals(displayCutout, this.mDisplayCutout))) {
            this.mRotation = i;
            this.mDisplaySize.x = this.mDisplayInfo.getNaturalWidth();
            this.mDisplaySize.y = this.mDisplayInfo.getNaturalHeight();
            this.mDisplayCutout = displayCutout;
            float physicalPixelDisplaySizeRatio = getPhysicalPixelDisplaySizeRatio();
            this.mRoundedCornerResDelegate.setPhysicalPixelDisplaySizeRatio(physicalPixelDisplaySizeRatio);
            this.mDebugRoundedCornerDelegate.setPhysicalPixelDisplaySizeRatio(physicalPixelDisplaySizeRatio);
            ScreenDecorHwcLayer screenDecorHwcLayer = this.mScreenDecorHwcLayer;
            if (screenDecorHwcLayer != null) {
                screenDecorHwcLayer.pendingConfigChange = false;
                screenDecorHwcLayer.updateConfiguration(this.mDisplayUniqueId);
                updateHwLayerRoundedCornerExistAndSize();
                updateHwLayerRoundedCornerDrawable();
                ScreenDecorHwcLayer screenDecorHwcLayer2 = this.mScreenDecorHwcLayer;
                if (screenDecorHwcLayer2 != null) {
                    screenDecorHwcLayer2.updateOplusCutoutDrawableExistenceAndSize(shouldDrawCutout(this.mContext), this.mRoundedCornerResDelegate.getTopRoundedSize());
                }
                ScreenDecorHwcLayer screenDecorHwcLayer3 = this.mScreenDecorHwcLayer;
                if (screenDecorHwcLayer3 != null) {
                    screenDecorHwcLayer3.updateOplusCutoutDrawable(this.mRoundedCornerResDelegate.getCutoutDrawable());
                }
            }
            updateLayoutParams();
            updateOverlayProviderViews(null);
        }
        FaceScanningOverlay faceScanningOverlay = (FaceScanningOverlay) getOverlayView(this.mFaceScanningViewId);
        if (faceScanningOverlay != null) {
            faceScanningOverlay.lockscreenAnimationColor = Utils.getColorAttrDefaultColor(R.attr.wallpaperTextColorAccent, 0, faceScanningOverlay.getContext());
            faceScanningOverlay.onScrimColor = faceScanningOverlay.getContext().getColor(android.R.color.profile_badge_2);
        }
    }

    public final void updateHwLayerRoundedCornerDrawable() {
        if (this.mScreenDecorHwcLayer == null) {
            return;
        }
        Drawable topRoundedDrawable = this.mRoundedCornerResDelegate.getTopRoundedDrawable();
        Drawable bottomRoundedDrawable = this.mRoundedCornerResDelegate.getBottomRoundedDrawable();
        if (this.mDebug && this.mDebugRoundedCornerFactory.getHasProviders()) {
            topRoundedDrawable = this.mDebugRoundedCornerDelegate.getTopRoundedDrawable();
            bottomRoundedDrawable = this.mDebugRoundedCornerDelegate.getBottomRoundedDrawable();
        }
        if (topRoundedDrawable == null && bottomRoundedDrawable == null) {
            return;
        }
        this.mScreenDecorHwcLayer.updateRoundedCornerDrawable(this.mRoundedCornerResDelegate.getTopLeftRoundedDrawable(), this.mRoundedCornerResDelegate.getTopRightRoundedDrawable(), this.mRoundedCornerResDelegate.getBottomLeftRoundedDrawable(), this.mRoundedCornerResDelegate.getBottomRightRoundedDrawable());
    }

    public final void updateHwLayerRoundedCornerExistAndSize() {
        if (this.mScreenDecorHwcLayer == null) {
            return;
        }
        if (this.mDebug && this.mDebugRoundedCornerFactory.getHasProviders()) {
            this.mScreenDecorHwcLayer.updateRoundedCornerExistenceAndSize(this.mDebugRoundedCornerDelegate.getHasTop(), this.mDebugRoundedCornerDelegate.getHasBottom(), this.mDebugRoundedCornerDelegate.getTopRoundedSize(), this.mDebugRoundedCornerDelegate.getBottomRoundedSize());
        } else {
            this.mScreenDecorHwcLayer.updateRoundedCornerExistenceAndSize(this.mRoundedCornerResDelegate.getHasTop(), this.mRoundedCornerResDelegate.getHasBottom(), this.mRoundedCornerResDelegate.getTopRoundedSize(), this.mRoundedCornerResDelegate.getBottomRoundedSize());
        }
    }

    public final void updateLayoutParams() {
        Trace.beginSection("ScreenDecorations#updateLayoutParams");
        ViewGroup viewGroup = this.mScreenDecorHwcWindow;
        if (viewGroup != null) {
            this.mWindowManager.updateViewLayout(viewGroup, getHwcWindowLayoutParams());
        }
        if (this.mOverlays != null) {
            for (int i = 0; i < 4; i++) {
                OverlayWindow overlayWindow = this.mOverlays[i];
                if (overlayWindow != null) {
                    this.mWindowManager.updateViewLayout(overlayWindow.getRootView(), getWindowLayoutParams(i));
                }
            }
            OplusStatusBarDependencyInstance.INSTANCE.getOplusStatusBarDependencyEx().getOplusScreenDecorationsEx().updateLayoutParams(this.mRotation);
        }
        Trace.endSection();
    }

    public void updateOverlayProviderViews(@Nullable Integer[] numArr) {
        Integer[] numArr2;
        OverlayWindow[] overlayWindowArr = this.mOverlays;
        if (overlayWindowArr == null || this.mPendingConfigChange) {
            return;
        }
        this.mProviderRefreshToken++;
        int length = overlayWindowArr.length;
        int i = 0;
        while (i < length) {
            OverlayWindow overlayWindow = overlayWindowArr[i];
            if (overlayWindow == null) {
                numArr2 = numArr;
            } else {
                numArr2 = numArr;
                overlayWindow.onReloadResAndMeasure(numArr2, this.mProviderRefreshToken, this.mRotation, this.mTintColor, this.mDisplayUniqueId);
            }
            i++;
            numArr = numArr2;
        }
    }

    public void updateOverlayWindowVisibilityIfViewExists(@Nullable View view) {
        if (view == null) {
            return;
        }
        ScreenDecorations$$ExternalSyntheticLambda4 screenDecorations$$ExternalSyntheticLambda4 = new ScreenDecorations$$ExternalSyntheticLambda4(0);
        screenDecorations$$ExternalSyntheticLambda4.f$0 = this;
        screenDecorations$$ExternalSyntheticLambda4.f$1 = view;
        VarHandle.storeStoreFence();
        ((ExecutorImpl) this.mExecutor).execute(screenDecorations$$ExternalSyntheticLambda4);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.ScreenDecorations$6, reason: invalid class name */
    /* loaded from: classes3.dex */
    public final class AnonymousClass6 implements UserTracker.Callback {
        public /* synthetic */ ScreenDecorations this$0;

        @Override // com.android.systemui.settings.UserTracker.Callback
        public /* bridge */ /* synthetic */ void onBeforeUserSwitching(int i, Runnable runnable) {
            super.onBeforeUserSwitching(i, runnable);
        }

        @Override // com.android.systemui.settings.UserTracker.Callback
        public /* bridge */ /* synthetic */ void onProfilesChanged(List list) {
            super.onProfilesChanged(list);
        }

        @Override // com.android.systemui.settings.UserTracker.Callback
        public final void onUserChanged(int i, Context context) {
            ScreenDecorations screenDecorations = this.this$0;
            screenDecorations.mLogger.logUserSwitched(i);
            screenDecorations.mColorInversionSetting.setUserId(i);
            screenDecorations.updateColorInversion(screenDecorations.mColorInversionSetting.getValue());
        }

        @Override // com.android.systemui.settings.UserTracker.Callback
        public /* bridge */ /* synthetic */ void onUserChanging(int i, Context context) {
            super.onUserChanging(i, context);
        }

        @Override // com.android.systemui.settings.UserTracker.Callback
        public /* bridge */ /* synthetic */ void onUserChanging(int i, Context context, Runnable runnable) {
            super.onUserChanging(i, context, runnable);
        }
    }
}
