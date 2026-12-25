package com.android.systemui.plugins.qs;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.Size;
import android.view.View;
import android.view.ViewGroup;
import com.android.systemui.plugins.Plugin;
import com.android.systemui.plugins.annotations.ProtectedReturn;
import com.android.systemui.plugins.annotations.ProvidesInterface;
import com.coe.expr.Expressions$28$$ExternalSyntheticBUOutline0;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
@ProvidesInterface(action = "com.android.systemui.action.PLUGIN_QS_PANEL", version = 1)
/* loaded from: classes3.dex */
public interface QsPanelPlugin extends Plugin, IExpandable, IDeformation {
    public static final String ACTION = "com.android.systemui.action.PLUGIN_QS_PANEL";
    public static final Companion Companion = Companion.$$INSTANCE;
    public static final String DEVICE_MODE_KEY = "device_mode_key";
    public static final int DEVICE_MODE_OLD = 0;
    public static final int DEVICE_MODE_SEPARATE = 1;
    public static final String DEVICE_SPEC = "innerFake_device";
    public static final int TYPE_DEVICE = 1;
    public static final int VERSION = 1;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final String ACTION = "com.android.systemui.action.PLUGIN_QS_PANEL";
        public static final String DEVICE_MODE_KEY = "device_mode_key";
        public static final int DEVICE_MODE_OLD = 0;
        public static final int DEVICE_MODE_SEPARATE = 1;
        public static final String DEVICE_SPEC = "innerFake_device";
        public static final int TYPE_DEVICE = 1;
        public static final int VERSION = 1;

        private Companion() {
        }

        @Deprecated
        public static /* synthetic */ void getTYPE_DEVICE$annotations() {
        }
    }

    static /* synthetic */ View onCreateView$default(QsPanelPlugin qsPanelPlugin, ViewGroup viewGroup, int i, int i2, int i3, Object obj) {
        if (obj != null) {
            Expressions$28$$ExternalSyntheticBUOutline0.m("Super calls with default arguments not supported in this target, function: onCreateView");
            return null;
        }
        if ((i3 & 4) != 0) {
            i2 = 0;
        }
        return qsPanelPlugin.onCreateView(viewGroup, i, i2);
    }

    default String getLabel() {
        return "";
    }

    default Drawable getPreviewDrawable(SpanSizeInPlugin spanSizeInPlugin) {
        return null;
    }

    default String getSpec() {
        return "innerFake_device";
    }

    default void injectHostAbility(IHostAbility iHostAbility) {
    }

    default void onCreateView(ViewGroup viewGroup, SpanSizeInPlugin spanSizeInPlugin, Bundle bundle) {
        onCreateView(viewGroup, 1, bundle.getInt("device_mode_key", 0));
    }

    default void onEnterEditMode(boolean z) {
    }

    default void onExitEditMode(boolean z) {
    }

    default void onLayoutChanged() {
    }

    default void setListening(boolean z) {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class DefaultImpls {
        @Deprecated
        public static List<SpanSizeInPlugin> getAllValidSize(QsPanelPlugin qsPanelPlugin) {
            return QsPanelPlugin.super.getAllValidSize();
        }

        @Deprecated
        public static View getAnimatorView(QsPanelPlugin qsPanelPlugin, int i) {
            return QsPanelPlugin.super.getAnimatorView(i);
        }

        @Deprecated
        public static String getLabel(QsPanelPlugin qsPanelPlugin) {
            return QsPanelPlugin.super.getLabel();
        }

        @Deprecated
        public static Drawable getPreviewDrawable(QsPanelPlugin qsPanelPlugin, SpanSizeInPlugin spanSizeInPlugin) {
            return QsPanelPlugin.super.getPreviewDrawable(spanSizeInPlugin);
        }

        @Deprecated
        public static String getSpec(QsPanelPlugin qsPanelPlugin) {
            return QsPanelPlugin.super.getSpec();
        }

        @ProtectedReturn(statement = "return -1;")
        @Deprecated
        public static int getVersion(QsPanelPlugin qsPanelPlugin) {
            return QsPanelPlugin.super.getVersion();
        }

        @Deprecated
        public static void injectHostAbility(QsPanelPlugin qsPanelPlugin, IHostAbility iHostAbility) {
            QsPanelPlugin.super.injectHostAbility(iHostAbility);
        }

        @Deprecated
        public static void onCreate(QsPanelPlugin qsPanelPlugin, Context context, Context context2) {
            QsPanelPlugin.super.onCreate(context, context2);
        }

        @Deprecated
        @Deprecated
        public static View onCreateView(QsPanelPlugin qsPanelPlugin, ViewGroup viewGroup, int i, int i2) {
            return QsPanelPlugin.super.onCreateView(viewGroup, i, i2);
        }

        @Deprecated
        public static void onDeformStop(QsPanelPlugin qsPanelPlugin) {
            QsPanelPlugin.super.onDeformStop();
        }

        @Deprecated
        public static void onDestroy(QsPanelPlugin qsPanelPlugin) {
            QsPanelPlugin.super.onDestroy();
        }

        @Deprecated
        public static void onEnterEditMode(QsPanelPlugin qsPanelPlugin, boolean z) {
            QsPanelPlugin.super.onEnterEditMode(z);
        }

        @Deprecated
        public static void onExitEditMode(QsPanelPlugin qsPanelPlugin, boolean z) {
            QsPanelPlugin.super.onExitEditMode(z);
        }

        @Deprecated
        public static void onFlingStarted(QsPanelPlugin qsPanelPlugin, SpanSizeInPlugin spanSizeInPlugin) {
            QsPanelPlugin.super.onFlingStarted(spanSizeInPlugin);
        }

        @Deprecated
        public static void onLayoutChanged(QsPanelPlugin qsPanelPlugin) {
            QsPanelPlugin.super.onLayoutChanged();
        }

        @Deprecated
        public static void onSizeChange(QsPanelPlugin qsPanelPlugin, int i, int i2, int i3, int i4) {
            QsPanelPlugin.super.onSizeChange(i, i2, i3, i4);
        }

        @Deprecated
        public static void prepareDeform(QsPanelPlugin qsPanelPlugin, Map<SpanSizeInPlugin, Size> map) {
            QsPanelPlugin.super.prepareDeform(map);
        }

        @Deprecated
        public static void setCusTranslationY(QsPanelPlugin qsPanelPlugin, int i, float f) {
            QsPanelPlugin.super.setCusTranslationY(i, f);
        }

        @Deprecated
        public static void setListening(QsPanelPlugin qsPanelPlugin, boolean z) {
            QsPanelPlugin.super.setListening(z);
        }

        @Deprecated
        public static void setNewSize(QsPanelPlugin qsPanelPlugin, SpanSizeInPlugin spanSizeInPlugin) {
            QsPanelPlugin.super.setNewSize(spanSizeInPlugin);
        }

        @Deprecated
        public static void setQsExpansion(QsPanelPlugin qsPanelPlugin, float f) {
            QsPanelPlugin.super.setQsExpansion(f);
        }

        @Deprecated
        public static void updateInnerViewState(QsPanelPlugin qsPanelPlugin, int i, float f, float f2, float f3) {
            QsPanelPlugin.super.updateInnerViewState(i, f, f2, f3);
        }

        @Deprecated
        public static void onCreateView(QsPanelPlugin qsPanelPlugin, ViewGroup viewGroup, SpanSizeInPlugin spanSizeInPlugin, Bundle bundle) {
            QsPanelPlugin.super.onCreateView(viewGroup, spanSizeInPlugin, bundle);
        }
    }

    @Deprecated
    default View onCreateView(ViewGroup viewGroup, int i, int i2) {
        return null;
    }
}
