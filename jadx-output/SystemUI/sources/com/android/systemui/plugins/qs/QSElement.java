package com.android.systemui.plugins.qs;

import android.view.View;
import android.view.ViewGroup;
import com.android.systemui.plugins.annotations.ProvidesInterface;
import com.android.systemui.plugins.qs.QSSpecialModeUpdateMonitor;
import com.coe.expr.Expressions$28$$ExternalSyntheticBUOutline0;
import com.oplusos.systemui.common.model.MediaPanelData;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
@ProvidesInterface(version = 1)
/* loaded from: classes.dex */
public interface QSElement {
    public static final Companion Companion = Companion.$$INSTANCE;
    public static final int VERSION = 1;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final int VERSION = 1;

        private Companion() {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes6.dex */
    public @interface Type {
        public static final Companion Companion = Companion.$$INSTANCE;
        public static final String HEADER = "header";
        public static final String MEDIA = "media";

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Companion {
            static final /* synthetic */ Companion $$INSTANCE = new Companion();
            public static final String HEADER = "header";
            public static final String MEDIA = "media";

            private Companion() {
            }
        }
    }

    static /* synthetic */ View createView$default(QSElement qSElement, SpanSizeInPlugin spanSizeInPlugin, boolean z, boolean z2, int i, Object obj) {
        if (obj != null) {
            Expressions$28$$ExternalSyntheticBUOutline0.m("Super calls with default arguments not supported in this target, function: createView");
            return null;
        }
        if ((i & 1) != 0) {
            spanSizeInPlugin = new SpanSizeInPlugin(0, 0, 3, null);
        }
        if ((i & 2) != 0) {
            z = false;
        }
        if ((i & 4) != 0) {
            z2 = true;
        }
        return qSElement.createView(spanSizeInPlugin, z, z2);
    }

    default void addIgnoredSlot(String str) {
    }

    View createView(SpanSizeInPlugin spanSizeInPlugin, boolean z, boolean z2);

    default ViewGroup getClockContainer() {
        return null;
    }

    default MediaPanelData getMediaData() {
        return null;
    }

    default ViewGroup getQsStatusIconsView() {
        return null;
    }

    default void onThemeApplied(boolean z, SpanSizeInPlugin spanSizeInPlugin) {
    }

    default void recycle(SpanSizeInPlugin spanSizeInPlugin, View view) {
    }

    default void setIsBeingDragged(boolean z) {
    }

    default void setListening(boolean z) {
    }

    default void setMediaPanelData(MediaPanelData mediaPanelData) {
    }

    default void updateColor(QSSpecialModeUpdateMonitor.ColorType colorType) {
    }

    default void updateColor(QSSpecialModeUpdateMonitor.ColorType colorType, SpanSizeInPlugin spanSizeInPlugin) {
    }

    default void updateDrawable(boolean z, SpanSizeInPlugin spanSizeInPlugin) {
    }

    default void updateOutline(SpanSizeInPlugin spanSizeInPlugin) {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class DefaultImpls {
        @Deprecated
        public static void addIgnoredSlot(QSElement qSElement, String str) {
            QSElement.super.addIgnoredSlot(str);
        }

        @Deprecated
        public static ViewGroup getClockContainer(QSElement qSElement) {
            return QSElement.super.getClockContainer();
        }

        @Deprecated
        public static MediaPanelData getMediaData(QSElement qSElement) {
            return QSElement.super.getMediaData();
        }

        @Deprecated
        public static ViewGroup getQsStatusIconsView(QSElement qSElement) {
            return QSElement.super.getQsStatusIconsView();
        }

        @Deprecated
        public static void onThemeApplied(QSElement qSElement, boolean z, SpanSizeInPlugin spanSizeInPlugin) {
            QSElement.super.onThemeApplied(z, spanSizeInPlugin);
        }

        @Deprecated
        public static void recycle(QSElement qSElement, SpanSizeInPlugin spanSizeInPlugin, View view) {
            QSElement.super.recycle(spanSizeInPlugin, view);
        }

        @Deprecated
        public static void setIsBeingDragged(QSElement qSElement, boolean z) {
            QSElement.super.setIsBeingDragged(z);
        }

        @Deprecated
        public static void setListening(QSElement qSElement, boolean z) {
            QSElement.super.setListening(z);
        }

        @Deprecated
        public static void setMediaPanelData(QSElement qSElement, MediaPanelData mediaPanelData) {
            QSElement.super.setMediaPanelData(mediaPanelData);
        }

        @Deprecated
        public static void updateColor(QSElement qSElement, QSSpecialModeUpdateMonitor.ColorType colorType) {
            QSElement.super.updateColor(colorType);
        }

        @Deprecated
        public static void updateDrawable(QSElement qSElement, boolean z, SpanSizeInPlugin spanSizeInPlugin) {
            QSElement.super.updateDrawable(z, spanSizeInPlugin);
        }

        @Deprecated
        public static void updateOutline(QSElement qSElement, SpanSizeInPlugin spanSizeInPlugin) {
            QSElement.super.updateOutline(spanSizeInPlugin);
        }

        @Deprecated
        public static void updateColor(QSElement qSElement, QSSpecialModeUpdateMonitor.ColorType colorType, SpanSizeInPlugin spanSizeInPlugin) {
            QSElement.super.updateColor(colorType, spanSizeInPlugin);
        }
    }
}
