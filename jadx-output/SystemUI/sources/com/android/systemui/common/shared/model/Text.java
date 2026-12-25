package com.android.systemui.common.shared.model;

import android.content.Context;
import androidx.car.app.model.constraints.ActionsConstraints$$ExternalSyntheticOutline0;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class Text {
    public static final Companion Companion = new Companion();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final String loadText(Text text, Context context) {
            if (text == null) {
                return null;
            }
            if (text instanceof Loaded) {
                return ((Loaded) text).getText();
            }
            if (text instanceof Resource) {
                return context.getString(((Resource) text).getRes());
            }
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
            return null;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class Loaded extends Text {
        private final String text;

        public Loaded(String str) {
            this.text = str;
        }

        public final String component1() {
            return this.text;
        }

        public final Loaded copy(String str) {
            return new Loaded(str);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Loaded) && Intrinsics.areEqual(this.text, ((Loaded) obj).text);
        }

        public final String getText() {
            return this.text;
        }

        public final int hashCode() {
            String str = this.text;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        public String toString() {
            return Bundler$$ExternalSyntheticOutline0.m("Loaded(text=", this.text, ")");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes2.dex */
    public final class Resource extends Text {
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
