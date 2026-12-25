package androidx.compose.ui.text;

import androidx.compose.runtime.saveable.Saver;
import androidx.compose.runtime.saveable.SaverKt;
import androidx.compose.runtime.saveable.SaverScope;
import androidx.compose.ui.text.EmojiSupportMatch;
import androidx.compose.ui.text.PlatformParagraphStyle;
import androidx.compose.ui.text.style.LineBreak;
import androidx.compose.ui.text.style.TextMotion;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class Savers_androidKt {
    private static final Saver LineBreakSaver;
    private static final Saver PlatformParagraphStyleSaver;
    private static final Saver TextMotionLinearitySaver;
    private static final Saver TextMotionSaver;
    private static final Saver emojiSupportMatchSaver;

    public static TextMotion $r8$lambda$FpHV3_UOali9TbXf7Yf11IzQDIk(Object obj) {
        List list = (List) obj;
        Object obj2 = list.get(0);
        Saver saver = TextMotionLinearitySaver;
        TextMotion.Linearity linearity = ((!Intrinsics.areEqual(obj2, Boolean.FALSE) || (saver instanceof NonNullValueClassSaver)) && obj2 != null) ? (TextMotion.Linearity) saver.restore(obj2) : null;
        linearity.getClass();
        int i = linearity.value;
        Object obj3 = list.get(1);
        Boolean bool = obj3 != null ? (Boolean) obj3 : null;
        bool.getClass();
        return new TextMotion(i, bool.booleanValue());
    }

    public static Object $r8$lambda$PabvzeZJPOXN9KgGoFGOJE5Boas(SaverScope saverScope, TextMotion textMotion) {
        int iM4473getLinearity4e0Vf04$ui_text = textMotion.m4473getLinearity4e0Vf04$ui_text();
        TextMotion.Linearity linearity = new TextMotion.Linearity();
        linearity.value = iM4473getLinearity4e0Vf04$ui_text;
        VarHandle.storeStoreFence();
        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(linearity, TextMotionLinearitySaver, saverScope), SaversKt.save(Boolean.valueOf(textMotion.getSubpixelTextPositioning$ui_text())));
    }

    static {
        final int i = 0;
        final int i2 = 0;
        PlatformParagraphStyleSaver = SaverKt.Saver(new Function2() { // from class: androidx.compose.ui.text.Savers_androidKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                SaverScope saverScope = (SaverScope) obj;
                switch (i) {
                    case 0:
                        PlatformParagraphStyle platformParagraphStyle = (PlatformParagraphStyle) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(Boolean.valueOf(platformParagraphStyle.getIncludeFontPadding())), SaversKt.save(EmojiSupportMatch.m4130boximpl(platformParagraphStyle.m4177getEmojiSupportMatch_3YsG6Y()), Savers_androidKt.getSaver(EmojiSupportMatch.Companion), saverScope));
                    case 1:
                        return Integer.valueOf(((EmojiSupportMatch) obj2).value);
                    case 2:
                        return Integer.valueOf(((LineBreak) obj2).mask);
                    case 3:
                        return Savers_androidKt.$r8$lambda$PabvzeZJPOXN9KgGoFGOJE5Boas(saverScope, (TextMotion) obj2);
                    default:
                        return Integer.valueOf(((TextMotion.Linearity) obj2).value);
                }
            }
        }, new Function1() { // from class: androidx.compose.ui.text.Savers_androidKt$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                switch (i2) {
                    case 0:
                        List list = (List) obj;
                        Object obj2 = list.get(0);
                        EmojiSupportMatch emojiSupportMatch = null;
                        Boolean bool = obj2 != null ? (Boolean) obj2 : null;
                        bool.getClass();
                        boolean zBooleanValue = bool.booleanValue();
                        Object obj3 = list.get(1);
                        Saver saver = Savers_androidKt.getSaver(EmojiSupportMatch.Companion);
                        if ((!Intrinsics.areEqual(obj3, Boolean.FALSE) || (saver instanceof NonNullValueClassSaver)) && obj3 != null) {
                            emojiSupportMatch = (EmojiSupportMatch) saver.restore(obj3);
                        }
                        emojiSupportMatch.getClass();
                        return new PlatformParagraphStyle(emojiSupportMatch.value, zBooleanValue);
                    case 1:
                        return EmojiSupportMatch.m4130boximpl(((Integer) obj).intValue());
                    case 2:
                        return LineBreak.m4406boximpl(((Integer) obj).intValue());
                    case 3:
                        return Savers_androidKt.$r8$lambda$FpHV3_UOali9TbXf7Yf11IzQDIk(obj);
                    default:
                        int iIntValue = ((Integer) obj).intValue();
                        TextMotion.Linearity linearity = new TextMotion.Linearity();
                        linearity.value = iIntValue;
                        VarHandle.storeStoreFence();
                        return linearity;
                }
            }
        });
        final int i3 = 1;
        final int i4 = 1;
        emojiSupportMatchSaver = SaverKt.Saver(new Function2() { // from class: androidx.compose.ui.text.Savers_androidKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                SaverScope saverScope = (SaverScope) obj;
                switch (i3) {
                    case 0:
                        PlatformParagraphStyle platformParagraphStyle = (PlatformParagraphStyle) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(Boolean.valueOf(platformParagraphStyle.getIncludeFontPadding())), SaversKt.save(EmojiSupportMatch.m4130boximpl(platformParagraphStyle.m4177getEmojiSupportMatch_3YsG6Y()), Savers_androidKt.getSaver(EmojiSupportMatch.Companion), saverScope));
                    case 1:
                        return Integer.valueOf(((EmojiSupportMatch) obj2).value);
                    case 2:
                        return Integer.valueOf(((LineBreak) obj2).mask);
                    case 3:
                        return Savers_androidKt.$r8$lambda$PabvzeZJPOXN9KgGoFGOJE5Boas(saverScope, (TextMotion) obj2);
                    default:
                        return Integer.valueOf(((TextMotion.Linearity) obj2).value);
                }
            }
        }, new Function1() { // from class: androidx.compose.ui.text.Savers_androidKt$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                switch (i4) {
                    case 0:
                        List list = (List) obj;
                        Object obj2 = list.get(0);
                        EmojiSupportMatch emojiSupportMatch = null;
                        Boolean bool = obj2 != null ? (Boolean) obj2 : null;
                        bool.getClass();
                        boolean zBooleanValue = bool.booleanValue();
                        Object obj3 = list.get(1);
                        Saver saver = Savers_androidKt.getSaver(EmojiSupportMatch.Companion);
                        if ((!Intrinsics.areEqual(obj3, Boolean.FALSE) || (saver instanceof NonNullValueClassSaver)) && obj3 != null) {
                            emojiSupportMatch = (EmojiSupportMatch) saver.restore(obj3);
                        }
                        emojiSupportMatch.getClass();
                        return new PlatformParagraphStyle(emojiSupportMatch.value, zBooleanValue);
                    case 1:
                        return EmojiSupportMatch.m4130boximpl(((Integer) obj).intValue());
                    case 2:
                        return LineBreak.m4406boximpl(((Integer) obj).intValue());
                    case 3:
                        return Savers_androidKt.$r8$lambda$FpHV3_UOali9TbXf7Yf11IzQDIk(obj);
                    default:
                        int iIntValue = ((Integer) obj).intValue();
                        TextMotion.Linearity linearity = new TextMotion.Linearity();
                        linearity.value = iIntValue;
                        VarHandle.storeStoreFence();
                        return linearity;
                }
            }
        });
        final int i5 = 2;
        final int i6 = 2;
        LineBreakSaver = SaverKt.Saver(new Function2() { // from class: androidx.compose.ui.text.Savers_androidKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                SaverScope saverScope = (SaverScope) obj;
                switch (i5) {
                    case 0:
                        PlatformParagraphStyle platformParagraphStyle = (PlatformParagraphStyle) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(Boolean.valueOf(platformParagraphStyle.getIncludeFontPadding())), SaversKt.save(EmojiSupportMatch.m4130boximpl(platformParagraphStyle.m4177getEmojiSupportMatch_3YsG6Y()), Savers_androidKt.getSaver(EmojiSupportMatch.Companion), saverScope));
                    case 1:
                        return Integer.valueOf(((EmojiSupportMatch) obj2).value);
                    case 2:
                        return Integer.valueOf(((LineBreak) obj2).mask);
                    case 3:
                        return Savers_androidKt.$r8$lambda$PabvzeZJPOXN9KgGoFGOJE5Boas(saverScope, (TextMotion) obj2);
                    default:
                        return Integer.valueOf(((TextMotion.Linearity) obj2).value);
                }
            }
        }, new Function1() { // from class: androidx.compose.ui.text.Savers_androidKt$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                switch (i6) {
                    case 0:
                        List list = (List) obj;
                        Object obj2 = list.get(0);
                        EmojiSupportMatch emojiSupportMatch = null;
                        Boolean bool = obj2 != null ? (Boolean) obj2 : null;
                        bool.getClass();
                        boolean zBooleanValue = bool.booleanValue();
                        Object obj3 = list.get(1);
                        Saver saver = Savers_androidKt.getSaver(EmojiSupportMatch.Companion);
                        if ((!Intrinsics.areEqual(obj3, Boolean.FALSE) || (saver instanceof NonNullValueClassSaver)) && obj3 != null) {
                            emojiSupportMatch = (EmojiSupportMatch) saver.restore(obj3);
                        }
                        emojiSupportMatch.getClass();
                        return new PlatformParagraphStyle(emojiSupportMatch.value, zBooleanValue);
                    case 1:
                        return EmojiSupportMatch.m4130boximpl(((Integer) obj).intValue());
                    case 2:
                        return LineBreak.m4406boximpl(((Integer) obj).intValue());
                    case 3:
                        return Savers_androidKt.$r8$lambda$FpHV3_UOali9TbXf7Yf11IzQDIk(obj);
                    default:
                        int iIntValue = ((Integer) obj).intValue();
                        TextMotion.Linearity linearity = new TextMotion.Linearity();
                        linearity.value = iIntValue;
                        VarHandle.storeStoreFence();
                        return linearity;
                }
            }
        });
        final int i7 = 3;
        final int i8 = 3;
        TextMotionSaver = SaverKt.Saver(new Function2() { // from class: androidx.compose.ui.text.Savers_androidKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                SaverScope saverScope = (SaverScope) obj;
                switch (i7) {
                    case 0:
                        PlatformParagraphStyle platformParagraphStyle = (PlatformParagraphStyle) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(Boolean.valueOf(platformParagraphStyle.getIncludeFontPadding())), SaversKt.save(EmojiSupportMatch.m4130boximpl(platformParagraphStyle.m4177getEmojiSupportMatch_3YsG6Y()), Savers_androidKt.getSaver(EmojiSupportMatch.Companion), saverScope));
                    case 1:
                        return Integer.valueOf(((EmojiSupportMatch) obj2).value);
                    case 2:
                        return Integer.valueOf(((LineBreak) obj2).mask);
                    case 3:
                        return Savers_androidKt.$r8$lambda$PabvzeZJPOXN9KgGoFGOJE5Boas(saverScope, (TextMotion) obj2);
                    default:
                        return Integer.valueOf(((TextMotion.Linearity) obj2).value);
                }
            }
        }, new Function1() { // from class: androidx.compose.ui.text.Savers_androidKt$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                switch (i8) {
                    case 0:
                        List list = (List) obj;
                        Object obj2 = list.get(0);
                        EmojiSupportMatch emojiSupportMatch = null;
                        Boolean bool = obj2 != null ? (Boolean) obj2 : null;
                        bool.getClass();
                        boolean zBooleanValue = bool.booleanValue();
                        Object obj3 = list.get(1);
                        Saver saver = Savers_androidKt.getSaver(EmojiSupportMatch.Companion);
                        if ((!Intrinsics.areEqual(obj3, Boolean.FALSE) || (saver instanceof NonNullValueClassSaver)) && obj3 != null) {
                            emojiSupportMatch = (EmojiSupportMatch) saver.restore(obj3);
                        }
                        emojiSupportMatch.getClass();
                        return new PlatformParagraphStyle(emojiSupportMatch.value, zBooleanValue);
                    case 1:
                        return EmojiSupportMatch.m4130boximpl(((Integer) obj).intValue());
                    case 2:
                        return LineBreak.m4406boximpl(((Integer) obj).intValue());
                    case 3:
                        return Savers_androidKt.$r8$lambda$FpHV3_UOali9TbXf7Yf11IzQDIk(obj);
                    default:
                        int iIntValue = ((Integer) obj).intValue();
                        TextMotion.Linearity linearity = new TextMotion.Linearity();
                        linearity.value = iIntValue;
                        VarHandle.storeStoreFence();
                        return linearity;
                }
            }
        });
        final int i9 = 4;
        final int i10 = 4;
        TextMotionLinearitySaver = SaverKt.Saver(new Function2() { // from class: androidx.compose.ui.text.Savers_androidKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                SaverScope saverScope = (SaverScope) obj;
                switch (i9) {
                    case 0:
                        PlatformParagraphStyle platformParagraphStyle = (PlatformParagraphStyle) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(Boolean.valueOf(platformParagraphStyle.getIncludeFontPadding())), SaversKt.save(EmojiSupportMatch.m4130boximpl(platformParagraphStyle.m4177getEmojiSupportMatch_3YsG6Y()), Savers_androidKt.getSaver(EmojiSupportMatch.Companion), saverScope));
                    case 1:
                        return Integer.valueOf(((EmojiSupportMatch) obj2).value);
                    case 2:
                        return Integer.valueOf(((LineBreak) obj2).mask);
                    case 3:
                        return Savers_androidKt.$r8$lambda$PabvzeZJPOXN9KgGoFGOJE5Boas(saverScope, (TextMotion) obj2);
                    default:
                        return Integer.valueOf(((TextMotion.Linearity) obj2).value);
                }
            }
        }, new Function1() { // from class: androidx.compose.ui.text.Savers_androidKt$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                switch (i10) {
                    case 0:
                        List list = (List) obj;
                        Object obj2 = list.get(0);
                        EmojiSupportMatch emojiSupportMatch = null;
                        Boolean bool = obj2 != null ? (Boolean) obj2 : null;
                        bool.getClass();
                        boolean zBooleanValue = bool.booleanValue();
                        Object obj3 = list.get(1);
                        Saver saver = Savers_androidKt.getSaver(EmojiSupportMatch.Companion);
                        if ((!Intrinsics.areEqual(obj3, Boolean.FALSE) || (saver instanceof NonNullValueClassSaver)) && obj3 != null) {
                            emojiSupportMatch = (EmojiSupportMatch) saver.restore(obj3);
                        }
                        emojiSupportMatch.getClass();
                        return new PlatformParagraphStyle(emojiSupportMatch.value, zBooleanValue);
                    case 1:
                        return EmojiSupportMatch.m4130boximpl(((Integer) obj).intValue());
                    case 2:
                        return LineBreak.m4406boximpl(((Integer) obj).intValue());
                    case 3:
                        return Savers_androidKt.$r8$lambda$FpHV3_UOali9TbXf7Yf11IzQDIk(obj);
                    default:
                        int iIntValue = ((Integer) obj).intValue();
                        TextMotion.Linearity linearity = new TextMotion.Linearity();
                        linearity.value = iIntValue;
                        VarHandle.storeStoreFence();
                        return linearity;
                }
            }
        });
    }

    public static final Saver getEmojiSupportMatchSaver() {
        return emojiSupportMatchSaver;
    }

    public static final Saver getSaver(PlatformParagraphStyle.Companion companion) {
        return PlatformParagraphStyleSaver;
    }

    public static final Saver getSaver(EmojiSupportMatch.Companion companion) {
        return emojiSupportMatchSaver;
    }

    public static final Saver getSaver(LineBreak.Companion companion) {
        return LineBreakSaver;
    }

    public static final Saver getSaver(TextMotion.Companion companion) {
        return TextMotionSaver;
    }
}
