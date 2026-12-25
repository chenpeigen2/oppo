package com.oplus.systemui.qs.tiles;

import android.content.ComponentName;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.RemoteException;
import android.provider.Settings;
import android.util.Log;
import android.widget.Switch;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import com.android.internal.logging.MetricsLogger;
import com.android.systemui.R;
import com.android.systemui.animation.Expandable;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.plugins.FalsingManager;
import com.android.systemui.plugins.qs.QSTile;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.qs.QSHost;
import com.android.systemui.qs.QsEventLogger;
import com.android.systemui.qs.external.CustomTile;
import com.android.systemui.qs.logging.QSLogger;
import com.android.systemui.qs.tileimpl.QSTileImpl;
import com.oplus.systemui.aod.controller.BaseAodClockLayoutController$bindSceneViewHolder$2$$ExternalSyntheticOutline0;
import com.oplus.systemui.qs.external.InnerCustomTileConnection;
import com.oplus.systemui.qs.utils.QsUtil;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class DolbyTile extends QSTileImpl {
    public static final Companion Companion = new Companion();
    private static final String SECURE_KEY = "secure_test";
    public static final String TILE_SPEC = "dobly";
    private InnerCustomTileConnection customTileConnection;
    public final ComponentName mComponentName;
    private final SettingsObserver mObserver;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class SettingsObserver extends ContentObserver {
        public boolean isRegisterObserver;
        private final Context mContext;
        public final Uri mUri;
        private final ContentResolver resolver;
        private final String uriPath;

        public SettingsObserver(Handler handler, Context context, String str) {
            super(handler);
            this.mContext = context;
            this.uriPath = str;
            this.mUri = Settings.Secure.getUriFor(str);
            this.resolver = context.getContentResolver();
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z, Uri uri) {
            int i = Settings.Secure.getInt(this.mContext.getContentResolver(), this.uriPath, 0);
            String str = DolbyTile.this.TAG;
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_STATUSBAR)) {
                BaseAodClockLayoutController$bindSceneViewHolder$2$$ExternalSyntheticOutline0.m(i, "onChange newValue = + ", "SystemUi--Statusbar", Bundler$$ExternalSyntheticOutline0.m16m(str, LogUtil.SEPARATOR));
            }
            DolbyTile.this.refreshState(null);
        }

        public final void registerObserver() {
            if (this.isRegisterObserver) {
                return;
            }
            this.resolver.registerContentObserver(this.mUri, false, this);
            this.isRegisterObserver = true;
        }

        public final void unRegisterObserver() {
            if (this.isRegisterObserver) {
                this.isRegisterObserver = false;
                this.resolver.unregisterContentObserver(this);
            }
        }
    }

    public DolbyTile(QSHost qSHost, QsEventLogger qsEventLogger, Looper looper, Handler handler, FalsingManager falsingManager, MetricsLogger metricsLogger, StatusBarStateController statusBarStateController, ActivityStarter activityStarter, QSLogger qSLogger, Context context, InnerCustomTileConnection.Factory factory) {
        super(qSHost, qsEventLogger, looper, handler, falsingManager, metricsLogger, statusBarStateController, activityStarter, qSLogger);
        ComponentName componentFromSpec = CustomTile.getComponentFromSpec("custom(com.android.settings/com.oplus.partners.dolby.DolbyTileService)");
        this.mComponentName = componentFromSpec;
        this.mObserver = new SettingsObserver(new Handler(Looper.getMainLooper()), this.mContext, SECURE_KEY);
        this.customTileConnection = factory.create(TILE_SPEC, componentFromSpec, context.getUser());
    }

    @Override // com.android.systemui.plugins.qs.QSTile
    public QSTile.Icon getDefaultIcon() {
        return QSTileImpl.ResourceIcon.get(R.drawable.dolby_notification_icon_normal);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public Intent getLongClickIntent() {
        Intent intentResolveIntent = QsUtil.resolveIntent(this.mContext, new Intent("android.service.quicksettings.action.QS_TILE_PREFERENCES").setPackage(this.mComponentName.getPackageName()));
        if (intentResolveIntent == null) {
            return new Intent("android.settings.APPLICATION_DETAILS_SETTINGS").setData(Uri.fromParts("package", this.mComponentName.getPackageName(), null));
        }
        intentResolveIntent.putExtra("android.intent.extra.COMPONENT_NAME", this.mComponentName);
        return intentResolveIntent;
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.plugins.qs.QSTile
    public int getMetricsCategory() {
        return 268;
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.plugins.qs.QSTile
    public CharSequence getTileLabel() {
        return this.mContext.getString(R.string.dolby_name);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public void handleClick(Expandable expandable) {
        if (((QSTile.BooleanState) getState()).state == 0) {
            return;
        }
        this.customTileConnection.onClick();
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final void handleSetListening(boolean z) {
        super.handleSetListening(z);
        this.customTileConnection.setListening(z);
        SettingsObserver settingsObserver = this.mObserver;
        if (z) {
            settingsObserver.registerObserver();
            return;
        }
        try {
            settingsObserver.unRegisterObserver();
        } catch (RemoteException e) {
            String str = this.TAG;
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_STATUSBAR)) {
                StringBuilder sbM16m = Bundler$$ExternalSyntheticOutline0.m16m(str, LogUtil.SEPARATOR);
                sbM16m.append("observer has not been observed : " + e);
                Log.d("SystemUi--Statusbar", sbM16m.toString());
            }
        }
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public void handleUpdateState(QSTile.BooleanState booleanState, Object obj) {
        int i = Settings.Secure.getInt(this.mContext.getContentResolver(), SECURE_KEY, -1);
        boolean z = i == 1;
        booleanState.value = z;
        booleanState.icon = QSTileImpl.ResourceIcon.get(z ? R.drawable.dolby_notification_icon_active : R.drawable.dolby_notification_icon_normal);
        booleanState.label = this.mContext.getString(R.string.dolby_name);
        booleanState.expandedAccessibilityClassName = Switch.class.getName();
        booleanState.contentDescription = booleanState.label;
        booleanState.state = booleanState.value ? 2 : 1;
        if (i == -1) {
            this.customTileConnection.onClick();
        }
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.plugins.qs.QSTile
    public final boolean isAvailable() {
        return this.customTileConnection.checkComponentState();
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public QSTile.BooleanState newTileState() {
        QSTile.BooleanState booleanState = new QSTile.BooleanState();
        booleanState.toggleable = true;
        return booleanState;
    }
}
