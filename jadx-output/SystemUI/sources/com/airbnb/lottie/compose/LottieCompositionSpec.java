package com.airbnb.lottie.compose;

import androidx.car.app.model.constraints.ActionsConstraints$$ExternalSyntheticOutline0;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public interface LottieCompositionSpec {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class JsonString implements LottieCompositionSpec {
        private final String jsonString;

        /* renamed from: constructor-impl, reason: not valid java name */
        public static String m4817constructorimpl(String str) {
            return str;
        }

        public final boolean equals(Object obj) {
            return (obj instanceof JsonString) && Intrinsics.areEqual(this.jsonString, ((JsonString) obj).jsonString);
        }

        public final String getJsonString() {
            return this.jsonString;
        }

        public final int hashCode() {
            return this.jsonString.hashCode();
        }

        public final String toString() {
            return Bundler$$ExternalSyntheticOutline0.m("JsonString(jsonString=", this.jsonString, ")");
        }

        /* renamed from: unbox-impl, reason: not valid java name */
        public final /* synthetic */ String m4818unboximpl() {
            return this.jsonString;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class RawRes implements LottieCompositionSpec {
        public int resId;

        public final boolean equals(Object obj) {
            return (obj instanceof RawRes) && this.resId == ((RawRes) obj).resId;
        }

        public final int getResId() {
            return this.resId;
        }

        public final int hashCode() {
            return Integer.hashCode(this.resId);
        }

        public final String toString() {
            return ActionsConstraints$$ExternalSyntheticOutline0.m(this.resId, "RawRes(resId=", ")");
        }
    }
}
