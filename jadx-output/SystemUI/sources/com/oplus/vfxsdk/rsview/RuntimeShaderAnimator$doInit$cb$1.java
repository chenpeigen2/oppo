package com.oplus.vfxsdk.rsview;

import com.oplus.vfxsdk.common.parameter.ICallback;
import java.util.Arrays;
import kotlin.collections.ArraysKt___ArraysJvmKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class RuntimeShaderAnimator$doInit$cb$1 implements ICallback {
    public /* synthetic */ RuntimeShaderAnimator this$0;

    @Override // com.oplus.vfxsdk.common.parameter.ICallback
    public void callback(Object... objArr) {
        RuntimeShaderAnimator runtimeShaderAnimator = this.this$0;
        Object obj = objArr[2];
        if ((obj instanceof Float) || (obj instanceof Integer)) {
            runtimeShaderAnimator.setParameter((String) objArr[1], obj);
        } else if (obj instanceof float[]) {
            String str = (String) objArr[1];
            Float[] typedArray = ArraysKt___ArraysJvmKt.toTypedArray((float[]) obj);
            runtimeShaderAnimator.setParameter(str, Arrays.copyOf(typedArray, typedArray.length));
        }
    }
}
