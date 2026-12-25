package com.android.wm.shell.compatui.letterbox.roundedcorners;

import android.graphics.Color;
import com.android.wm.shell.compatui.letterbox.roundedcorners.LetterboxRoundedCornersDrawable;
import com.android.wm.shell.compatui.letterbox.roundedcorners.RoundedCornersDrawableFactory;
import com.android.wm.shell.dagger.WMSingleton;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
@WMSingleton
/* loaded from: classes4.dex */
public final class LetterboxRoundedCornersDrawableFactory implements RoundedCornersDrawableFactory<LetterboxRoundedCornersDrawable> {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[RoundedCornersDrawableFactory.Position.values().length];
            try {
                iArr[RoundedCornersDrawableFactory.Position.TOP_LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[RoundedCornersDrawableFactory.Position.TOP_RIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[RoundedCornersDrawableFactory.Position.BOTTOM_LEFT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[RoundedCornersDrawableFactory.Position.BOTTOM_RIGHT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Override // com.android.wm.shell.compatui.letterbox.roundedcorners.RoundedCornersDrawableFactory
    public LetterboxRoundedCornersDrawable getRoundedCornerDrawable(Color color, RoundedCornersDrawableFactory.Position position, float f) {
        LetterboxRoundedCornersDrawable letterboxRoundedCornersDrawable = new LetterboxRoundedCornersDrawable(color, f);
        int i = WhenMappings.$EnumSwitchMapping$0[position.ordinal()];
        if (i == 1) {
            return letterboxRoundedCornersDrawable;
        }
        if (i == 2) {
            return letterboxRoundedCornersDrawable.flip(LetterboxRoundedCornersDrawable.FlipType.FLIP_HORIZONTAL);
        }
        if (i == 3) {
            return letterboxRoundedCornersDrawable.flip(LetterboxRoundedCornersDrawable.FlipType.FLIP_VERTICAL);
        }
        if (i == 4) {
            return letterboxRoundedCornersDrawable.flip(LetterboxRoundedCornersDrawable.FlipType.FLIP_HORIZONTAL).flip(LetterboxRoundedCornersDrawable.FlipType.FLIP_VERTICAL);
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
        return null;
    }
}
