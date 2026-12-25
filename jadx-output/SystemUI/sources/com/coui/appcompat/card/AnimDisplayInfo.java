package com.coui.appcompat.card;

import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class AnimDisplayInfo extends BaseDisplayInfo {
    private final List<String> animAssets;
    private final List<Integer> animResources;

    public AnimDisplayInfo(Integer[] numArr, String[] strArr) {
        this("", "");
        this.animResources.clear();
        CollectionsKt__MutableCollectionsKt.addAll(this.animResources, numArr);
        getAnimTitles().clear();
        CollectionsKt__MutableCollectionsKt.addAll(getAnimTitles(), strArr);
    }

    public final List<String> getAnimAssets() {
        return this.animAssets;
    }

    public final List<Integer> getAnimResources() {
        return this.animResources;
    }

    public AnimDisplayInfo(Integer[] numArr, String[] strArr, int i) {
        this("", "");
        this.animResources.clear();
        CollectionsKt__MutableCollectionsKt.addAll(this.animResources, numArr);
        setChoices(strArr);
        setSelectedIndex(i);
    }

    public AnimDisplayInfo(Integer[] numArr, CharSequence charSequence, CharSequence charSequence2) {
        this(charSequence, charSequence2);
        this.animResources.clear();
        CollectionsKt__MutableCollectionsKt.addAll(this.animResources, numArr);
    }

    public AnimDisplayInfo(CharSequence charSequence, CharSequence charSequence2) {
        super(charSequence, charSequence2);
        this.animResources = new ArrayList();
        this.animAssets = new ArrayList();
    }

    public AnimDisplayInfo(String[] strArr, String[] strArr2) {
        this("", "");
        this.animAssets.clear();
        CollectionsKt__MutableCollectionsKt.addAll(this.animAssets, strArr);
        getAnimTitles().clear();
        CollectionsKt__MutableCollectionsKt.addAll(getAnimTitles(), strArr2);
    }

    public AnimDisplayInfo(String[] strArr, CharSequence charSequence, CharSequence charSequence2) {
        this(charSequence, charSequence2);
        this.animAssets.clear();
        CollectionsKt__MutableCollectionsKt.addAll(this.animAssets, strArr);
    }

    public AnimDisplayInfo(String[] strArr, String[] strArr2, int i) {
        this("", "");
        this.animAssets.clear();
        CollectionsKt__MutableCollectionsKt.addAll(this.animAssets, strArr);
        setChoices(strArr2);
        setSelectedIndex(i);
    }
}
