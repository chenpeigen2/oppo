package com.android.systemui.inputdevice.tutorial.ui.composable;

import androidx.car.app.model.constraints.ActionsConstraints$$ExternalSyntheticOutline0;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.spatial.RectList$$ExternalSyntheticOutline0;
import androidx.core.graphics.ColorUtils;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import com.airbnb.lottie.compose.LottieDynamicProperties;
import com.android.systemui.R;
import kotlin.ULong;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class TutorialScreenConfig {
    private final Animations animations;
    private final Colors colors;
    private final Strings strings;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Animations {
        public final int educationResId;

        public Animations(int i) {
            this.educationResId = i;
        }

        public final Animations copy(int i) {
            return new Animations(i);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Animations) && this.educationResId == ((Animations) obj).educationResId;
        }

        public final int getEducationResId() {
            return this.educationResId;
        }

        public final int hashCode() {
            return Integer.hashCode(this.educationResId);
        }

        public String toString() {
            return ActionsConstraints$$ExternalSyntheticOutline0.m(this.educationResId, "Animations(educationResId=", ")");
        }
    }

    public TutorialScreenConfig(Colors colors, Strings strings, Animations animations) {
        this.colors = colors;
        this.strings = strings;
        this.animations = animations;
    }

    public final Colors component1() {
        return this.colors;
    }

    public final Strings component2() {
        return this.strings;
    }

    public final Animations component3() {
        return this.animations;
    }

    public final TutorialScreenConfig copy(Colors colors, Strings strings, Animations animations) {
        return new TutorialScreenConfig(colors, strings, animations);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TutorialScreenConfig)) {
            return false;
        }
        TutorialScreenConfig tutorialScreenConfig = (TutorialScreenConfig) obj;
        return Intrinsics.areEqual(this.colors, tutorialScreenConfig.colors) && Intrinsics.areEqual(this.strings, tutorialScreenConfig.strings) && Intrinsics.areEqual(this.animations, tutorialScreenConfig.animations);
    }

    public final Animations getAnimations() {
        return this.animations;
    }

    public final Colors getColors() {
        return this.colors;
    }

    public final Strings getStrings() {
        return this.strings;
    }

    public final int hashCode() {
        return Integer.hashCode(this.animations.educationResId) + ((this.strings.hashCode() + (this.colors.hashCode() * 31)) * 31);
    }

    public String toString() {
        return "TutorialScreenConfig(colors=" + this.colors + ", strings=" + this.strings + ", animations=" + this.animations + ")";
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Strings {
        public final int bodyErrorResId;
        private final Integer bodyPartialSuccessResId;
        public final int bodyResId;
        public final int bodySuccessResId;
        public final int titleErrorResId;
        private final Integer titlePartialSuccessResId;
        public final int titleResId;
        public final int titleSuccessResId;

        public Strings(int i, int i2, int i3, int i4, int i5, int i6, Integer num, Integer num2) {
            this.titleResId = i;
            this.bodyResId = i2;
            this.titleSuccessResId = i3;
            this.bodySuccessResId = i4;
            this.titleErrorResId = i5;
            this.bodyErrorResId = i6;
            this.titlePartialSuccessResId = num;
            this.bodyPartialSuccessResId = num2;
        }

        public final Integer component7() {
            return this.titlePartialSuccessResId;
        }

        public final Integer component8() {
            return this.bodyPartialSuccessResId;
        }

        public final Strings copy(int i, int i2, int i3, int i4, int i5, int i6, Integer num, Integer num2) {
            return new Strings(i, i2, i3, i4, i5, i6, num, num2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Strings)) {
                return false;
            }
            Strings strings = (Strings) obj;
            return this.titleResId == strings.titleResId && this.bodyResId == strings.bodyResId && this.titleSuccessResId == strings.titleSuccessResId && this.bodySuccessResId == strings.bodySuccessResId && this.titleErrorResId == strings.titleErrorResId && this.bodyErrorResId == strings.bodyErrorResId && Intrinsics.areEqual(this.titlePartialSuccessResId, strings.titlePartialSuccessResId) && Intrinsics.areEqual(this.bodyPartialSuccessResId, strings.bodyPartialSuccessResId);
        }

        public final int getBodyErrorResId() {
            return this.bodyErrorResId;
        }

        public final Integer getBodyPartialSuccessResId() {
            return this.bodyPartialSuccessResId;
        }

        public final int getBodyResId() {
            return this.bodyResId;
        }

        public final int getBodySuccessResId() {
            return this.bodySuccessResId;
        }

        public final int getTitleErrorResId() {
            return this.titleErrorResId;
        }

        public final Integer getTitlePartialSuccessResId() {
            return this.titlePartialSuccessResId;
        }

        public final int getTitleResId() {
            return this.titleResId;
        }

        public final int getTitleSuccessResId() {
            return this.titleSuccessResId;
        }

        public final int hashCode() {
            int iM = MonoSpline$$ExternalSyntheticOutline0.m(this.bodyErrorResId, MonoSpline$$ExternalSyntheticOutline0.m(this.titleErrorResId, MonoSpline$$ExternalSyntheticOutline0.m(this.bodySuccessResId, MonoSpline$$ExternalSyntheticOutline0.m(this.titleSuccessResId, MonoSpline$$ExternalSyntheticOutline0.m(this.bodyResId, Integer.hashCode(this.titleResId) * 31, 31), 31), 31), 31), 31);
            Integer num = this.titlePartialSuccessResId;
            int iHashCode = (iM + (num == null ? 0 : num.hashCode())) * 31;
            Integer num2 = this.bodyPartialSuccessResId;
            return iHashCode + (num2 != null ? num2.hashCode() : 0);
        }

        public String toString() {
            Integer num = this.titlePartialSuccessResId;
            Integer num2 = this.bodyPartialSuccessResId;
            StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("Strings(titleResId=", this.titleResId, this.bodyResId, ", bodyResId=", ", titleSuccessResId=");
            RectList$$ExternalSyntheticOutline0.m(this.titleSuccessResId, this.bodySuccessResId, ", bodySuccessResId=", ", titleErrorResId=", sbM);
            RectList$$ExternalSyntheticOutline0.m(this.titleErrorResId, this.bodyErrorResId, ", bodyErrorResId=", ", titlePartialSuccessResId=", sbM);
            sbM.append(num);
            sbM.append(", bodyPartialSuccessResId=");
            sbM.append(num2);
            sbM.append(")");
            return sbM.toString();
        }

        public /* synthetic */ Strings(int i, int i2, int i3, int i4, int i5) {
            this(i, i2, i3, i4, R.string.gesture_error_title, i5, null, null);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Colors {
        public static final Companion Companion = new Companion();
        private final LottieDynamicProperties animationColors;
        public final long background;
        public final long bodyText;
        public final long title;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Companion {
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public Colors(long j, long j2, LottieDynamicProperties lottieDynamicProperties) {
            Companion companion = Companion;
            int iM3041toArgb8_81llA = ColorKt.m3041toArgb8_81llA(j);
            companion.getClass();
            Color.Companion companion2 = Color.Companion;
            this(j, j2, ColorUtils.calculateContrast(ColorKt.m3041toArgb8_81llA(companion2.m3029getWhite0d7_KjU()), iM3041toArgb8_81llA) >= ColorUtils.calculateContrast(ColorKt.m3041toArgb8_81llA(companion2.m3018getBlack0d7_KjU()), iM3041toArgb8_81llA) ? companion2.m3029getWhite0d7_KjU() : companion2.m3018getBlack0d7_KjU(), lottieDynamicProperties);
        }

        public final LottieDynamicProperties component4() {
            return this.animationColors;
        }

        /* renamed from: copy-qwTeutE, reason: not valid java name */
        public final Colors m5807copyqwTeutE(long j, long j2, long j3, LottieDynamicProperties lottieDynamicProperties) {
            return new Colors(j, j2, j3, lottieDynamicProperties);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Colors)) {
                return false;
            }
            Colors colors = (Colors) obj;
            long j = colors.background;
            Color.Companion companion = Color.Companion;
            return ULong.m10838equalsimpl0(this.background, j) && ULong.m10838equalsimpl0(this.title, colors.title) && ULong.m10838equalsimpl0(this.bodyText, colors.bodyText) && Intrinsics.areEqual(this.animationColors, colors.animationColors);
        }

        public final LottieDynamicProperties getAnimationColors() {
            return this.animationColors;
        }

        /* renamed from: getBackground-0d7_KjU, reason: not valid java name */
        public final long m5808getBackground0d7_KjU() {
            return this.background;
        }

        /* renamed from: getBodyText-0d7_KjU, reason: not valid java name */
        public final long m5809getBodyText0d7_KjU() {
            return this.bodyText;
        }

        /* renamed from: getTitle-0d7_KjU, reason: not valid java name */
        public final long m5810getTitle0d7_KjU() {
            return this.title;
        }

        public final int hashCode() {
            Color.Companion companion = Color.Companion;
            return this.animationColors.hashCode() + ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(Long.hashCode(this.background) * 31, 31, this.title), 31, this.bodyText);
        }

        public String toString() {
            String strM3003toStringimpl = Color.m3003toStringimpl(this.background);
            String strM3003toStringimpl2 = Color.m3003toStringimpl(this.title);
            String strM3003toStringimpl3 = Color.m3003toStringimpl(this.bodyText);
            LottieDynamicProperties lottieDynamicProperties = this.animationColors;
            StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("Colors(background=", strM3003toStringimpl, ", title=", strM3003toStringimpl2, ", bodyText=");
            sbM.append(strM3003toStringimpl3);
            sbM.append(", animationColors=");
            sbM.append(lottieDynamicProperties);
            sbM.append(")");
            return sbM.toString();
        }

        public Colors(long j, long j2, long j3, LottieDynamicProperties lottieDynamicProperties) {
            this.background = j;
            this.title = j2;
            this.bodyText = j3;
            this.animationColors = lottieDynamicProperties;
        }
    }
}
