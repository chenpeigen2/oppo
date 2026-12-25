package com.android.compose.gesture.effect;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class ProgressConverter$Companion$tanh$1 implements ProgressConverter {
    public /* synthetic */ float $maxProgress;
    public /* synthetic */ float $tilt;

    @Override // com.android.compose.gesture.effect.ProgressConverter
    public final float convert(float f) {
        return this.$maxProgress * ((float) Math.tanh(f / (this.$tilt * r0)));
    }
}
