package com.oplus.systemui.qs.tileex;

import com.android.systemui.qs.tile.QSTileEx;
import java.lang.invoke.VarHandle;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;
import javax.inject.Provider;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class QSTileExProvider implements QSTileEx.Provider {
    private final CustomTileEx customTileEx;

    /* renamed from: default, reason: not valid java name */
    private final QSTileExImpl f117default;
    private final ConcurrentHashMap<String, QSTileEx> instances = new ConcurrentHashMap<>();
    private final Map<String, Provider> tileExProvider;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.qs.tileex.QSTileExProvider$get$1, reason: invalid class name */
    public final class AnonymousClass1 implements Function {
        public /* synthetic */ QSTileExProvider this$0;

        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return QSTileExProvider.access$create(this.this$0, (String) obj);
        }
    }

    public QSTileExProvider(Map<String, Provider> map, QSTileExImpl qSTileExImpl, CustomTileEx customTileEx) {
        this.tileExProvider = map;
        this.f117default = qSTileExImpl;
        this.customTileEx = customTileEx;
    }

    public static final QSTileEx access$create(QSTileExProvider qSTileExProvider, String str) {
        Provider provider = qSTileExProvider.tileExProvider.get(str);
        return provider != null ? (QSTileEx) provider.get() : StringsKt__StringsJVMKt.startsWith(str, "custom(", false) ? qSTileExProvider.customTileEx : qSTileExProvider.f117default;
    }

    @Override // com.android.systemui.qs.tile.QSTileEx.Provider
    public QSTileEx get(String str) {
        if (str == null || StringsKt__StringsKt.isBlank(str)) {
            return this.f117default;
        }
        ConcurrentHashMap<String, QSTileEx> concurrentHashMap = this.instances;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        return concurrentHashMap.computeIfAbsent(str, anonymousClass1);
    }
}
