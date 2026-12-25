package com.android.systemui.qs;

import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;
import com.android.systemui.statusbar.policy.Listenable;
import com.android.systemui.util.settings.UserSettingsProxy;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class UserSettingObserver extends ContentObserver implements Listenable {
    public final int mDefaultValue;
    public boolean mListening;
    public int mObservedValue;
    public final String mSettingName;
    public final UserSettingsProxy mSettingsProxy;
    public int mUserId;

    public UserSettingObserver(UserSettingsProxy userSettingsProxy, Handler handler, String str, int i, int i2) {
        super(handler);
        this.mSettingsProxy = userSettingsProxy;
        this.mSettingName = str;
        this.mDefaultValue = i2;
        this.mObservedValue = i2;
        this.mUserId = i;
    }

    private int getValueFromProvider() {
        return this.mSettingsProxy.getIntForUser(this.mSettingName, this.mDefaultValue, this.mUserId);
    }

    public int getCurrentUser() {
        return this.mUserId;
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

    @Override // com.android.systemui.statusbar.policy.Listenable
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
        UserSettingsProxy userSettingsProxy = this.mSettingsProxy;
        Uri uriFor = userSettingsProxy.getUriFor(this.mSettingName);
        int i = this.mUserId;
        UserSettingObserver$$ExternalSyntheticLambda0 userSettingObserver$$ExternalSyntheticLambda0 = new UserSettingObserver$$ExternalSyntheticLambda0();
        userSettingObserver$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        userSettingsProxy.registerContentObserverForUserAsync(uriFor, this, i, userSettingObserver$$ExternalSyntheticLambda0);
    }

    public void setUserId(int i) {
        if (this.mUserId == i) {
            return;
        }
        this.mUserId = i;
        if (this.mListening) {
            setListening(false);
            setListening(true);
        }
    }

    public void setValue(int i) {
        this.mSettingsProxy.putIntForUser(this.mSettingName, i, this.mUserId);
    }
}
