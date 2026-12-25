package com.android.wm.shell.hierarchy.properties;

import android.graphics.Rect;
import android.graphics.RectF;
import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import android.view.InsetsSource;
import android.view.InsetsState;
import android.view.WindowInsets;
import com.android.wm.shell.hierarchy.updates.HierarchyChangeFlags;
import com.android.wm.shell.hierarchy.updates.HierarchySnapshot;
import java.util.ArrayList;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class DisplayInsetsState {
    public static final Companion Companion = new Companion(null);
    private static final Map<Integer, String> insetsTypeToStr = MapsKt__MapsKt.mapOf(TuplesKt.to(Integer.valueOf(WindowInsets.Type.displayCutout()), "cutout"), TuplesKt.to(Integer.valueOf(WindowInsets.Type.ime()), "ime"), TuplesKt.to(Integer.valueOf(WindowInsets.Type.statusBars()), "status"), TuplesKt.to(Integer.valueOf(WindowInsets.Type.navigationBars()), "nav"));
    private InsetsState insetsState = new InsetsState();
    private final DisplayContainerProperties props;

    public DisplayInsetsState(DisplayContainerProperties displayContainerProperties) {
        this.props = displayContainerProperties;
    }

    public final void copyFrom(DisplayInsetsState displayInsetsState) {
        this.insetsState = displayInsetsState.insetsState;
    }

    public final void diff(DisplayInsetsState displayInsetsState, HierarchyChangeFlags hierarchyChangeFlags) {
        hierarchyChangeFlags.compareAndSet(this.insetsState, displayInsetsState.insetsState, HierarchySnapshot.CHANGED_INSETS);
    }

    public final Rect getImeInsetBounds() {
        RectF bounds = this.props.getBounds();
        Rect rect = new Rect();
        bounds.roundOut(rect);
        rect.inset(this.insetsState.calculateInsets(rect, rect, WindowInsets.Type.ime(), false));
        return rect;
    }

    public final InsetsState getInsetsState() {
        return this.insetsState;
    }

    public final void setInsetsState(InsetsState insetsState) {
        this.insetsState = insetsState;
    }

    public String toString() {
        ArrayList arrayList = new ArrayList();
        int iSourceSize = this.insetsState.sourceSize();
        for (int i = 0; i < iSourceSize; i++) {
            InsetsSource insetsSourceSourceAt = this.insetsState.sourceAt(i);
            Map<Integer, String> map = insetsTypeToStr;
            if (map.containsKey(Integer.valueOf(insetsSourceSourceAt.getType()))) {
                String str = map.get(Integer.valueOf(insetsSourceSourceAt.getType()));
                arrayList.add(((Object) str) + "=" + insetsSourceSourceAt.getFrame().toShortString());
            }
        }
        return FileProvider$$ExternalSyntheticOutline0.m("INSETS ", CollectionsKt___CollectionsKt.joinToString$default(arrayList, ", ", "{", "}", null, 56));
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
