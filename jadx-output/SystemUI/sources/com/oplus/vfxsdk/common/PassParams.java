package com.oplus.vfxsdk.common;

import androidx.annotation.Keep;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
@Keep
/* loaded from: classes8.dex */
public final class PassParams {
    private final UniformValue[] uniformPrams;

    public PassParams(UniformValue[] uniformValueArr) {
        this.uniformPrams = uniformValueArr;
    }

    public static /* synthetic */ PassParams copy$default(PassParams passParams, UniformValue[] uniformValueArr, int i, Object obj) {
        if ((i & 1) != 0) {
            uniformValueArr = passParams.uniformPrams;
        }
        return passParams.copy(uniformValueArr);
    }

    public final UniformValue[] component1() {
        return this.uniformPrams;
    }

    public final PassParams copy(UniformValue[] uniformValueArr) {
        return new PassParams(uniformValueArr);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof PassParams) && Intrinsics.areEqual(this.uniformPrams, ((PassParams) obj).uniformPrams);
    }

    public final UniformValue[] getUniformPrams() {
        return this.uniformPrams;
    }

    public int hashCode() {
        return Arrays.hashCode(this.uniformPrams);
    }

    public String toString() {
        return Bundler$$ExternalSyntheticOutline0.m("PassParams(uniformPrams=", Arrays.toString(this.uniformPrams), ")");
    }
}
