package com.coui.appcompat.card;

import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class BaseDisplayInfo {
    public int animHeight;
    public int animWidth;
    public int selectedIndex;
    private CharSequence summary;
    private CharSequence title;
    private final List<String> choices = new ArrayList();
    private final List<String> animTitles = new ArrayList();

    public BaseDisplayInfo(CharSequence charSequence, CharSequence charSequence2) {
        this.title = charSequence;
        this.summary = charSequence2;
    }

    public final int getAnimHeight() {
        return this.animHeight;
    }

    public final List<String> getAnimTitles() {
        return this.animTitles;
    }

    public final int getAnimWidth() {
        return this.animWidth;
    }

    public final List<String> getChoices() {
        return this.choices;
    }

    public final int getSelectedIndex() {
        return this.selectedIndex;
    }

    public final CharSequence getSummary() {
        return this.summary;
    }

    public final CharSequence getTitle() {
        return this.title;
    }

    public final void setAnimHeight(int i) {
        this.animHeight = i;
    }

    public final void setAnimWidth(int i) {
        this.animWidth = i;
    }

    public final void setChoices(String[] strArr) {
        this.choices.clear();
        CollectionsKt__MutableCollectionsKt.addAll(this.choices, strArr);
    }

    public final void setSelectedChoice(int i) {
        this.selectedIndex = i;
    }

    public final void setSelectedIndex(int i) {
        this.selectedIndex = i;
    }

    public final void setSummary(CharSequence charSequence) {
        this.summary = charSequence;
    }

    public final void setTitle(CharSequence charSequence) {
        this.title = charSequence;
    }
}
