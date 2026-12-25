package com.oplus.systemui.qs.pipeline.domain.operate;

import java.util.List;
import javax.inject.Provider;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class QSTileMapperProvider$getTileStaticMappers$1$1 implements Provider {
    public /* synthetic */ List $elements;

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public final List<String> get() {
        return StringsKt__StringsKt.split$default((CharSequence) this.$elements.get(1), new String[]{","}, 0, 6);
    }
}
