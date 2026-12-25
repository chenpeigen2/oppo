package com.android.systemui.communal.ui.viewmodel;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class PopupType {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class CtaTile extends PopupType {
        public static final CtaTile INSTANCE = new CtaTile();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof CtaTile);
        }

        public final int hashCode() {
            return 1618960433;
        }

        public String toString() {
            return "CtaTile";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class CustomizeWidgetButton extends PopupType {
        public static final CustomizeWidgetButton INSTANCE = new CustomizeWidgetButton();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof CustomizeWidgetButton);
        }

        public final int hashCode() {
            return -1708912500;
        }

        public String toString() {
            return "CustomizeWidgetButton";
        }
    }
}
