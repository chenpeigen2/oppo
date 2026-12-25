package com.android.systemui.accessibility;

import android.content.ContentResolver;
import android.content.Context;
import android.database.ContentObserver;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import com.android.internal.annotations.VisibleForTesting;
import com.android.systemui.navigationbar.NavBarHelper;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.util.settings.SecureSettings;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public abstract class SecureSettingsContentObserver {
    public final ContentResolver mContentResolver;
    public final String mKey;
    public final SecureSettings mSecureSettings;
    public final UserTracker mUserTracker;

    @VisibleForTesting
    final List<Object> mListeners = new ArrayList();

    @VisibleForTesting
    final ContentObserver mContentObserver = new ContentObserver(new Handler(Looper.getMainLooper())) { // from class: com.android.systemui.accessibility.SecureSettingsContentObserver.1
        @Override // android.database.ContentObserver
        public final void onChange(boolean z) {
            SecureSettingsContentObserver secureSettingsContentObserver = SecureSettingsContentObserver.this;
            String settingsValue = secureSettingsContentObserver.getSettingsValue();
            int size = secureSettingsContentObserver.mListeners.size();
            for (int i = 0; i < size; i++) {
                secureSettingsContentObserver.onValueChanged(secureSettingsContentObserver.mListeners.get(i), settingsValue);
            }
        }
    };

    public SecureSettingsContentObserver(Context context, UserTracker userTracker, SecureSettings secureSettings, String str) {
        this.mKey = str;
        this.mContentResolver = context.getContentResolver();
        this.mUserTracker = userTracker;
        this.mSecureSettings = secureSettings;
    }

    public final void addListener(Object obj) {
        if (!this.mListeners.contains(obj)) {
            this.mListeners.add(obj);
        }
        if (this.mListeners.size() == 1) {
            this.mSecureSettings.registerContentObserverForUserAsync(Settings.Secure.getUriFor(this.mKey), false, this.mContentObserver, -1);
        }
    }

    public final String getSettingsValue() {
        return Settings.Secure.getStringForUser(this.mContentResolver, this.mKey, this.mUserTracker.getUserId());
    }

    public abstract void onValueChanged(Object obj, String str);

    public final void removeListener(NavBarHelper navBarHelper) {
        Objects.requireNonNull(navBarHelper, "listener must be non-null");
        this.mListeners.remove(navBarHelper);
        if (this.mListeners.isEmpty()) {
            this.mSecureSettings.unregisterContentObserverAsync(this.mContentObserver);
        }
    }
}
