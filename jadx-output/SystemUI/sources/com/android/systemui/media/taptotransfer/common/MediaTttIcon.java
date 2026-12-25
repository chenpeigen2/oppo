package com.android.systemui.media.taptotransfer.common;

import android.graphics.drawable.Drawable;
import androidx.car.app.model.constraints.ActionsConstraints$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface MediaTttIcon {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Loaded implements MediaTttIcon {
        private final Drawable drawable;

        public Loaded(Drawable drawable) {
            this.drawable = drawable;
        }

        public final Drawable component1() {
            return this.drawable;
        }

        public final Loaded copy(Drawable drawable) {
            return new Loaded(drawable);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Loaded) && Intrinsics.areEqual(this.drawable, ((Loaded) obj).drawable);
        }

        public final Drawable getDrawable() {
            return this.drawable;
        }

        public final int hashCode() {
            return this.drawable.hashCode();
        }

        public String toString() {
            return "Loaded(drawable=" + this.drawable + ")";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Resource implements MediaTttIcon {
        public final int res;

        public Resource(int i) {
            this.res = i;
        }

        public final Resource copy(int i) {
            return new Resource(i);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Resource) && this.res == ((Resource) obj).res;
        }

        public final int getRes() {
            return this.res;
        }

        public final int hashCode() {
            return Integer.hashCode(this.res);
        }

        public String toString() {
            return ActionsConstraints$$ExternalSyntheticOutline0.m(this.res, "Resource(res=", ")");
        }
    }
}
