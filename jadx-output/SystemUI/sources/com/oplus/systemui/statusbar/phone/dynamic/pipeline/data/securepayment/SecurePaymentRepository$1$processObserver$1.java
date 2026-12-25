package com.oplus.systemui.statusbar.phone.dynamic.pipeline.data.securepayment;

import androidx.compose.foundation.text.input.TextFieldBuffer$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.CommonProcessObserverEx;
import com.oplusos.systemui.common.util.LogUtil;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class SecurePaymentRepository$1$processObserver$1 implements CommonProcessObserverEx.ICommonProcessObserver {
    public /* synthetic */ SecurePaymentRepository this$0;

    @Override // com.android.systemui.statusbar.CommonProcessObserverEx.ICommonProcessObserver
    public final void onProcessDied(int i, int i2, String str) {
        if (str != null) {
            SecurePaymentRepository securePaymentRepository = this.this$0;
            if (str.length() <= 0 || !Intrinsics.areEqual(securePaymentRepository.getSecurePayPkg(), str)) {
                return;
            }
            LogUtil.w$default(LogUtil.TAG_STATUSBAR, "SecurePaymentRepository", TextFieldBuffer$$ExternalSyntheticOutline0.m(i2, i, "com.oplus.securepay died uid:", " pid:"), null, 8);
            securePaymentRepository.updateDetectionState(1005);
        }
    }
}
