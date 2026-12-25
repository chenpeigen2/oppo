package com.android.systemui.common.shared.model;

import androidx.car.app.model.constraints.ActionsConstraints$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface Color {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Loaded implements Color {
        public final int color;

        public Loaded(int i) {
            this.color = i;
        }

        public final Loaded copy(int i) {
            return new Loaded(i);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Loaded) && this.color == ((Loaded) obj).color;
        }

        public final int getColor() {
            return this.color;
        }

        public final int hashCode() {
            return Integer.hashCode(this.color);
        }

        public String toString() {
            return ActionsConstraints$$ExternalSyntheticOutline0.m(this.color, "Loaded(color=", ")");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Resource implements Color {
        public final int colorRes;

        public Resource(int i) {
            this.colorRes = i;
        }

        public final Resource copy(int i) {
            return new Resource(i);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Resource) && this.colorRes == ((Resource) obj).colorRes;
        }

        public final int getColorRes() {
            return this.colorRes;
        }

        public final int hashCode() {
            return Integer.hashCode(this.colorRes);
        }

        public String toString() {
            return ActionsConstraints$$ExternalSyntheticOutline0.m(this.colorRes, "Resource(colorRes=", ")");
        }
    }
}
