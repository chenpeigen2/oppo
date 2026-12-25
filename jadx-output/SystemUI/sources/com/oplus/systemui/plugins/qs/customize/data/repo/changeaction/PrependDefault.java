package com.oplus.systemui.plugins.qs.customize.data.repo.changeaction;

import com.oplus.systemui.plugins.qs.customize.data.model.TileStaticConfig;
import java.util.List;
import kotlin.Pair;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class PrependDefault extends BaseActionForAB {
    private final Pair<List<String>, List<String>> defaultTiles;
    private final List<TileStaticConfig> staticConfigs;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.plugins.qs.customize.data.repo.changeaction.PrependDefault$applyAB$1, reason: invalid class name */
    final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PrependDefault.this.applyAB(null, null, null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PrependDefault(Pair<? extends List<String>, ? extends List<String>> pair, List<TileStaticConfig> list) {
        super(true);
        this.defaultTiles = pair;
        this.staticConfigs = list;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    @Override // com.oplus.systemui.plugins.qs.customize.data.repo.changeaction.BaseActionForAB
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object applyAB(java.util.List<com.oplus.systemui.plugins.qs.customize.data.model.TileConfig> r15, com.oplus.systemui.plugins.qs.customize.data.model.GridInfoEntity r16, java.util.List<com.oplus.systemui.plugins.qs.customize.data.model.TileConfig> r17, kotlin.coroutines.Continuation r18) {
        /*
            Method dump skipped, instructions count: 283
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.plugins.qs.customize.data.repo.changeaction.PrependDefault.applyAB(java.util.List, com.oplus.systemui.plugins.qs.customize.data.model.GridInfoEntity, java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Pair<List<String>, List<String>> component1() {
        return this.defaultTiles;
    }

    public final List<TileStaticConfig> component2() {
        return this.staticConfigs;
    }

    public final PrependDefault copy(Pair<? extends List<String>, ? extends List<String>> pair, List<TileStaticConfig> list) {
        return new PrependDefault(pair, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PrependDefault)) {
            return false;
        }
        PrependDefault prependDefault = (PrependDefault) obj;
        return Intrinsics.areEqual(this.defaultTiles, prependDefault.defaultTiles) && Intrinsics.areEqual(this.staticConfigs, prependDefault.staticConfigs);
    }

    public final Pair<List<String>, List<String>> getDefaultTiles() {
        return this.defaultTiles;
    }

    public final List<TileStaticConfig> getStaticConfigs() {
        return this.staticConfigs;
    }

    public final int hashCode() {
        return this.staticConfigs.hashCode() + (this.defaultTiles.hashCode() * 31);
    }

    public String toString() {
        return "PrependDefault(defaultTiles=" + this.defaultTiles + ", staticConfigs=" + this.staticConfigs + ")";
    }
}
