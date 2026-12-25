package com.android.keyguard;

import android.view.MotionEvent;
import com.android.systemui.Gefingerpoken;
import java.util.function.Predicate;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class KeyguardSecurityContainer$$ExternalSyntheticLambda0 implements Predicate {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ MotionEvent f$0;

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        int i = this.$r8$classId;
        MotionEvent motionEvent = this.f$0;
        Gefingerpoken gefingerpoken = (Gefingerpoken) obj;
        switch (i) {
            case 0:
                float f = KeyguardSecurityContainer.MIN_BACK_SCALE;
                return gefingerpoken.onTouchEvent(motionEvent);
            case 1:
                float f2 = KeyguardSecurityContainer.MIN_BACK_SCALE;
                return gefingerpoken.onInterceptTouchEvent(motionEvent);
            default:
                float f3 = KeyguardSecurityContainer.MIN_BACK_SCALE;
                return gefingerpoken.dispatchTouchEvent(motionEvent);
        }
    }
}
