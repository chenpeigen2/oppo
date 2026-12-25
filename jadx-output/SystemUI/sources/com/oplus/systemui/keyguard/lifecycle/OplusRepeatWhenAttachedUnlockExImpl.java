package com.oplus.systemui.keyguard.lifecycle;

import android.content.Context;
import android.view.View;
import com.android.systemui.keyguard.OplusRepeatWhenAttachedUnlockEx;
import com.android.systemui.lifecycle.OplusRepeatWhenAttachedUnlockKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.DisposableHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusRepeatWhenAttachedUnlockExImpl implements OplusRepeatWhenAttachedUnlockEx {
    public OplusRepeatWhenAttachedUnlockExImpl(Context context) {
    }

    @Override // com.android.systemui.keyguard.OplusRepeatWhenAttachedUnlockEx
    public DisposableHandle repeatWhenAttachedUnlock(View view, boolean z, CoroutineContext coroutineContext, Function3 function3) {
        return OplusRepeatWhenAttachedUnlockKt.repeatWhenAttachedUnlock(view, z, coroutineContext, function3);
    }
}
