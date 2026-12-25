package com.android.wm.shell.startingsurface;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Bundle;
import android.os.IBinder;
import android.util.LruCache;
import android.view.OplusBaseLayoutParams;
import android.view.WindowManager;
import android.window.OplusStartingWindowExtendedInfo;
import android.window.SplashScreenView;
import android.window.StartingWindowInfo;
import android.window.StartingWindowRemovalInfo;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.startingsurface.SplashscreenContentDrawer;
import java.lang.invoke.VarHandle;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class OplusShellStartingWindowManager implements IOplusShellStartingWindowManager {
    public static final int FLAG_STARTING_WINDOW_BIG_ICON = 768;
    private static volatile IOplusShellStartingWindowManager sInstance;
    private static volatile Field sIsPredictiveField;
    private static volatile Method sMakeIconMethod;
    private static Field sOplusFlagField;
    private static volatile Class<?> sPairTaskIconBuilderClass;
    private static volatile Constructor<?> sPairTaskIconBuilderCtor;
    private final StartingWindowController mStartingWindowController;
    private final LruCache<IBinder, OplusSplashScreenPreviewInfo> mPreviewInfoCache = new LruCache<IBinder, OplusSplashScreenPreviewInfo>(this, 2) { // from class: com.android.wm.shell.startingsurface.OplusShellStartingWindowManager.1
    };
    private final Object mPreviewInfoMapLock = new Object();
    private final Map<IBinder, SplashscreenContentDrawer.SplashScreenWindowAttrs> mSplashWindowAttrsMap = new HashMap();
    private final Object mSplashWindowAttrsLock = new Object();
    private boolean mNeedHandleStartingWindowBar = false;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    @SuppressLint({"CustomSplashScreen"})
    public class OplusSplashScreenPreviewInfo {
        private SplashScreenView mContentView;
        private Bitmap mPreviewBitmap;

        public SplashScreenView getContentView() {
            return this.mContentView;
        }

        public Bitmap getPreviewBitmap() {
            return this.mPreviewBitmap;
        }

        public void releasePreviewBitmap() {
            Bitmap bitmap = this.mPreviewBitmap;
            if (bitmap == null || bitmap.isRecycled()) {
                return;
            }
            this.mPreviewBitmap.recycle();
            this.mPreviewBitmap = null;
        }

        public void setContentView(SplashScreenView splashScreenView) {
            this.mContentView = splashScreenView;
        }

        public void setContentViewIfPresent(SplashScreenView splashScreenView) {
            if (splashScreenView != null) {
                setContentView(splashScreenView);
            }
        }

        public void setPreviewBitmap(Bitmap bitmap) {
            this.mPreviewBitmap = bitmap;
        }

        public void setPreviewBitmapIfPresent(Bitmap bitmap) {
            if (bitmap != null) {
                setPreviewBitmap(bitmap);
            }
        }

        public String toString() {
            return "OplusSplashScreenPreviewInfo{mPreviewBitmap=" + this.mPreviewBitmap + ", mContentView=" + this.mContentView + '}';
        }
    }

    private OplusShellStartingWindowManager(StartingWindowController startingWindowController) {
        this.mStartingWindowController = startingWindowController;
        OplusShellStartingWindowUtils.enableShellProtoLog(ShellProtoLogGroup.WM_SHELL_STARTING_WINDOW.name());
    }

    public static IOplusShellStartingWindowManager getInstance(Object obj) {
        if (OplusShellStartingWindowUtils.DISABLE_OPLUS_STARTING_WINDOW) {
            return IOplusShellStartingWindowManager.DEFAULT;
        }
        if (sInstance == null) {
            synchronized (OplusShellStartingWindowManager.class) {
                try {
                    if (sInstance == null) {
                        sInstance = (IOplusShellStartingWindowManager) DummyClassHelper.createSafeCallProxy(new OplusShellStartingWindowManager((StartingWindowController) obj), IOplusShellStartingWindowManager.class);
                    }
                } finally {
                }
            }
        }
        return sInstance;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0034  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private android.graphics.Bitmap makePairSplitTaskIcon(android.content.Context r9, android.content.Intent r10) throws java.lang.IllegalAccessException, java.lang.NoSuchMethodException, java.lang.InstantiationException, java.lang.ClassNotFoundException, java.lang.SecurityException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
        /*
            Method dump skipped, instructions count: 285
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.startingsurface.OplusShellStartingWindowManager.makePairSplitTaskIcon(android.content.Context, android.content.Intent):android.graphics.Bitmap");
    }

    private void setContentViewBackground(SplashScreenView splashScreenView, Drawable drawable) {
        if (splashScreenView == null || drawable == null) {
            return;
        }
        ShellExecutor remoteCallExecutor = this.mStartingWindowController.getRemoteCallExecutor();
        OplusShellStartingWindowManager$$ExternalSyntheticLambda0 oplusShellStartingWindowManager$$ExternalSyntheticLambda0 = new OplusShellStartingWindowManager$$ExternalSyntheticLambda0();
        oplusShellStartingWindowManager$$ExternalSyntheticLambda0.f$0 = splashScreenView;
        oplusShellStartingWindowManager$$ExternalSyntheticLambda0.f$1 = drawable;
        VarHandle.storeStoreFence();
        remoteCallExecutor.execute(oplusShellStartingWindowManager$$ExternalSyntheticLambda0);
    }

    private static void setOplusFlag(WindowManager.LayoutParams layoutParams, int i) throws IllegalAccessException, IllegalArgumentException {
        if (sOplusFlagField == null) {
            try {
                sOplusFlagField = OplusBaseLayoutParams.class.getField("oplusFlags");
            } catch (NoSuchFieldException e) {
                OplusShellStartingWindowUtils.logDIfNeeded("get oplusFlags field fail: " + e);
            }
        }
        Field field = sOplusFlagField;
        if (field == null) {
            return;
        }
        try {
            field.set(layoutParams, Integer.valueOf(i));
        } catch (IllegalAccessException e2) {
            OplusShellStartingWindowUtils.logDIfNeeded("setOplusFlag oplusFlags fail: " + e2);
        }
    }

    private OplusSplashScreenPreviewInfo updateOrCreatePreviewInfo(IBinder iBinder, Bitmap bitmap, SplashScreenView splashScreenView) {
        OplusSplashScreenPreviewInfo oplusSplashScreenPreviewInfo;
        synchronized (this.mPreviewInfoMapLock) {
            if (iBinder != null) {
                try {
                    oplusSplashScreenPreviewInfo = this.mPreviewInfoCache.get(iBinder);
                } catch (Throwable th) {
                    throw th;
                }
            } else {
                oplusSplashScreenPreviewInfo = null;
            }
            if (oplusSplashScreenPreviewInfo == null) {
                oplusSplashScreenPreviewInfo = new OplusSplashScreenPreviewInfo();
            }
            oplusSplashScreenPreviewInfo.setPreviewBitmapIfPresent(bitmap);
            oplusSplashScreenPreviewInfo.setContentViewIfPresent(splashScreenView);
            this.mPreviewInfoCache.put(iBinder, oplusSplashScreenPreviewInfo);
        }
        return oplusSplashScreenPreviewInfo;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0088  */
    @Override // com.android.wm.shell.startingsurface.IOplusShellStartingWindowManager
    @com.android.wm.shell.startingsurface.DummyClassSafeCall
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int adjustSuggestedWindowType(android.content.Context r10, android.window.StartingWindowInfo r11, int r12) {
        /*
            Method dump skipped, instructions count: 286
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.startingsurface.OplusShellStartingWindowManager.adjustSuggestedWindowType(android.content.Context, android.window.StartingWindowInfo, int):int");
    }

    @Override // com.android.wm.shell.startingsurface.IOplusShellStartingWindowManager
    public Drawable getIconExt(Context context, ActivityInfo activityInfo, int i, boolean z, boolean z2, boolean z3) throws Resources.NotFoundException {
        Drawable drawableForDensity;
        int iconResource = activityInfo.getIconResource();
        if (OplusShellStartingWindowUtils.needKeepStyleWithLauncherIcon(activityInfo, z, z2, z3) || i == 0 || iconResource == 0) {
            drawableForDensity = null;
        } else {
            try {
                OplusShellStartingWindowUtils.formatLogDIfNeeded("getIconExt: activityInfo=%s,  iconDpi=%s", activityInfo, Integer.valueOf(i));
                drawableForDensity = context.getPackageManager().getResourcesForApplication(activityInfo.applicationInfo).getDrawableForDensity(iconResource, i);
            } catch (PackageManager.NameNotFoundException | Resources.NotFoundException e) {
                OplusShellStartingWindowUtils.logD("getIconExt error:" + e);
            }
        }
        return drawableForDensity == null ? activityInfo.loadIcon(context.getPackageManager()) : drawableForDensity;
    }

    @Override // com.android.wm.shell.startingsurface.IOplusShellStartingWindowManager
    public boolean getIsPredictiveFromInfo(StartingWindowRemovalInfo startingWindowRemovalInfo) throws NoSuchFieldException {
        try {
            Field declaredField = sIsPredictiveField;
            if (declaredField == null) {
                declaredField = startingWindowRemovalInfo.getClass().getDeclaredField("isPredictiveWindowless");
                declaredField.setAccessible(true);
                sIsPredictiveField = declaredField;
            }
            return ((Boolean) declaredField.get(startingWindowRemovalInfo)).booleanValue();
        } catch (Exception e) {
            OplusShellStartingWindowUtils.logDIfNeeded("getIsPredictiveFromInfo error : " + e.getMessage());
            return false;
        }
    }

    @Override // com.android.wm.shell.startingsurface.IOplusShellStartingWindowManager
    @DummyClassSafeCall
    public int getReviseStartingWindowType(int i, StartingWindowInfo startingWindowInfo) {
        if (startingWindowInfo == null || i != 4) {
            OplusShellStartingWindowUtils.logD("getReviseStartingWindowType not support, windowInfo is null");
            return i;
        }
        OplusStartingWindowExtendedInfo oplusStartingWindowExtendedInfo = (OplusStartingWindowExtendedInfo) OplusShellStartingWindowUtils.typeCasting(OplusStartingWindowExtendedInfo.class, startingWindowInfo.mExt.getExtendedInfo());
        if (oplusStartingWindowExtendedInfo == null || oplusStartingWindowExtendedInfo.isSupportSplashScreenPreview() || !oplusStartingWindowExtendedInfo.isForceBigIcon()) {
            return i;
        }
        OplusShellStartingWindowUtils.logD("getReviseStartingWindowType support in LightOS");
        return 1;
    }

    @Override // com.android.wm.shell.startingsurface.IOplusShellStartingWindowManager
    public int getThemeBackgroundColor(Context context, int i, StartingWindowInfo startingWindowInfo) {
        if (!OplusShellStartingWindowUtils.isNightMode(startingWindowInfo) || !isSystemApp(context, startingWindowInfo)) {
            return i;
        }
        OplusShellStartingWindowUtils.formatLogDIfNeeded("getThemeBackgroundColor: originColor=%s", Integer.valueOf(i));
        return OplusShellStartingWindowUtils.makeDark(context, -1);
    }

    @Override // com.android.wm.shell.startingsurface.IOplusShellStartingWindowManager
    public int getWindowAttrsForQuickStart(StartingWindowInfo startingWindowInfo, Context context, SplashscreenContentDrawer.SplashScreenWindowAttrs splashScreenWindowAttrs, int i) {
        ActivityInfo activityInfo = startingWindowInfo.taskInfo.topActivityInfo;
        context.setTheme(activityInfo.getThemeResource());
        String str = activityInfo.packageName;
        Resources resources = context.getResources();
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{resources.getIdentifier("quickStartBackground", "attr", str), resources.getIdentifier("quickStartIcon", "attr", str), resources.getIdentifier("quickStartBackgroundColor", "attr", str)});
        try {
            int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
            int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(1, 0);
            int resourceId3 = typedArrayObtainStyledAttributes.getResourceId(2, 0);
            if (resourceId != 0) {
                splashScreenWindowAttrs.mWindowBgResId = resourceId;
                OplusShellStartingWindowUtils.logD("getWindowAttrsForQuickStart set WindowBgResId success");
                typedArrayObtainStyledAttributes.recycle();
                return 4;
            }
            if (resourceId2 != 0) {
                if (resourceId3 != 0) {
                    splashScreenWindowAttrs.mWindowBgColor = context.getColor(resourceId3);
                    OplusShellStartingWindowUtils.logD("getWindowAttrsForQuickStart set WindowBgColor for SplashScreenIcon success");
                }
                splashScreenWindowAttrs.mSplashScreenIcon = context.getDrawable(resourceId2);
                OplusShellStartingWindowUtils.logD("getWindowAttrsForQuickStart set SplashScreenIcon success");
                return 1;
            }
            if (resourceId3 == 0) {
                return i;
            }
            splashScreenWindowAttrs.mWindowBgColor = context.getColor(resourceId3);
            OplusShellStartingWindowUtils.logD("getWindowAttrsForQuickStart set WindowBgColor success");
            typedArrayObtainStyledAttributes.recycle();
            return 3;
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    @Override // com.android.wm.shell.startingsurface.IOplusShellStartingWindowManager
    @DummyClassSafeCall
    public boolean getWindowAttrsIfPresent(StartingWindowInfo startingWindowInfo, SplashscreenContentDrawer.SplashScreenWindowAttrs splashScreenWindowAttrs) {
        IBinder appToken = OplusShellStartingWindowUtils.getAppToken(startingWindowInfo);
        if (appToken == null) {
            return false;
        }
        synchronized (this.mSplashWindowAttrsLock) {
            try {
                SplashscreenContentDrawer.SplashScreenWindowAttrs splashScreenWindowAttrs2 = this.mSplashWindowAttrsMap.get(appToken);
                if (splashScreenWindowAttrs2 == null) {
                    return false;
                }
                OplusShellStartingWindowUtils.formatLogDIfNeeded("getWindowAttrsIfPresent: get cached attrs", new Object[0]);
                splashScreenWindowAttrs.copyFrom(splashScreenWindowAttrs2);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.android.wm.shell.startingsurface.IOplusShellStartingWindowManager
    public boolean getWindowAttrsIfQuickStart(StartingWindowInfo startingWindowInfo, Context context) {
        ActivityInfo activityInfo = startingWindowInfo.taskInfo.topActivityInfo;
        if (activityInfo == null) {
            return false;
        }
        try {
            Bundle bundle = context.getPackageManager().getApplicationInfo(activityInfo.packageName, 128).metaData;
            if (bundle != null) {
                if (bundle.getBoolean("request_quick_start_background", false)) {
                    return true;
                }
            }
        } catch (PackageManager.NameNotFoundException unused) {
            OplusShellStartingWindowUtils.logDIfNeeded("getWindowAttrsIfQuickStart getApplicationInfo error.");
        }
        return false;
    }

    @Override // com.android.wm.shell.startingsurface.IOplusShellStartingWindowManager
    @DummyClassSafeCall
    public void handleSplashScreenView(Context context, SplashScreenView splashScreenView, StartingWindowInfo startingWindowInfo, int i) {
        Drawable colorDrawable;
        if (splashScreenView == null || startingWindowInfo == null) {
            return;
        }
        IBinder appToken = OplusShellStartingWindowUtils.getAppToken(startingWindowInfo);
        if (appToken == null) {
            OplusShellStartingWindowUtils.logD("handleSplashScreenView: appToken is null");
            return;
        }
        OplusStartingWindowExtendedInfo oplusStartingWindowExtendedInfo = (OplusStartingWindowExtendedInfo) OplusShellStartingWindowUtils.typeCasting(OplusStartingWindowExtendedInfo.class, startingWindowInfo.mExt.getExtendedInfo());
        if (oplusStartingWindowExtendedInfo == null) {
            return;
        }
        synchronized (this.mSplashWindowAttrsLock) {
            try {
                SplashscreenContentDrawer.SplashScreenWindowAttrs splashScreenWindowAttrs = this.mSplashWindowAttrsMap.get(appToken);
                if (splashScreenWindowAttrs == null) {
                    return;
                }
                boolean z = false;
                boolean z2 = oplusStartingWindowExtendedInfo.isForceBigIcon() && !(oplusStartingWindowExtendedInfo.isExceptionListApp() && splashScreenWindowAttrs.hasWindowBgImage(context));
                if ((oplusStartingWindowExtendedInfo.isSystemApp() || oplusStartingWindowExtendedInfo.isExceptionListApp()) && !z2 && splashScreenWindowAttrs.isWindowAttrsDefault()) {
                    if (sInstance.shouldForceUseSolidColorSplashScreen(i, oplusStartingWindowExtendedInfo)) {
                        OplusShellStartingWindowUtils.logD("handleSplashScreenView: force use solid color splash screen, do not update content view background");
                        return;
                    }
                    Drawable current = null;
                    if (splashScreenWindowAttrs.mWindowBgResId != 0) {
                        colorDrawable = splashScreenWindowAttrs.getWindowBgImage(context);
                    } else {
                        OplusShellStartingWindowUtils.logD("handleSplashScreenView: windowAttrs.mWindowBgResId is 0");
                        colorDrawable = null;
                    }
                    this.mNeedHandleStartingWindowBar = oplusStartingWindowExtendedInfo.isSystemApp();
                    OplusSplashScreenPreviewInfo oplusSplashScreenPreviewInfoUpdateOrCreatePreviewInfo = updateOrCreatePreviewInfo(appToken, null, splashScreenView);
                    Bitmap previewBitmap = oplusSplashScreenPreviewInfoUpdateOrCreatePreviewInfo.getPreviewBitmap();
                    boolean z3 = colorDrawable != null;
                    boolean z4 = z3 && ((colorDrawable instanceof BitmapDrawable) || (colorDrawable instanceof LayerDrawable));
                    boolean z5 = !z3;
                    if (previewBitmap == null || (z4 && !oplusStartingWindowExtendedInfo.isForcePreview())) {
                        if (z3) {
                            if (colorDrawable instanceof ColorDrawable) {
                                current = colorDrawable;
                            } else if (colorDrawable instanceof StateListDrawable) {
                                current = colorDrawable.getCurrent();
                            }
                            OplusShellStartingWindowUtils.formatLogDIfNeeded("handleSplashScreenView use WindowBg, wi: %s", startingWindowInfo);
                            if (current != null) {
                                if (current.getAlpha() == 0) {
                                    ((ColorDrawable) current.mutate()).setColor(SplashscreenContentDrawer.getSystemBGColor());
                                    OplusShellStartingWindowUtils.formatLogDIfNeeded("handleSplashScreenView use SystemBGColor, wi: %s", startingWindowInfo);
                                } else if (OplusShellStartingWindowUtils.isNightMode(startingWindowInfo) && oplusStartingWindowExtendedInfo.isSystemApp()) {
                                    ((ColorDrawable) current.mutate()).setColor(OplusShellStartingWindowUtils.makeDark(context, ((ColorDrawable) current).getColor()));
                                }
                            }
                        }
                        z = z5;
                    } else {
                        colorDrawable = new BitmapDrawable(previewBitmap);
                        this.mNeedHandleStartingWindowBar = true;
                        OplusShellStartingWindowUtils.formatLogDIfNeeded("handleSplashScreenView use PreviewBitmap, wi: %s", startingWindowInfo);
                    }
                    if (z) {
                        colorDrawable = OplusShellStartingWindowUtils.isNightMode(startingWindowInfo) ? new ColorDrawable(OplusShellStartingWindowUtils.makeDark(context, -1)) : new ColorDrawable(-1);
                        this.mNeedHandleStartingWindowBar = true;
                    }
                    if (OplusShellStartingWindowUtils.isForceNightMode(startingWindowInfo)) {
                        colorDrawable = new ColorDrawable(-16777216);
                    } else if (OplusShellStartingWindowUtils.isNotSupportNightMode(startingWindowInfo) && (colorDrawable instanceof ColorDrawable)) {
                        colorDrawable = new ColorDrawable(-1);
                    }
                    setContentViewBackground(splashScreenView, colorDrawable);
                    OplusShellStartingWindowUtils.formatLogDIfNeeded("handleSplashScreenView: appToken=%s, suggestType=%d, previewInfo=%s, buildNewColorDrawable=%b, drawable=%s", appToken, Integer.valueOf(i), oplusSplashScreenPreviewInfoUpdateOrCreatePreviewInfo, Boolean.valueOf(z), colorDrawable);
                    return;
                }
                OplusShellStartingWindowUtils.logD("handleSplashScreenView: normal third app or no-default");
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.android.wm.shell.startingsurface.IOplusShellStartingWindowManager
    @DummyClassSafeCall
    public boolean handleWindowBarIfNeeded(Context context, StartingWindowInfo startingWindowInfo) {
        boolean z;
        if (context == null || startingWindowInfo == null) {
            return false;
        }
        OplusStartingWindowExtendedInfo oplusStartingWindowExtendedInfo = (OplusStartingWindowExtendedInfo) OplusShellStartingWindowUtils.typeCasting(OplusStartingWindowExtendedInfo.class, startingWindowInfo.mExt.getExtendedInfo());
        if (oplusStartingWindowExtendedInfo != null && this.mNeedHandleStartingWindowBar && (oplusStartingWindowExtendedInfo.isExceptionListApp() || oplusStartingWindowExtendedInfo.isSystemApp())) {
            OplusShellStartingWindowUtils.logD("handleWindowBarIfNeeded true, windowInfo=" + startingWindowInfo);
            z = true;
        } else {
            z = false;
        }
        this.mNeedHandleStartingWindowBar = false;
        return z;
    }

    @Override // com.android.wm.shell.startingsurface.IOplusShellStartingWindowManager
    public void hookCreateLayoutParameters(Context context, StartingWindowInfo startingWindowInfo, WindowManager.LayoutParams layoutParams) throws IllegalAccessException, IllegalArgumentException {
        SplashscreenContentDrawer.SplashScreenWindowAttrs splashScreenWindowAttrs;
        OplusStartingWindowExtendedInfo oplusStartingWindowExtendedInfo;
        IBinder appToken = OplusShellStartingWindowUtils.getAppToken(startingWindowInfo);
        if (appToken == null) {
            return;
        }
        synchronized (this.mSplashWindowAttrsLock) {
            splashScreenWindowAttrs = this.mSplashWindowAttrsMap.get(appToken);
        }
        if (splashScreenWindowAttrs == null || (oplusStartingWindowExtendedInfo = (OplusStartingWindowExtendedInfo) OplusShellStartingWindowUtils.typeCasting(OplusStartingWindowExtendedInfo.class, startingWindowInfo.mExt.getExtendedInfo())) == null || !oplusStartingWindowExtendedInfo.isForceBigIcon()) {
            return;
        }
        if (oplusStartingWindowExtendedInfo.isExceptionListApp() && splashScreenWindowAttrs.hasWindowBgImage(context)) {
            return;
        }
        setOplusFlag(layoutParams, 768);
        OplusShellStartingWindowUtils.logDIfNeeded("makeSplash add bigicon flag: " + startingWindowInfo.targetActivityInfo);
    }

    @Override // com.android.wm.shell.startingsurface.IOplusShellStartingWindowManager
    @DummyClassSafeCall
    public boolean isExceptionListApp(Context context, StartingWindowInfo startingWindowInfo) {
        if (context == null || startingWindowInfo == null) {
            OplusShellStartingWindowUtils.logD("isExceptionListApp not support, windowInfo or context is null");
            return false;
        }
        OplusStartingWindowExtendedInfo oplusStartingWindowExtendedInfo = (OplusStartingWindowExtendedInfo) OplusShellStartingWindowUtils.typeCasting(OplusStartingWindowExtendedInfo.class, startingWindowInfo.mExt.getExtendedInfo());
        if (oplusStartingWindowExtendedInfo == null || !oplusStartingWindowExtendedInfo.isExceptionListApp()) {
            return false;
        }
        OplusShellStartingWindowUtils.logD("isExceptionListApp support, windowInfo=" + startingWindowInfo);
        return true;
    }

    @Override // com.android.wm.shell.startingsurface.IOplusShellStartingWindowManager
    @DummyClassSafeCall
    public boolean isSupportSplashScreenPreview(Context context, StartingWindowInfo startingWindowInfo) {
        if (context == null || startingWindowInfo == null) {
            OplusShellStartingWindowUtils.logD("isSupportSplashScreenPreview not support, windowInfo or context is null");
            return false;
        }
        OplusStartingWindowExtendedInfo oplusStartingWindowExtendedInfo = (OplusStartingWindowExtendedInfo) OplusShellStartingWindowUtils.typeCasting(OplusStartingWindowExtendedInfo.class, startingWindowInfo.mExt.getExtendedInfo());
        if (oplusStartingWindowExtendedInfo == null || !oplusStartingWindowExtendedInfo.isSupportSplashScreenPreview()) {
            return false;
        }
        OplusShellStartingWindowUtils.logD("isSupportSplashScreenPreview support, windowInfo=" + startingWindowInfo);
        return true;
    }

    @Override // com.android.wm.shell.startingsurface.IOplusShellStartingWindowManager
    @DummyClassSafeCall
    public boolean isSystemApp(Context context, StartingWindowInfo startingWindowInfo) {
        if (context == null || startingWindowInfo == null) {
            OplusShellStartingWindowUtils.logD("isSystemApp not support, windowInfo or context is null");
            return false;
        }
        OplusStartingWindowExtendedInfo oplusStartingWindowExtendedInfo = (OplusStartingWindowExtendedInfo) OplusShellStartingWindowUtils.typeCasting(OplusStartingWindowExtendedInfo.class, startingWindowInfo.mExt.getExtendedInfo());
        if (oplusStartingWindowExtendedInfo == null || !oplusStartingWindowExtendedInfo.isSystemApp()) {
            return false;
        }
        OplusShellStartingWindowUtils.logD("isSystemApp support, windowInfo=" + startingWindowInfo);
        return true;
    }

    @Override // com.android.wm.shell.startingsurface.IOplusShellStartingWindowManager
    public void onWindowRemoved(IBinder iBinder) {
        if (iBinder == null) {
            OplusShellStartingWindowUtils.formatLogDIfNeeded("onWindowRemoved: appToken is null so return", new Object[0]);
            return;
        }
        OplusShellStartingWindowUtils.formatLogDIfNeeded("onWindowRemoved: appToken=%s", iBinder);
        synchronized (this.mPreviewInfoMapLock) {
            try {
                OplusSplashScreenPreviewInfo oplusSplashScreenPreviewInfo = this.mPreviewInfoCache.get(iBinder);
                if (oplusSplashScreenPreviewInfo != null) {
                    oplusSplashScreenPreviewInfo.releasePreviewBitmap();
                }
                this.mPreviewInfoCache.remove(iBinder);
            } catch (Throwable th) {
                throw th;
            }
        }
        synchronized (this.mSplashWindowAttrsLock) {
            this.mSplashWindowAttrsMap.remove(iBinder);
        }
    }

    @Override // com.android.wm.shell.startingsurface.IOplusShellStartingWindowManager
    @DummyClassSafeCall
    public boolean shouldForceUseSolidColorSplashScreen(int i, OplusStartingWindowExtendedInfo oplusStartingWindowExtendedInfo) {
        return oplusStartingWindowExtendedInfo != null && i == 3 && oplusStartingWindowExtendedInfo.isForceSolidColorSplash();
    }

    @Override // com.android.wm.shell.startingsurface.IOplusShellStartingWindowManager
    public boolean shouldUseWindowlessSplashScreen(StartingWindowInfo startingWindowInfo) {
        return false;
    }

    @Override // com.android.wm.shell.startingsurface.IOplusShellStartingWindowManager
    @DummyClassSafeCall
    public void updateStartingWindowExtendedInfo(OplusStartingWindowExtendedInfo oplusStartingWindowExtendedInfo, IBinder iBinder) {
        if (iBinder == null || oplusStartingWindowExtendedInfo == null || !oplusStartingWindowExtendedInfo.isSupportSplashScreenPreview()) {
            return;
        }
        Bitmap previewBitmap = oplusStartingWindowExtendedInfo.getPreviewBitmap();
        OplusSplashScreenPreviewInfo oplusSplashScreenPreviewInfoUpdateOrCreatePreviewInfo = updateOrCreatePreviewInfo(iBinder, previewBitmap, null);
        OplusShellStartingWindowUtils.formatLogDIfNeeded("updateStartingWindowExtendedInfo: appToken=%s, extendedInfo=%s, previewInfo=%s", iBinder, oplusStartingWindowExtendedInfo, oplusSplashScreenPreviewInfoUpdateOrCreatePreviewInfo);
        if (previewBitmap == null) {
            OplusShellStartingWindowUtils.formatLogDIfNeeded("previewBitmap is null", new Object[0]);
        } else {
            setContentViewBackground(oplusSplashScreenPreviewInfoUpdateOrCreatePreviewInfo.getContentView(), new BitmapDrawable(previewBitmap));
        }
    }

    @Override // com.android.wm.shell.startingsurface.IOplusShellStartingWindowManager
    @DummyClassSafeCall
    public Drawable getIconExt(Context context, ActivityInfo activityInfo, int i) {
        return getIconExt(context, activityInfo, i, false, false, false);
    }
}
