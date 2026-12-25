package com.coui.appcompat.card;

import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class ImageDisplayInfo extends BaseDisplayInfo {
    private final Integer[] imageResources;

    public ImageDisplayInfo(Integer[] numArr, List<String> list) {
        this(numArr, "", "");
        getAnimTitles().clear();
        getAnimTitles().addAll(list);
    }

    public final Integer[] getImageResources() {
        return this.imageResources;
    }

    public ImageDisplayInfo(Integer[] numArr, String[] strArr) {
        this(numArr, "", "");
        setChoices(strArr);
    }

    public ImageDisplayInfo(Integer[] numArr, CharSequence charSequence, CharSequence charSequence2) {
        super(charSequence, charSequence2);
        this.imageResources = numArr;
    }
}
