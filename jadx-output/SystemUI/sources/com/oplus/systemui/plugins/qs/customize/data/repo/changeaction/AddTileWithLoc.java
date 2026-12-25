package com.oplus.systemui.plugins.qs.customize.data.repo.changeaction;

import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.compose.ui.spatial.RectList$$ExternalSyntheticOutline0;
import com.oplus.systemui.plugins.qs.customize.data.model.TileStaticConfig;
import com.oplusos.systemui.common.model.Loc;
import com.oplusos.systemui.common.model.SpanSize;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class AddTileWithLoc extends BaseActionForA {
    private final Loc loc;
    public final boolean needPersist;
    public final int position;
    private final SpanSize specifySpanSize;
    private final TileStaticConfig staticConfigs;
    public final int targetPageIndex;
    private final String tileSpec;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.plugins.qs.customize.data.repo.changeaction.AddTileWithLoc$apply$1, reason: invalid class name */
    final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AddTileWithLoc.this.apply(null, null, this);
        }
    }

    public AddTileWithLoc(String str, TileStaticConfig tileStaticConfig, int i, int i2, Loc loc, SpanSize spanSize, boolean z) {
        super(z);
        this.tileSpec = str;
        this.staticConfigs = tileStaticConfig;
        this.position = i;
        this.targetPageIndex = i2;
        this.loc = loc;
        this.specifySpanSize = spanSize;
        this.needPersist = z;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    @Override // com.oplus.systemui.plugins.qs.customize.data.repo.changeaction.BaseActionForA
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object apply(java.util.List<com.oplus.systemui.plugins.qs.customize.data.model.TileConfig> r24, com.oplus.systemui.plugins.qs.customize.data.model.GridInfoEntity r25, kotlin.coroutines.Continuation r26) {
        /*
            Method dump skipped, instructions count: 464
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.plugins.qs.customize.data.repo.changeaction.AddTileWithLoc.apply(java.util.List, com.oplus.systemui.plugins.qs.customize.data.model.GridInfoEntity, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final String component1() {
        return this.tileSpec;
    }

    public final TileStaticConfig component2() {
        return this.staticConfigs;
    }

    public final Loc component5() {
        return this.loc;
    }

    public final SpanSize component6() {
        return this.specifySpanSize;
    }

    public final AddTileWithLoc copy(String str, TileStaticConfig tileStaticConfig, int i, int i2, Loc loc, SpanSize spanSize, boolean z) {
        return new AddTileWithLoc(str, tileStaticConfig, i, i2, loc, spanSize, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AddTileWithLoc)) {
            return false;
        }
        AddTileWithLoc addTileWithLoc = (AddTileWithLoc) obj;
        return Intrinsics.areEqual(this.tileSpec, addTileWithLoc.tileSpec) && Intrinsics.areEqual(this.staticConfigs, addTileWithLoc.staticConfigs) && this.position == addTileWithLoc.position && this.targetPageIndex == addTileWithLoc.targetPageIndex && Intrinsics.areEqual(this.loc, addTileWithLoc.loc) && Intrinsics.areEqual(this.specifySpanSize, addTileWithLoc.specifySpanSize) && this.needPersist == addTileWithLoc.needPersist;
    }

    public final Loc getLoc() {
        return this.loc;
    }

    @Override // com.oplus.systemui.plugins.qs.customize.data.repo.changeaction.BaseAction
    public boolean getNeedPersist() {
        return this.needPersist;
    }

    public final int getPosition() {
        return this.position;
    }

    public final SpanSize getSpecifySpanSize() {
        return this.specifySpanSize;
    }

    public final TileStaticConfig getStaticConfigs() {
        return this.staticConfigs;
    }

    public final int getTargetPageIndex() {
        return this.targetPageIndex;
    }

    public final String getTileSpec() {
        return this.tileSpec;
    }

    public final int hashCode() {
        int iM = MonoSpline$$ExternalSyntheticOutline0.m(this.targetPageIndex, MonoSpline$$ExternalSyntheticOutline0.m(this.position, (this.staticConfigs.hashCode() + (this.tileSpec.hashCode() * 31)) * 31, 31), 31);
        Loc loc = this.loc;
        int iHashCode = (iM + (loc == null ? 0 : loc.hashCode())) * 31;
        SpanSize spanSize = this.specifySpanSize;
        return Boolean.hashCode(this.needPersist) + ((iHashCode + (spanSize != null ? spanSize.hashCode() : 0)) * 31);
    }

    public String toString() {
        String str = this.tileSpec;
        TileStaticConfig tileStaticConfig = this.staticConfigs;
        Loc loc = this.loc;
        SpanSize spanSize = this.specifySpanSize;
        StringBuilder sb = new StringBuilder("AddTileWithLoc(tileSpec=");
        sb.append(str);
        sb.append(", staticConfigs=");
        sb.append(tileStaticConfig);
        sb.append(", position=");
        RectList$$ExternalSyntheticOutline0.m(this.position, this.targetPageIndex, ", targetPageIndex=", ", loc=", sb);
        sb.append(loc);
        sb.append(", specifySpanSize=");
        sb.append(spanSize);
        sb.append(", needPersist=");
        return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(")", sb, this.needPersist);
    }
}
