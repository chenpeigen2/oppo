package com.oplus.systemui.biometrics.ui.binder;

import androidx.car.app.model.constraints.ActionsConstraints$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public abstract class RowAction {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class FallbackOption extends RowAction {
        public final int index;

        public FallbackOption(int i) {
            this.index = i;
        }

        public final FallbackOption copy(int i) {
            return new FallbackOption(i);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof FallbackOption) && this.index == ((FallbackOption) obj).index;
        }

        public final int getIndex() {
            return this.index;
        }

        public final int hashCode() {
            return Integer.hashCode(this.index);
        }

        public String toString() {
            return ActionsConstraints$$ExternalSyntheticOutline0.m(this.index, "FallbackOption(index=", ")");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ManageIdentityCheck extends RowAction {
        public static final ManageIdentityCheck INSTANCE = new ManageIdentityCheck();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof ManageIdentityCheck);
        }

        public final int hashCode() {
            return 1082794083;
        }

        public String toString() {
            return "ManageIdentityCheck";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class UseCredential extends RowAction {
        public static final UseCredential INSTANCE = new UseCredential();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof UseCredential);
        }

        public final int hashCode() {
            return 1628447388;
        }

        public String toString() {
            return "UseCredential";
        }
    }
}
