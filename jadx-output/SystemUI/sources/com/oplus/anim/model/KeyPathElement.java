package com.oplus.anim.model;

import com.oplus.anim.value.EffectiveValueCallback;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface KeyPathElement {
    void addValueCallback(EffectiveValueCallback effectiveValueCallback, Object obj);

    void resolveKeyPath(KeyPath keyPath, int i, List list, KeyPath keyPath2);
}
