package com.android.systemui.keyguard;

import android.util.Log;
import com.android.systemui.keyguard.KeyguardSliceProvider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class KeyguardSliceProvider$$ExternalSyntheticLambda2 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ KeyguardSliceProvider$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                ((KeyguardSliceProvider) obj).lambda$notifyChange$2();
                return;
            default:
                KeyguardSliceProvider.AnonymousClass1 anonymousClass1 = (KeyguardSliceProvider.AnonymousClass1) obj;
                synchronized (anonymousClass1) {
                    try {
                        String formattedDateLocked = KeyguardSliceProvider.this.getFormattedDateLocked();
                        if (!formattedDateLocked.equals(KeyguardSliceProvider.this.mLastText)) {
                            KeyguardSliceProvider.this.mLastText = formattedDateLocked;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                try {
                    KeyguardSliceProvider keyguardSliceProvider = KeyguardSliceProvider.this;
                    keyguardSliceProvider.mContentResolver.notifyChange(keyguardSliceProvider.mSliceUri, null);
                    return;
                } catch (Exception e) {
                    Log.e("KgdSliceProvider", "Error on mIntentReceiver, mContentResolver.notifyChange()", e);
                    return;
                }
        }
    }
}
