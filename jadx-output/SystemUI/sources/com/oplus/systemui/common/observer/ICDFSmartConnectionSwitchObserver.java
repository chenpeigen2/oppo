package com.oplus.systemui.common.observer;

import android.content.ContentResolver;
import android.content.Context;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import com.oplus.providers.AppSettings;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class ICDFSmartConnectionSwitchObserver {
    public static final Companion Companion = new Companion();
    private static final String TAG = "icdfSmartConnection";
    private static volatile ICDFSmartConnectionSwitchObserver sInstance;
    public boolean connectionPCSwitchOn;
    public boolean connectionPadSwitchOn;
    private Context context;
    private final ICDFSmartConnectionSwitchObserver$observer$1 observer;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static /* synthetic */ void getInstance$annotations() {
        }

        public final ICDFSmartConnectionSwitchObserver getInstance() {
            if (ICDFSmartConnectionSwitchObserver.sInstance == null) {
                synchronized (ICDFSmartConnectionSwitchObserver.class) {
                    if (ICDFSmartConnectionSwitchObserver.sInstance == null) {
                        ICDFSmartConnectionSwitchObserver.sInstance = new ICDFSmartConnectionSwitchObserver();
                    }
                }
            }
            return ICDFSmartConnectionSwitchObserver.sInstance;
        }
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [com.oplus.systemui.common.observer.ICDFSmartConnectionSwitchObserver$observer$1] */
    public ICDFSmartConnectionSwitchObserver() {
        final Handler handler = new Handler(Looper.getMainLooper());
        this.observer = new ContentObserver(handler) { // from class: com.oplus.systemui.common.observer.ICDFSmartConnectionSwitchObserver$observer$1
            @Override // android.database.ContentObserver
            public final void onChange(boolean z) {
                this.this$0.onChange();
            }

            @Override // android.database.ContentObserver
            public final void onChange(boolean z, Uri uri) {
                this.this$0.onChange();
            }
        };
    }

    public static final ICDFSmartConnectionSwitchObserver getInstance() {
        return Companion.getInstance();
    }

    public final boolean getConnectionPCSwitchOn() {
        return this.connectionPCSwitchOn;
    }

    public final boolean getConnectionPadSwitchOn() {
        return this.connectionPadSwitchOn;
    }

    public final void onChange() {
        Context context = this.context;
        if (context != null) {
            boolean z = true;
            int i = AppSettings.Secure.getInt(context.getContentResolver(), "smart_connection_notification_sync", 1);
            this.connectionPCSwitchOn = i == 1 || i == -1;
            int i2 = AppSettings.Secure.getInt(context.getContentResolver(), "smart_connection_notification_sync_pad", 1);
            if (i2 != 1 && i2 != -1) {
                z = false;
            }
            this.connectionPadSwitchOn = z;
            Log.d("icdfSmartConnection", "setting changed, pc switch state: " + this.connectionPCSwitchOn + " pad switch state: " + z);
        }
    }

    public final void registerObserver(Context context) {
        Log.d("icdfSmartConnection", "Register ICDFSmartConnectionSwitchObserver.");
        this.context = context;
        ContentResolver contentResolver = context.getContentResolver();
        Uri uri = AppSettings.Secure.CONTENT_URI;
        contentResolver.registerContentObserver(Uri.withAppendedPath(uri, "smart_connection_notification_sync"), false, this.observer);
        context.getContentResolver().registerContentObserver(Uri.withAppendedPath(uri, "smart_connection_notification_sync_pad"), false, this.observer);
        onChange();
    }

    public final void setConnectionPCSwitchOn(boolean z) {
        this.connectionPCSwitchOn = z;
    }

    public final void setConnectionPadSwitchOn(boolean z) {
        this.connectionPadSwitchOn = z;
    }
}
