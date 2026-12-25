package com.android.systemui.demomode;

import android.content.ContentResolver;
import android.content.Context;
import android.database.ContentObserver;
import android.os.Handler;
import android.os.Looper;
import com.android.systemui.util.settings.GlobalSettings;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class DemoModeAvailabilityTracker {
    private final DemoModeAvailabilityTracker$allowedObserver$1 allowedObserver;
    private final Context context;
    private final GlobalSettings globalSettings;
    private final DemoModeAvailabilityTracker$onObserver$1 onObserver;
    public boolean isInDemoMode = checkIsDemoModeOn();
    public boolean isDemoModeAvailable = checkIsDemoModeAllowed();

    /* JADX WARN: Type inference failed for: r2v2, types: [com.android.systemui.demomode.DemoModeAvailabilityTracker$allowedObserver$1] */
    /* JADX WARN: Type inference failed for: r2v4, types: [com.android.systemui.demomode.DemoModeAvailabilityTracker$onObserver$1] */
    public DemoModeAvailabilityTracker(Context context, GlobalSettings globalSettings) {
        this.context = context;
        this.globalSettings = globalSettings;
        final Handler handler = new Handler(Looper.getMainLooper());
        this.allowedObserver = new ContentObserver(handler) { // from class: com.android.systemui.demomode.DemoModeAvailabilityTracker$allowedObserver$1
            @Override // android.database.ContentObserver
            public final void onChange(boolean z) {
                boolean zCheckIsDemoModeAllowed = this.this$0.checkIsDemoModeAllowed();
                DemoModeAvailabilityTracker demoModeAvailabilityTracker = this.this$0;
                if (demoModeAvailabilityTracker.isDemoModeAvailable == zCheckIsDemoModeAllowed) {
                    return;
                }
                demoModeAvailabilityTracker.setDemoModeAvailable(zCheckIsDemoModeAllowed);
                this.this$0.onDemoModeAvailabilityChanged();
            }
        };
        final Handler handler2 = new Handler(Looper.getMainLooper());
        this.onObserver = new ContentObserver(handler2) { // from class: com.android.systemui.demomode.DemoModeAvailabilityTracker$onObserver$1
            @Override // android.database.ContentObserver
            public final void onChange(boolean z) {
                boolean zCheckIsDemoModeOn = this.this$0.checkIsDemoModeOn();
                DemoModeAvailabilityTracker demoModeAvailabilityTracker = this.this$0;
                if (demoModeAvailabilityTracker.isInDemoMode == zCheckIsDemoModeOn) {
                    return;
                }
                demoModeAvailabilityTracker.setInDemoMode(zCheckIsDemoModeOn);
                DemoModeAvailabilityTracker demoModeAvailabilityTracker2 = this.this$0;
                if (zCheckIsDemoModeOn) {
                    demoModeAvailabilityTracker2.onDemoModeStarted();
                } else {
                    demoModeAvailabilityTracker2.onDemoModeFinished();
                }
            }
        };
    }

    public final boolean checkIsDemoModeAllowed() {
        return this.globalSettings.getInt(DemoModeController.DEMO_MODE_ALLOWED, 0) != 0;
    }

    public final boolean checkIsDemoModeOn() {
        return this.globalSettings.getInt(DemoModeController.DEMO_MODE_ON, 0) != 0;
    }

    public final Context getContext() {
        return this.context;
    }

    public final GlobalSettings getGlobalSettings() {
        return this.globalSettings;
    }

    public abstract void onDemoModeAvailabilityChanged();

    public abstract void onDemoModeFinished();

    public abstract void onDemoModeStarted();

    public final void setDemoModeAvailable(boolean z) {
        this.isDemoModeAvailable = z;
    }

    public final void setInDemoMode(boolean z) {
        this.isInDemoMode = z;
    }

    public final void startTracking() {
        ContentResolver contentResolver = this.context.getContentResolver();
        contentResolver.registerContentObserver(this.globalSettings.getUriFor(DemoModeController.DEMO_MODE_ALLOWED), false, this.allowedObserver);
        contentResolver.registerContentObserver(this.globalSettings.getUriFor(DemoModeController.DEMO_MODE_ON), false, this.onObserver);
    }

    public final void stopTracking() {
        ContentResolver contentResolver = this.context.getContentResolver();
        contentResolver.unregisterContentObserver(this.allowedObserver);
        contentResolver.unregisterContentObserver(this.onObserver);
    }
}
