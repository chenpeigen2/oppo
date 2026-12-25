package com.oplus.systemui.qs.tiles;

import android.content.ComponentName;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import android.text.TextUtils;
import android.widget.Switch;
import com.android.internal.logging.MetricsLogger;
import com.android.systemui.R;
import com.android.systemui.animation.Expandable;
import com.android.systemui.oplusutils.OsBinderCacheUtils;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.plugins.FalsingManager;
import com.android.systemui.plugins.qs.QSTile;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.qs.OplusQsBackUpEx;
import com.android.systemui.qs.QSHost;
import com.android.systemui.qs.QsEventLogger;
import com.android.systemui.qs.external.CustomTile;
import com.android.systemui.qs.logging.QSLogger;
import com.android.systemui.qs.tileimpl.QSTileImpl;
import com.oplus.systemui.qs.external.InnerCustomTileConnection;
import com.oplus.systemui.qs.utils.Iris5Util;
import com.oplus.systemui.qs.utils.OsieUtil;
import com.oplus.systemui.qs.utils.QsUtil;
import com.oplusos.systemui.common.feature.FlavorTwoFeatureOption;
import com.oplusos.systemui.common.feature.QSFeatureOption;
import com.oplusos.systemui.qs.util.QsSettingsValueProxy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OsieTile extends QSTileImpl {
    public static final Companion Companion = new Companion();
    private static final String KEY_OSIE_IRIS5_SWITCH = "osie_iris5_switch";
    public static final String TILE_SPEC = "osie";
    private InnerCustomTileConnection customTileConnection;
    public final ComponentName mComponentName;
    public boolean mIsCheck;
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

        public SettingsObserver(Handler handler, Context context) {
            super(handler);
            this.mContext = context;
            this.mUri = Settings.Secure.getUriFor("osie_iris5_switch");
            this.resolver = context.getContentResolver();
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z, Uri uri) {
            boolean z2 = Settings.Secure.getInt(this.mContext.getContentResolver(), "osie_iris5_switch", 0) == 1;
            if (Intrinsics.areEqual(this.mUri, uri)) {
                OsieTile osieTile = OsieTile.this;
                if (z2 != osieTile.mIsCheck) {
                    osieTile.mIsCheck = z2;
                    osieTile.refreshState(null);
                }
            }
        }

        public final void registerObserver() {
            if (this.isRegisterObserver) {
                return;
            }
            this.resolver.registerContentObserver(this.mUri, false, this, -1);
            this.isRegisterObserver = true;
        }

        public final void unRegisterObserver() {
            if (this.isRegisterObserver) {
                this.isRegisterObserver = false;
                this.resolver.unregisterContentObserver(this);
            }
        }
    }

    public OsieTile(QSHost qSHost, QsEventLogger qsEventLogger, Looper looper, Handler handler, FalsingManager falsingManager, MetricsLogger metricsLogger, StatusBarStateController statusBarStateController, ActivityStarter activityStarter, QSLogger qSLogger, Context context, InnerCustomTileConnection.Factory factory) {
        super(qSHost, qsEventLogger, looper, handler, falsingManager, metricsLogger, statusBarStateController, activityStarter, qSLogger);
        ComponentName componentFromSpec = CustomTile.getComponentFromSpec(OplusQsBackUpEx.OLD_OSIE_TILE);
        this.mComponentName = componentFromSpec;
        this.customTileConnection = factory.create("osie", componentFromSpec, context.getUser());
        this.mObserver = new SettingsObserver(new Handler(Looper.getMainLooper()), this.mContext);
    }

    @Override // com.android.systemui.plugins.qs.QSTile
    public QSTile.Icon getDefaultIcon() {
        return QSTileImpl.ResourceIcon.get(R.drawable.osie_notification);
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
        FlavorTwoFeatureOption.INSTANCE.getClass();
        boolean zIsFlavorTwoDevice = FlavorTwoFeatureOption.isFlavorTwoDevice();
        Context context = this.mContext;
        if (zIsFlavorTwoDevice) {
            String string = context.getString(R.string.oplus_osie_irirs5_super_quality_engine_new);
            string.getClass();
            return string;
        }
        String string2 = context.getString(R.string.oplus_osie_irirs5_super_quality_engine);
        string2.getClass();
        return string2;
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
        SettingsObserver settingsObserver = this.mObserver;
        if (z) {
            settingsObserver.registerObserver();
        } else {
            settingsObserver.unRegisterObserver();
        }
        this.customTileConnection.setListening(z);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public void handleUpdateState(QSTile.BooleanState booleanState, Object obj) {
        boolean zIsOsieSwitch = OsieUtil.isOsieSwitch(this.mContext.getApplicationContext());
        booleanState.value = zIsOsieSwitch;
        booleanState.icon = QSTileImpl.ResourceIcon.get(zIsOsieSwitch ? R.drawable.osie_notification_active : R.drawable.osie_notification);
        FlavorTwoFeatureOption.INSTANCE.getClass();
        boolean zIsFlavorTwoDevice = FlavorTwoFeatureOption.isFlavorTwoDevice();
        Context context = this.mContext;
        booleanState.label = zIsFlavorTwoDevice ? context.getString(R.string.oplus_osie_irirs5_super_quality_engine_new) : context.getString(R.string.oplus_osie_irirs5_super_quality_engine);
        booleanState.expandedAccessibilityClassName = Switch.class.getName();
        booleanState.contentDescription = booleanState.label;
        booleanState.state = booleanState.value ? 2 : 1;
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.plugins.qs.QSTile
    public final boolean isAvailable() {
        Iris5Util iris5Util = Iris5Util.INSTANCE;
        return OsBinderCacheUtils.getCurrentUserId() == 0 && this.customTileConnection.checkComponentState() && (!StringsKt__StringsKt.contains((CharSequence) QSFeatureOption.INSTANCE.getDisableQSTileList(), (CharSequence) "osie", false) || StringsKt__StringsKt.contains((CharSequence) TextUtils.emptyIfNull(Settings.Secure.getString(this.mContext.getContentResolver(), QsSettingsValueProxy.KEY_TILES_SETTING)), (CharSequence) "osie", false));
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public QSTile.BooleanState newTileState() {
        QSTile.BooleanState booleanState = new QSTile.BooleanState();
        booleanState.toggleable = true;
        return booleanState;
    }
}
