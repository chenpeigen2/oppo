package com.android.systemui.plugins.template;

import android.os.Bundle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface TemplateProxy {
    public static final Companion Companion = Companion.$$INSTANCE;
    public static final String KEY_DATA = "data";
    public static final String KEY_IS_DARK = "isDark";
    public static final String KEY_SIZE_LIST = "sizeList";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final String KEY_DATA = "data";
        public static final String KEY_IS_DARK = "isDark";
        public static final String KEY_SIZE_LIST = "sizeList";

        private Companion() {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public interface Listener {

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* loaded from: classes6.dex */
        public final class DefaultImpls {
            @Deprecated
            public static void onLoadFailure(Listener listener, int i, String str) {
                Listener.super.onLoadFailure(i, str);
            }

            @Deprecated
            public static void onLoadSuccess(Listener listener, ITemplateViewWrapper iTemplateViewWrapper) {
                Listener.super.onLoadSuccess(iTemplateViewWrapper);
            }

            @Deprecated
            public static void onStatusChanged(Listener listener, String str, Bundle bundle) {
                Listener.super.onStatusChanged(str, bundle);
            }

            @Deprecated
            public static void onUpdateFailure(Listener listener, int i, String str) {
                Listener.super.onUpdateFailure(i, str);
            }

            @Deprecated
            public static void onUpdateSuccess(Listener listener) {
                Listener.super.onUpdateSuccess();
            }
        }

        default void onLoadFailure(int i, String str) {
        }

        default void onLoadSuccess(ITemplateViewWrapper iTemplateViewWrapper) {
        }

        default void onStatusChanged(String str, Bundle bundle) {
        }

        default void onUpdateFailure(int i, String str) {
        }

        default void onUpdateSuccess() {
        }
    }

    void createTemplate(String str, Bundle bundle, Listener listener);
}
