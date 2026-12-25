package com.android.systemui.util.settings;

import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class SettingObserver extends ContentObserver {
    public final int mDefaultValue;
    public boolean mListening;
    public int mObservedValue;
    public final String mSettingName;
    public final SettingsProxy mSettingsProxy;

    public SettingObserver(SettingsProxy settingsProxy, Handler handler, String str, int i) {
        super(handler);
        this.mSettingsProxy = settingsProxy;
        this.mSettingName = str;
        this.mDefaultValue = i;
        this.mObservedValue = i;
    }

    private int getValueFromProvider() {
        return this.mSettingsProxy.getInt(this.mSettingName, this.mDefaultValue);
    }

    public String getKey() {
        return this.mSettingName;
    }

    public int getValue() {
        return this.mListening ? this.mObservedValue : getValueFromProvider();
    }

    public abstract void handleValueChanged(int i, boolean z);

    @Override // android.database.ContentObserver
    public final void onChange(boolean z) {
        int valueFromProvider = getValueFromProvider();
        boolean z2 = valueFromProvider != this.mObservedValue;
        this.mObservedValue = valueFromProvider;
        handleValueChanged(valueFromProvider, z2);
    }

    public void setListening(boolean z) {
        if (z == this.mListening) {
            return;
        }
        this.mListening = z;
        if (!z) {
            this.mSettingsProxy.unregisterContentObserverAsync(this);
            this.mObservedValue = this.mDefaultValue;
            return;
        }
        this.mObservedValue = getValueFromProvider();
        SettingsProxy settingsProxy = this.mSettingsProxy;
        Uri uriFor = settingsProxy.getUriFor(this.mSettingName);
        SettingObserver$$ExternalSyntheticLambda0 settingObserver$$ExternalSyntheticLambda0 = new SettingObserver$$ExternalSyntheticLambda0();
        settingObserver$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        settingsProxy.registerContentObserverAsync(uriFor, false, (ContentObserver) this, (Runnable) settingObserver$$ExternalSyntheticLambda0);
    }

    public void setValue(int i) {
        this.mSettingsProxy.putInt(this.mSettingName, i);
    }
}
