package com.android.systemui.dreams.suppression.shared.model;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public interface DreamSuppression {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class InVehicle implements DreamSuppression {
        public static final InVehicle INSTANCE = new InVehicle();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof InVehicle);
        }

        @Override // com.android.systemui.dreams.suppression.shared.model.DreamSuppression
        public /* bridge */ /* synthetic */ String getToken() {
            return super.getToken();
        }

        public final int hashCode() {
            return 174354525;
        }

        @Override // com.android.systemui.dreams.suppression.shared.model.DreamSuppression
        public final boolean isSuppressed() {
            return true;
        }

        public String toString() {
            return "InVehicle";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class None implements DreamSuppression {
        public static final None INSTANCE = new None();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof None);
        }

        @Override // com.android.systemui.dreams.suppression.shared.model.DreamSuppression
        public /* bridge */ /* synthetic */ String getToken() {
            return super.getToken();
        }

        public final int hashCode() {
            return -1116487838;
        }

        @Override // com.android.systemui.dreams.suppression.shared.model.DreamSuppression
        public final boolean isSuppressed() {
            return false;
        }

        public String toString() {
            return "None";
        }
    }

    default String getToken() {
        return "DreamSuppression.".concat(getClass().getSimpleName());
    }

    boolean isSuppressed();
}
