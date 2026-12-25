package com.android.systemui.notifications.intelligence.rules.ui.viewmodel;

import android.content.res.Resources;
import android.text.Annotation;
import android.text.Spanned;
import android.text.TextUtils;
import com.android.systemui.R;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.log.core.Logger;
import com.android.systemui.notifications.intelligence.rules.shared.model.ActionModel;
import com.android.systemui.notifications.intelligence.rules.ui.viewmodel.TextModel;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt___RangesKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class TextModelKt {
    public static final <T> TextModel.SingleFieldTextModel createAmbiguousText(String str, Function0 function0, int i, Resources resources, Logger logger) {
        return createFieldText((Spanned) TextUtils.expandTemplate(resources.getQuantityText(i, 1), str), null, null, function0, true, logger);
    }

    public static final TextModel.BundleTextModel createBundleText(ActionModel actionModel, Resources resources, Logger logger) throws Resources.NotFoundException {
        if (!(actionModel instanceof ActionModel.Bundle)) {
            return null;
        }
        CharSequence text = resources.getText(R.string.notification_rules_bundle_text_description);
        CharSequence[] charSequenceArr = new CharSequence[2];
        ActionModel.Bundle bundle = (ActionModel.Bundle) actionModel;
        String name = bundle.getName();
        if (name == null) {
            name = "???";
        }
        charSequenceArr[0] = name;
        String emojiIcon = bundle.getEmojiIcon();
        if (emojiIcon == null) {
            emojiIcon = "?";
        }
        charSequenceArr[1] = emojiIcon;
        Spanned spanned = (Spanned) TextUtils.expandTemplate(text, charSequenceArr);
        Annotation[] annotationArr = (Annotation[]) spanned.getSpans(0, spanned.length(), Annotation.class);
        annotationArr.getClass();
        IntRange intRangeFindAnnotationRange = findAnnotationRange(annotationArr, "bundleName", spanned);
        IntRange intRangeFindAnnotationRange2 = findAnnotationRange(annotationArr, "bundleEmoji", spanned);
        if (intRangeFindAnnotationRange == null) {
            TextModelKt$$ExternalSyntheticLambda0 textModelKt$$ExternalSyntheticLambda0 = new TextModelKt$$ExternalSyntheticLambda0(0);
            LogMessage logMessageObtain = logger.getBuffer().obtain(logger.getTag(), LogLevel.WARNING, textModelKt$$ExternalSyntheticLambda0, null);
            logMessageObtain.setStr1(spanned.toString());
            logger.getBuffer().commit(logMessageObtain);
        }
        if (intRangeFindAnnotationRange2 == null) {
            TextModelKt$$ExternalSyntheticLambda0 textModelKt$$ExternalSyntheticLambda02 = new TextModelKt$$ExternalSyntheticLambda0(1);
            LogMessage logMessageObtain2 = logger.getBuffer().obtain(logger.getTag(), LogLevel.WARNING, textModelKt$$ExternalSyntheticLambda02, null);
            logMessageObtain2.setStr1(spanned.toString());
            logger.getBuffer().commit(logMessageObtain2);
        }
        return new TextModel.BundleTextModel(spanned.toString(), intRangeFindAnnotationRange, intRangeFindAnnotationRange2);
    }

    public static final TextModel.SingleFieldTextModel createFieldText(Spanned spanned, Object obj, String str, Function0 function0, boolean z, Logger logger) {
        IntRange intRangeFindAnnotationRange = findAnnotationRange((Annotation[]) spanned.getSpans(0, spanned.length(), Annotation.class), "valueField", spanned);
        if (intRangeFindAnnotationRange == null) {
            TextModelKt$$ExternalSyntheticLambda0 textModelKt$$ExternalSyntheticLambda0 = new TextModelKt$$ExternalSyntheticLambda0(2);
            LogMessage logMessageObtain = logger.getBuffer().obtain(logger.getTag(), LogLevel.WARNING, textModelKt$$ExternalSyntheticLambda0, null);
            logMessageObtain.setStr1(spanned.toString());
            logger.getBuffer().commit(logMessageObtain);
        }
        return new TextModel.SingleFieldTextModel(spanned.toString(), z, intRangeFindAnnotationRange, obj, str, function0);
    }

    public static final <T> TextModel.SingleFieldTextModel createMultiItemText(List<? extends T> list, Function1 function1, Function1 function12, Function0 function0, int i, Resources resources, Logger logger) {
        if (list.isEmpty()) {
            Path$$ExternalSyntheticBUOutline0.m$1("Items must be non-empty");
            return null;
        }
        T t = list.get(0);
        return createFieldText((Spanned) TextUtils.expandTemplate(resources.getQuantityText(i, list.size()), (String) function12.invoke(t), String.valueOf(list.size() - 1)), t, function1 != null ? (String) function1.invoke(t) : null, function0, false, logger);
    }

    public static final IntRange findAnnotationRange(Annotation[] annotationArr, String str, Spanned spanned) {
        Annotation annotation;
        int length = annotationArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                annotation = null;
                break;
            }
            annotation = annotationArr[i];
            if (Intrinsics.areEqual(annotation.getKey(), str) && Boolean.parseBoolean(annotation.getValue())) {
                break;
            }
            i++;
        }
        if (annotation != null) {
            return RangesKt___RangesKt.until(spanned.getSpanStart(annotation), spanned.getSpanEnd(annotation));
        }
        return null;
    }
}
