package com.android.systemui.statusbar.policy;

import android.hardware.SensorPrivacyManager;
import com.android.systemui.statusbar.phone.PhoneStatusBarPolicy;
import java.util.Iterator;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class SensorPrivacyControllerImpl implements SensorPrivacyController, SensorPrivacyManager.OnAllSensorPrivacyChangedListener {
    public List mListeners;
    public Object mLock;
    public boolean mSensorPrivacyEnabled;

    @Override // com.android.systemui.statusbar.policy.CallbackController
    public final void addCallback(Object obj) {
        PhoneStatusBarPolicy.AnonymousClass5 anonymousClass5 = (PhoneStatusBarPolicy.AnonymousClass5) obj;
        synchronized (this.mLock) {
            this.mListeners.add(anonymousClass5);
            anonymousClass5.getClass();
            throw null;
        }
    }

    public final void onAllSensorPrivacyChanged(boolean z) {
        synchronized (this.mLock) {
            try {
                this.mSensorPrivacyEnabled = z;
                Iterator it = this.mListeners.iterator();
                if (it.hasNext()) {
                    ((PhoneStatusBarPolicy.AnonymousClass5) it.next()).getClass();
                    throw null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.android.systemui.statusbar.policy.CallbackController
    public final void removeCallback(Object obj) {
        PhoneStatusBarPolicy.AnonymousClass5 anonymousClass5 = (PhoneStatusBarPolicy.AnonymousClass5) obj;
        synchronized (this.mLock) {
            this.mListeners.remove(anonymousClass5);
        }
    }
}
