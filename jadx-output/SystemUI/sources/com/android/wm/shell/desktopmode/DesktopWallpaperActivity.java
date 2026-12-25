package com.android.wm.shell.desktopmode;

import android.app.ActivityManager;
import android.app.TaskInfo;
import android.app.WallpaperColors;
import android.app.WallpaperManager;
import android.content.ComponentName;
import android.content.Intent;
import android.content.res.Configuration;
import android.hardware.display.DisplayManager;
import android.os.Bundle;
import android.util.Log;
import android.view.MotionEvent;
import androidx.activity.OnBackPressedCallback;
import androidx.activity.OnBackPressedDispatcher;
import androidx.activity.OnBackPressedDispatcherKt;
import androidx.core.view.WindowInsetsControllerCompat;
import androidx.fragment.app.FragmentActivity;
import com.android.settingslib.bluetooth.BluetoothUtils$$ExternalSyntheticOutline0;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class DesktopWallpaperActivity extends FragmentActivity {
    public static final String ACTION_WALLPAPER_TOUCH = "com.android.wm.shell.desktop.action.WALLPAPER_TOUCH";
    private static final String SYSTEM_UI_PACKAGE_NAME = "com.android.systemui";
    private static final String TAG = "DesktopWallpaperActivity";
    public static final String WALLPAPER_TOUCH_EXTRA_DISPLAY_ID = "display_id";
    private DisplayManager displayManager;
    private Integer initialDisplayId;
    private WallpaperManager wallpaperManager;
    public static final Companion Companion = new Companion(null);
    private static final ComponentName wallpaperActivityComponent = new ComponentName("com.android.systemui", DesktopWallpaperActivity.class.getName());
    private int currentUser = ActivityManager.getCurrentUser();
    private final DesktopWallpaperActivity$wallpaperColorsListener$1 wallpaperColorsListener = new WallpaperManager.OnColorsChangedListener() { // from class: com.android.wm.shell.desktopmode.DesktopWallpaperActivity$wallpaperColorsListener$1
        public void onColorsChanged(WallpaperColors wallpaperColors, int i, int i2) {
            if (i2 == this.this$0.currentUser) {
                this.this$0.updateStatusBarIconColors(wallpaperColors);
            }
        }

        @Override // android.app.WallpaperManager.OnColorsChangedListener
        public void onColorsChanged(WallpaperColors wallpaperColors, int i) {
        }
    };
    private final DesktopWallpaperActivity$displayRemovedListener$1 displayRemovedListener = new DisplayManager.DisplayListener() { // from class: com.android.wm.shell.desktopmode.DesktopWallpaperActivity$displayRemovedListener$1
        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayAdded(int i) {
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayChanged(int i) {
            Integer num = this.this$0.initialDisplayId;
            if (num == null || i != num.intValue() || this.this$0.getDisplay().canHostTasks()) {
                return;
            }
            this.this$0.finish();
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayRemoved(int i) {
            Integer num = this.this$0.initialDisplayId;
            if (num != null && i == num.intValue()) {
                this.this$0.finish();
            }
        }
    };

    public static final ComponentName getWallpaperActivityComponent() {
        return Companion.getWallpaperActivityComponent();
    }

    private final WindowInsetsControllerCompat getWindowInsetsController() {
        return new WindowInsetsControllerCompat(getWindow(), getWindow().getDecorView());
    }

    public static final boolean isWallpaperComponent(ComponentName componentName) {
        return Companion.isWallpaperComponent(componentName);
    }

    public static final boolean isWallpaperTask(TaskInfo taskInfo) {
        return Companion.isWallpaperTask(taskInfo);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$0(DesktopWallpaperActivity desktopWallpaperActivity, OnBackPressedCallback onBackPressedCallback) {
        desktopWallpaperActivity.moveTaskToBack(true);
        return Unit.INSTANCE;
    }

    private final void updateFocusableFlag(boolean z) {
        if (z) {
            getWindow().clearFlags(8);
        } else {
            getWindow().addFlags(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateStatusBarIconColors(WallpaperColors wallpaperColors) {
        if (wallpaperColors != null) {
            getWindowInsetsController().setAppearanceLightStatusBars((wallpaperColors.getColorHints() & 1) != 0);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Log.d(TAG, "onCreate");
        updateFocusableFlag(false);
        OnBackPressedDispatcher onBackPressedDispatcher = getOnBackPressedDispatcher();
        DesktopWallpaperActivity$$ExternalSyntheticLambda0 desktopWallpaperActivity$$ExternalSyntheticLambda0 = new DesktopWallpaperActivity$$ExternalSyntheticLambda0();
        desktopWallpaperActivity$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        OnBackPressedDispatcherKt.addCallback(onBackPressedDispatcher, this, true, desktopWallpaperActivity$$ExternalSyntheticLambda0);
        WallpaperManager wallpaperManager = (WallpaperManager) getSystemService(WallpaperManager.class);
        this.wallpaperManager = wallpaperManager;
        if (wallpaperManager != null) {
            wallpaperManager.addOnColorsChangedListener(this.wallpaperColorsListener, getMainThreadHandler());
        }
        DisplayManager displayManager = (DisplayManager) getSystemService(DisplayManager.class);
        this.displayManager = displayManager;
        if (displayManager != null) {
            displayManager.registerDisplayListener(this.displayRemovedListener, getMainThreadHandler());
        }
        WallpaperManager wallpaperManager2 = this.wallpaperManager;
        updateStatusBarIconColors(wallpaperManager2 != null ? wallpaperManager2.getWallpaperColors(1, this.currentUser) : null);
        this.initialDisplayId = Integer.valueOf(getDisplayId());
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        WallpaperManager wallpaperManager = this.wallpaperManager;
        if (wallpaperManager != null) {
            wallpaperManager.removeOnColorsChangedListener(this.wallpaperColorsListener);
        }
        DisplayManager displayManager = this.displayManager;
        if (displayManager != null) {
            displayManager.unregisterDisplayListener(this.displayRemovedListener);
        }
    }

    public void onMovedToDisplay(int i, Configuration configuration) {
        finish();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
    }

    @Override // android.app.Activity
    public void onTopResumedActivityChanged(boolean z) {
        BluetoothUtils$$ExternalSyntheticOutline0.m("onTopResumedActivityChanged: ", TAG, z);
        updateFocusableFlag(z);
    }

    @Override // android.app.Activity
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() == 0) {
            Log.d(TAG, "onTouchEvent: " + motionEvent);
            Intent intent = new Intent(ACTION_WALLPAPER_TOUCH);
            intent.putExtra(WALLPAPER_TOUCH_EXTRA_DISPLAY_ID, getDisplayId());
            intent.setPackage(getPackageName());
            sendBroadcast(intent);
        }
        return super.onTouchEvent(motionEvent);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ void getWallpaperActivityComponent$annotations() {
        }

        public final ComponentName getWallpaperActivityComponent() {
            return DesktopWallpaperActivity.wallpaperActivityComponent;
        }

        public final boolean isWallpaperComponent(ComponentName componentName) {
            return Intrinsics.areEqual(componentName, getWallpaperActivityComponent());
        }

        public final boolean isWallpaperTask(TaskInfo taskInfo) {
            ComponentName component = taskInfo.baseIntent.getComponent();
            if (component != null) {
                return isWallpaperComponent(component);
            }
            return false;
        }

        private Companion() {
        }
    }
}
