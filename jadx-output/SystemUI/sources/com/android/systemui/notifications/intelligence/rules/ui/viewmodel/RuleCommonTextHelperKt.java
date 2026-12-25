package com.android.systemui.notifications.intelligence.rules.ui.viewmodel;

import android.content.res.Resources;
import com.android.systemui.R;
import com.android.systemui.notifications.intelligence.rules.ui.viewmodel.TextChunk;
import com.android.systemui.notifications.intelligence.rules.ui.viewmodel.TextModel;
import java.util.ArrayList;
import java.util.List;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringsKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class RuleCommonTextHelperKt {
    public static final RuleDisplayModel buildRuleText(TextModel.SingleFieldTextModel singleFieldTextModel, TextModel.SingleFieldTextModel singleFieldTextModel2, TextModel.SingleFieldTextModel singleFieldTextModel3, TextModel.BundleTextModel bundleTextModel, Resources resources) throws Resources.NotFoundException {
        String text;
        String text2;
        String text3;
        String text4;
        List listListOf;
        List listBuild;
        if (singleFieldTextModel == null || (text = singleFieldTextModel.getText()) == null) {
            text = "";
        }
        if (singleFieldTextModel2 == null || (text2 = singleFieldTextModel2.getText()) == null) {
            text2 = "";
        }
        if (singleFieldTextModel3 == null || (text3 = singleFieldTextModel3.getText()) == null) {
            text3 = "";
        }
        if (bundleTextModel == null || (text4 = bundleTextModel.getText()) == null) {
            text4 = "";
        }
        String string = resources.getString(R.string.notification_rules_full_text, text, text2, text3, text4);
        List<TextModel> listListOfNotNull = CollectionsKt__CollectionsKt.listOfNotNull((Object[]) new TextModel[]{singleFieldTextModel, singleFieldTextModel2, singleFieldTextModel3, bundleTextModel});
        List listCreateListBuilder = CollectionsKt__CollectionsJVMKt.createListBuilder();
        int length = 0;
        for (TextModel textModel : listListOfNotNull) {
            int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) string, textModel.getText(), length, false, 4);
            if (iIndexOf$default < 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("Check failed.");
                return null;
            }
            listCreateListBuilder.add(new TextChunk.BasicText(StringsKt__StringsKt.substring(string, RangesKt___RangesKt.until(length, iIndexOf$default))));
            if (textModel instanceof TextModel.SingleFieldTextModel) {
                TextModel.SingleFieldTextModel singleFieldTextModel4 = (TextModel.SingleFieldTextModel) textModel;
                if (singleFieldTextModel4.getValueFieldRange() == null) {
                    listBuild = CollectionsKt__CollectionsJVMKt.listOf(new TextChunk.BasicText(singleFieldTextModel4.getText()));
                } else {
                    List listCreateListBuilder2 = CollectionsKt__CollectionsJVMKt.createListBuilder();
                    listCreateListBuilder2.add(new TextChunk.BasicText(StringsKt__StringsKt.substring(singleFieldTextModel4.getText(), RangesKt___RangesKt.until(0, singleFieldTextModel4.getValueFieldRange().getFirst()))));
                    if (singleFieldTextModel4.getFirstItem() != null && singleFieldTextModel4.getFirstItemIconId() != null) {
                        listCreateListBuilder2.add(new TextChunk.Icon(singleFieldTextModel4.getFirstItem(), singleFieldTextModel4.getFirstItemIconId()));
                    }
                    if (singleFieldTextModel4.getOnClick() != null) {
                        listCreateListBuilder2.add(new TextChunk.ClickableText(StringsKt__StringsKt.substring(singleFieldTextModel4.getText(), singleFieldTextModel4.getValueFieldRange()), singleFieldTextModel4.getOnClick(), singleFieldTextModel4.isAmbiguous));
                    } else {
                        listCreateListBuilder2.add(new TextChunk.FieldValueText(StringsKt__StringsKt.substring(singleFieldTextModel4.getText(), singleFieldTextModel4.getValueFieldRange())));
                    }
                    listCreateListBuilder2.add(new TextChunk.BasicText(singleFieldTextModel4.getText().substring(singleFieldTextModel4.getValueFieldRange().getLast() + 1)));
                    List listBuild2 = CollectionsKt__CollectionsJVMKt.build(listCreateListBuilder2);
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : listBuild2) {
                        if (!Intrinsics.areEqual((TextChunk) obj, new TextChunk.BasicText(""))) {
                            arrayList.add(obj);
                        }
                    }
                    listBuild = arrayList;
                }
            } else {
                if (!(textModel instanceof TextModel.BundleTextModel)) {
                    LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                    return null;
                }
                TextModel.BundleTextModel bundleTextModel2 = (TextModel.BundleTextModel) textModel;
                if (bundleTextModel2.getNameRange() == null && bundleTextModel2.getEmojiRange() == null) {
                    listBuild = CollectionsKt__CollectionsJVMKt.listOf(new TextChunk.BasicText(bundleTextModel2.getText()));
                } else if (bundleTextModel2.getNameRange() != null && bundleTextModel2.getEmojiRange() == null) {
                    List listCreateListBuilder3 = CollectionsKt__CollectionsJVMKt.createListBuilder();
                    listCreateListBuilder3.add(new TextChunk.BasicText(StringsKt__StringsKt.substring(bundleTextModel2.getText(), RangesKt___RangesKt.until(0, bundleTextModel2.getNameRange().getFirst()))));
                    listCreateListBuilder3.add(new TextChunk.FieldValueText(StringsKt__StringsKt.substring(bundleTextModel2.getText(), bundleTextModel2.getNameRange())));
                    listCreateListBuilder3.add(new TextChunk.BasicText(bundleTextModel2.getText().substring(bundleTextModel2.getNameRange().getLast() + 1)));
                    listBuild = CollectionsKt__CollectionsJVMKt.build(listCreateListBuilder3);
                } else if (bundleTextModel2.getEmojiRange() == null || bundleTextModel2.getNameRange() != null) {
                    IntRange nameRange = bundleTextModel2.getNameRange();
                    nameRange.getClass();
                    int first = nameRange.getFirst();
                    IntRange emojiRange = bundleTextModel2.getEmojiRange();
                    emojiRange.getClass();
                    if (first < emojiRange.getFirst()) {
                        if (bundleTextModel2.getNameRange().getLast() >= bundleTextModel2.getEmojiRange().getFirst()) {
                            Path$$ExternalSyntheticBUOutline0.m$1("Check failed.");
                            return null;
                        }
                        listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new IntRange[]{bundleTextModel2.getNameRange(), bundleTextModel2.getEmojiRange()});
                    } else {
                        if (bundleTextModel2.getEmojiRange().getLast() >= bundleTextModel2.getNameRange().getFirst()) {
                            Path$$ExternalSyntheticBUOutline0.m$1("Check failed.");
                            return null;
                        }
                        listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new IntRange[]{bundleTextModel2.getEmojiRange(), bundleTextModel2.getNameRange()});
                    }
                    List listCreateListBuilder4 = CollectionsKt__CollectionsJVMKt.createListBuilder();
                    listCreateListBuilder4.add(new TextChunk.BasicText(StringsKt__StringsKt.substring(bundleTextModel2.getText(), RangesKt___RangesKt.until(0, ((IntRange) listListOf.get(0)).getFirst()))));
                    listCreateListBuilder4.add(new TextChunk.FieldValueText(StringsKt__StringsKt.substring(bundleTextModel2.getText(), (IntRange) listListOf.get(0))));
                    listCreateListBuilder4.add(new TextChunk.BasicText(StringsKt__StringsKt.substring(bundleTextModel2.getText(), RangesKt___RangesKt.until(((IntRange) listListOf.get(0)).getLast() + 1, ((IntRange) listListOf.get(1)).getFirst()))));
                    listCreateListBuilder4.add(new TextChunk.FieldValueText(StringsKt__StringsKt.substring(bundleTextModel2.getText(), (IntRange) listListOf.get(1))));
                    listCreateListBuilder4.add(new TextChunk.BasicText(bundleTextModel2.getText().substring(((IntRange) listListOf.get(1)).getLast() + 1)));
                    listBuild = CollectionsKt__CollectionsJVMKt.build(listCreateListBuilder4);
                } else {
                    List listCreateListBuilder5 = CollectionsKt__CollectionsJVMKt.createListBuilder();
                    listCreateListBuilder5.add(new TextChunk.BasicText(StringsKt__StringsKt.substring(bundleTextModel2.getText(), RangesKt___RangesKt.until(0, bundleTextModel2.getEmojiRange().getFirst()))));
                    listCreateListBuilder5.add(new TextChunk.FieldValueText(StringsKt__StringsKt.substring(bundleTextModel2.getText(), bundleTextModel2.getEmojiRange())));
                    listCreateListBuilder5.add(new TextChunk.BasicText(bundleTextModel2.getText().substring(bundleTextModel2.getEmojiRange().getLast() + 1)));
                    listBuild = CollectionsKt__CollectionsJVMKt.build(listCreateListBuilder5);
                }
            }
            listCreateListBuilder.addAll(listBuild);
            length = textModel.getText().length() + iIndexOf$default;
        }
        listCreateListBuilder.add(new TextChunk.BasicText(string.substring(length)));
        List listBuild3 = CollectionsKt__CollectionsJVMKt.build(listCreateListBuilder);
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : listBuild3) {
            if (!Intrinsics.areEqual((TextChunk) obj2, new TextChunk.BasicText(""))) {
                arrayList2.add(obj2);
            }
        }
        return new RuleDisplayModel(arrayList2);
    }
}
