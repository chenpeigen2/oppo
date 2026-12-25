package com.oplus.posteffect.path;

import android.graphics.Path;
import androidx.car.app.SurfaceContainer$$ExternalSyntheticOutline0;
import com.oplus.graphics.OplusPath;
import com.oplus.posteffect.drawable.BaseDrawable;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.internal.ProgressionUtilKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class BaseRoundRectPathProvider implements BlurDrawablePathProvider {
    public static final Companion Companion = new Companion();
    private final float[] cornerRadii;
    public float weight;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
        public final boolean isInvalidRadii(float[] fArr) {
            for (float f : fArr) {
                if (f > 0.0f) {
                    return false;
                }
            }
            return true;
        }
    }

    public BaseRoundRectPathProvider(float[] fArr) {
        float[] fArr2 = new float[8];
        this.cornerRadii = fArr2;
        this.weight = 1.0f;
        if (fArr.length >= fArr2.length) {
            ArraysKt___ArraysJvmKt.copyInto(fArr, fArr2, 0, 0, fArr2.length);
        } else {
            throw new ArrayIndexOutOfBoundsException(SurfaceContainer$$ExternalSyntheticOutline0.m(fArr2.length, " values", new StringBuilder("param radii array needs ")));
        }
    }

    public final float[] getCornerRadii() {
        return this.cornerRadii;
    }

    public final float getMaxRadius() {
        return ArraysKt___ArraysKt.maxOrThrow(this.cornerRadii);
    }

    public final float getMinRadius() {
        return ArraysKt___ArraysKt.minOrThrow(this.cornerRadii);
    }

    @Override // com.oplus.posteffect.path.BlurDrawablePathProvider
    public abstract /* synthetic */ void getPath(BaseDrawable baseDrawable, Path path, OplusPath oplusPath, Object obj, boolean z);

    public final float getWeight() {
        return this.weight;
    }

    public final boolean setCornerRadii(float[] fArr) {
        int length = fArr.length;
        float[] fArr2 = this.cornerRadii;
        if (length < fArr2.length) {
            throw new ArrayIndexOutOfBoundsException(SurfaceContainer$$ExternalSyntheticOutline0.m(this.cornerRadii.length, " values", new StringBuilder("param radii array needs ")));
        }
        int length2 = fArr2.length;
        boolean z = false;
        for (int i = 0; i < length2; i++) {
            float[] fArr3 = this.cornerRadii;
            float f = fArr3[i];
            float f2 = fArr[i];
            if (f != f2) {
                fArr3[i] = f2;
                z = true;
            }
        }
        return z;
    }

    public final void setWeight(float f) {
        this.weight = f;
    }

    public BaseRoundRectPathProvider(float f, float f2) {
        this.cornerRadii = new float[8];
        this.weight = 1.0f;
        int i = 0;
        int progressionLastElement = ProgressionUtilKt.getProgressionLastElement(0, r0.length - 1, 2);
        if (progressionLastElement < 0) {
            return;
        }
        while (true) {
            float[] fArr = this.cornerRadii;
            fArr[i] = f;
            fArr[i + 1] = f2;
            if (i == progressionLastElement) {
                return;
            } else {
                i += 2;
            }
        }
    }

    public final boolean setCornerRadii(float f, float f2) {
        int i = 0;
        int progressionLastElement = ProgressionUtilKt.getProgressionLastElement(0, this.cornerRadii.length - 1, 2);
        if (progressionLastElement < 0) {
            return false;
        }
        boolean z = false;
        while (true) {
            float[] fArr = this.cornerRadii;
            if (fArr[i] != f || fArr[i + 1] != f2) {
                fArr[i] = f;
                fArr[i + 1] = f2;
                z = true;
            }
            if (i == progressionLastElement) {
                return z;
            }
            i += 2;
        }
    }
}
