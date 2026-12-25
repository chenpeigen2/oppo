package com.oplus.vfxsdk.rsview;

import com.oplus.vfxsdk.common.ChannelData;
import com.oplus.vfxsdk.common.parameter.IParameter;
import com.oplus.vfxsdk.common.parameter.IUpdate;
import com.oplus.vfxsdk.common.parameter.ParameterFloat;
import com.oplus.vfxsdk.common.parameter.ParameterInt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class AnimatorEffectShader$onTrigerAnimNow$paramter$1 implements IUpdate {
    public /* synthetic */ Map.Entry $uniform;
    public /* synthetic */ AnimatorEffectShader this$0;

    @Override // com.oplus.vfxsdk.common.parameter.IUpdate
    public void updateValue(String str, Object obj) {
        ArrayList<Map<String, IParameter>> defaultPassParam = this.this$0.getDefaultPassParam();
        Iterable<IndexedValue> iterableWithIndex = defaultPassParam != null ? CollectionsKt___CollectionsKt.withIndex(defaultPassParam) : null;
        iterableWithIndex.getClass();
        boolean z = false;
        for (IndexedValue indexedValue : iterableWithIndex) {
            indexedValue.getClass();
            Iterator it = ((Map) indexedValue.value).entrySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Map.Entry entry = (Map.Entry) it.next();
                String str2 = (String) entry.getKey();
                IParameter iParameter = (IParameter) entry.getValue();
                if (Intrinsics.areEqual(str, str2)) {
                    if (iParameter instanceof ParameterFloat) {
                        ((ParameterFloat) iParameter).updateValue((Float) obj);
                    } else if (iParameter instanceof ParameterInt) {
                        ((ParameterInt) iParameter).updateValue((Integer) obj);
                    }
                    z = true;
                }
            }
            if (z) {
                break;
            }
        }
        if (z) {
            return;
        }
        ((ChannelData) this.$uniform.getValue()).setV((Float) obj);
        ((ChannelData) this.$uniform.getValue()).setUpdateDirty(true);
    }

    @Override // com.oplus.vfxsdk.common.parameter.IUpdate
    public void updateValueIndex(ChannelData channelData, String str, Object obj, int i) {
        IUpdate.DefaultImpls.updateValueIndex(this, channelData, str, obj, i);
    }
}
