package com.oplus.systemui.shutdown;

import android.content.ContentResolver;
import android.content.Context;
import android.database.ContentObserver;
import android.os.Handler;
import android.provider.Settings;
import com.android.systemui.DependencyEx;
import com.android.systemui.shutdown.OplusManuallyLockEx;
import com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialMediator;
import com.oplusos.systemui.common.feature.FlavorOneFeatureOption;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusManuallyLockExImpl extends OplusManuallyLockEx {
    public static final Companion Companion = new Companion();
    private static final String TAG = "OplusManuallyLockExImpl";
    private Context mContext;
    private ContentObserver mManuallyLockToggleObserver;
    public boolean mNeedsVerifyPwdAfterManuallyLocked;
    private final String lockToggle = "manually_lock_toggle";
    public final int lockOn = 1;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    @Override // com.android.systemui.shutdown.OplusManuallyLockEx
    public final boolean isManuallyLockedOn() {
        return this.mNeedsVerifyPwdAfterManuallyLocked;
    }

    public final boolean isManuallyLockedOnInternal() {
        Context context = this.mContext;
        return Settings.Secure.getIntForUser(context != null ? context.getContentResolver() : null, this.lockToggle, 0, -2) == this.lockOn;
    }

    @Override // com.android.systemui.shutdown.OplusManuallyLockEx
    public final boolean isSupported() {
        FlavorOneFeatureOption.INSTANCE.getClass();
        return FlavorOneFeatureOption.isFlavorOneDevice();
    }

    @Override // com.android.systemui.shutdown.OplusManuallyLockEx
    public void onCreate(Context context, Handler handler) {
        ContentResolver contentResolver;
        this.mContext = context != null ? context.getApplicationContext() : null;
        this.mNeedsVerifyPwdAfterManuallyLocked = isManuallyLockedOnInternal();
        ContentObserver contentObserver = new ContentObserver(handler) { // from class: com.oplus.systemui.shutdown.OplusManuallyLockExImpl.onCreate.1
            @Override // android.database.ContentObserver
            public final void onChange(boolean z) {
                super.onChange(z);
                OplusManuallyLockExImpl oplusManuallyLockExImpl = this;
                oplusManuallyLockExImpl.mNeedsVerifyPwdAfterManuallyLocked = oplusManuallyLockExImpl.isManuallyLockedOnInternal();
                ((PictorialMediator) DependencyEx.sDependency.getDependency(PictorialMediator.class)).mHandler.sendEmptyMessage(5);
            }
        };
        this.mManuallyLockToggleObserver = contentObserver;
        Context context2 = this.mContext;
        if (context2 == null || (contentResolver = context2.getContentResolver()) == null) {
            return;
        }
        contentResolver.registerContentObserver(Settings.Secure.getUriFor(this.lockToggle), false, contentObserver);
    }

    @Override // com.android.systemui.shutdown.OplusManuallyLockEx
    public void setManuallyLockedOn(boolean z) {
        Context context = this.mContext;
        Settings.Secure.putIntForUser(context != null ? context.getContentResolver() : null, this.lockToggle, z ? this.lockOn : 0, -2);
    }
}
