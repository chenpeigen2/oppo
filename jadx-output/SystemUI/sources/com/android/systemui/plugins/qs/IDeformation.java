package com.android.systemui.plugins.qs;

import android.util.Size;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public interface IDeformation {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class DefaultImpls {
        @Deprecated
        public static List<SpanSizeInPlugin> getAllValidSize(IDeformation iDeformation) {
            return IDeformation.super.getAllValidSize();
        }

        @Deprecated
        public static void onDeformStop(IDeformation iDeformation) {
            IDeformation.super.onDeformStop();
        }

        @Deprecated
        public static void onFlingStarted(IDeformation iDeformation, SpanSizeInPlugin spanSizeInPlugin) {
            IDeformation.super.onFlingStarted(spanSizeInPlugin);
        }

        @Deprecated
        public static void onSizeChange(IDeformation iDeformation, int i, int i2, int i3, int i4) {
            IDeformation.super.onSizeChange(i, i2, i3, i4);
        }

        @Deprecated
        public static void prepareDeform(IDeformation iDeformation, Map<SpanSizeInPlugin, Size> map) {
            IDeformation.super.prepareDeform(map);
        }

        @Deprecated
        public static void setNewSize(IDeformation iDeformation, SpanSizeInPlugin spanSizeInPlugin) {
            IDeformation.super.setNewSize(spanSizeInPlugin);
        }
    }

    default List<SpanSizeInPlugin> getAllValidSize() {
        return CollectionsKt__CollectionsKt.emptyList();
    }

    default void onDeformStop() {
    }

    default void onFlingStarted(SpanSizeInPlugin spanSizeInPlugin) {
    }

    default void onSizeChange(int i, int i2, int i3, int i4) {
    }

    default void prepareDeform(Map<SpanSizeInPlugin, Size> map) {
    }

    default void setNewSize(SpanSizeInPlugin spanSizeInPlugin) {
    }
}
