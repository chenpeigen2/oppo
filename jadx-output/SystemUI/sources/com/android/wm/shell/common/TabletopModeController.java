package com.android.wm.shell.common;

import android.R;
import android.annotation.NonNull;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.SystemProperties;
import android.util.ArraySet;
import com.android.internal.annotations.VisibleForTesting;
import com.android.internal.protolog.ProtoLogImpl_938057023;
import com.android.wm.shell.common.DevicePostureController;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.shared.annotations.ShellMainThread;
import com.android.wm.shell.sysui.ShellInit;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class TabletopModeController implements DevicePostureController.OnDevicePostureChangedListener, DisplayController.OnDisplaysChangedListener {
    public static final int PREFERRED_TABLETOP_HALF_BOTTOM = 1;
    public static final int PREFERRED_TABLETOP_HALF_TOP = 0;
    private static final boolean PREFER_TOP_HALF_IN_TABLETOP = SystemProperties.getBoolean("persist.wm.debug.prefer_top_half_in_tabletop", true);
    private static final long TABLETOP_MODE_DELAY_MILLIS = 1000;
    private final Context mContext;
    private int mDevicePosture;
    private final DevicePostureController mDevicePostureController;
    private final DisplayController mDisplayController;
    private int mDisplayRotation;
    private Boolean mLastIsInTabletopModeForCallback;
    private final ShellExecutor mMainExecutor;

    @VisibleForTesting
    final Runnable mOnEnterTabletopModeCallback;
    private final Set<Integer> mTabletopModeRotations = new ArraySet();
    private final List<OnTabletopModeChangedListener> mListeners = new ArrayList();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface OnTabletopModeChangedListener {
        void onTabletopModeChanged(boolean z);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes7.dex */
    public @interface PreferredTabletopHalf {
    }

    public TabletopModeController(Context context, ShellInit shellInit, DevicePostureController devicePostureController, DisplayController displayController, @ShellMainThread ShellExecutor shellExecutor) {
        TabletopModeController$$ExternalSyntheticLambda1 tabletopModeController$$ExternalSyntheticLambda1 = new TabletopModeController$$ExternalSyntheticLambda1(0);
        tabletopModeController$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        this.mOnEnterTabletopModeCallback = tabletopModeController$$ExternalSyntheticLambda1;
        this.mDevicePosture = 0;
        this.mDisplayRotation = -1;
        this.mContext = context;
        this.mDevicePostureController = devicePostureController;
        this.mDisplayController = displayController;
        this.mMainExecutor = shellExecutor;
        TabletopModeController$$ExternalSyntheticLambda1 tabletopModeController$$ExternalSyntheticLambda12 = new TabletopModeController$$ExternalSyntheticLambda1(1);
        tabletopModeController$$ExternalSyntheticLambda12.f$0 = this;
        VarHandle.storeStoreFence();
        shellInit.addInitCallback(tabletopModeController$$ExternalSyntheticLambda12, this);
    }

    private boolean isHalfOpened(int i) {
        return i == 2;
    }

    private boolean isInTabletopMode() {
        return isHalfOpened(this.mDevicePosture) && this.mTabletopModeRotations.contains(Integer.valueOf(this.mDisplayRotation));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0() {
        if (isInTabletopMode()) {
            mayBroadcastOnTabletopModeChange(true);
        }
    }

    private void mayBroadcastOnTabletopModeChange(boolean z) {
        Boolean bool = this.mLastIsInTabletopModeForCallback;
        if (bool == null || bool.booleanValue() != z) {
            List<OnTabletopModeChangedListener> list = this.mListeners;
            TabletopModeController$$ExternalSyntheticLambda0 tabletopModeController$$ExternalSyntheticLambda0 = new TabletopModeController$$ExternalSyntheticLambda0();
            tabletopModeController$$ExternalSyntheticLambda0.f$0 = z;
            VarHandle.storeStoreFence();
            list.forEach(tabletopModeController$$ExternalSyntheticLambda0);
            this.mLastIsInTabletopModeForCallback = Boolean.valueOf(z);
        }
    }

    private void onDevicePostureOrDisplayRotationChanged(int i, int i2) {
        boolean zIsInTabletopMode = isInTabletopMode();
        this.mDevicePosture = i;
        this.mDisplayRotation = i2;
        boolean zIsInTabletopMode2 = isInTabletopMode();
        this.mMainExecutor.removeCallbacks(this.mOnEnterTabletopModeCallback);
        if (zIsInTabletopMode || !zIsInTabletopMode2) {
            mayBroadcastOnTabletopModeChange(false);
        } else {
            this.mMainExecutor.executeDelayed(this.mOnEnterTabletopModeCallback, TABLETOP_MODE_DELAY_MILLIS);
        }
    }

    public int getPreferredHalfInTabletopMode() {
        return !PREFER_TOP_HALF_IN_TABLETOP ? 1 : 0;
    }

    @Override // com.android.wm.shell.common.DevicePostureController.OnDevicePostureChangedListener
    public void onDevicePostureChanged(int i) {
        if (this.mDevicePosture != i) {
            onDevicePostureOrDisplayRotationChanged(i, this.mDisplayRotation);
        }
    }

    @Override // com.android.wm.shell.common.DisplayController.OnDisplaysChangedListener
    public void onDisplayConfigurationChanged(int i, Configuration configuration) {
        int displayRotation = configuration.windowConfiguration.getDisplayRotation();
        if (i != 0 || displayRotation == this.mDisplayRotation) {
            return;
        }
        onDevicePostureOrDisplayRotationChanged(this.mDevicePosture, displayRotation);
    }

    @VisibleForTesting
    public void onInit() throws Resources.NotFoundException {
        this.mDevicePostureController.registerOnDevicePostureChangedListener(this);
        this.mDisplayController.addDisplayWindowListener(this);
        int[] intArray = this.mContext.getResources().getIntArray(R.array.config_displayWhiteBalanceHighLightAmbientBrightnesses);
        if (intArray == null || intArray.length == 0) {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_FOLDABLE_enabled[4]) {
                ProtoLogImpl_938057023.e(ShellProtoLogGroup.WM_SHELL_FOLDABLE, 1209522085953878031L, 0L, null);
                return;
            }
            return;
        }
        for (int i : intArray) {
            if (i == 0) {
                this.mTabletopModeRotations.add(0);
            } else if (i == 90) {
                this.mTabletopModeRotations.add(1);
            } else if (i == 180) {
                this.mTabletopModeRotations.add(2);
            } else if (i == 270) {
                this.mTabletopModeRotations.add(3);
            } else if (ProtoLogImpl_938057023.Cache.WM_SHELL_FOLDABLE_enabled[4]) {
                ProtoLogImpl_938057023.e(ShellProtoLogGroup.WM_SHELL_FOLDABLE, -8225940378403785830L, 1L, Long.valueOf(i));
            }
        }
    }

    public void registerOnTabletopModeChangedListener(@NonNull OnTabletopModeChangedListener onTabletopModeChangedListener) {
        if (onTabletopModeChangedListener == null || this.mListeners.contains(onTabletopModeChangedListener)) {
            return;
        }
        this.mListeners.add(onTabletopModeChangedListener);
        onTabletopModeChangedListener.onTabletopModeChanged(isInTabletopMode());
    }

    public void unregisterOnTabletopModeChangedListener(@NonNull OnTabletopModeChangedListener onTabletopModeChangedListener) {
        this.mListeners.remove(onTabletopModeChangedListener);
    }
}
