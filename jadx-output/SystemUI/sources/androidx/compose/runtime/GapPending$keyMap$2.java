package androidx.compose.runtime;

import androidx.collection.MutableScatterMap;
import androidx.compose.runtime.collection.MultiValueMap;
import androidx.compose.runtime.composer.gapbuffer.KeyInfo;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class GapPending$keyMap$2 implements Function0 {
    public /* synthetic */ GapPending this$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        GapPending gapPending = this.this$0;
        int size = gapPending.getKeyInfos().size();
        int i = GapComposerKt.$r8$clinit;
        MutableScatterMap mutableScatterMapM2605constructorimpl = MultiValueMap.m2605constructorimpl(new MutableScatterMap(size));
        int size2 = gapPending.getKeyInfos().size();
        for (int i2 = 0; i2 < size2; i2++) {
            KeyInfo keyInfo = gapPending.getKeyInfos().get(i2);
            MultiValueMap.m2604addimpl(mutableScatterMapM2605constructorimpl, keyInfo.getObjectKey() != null ? new JoinedKey(Integer.valueOf(keyInfo.getKey()), keyInfo.getObjectKey()) : Integer.valueOf(keyInfo.getKey()), keyInfo);
        }
        return new MultiValueMap(mutableScatterMapM2605constructorimpl);
    }
}
