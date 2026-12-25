package com.android.systemui.bouncer.ui.composable;

import androidx.compose.runtime.State;
import com.android.systemui.bouncer.ui.viewmodel.PatternDotViewModel;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class PatternBouncerKt {
    /* JADX WARN: Removed duplicated region for block: B:100:0x02e9  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x053d  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0635  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x074c  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0752  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x075c  */
    /* JADX WARN: Removed duplicated region for block: B:198:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01b4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void PatternBouncer(com.android.systemui.bouncer.ui.viewmodel.PatternBouncerViewModel r45, boolean r46, androidx.compose.ui.Modifier r47, androidx.compose.runtime.Composer r48, int r49, int r50) {
        /*
            Method dump skipped, instructions count: 1910
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.bouncer.ui.composable.PatternBouncerKt.PatternBouncer(com.android.systemui.bouncer.ui.viewmodel.PatternBouncerViewModel, boolean, androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int, int):void");
    }

    public static final boolean PatternBouncer$lambda$6(State state) {
        return ((Boolean) state.getValue()).booleanValue();
    }

    public static final long pixelOffset(PatternDotViewModel patternDotViewModel, float f, float f2, float f3) {
        float f4 = f / 2.0f;
        float x = (patternDotViewModel.getX() * f) + f4 + f2;
        float y = (patternDotViewModel.getY() * f) + f4 + f3;
        return (Float.floatToRawIntBits(x) << 32) | (4294967295L & Float.floatToRawIntBits(y));
    }
}
