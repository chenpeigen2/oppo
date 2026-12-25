package androidx.compose.foundation.layout;

import androidx.compose.foundation.ClickableElement$$ExternalSyntheticOutline0;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.InspectorInfo;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.LayoutDirection;
import com.oplus.channel.client.data.Action;
import java.lang.invoke.VarHandle;
import kotlin.Unit;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class PaddingKt {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.compose.foundation.layout.PaddingKt$plus$1, reason: invalid class name */
    /* loaded from: classes5.dex */
    public final class AnonymousClass1 implements PaddingValues {
        public /* synthetic */ PaddingValues $other;
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ PaddingValues $this_plus;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // androidx.compose.foundation.layout.PaddingValues
        /* renamed from: calculateBottomPadding-D9Ej5fM */
        public final float mo428calculateBottomPaddingD9Ej5fM() {
            switch (this.$r8$classId) {
                case 0:
                    return Dp.m4514constructorimpl(this.$other.mo428calculateBottomPaddingD9Ej5fM() + this.$this_plus.mo428calculateBottomPaddingD9Ej5fM());
                default:
                    float fM4514constructorimpl = Dp.m4514constructorimpl(this.$this_plus.mo428calculateBottomPaddingD9Ej5fM() - this.$other.mo428calculateBottomPaddingD9Ej5fM());
                    float fM4514constructorimpl2 = Dp.m4514constructorimpl(0.0f);
                    if (fM4514constructorimpl < fM4514constructorimpl2) {
                        fM4514constructorimpl = fM4514constructorimpl2;
                    }
                    return Dp.m4514constructorimpl(fM4514constructorimpl);
            }
        }

        @Override // androidx.compose.foundation.layout.PaddingValues
        /* renamed from: calculateLeftPadding-u2uoSUM */
        public final float mo429calculateLeftPaddingu2uoSUM(LayoutDirection layoutDirection) {
            switch (this.$r8$classId) {
                case 0:
                    return Dp.m4514constructorimpl(this.$other.mo429calculateLeftPaddingu2uoSUM(layoutDirection) + this.$this_plus.mo429calculateLeftPaddingu2uoSUM(layoutDirection));
                default:
                    float fM4514constructorimpl = Dp.m4514constructorimpl(this.$this_plus.mo429calculateLeftPaddingu2uoSUM(layoutDirection) - this.$other.mo429calculateLeftPaddingu2uoSUM(layoutDirection));
                    float fM4514constructorimpl2 = Dp.m4514constructorimpl(0.0f);
                    if (fM4514constructorimpl < fM4514constructorimpl2) {
                        fM4514constructorimpl = fM4514constructorimpl2;
                    }
                    return Dp.m4514constructorimpl(fM4514constructorimpl);
            }
        }

        @Override // androidx.compose.foundation.layout.PaddingValues
        /* renamed from: calculateRightPadding-u2uoSUM */
        public final float mo430calculateRightPaddingu2uoSUM(LayoutDirection layoutDirection) {
            switch (this.$r8$classId) {
                case 0:
                    return Dp.m4514constructorimpl(this.$other.mo430calculateRightPaddingu2uoSUM(layoutDirection) + this.$this_plus.mo430calculateRightPaddingu2uoSUM(layoutDirection));
                default:
                    float fM4514constructorimpl = Dp.m4514constructorimpl(this.$this_plus.mo430calculateRightPaddingu2uoSUM(layoutDirection) - this.$other.mo430calculateRightPaddingu2uoSUM(layoutDirection));
                    float fM4514constructorimpl2 = Dp.m4514constructorimpl(0.0f);
                    if (fM4514constructorimpl < fM4514constructorimpl2) {
                        fM4514constructorimpl = fM4514constructorimpl2;
                    }
                    return Dp.m4514constructorimpl(fM4514constructorimpl);
            }
        }

        @Override // androidx.compose.foundation.layout.PaddingValues
        /* renamed from: calculateTopPadding-D9Ej5fM */
        public final float mo431calculateTopPaddingD9Ej5fM() {
            switch (this.$r8$classId) {
                case 0:
                    return Dp.m4514constructorimpl(this.$other.mo431calculateTopPaddingD9Ej5fM() + this.$this_plus.mo431calculateTopPaddingD9Ej5fM());
                default:
                    float fM4514constructorimpl = Dp.m4514constructorimpl(this.$this_plus.mo431calculateTopPaddingD9Ej5fM() - this.$other.mo431calculateTopPaddingD9Ej5fM());
                    float fM4514constructorimpl2 = Dp.m4514constructorimpl(0.0f);
                    if (fM4514constructorimpl < fM4514constructorimpl2) {
                        fM4514constructorimpl = fM4514constructorimpl2;
                    }
                    return Dp.m4514constructorimpl(fM4514constructorimpl);
            }
        }
    }

    /* renamed from: PaddingValues-0680j_4, reason: not valid java name */
    public static final PaddingValues m458PaddingValues0680j_4(float f) {
        return new PaddingValuesImpl(f, f, f, f);
    }

    /* renamed from: PaddingValues-YgX7TsA, reason: not valid java name */
    public static final PaddingValues m459PaddingValuesYgX7TsA(float f, float f2) {
        return new PaddingValuesImpl(f, f2, f, f2);
    }

    /* renamed from: PaddingValues-YgX7TsA$default, reason: not valid java name */
    public static /* synthetic */ PaddingValues m460PaddingValuesYgX7TsA$default(float f, float f2, int i) {
        if ((i & 1) != 0) {
            f = Dp.m4514constructorimpl(0.0f);
        }
        if ((i & 2) != 0) {
            f2 = Dp.m4514constructorimpl(0.0f);
        }
        return m459PaddingValuesYgX7TsA(f, f2);
    }

    /* renamed from: PaddingValues-a9UjIt4, reason: not valid java name */
    public static final PaddingValues m461PaddingValuesa9UjIt4(float f, float f2, float f3, float f4) {
        return new PaddingValuesImpl(f, f2, f3, f4);
    }

    /* renamed from: PaddingValues-a9UjIt4$default, reason: not valid java name */
    public static /* synthetic */ PaddingValues m462PaddingValuesa9UjIt4$default(float f, float f2, float f3, float f4, int i) {
        if ((i & 1) != 0) {
            f = Dp.m4514constructorimpl(0.0f);
        }
        if ((i & 2) != 0) {
            f2 = Dp.m4514constructorimpl(0.0f);
        }
        if ((i & 4) != 0) {
            f3 = Dp.m4514constructorimpl(0.0f);
        }
        if ((i & 8) != 0) {
            f4 = Dp.m4514constructorimpl(0.0f);
        }
        return m461PaddingValuesa9UjIt4(f, f2, f3, f4);
    }

    /* renamed from: absolutePadding-qDBjuR0, reason: not valid java name */
    public static final Modifier m463absolutePaddingqDBjuR0(Modifier modifier, float f, float f2, float f3, float f4) {
        PaddingKt$$ExternalSyntheticLambda0 paddingKt$$ExternalSyntheticLambda0 = new PaddingKt$$ExternalSyntheticLambda0(1);
        paddingKt$$ExternalSyntheticLambda0.f$0 = f;
        paddingKt$$ExternalSyntheticLambda0.f$1 = f2;
        paddingKt$$ExternalSyntheticLambda0.f$2 = f3;
        paddingKt$$ExternalSyntheticLambda0.f$3 = f4;
        VarHandle.storeStoreFence();
        return modifier.then(new PaddingElement(f, f2, f3, f4, false, paddingKt$$ExternalSyntheticLambda0));
    }

    public static final float calculateEndPadding(PaddingValues paddingValues, LayoutDirection layoutDirection) {
        return layoutDirection == LayoutDirection.Ltr ? paddingValues.mo430calculateRightPaddingu2uoSUM(layoutDirection) : paddingValues.mo429calculateLeftPaddingu2uoSUM(layoutDirection);
    }

    public static final float calculateStartPadding(PaddingValues paddingValues, LayoutDirection layoutDirection) {
        return layoutDirection == LayoutDirection.Ltr ? paddingValues.mo429calculateLeftPaddingu2uoSUM(layoutDirection) : paddingValues.mo430calculateRightPaddingu2uoSUM(layoutDirection);
    }

    public static final PaddingValues minus(PaddingValues paddingValues, PaddingValues paddingValues2) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(1);
        anonymousClass1.$this_plus = paddingValues;
        anonymousClass1.$other = paddingValues2;
        VarHandle.storeStoreFence();
        return anonymousClass1;
    }

    public static final Modifier padding(Modifier modifier, PaddingValues paddingValues) {
        PaddingKt$$ExternalSyntheticLambda1 paddingKt$$ExternalSyntheticLambda1 = new PaddingKt$$ExternalSyntheticLambda1();
        paddingKt$$ExternalSyntheticLambda1.f$0 = paddingValues;
        VarHandle.storeStoreFence();
        return modifier.then(new PaddingValuesElement(paddingValues, paddingKt$$ExternalSyntheticLambda1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit padding$lambda$0(PaddingValues paddingValues, InspectorInfo inspectorInfo) {
        inspectorInfo.setName("padding");
        inspectorInfo.getProperties().set("paddingValues", paddingValues);
        return Unit.INSTANCE;
    }

    /* renamed from: padding-3ABfNKs, reason: not valid java name */
    public static final Modifier m464padding3ABfNKs(Modifier modifier, float f) {
        PaddingKt$$ExternalSyntheticLambda4 paddingKt$$ExternalSyntheticLambda4 = new PaddingKt$$ExternalSyntheticLambda4();
        paddingKt$$ExternalSyntheticLambda4.f$0 = f;
        VarHandle.storeStoreFence();
        return modifier.then(new PaddingElement(f, f, f, f, true, paddingKt$$ExternalSyntheticLambda4));
    }

    /* renamed from: padding-VpY3zN4, reason: not valid java name */
    public static final Modifier m465paddingVpY3zN4(Modifier modifier, float f, float f2) {
        PaddingKt$$ExternalSyntheticLambda3 paddingKt$$ExternalSyntheticLambda3 = new PaddingKt$$ExternalSyntheticLambda3();
        paddingKt$$ExternalSyntheticLambda3.f$0 = f;
        paddingKt$$ExternalSyntheticLambda3.f$1 = f2;
        VarHandle.storeStoreFence();
        return modifier.then(new PaddingElement(f, f2, f, f2, true, paddingKt$$ExternalSyntheticLambda3));
    }

    /* renamed from: padding-VpY3zN4$default, reason: not valid java name */
    public static /* synthetic */ Modifier m466paddingVpY3zN4$default(Modifier modifier, float f, float f2, int i, Object obj) {
        if ((i & 1) != 0) {
            f = Dp.m4514constructorimpl(0.0f);
        }
        if ((i & 2) != 0) {
            f2 = Dp.m4514constructorimpl(0.0f);
        }
        return m465paddingVpY3zN4(modifier, f, f2);
    }

    /* renamed from: padding-qDBjuR0, reason: not valid java name */
    public static final Modifier m467paddingqDBjuR0(Modifier modifier, float f, float f2, float f3, float f4) {
        PaddingKt$$ExternalSyntheticLambda0 paddingKt$$ExternalSyntheticLambda0 = new PaddingKt$$ExternalSyntheticLambda0(0);
        paddingKt$$ExternalSyntheticLambda0.f$0 = f;
        paddingKt$$ExternalSyntheticLambda0.f$1 = f2;
        paddingKt$$ExternalSyntheticLambda0.f$2 = f3;
        paddingKt$$ExternalSyntheticLambda0.f$3 = f4;
        VarHandle.storeStoreFence();
        return modifier.then(new PaddingElement(f, f2, f3, f4, true, paddingKt$$ExternalSyntheticLambda0));
    }

    /* renamed from: padding-qDBjuR0$default, reason: not valid java name */
    public static /* synthetic */ Modifier m468paddingqDBjuR0$default(Modifier modifier, float f, float f2, float f3, float f4, int i, Object obj) {
        if ((i & 1) != 0) {
            f = Dp.m4514constructorimpl(0.0f);
        }
        if ((i & 2) != 0) {
            f2 = Dp.m4514constructorimpl(0.0f);
        }
        if ((i & 4) != 0) {
            f3 = Dp.m4514constructorimpl(0.0f);
        }
        if ((i & 8) != 0) {
            f4 = Dp.m4514constructorimpl(0.0f);
        }
        return m467paddingqDBjuR0(modifier, f, f2, f3, f4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit padding_3ABfNKs$lambda$0(float f, InspectorInfo inspectorInfo) {
        inspectorInfo.setName("padding");
        inspectorInfo.setValue(Dp.m4512boximpl(f));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit padding_VpY3zN4$lambda$0(float f, float f2, InspectorInfo inspectorInfo) {
        inspectorInfo.setName("padding");
        ClickableElement$$ExternalSyntheticOutline0.m(f, inspectorInfo.getProperties(), "horizontal", inspectorInfo).set("vertical", Dp.m4512boximpl(f2));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit padding_qDBjuR0$lambda$0(float f, float f2, float f3, float f4, InspectorInfo inspectorInfo) {
        inspectorInfo.setName("padding");
        ClickableElement$$ExternalSyntheticOutline0.m(f3, ClickableElement$$ExternalSyntheticOutline0.m(f2, ClickableElement$$ExternalSyntheticOutline0.m(f, inspectorInfo.getProperties(), Action.LIFE_CIRCLE_VALUE_START, inspectorInfo), "top", inspectorInfo), "end", inspectorInfo).set("bottom", Dp.m4512boximpl(f4));
        return Unit.INSTANCE;
    }

    public static final PaddingValues plus(PaddingValues paddingValues, PaddingValues paddingValues2) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(0);
        anonymousClass1.$this_plus = paddingValues;
        anonymousClass1.$other = paddingValues2;
        VarHandle.storeStoreFence();
        return anonymousClass1;
    }
}
