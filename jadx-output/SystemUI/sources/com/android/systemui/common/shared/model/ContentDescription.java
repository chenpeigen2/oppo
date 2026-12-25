package com.android.systemui.common.shared.model;

import android.content.Context;
import androidx.car.app.model.constraints.ActionsConstraints$$ExternalSyntheticOutline0;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class ContentDescription {
    public static final Companion Companion = new Companion();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final String loadContentDescription(ContentDescription contentDescription, Context context) {
            if (contentDescription == null) {
                return null;
            }
            if (contentDescription instanceof Loaded) {
                return ((Loaded) contentDescription).getDescription();
            }
            if (contentDescription instanceof Resource) {
                return context.getString(((Resource) contentDescription).getRes());
            }
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
            return null;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes2.dex */
    public final class Loaded extends ContentDescription {
        private final String description;

        public Loaded(String str) {
            this.description = str;
        }

        public final String component1() {
            return this.description;
        }

        public final Loaded copy(String str) {
            return new Loaded(str);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Loaded) && Intrinsics.areEqual(this.description, ((Loaded) obj).description);
        }

        public final String getDescription() {
            return this.description;
        }

        public final int hashCode() {
            String str = this.description;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        public String toString() {
            return Bundler$$ExternalSyntheticOutline0.m("Loaded(description=", this.description, ")");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes2.dex */
    public final class Resource extends ContentDescription {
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

    public static final String loadContentDescription(ContentDescription contentDescription, Context context) {
        return Companion.loadContentDescription(contentDescription, context);
    }
}
