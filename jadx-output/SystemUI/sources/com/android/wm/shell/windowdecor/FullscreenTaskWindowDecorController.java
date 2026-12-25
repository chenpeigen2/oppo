package com.android.wm.shell.windowdecor;

import android.annotation.NonNull;
import android.app.ActivityManager;
import android.app.TaskStackListener;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.database.ContentObserver;
import android.graphics.Rect;
import android.hardware.input.InputManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.SystemProperties;
import android.os.customize.OplusCustomizeRestrictionManager;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.Log;
import android.util.Slog;
import android.util.SparseArray;
import android.view.GestureDetector;
import android.view.IOplusWindowStateObserver;
import android.view.InsetsState;
import android.view.MotionEvent;
import android.view.OplusWindowManager;
import android.view.SurfaceControl;
import android.view.View;
import android.view.ViewConfiguration;
import android.window.TransitionInfo;
import android.window.WindowContainerTransaction;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import androidx.fragment.app.Fragment$5$$ExternalSyntheticOutline0;
import androidx.preference.PreferenceManager;
import com.android.internal.util.ArrayUtils;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.settingslib.bluetooth.BluetoothUtils$$ExternalSyntheticOutline0;
import com.android.settingslib.volume.MediaSessions$MediaControllerRecord$$ExternalSyntheticOutline0;
import com.android.wm.shell.R;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.DisplayInsetsController;
import com.android.wm.shell.common.DisplayLayout;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.common.TaskStackListenerCallback;
import com.android.wm.shell.common.TaskStackListenerImpl;
import com.android.wm.shell.desktopmode.DesktopWallpaperActivity;
import com.android.wm.shell.fullscreen.FullscreenCaptionHandleMenu;
import com.android.wm.shell.fullscreen.FullscreenTaskDragPositioner;
import com.android.wm.shell.fullscreen.FullscreenTaskOperations;
import com.android.wm.shell.fullscreen.SmartMultiWindowStatisticHelper;
import com.android.wm.shell.shared.annotations.ShellAnimationThread;
import com.android.wm.shell.shared.annotations.ShellBackgroundThread;
import com.android.wm.shell.shared.annotations.ShellMainThread;
import com.android.wm.shell.sysui.KeyguardChangeListener;
import com.android.wm.shell.sysui.ShellController;
import com.android.wm.shell.sysui.ShellInit;
import com.android.wm.shell.transition.AdaptiveSmoothShellAnimManager;
import com.android.wm.shell.transition.TransitionAnimationUtil;
import com.android.wm.shell.transition.Transitions;
import com.android.wm.shell.windowdecor.DragDetector;
import com.android.wm.shell.windowdecor.FullscreenTaskWindowDecoration;
import com.android.wm.shell.windowdecor.common.viewhost.WindowDecorViewHost;
import com.android.wm.shell.windowdecor.common.viewhost.WindowDecorViewHostSupplier;
import com.oplus.common.observer.AggregationSettingsObserver;
import com.oplus.flexibletask.utils.FlexibleUtils;
import com.oplus.flexibletask.utils.LogUtils;
import com.oplus.flexiblewindow.FlexibleWindowManager;
import com.oplus.splitremind.SplitRemindController;
import com.oplus.splitscreen.DividerUtils;
import com.oplus.splitscreen.ReflectionHelper;
import com.oplus.splitscreen.SplitScreenAppConfig;
import com.oplus.splitscreen.SplitToggleHelper;
import com.oplus.splitscreen.observer.DisplayConfigurationObserver;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class FullscreenTaskWindowDecorController {
    public static final boolean ENABLE_FULLSCREEN_WINDOW_DECOR = SystemProperties.getBoolean("debug.fullscreendecor.enable", true);
    private static final String FEATURE_GEMINI_EXPERIENCE = "com.google.android.feature.GEMINI_EXPERIENCE";
    public static final boolean IS_IVY_PAD;
    private static final boolean IS_LIGHT_OS;
    private static final String[] NOT_SUPPORT_FULLSCREEN_WINDOW_DECOR_PRODUCTS;
    private static final String PREFERENCE_SINGLE_SPLIT_BTN_HIGH_LIGHT_CNT = "fullscreen_caption_single_split_high_light_show_cnt";
    private static final String TAG = "FullscreenTaskHandleController";
    private static final int WINDOWING_MODE_BRACKET = 115;
    private static final String productName;
    public static volatile boolean sGeminiSwitchEnable;
    public static volatile boolean sRamSizeSupport;
    private static int sSingleSplitHighLightCnt;
    private final ActivityManager mActivityManager;

    @ShellAnimationThread
    private final ShellExecutor mAnimExecutor;

    @ShellBackgroundThread
    private final ShellExecutor mBgExecutor;
    private final Context mContext;
    private final DisplayController mDisplayController;
    private final DisplayInsetsController mDisplayInsetsController;
    private final boolean mFullscreenWindowDecorEnabled;
    private ContentObserver mGeminiObserver;
    private boolean mInLockTaskMode;
    private boolean mInLockTaskModePinned;
    private final InputManager mInputManager;
    private boolean mIsSupportGemini;
    private final InnerKeyguardChangeListener mKeyguardChangeListener;
    private OplusWindowManager mOplusWindowManager;
    private IOplusWindowStateObserver mOplusWindowStateObserver;
    private final ScreenHoleHolder mScreenHoleHolder;
    private final ShellController mShellController;

    @ShellMainThread
    private final Handler mShellMainHandler;
    private final SystemUISeedlingCard mSystemUISeedlingCard;
    private FullscreenTaskDragPositioner mTaskDragPositioner;
    private final FullscreenTaskOperations mTaskOperations;
    private final ShellTaskOrganizer mTaskOrganizer;
    private final TaskStackListenerImpl mTaskStackListener;
    private IBinder mTransition;
    private boolean mTransitionDragActive;
    private final Transitions mTransitions;
    private final WindowDecorViewHostSupplier<WindowDecorViewHost> mWindowDecorViewHostSupplier;
    private final int SINGLE_SPLIT_BTN_HIGH_LIGHT_CNT_MAX = 3;
    private final FullscreenTaskWindowDecoration.Factory mFullscreenWindowDecorFactory = new FullscreenTaskWindowDecoration.Factory();
    private final SparseArray<FullscreenTaskWindowDecoration> mWindowDecorByTaskId = new SparseArray<>();
    private final SparseArray<OnInsetsChangedListener> mInsetsChangedListeners = new SparseArray<>();
    private final CopyOnWriteArraySet<Integer> mExternalDisplayIds = new CopyOnWriteArraySet<>();
    private final TaskStackListener mExtraTaskStackListener = new AnonymousClass1();

    @ShellMainThread
    private final ShellExecutor mShellMainExecutor = com.android.wm.shell.ShellMainThread.getExecutor();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.wm.shell.windowdecor.FullscreenTaskWindowDecorController$1, reason: invalid class name */
    /* loaded from: classes4.dex */
    class AnonymousClass1 extends TaskStackListener {
        public AnonymousClass1() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onLockTaskModeChanged$0() {
            FullscreenTaskWindowDecorController.this.setWindowDecorsForceHiddenIfNeed();
        }

        public void onLockTaskModeChanged(int i) {
            FullscreenTaskWindowDecorController.this.mInLockTaskMode = i != 0;
            FullscreenTaskWindowDecorController.this.mInLockTaskModePinned = i == 2;
            ShellExecutor shellExecutor = FullscreenTaskWindowDecorController.this.mShellMainExecutor;
            FullscreenTaskWindowDecorController$$ExternalSyntheticLambda0 fullscreenTaskWindowDecorController$$ExternalSyntheticLambda0 = new FullscreenTaskWindowDecorController$$ExternalSyntheticLambda0(4);
            fullscreenTaskWindowDecorController$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            shellExecutor.execute(fullscreenTaskWindowDecorController$$ExternalSyntheticLambda0);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    class InnerKeyguardChangeListener implements KeyguardChangeListener {
        private boolean mIsKeyguardOccluded;
        private boolean mIsKeyguardVisible;
        private Runnable mOnChanged;

        public InnerKeyguardChangeListener(Runnable runnable) {
            this.mOnChanged = runnable;
        }

        public boolean isKeyguardVisible() {
            return this.mIsKeyguardVisible;
        }

        public boolean isKeyguardVisibleAndOccluded() {
            return this.mIsKeyguardVisible && this.mIsKeyguardOccluded;
        }

        @Override // com.android.wm.shell.sysui.KeyguardChangeListener
        public void onKeyguardVisibilityChanged(boolean z, boolean z2, boolean z3) {
            this.mIsKeyguardVisible = z;
            this.mIsKeyguardOccluded = z2;
            int size = FullscreenTaskWindowDecorController.this.mWindowDecorByTaskId.size();
            for (int i = 0; i <= size - 1; i++) {
                FullscreenTaskWindowDecoration fullscreenTaskWindowDecoration = (FullscreenTaskWindowDecoration) FullscreenTaskWindowDecorController.this.mWindowDecorByTaskId.valueAt(i);
                if (fullscreenTaskWindowDecoration != null) {
                    fullscreenTaskWindowDecoration.onKeyguardStateChanged(z, z2);
                }
            }
            Runnable runnable = this.mOnChanged;
            if (runnable != null) {
                runnable.run();
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    class OnInsetsChangedListener implements DisplayInsetsController.OnInsetsChangedListener {
        final int mDisplayId;

        public OnInsetsChangedListener(int i) {
            this.mDisplayId = i;
        }

        @Override // com.android.wm.shell.common.DisplayInsetsController.OnInsetsChangedListener
        public void insetsChanged(int i, @NonNull InsetsState insetsState) {
            int size = FullscreenTaskWindowDecorController.this.mWindowDecorByTaskId.size();
            for (int i2 = 0; i2 <= size - 1; i2++) {
                FullscreenTaskWindowDecoration fullscreenTaskWindowDecoration = (FullscreenTaskWindowDecoration) FullscreenTaskWindowDecorController.this.mWindowDecorByTaskId.valueAt(i2);
                if (fullscreenTaskWindowDecoration != null && fullscreenTaskWindowDecoration.mTaskInfo.displayId == i) {
                    fullscreenTaskWindowDecoration.onInsetsStateChanged(insetsState);
                }
            }
        }

        public void register() {
            FullscreenTaskWindowDecorController.this.mDisplayInsetsController.addInsetsChangedListener(this.mDisplayId, this);
        }

        public void unregister() {
            FullscreenTaskWindowDecorController.this.mDisplayInsetsController.removeInsetsChangedListener(this.mDisplayId, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    class ScreenHoleHolder {
        private static final String RO_OPLUS_SCREEN_HOLE_POSITION = "ro.oplus.display.screenhole.positon";
        private final Rect mCurHoleRect = new Rect();
        private int mCurRotation = -1;
        private int mStatusBarHeight = 0;
        private final Rect mNatureHoleRect = parseScreenHoleRegion(SystemProperties.get(RO_OPLUS_SCREEN_HOLE_POSITION, "").strip());

        public ScreenHoleHolder() {
        }

        private Rect parseScreenHoleRegion(String str) {
            String[] strArrSplit;
            Rect rect = new Rect();
            if (!TextUtils.isEmpty(str) && (strArrSplit = str.split("[,:]")) != null) {
                try {
                    if (strArrSplit.length == 4) {
                        rect.set(Integer.parseInt(strArrSplit[0]), Integer.parseInt(strArrSplit[1]), Integer.parseInt(strArrSplit[2]), Integer.parseInt(strArrSplit[3]));
                        return rect;
                    }
                } catch (NumberFormatException unused) {
                    Slog.d("ScreenHoleHolder", "NumberFormatException ".concat(str));
                }
            }
            return rect;
        }

        public void updateScreenHoleRect(int i, int i2, int i3) {
            if (this.mCurRotation == i) {
                return;
            }
            this.mCurRotation = i;
            Resources resources = FullscreenTaskWindowDecorController.this.mContext.getResources();
            this.mStatusBarHeight = resources.getDimensionPixelSize(resources.getIdentifier("status_bar_height", "dimen", "android"));
            Rect rect = this.mNatureHoleRect;
            int i4 = rect.left;
            int i5 = rect.top;
            int i6 = rect.right;
            int i7 = rect.bottom;
            int i8 = this.mCurRotation;
            if (i8 == 0) {
                this.mCurHoleRect.set(i4, i5, i6, i7);
            } else if (i8 == 1) {
                this.mCurHoleRect.set(i5, i3 - i6, i7, i3 - i4);
            } else if (i8 == 2) {
                this.mCurHoleRect.set(i2 - i6, i3 - i7, i2 - i4, i3 - i5);
            } else if (i8 == 3) {
                this.mCurHoleRect.set(i2 - i7, i4, i2 - i5, i6);
            }
            FullscreenTaskWindowDecorController.this.onScreenHoleRectChanged();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    class SystemUISeedlingCard {
        private static final String EXTRA_KEY_COLLAPSE_PANEL = "collapsePanel";
        private static final String EXTRA_KEY_HIDE_CAPSULE = "hideCapsule";
        private static final String KEY_CAPSULE_EXPAND = "curState";
        private static final String KEY_DISABLE_FULLSCREEN_CAPTION = "enable";
        private static final String METHOD_SET_SEEDLING_CARD_VISIBLE = "transfer_to_fluid";
        private static final String SYSTEM_UI_SEEDLING_CARD = "statusbar_input_transfer";
        private static final String SYSTEM_UI_SEEDLING_CARD_AUTHORITY = "com.oplus.card.server.systemui.provider";
        private final Context mContext;
        private boolean mDisableFullscreenCaption;
        private final AtomicBoolean mHideSeedlingCard = new AtomicBoolean(false);
        private boolean mIsCapsuleExpand;

        public SystemUISeedlingCard(Context context, final Runnable runnable) {
            this.mContext = context;
            context.getContentResolver().registerContentObserver(Settings.Global.getUriFor(SYSTEM_UI_SEEDLING_CARD), false, new ContentObserver(null) { // from class: com.android.wm.shell.windowdecor.FullscreenTaskWindowDecorController.SystemUISeedlingCard.1
                @Override // android.database.ContentObserver
                public void onChange(boolean z, Uri uri, int i) {
                    super.onChange(z, uri, i);
                    SystemUISeedlingCard systemUISeedlingCard = SystemUISeedlingCard.this;
                    systemUISeedlingCard.updateSeedlingCardState(systemUISeedlingCard.mContext);
                    Runnable runnable2 = runnable;
                    if (runnable2 != null) {
                        runnable2.run();
                    }
                }
            });
            updateSeedlingCardState(context);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$setSystemUISeedlingCardVisible$0(boolean z) {
            try {
                Bundle bundle = new Bundle(2);
                bundle.putBoolean(EXTRA_KEY_COLLAPSE_PANEL, !z);
                bundle.putBoolean(EXTRA_KEY_HIDE_CAPSULE, !z);
                this.mContext.getContentResolver().call("com.oplus.card.server.systemui.provider", METHOD_SET_SEEDLING_CARD_VISIBLE, "", bundle);
            } catch (Exception unused) {
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void updateSeedlingCardState(Context context) {
            String string = Settings.Global.getString(context.getContentResolver(), SYSTEM_UI_SEEDLING_CARD);
            if (LogUtils.DEBUG) {
                Fragment$5$$ExternalSyntheticOutline0.m("on seedlingCardState changed:", string, "SystemUISeedlingCard");
            }
            if (TextUtils.isEmpty(string)) {
                return;
            }
            try {
                JSONObject jSONObject = new JSONObject(string);
                this.mDisableFullscreenCaption = "0".equals(jSONObject.optString("enable", "1"));
                String strOptString = jSONObject.optString(KEY_CAPSULE_EXPAND, "-1");
                this.mIsCapsuleExpand = "21".equals(strOptString) || "31".equals(strOptString) || "1".equals(strOptString);
            } catch (Exception unused) {
            }
        }

        public boolean isSeedlingCardDisableCaption() {
            return this.mDisableFullscreenCaption;
        }

        public void setSystemUISeedlingCardVisible(boolean z) {
            if (z) {
                if (!this.mHideSeedlingCard.get()) {
                    return;
                } else {
                    this.mHideSeedlingCard.set(false);
                }
            } else if (!this.mIsCapsuleExpand) {
                return;
            } else {
                this.mHideSeedlingCard.set(true);
            }
            if (LogUtils.DEBUG) {
                BluetoothUtils$$ExternalSyntheticOutline0.m("setSystemUISeedlingCardVisible:", "SystemUISeedlingCard", z);
            }
            ShellExecutor executor = com.android.wm.shell.ShellBackgroundThread.getExecutor();
            FullscreenTaskWindowDecorController$SystemUISeedlingCard$$ExternalSyntheticLambda0 fullscreenTaskWindowDecorController$SystemUISeedlingCard$$ExternalSyntheticLambda0 = new FullscreenTaskWindowDecorController$SystemUISeedlingCard$$ExternalSyntheticLambda0();
            fullscreenTaskWindowDecorController$SystemUISeedlingCard$$ExternalSyntheticLambda0.f$0 = this;
            fullscreenTaskWindowDecorController$SystemUISeedlingCard$$ExternalSyntheticLambda0.f$1 = z;
            VarHandle.storeStoreFence();
            executor.execute(fullscreenTaskWindowDecorController$SystemUISeedlingCard$$ExternalSyntheticLambda0);
        }
    }

    static {
        IS_IVY_PAD = "25928".equals(SystemProperties.get("ro.product.supported_versions")) || "25929".equals(SystemProperties.get("ro.product.supported_versions")) || "25980".equals(SystemProperties.get("ro.product.supported_versions"));
        sGeminiSwitchEnable = false;
        sRamSizeSupport = true;
        IS_LIGHT_OS = SystemProperties.getBoolean("ro.oplus.lightos", false);
        NOT_SUPPORT_FULLSCREEN_WINDOW_DECOR_PRODUCTS = new String[]{"OPD2201", "OPD2202", "OPD2203", "OPD2405", "OPD2406", "OPD2407", "OPD2408"};
        productName = Build.PRODUCT;
        sSingleSplitHighLightCnt = -1;
    }

    public FullscreenTaskWindowDecorController(Context context, @ShellMainThread Handler handler, @ShellBackgroundThread ShellExecutor shellExecutor, @ShellAnimationThread ShellExecutor shellExecutor2, ShellInit shellInit, ShellTaskOrganizer shellTaskOrganizer, Transitions transitions, DisplayController displayController, ShellController shellController, DisplayInsetsController displayInsetsController, TaskStackListenerImpl taskStackListenerImpl, @NonNull WindowDecorViewHostSupplier<WindowDecorViewHost> windowDecorViewHostSupplier) {
        int i = 3;
        this.mContext = context;
        this.mShellMainHandler = handler;
        this.mBgExecutor = shellExecutor;
        this.mAnimExecutor = shellExecutor2;
        this.mTaskOrganizer = shellTaskOrganizer;
        this.mTransitions = transitions;
        this.mShellController = shellController;
        this.mDisplayController = displayController;
        this.mDisplayInsetsController = displayInsetsController;
        this.mTaskStackListener = taskStackListenerImpl;
        this.mTaskOperations = new FullscreenTaskOperations(shellTaskOrganizer, transitions);
        FullscreenTaskWindowDecorController$$ExternalSyntheticLambda0 fullscreenTaskWindowDecorController$$ExternalSyntheticLambda0 = new FullscreenTaskWindowDecorController$$ExternalSyntheticLambda0(1 == true ? 1 : 0);
        fullscreenTaskWindowDecorController$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.mKeyguardChangeListener = new InnerKeyguardChangeListener(fullscreenTaskWindowDecorController$$ExternalSyntheticLambda0);
        this.mInputManager = (InputManager) context.getSystemService("input");
        ActivityManager activityManager = (ActivityManager) context.getSystemService(ActivityManager.class);
        this.mActivityManager = activityManager;
        FullscreenTaskWindowDecorController$$ExternalSyntheticLambda0 fullscreenTaskWindowDecorController$$ExternalSyntheticLambda02 = new FullscreenTaskWindowDecorController$$ExternalSyntheticLambda0(2);
        fullscreenTaskWindowDecorController$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        this.mSystemUISeedlingCard = new SystemUISeedlingCard(context, fullscreenTaskWindowDecorController$$ExternalSyntheticLambda02);
        this.mScreenHoleHolder = new ScreenHoleHolder();
        this.mWindowDecorViewHostSupplier = windowDecorViewHostSupplier;
        boolean zFullscreenWindowDecorEnabled = fullscreenWindowDecorEnabled();
        this.mFullscreenWindowDecorEnabled = zFullscreenWindowDecorEnabled;
        if (zFullscreenWindowDecorEnabled) {
            FullscreenTaskWindowDecorController$$ExternalSyntheticLambda0 fullscreenTaskWindowDecorController$$ExternalSyntheticLambda03 = new FullscreenTaskWindowDecorController$$ExternalSyntheticLambda0(i);
            fullscreenTaskWindowDecorController$$ExternalSyntheticLambda03.f$0 = this;
            VarHandle.storeStoreFence();
            shellInit.addInitCallback(fullscreenTaskWindowDecorController$$ExternalSyntheticLambda03, this);
        }
        AdaptiveSmoothShellAnimManager.getInstance().setFullscreenTaskWindowDecorController(this);
        boolean zHasSystemFeature = context.getPackageManager().hasSystemFeature(FEATURE_GEMINI_EXPERIENCE);
        this.mIsSupportGemini = zHasSystemFeature;
        if (zHasSystemFeature) {
            checkGeminiSwitchStatus();
        }
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        try {
            activityManager.getMemoryInfo(memoryInfo);
        } catch (Exception e) {
            e.fillInStackTrace();
        }
        long j = memoryInfo.totalMem;
        if (j > 0) {
            sRamSizeSupport = ((double) j) / 1.073741824E9d > 8.0d;
        }
        Slog.d(TAG, "RamSizeSupport" + sRamSizeSupport);
    }

    private int calculateWindowDecorHandleViewBottomPadding() {
        Rect rect = this.mScreenHoleHolder.mCurHoleRect;
        int i = this.mScreenHoleHolder.mStatusBarHeight;
        int iDpToPx = DividerUtils.dpToPx(26.0f, this.mContext.getResources());
        int iCenterY = (this.mScreenHoleHolder.mCurRotation != 0 || rect.centerY() <= 0) ? -1 : (i - (iDpToPx / 2)) - rect.centerY();
        if (iCenterY < 0) {
            iCenterY = (i - iDpToPx) / 2;
        }
        if (LogUtils.DEBUG) {
            StringBuilder sb = new StringBuilder("calculateWindowDecorHandleViewBottomPadding:mCurHoleRect=");
            sb.append(rect);
            sb.append("mStatusBarHeight=");
            sb.append(i);
            sb.append("bottomPadding=");
            Fragment$5$$ExternalSyntheticOutline0.m(iCenterY, "ScreenHoleHolder", sb);
        }
        return Math.max(iCenterY, 0);
    }

    private void checkGeminiSwitchStatus() {
        this.mGeminiObserver = new ContentObserver(null) { // from class: com.android.wm.shell.windowdecor.FullscreenTaskWindowDecorController.4
            @Override // android.database.ContentObserver
            public void onChange(boolean z, Uri uri, int i) {
                super.onChange(z, uri, i);
                FullscreenTaskWindowDecorController.this.updateGeminiEnable();
            }
        };
        this.mContext.getContentResolver().registerContentObserver(Settings.Secure.getUriFor("navigation_mode"), false, this.mGeminiObserver);
        this.mContext.getContentResolver().registerContentObserver(Settings.Secure.getUriFor("circle_to_search_corner_assist_enable"), false, this.mGeminiObserver);
        this.mContext.getContentResolver().registerContentObserver(Settings.Secure.getUriFor("circle_to_search_corner_assist_enable_navi"), false, this.mGeminiObserver);
        updateGeminiEnable();
    }

    private void createWindowDecoration(ActivityManager.RunningTaskInfo runningTaskInfo, SurfaceControl surfaceControl, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, boolean z) {
        int i;
        FullscreenTaskWindowDecoration fullscreenTaskWindowDecoration = this.mWindowDecorByTaskId.get(runningTaskInfo.taskId);
        if (fullscreenTaskWindowDecoration != null) {
            fullscreenTaskWindowDecoration.close();
        }
        List<FullscreenTaskWindowDecoration> allDecors = getAllDecors();
        if (!allDecors.isEmpty()) {
            for (FullscreenTaskWindowDecoration fullscreenTaskWindowDecoration2 : allDecors) {
                ActivityManager.RunningTaskInfo runningTaskInfo2 = fullscreenTaskWindowDecoration2.mTaskInfo;
                if (runningTaskInfo2 != null && runningTaskInfo.taskId != (i = runningTaskInfo2.taskId) && this.mTaskOrganizer.getRunningTaskInfo(i) == null) {
                    if (LogUtils.DEBUG) {
                        ExifInterface$$ExternalSyntheticOutline1.m(i, "find Decoration not with RunningTaskInfo, we need to close it. taskId = ", "createWindowDecoration");
                    }
                    fullscreenTaskWindowDecoration2.close();
                    this.mWindowDecorByTaskId.remove(i);
                }
            }
        }
        FullscreenTaskWindowDecoration fullscreenTaskWindowDecorationCreate = this.mFullscreenWindowDecorFactory.create(this.mContext, this.mTransitions, this.mDisplayController, this.mTaskOrganizer, runningTaskInfo, surfaceControl, this.mShellMainHandler, this.mBgExecutor, this.mAnimExecutor, this.mWindowDecorViewHostSupplier);
        this.mWindowDecorByTaskId.put(runningTaskInfo.taskId, fullscreenTaskWindowDecorationCreate);
        TouchEventListener touchEventListener = new TouchEventListener(this, runningTaskInfo, 0);
        fullscreenTaskWindowDecorationCreate.setIndicatorTransitionRunning(z);
        fullscreenTaskWindowDecorationCreate.setCaptionListeners(touchEventListener, touchEventListener);
        fullscreenTaskWindowDecorationCreate.onKeyguardStateChanged(this.mKeyguardChangeListener.mIsKeyguardVisible, this.mKeyguardChangeListener.mIsKeyguardOccluded);
        setWindowDecorForceHidden(fullscreenTaskWindowDecorationCreate);
        setWindowDecorOnTopFocusedDisplay(fullscreenTaskWindowDecorationCreate, runningTaskInfo);
        fullscreenTaskWindowDecorationCreate.setHandleViewBottomPadding(calculateWindowDecorHandleViewBottomPadding());
        fullscreenTaskWindowDecorationCreate.relayout(runningTaskInfo, transaction, transaction2, runningTaskInfo.isFocused);
    }

    private static boolean forceCloseFullScreenWindowDecor() {
        String[] strArr = NOT_SUPPORT_FULLSCREEN_WINDOW_DECOR_PRODUCTS;
        String str = productName;
        if (!ArrayUtils.contains(strArr, str)) {
            return false;
        }
        MediaSessions$MediaControllerRecord$$ExternalSyntheticOutline0.m(str, " don't support fullscreen window decor", TAG);
        return true;
    }

    public static boolean fullscreenWindowDecorEnabled() {
        if (!IS_LIGHT_OS && !forceCloseFullScreenWindowDecor() && ENABLE_FULLSCREEN_WINDOW_DECOR) {
            if (SplitToggleHelper.getInstance().mIsTabletDevice) {
                return true;
            }
            if ((SplitToggleHelper.getInstance().mIsFoldDevice && !SplitToggleHelper.getInstance().mIsFlipDevice) || FlexibleWindowManager.getInstance().isConnectedDisplaySupported()) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public List<FullscreenTaskWindowDecoration> getAllDecors() {
        ArrayList arrayList = new ArrayList();
        int size = this.mWindowDecorByTaskId.size();
        for (int i = 0; i <= size - 1; i++) {
            FullscreenTaskWindowDecoration fullscreenTaskWindowDecorationValueAt = this.mWindowDecorByTaskId.valueAt(i);
            if (fullscreenTaskWindowDecorationValueAt != null) {
                arrayList.add(fullscreenTaskWindowDecorationValueAt);
            }
        }
        return arrayList;
    }

    private FullscreenTaskWindowDecoration getFocusedDecor() {
        for (int size = this.mWindowDecorByTaskId.size() - 1; size >= 0; size--) {
            FullscreenTaskWindowDecoration fullscreenTaskWindowDecorationValueAt = this.mWindowDecorByTaskId.valueAt(size);
            if (fullscreenTaskWindowDecorationValueAt != null && fullscreenTaskWindowDecorationValueAt.mTaskInfo.isVisible() && fullscreenTaskWindowDecorationValueAt.mTaskInfo.isFocused) {
                return fullscreenTaskWindowDecorationValueAt;
            }
        }
        return null;
    }

    private int getIntSharedPreferences(String str, int i) {
        return PreferenceManager.getDefaultSharedPreferences(this.mContext).getInt(str, i);
    }

    private List<FullscreenTaskWindowDecoration> getVisibleDecors() {
        ArrayList arrayList = new ArrayList();
        for (int size = this.mWindowDecorByTaskId.size() - 1; size >= 0; size--) {
            FullscreenTaskWindowDecoration fullscreenTaskWindowDecorationValueAt = this.mWindowDecorByTaskId.valueAt(size);
            if (fullscreenTaskWindowDecorationValueAt != null && fullscreenTaskWindowDecorationValueAt.mTaskInfo.isVisible()) {
                arrayList.add(fullscreenTaskWindowDecorationValueAt);
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleCaptionThroughStatusBar(MotionEvent motionEvent, FullscreenTaskWindowDecoration fullscreenTaskWindowDecoration) {
        if (fullscreenTaskWindowDecoration == null) {
            if (motionEvent.getActionMasked() == 1) {
                this.mTaskDragPositioner = null;
                this.mTransitionDragActive = false;
                return;
            }
            return;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.mTransitionDragActive = true;
            fullscreenTaskWindowDecoration.setDragActive(true);
            return;
        }
        if (actionMasked != 1) {
            if (actionMasked == 2) {
                if (this.mTransitionDragActive) {
                    FullscreenTaskDragPositioner fullscreenTaskDragPositioner = this.mTaskDragPositioner;
                    if (fullscreenTaskDragPositioner != null) {
                        fullscreenTaskDragPositioner.onDragMove(motionEvent);
                        return;
                    } else {
                        ReflectionHelper.OplusSplitScreenManager_transferTouchToStatusBar();
                        return;
                    }
                }
                return;
            }
            if (actionMasked != 3) {
                return;
            }
        }
        if (this.mTransitionDragActive) {
            this.mTransitionDragActive = false;
            fullscreenTaskWindowDecoration.setDragActive(false);
            FullscreenTaskDragPositioner fullscreenTaskDragPositioner2 = this.mTaskDragPositioner;
            if (fullscreenTaskDragPositioner2 != null) {
                fullscreenTaskDragPositioner2.onDragEnd(motionEvent);
                this.mSystemUISeedlingCard.setSystemUISeedlingCardVisible(true);
                this.mTaskDragPositioner = null;
            }
        }
    }

    private boolean hasExternalDisplayConnected() {
        return !this.mExternalDisplayIds.isEmpty();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isExternalDisplayConnected(int i) {
        return this.mExternalDisplayIds.contains(Integer.valueOf(i));
    }

    private boolean isFullscreenTaskRotation(TransitionInfo.Change change) {
        return (change.getStartRotation() == 0 || change.getStartRotation() == 2) && (change.getEndRotation() == 1 || change.getEndRotation() == 3);
    }

    private static boolean isLargeEnough(ActivityManager.RunningTaskInfo runningTaskInfo) {
        return runningTaskInfo != null && runningTaskInfo.configuration.smallestScreenWidthDp >= 600;
    }

    private boolean isLauncher(Intent intent) {
        if (intent != null) {
            return intent.getComponent() != null ? "com.android.launcher".equals(intent.getComponent().getPackageName()) : "com.android.launcher".equals(intent.getPackage());
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0() {
        ShellExecutor shellExecutor = this.mShellMainExecutor;
        FullscreenTaskWindowDecorController$$ExternalSyntheticLambda0 fullscreenTaskWindowDecorController$$ExternalSyntheticLambda0 = new FullscreenTaskWindowDecorController$$ExternalSyntheticLambda0(0);
        fullscreenTaskWindowDecorController$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        shellExecutor.execute(fullscreenTaskWindowDecorController$$ExternalSyntheticLambda0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$1() {
        ShellExecutor shellExecutor = this.mShellMainExecutor;
        FullscreenTaskWindowDecorController$$ExternalSyntheticLambda0 fullscreenTaskWindowDecorController$$ExternalSyntheticLambda0 = new FullscreenTaskWindowDecorController$$ExternalSyntheticLambda0(0);
        fullscreenTaskWindowDecorController$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        shellExecutor.execute(fullscreenTaskWindowDecorController$$ExternalSyntheticLambda0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onInit() {
        DisplayConfigurationObserver.getInstance().setDisplayController(this.mDisplayController);
        this.mShellController.addKeyguardChangeListener(this.mKeyguardChangeListener);
        OnInsetsChangedListener onInsetsChangedListener = new OnInsetsChangedListener(this.mContext.getDisplayId());
        onInsetsChangedListener.register();
        this.mInsetsChangedListeners.put(this.mContext.getDisplayId(), onInsetsChangedListener);
        this.mDisplayController.addDisplayWindowListener(new OnDisplaysChangedListener(this, 0));
        this.mTaskStackListener.addListener(new TaskStackListenerCallback() { // from class: com.android.wm.shell.windowdecor.FullscreenTaskWindowDecorController.2
            @Override // com.android.wm.shell.common.TaskStackListenerCallback
            public void onTaskDescriptionChanged(ActivityManager.RunningTaskInfo runningTaskInfo) {
                FullscreenTaskWindowDecoration fullscreenTaskWindowDecoration = (FullscreenTaskWindowDecoration) FullscreenTaskWindowDecorController.this.mWindowDecorByTaskId.get(runningTaskInfo.taskId);
                if (fullscreenTaskWindowDecoration != null) {
                    fullscreenTaskWindowDecoration.onTaskDescriptionChanged(runningTaskInfo);
                }
            }
        });
        try {
            ActivityManager.getService().registerTaskStackListener(this.mExtraTaskStackListener);
        } catch (Exception unused) {
        }
        this.mOplusWindowManager = new OplusWindowManager();
        this.mOplusWindowStateObserver = new IOplusWindowStateObserver.Stub() { // from class: com.android.wm.shell.windowdecor.FullscreenTaskWindowDecorController.3
            public void onWindowStateChange(Bundle bundle) {
                if (bundle.getBoolean("panorama_workstation_launcher_shown", false)) {
                    List allDecors = FullscreenTaskWindowDecorController.this.getAllDecors();
                    if (allDecors.isEmpty()) {
                        return;
                    }
                    Iterator it = allDecors.iterator();
                    while (it.hasNext()) {
                        ((FullscreenTaskWindowDecoration) it.next()).notifyLauncherShown();
                    }
                }
            }
        };
        try {
            Slog.d(TAG, "registering window state observer");
            this.mOplusWindowManager.registerOplusWindowStateObserver(this.mOplusWindowStateObserver);
        } catch (Exception e) {
            Slog.e(TAG, "Error registering window state observer: ", e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onScreenHoleRectChanged() {
        List<FullscreenTaskWindowDecoration> allDecors = getAllDecors();
        if (allDecors.isEmpty()) {
            return;
        }
        int iCalculateWindowDecorHandleViewBottomPadding = calculateWindowDecorHandleViewBottomPadding();
        Iterator<FullscreenTaskWindowDecoration> it = allDecors.iterator();
        while (it.hasNext()) {
            it.next().setHandleViewBottomPadding(iCalculateWindowDecorHandleViewBottomPadding);
        }
    }

    private void putIntSharedPreferences(String str, int i) {
        SharedPreferences.Editor editorEdit = PreferenceManager.getDefaultSharedPreferences(this.mContext).edit();
        editorEdit.putInt(str, i);
        editorEdit.apply();
    }

    private void setWindowDecorForceHidden(FullscreenTaskWindowDecoration fullscreenTaskWindowDecoration) {
        FullscreenTaskDragPositioner fullscreenTaskDragPositioner;
        if (fullscreenTaskWindowDecoration != null) {
            boolean z = (this.mScreenHoleHolder.mCurRotation == 0 || this.mScreenHoleHolder.mCurRotation == 2) && IS_IVY_PAD;
            if (this.mInLockTaskMode || ((this.mSystemUISeedlingCard.isSeedlingCardDisableCaption() || z) && !isExternalDisplayConnected(fullscreenTaskWindowDecoration.mTaskInfo.displayId))) {
                fullscreenTaskWindowDecoration.setForceHidden(true, this.mInLockTaskModePinned);
            } else {
                fullscreenTaskWindowDecoration.setForceHidden(false, this.mInLockTaskModePinned);
            }
        }
        if (!this.mKeyguardChangeListener.isKeyguardVisible() || (fullscreenTaskDragPositioner = this.mTaskDragPositioner) == null || fullscreenTaskWindowDecoration == null) {
            return;
        }
        fullscreenTaskDragPositioner.onTaskVanished(fullscreenTaskWindowDecoration.mTaskInfo);
    }

    private void setWindowDecorOnTopFocusedDisplay(FullscreenTaskWindowDecoration fullscreenTaskWindowDecoration, ActivityManager.RunningTaskInfo runningTaskInfo) {
        if (!hasExternalDisplayConnected()) {
            fullscreenTaskWindowDecoration.setDecorOnTopFocusedDisplay(true);
            return;
        }
        int displayId = runningTaskInfo.getDisplayId();
        if (displayId == 0 || isExternalDisplayConnected(displayId)) {
            fullscreenTaskWindowDecoration.setDecorOnTopFocusedDisplay(displayId == FlexibleUtils.getTopFocusedDisplayId(runningTaskInfo));
        } else {
            fullscreenTaskWindowDecoration.setDecorOnTopFocusedDisplay(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setWindowDecorsForceHiddenIfNeed() {
        List<FullscreenTaskWindowDecoration> allDecors = getAllDecors();
        if (allDecors.isEmpty()) {
            return;
        }
        Iterator<FullscreenTaskWindowDecoration> it = allDecors.iterator();
        while (it.hasNext()) {
            setWindowDecorForceHidden(it.next());
        }
    }

    private boolean shouldShowWindowDecor(ActivityManager.RunningTaskInfo runningTaskInfo, boolean z) {
        int i;
        FullscreenTaskWindowDecoration focusedDecor;
        if ((runningTaskInfo.getWindowingMode() != 1 && runningTaskInfo.getWindowingMode() != 120) || AggregationSettingsObserver.getInstance().inSuperPowerSaveMode() || AggregationSettingsObserver.getInstance().inKidsMode() || AggregationSettingsObserver.getInstance().inZenMode()) {
            return false;
        }
        boolean launchTaskToFullscreen = FlexibleUtils.getLaunchTaskToFullscreen(runningTaskInfo);
        if (TransitionAnimationUtil.getScenario(runningTaskInfo.getConfiguration()) != 0 && !launchTaskToFullscreen) {
            return false;
        }
        ComponentName topActivity = FlexibleUtils.getTopActivity(runningTaskInfo);
        if (topActivity != null && SplitScreenAppConfig.getInstance().inDisableFullscreenCaptionList(topActivity)) {
            return false;
        }
        if (!runningTaskInfo.isFocused && !z && (focusedDecor = getFocusedDecor()) != null) {
            ActivityManager.RunningTaskInfo runningTaskInfo2 = focusedDecor.mTaskInfo;
            if (runningTaskInfo2.displayId == runningTaskInfo.displayId && runningTaskInfo2.taskId != runningTaskInfo.taskId) {
                return false;
            }
        }
        return !DesktopWallpaperActivity.isWallpaperTask(runningTaskInfo) && runningTaskInfo.getActivityType() == 1 && ((i = runningTaskInfo.displayId) == 0 || isExternalDisplayConnected(i)) && isLargeEnough(runningTaskInfo) && !runningTaskInfo.configuration.windowConfiguration.isAlwaysOnTop();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateGeminiEnable() {
        if (!this.mIsSupportGemini) {
            sGeminiSwitchEnable = false;
            return;
        }
        int currentUser = ActivityManager.getCurrentUser();
        boolean z = Settings.Secure.getIntForUser(this.mContext.getContentResolver(), "navigation_mode", -1, currentUser) == 2;
        Context context = this.mContext;
        if (z) {
            sGeminiSwitchEnable = Settings.Secure.getIntForUser(context.getContentResolver(), "circle_to_search_corner_assist_enable_navi", 1, currentUser) == 1;
        } else {
            sGeminiSwitchEnable = Settings.Secure.getIntForUser(context.getContentResolver(), "circle_to_search_corner_assist_enable", 1, currentUser) == 1;
        }
        if (LogUtils.DEBUG) {
            StringBuilder sbM = KeyguardLogger$$ExternalSyntheticOutline0.m("updateGeminiEnable user = ", currentUser, " isInGesturalNavigation = ", " sGeminiSwitchEnable = ", z);
            sbM.append(sGeminiSwitchEnable);
            Slog.d(TAG, sbM.toString());
        }
    }

    public void destroyWindowDecoration(ActivityManager.RunningTaskInfo runningTaskInfo) {
        FullscreenTaskWindowDecoration fullscreenTaskWindowDecoration = this.mWindowDecorByTaskId.get(runningTaskInfo.taskId);
        if (fullscreenTaskWindowDecoration == null) {
            return;
        }
        fullscreenTaskWindowDecoration.close();
        this.mWindowDecorByTaskId.remove(runningTaskInfo.taskId);
    }

    public void finishTransition(IBinder iBinder) {
        if (this.mTransition == iBinder) {
            this.mTransition = null;
        }
    }

    public void notifyOpenTransitionCanBeCancel() {
        List<FullscreenTaskWindowDecoration> allDecors = getAllDecors();
        if (allDecors.isEmpty()) {
            return;
        }
        for (FullscreenTaskWindowDecoration fullscreenTaskWindowDecoration : allDecors) {
            ActivityManager.RunningTaskInfo runningTaskInfo = fullscreenTaskWindowDecoration.mTaskInfo;
            if (runningTaskInfo != null && runningTaskInfo.isVisible()) {
                fullscreenTaskWindowDecoration.notifyOpenTransitionCanBeCancel();
            }
        }
    }

    public void onIndicatorTransitionFinished(ActivityManager.RunningTaskInfo runningTaskInfo) {
        FullscreenTaskWindowDecoration fullscreenTaskWindowDecoration = this.mWindowDecorByTaskId.get(runningTaskInfo.taskId);
        if (fullscreenTaskWindowDecoration == null) {
            return;
        }
        fullscreenTaskWindowDecoration.setIndicatorTransitionRunning(false);
        fullscreenTaskWindowDecoration.onIndicatorTransitionFinished();
    }

    public void onRecentAnimationStart(TransitionInfo transitionInfo) {
        ActivityManager.RunningTaskInfo taskInfo;
        if (transitionInfo == null) {
            return;
        }
        for (int i = 0; i < transitionInfo.getChanges().size(); i++) {
            TransitionInfo.Change change = (TransitionInfo.Change) transitionInfo.getChanges().get(i);
            if (change != null && change.getMode() == 4 && (taskInfo = change.getTaskInfo()) != null && taskInfo.isVisible && FlexibleUtils.isTopSupportAppInnerSplit(taskInfo)) {
                FullscreenTaskWindowDecoration fullscreenTaskWindowDecoration = this.mWindowDecorByTaskId.get(taskInfo.taskId);
                if (fullscreenTaskWindowDecoration != null) {
                    fullscreenTaskWindowDecoration.onRecentAnimationStart();
                    return;
                }
                return;
            }
        }
    }

    public void onTaskAppeared(ActivityManager.RunningTaskInfo runningTaskInfo, SurfaceControl surfaceControl) {
        if (this.mFullscreenWindowDecorEnabled && runningTaskInfo != null && FlexibleUtils.isOplusCloneTask(runningTaskInfo)) {
            FullscreenTaskWindowDecoration fullscreenTaskWindowDecoration = this.mWindowDecorByTaskId.get(runningTaskInfo.taskId);
            if (!shouldShowWindowDecor(runningTaskInfo)) {
                if (fullscreenTaskWindowDecoration != null) {
                    destroyWindowDecoration(runningTaskInfo);
                }
            } else {
                SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
                if (fullscreenTaskWindowDecoration == null) {
                    createWindowDecoration(runningTaskInfo, surfaceControl, transaction, transaction, false);
                } else {
                    fullscreenTaskWindowDecoration.relayout(runningTaskInfo, transaction, transaction, runningTaskInfo.isFocused);
                }
                transaction.apply();
            }
        }
    }

    public void onTaskChanging(TransitionInfo.Change change, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2) {
        FullscreenTaskDragPositioner fullscreenTaskDragPositioner;
        ActivityManager.RunningTaskInfo taskInfo = change.getTaskInfo();
        SurfaceControl leash = change.getLeash();
        if (this.mTransitionDragActive && (fullscreenTaskDragPositioner = this.mTaskDragPositioner) != null && taskInfo.taskId != fullscreenTaskDragPositioner.getDragTaskId() && taskInfo.isVisible && !isLauncher(taskInfo.baseIntent)) {
            this.mTaskDragPositioner.interruptDrag();
        }
        FullscreenTaskWindowDecoration fullscreenTaskWindowDecoration = this.mWindowDecorByTaskId.get(taskInfo.taskId);
        if (!shouldShowWindowDecor(taskInfo)) {
            if (fullscreenTaskWindowDecoration != null) {
                destroyWindowDecoration(taskInfo);
            }
        } else {
            if (fullscreenTaskWindowDecoration == null) {
                createWindowDecoration(taskInfo, leash, transaction, transaction2, false);
                return;
            }
            fullscreenTaskWindowDecoration.setIsFullscreenTaskRotationChange(isFullscreenTaskRotation(change));
            setWindowDecorForceHidden(fullscreenTaskWindowDecoration);
            setWindowDecorOnTopFocusedDisplay(fullscreenTaskWindowDecoration, taskInfo);
            fullscreenTaskWindowDecoration.relayout(taskInfo, transaction, transaction2, taskInfo.isFocused);
        }
    }

    public void onTaskClosing(ActivityManager.RunningTaskInfo runningTaskInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2) {
        FullscreenTaskWindowDecoration fullscreenTaskWindowDecoration = this.mWindowDecorByTaskId.get(runningTaskInfo.taskId);
        if (fullscreenTaskWindowDecoration == null) {
            return;
        }
        fullscreenTaskWindowDecoration.onTaskClosing();
        fullscreenTaskWindowDecoration.setIndicatorTransitionRunning(true);
        fullscreenTaskWindowDecoration.relayout(runningTaskInfo, transaction, transaction2, runningTaskInfo.isFocused);
    }

    public void onTaskInfoChanged(ActivityManager.RunningTaskInfo runningTaskInfo, ActivityManager.RunningTaskInfo runningTaskInfo2) {
        int i;
        ActivityManager.RunningTaskInfo runningTaskInfo3;
        if (this.mFullscreenWindowDecorEnabled && runningTaskInfo != null && (i = runningTaskInfo2.taskId) == runningTaskInfo.taskId) {
            FullscreenTaskWindowDecoration fullscreenTaskWindowDecoration = this.mWindowDecorByTaskId.get(i);
            int scenario = TransitionAnimationUtil.getScenario(runningTaskInfo.getConfiguration());
            int scenario2 = TransitionAnimationUtil.getScenario(runningTaskInfo2.getConfiguration());
            boolean z = scenario != scenario2;
            if (!z) {
                z = scenario2 == 0 && isLargeEnough(runningTaskInfo) != isLargeEnough(runningTaskInfo2);
                if (!z) {
                    ComponentName topActivity = FlexibleUtils.getTopActivity(runningTaskInfo);
                    ComponentName topActivity2 = FlexibleUtils.getTopActivity(runningTaskInfo2);
                    if (topActivity != null && topActivity2 != null) {
                        z = SplitScreenAppConfig.getInstance().inDisableFullscreenCaptionList(topActivity) != SplitScreenAppConfig.getInstance().inDisableFullscreenCaptionList(topActivity2);
                    }
                }
            }
            int windowingMode = runningTaskInfo.getWindowingMode();
            int windowingMode2 = runningTaskInfo2.getWindowingMode();
            if (!z) {
                z = windowingMode != windowingMode2 && (windowingMode == 115 || windowingMode2 == 115);
            }
            int displayId = runningTaskInfo.getDisplayId();
            int displayId2 = runningTaskInfo2.getDisplayId();
            if (!z) {
                z = displayId != displayId2;
            }
            if (!z) {
                runningTaskInfo3 = runningTaskInfo2;
                if (fullscreenTaskWindowDecoration != null) {
                    setWindowDecorOnTopFocusedDisplay(fullscreenTaskWindowDecoration, runningTaskInfo3);
                    fullscreenTaskWindowDecoration.relayout(runningTaskInfo3);
                }
            } else {
                if (!shouldShowWindowDecor(runningTaskInfo2)) {
                    if (fullscreenTaskWindowDecoration != null) {
                        destroyWindowDecoration(runningTaskInfo2);
                        return;
                    }
                    return;
                }
                SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
                if (fullscreenTaskWindowDecoration == null) {
                    runningTaskInfo3 = runningTaskInfo2;
                    createWindowDecoration(runningTaskInfo3, this.mTaskOrganizer.getTaskSurface(runningTaskInfo2.taskId), transaction, transaction, false);
                } else {
                    runningTaskInfo3 = runningTaskInfo2;
                    setWindowDecorOnTopFocusedDisplay(fullscreenTaskWindowDecoration, runningTaskInfo3);
                    fullscreenTaskWindowDecoration.relayout(runningTaskInfo3, transaction, transaction, runningTaskInfo3.isFocused);
                }
                transaction.apply();
            }
            if (FlexibleUtils.getTopRunningActivityHash(runningTaskInfo) == FlexibleUtils.getTopRunningActivityHash(runningTaskInfo3) || fullscreenTaskWindowDecoration == null) {
                return;
            }
            fullscreenTaskWindowDecoration.closeHandleMenu();
        }
    }

    public boolean onTaskOpening(ActivityManager.RunningTaskInfo runningTaskInfo, SurfaceControl surfaceControl, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2) {
        FullscreenTaskDragPositioner fullscreenTaskDragPositioner;
        if (this.mTransitionDragActive && (fullscreenTaskDragPositioner = this.mTaskDragPositioner) != null && runningTaskInfo.taskId != fullscreenTaskDragPositioner.getDragTaskId()) {
            this.mTaskDragPositioner.interruptDrag();
        }
        if (!shouldShowWindowDecor(runningTaskInfo, true)) {
            return false;
        }
        createWindowDecoration(runningTaskInfo, surfaceControl, transaction, transaction2, true);
        return true;
    }

    public void onTaskVanished(ActivityManager.RunningTaskInfo runningTaskInfo) {
        if (this.mFullscreenWindowDecorEnabled) {
            FullscreenTaskWindowDecoration fullscreenTaskWindowDecoration = this.mWindowDecorByTaskId.get(runningTaskInfo.taskId);
            if (fullscreenTaskWindowDecoration != null) {
                fullscreenTaskWindowDecoration.onTaskVanished();
            }
            destroyWindowDecoration(runningTaskInfo);
            FullscreenTaskDragPositioner fullscreenTaskDragPositioner = this.mTaskDragPositioner;
            if (fullscreenTaskDragPositioner != null) {
                fullscreenTaskDragPositioner.onTaskVanished(runningTaskInfo);
            }
        }
    }

    public void onToBacking(ActivityManager.RunningTaskInfo runningTaskInfo, SurfaceControl surfaceControl, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2) {
        FullscreenTaskWindowDecoration fullscreenTaskWindowDecoration = this.mWindowDecorByTaskId.get(runningTaskInfo.taskId);
        if (fullscreenTaskWindowDecoration != null) {
            fullscreenTaskWindowDecoration.setIndicatorTransitionRunning(true);
            fullscreenTaskWindowDecoration.relayout(runningTaskInfo, transaction, transaction2, runningTaskInfo.isFocused);
        }
    }

    public void onToFronting(ActivityManager.RunningTaskInfo runningTaskInfo, SurfaceControl surfaceControl, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2) {
        FullscreenTaskDragPositioner fullscreenTaskDragPositioner;
        if (this.mTransitionDragActive && (fullscreenTaskDragPositioner = this.mTaskDragPositioner) != null && runningTaskInfo.taskId != fullscreenTaskDragPositioner.getDragTaskId() && runningTaskInfo.isVisible && !isLauncher(runningTaskInfo.baseIntent)) {
            this.mTaskDragPositioner.interruptDrag();
        }
        FullscreenTaskWindowDecoration fullscreenTaskWindowDecoration = this.mWindowDecorByTaskId.get(runningTaskInfo.taskId);
        if (!shouldShowWindowDecor(runningTaskInfo)) {
            if (fullscreenTaskWindowDecoration != null) {
                destroyWindowDecoration(runningTaskInfo);
            }
        } else {
            if (fullscreenTaskWindowDecoration == null) {
                createWindowDecoration(runningTaskInfo, surfaceControl, transaction, transaction2, true);
                return;
            }
            fullscreenTaskWindowDecoration.setIndicatorTransitionRunning(true);
            setWindowDecorForceHidden(fullscreenTaskWindowDecoration);
            fullscreenTaskWindowDecoration.relayout(runningTaskInfo, transaction, transaction2, runningTaskInfo.isFocused);
        }
    }

    public boolean shouldSingleSplitBtnHighLight() {
        if (sSingleSplitHighLightCnt < 0) {
            sSingleSplitHighLightCnt = getIntSharedPreferences(PREFERENCE_SINGLE_SPLIT_BTN_HIGH_LIGHT_CNT, 0);
        }
        int i = sSingleSplitHighLightCnt;
        if (i >= 3) {
            return false;
        }
        int i2 = i + 1;
        sSingleSplitHighLightCnt = i2;
        putIntSharedPreferences(PREFERENCE_SINGLE_SPLIT_BTN_HIGH_LIGHT_CNT, i2);
        return true;
    }

    public void startTransition(IBinder iBinder) {
        this.mTransition = iBinder;
    }

    public void updateTransition(IBinder iBinder, IBinder iBinder2) {
        this.mTransition = iBinder2;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    class OnDisplaysChangedListener implements DisplayController.OnDisplaysChangedListener {
        private OnDisplaysChangedListener() {
        }

        private void updateScreenHoleHolder(int i) {
            DisplayLayout displayLayout = FullscreenTaskWindowDecorController.this.mDisplayController.getDisplayLayout(i);
            if (displayLayout != null) {
                FullscreenTaskWindowDecorController.this.mScreenHoleHolder.updateScreenHoleRect(displayLayout.rotation(), displayLayout.width(), displayLayout.height());
            }
        }

        @Override // com.android.wm.shell.common.DisplayController.OnDisplaysChangedListener
        public void onDisplayAdded(int i) {
            if (i != 0) {
                if (!FlexibleUtils.isExternalDisplay(i, FullscreenTaskWindowDecorController.this.mContext)) {
                    return;
                } else {
                    FullscreenTaskWindowDecorController.this.mExternalDisplayIds.add(Integer.valueOf(i));
                }
            }
            updateScreenHoleHolder(i);
            if (((OnInsetsChangedListener) FullscreenTaskWindowDecorController.this.mInsetsChangedListeners.get(i)) == null) {
                OnInsetsChangedListener onInsetsChangedListener = FullscreenTaskWindowDecorController.this.new OnInsetsChangedListener(i);
                onInsetsChangedListener.register();
                FullscreenTaskWindowDecorController.this.mInsetsChangedListeners.put(i, onInsetsChangedListener);
            }
        }

        @Override // com.android.wm.shell.common.DisplayController.OnDisplaysChangedListener
        public void onDisplayConfigurationChanged(int i, Configuration configuration) {
            if (i == 0 || FullscreenTaskWindowDecorController.this.isExternalDisplayConnected(i)) {
                updateScreenHoleHolder(i);
            }
        }

        @Override // com.android.wm.shell.common.DisplayController.OnDisplaysChangedListener
        public void onDisplayRemoved(int i) {
            if (i != 0) {
                if (!FlexibleUtils.isExternalDisplay(i, FullscreenTaskWindowDecorController.this.mContext)) {
                    return;
                } else {
                    FullscreenTaskWindowDecorController.this.mExternalDisplayIds.remove(Integer.valueOf(i));
                }
            }
            OnInsetsChangedListener onInsetsChangedListener = (OnInsetsChangedListener) FullscreenTaskWindowDecorController.this.mInsetsChangedListeners.get(i);
            if (onInsetsChangedListener == null) {
                return;
            }
            onInsetsChangedListener.unregister();
            FullscreenTaskWindowDecorController.this.mInsetsChangedListeners.remove(i);
        }

        public /* synthetic */ OnDisplaysChangedListener(FullscreenTaskWindowDecorController fullscreenTaskWindowDecorController, int i) {
            this();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    class TouchEventListener implements View.OnClickListener, View.OnTouchListener, DragDetector.MotionEventHandler {
        private final DragDetector mDragDetector;
        private final GestureDetector mGestureDetector;
        private boolean mIsDragging;
        private final int mTaskId;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.wm.shell.windowdecor.FullscreenTaskWindowDecorController$TouchEventListener$3, reason: invalid class name */
        class AnonymousClass3 implements FullscreenCaptionHandleMenu.MenuHandler {
            final /* synthetic */ FullscreenTaskWindowDecoration val$decoration;

            public AnonymousClass3(FullscreenTaskWindowDecoration fullscreenTaskWindowDecoration) {
                this.val$decoration = fullscreenTaskWindowDecoration;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public /* synthetic */ void lambda$onCloseBtnClick$2(int i) {
                FullscreenTaskWindowDecorController.this.mTaskOperations.closeTask(i);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public /* synthetic */ void lambda$onFreeformBtnClick$1(int i) {
                FullscreenTaskWindowDecorController.this.mTaskOperations.moveTaskToFreeform(i);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public /* synthetic */ void lambda$onNewWindowBtnClick$3(int i) {
                FullscreenTaskWindowDecorController.this.mTaskOperations.startNewWindow(i);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public /* synthetic */ void lambda$onSingleSplitBtnClick$4(int i) {
                FullscreenTaskWindowDecorController.this.mTaskOperations.requestToAppInnerSplit(i);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public /* synthetic */ void lambda$onSplitScreenBtnClick$0(int i) {
                FullscreenTaskWindowDecorController.this.mTaskOperations.moveTaskToSplitScreen(i);
            }

            @Override // com.android.wm.shell.fullscreen.FullscreenCaptionHandleMenu.MenuHandler
            public void onCloseBtnClick(int i) {
                ShellExecutor shellExecutor = FullscreenTaskWindowDecorController.this.mShellMainExecutor;
                FullscreenTaskWindowDecorController$TouchEventListener$3$$ExternalSyntheticLambda0 fullscreenTaskWindowDecorController$TouchEventListener$3$$ExternalSyntheticLambda0 = new FullscreenTaskWindowDecorController$TouchEventListener$3$$ExternalSyntheticLambda0(4);
                fullscreenTaskWindowDecorController$TouchEventListener$3$$ExternalSyntheticLambda0.f$0 = this;
                fullscreenTaskWindowDecorController$TouchEventListener$3$$ExternalSyntheticLambda0.f$1 = i;
                VarHandle.storeStoreFence();
                shellExecutor.execute(fullscreenTaskWindowDecorController$TouchEventListener$3$$ExternalSyntheticLambda0);
                SmartMultiWindowStatisticHelper.eventTrackingFullWindowBarMenu(FullscreenTaskWindowDecorController.this.mContext, "Close");
            }

            @Override // com.android.wm.shell.fullscreen.FullscreenCaptionHandleMenu.MenuHandler
            public void onFreeformBtnClick(int i) {
                ShellExecutor shellExecutor = FullscreenTaskWindowDecorController.this.mShellMainExecutor;
                FullscreenTaskWindowDecorController$TouchEventListener$3$$ExternalSyntheticLambda0 fullscreenTaskWindowDecorController$TouchEventListener$3$$ExternalSyntheticLambda0 = new FullscreenTaskWindowDecorController$TouchEventListener$3$$ExternalSyntheticLambda0(3);
                fullscreenTaskWindowDecorController$TouchEventListener$3$$ExternalSyntheticLambda0.f$0 = this;
                fullscreenTaskWindowDecorController$TouchEventListener$3$$ExternalSyntheticLambda0.f$1 = i;
                VarHandle.storeStoreFence();
                shellExecutor.execute(fullscreenTaskWindowDecorController$TouchEventListener$3$$ExternalSyntheticLambda0);
                SmartMultiWindowStatisticHelper.eventTrackingFullWindowBarMenu(FullscreenTaskWindowDecorController.this.mContext, "FloatingWindow");
            }

            @Override // com.android.wm.shell.fullscreen.FullscreenCaptionHandleMenu.MenuHandler
            public void onHandleMenuClosed() {
                if (TouchEventListener.this.mIsDragging || FullscreenTaskWindowDecorController.this.isExternalDisplayConnected(this.val$decoration.mTaskInfo.displayId)) {
                    return;
                }
                FullscreenTaskWindowDecorController.this.mSystemUISeedlingCard.setSystemUISeedlingCardVisible(true);
            }

            @Override // com.android.wm.shell.fullscreen.FullscreenCaptionHandleMenu.MenuHandler
            public void onHandleMenuOpened() {
                SplitRemindController.getInstance(FullscreenTaskWindowDecorController.this.mShellMainHandler).removeSplitRecommendation(null, "menu_show");
                if (FullscreenTaskWindowDecorController.this.isExternalDisplayConnected(this.val$decoration.mTaskInfo.displayId)) {
                    return;
                }
                FullscreenTaskWindowDecorController.this.mSystemUISeedlingCard.setSystemUISeedlingCardVisible(false);
            }

            @Override // com.android.wm.shell.fullscreen.FullscreenCaptionHandleMenu.MenuHandler
            public void onNewWindowBtnClick(int i) {
                ShellExecutor shellExecutor = FullscreenTaskWindowDecorController.this.mShellMainExecutor;
                FullscreenTaskWindowDecorController$TouchEventListener$3$$ExternalSyntheticLambda0 fullscreenTaskWindowDecorController$TouchEventListener$3$$ExternalSyntheticLambda0 = new FullscreenTaskWindowDecorController$TouchEventListener$3$$ExternalSyntheticLambda0(2);
                fullscreenTaskWindowDecorController$TouchEventListener$3$$ExternalSyntheticLambda0.f$0 = this;
                fullscreenTaskWindowDecorController$TouchEventListener$3$$ExternalSyntheticLambda0.f$1 = i;
                VarHandle.storeStoreFence();
                shellExecutor.execute(fullscreenTaskWindowDecorController$TouchEventListener$3$$ExternalSyntheticLambda0);
            }

            @Override // com.android.wm.shell.fullscreen.FullscreenCaptionHandleMenu.MenuHandler
            public void onSingleSplitBtnClick(int i) {
                ShellExecutor shellExecutor = FullscreenTaskWindowDecorController.this.mShellMainExecutor;
                FullscreenTaskWindowDecorController$TouchEventListener$3$$ExternalSyntheticLambda0 fullscreenTaskWindowDecorController$TouchEventListener$3$$ExternalSyntheticLambda0 = new FullscreenTaskWindowDecorController$TouchEventListener$3$$ExternalSyntheticLambda0(0);
                fullscreenTaskWindowDecorController$TouchEventListener$3$$ExternalSyntheticLambda0.f$0 = this;
                fullscreenTaskWindowDecorController$TouchEventListener$3$$ExternalSyntheticLambda0.f$1 = i;
                VarHandle.storeStoreFence();
                shellExecutor.execute(fullscreenTaskWindowDecorController$TouchEventListener$3$$ExternalSyntheticLambda0);
                SmartMultiWindowStatisticHelper.eventTrackingFullWindowBarMenu(FullscreenTaskWindowDecorController.this.mContext, "In-appSplitView");
                SmartMultiWindowStatisticHelper.eventTrackingInsideAppPs(FullscreenTaskWindowDecorController.this.mContext, this.val$decoration.mTaskInfo.topActivity);
            }

            @Override // com.android.wm.shell.fullscreen.FullscreenCaptionHandleMenu.MenuHandler
            public void onSplitScreenBtnClick(int i) {
                ShellExecutor shellExecutor = FullscreenTaskWindowDecorController.this.mShellMainExecutor;
                FullscreenTaskWindowDecorController$TouchEventListener$3$$ExternalSyntheticLambda0 fullscreenTaskWindowDecorController$TouchEventListener$3$$ExternalSyntheticLambda0 = new FullscreenTaskWindowDecorController$TouchEventListener$3$$ExternalSyntheticLambda0(1);
                fullscreenTaskWindowDecorController$TouchEventListener$3$$ExternalSyntheticLambda0.f$0 = this;
                fullscreenTaskWindowDecorController$TouchEventListener$3$$ExternalSyntheticLambda0.f$1 = i;
                VarHandle.storeStoreFence();
                shellExecutor.execute(fullscreenTaskWindowDecorController$TouchEventListener$3$$ExternalSyntheticLambda0);
                SmartMultiWindowStatisticHelper.eventTrackingFullWindowBarMenu(FullscreenTaskWindowDecorController.this.mContext, "SplitView");
            }
        }

        private TouchEventListener(final ActivityManager.RunningTaskInfo runningTaskInfo) {
            this.mTaskId = runningTaskInfo.taskId;
            this.mDragDetector = new DragDetector(this, 0L, ViewConfiguration.get(FullscreenTaskWindowDecorController.this.mContext).getScaledTouchSlop());
            this.mGestureDetector = new GestureDetector(FullscreenTaskWindowDecorController.this.mContext, new GestureDetector.SimpleOnGestureListener() { // from class: com.android.wm.shell.windowdecor.FullscreenTaskWindowDecorController.TouchEventListener.1
                @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
                public void onLongPress(MotionEvent motionEvent) {
                    if (FullscreenTaskWindowDecorController.this.isExternalDisplayConnected(runningTaskInfo.displayId)) {
                        Log.w(FullscreenTaskWindowDecorController.TAG, "not support long press on ExternalDisplay: " + runningTaskInfo.displayId);
                        return;
                    }
                    if (FullscreenTaskWindowDecorController.this.mTaskDragPositioner == null) {
                        FullscreenTaskWindowDecoration fullscreenTaskWindowDecoration = (FullscreenTaskWindowDecoration) FullscreenTaskWindowDecorController.this.mWindowDecorByTaskId.get(TouchEventListener.this.mTaskId);
                        if (fullscreenTaskWindowDecoration == null || FullscreenTaskWindowDecorController.this.mTransition != null) {
                            Log.w(FullscreenTaskWindowDecorController.TAG, "invalid status decoration:" + fullscreenTaskWindowDecoration + " transition:" + FullscreenTaskWindowDecorController.this.mTransition);
                            return;
                        }
                        FullScreenCornerGuideTipManager.getsInstance().postHideTips("longPressCaption");
                        TouchEventListener.this.mIsDragging = true;
                        fullscreenTaskWindowDecoration.closeHandleMenu();
                        FullscreenTaskWindowDecorController fullscreenTaskWindowDecorController = FullscreenTaskWindowDecorController.this;
                        fullscreenTaskWindowDecorController.mTaskDragPositioner = new FullscreenTaskDragPositioner(fullscreenTaskWindowDecorController.mContext, fullscreenTaskWindowDecoration.mTaskInfo, fullscreenTaskWindowDecoration.getLeash(), FullscreenTaskWindowDecorController.this.mTaskOrganizer);
                        FullscreenTaskWindowDecorController.this.mTaskDragPositioner.onDragStart(motionEvent, true);
                        FullscreenTaskWindowDecorController.this.mSystemUISeedlingCard.setSystemUISeedlingCardVisible(false);
                    }
                }
            });
        }

        private void moveTaskToFront(ActivityManager.RunningTaskInfo runningTaskInfo) {
            if (runningTaskInfo.isFocused) {
                return;
            }
            WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
            windowContainerTransaction.reorder(runningTaskInfo.token, true);
            FullscreenTaskWindowDecorController.this.mTaskOrganizer.applyTransaction(windowContainerTransaction);
        }

        private void updateDragStatus(int i) {
            if (i != 0 && i != 1) {
                if (i == 2) {
                    this.mIsDragging = true;
                    return;
                } else if (i != 3) {
                    return;
                }
            }
            this.mIsDragging = false;
        }

        @Override // com.android.wm.shell.windowdecor.DragDetector.MotionEventHandler
        public boolean handleMotionEvent(View view, MotionEvent motionEvent) {
            if (view == null) {
                return false;
            }
            FullscreenTaskWindowDecoration fullscreenTaskWindowDecoration = (FullscreenTaskWindowDecoration) FullscreenTaskWindowDecorController.this.mWindowDecorByTaskId.get(this.mTaskId);
            if (view.getId() != R.id.caption_handle) {
                return false;
            }
            FullscreenTaskWindowDecorController.this.handleCaptionThroughStatusBar(motionEvent, fullscreenTaskWindowDecoration);
            boolean z = this.mIsDragging;
            updateDragStatus(motionEvent.getActionMasked());
            return z;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ActivityManager.RunningTaskInfo lastFocusedTaskInfo;
            if (this.mIsDragging) {
                this.mIsDragging = false;
                return;
            }
            final FullscreenTaskWindowDecoration fullscreenTaskWindowDecoration = (FullscreenTaskWindowDecoration) FullscreenTaskWindowDecorController.this.mWindowDecorByTaskId.get(this.mTaskId);
            if (fullscreenTaskWindowDecoration == null) {
                return;
            }
            if (fullscreenTaskWindowDecoration.isTaskIndicatorDragging()) {
                Slog.d(FullscreenTaskWindowDecorController.TAG, "Task Indicator is dragging");
                return;
            }
            if (view.getId() == R.id.caption_handle) {
                if (fullscreenTaskWindowDecoration.mTaskInfo.isFocused || (lastFocusedTaskInfo = FullscreenTaskWindowDecorController.this.mTaskOrganizer.getLastFocusedTaskInfo()) == null || TransitionAnimationUtil.getScenario(lastFocusedTaskInfo.getConfiguration()) == 1) {
                    if (!fullscreenTaskWindowDecoration.isHandleMenuActive() && FullscreenTaskWindowDecorController.this.mTaskDragPositioner == null) {
                        fullscreenTaskWindowDecoration.createHandleMenu(new FullscreenCaptionHandleMenu.MenuPolicy() { // from class: com.android.wm.shell.windowdecor.FullscreenTaskWindowDecorController.TouchEventListener.2
                            @Override // com.android.wm.shell.fullscreen.FullscreenCaptionHandleMenu.MenuPolicy
                            public boolean shouldEnableFreeformBtn() {
                                ActivityManager.RunningTaskInfo runningTaskInfo = fullscreenTaskWindowDecoration.mTaskInfo;
                                return FlexibleUtils.isSupportFreeform(runningTaskInfo, runningTaskInfo.userId, null);
                            }

                            @Override // com.android.wm.shell.fullscreen.FullscreenCaptionHandleMenu.MenuPolicy
                            public boolean shouldEnableSplitscreenBtn() {
                                return FlexibleWindowManager.getInstance().isPocketStudioMultiWindowSupported(fullscreenTaskWindowDecoration.mTaskInfo) && !OplusCustomizeRestrictionManager.getInstance(FullscreenTaskWindowDecorController.this.mContext).getSplitScreenDisable((ComponentName) null);
                            }

                            @Override // com.android.wm.shell.fullscreen.FullscreenCaptionHandleMenu.MenuPolicy
                            public boolean shouldShowNewWindowBtn() {
                                if (!FlexibleUtils.isSupportNewWindow(fullscreenTaskWindowDecoration.mTaskInfo)) {
                                    return false;
                                }
                                ActivityManager.RunningTaskInfo runningTaskInfo = fullscreenTaskWindowDecoration.mTaskInfo;
                                return FlexibleUtils.isSupportFreeform(runningTaskInfo, runningTaskInfo.userId, null);
                            }

                            @Override // com.android.wm.shell.fullscreen.FullscreenCaptionHandleMenu.MenuPolicy
                            public boolean shouldShowSingleSplitBtn() {
                                return FlexibleUtils.isTopSupportAppInnerSplit(fullscreenTaskWindowDecoration.mTaskInfo) && !FullscreenTaskWindowDecorController.this.isExternalDisplayConnected(fullscreenTaskWindowDecoration.mTaskInfo.displayId);
                            }

                            @Override // com.android.wm.shell.fullscreen.FullscreenCaptionHandleMenu.MenuPolicy
                            public boolean shouldShowSplitscreenBtn() {
                                return !FullscreenTaskWindowDecorController.this.isExternalDisplayConnected(fullscreenTaskWindowDecoration.mTaskInfo.displayId);
                            }

                            @Override // com.android.wm.shell.fullscreen.FullscreenCaptionHandleMenu.MenuPolicy
                            public boolean shouldSingleSplitBtnHighLight() {
                                return FullscreenTaskWindowDecorController.this.shouldSingleSplitBtnHighLight();
                            }
                        }, new AnonymousClass3(fullscreenTaskWindowDecoration));
                    } else if (fullscreenTaskWindowDecoration.isHandleMenuActive() && FullscreenTaskWindowDecorController.this.mTaskDragPositioner == null) {
                        fullscreenTaskWindowDecoration.closeHandleMenu();
                    }
                }
            }
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            FullscreenTaskWindowDecoration fullscreenTaskWindowDecoration;
            ActivityManager.RunningTaskInfo lastFocusedTaskInfo;
            if (view.getId() != R.id.caption_handle || (fullscreenTaskWindowDecoration = (FullscreenTaskWindowDecoration) FullscreenTaskWindowDecorController.this.mWindowDecorByTaskId.get(this.mTaskId)) == null) {
                return false;
            }
            if (fullscreenTaskWindowDecoration.isTaskIndicatorDragging()) {
                Slog.d(FullscreenTaskWindowDecorController.TAG, "Task Indicator is dragging");
                return false;
            }
            if (!fullscreenTaskWindowDecoration.mTaskInfo.isFocused && !this.mIsDragging && (lastFocusedTaskInfo = FullscreenTaskWindowDecorController.this.mTaskOrganizer.getLastFocusedTaskInfo()) != null && !lastFocusedTaskInfo.configuration.windowConfiguration.isAlwaysOnTop() && !FlexibleUtils.isFlexibleTaskAndHasCaption(lastFocusedTaskInfo)) {
                return false;
            }
            if (motionEvent.getActionMasked() == 0) {
                moveTaskToFront(fullscreenTaskWindowDecoration.mTaskInfo);
            }
            this.mGestureDetector.onTouchEvent(motionEvent);
            return this.mDragDetector.onMotionEvent(view, motionEvent);
        }

        public /* synthetic */ TouchEventListener(FullscreenTaskWindowDecorController fullscreenTaskWindowDecorController, ActivityManager.RunningTaskInfo runningTaskInfo, int i) {
            this(runningTaskInfo);
        }
    }

    private boolean shouldShowWindowDecor(ActivityManager.RunningTaskInfo runningTaskInfo) {
        return shouldShowWindowDecor(runningTaskInfo, false);
    }
}
