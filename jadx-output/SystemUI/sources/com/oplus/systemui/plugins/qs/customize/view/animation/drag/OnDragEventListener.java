package com.oplus.systemui.plugins.qs.customize.view.animation.drag;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface OnDragEventListener {
    void onDragEnd(boolean z, float f, float f2, Object obj);

    void onDragLocation(float f, float f2, Object obj);

    void onDragStart(float f, float f2, Object obj);

    void onDrop(float f, float f2, Object obj);
}
