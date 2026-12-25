package com.android.compose.ui.graphics;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class ContainerState {
    private SnapshotStateList renderers = SnapshotStateKt.mutableStateListOf();
    private final MutableState lastOffsetInWindow$delegate = SnapshotStateKt.mutableStateOf(Offset.m2828boximpl(Offset.Companion.m2843getZeroF1C5BW0()), SnapshotStateKt.structuralEqualityPolicy());

    public final void drawInOverlay$vendor__oplus__packages__apps__systemui__compose__core__android_common__PlatformComposeCore(DrawScope drawScope) {
        SnapshotStateList snapshotStateList = this.renderers;
        int size = snapshotStateList.size();
        for (int i = 0; i < size; i++) {
            ((LayerRenderer) snapshotStateList.get(i)).drawInOverlay(drawScope);
        }
    }

    /* renamed from: getLastOffsetInWindow-F1C5BW0$vendor__oplus__packages__apps__systemui__compose__core__android_common__PlatformComposeCore, reason: not valid java name */
    public final long m5108x78f29eb6() {
        return ((Offset) this.lastOffsetInWindow$delegate.getValue()).packedValue;
    }

    public final void onLayerRendererAttached$vendor__oplus__packages__apps__systemui__compose__core__android_common__PlatformComposeCore(LayerRenderer layerRenderer) {
        this.renderers.add(layerRenderer);
        SnapshotStateList snapshotStateList = this.renderers;
        if (snapshotStateList.size() > 1) {
            CollectionsKt__MutableCollectionsJVMKt.sortWith(snapshotStateList, new ContainerState$onLayerRendererAttached$$inlined$sortBy$1());
        }
    }

    public final void onLayerRendererDetached$vendor__oplus__packages__apps__systemui__compose__core__android_common__PlatformComposeCore(LayerRenderer layerRenderer) {
        this.renderers.remove(layerRenderer);
    }

    /* renamed from: setLastOffsetInWindow-k-4lQ0M$vendor__oplus__packages__apps__systemui__compose__core__android_common__PlatformComposeCore, reason: not valid java name */
    public final void m5109xa60ecf38(long j) {
        this.lastOffsetInWindow$delegate.setValue(Offset.m2828boximpl(j));
    }
}
