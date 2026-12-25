package com.oplus.common.observer;

import android.content.ContentResolver;
import android.content.Context;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;
import android.provider.Settings;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class AggregationSettingsObserver {
    private static final String CHILDREN_MODE = "children_mode_on";
    private static final String SUPER_POWERSAVE_MODE = "super_powersave_mode_state";
    private static final String ZEN_MODE = "op_breath_mode_status";
    private Context mContext;
    private boolean mKidsMode;
    private boolean mSuperPowerSaveMode;
    private boolean mZenMode;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    class LazyHolder {
        private static final AggregationSettingsObserver INSTANCE = new AggregationSettingsObserver(0);

        private LazyHolder() {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    final class SettingsObserver extends ContentObserver {
        public SettingsObserver(Handler handler) {
            super(handler);
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z, Uri uri, int i) {
            super.onChange(z, uri, i);
            AggregationSettingsObserver aggregationSettingsObserver = AggregationSettingsObserver.this;
            aggregationSettingsObserver.updateState(aggregationSettingsObserver.mContext);
        }
    }

    private AggregationSettingsObserver() {
        this.mSuperPowerSaveMode = false;
        this.mKidsMode = false;
        this.mZenMode = false;
    }

    public static AggregationSettingsObserver getInstance() {
        return LazyHolder.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateState(Context context) {
        if (context == null) {
            return;
        }
        this.mSuperPowerSaveMode = Settings.System.getIntForUser(context.getContentResolver(), "super_powersave_mode_state", 0, 0) == 1;
        this.mKidsMode = Settings.Global.getInt(context.getContentResolver(), "children_mode_on", 0) == 1;
        this.mZenMode = Settings.Secure.getInt(context.getContentResolver(), "op_breath_mode_status", 0) == 1;
    }

    public boolean inKidsMode() {
        return this.mKidsMode;
    }

    public boolean inSuperPowerSaveMode() {
        return this.mSuperPowerSaveMode;
    }

    public boolean inZenMode() {
        return this.mZenMode;
    }

    public void observe(Context context) {
        this.mContext = context;
        SettingsObserver settingsObserver = new SettingsObserver(null);
        updateState(this.mContext);
        ContentResolver contentResolver = this.mContext.getContentResolver();
        contentResolver.registerContentObserver(Settings.System.getUriFor("super_powersave_mode_state"), false, settingsObserver, 0);
        contentResolver.registerContentObserver(Settings.Global.getUriFor("children_mode_on"), false, settingsObserver);
        contentResolver.registerContentObserver(Settings.Secure.getUriFor("op_breath_mode_status"), false, settingsObserver);
    }

    public /* synthetic */ AggregationSettingsObserver(int i) {
        this();
    }
}
