package com.android.systemui.notifications.intelligence.rules.ui.composable;

import androidx.compose.foundation.text.InlineTextContent;
import androidx.compose.foundation.text.InlineTextContentKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.LinkAnnotation;
import androidx.compose.ui.text.Placeholder;
import androidx.compose.ui.text.PlaceholderVerticalAlign;
import androidx.compose.ui.text.TextLinkStyles;
import com.android.systemui.notifications.intelligence.rules.ui.viewmodel.TextChunk;
import com.android.systemui.notifications.intelligence.rules.ui.viewmodel.TextStyles;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class RuleRenderingHelperKt {
    public static final AnnotatedString buildAnnotatedString(List<? extends TextChunk> list, TextStyles textStyles) {
        AnnotatedString.Builder builder = new AnnotatedString.Builder();
        for (TextChunk textChunk : list) {
            if (textChunk instanceof TextChunk.BasicText) {
                builder.append(((TextChunk.BasicText) textChunk).getText());
            } else if (textChunk instanceof TextChunk.FieldValueText) {
                int iPushStyle = builder.pushStyle(textStyles.getSpecifiedValueSpanStyle());
                try {
                    builder.append(((TextChunk.FieldValueText) textChunk).getText());
                } finally {
                    builder.pop(iPushStyle);
                }
            } else if (textChunk instanceof TextChunk.ClickableText) {
                TextChunk.ClickableText clickableText = (TextChunk.ClickableText) textChunk;
                String text = clickableText.getText();
                Function0 onClick = clickableText.getOnClick();
                TextLinkStyles textLinkStyles = new TextLinkStyles(clickableText.isAmbiguous ? textStyles.getAmbiguousValueSpanStyle() : textStyles.getSpecifiedValueSpanStyle(), null, null, null);
                RuleRenderingHelperKt$appendClickableRegion$1 ruleRenderingHelperKt$appendClickableRegion$1 = new RuleRenderingHelperKt$appendClickableRegion$1();
                ruleRenderingHelperKt$appendClickableRegion$1.$onClick = onClick;
                VarHandle.storeStoreFence();
                int iPushLink = builder.pushLink(new LinkAnnotation.Clickable(text, textLinkStyles, ruleRenderingHelperKt$appendClickableRegion$1));
                try {
                    builder.append(text);
                } finally {
                    builder.pop(iPushLink);
                }
            } else {
                if (!(textChunk instanceof TextChunk.Icon)) {
                    LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                    return null;
                }
                InlineTextContentKt.appendInlineContent(builder, ((TextChunk.Icon) textChunk).getIconId(), "�");
            }
        }
        return builder.toAnnotatedString();
    }

    /* renamed from: buildInlineContentMap-lGoEivg, reason: not valid java name */
    public static final Map<String, InlineTextContent> m6148buildInlineContentMaplGoEivg(List<? extends TextChunk> list, Function3 function3, Function3 function32, long j) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (obj instanceof TextChunk.Icon) {
                arrayList.add(obj);
            }
        }
        int iMapCapacity = MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        if (iMapCapacity < 16) {
            iMapCapacity = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iMapCapacity);
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj2 = arrayList.get(i);
            i++;
            TextChunk.Icon icon = (TextChunk.Icon) obj2;
            long j2 = j;
            Placeholder placeholder = new Placeholder(j2, j, PlaceholderVerticalAlign.Companion.m4172getCenterJ6kI3mc());
            RuleRenderingHelperKt$$ExternalSyntheticLambda0 ruleRenderingHelperKt$$ExternalSyntheticLambda0 = new RuleRenderingHelperKt$$ExternalSyntheticLambda0();
            ruleRenderingHelperKt$$ExternalSyntheticLambda0.f$0 = icon;
            ruleRenderingHelperKt$$ExternalSyntheticLambda0.f$1 = function3;
            ruleRenderingHelperKt$$ExternalSyntheticLambda0.f$2 = function32;
            VarHandle.storeStoreFence();
            Pair pair = TuplesKt.to(icon.getIconId(), new InlineTextContent(placeholder, ComposableLambdaKt.composableLambdaInstance(1049069947, true, ruleRenderingHelperKt$$ExternalSyntheticLambda0)));
            linkedHashMap.put(pair.getFirst(), pair.getSecond());
            j = j2;
        }
        return linkedHashMap;
    }
}
