package com.android.wm.shell.startingsurface;

import android.annotation.NonNull;
import android.annotation.Nullable;
import android.app.ActivityManager;
import android.app.ActivityThread;
import android.app.Application;
import android.app.UiModeManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.drawable.AdaptiveIconDrawable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.hardware.display.DisplayManager;
import android.net.Uri;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.Process;
import android.os.SystemClock;
import android.os.Trace;
import android.os.UserHandle;
import android.util.ArrayMap;
import android.util.DisplayMetrics;
import android.util.Slog;
import android.view.ContextThemeWrapper;
import android.view.Display;
import android.view.SurfaceControl;
import android.view.WindowManager;
import android.window.OplusStartingWindowExtendedInfo;
import android.window.SplashScreenView;
import android.window.StartingWindowInfo;
import androidx.car.app.SurfaceContainer$$ExternalSyntheticOutline0;
import com.android.internal.R$styleable;
import com.android.internal.annotations.VisibleForTesting;
import com.android.internal.graphics.palette.Palette;
import com.android.internal.graphics.palette.Quantizer;
import com.android.internal.graphics.palette.VariationalKMeansQuantizer;
import com.android.internal.policy.PhoneWindow;
import com.android.internal.protolog.ProtoLogImpl_938057023;
import com.android.internal.util.ContrastColorUtil;
import com.android.launcher3.icons.BaseIconFactory;
import com.android.launcher3.icons.IconProvider;
import com.android.settingslib.media.InfoMediaManager$$ExternalSyntheticLambda4;
import com.android.systemui.keyguard.KeyguardService$$ExternalSyntheticOutline0;
import com.android.systemui.locationbutton.ui.session.LocationButtonSession$setPadding$1$$ExternalSyntheticOutline0;
import com.android.wm.shell.R;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.shared.TransactionPool;
import com.android.wm.shell.startingsurface.SplashscreenContentDrawer;
import com.android.wm.shell.sysui.ShellController;
import com.android.wm.shell.sysui.UserChangeListener;
import com.oplus.transition.OplusAnimationController;
import java.lang.invoke.VarHandle;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;
import java.util.function.IntPredicate;
import java.util.function.IntSupplier;
import java.util.function.Supplier;
import java.util.function.UnaryOperator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class SplashscreenContentDrawer {
    static final long MAX_ANIMATION_DURATION = 500;
    static final long MINIMAL_ANIMATION_DURATION = 400;
    private static final String TAG = "ShellStartingWindow";
    static final long TIME_WINDOW_DURATION = 100;
    private static StartingSurfaceDrawerExt mExt = new StartingSurfaceDrawerExt();
    private int mBrandingImageHeight;
    private int mBrandingImageWidth;
    private final boolean mCanUseAppIconForSplashScreen;

    @VisibleForTesting
    final ColorCache mColorCache;
    private final Context mContext;
    private int mDefaultIconSize;
    private float mEnlargeForegroundIconThreshold;
    private int mForceInvertState;

    @Nullable
    private final UiModeManager.ForceInvertStateChangeListener mForceInvertStateChangeListener;
    private final HighResIconProvider mHighResIconProvider;
    private int mIconSize;
    private int mLastPackageContextConfigHash;
    private int mMainWindowShiftLength;
    private final long mMinimumIconShowDuration;
    private float mNoBackgroundScale;
    private final Handler mSplashscreenWorkerHandler;
    private final SplashScreenWindowAttrs mTmpAttrs = new SplashScreenWindowAttrs();
    private final TransactionPool mTransactionPool;
    private UiModeManager mUiModeManager;
    private UserChangeListener mUserChangeListener;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    class HighResIconProvider {
        private boolean mLoadInDetail;
        private final Context mSharedContext;
        private final IconProvider mSharedIconProvider;
        private Context mStandaloneContext;
        private IconProvider mStandaloneIconProvider;

        public HighResIconProvider(Context context, IconProvider iconProvider) {
            this.mSharedContext = context;
            this.mSharedIconProvider = iconProvider;
        }

        private Drawable loadFromStandalone(ActivityInfo activityInfo, int i, int i2, boolean z, boolean z2, boolean z3) throws PackageManager.NameNotFoundException {
            Resources resourcesForApplication;
            if (this.mStandaloneContext == null) {
                this.mStandaloneContext = this.mSharedContext.createConfigurationContext(this.mSharedContext.getResources().getConfiguration());
                this.mStandaloneIconProvider = new IconProvider(this.mStandaloneContext);
            }
            try {
                resourcesForApplication = this.mStandaloneContext.getPackageManager().getResourcesForApplication(activityInfo.applicationInfo);
            } catch (PackageManager.NameNotFoundException | Resources.NotFoundException unused) {
                resourcesForApplication = null;
            }
            if (resourcesForApplication != null) {
                updateResourcesDpi(resourcesForApplication, i2);
            }
            Drawable iconExt = StartingWindowControllerExt.getManager().getIconExt(this.mStandaloneContext, activityInfo, i2, z, z2, z3);
            this.mLoadInDetail = true;
            if (resourcesForApplication != null) {
                updateResourcesDpi(resourcesForApplication, i);
            }
            return iconExt;
        }

        private void updateResourcesDpi(Resources resources, int i) {
            Configuration configuration = resources.getConfiguration();
            DisplayMetrics displayMetrics = resources.getDisplayMetrics();
            configuration.densityDpi = i;
            displayMetrics.densityDpi = i;
            resources.updateConfiguration(configuration, displayMetrics);
        }

        public Drawable getIcon(ActivityInfo activityInfo, int i, int i2, boolean z, boolean z2, boolean z3) {
            this.mLoadInDetail = false;
            Drawable iconExt = (i >= i2 || i >= 320) ? StartingWindowControllerExt.getManager().getIconExt(this.mSharedContext, activityInfo, i2, z, z2, z3) : loadFromStandalone(activityInfo, i, i2, z, z2, z3);
            return iconExt == null ? this.mSharedContext.getPackageManager().getDefaultActivityIcon() : iconExt;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public class SplashScreenWindowAttrs {
        int mWindowBgResId = 0;
        int mWindowBgColor = 0;
        Drawable mWindowBgImage = null;
        Drawable mSplashScreenIcon = null;
        Drawable mBrandingImage = null;
        int mIconBgColor = 0;
        int uiMode = 0;

        public void copyFrom(SplashScreenWindowAttrs splashScreenWindowAttrs) {
            this.mWindowBgResId = splashScreenWindowAttrs.mWindowBgResId;
            this.mWindowBgImage = splashScreenWindowAttrs.mWindowBgImage;
            this.mWindowBgColor = splashScreenWindowAttrs.mWindowBgColor;
            this.mSplashScreenIcon = splashScreenWindowAttrs.mSplashScreenIcon;
            this.mBrandingImage = splashScreenWindowAttrs.mBrandingImage;
            this.mIconBgColor = splashScreenWindowAttrs.mIconBgColor;
            this.uiMode = splashScreenWindowAttrs.uiMode;
        }

        public Drawable getWindowBgImage(Context context) {
            int i;
            int i2 = context.getResources().getConfiguration().uiMode;
            if ((this.mWindowBgImage == null || i2 != this.uiMode) && (i = this.mWindowBgResId) != 0) {
                this.mWindowBgImage = context.getDrawable(i);
                this.uiMode = i2;
            }
            return this.mWindowBgImage;
        }

        public boolean hasWindowBgImage(Context context) {
            Drawable windowBgImage = getWindowBgImage(context);
            if (windowBgImage == null) {
                return false;
            }
            if (windowBgImage instanceof BitmapDrawable) {
                return true;
            }
            if (windowBgImage instanceof LayerDrawable) {
                return ((LayerDrawable) windowBgImage).getDrawable(0) instanceof BitmapDrawable;
            }
            return false;
        }

        public boolean isWindowAttrsDefault() {
            return this.mWindowBgColor == 0 && this.mSplashScreenIcon == null && this.mBrandingImage == null && this.mIconBgColor == 0;
        }

        public void reset() {
            this.mWindowBgResId = 0;
            this.mWindowBgColor = 0;
            this.mWindowBgImage = null;
            this.mSplashScreenIcon = null;
            this.mBrandingImage = null;
            this.mIconBgColor = 0;
            this.uiMode = 0;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("SplashScreenWindowAttrs{ mWindowBgResId: ");
            sb.append(Integer.toHexString(this.mWindowBgResId));
            sb.append(", mWindowBgColor: ");
            sb.append(Integer.toHexString(this.mWindowBgColor));
            sb.append(", mWindowBgImage: ");
            sb.append(this.mWindowBgImage != null);
            sb.append(", mSplashScreenIcon: ");
            sb.append(this.mSplashScreenIcon != null);
            sb.append(", mBrandingImage: ");
            sb.append(this.mBrandingImage != null);
            sb.append(", mIconBgColor: ");
            sb.append(Integer.toHexString(this.mIconBgColor));
            sb.append(", uiMode: ");
            return SurfaceContainer$$ExternalSyntheticOutline0.m(this.uiMode, "}", sb);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    class SplashViewBuilder {
        private final ActivityInfo mActivityInfo;
        private boolean mAllowHandleSolidColor;
        private final Context mContext;
        private Drawable[] mFinalIconDrawables;
        private int mFinalIconSize;
        private boolean mForceBigIcon;
        private boolean mIsSupportSplashScreenPreview;
        private boolean mIsSystemApp;
        private Drawable mOverlayDrawable;
        private int mSuggestType;
        private int mThemeColor;
        private Consumer<Runnable> mUiThreadInitTask;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* loaded from: classes7.dex */
        class ShapeIconFactory extends BaseIconFactory {
            public ShapeIconFactory(SplashViewBuilder splashViewBuilder, Context context, int i, int i2) {
                super(context, i, i2);
            }
        }

        public SplashViewBuilder(@NonNull Context context, @NonNull ActivityInfo activityInfo) {
            this.mFinalIconSize = SplashscreenContentDrawer.this.mIconSize;
            this.mContext = context;
            this.mActivityInfo = activityInfo;
        }

        private void createIconDrawable(Drawable drawable, boolean z, boolean z2) {
            SplashscreenContentDrawer splashscreenContentDrawer = SplashscreenContentDrawer.this;
            if (z) {
                this.mFinalIconDrawables = SplashscreenIconDrawableFactory.makeLegacyIconDrawable(drawable, splashscreenContentDrawer.mDefaultIconSize, this.mFinalIconSize, z2, SplashscreenContentDrawer.this.mSplashscreenWorkerHandler);
            } else {
                this.mFinalIconDrawables = SplashscreenIconDrawableFactory.makeIconDrawable(splashscreenContentDrawer.mTmpAttrs.mIconBgColor, this.mThemeColor, drawable, SplashscreenContentDrawer.this.mDefaultIconSize, this.mFinalIconSize, z2, SplashscreenContentDrawer.this.mSplashscreenWorkerHandler);
            }
        }

        private SplashScreenView fillViewWithIcon(int i, @Nullable Drawable[] drawableArr, Consumer<Runnable> consumer) {
            Drawable drawable;
            KeyguardService$$ExternalSyntheticOutline0.m(i, "inconsize = ", "ShellStartingWindow");
            Drawable drawable2 = null;
            if (drawableArr != null) {
                drawable = drawableArr.length > 0 ? drawableArr[0] : null;
                if (drawableArr.length > 1) {
                    drawable2 = drawableArr[1];
                }
            } else {
                drawable = null;
            }
            Trace.traceBegin(32L, "fillViewWithIcon");
            SplashScreenView.Builder allowHandleSolidColor = new SplashScreenView.Builder(SplashscreenContentDrawer.this.createViewContextWrapper(this.mContext)).setBackgroundColor(this.mThemeColor).setOverlayDrawable(this.mOverlayDrawable).setIconSize(i).setIconBackground(drawable2).setCenterViewDrawable(drawable).setUiThreadInitConsumer(consumer).setAllowHandleSolidColor(this.mAllowHandleSolidColor);
            if (this.mSuggestType == 1 && SplashscreenContentDrawer.this.mTmpAttrs.mBrandingImage != null) {
                allowHandleSolidColor.setBrandingDrawable(SplashscreenContentDrawer.this.mTmpAttrs.mBrandingImage, SplashscreenContentDrawer.this.mBrandingImageWidth, SplashscreenContentDrawer.this.mBrandingImageHeight);
            }
            SplashScreenView splashScreenViewBuild = allowHandleSolidColor.build();
            Trace.traceEnd(32L);
            return splashScreenViewBuild;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ DrawableColorTester lambda$processAdaptiveIcon$0(Drawable drawable) {
            return new DrawableColorTester(drawable, 2);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ DrawableColorTester lambda$processAdaptiveIcon$1(AdaptiveIconDrawable adaptiveIconDrawable) {
            return new DrawableColorTester(adaptiveIconDrawable.getBackground());
        }

        private boolean processAdaptiveIcon(Drawable drawable) {
            int i = 0;
            if (!(drawable instanceof AdaptiveIconDrawable)) {
                return false;
            }
            Trace.traceBegin(32L, "processAdaptiveIcon");
            AdaptiveIconDrawable adaptiveIconDrawable = (AdaptiveIconDrawable) drawable;
            Drawable foreground = adaptiveIconDrawable.getForeground();
            ColorCache colorCache = SplashscreenContentDrawer.this.mColorCache;
            ActivityInfo activityInfo = this.mActivityInfo;
            String str = activityInfo.packageName;
            int iconResource = activityInfo.getIconResource();
            int i2 = SplashscreenContentDrawer.this.mLastPackageContextConfigHash;
            SplashscreenContentDrawer$SplashViewBuilder$$ExternalSyntheticLambda0 splashscreenContentDrawer$SplashViewBuilder$$ExternalSyntheticLambda0 = new SplashscreenContentDrawer$SplashViewBuilder$$ExternalSyntheticLambda0(i);
            splashscreenContentDrawer$SplashViewBuilder$$ExternalSyntheticLambda0.f$0 = foreground;
            VarHandle.storeStoreFence();
            SplashscreenContentDrawer$SplashViewBuilder$$ExternalSyntheticLambda0 splashscreenContentDrawer$SplashViewBuilder$$ExternalSyntheticLambda02 = new SplashscreenContentDrawer$SplashViewBuilder$$ExternalSyntheticLambda0(1);
            splashscreenContentDrawer$SplashViewBuilder$$ExternalSyntheticLambda02.f$0 = adaptiveIconDrawable;
            VarHandle.storeStoreFence();
            ColorCache.IconColor iconColor = colorCache.getIconColor(str, iconResource, i2, splashscreenContentDrawer$SplashViewBuilder$$ExternalSyntheticLambda0, splashscreenContentDrawer$SplashViewBuilder$$ExternalSyntheticLambda02);
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_STARTING_WINDOW_enabled[0]) {
                ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_STARTING_WINDOW, -75961434200786365L, 240L, String.valueOf(Integer.toHexString(iconColor.mFgColor)), String.valueOf(Integer.toHexString(iconColor.mBgColor)), Boolean.valueOf(iconColor.mIsBgComplex), Boolean.valueOf(iconColor.mReuseCount > 0), String.valueOf(Integer.toHexString(this.mThemeColor)));
            }
            if (foreground == null || iconColor.mIsBgComplex || SplashscreenContentDrawer.this.mTmpAttrs.mIconBgColor != 0 || (!SplashscreenContentDrawer.isRgbSimilarInHsv(this.mThemeColor, iconColor.mBgColor) && (!iconColor.mIsBgGrayscale || SplashscreenContentDrawer.isRgbSimilarInHsv(this.mThemeColor, iconColor.mFgColor)))) {
                if (ProtoLogImpl_938057023.Cache.WM_SHELL_STARTING_WINDOW_enabled[0]) {
                    ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_STARTING_WINDOW, 5477106358074685500L, 0L, null);
                }
                createIconDrawable(drawable, false, SplashscreenContentDrawer.this.mHighResIconProvider.mLoadInDetail);
            } else {
                if (ProtoLogImpl_938057023.Cache.WM_SHELL_STARTING_WINDOW_enabled[0]) {
                    ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_STARTING_WINDOW, -651562876532081491L, 0L, null);
                }
                this.mFinalIconSize = (int) ((SplashscreenContentDrawer.this.mIconSize * (iconColor.mFgNonTranslucentRatio < SplashscreenContentDrawer.this.mEnlargeForegroundIconThreshold ? SplashscreenContentDrawer.this.mNoBackgroundScale : 1.0f)) + 0.5f);
                createIconDrawable(foreground, false, SplashscreenContentDrawer.this.mHighResIconProvider.mLoadInDetail);
            }
            Trace.traceEnd(32L);
            return true;
        }

        public SplashScreenView build() {
            String str;
            int i = this.mSuggestType;
            if ((i == 3 || i == 4) && (SplashscreenContentDrawer.this.mTmpAttrs.mSplashScreenIcon == null || (str = this.mActivityInfo.packageName) == null || !str.equals("com.oplus.pscanvas"))) {
                this.mFinalIconSize = 0;
            } else {
                Drawable drawable = SplashscreenContentDrawer.this.mTmpAttrs.mSplashScreenIcon;
                SplashscreenContentDrawer splashscreenContentDrawer = SplashscreenContentDrawer.this;
                if (drawable != null) {
                    Drawable drawable2 = splashscreenContentDrawer.mTmpAttrs.mSplashScreenIcon;
                    if (SplashscreenContentDrawer.this.mTmpAttrs.mIconBgColor == 0 || SplashscreenContentDrawer.this.mTmpAttrs.mIconBgColor == this.mThemeColor) {
                        this.mFinalIconSize = (int) (SplashscreenContentDrawer.this.mNoBackgroundScale * this.mFinalIconSize);
                    }
                    StringBuilder sb = new StringBuilder("SplashScreenView build mIconBgColor:");
                    sb.append(SplashscreenContentDrawer.this.mTmpAttrs.mIconBgColor);
                    sb.append(", mThemeColor:");
                    LocationButtonSession$setPadding$1$$ExternalSyntheticOutline0.m(this.mThemeColor, "ShellStartingWindow", sb);
                    String str2 = this.mActivityInfo.packageName;
                    if (str2 == null || !str2.equals("com.oplus.pscanvas")) {
                        createIconDrawable(drawable2, false, false);
                    } else {
                        createIconDrawable(drawable2, true, false);
                    }
                } else {
                    float f = splashscreenContentDrawer.mIconSize / SplashscreenContentDrawer.this.mDefaultIconSize;
                    int i2 = this.mContext.getResources().getConfiguration().densityDpi;
                    int i3 = (int) ((SplashscreenContentDrawer.this.mNoBackgroundScale * i2 * f) + 0.5f);
                    OplusShellStartingWindowUtils.formatLogDIfNeeded("getIcon iconSize: %d, iconScale: %f, densityDpi: %d, scaledIconDpi: %d, ar: %s", Integer.valueOf(SplashscreenContentDrawer.this.mIconSize), Float.valueOf(f), Integer.valueOf(i2), Integer.valueOf(i3), this.mActivityInfo);
                    Trace.traceBegin(32L, "getIcon");
                    Drawable icon = SplashscreenContentDrawer.this.mHighResIconProvider.getIcon(this.mActivityInfo, i2, i3, this.mIsSystemApp, this.mIsSupportSplashScreenPreview, this.mForceBigIcon);
                    Trace.traceEnd(32L);
                    if (!processAdaptiveIcon(icon)) {
                        if (ProtoLogImpl_938057023.Cache.WM_SHELL_STARTING_WINDOW_enabled[0]) {
                            ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_STARTING_WINDOW, 943133194207638789L, 0L, null);
                        }
                        Trace.traceBegin(32L, "legacy_icon_factory");
                        Bitmap bitmapCreateScaledBitmap = new ShapeIconFactory(this, SplashscreenContentDrawer.this.mContext, i3, this.mFinalIconSize).createScaledBitmap(icon, 0);
                        Trace.traceEnd(32L);
                        createIconDrawable(new BitmapDrawable(bitmapCreateScaledBitmap), true, SplashscreenContentDrawer.this.mHighResIconProvider.mLoadInDetail);
                    }
                }
            }
            return fillViewWithIcon(this.mFinalIconSize, this.mFinalIconDrawables, this.mUiThreadInitTask);
        }

        public SplashViewBuilder chooseStyle(int i) {
            this.mSuggestType = i;
            return this;
        }

        public SplashViewBuilder overlayDrawable(Drawable drawable) {
            this.mOverlayDrawable = drawable;
            return this;
        }

        public SplashViewBuilder setAllowHandleSolidColor(boolean z) {
            this.mAllowHandleSolidColor = z;
            return this;
        }

        public SplashViewBuilder setForceBigIcon(boolean z) {
            this.mForceBigIcon = z;
            return this;
        }

        public SplashViewBuilder setSupportSplashScreenPreview(boolean z) {
            this.mIsSupportSplashScreenPreview = z;
            return this;
        }

        public SplashViewBuilder setSystemApp(boolean z) {
            this.mIsSystemApp = z;
            return this;
        }

        public SplashViewBuilder setUiThreadInitConsumer(Consumer<Runnable> consumer) {
            this.mUiThreadInitTask = consumer;
            return this;
        }

        public SplashViewBuilder setWindowBGColor(int i) {
            this.mThemeColor = i;
            return this;
        }
    }

    public SplashscreenContentDrawer(Context context, IconProvider iconProvider, TransactionPool transactionPool, long j, ShellController shellController) {
        SplashscreenContentDrawer$$ExternalSyntheticLambda0 splashscreenContentDrawer$$ExternalSyntheticLambda0 = new SplashscreenContentDrawer$$ExternalSyntheticLambda0();
        splashscreenContentDrawer$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.mForceInvertStateChangeListener = splashscreenContentDrawer$$ExternalSyntheticLambda0;
        this.mUiModeManager = null;
        this.mContext = context;
        this.mHighResIconProvider = new HighResIconProvider(context, iconProvider);
        this.mTransactionPool = transactionPool;
        this.mMinimumIconShowDuration = j;
        HandlerThread handlerThread = new HandlerThread("wmshell.splashworker", -10);
        handlerThread.start();
        Handler threadHandler = handlerThread.getThreadHandler();
        this.mSplashscreenWorkerHandler = threadHandler;
        this.mColorCache = new ColorCache(context, threadHandler);
        this.mCanUseAppIconForSplashScreen = context.getResources().getBoolean(R.bool.config_canUseAppIconForSplashScreen);
        UserChangeListener userChangeListener = new UserChangeListener() { // from class: com.android.wm.shell.startingsurface.SplashscreenContentDrawer.1
            @Override // com.android.wm.shell.sysui.UserChangeListener
            public void onUserChanged(int i, @NonNull Context context2) {
                if (SplashscreenContentDrawer.this.mUiModeManager != null) {
                    SplashscreenContentDrawer.this.mUiModeManager.removeForceInvertStateChangeListener(SplashscreenContentDrawer.this.mForceInvertStateChangeListener);
                }
                SplashscreenContentDrawer.this.mUiModeManager = (UiModeManager) context2.getSystemService(UiModeManager.class);
                if (SplashscreenContentDrawer.this.mUiModeManager != null) {
                    SplashscreenContentDrawer splashscreenContentDrawer = SplashscreenContentDrawer.this;
                    splashscreenContentDrawer.mForceInvertState = splashscreenContentDrawer.mUiModeManager.getForceInvertState();
                    UiModeManager uiModeManager = SplashscreenContentDrawer.this.mUiModeManager;
                    Handler handler = SplashscreenContentDrawer.this.mSplashscreenWorkerHandler;
                    Objects.requireNonNull(handler);
                    InfoMediaManager$$ExternalSyntheticLambda4 infoMediaManager$$ExternalSyntheticLambda4 = new InfoMediaManager$$ExternalSyntheticLambda4();
                    infoMediaManager$$ExternalSyntheticLambda4.f$0 = handler;
                    VarHandle.storeStoreFence();
                    uiModeManager.addForceInvertStateChangeListener(infoMediaManager$$ExternalSyntheticLambda4, SplashscreenContentDrawer.this.mForceInvertStateChangeListener);
                }
            }
        };
        this.mUserChangeListener = userChangeListener;
        shellController.addUserChangeListener(userChangeListener);
    }

    private boolean canUseIcon(StartingWindowInfo startingWindowInfo) {
        return (!this.mCanUseAppIconForSplashScreen && this.mTmpAttrs.mSplashScreenIcon == null && (startingWindowInfo.startingWindowTypeParameter & 512) == 0) ? false : true;
    }

    public static Context createContext(Context context, StartingWindowInfo startingWindowInfo, int i, @StartingWindowInfo.StartingWindowType int i2, DisplayManager displayManager) {
        String str;
        ActivityManager.RunningTaskInfo runningTaskInfo = startingWindowInfo.taskInfo;
        ActivityInfo activityInfo = startingWindowInfo.targetActivityInfo;
        if (activityInfo == null) {
            activityInfo = runningTaskInfo.topActivityInfo;
        }
        ActivityInfo activityInfo2 = activityInfo;
        if (activityInfo2 == null || (str = activityInfo2.packageName) == null) {
            return null;
        }
        int i3 = runningTaskInfo.displayId;
        int i4 = runningTaskInfo.taskId;
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_STARTING_WINDOW_enabled[0]) {
            ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_STARTING_WINDOW, -3363243702063253373L, 80L, String.valueOf(str), String.valueOf(Integer.toHexString(i)), Long.valueOf(i4), Long.valueOf(i2));
        }
        Display display = displayManager.getDisplay(i3);
        if (display == null) {
            return null;
        }
        Context contextCreateDisplayContext = i3 == 0 ? context : context.createDisplayContext(display);
        if (contextCreateDisplayContext == null) {
            return null;
        }
        if (i != contextCreateDisplayContext.getThemeResId()) {
            try {
                if (contextCreateDisplayContext.getResources() == null) {
                    Slog.w("ShellStartingWindow", "Failed setTheme due to resources is null");
                    return null;
                }
                contextCreateDisplayContext = contextCreateDisplayContext.createPackageContextAsUser(activityInfo2.packageName, 4, UserHandle.of(runningTaskInfo.userId));
                contextCreateDisplayContext.setTheme(i);
            } catch (PackageManager.NameNotFoundException e) {
                Slog.w("ShellStartingWindow", "Failed creating package context with package name " + activityInfo2.packageName + " for user " + runningTaskInfo.userId, e);
                return null;
            }
        }
        Configuration configuration = runningTaskInfo.getConfiguration();
        if ((configuration.uiMode & 48) != (contextCreateDisplayContext.getResources().getConfiguration().uiMode & 48)) {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_STARTING_WINDOW_enabled[0]) {
                ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_STARTING_WINDOW, 6600937306632370785L, 0L, String.valueOf(configuration));
            }
            contextCreateDisplayContext = contextCreateDisplayContext.createConfigurationContext(configuration);
            if (contextCreateDisplayContext.getResources() == null) {
                Slog.w("ShellStartingWindow", "Failed setTheme due to resources is null by overrideContext");
                return null;
            }
            contextCreateDisplayContext.setTheme(i);
        }
        return contextCreateDisplayContext;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Drawable createDefaultBackgroundDrawable() {
        return new ColorDrawable(getSystemBGColor());
    }

    public static WindowManager.LayoutParams createLayoutParameters(Context context, StartingWindowInfo startingWindowInfo, @StartingWindowInfo.StartingWindowType int i, CharSequence charSequence, int i2, IBinder iBinder) {
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(3);
        layoutParams.setFitInsetsSides(0);
        layoutParams.setFitInsetsTypes(0);
        layoutParams.format = i2;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(R$styleable.Window);
        int i3 = typedArrayObtainStyledAttributes.getBoolean(14, false) ? android.R.bool.config_cecSetMenuLanguageEnabled_default : android.R.attr.transcriptMode;
        if (i != 4 || typedArrayObtainStyledAttributes.getBoolean(33, false) || mExt.isExceptionListApp(context, startingWindowInfo) || mExt.isSystemApp(context, startingWindowInfo)) {
            i3 |= Integer.MIN_VALUE;
        }
        ActivityManager.RunningTaskInfo runningTaskInfo = startingWindowInfo.taskInfo;
        ActivityInfo activityInfo = startingWindowInfo.targetActivityInfo;
        if (activityInfo == null) {
            activityInfo = runningTaskInfo.topActivityInfo;
        }
        boolean zIsEdgeToEdgeEnforced = PhoneWindow.isEdgeToEdgeEnforced(activityInfo.applicationInfo, false, typedArrayObtainStyledAttributes);
        if (zIsEdgeToEdgeEnforced) {
            layoutParams.privateFlags |= 2048;
        }
        layoutParams.layoutInDisplayCutoutMode = typedArrayObtainStyledAttributes.getInt(50, zIsEdgeToEdgeEnforced ? 3 : layoutParams.layoutInDisplayCutoutMode);
        layoutParams.windowAnimations = typedArrayObtainStyledAttributes.getResourceId(8, 0);
        typedArrayObtainStyledAttributes.recycle();
        if (runningTaskInfo.displayId == 0 && startingWindowInfo.isKeyguardOccluded) {
            i3 |= OplusAnimationController.FLAG_ROOT_LEASH_PARENT_HAS_SCALE;
        }
        layoutParams.flags = 131096 | i3;
        layoutParams.token = iBinder;
        layoutParams.packageName = activityInfo.packageName;
        layoutParams.privateFlags |= 16;
        layoutParams.setTitle("Splash Screen " + ((Object) charSequence));
        return layoutParams;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: estimateWindowBGColor, reason: merged with bridge method [inline-methods] */
    public int lambda$makeSplashScreenContentView$3(Drawable drawable) {
        int dominateColor;
        DrawableColorTester drawableColorTester = new DrawableColorTester(drawable, 2);
        if (drawableColorTester.passFilterRatio() < 0.5f) {
            Slog.w("ShellStartingWindow", "Window background is translucent, fill background with black color");
            dominateColor = getSystemBGColor();
        } else {
            dominateColor = drawableColorTester.getDominateColor();
        }
        UiModeManager uiModeManager = this.mUiModeManager;
        return (uiModeManager == null || uiModeManager.getForceInvertState() != 1 || ContrastColorUtil.isColorDarkLab(dominateColor)) ? dominateColor : ContrastColorUtil.invertColorLightness(dominateColor);
    }

    private int getBGColorFromCache(ActivityInfo activityInfo, IntSupplier intSupplier) {
        ColorCache colorCache = this.mColorCache;
        String str = activityInfo.packageName;
        int i = this.mLastPackageContextConfigHash;
        SplashScreenWindowAttrs splashScreenWindowAttrs = this.mTmpAttrs;
        return colorCache.getWindowColor(str, i, splashScreenWindowAttrs.mWindowBgColor, splashScreenWindowAttrs.mWindowBgResId, this.mForceInvertState, intSupplier).mBgColor;
    }

    @VisibleForTesting
    public static long getShowingDuration(long j, long j2) {
        return (j > j2 && j2 < 500) ? (j > 500 || j2 < 400) ? 400L : 500L : j2;
    }

    public static int getSystemBGColor() {
        Application applicationCurrentApplication = ActivityThread.currentApplication();
        if (applicationCurrentApplication != null) {
            return applicationCurrentApplication.getResources().getColor(R.color.splash_window_background_default);
        }
        Slog.e("ShellStartingWindow", "System context does not exist!");
        return -16777216;
    }

    public static void getWindowAttrs(Context context, SplashScreenWindowAttrs splashScreenWindowAttrs) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(R$styleable.Window);
        splashScreenWindowAttrs.mWindowBgResId = typedArrayObtainStyledAttributes.getResourceId(1, 0);
        SplashscreenContentDrawer$$ExternalSyntheticLambda1 splashscreenContentDrawer$$ExternalSyntheticLambda1 = new SplashscreenContentDrawer$$ExternalSyntheticLambda1(0);
        splashscreenContentDrawer$$ExternalSyntheticLambda1.f$0 = typedArrayObtainStyledAttributes;
        VarHandle.storeStoreFence();
        splashScreenWindowAttrs.mWindowBgColor = ((Integer) safeReturnAttrDefault(splashscreenContentDrawer$$ExternalSyntheticLambda1, 0)).intValue();
        SplashscreenContentDrawer$$ExternalSyntheticLambda1 splashscreenContentDrawer$$ExternalSyntheticLambda12 = new SplashscreenContentDrawer$$ExternalSyntheticLambda1(1);
        splashscreenContentDrawer$$ExternalSyntheticLambda12.f$0 = typedArrayObtainStyledAttributes;
        VarHandle.storeStoreFence();
        splashScreenWindowAttrs.mSplashScreenIcon = (Drawable) safeReturnAttrDefault(splashscreenContentDrawer$$ExternalSyntheticLambda12, null);
        SplashscreenContentDrawer$$ExternalSyntheticLambda1 splashscreenContentDrawer$$ExternalSyntheticLambda13 = new SplashscreenContentDrawer$$ExternalSyntheticLambda1(2);
        splashscreenContentDrawer$$ExternalSyntheticLambda13.f$0 = typedArrayObtainStyledAttributes;
        VarHandle.storeStoreFence();
        splashScreenWindowAttrs.mBrandingImage = (Drawable) safeReturnAttrDefault(splashscreenContentDrawer$$ExternalSyntheticLambda13, null);
        SplashscreenContentDrawer$$ExternalSyntheticLambda1 splashscreenContentDrawer$$ExternalSyntheticLambda14 = new SplashscreenContentDrawer$$ExternalSyntheticLambda1(3);
        splashscreenContentDrawer$$ExternalSyntheticLambda14.f$0 = typedArrayObtainStyledAttributes;
        VarHandle.storeStoreFence();
        splashScreenWindowAttrs.mIconBgColor = ((Integer) safeReturnAttrDefault(splashscreenContentDrawer$$ExternalSyntheticLambda14, 0)).intValue();
        splashScreenWindowAttrs.mWindowBgImage = null;
        splashScreenWindowAttrs.uiMode = 0;
        typedArrayObtainStyledAttributes.recycle();
        Slog.d("ShellStartingWindow", "getWindowAttrs " + splashScreenWindowAttrs);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean isRgbSimilarInHsv(int i, int i2) {
        boolean z;
        boolean z2;
        if (i == i2) {
            return true;
        }
        float fLuminance = Color.luminance(i);
        float fLuminance2 = Color.luminance(i2);
        float f = fLuminance > fLuminance2 ? (fLuminance + 0.05f) / (fLuminance2 + 0.05f) : (fLuminance2 + 0.05f) / (fLuminance + 0.05f);
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_STARTING_WINDOW_enabled[0]) {
            ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_STARTING_WINDOW, -985106566387254744L, 32L, String.valueOf(Integer.toHexString(i)), String.valueOf(Integer.toHexString(i2)), Double.valueOf(f));
        }
        if (f < 2.0f) {
            return true;
        }
        float[] fArr = new float[3];
        float[] fArr2 = new float[3];
        Color.colorToHSV(i, fArr);
        Color.colorToHSV(i2, fArr2);
        int iAbs = ((((int) Math.abs(fArr[0] - fArr2[0])) + 180) % 360) - 180;
        double dPow = Math.pow(iAbs / 180.0f, 2.0d);
        double dPow2 = Math.pow(fArr[1] - fArr2[1], 2.0d);
        double dPow3 = Math.pow(fArr[2] - fArr2[2], 2.0d);
        double dSqrt = Math.sqrt(((dPow + dPow2) + dPow3) / 3.0d);
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_STARTING_WINDOW_enabled[0]) {
            z = true;
            z2 = false;
            ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_STARTING_WINDOW, 449850539114510075L, 2796201L, Long.valueOf(iAbs), Double.valueOf(fArr[0]), Double.valueOf(fArr2[0]), Double.valueOf(fArr[1]), Double.valueOf(fArr2[1]), Double.valueOf(fArr[2]), Double.valueOf(fArr2[2]), Double.valueOf(dPow), Double.valueOf(dPow2), Double.valueOf(dPow3), Double.valueOf(dSqrt));
        } else {
            z = true;
            z2 = false;
        }
        return dSqrt < 0.1d ? z : z2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$applyExitAnimation$9(SplashScreenView splashScreenView, SurfaceControl surfaceControl, Rect rect, Runnable runnable, float f) {
        new SplashScreenExitAnimation(this.mContext, splashScreenView, surfaceControl, rect, this.mMainWindowShiftLength, this.mTransactionPool, runnable, f).startAnimations();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$createContentView$1(Context context, StartingWindowInfo startingWindowInfo, int i, Consumer consumer, Consumer consumer2) {
        SplashScreenView splashScreenViewMakeSplashScreenContentView;
        try {
            StartingWindowBooster.notifyUIFirstWhenAddStartingWindow(true, false, Process.myTid());
            Trace.traceBegin(32L, "makeSplashScreenContentView");
            splashScreenViewMakeSplashScreenContentView = makeSplashScreenContentView(context, startingWindowInfo, i, consumer);
            Trace.traceEnd(32L);
        } catch (RuntimeException e) {
            Slog.w("ShellStartingWindow", "failed creating starting window content at taskId: " + startingWindowInfo.taskInfo.taskId, e);
            splashScreenViewMakeSplashScreenContentView = null;
        }
        consumer2.accept(splashScreenViewMakeSplashScreenContentView);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Integer lambda$getWindowAttrs$5(TypedArray typedArray, Integer num) {
        return Integer.valueOf(typedArray.getColor(56, num.intValue()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Drawable lambda$getWindowAttrs$6(TypedArray typedArray, Drawable drawable) {
        return typedArray.getDrawable(57);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Drawable lambda$getWindowAttrs$7(TypedArray typedArray, Drawable drawable) {
        return typedArray.getDrawable(59);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Integer lambda$getWindowAttrs$8(TypedArray typedArray, Integer num) {
        return Integer.valueOf(typedArray.getColor(60, num.intValue()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ int lambda$makeSplashScreenContentView$4(Context context) {
        return peekWindowBGColor(context, this.mTmpAttrs);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0(int i) {
        this.mForceInvertState = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Integer lambda$peekLegacySplashscreenContent$2(TypedArray typedArray, Integer num) {
        return Integer.valueOf(typedArray.getResourceId(47, num.intValue()));
    }

    private SplashScreenView makeSplashScreenContentView(Context context, StartingWindowInfo startingWindowInfo, @StartingWindowInfo.StartingWindowType int i, Consumer<Runnable> consumer) {
        int bGColorFromCache;
        updateDensity();
        if (!StartingWindowControllerExt.getManager().getWindowAttrsIfPresent(startingWindowInfo, this.mTmpAttrs)) {
            getWindowAttrs(context, this.mTmpAttrs);
        }
        if (StartingWindowControllerExt.getManager().getWindowAttrsIfQuickStart(startingWindowInfo, context)) {
            i = StartingWindowControllerExt.getManager().getWindowAttrsForQuickStart(startingWindowInfo, context, this.mTmpAttrs, i);
        }
        this.mLastPackageContextConfigHash = context.getResources().getConfiguration().hashCode();
        boolean z = false;
        z = false;
        int i2 = 1;
        boolean z2 = (context.getResources().getConfiguration().uiMode & 48) == 32;
        int i3 = (i != 1 || canUseIcon(startingWindowInfo)) ? i : 3;
        Drawable drawablePeekLegacySplashscreenContent = i3 == 4 ? peekLegacySplashscreenContent(context, this.mTmpAttrs) : null;
        ActivityInfo activityInfo = startingWindowInfo.targetActivityInfo;
        if (activityInfo == null) {
            activityInfo = startingWindowInfo.taskInfo.topActivityInfo;
        }
        if (drawablePeekLegacySplashscreenContent != null) {
            SplashscreenContentDrawer$$ExternalSyntheticLambda6 splashscreenContentDrawer$$ExternalSyntheticLambda6 = new SplashscreenContentDrawer$$ExternalSyntheticLambda6(z ? 1 : 0);
            splashscreenContentDrawer$$ExternalSyntheticLambda6.f$0 = this;
            splashscreenContentDrawer$$ExternalSyntheticLambda6.f$1 = drawablePeekLegacySplashscreenContent;
            VarHandle.storeStoreFence();
            bGColorFromCache = getBGColorFromCache(activityInfo, splashscreenContentDrawer$$ExternalSyntheticLambda6);
        } else {
            SplashscreenContentDrawer$$ExternalSyntheticLambda6 splashscreenContentDrawer$$ExternalSyntheticLambda62 = new SplashscreenContentDrawer$$ExternalSyntheticLambda6(i2);
            splashscreenContentDrawer$$ExternalSyntheticLambda62.f$0 = this;
            splashscreenContentDrawer$$ExternalSyntheticLambda62.f$1 = context;
            VarHandle.storeStoreFence();
            bGColorFromCache = getBGColorFromCache(activityInfo, splashscreenContentDrawer$$ExternalSyntheticLambda62);
        }
        Slog.i("ShellStartingWindow", "makeSplashScreenContentView themeBGColor: " + Integer.toHexString(bGColorFromCache) + ", isDark: " + z2 + ", last config hash: " + this.mLastPackageContextConfigHash);
        OplusStartingWindowExtendedInfo oplusStartingWindowExtendedInfo = (OplusStartingWindowExtendedInfo) OplusShellStartingWindowUtils.typeCasting(OplusStartingWindowExtendedInfo.class, startingWindowInfo.mExt.getExtendedInfo());
        int themeBackgroundColor = ((StartingWindowControllerExt.getManager().isSupportSplashScreenPreview(context, startingWindowInfo) || oplusStartingWindowExtendedInfo == null || !oplusStartingWindowExtendedInfo.isForceBigIcon()) && i != 4) ? bGColorFromCache : StartingWindowControllerExt.getManager().getThemeBackgroundColor(context, bGColorFromCache, startingWindowInfo);
        if (StartingWindowControllerExt.getManager().shouldForceUseSolidColorSplashScreen(i, oplusStartingWindowExtendedInfo)) {
            themeBackgroundColor = StartingWindowControllerExt.getManager().getThemeBackgroundColor(context, bGColorFromCache, startingWindowInfo);
        }
        SplashViewBuilder uiThreadInitConsumer = new SplashViewBuilder(context, activityInfo).setWindowBGColor(themeBackgroundColor).overlayDrawable(drawablePeekLegacySplashscreenContent).chooseStyle(i3).setUiThreadInitConsumer(consumer);
        if (oplusStartingWindowExtendedInfo != null && oplusStartingWindowExtendedInfo.isForceBigIcon()) {
            z = true;
        }
        return uiThreadInitConsumer.setForceBigIcon(z).setSystemApp(StartingWindowControllerExt.getManager().isSystemApp(context, startingWindowInfo)).setSupportSplashScreenPreview(StartingWindowControllerExt.getManager().isSupportSplashScreenPreview(context, startingWindowInfo)).setAllowHandleSolidColor(startingWindowInfo.allowHandleSolidColorSplashScreen()).build();
    }

    private static Drawable peekLegacySplashscreenContent(Context context, SplashScreenWindowAttrs splashScreenWindowAttrs) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(R$styleable.Window);
        SplashscreenContentDrawer$$ExternalSyntheticLambda1 splashscreenContentDrawer$$ExternalSyntheticLambda1 = new SplashscreenContentDrawer$$ExternalSyntheticLambda1(4);
        splashscreenContentDrawer$$ExternalSyntheticLambda1.f$0 = typedArrayObtainStyledAttributes;
        VarHandle.storeStoreFence();
        int iIntValue = ((Integer) safeReturnAttrDefault(splashscreenContentDrawer$$ExternalSyntheticLambda1, 0)).intValue();
        typedArrayObtainStyledAttributes.recycle();
        if (iIntValue != 0) {
            return context.getDrawable(iIntValue);
        }
        if (splashScreenWindowAttrs.mWindowBgResId != 0) {
            return splashScreenWindowAttrs.getWindowBgImage(context);
        }
        return null;
    }

    private int peekWindowBGColor(Context context, SplashScreenWindowAttrs splashScreenWindowAttrs) {
        Drawable windowBgImage;
        Trace.traceBegin(32L, "peekWindowBGColor");
        if (splashScreenWindowAttrs.mWindowBgColor != 0) {
            windowBgImage = new ColorDrawable(splashScreenWindowAttrs.mWindowBgColor);
        } else if (splashScreenWindowAttrs.mWindowBgResId != 0) {
            try {
                windowBgImage = splashScreenWindowAttrs.getWindowBgImage(context);
            } catch (Resources.NotFoundException e) {
                Slog.w("ShellStartingWindow", "Unable get drawable from resource", e);
            }
        } else {
            windowBgImage = null;
        }
        if (windowBgImage == null) {
            windowBgImage = createDefaultBackgroundDrawable();
            Slog.w("ShellStartingWindow", "Window background does not exist, using " + windowBgImage);
        }
        int iLambda$makeSplashScreenContentView$3 = lambda$makeSplashScreenContentView$3(windowBgImage);
        Slog.w("ShellStartingWindow", "peekWindowBGColor mWindowBgColor:" + splashScreenWindowAttrs.mWindowBgColor + " mWindowBgResId:" + splashScreenWindowAttrs.mWindowBgResId + " estimatedWindowBGColor:" + iLambda$makeSplashScreenContentView$3);
        Trace.traceEnd(32L);
        return iLambda$makeSplashScreenContentView$3;
    }

    private static <T> T safeReturnAttrDefault(UnaryOperator<T> unaryOperator, T t) {
        try {
            return (T) unaryOperator.apply(t);
        } catch (RuntimeException e) {
            Slog.w("ShellStartingWindow", "Get attribute fail, return default: " + e.getMessage());
            return t;
        }
    }

    private void updateDensity() {
        this.mIconSize = this.mContext.getResources().getDimensionPixelSize(17105795);
        this.mDefaultIconSize = this.mContext.getResources().getDimensionPixelSize(17105794);
        this.mBrandingImageWidth = this.mContext.getResources().getDimensionPixelSize(R.dimen.starting_surface_brand_image_width);
        this.mBrandingImageHeight = this.mContext.getResources().getDimensionPixelSize(R.dimen.starting_surface_brand_image_height);
        this.mMainWindowShiftLength = this.mContext.getResources().getDimensionPixelSize(R.dimen.starting_surface_exit_animation_window_shift_length);
        this.mEnlargeForegroundIconThreshold = this.mContext.getResources().getFloat(R.dimen.splash_icon_enlarge_foreground_threshold);
        this.mNoBackgroundScale = this.mContext.getResources().getFloat(R.dimen.splash_icon_no_background_scale_factor);
    }

    public void applyExitAnimation(SplashScreenView splashScreenView, SurfaceControl surfaceControl, Rect rect, Runnable runnable, long j, float f) {
        SplashscreenContentDrawer$$ExternalSyntheticLambda5 splashscreenContentDrawer$$ExternalSyntheticLambda5 = new SplashscreenContentDrawer$$ExternalSyntheticLambda5();
        splashscreenContentDrawer$$ExternalSyntheticLambda5.f$0 = this;
        splashscreenContentDrawer$$ExternalSyntheticLambda5.f$1 = splashScreenView;
        splashscreenContentDrawer$$ExternalSyntheticLambda5.f$2 = surfaceControl;
        splashscreenContentDrawer$$ExternalSyntheticLambda5.f$3 = rect;
        splashscreenContentDrawer$$ExternalSyntheticLambda5.f$4 = runnable;
        splashscreenContentDrawer$$ExternalSyntheticLambda5.f$5 = f;
        VarHandle.storeStoreFence();
        if (splashScreenView.getIconView() == null) {
            splashscreenContentDrawer$$ExternalSyntheticLambda5.run();
            return;
        }
        long jUptimeMillis = SystemClock.uptimeMillis() - j;
        long showingDuration = getShowingDuration(splashScreenView.getIconAnimationDuration() != null ? splashScreenView.getIconAnimationDuration().toMillis() : this.mMinimumIconShowDuration, jUptimeMillis) - jUptimeMillis;
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_STARTING_WINDOW_enabled[0]) {
            ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_STARTING_WINDOW, 2729474307991417700L, 1L, Long.valueOf(showingDuration));
        }
        if (showingDuration > 0) {
            splashScreenView.postDelayed(splashscreenContentDrawer$$ExternalSyntheticLambda5, showingDuration);
        } else {
            splashscreenContentDrawer$$ExternalSyntheticLambda5.run();
        }
    }

    public void createContentView(Context context, @StartingWindowInfo.StartingWindowType int i, StartingWindowInfo startingWindowInfo, Consumer<SplashScreenView> consumer, Consumer<Runnable> consumer2) {
        Handler handler = this.mSplashscreenWorkerHandler;
        SplashscreenContentDrawer$$ExternalSyntheticLambda9 splashscreenContentDrawer$$ExternalSyntheticLambda9 = new SplashscreenContentDrawer$$ExternalSyntheticLambda9();
        splashscreenContentDrawer$$ExternalSyntheticLambda9.f$0 = this;
        splashscreenContentDrawer$$ExternalSyntheticLambda9.f$1 = context;
        splashscreenContentDrawer$$ExternalSyntheticLambda9.f$2 = startingWindowInfo;
        splashscreenContentDrawer$$ExternalSyntheticLambda9.f$3 = i;
        splashscreenContentDrawer$$ExternalSyntheticLambda9.f$4 = consumer2;
        splashscreenContentDrawer$$ExternalSyntheticLambda9.f$5 = consumer;
        VarHandle.storeStoreFence();
        handler.post(splashscreenContentDrawer$$ExternalSyntheticLambda9);
    }

    public ContextThemeWrapper createViewContextWrapper(Context context) {
        return new ContextThemeWrapper(context, this.mContext.getTheme());
    }

    public int estimateTaskBackgroundColor(Context context) {
        SplashScreenWindowAttrs splashScreenWindowAttrs = new SplashScreenWindowAttrs();
        getWindowAttrs(context, splashScreenWindowAttrs);
        return peekWindowBGColor(context, splashScreenWindowAttrs);
    }

    public SplashScreenView makeSimpleSplashScreenContentView(Context context, StartingWindowInfo startingWindowInfo, int i) {
        updateDensity();
        this.mTmpAttrs.reset();
        ActivityInfo activityInfo = startingWindowInfo.targetActivityInfo;
        if (activityInfo == null) {
            activityInfo = startingWindowInfo.taskInfo.topActivityInfo;
        }
        SplashScreenView splashScreenViewBuild = new SplashViewBuilder(context, activityInfo).setWindowBGColor(i).chooseStyle(3).build();
        splashScreenViewBuild.setNotCopyable();
        return splashScreenViewBuild;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    @VisibleForTesting
    class ColorCache extends BroadcastReceiver {
        private static final int CACHE_SIZE = 2;
        private final ArrayMap<String, Colors> mColorMap = new ArrayMap<>();

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        class Cache {
            final int mHash;
            int mReuseCount;

            public Cache(int i) {
                this.mHash = i;
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* loaded from: classes.dex */
        class IconColor extends Cache {
            final int mBgColor;
            final int mFgColor;
            final float mFgNonTranslucentRatio;
            final boolean mIsBgComplex;
            final boolean mIsBgGrayscale;

            public IconColor(int i, int i2, int i3, boolean z, boolean z2, float f) {
                super(i);
                this.mFgColor = i2;
                this.mBgColor = i3;
                this.mIsBgComplex = z;
                this.mIsBgGrayscale = z2;
                this.mFgNonTranslucentRatio = f;
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        class WindowColor extends Cache {
            final int mBgColor;

            public WindowColor(int i, int i2) {
                super(i);
                this.mBgColor = i2;
            }
        }

        public ColorCache(Context context, Handler handler) {
            IntentFilter intentFilter = new IntentFilter("android.intent.action.PACKAGE_REMOVED");
            intentFilter.addDataScheme("package");
            context.registerReceiverAsUser(this, UserHandle.ALL, intentFilter, null, handler);
        }

        private static <T extends Cache> T getCache(T[] tArr, int i, int[] iArr) {
            int i2 = Integer.MAX_VALUE;
            for (int i3 = 0; i3 < 2; i3++) {
                T t = tArr[i3];
                if (t == null) {
                    iArr[0] = i3;
                    i2 = -1;
                } else {
                    int i4 = t.mHash;
                    int i5 = t.mReuseCount;
                    if (i4 == i) {
                        t.mReuseCount = i5 + 1;
                        return t;
                    }
                    if (i5 < i2) {
                        iArr[0] = i3;
                        i2 = i5;
                    }
                }
            }
            return null;
        }

        @NonNull
        public IconColor getIconColor(String str, int i, int i2, Supplier<DrawableColorTester> supplier, Supplier<DrawableColorTester> supplier2) {
            Colors colors = this.mColorMap.get(str);
            int i3 = (i * 31) + i2;
            int i4 = 0;
            int[] iArr = {0};
            if (colors != null) {
                IconColor iconColor = (IconColor) getCache(colors.mIconColors, i3, iArr);
                if (iconColor != null) {
                    return iconColor;
                }
            } else {
                colors = new Colors(i4);
                this.mColorMap.put(str, colors);
            }
            DrawableColorTester drawableColorTester = supplier.get();
            DrawableColorTester drawableColorTester2 = supplier2.get();
            IconColor iconColor2 = new IconColor(i3, drawableColorTester.getDominateColor(), drawableColorTester2.getDominateColor(), drawableColorTester2.isComplexColor(), drawableColorTester2.isGrayscale(), drawableColorTester.passFilterRatio());
            colors.mIconColors[iArr[0]] = iconColor2;
            return iconColor2;
        }

        @NonNull
        public WindowColor getWindowColor(String str, int i, int i2, int i3, int i4, IntSupplier intSupplier) {
            Colors colors = this.mColorMap.get(str);
            int i5 = (((((i * 31) + i2) * 31) + i3) * 31) + i4;
            int i6 = 0;
            int[] iArr = {0};
            if (colors != null) {
                WindowColor windowColor = (WindowColor) getCache(colors.mWindowColors, i5, iArr);
                if (windowColor != null) {
                    return windowColor;
                }
            } else {
                colors = new Colors(i6);
                this.mColorMap.put(str, colors);
            }
            WindowColor windowColor2 = new WindowColor(i5, intSupplier.getAsInt());
            colors.mWindowColors[iArr[0]] = windowColor2;
            return windowColor2;
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            Uri data = intent.getData();
            if (data != null) {
                this.mColorMap.remove(data.getEncodedSchemeSpecificPart());
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        class Colors {
            final IconColor[] mIconColors;
            final WindowColor[] mWindowColors;

            private Colors() {
                this.mWindowColors = new WindowColor[2];
                this.mIconColors = new IconColor[2];
            }

            public /* synthetic */ Colors(int i) {
                this();
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    class DrawableColorTester {
        private static final int NO_ALPHA_FILTER = 0;
        private static final int TRANSLUCENT_FILTER = 2;
        private static final int TRANSPARENT_FILTER = 1;
        private final ColorTester mColorChecker;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* loaded from: classes4.dex */
        interface ColorTester {
            int getDominantColor();

            boolean isComplexColor();

            boolean isGrayscale();

            float passFilterRatio();
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* loaded from: classes7.dex */
        public @interface QuantizerFilterType {
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        class SingleColorTester implements ColorTester {
            private final ColorDrawable mColorDrawable;

            public SingleColorTester(@NonNull ColorDrawable colorDrawable) {
                this.mColorDrawable = colorDrawable;
            }

            @Override // com.android.wm.shell.startingsurface.SplashscreenContentDrawer.DrawableColorTester.ColorTester
            public int getDominantColor() {
                return this.mColorDrawable.getColor();
            }

            @Override // com.android.wm.shell.startingsurface.SplashscreenContentDrawer.DrawableColorTester.ColorTester
            public boolean isComplexColor() {
                return false;
            }

            @Override // com.android.wm.shell.startingsurface.SplashscreenContentDrawer.DrawableColorTester.ColorTester
            public boolean isGrayscale() {
                return DrawableColorTester.isGrayscaleColor(this.mColorDrawable.getColor());
            }

            @Override // com.android.wm.shell.startingsurface.SplashscreenContentDrawer.DrawableColorTester.ColorTester
            public float passFilterRatio() {
                return this.mColorDrawable.getAlpha() / 255.0f;
            }
        }

        public DrawableColorTester(Drawable drawable, @QuantizerFilterType int i) {
            if (drawable instanceof LayerDrawable) {
                LayerDrawable layerDrawable = (LayerDrawable) drawable;
                if (layerDrawable.getNumberOfLayers() > 0) {
                    if (ProtoLogImpl_938057023.Cache.WM_SHELL_STARTING_WINDOW_enabled[0]) {
                        ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_STARTING_WINDOW, -2298264882754273930L, 0L, null);
                    }
                    drawable = layerDrawable.getDrawable(0);
                }
            }
            if (drawable == null) {
                this.mColorChecker = new SingleColorTester((ColorDrawable) SplashscreenContentDrawer.createDefaultBackgroundDrawable());
            } else {
                this.mColorChecker = drawable instanceof ColorDrawable ? new SingleColorTester((ColorDrawable) drawable) : new ComplexDrawableTester(drawable, i);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static boolean isGrayscaleColor(int i) {
            int iRed = Color.red(i);
            int iGreen = Color.green(i);
            return iRed == iGreen && iGreen == Color.blue(i);
        }

        public int getDominateColor() {
            return this.mColorChecker.getDominantColor();
        }

        public boolean isComplexColor() {
            return this.mColorChecker.isComplexColor();
        }

        public boolean isGrayscale() {
            return this.mColorChecker.isGrayscale();
        }

        public float passFilterRatio() {
            return this.mColorChecker.passFilterRatio();
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        class ComplexDrawableTester implements ColorTester {
            private static final AlphaFilterQuantizer ALPHA_FILTER_QUANTIZER = new AlphaFilterQuantizer(0);
            private static final int MAX_BITMAP_SIZE = 40;
            private final boolean mFilterTransparent;
            private final Palette mPalette;

            public ComplexDrawableTester(Drawable drawable, @QuantizerFilterType int i) {
                int iMin;
                Palette.Builder builderMaximumColorCount;
                Trace.traceBegin(32L, "ComplexDrawableTester");
                Rect rectCopyBounds = drawable.copyBounds();
                int intrinsicWidth = drawable.getIntrinsicWidth();
                int intrinsicHeight = drawable.getIntrinsicHeight();
                int iMin2 = 40;
                if (intrinsicWidth <= 0 || intrinsicHeight <= 0) {
                    iMin = 40;
                } else {
                    iMin2 = Math.min(intrinsicWidth, 40);
                    iMin = Math.min(intrinsicHeight, 40);
                }
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iMin2, iMin, Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(bitmapCreateBitmap);
                drawable.setBounds(0, 0, bitmapCreateBitmap.getWidth(), bitmapCreateBitmap.getHeight());
                drawable.draw(canvas);
                drawable.setBounds(rectCopyBounds);
                boolean z = i != 0;
                this.mFilterTransparent = z;
                if (z) {
                    AlphaFilterQuantizer alphaFilterQuantizer = ALPHA_FILTER_QUANTIZER;
                    alphaFilterQuantizer.setFilter(i);
                    builderMaximumColorCount = new Palette.Builder(bitmapCreateBitmap, alphaFilterQuantizer).maximumColorCount(5);
                } else {
                    builderMaximumColorCount = new Palette.Builder(bitmapCreateBitmap, (Quantizer) null).maximumColorCount(5);
                }
                this.mPalette = builderMaximumColorCount.generate();
                bitmapCreateBitmap.recycle();
                Trace.traceEnd(32L);
            }

            @Override // com.android.wm.shell.startingsurface.SplashscreenContentDrawer.DrawableColorTester.ColorTester
            public int getDominantColor() {
                Palette.Swatch dominantSwatch = this.mPalette.getDominantSwatch();
                if (dominantSwatch != null) {
                    return dominantSwatch.getInt();
                }
                return -16777216;
            }

            @Override // com.android.wm.shell.startingsurface.SplashscreenContentDrawer.DrawableColorTester.ColorTester
            public boolean isComplexColor() {
                return this.mPalette.getSwatches().size() > 1;
            }

            @Override // com.android.wm.shell.startingsurface.SplashscreenContentDrawer.DrawableColorTester.ColorTester
            public boolean isGrayscale() {
                List swatches = this.mPalette.getSwatches();
                if (swatches != null) {
                    for (int size = swatches.size() - 1; size >= 0; size--) {
                        if (!DrawableColorTester.isGrayscaleColor(((Palette.Swatch) swatches.get(size)).getInt())) {
                            return false;
                        }
                    }
                }
                return true;
            }

            @Override // com.android.wm.shell.startingsurface.SplashscreenContentDrawer.DrawableColorTester.ColorTester
            public float passFilterRatio() {
                if (this.mFilterTransparent) {
                    return ALPHA_FILTER_QUANTIZER.mPassFilterRatio;
                }
                return 1.0f;
            }

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* loaded from: classes.dex */
            class AlphaFilterQuantizer implements Quantizer {
                private static final int NON_TRANSPARENT = -16777216;
                private IntPredicate mFilter;
                private final Quantizer mInnerQuantizer;
                private float mPassFilterRatio;
                private final IntPredicate mTranslucentFilter;
                private final IntPredicate mTransparentFilter;

                private AlphaFilterQuantizer() {
                    this.mInnerQuantizer = new VariationalKMeansQuantizer();
                    final int i = 0;
                    IntPredicate intPredicate = new IntPredicate() { // from class: com.android.wm.shell.startingsurface.SplashscreenContentDrawer$DrawableColorTester$ComplexDrawableTester$AlphaFilterQuantizer$$ExternalSyntheticLambda0
                        @Override // java.util.function.IntPredicate
                        public final boolean test(int i2) {
                            switch (i) {
                                case 0:
                                    return SplashscreenContentDrawer.DrawableColorTester.ComplexDrawableTester.AlphaFilterQuantizer.lambda$new$0(i2);
                                default:
                                    return SplashscreenContentDrawer.DrawableColorTester.ComplexDrawableTester.AlphaFilterQuantizer.lambda$new$1(i2);
                            }
                        }
                    };
                    this.mTransparentFilter = intPredicate;
                    final int i2 = 1;
                    this.mTranslucentFilter = new IntPredicate() { // from class: com.android.wm.shell.startingsurface.SplashscreenContentDrawer$DrawableColorTester$ComplexDrawableTester$AlphaFilterQuantizer$$ExternalSyntheticLambda0
                        @Override // java.util.function.IntPredicate
                        public final boolean test(int i22) {
                            switch (i2) {
                                case 0:
                                    return SplashscreenContentDrawer.DrawableColorTester.ComplexDrawableTester.AlphaFilterQuantizer.lambda$new$0(i22);
                                default:
                                    return SplashscreenContentDrawer.DrawableColorTester.ComplexDrawableTester.AlphaFilterQuantizer.lambda$new$1(i22);
                            }
                        }
                    };
                    this.mFilter = intPredicate;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static /* synthetic */ boolean lambda$new$0(int i) {
                    return (i & (-16777216)) != 0;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static /* synthetic */ boolean lambda$new$1(int i) {
                    return (i & (-16777216)) == -16777216;
                }

                public List<Palette.Swatch> getQuantizedColors() {
                    return this.mInnerQuantizer.getQuantizedColors();
                }

                public void quantize(int[] iArr, int i) {
                    this.mPassFilterRatio = 0.0f;
                    int i2 = 0;
                    int i3 = 0;
                    for (int length = iArr.length - 1; length > 0; length--) {
                        if (this.mFilter.test(iArr[length])) {
                            i3++;
                        }
                    }
                    if (i3 == 0) {
                        if (ProtoLogImpl_938057023.Cache.WM_SHELL_STARTING_WINDOW_enabled[0]) {
                            ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_STARTING_WINDOW, 2086008807179892616L, 0L, null);
                        }
                        this.mInnerQuantizer.quantize(iArr, i);
                        return;
                    }
                    this.mPassFilterRatio = i3 / iArr.length;
                    int[] iArr2 = new int[i3];
                    for (int length2 = iArr.length - 1; length2 > 0; length2--) {
                        if (this.mFilter.test(iArr[length2])) {
                            iArr2[i2] = iArr[length2];
                            i2++;
                        }
                    }
                    this.mInnerQuantizer.quantize(iArr2, i);
                }

                public void setFilter(@QuantizerFilterType int i) {
                    if (i != 2) {
                        this.mFilter = this.mTransparentFilter;
                    } else {
                        this.mFilter = this.mTranslucentFilter;
                    }
                }

                public /* synthetic */ AlphaFilterQuantizer(int i) {
                    this();
                }
            }
        }

        public DrawableColorTester(Drawable drawable) {
            this(drawable, 0);
        }
    }
}
