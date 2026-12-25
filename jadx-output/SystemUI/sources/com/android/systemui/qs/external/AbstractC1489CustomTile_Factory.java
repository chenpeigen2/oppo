package com.android.systemui.qs.external;

import android.content.ComponentName;
import android.content.Context;
import android.os.Binder;
import android.os.Handler;
import android.os.Looper;
import android.service.quicksettings.Tile;
import android.view.WindowManagerGlobal;
import com.android.internal.logging.MetricsLogger;
import com.android.systemui.ActivityIntentHelper;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.plugins.FalsingManager;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.qs.QSHost;
import com.android.systemui.qs.QsEventLogger;
import com.android.systemui.qs.logging.QSLogger;
import com.android.systemui.settings.DisplayTracker;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* renamed from: com.android.systemui.qs.external.CustomTile_Factory, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1489CustomTile_Factory {
    public static CustomTile newInstance(Lazy lazy, QsEventLogger qsEventLogger, Looper looper, Handler handler, FalsingManager falsingManager, MetricsLogger metricsLogger, StatusBarStateController statusBarStateController, ActivityStarter activityStarter, QSLogger qSLogger, String str, Context context, CustomTileStatePersister customTileStatePersister, TileServices tileServices, DisplayTracker displayTracker, ActivityIntentHelper activityIntentHelper) {
        CustomTile customTile = new CustomTile((QSHost) lazy.get(), qsEventLogger, looper, handler, falsingManager, metricsLogger, statusBarStateController, activityStarter, qSLogger);
        customTile.mToken = new Binder();
        customTile.mInitialDefaultIconFetched = new AtomicBoolean(false);
        customTile.mBindAppWhenListening = true;
        customTile.mShoulDisableTile = false;
        customTile.mIsOplusQsTile = false;
        customTile.mActivityIntentHelper = activityIntentHelper;
        customTile.mTileServices = tileServices;
        customTile.mWindowManager = WindowManagerGlobal.getWindowManagerService();
        ComponentName componentNameUnflattenFromString = ComponentName.unflattenFromString(str);
        customTile.mComponent = componentNameUnflattenFromString;
        customTile.mTile = new Tile();
        customTile.mUserContext = context;
        int userId = context.getUserId();
        customTile.mUser = userId;
        customTile.mKey = new TileServiceKey(componentNameUnflattenFromString, userId);
        TileServiceManager tileWrapper = tileServices.getTileWrapper(customTile);
        customTile.mServiceManager = tileWrapper;
        customTile.mService = tileWrapper.getTileService();
        customTile.mCustomTileStatePersister = customTileStatePersister;
        customTile.mDisplayTracker = displayTracker;
        StringBuilder sb = new StringBuilder();
        sb.append(customTile.TAG);
        int iLastIndexOf = str.lastIndexOf(".");
        sb.append(iLastIndexOf < 0 ? str : str.substring(iLastIndexOf));
        customTile.TAG = sb.toString();
        VarHandle.storeStoreFence();
        return customTile;
    }
}
