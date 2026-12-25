package com.android.systemui.plugins.qs;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public interface IEditableView {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class DefaultImpls {
        @Deprecated
        public static boolean getEnablePressFeedback(IEditableView iEditableView) {
            return IEditableView.super.getEnablePressFeedback();
        }

        @Deprecated
        public static void onRecycle(IEditableView iEditableView) {
            IEditableView.super.onRecycle();
        }
    }

    default boolean getEnablePressFeedback() {
        return true;
    }

    float getViewRadius();

    boolean isEditMode();

    default void onRecycle() {
    }

    void setEditMode(boolean z);
}
