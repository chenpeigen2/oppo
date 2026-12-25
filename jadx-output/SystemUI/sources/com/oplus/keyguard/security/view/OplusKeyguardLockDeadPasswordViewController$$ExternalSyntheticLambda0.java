package com.oplus.keyguard.security.view;

import android.util.Log;
import com.android.internal.widget.LockPatternUtils;
import com.android.keyguard.KeyguardSecurityModel;
import com.oplus.keyguard.security.OplusKeyguardSecurityModel;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.reflect.InvocationTargetException;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class OplusKeyguardLockDeadPasswordViewController$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ OplusKeyguardLockDeadPasswordViewController f$0;
    public /* synthetic */ LockPatternUtils f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() throws IllegalAccessException, ClassNotFoundException, IllegalArgumentException, InvocationTargetException {
        KeyguardSecurityModel.SecurityMode deviceSecurityMode = OplusKeyguardSecurityModel.INSTANCE.getDeviceSecurityMode(this.f$0.getContext(), this.f$1);
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", "OplusKeyguardAbsKeyInputViewController-->".concat("security mode is " + deviceSecurityMode));
        }
        return deviceSecurityMode;
    }
}
