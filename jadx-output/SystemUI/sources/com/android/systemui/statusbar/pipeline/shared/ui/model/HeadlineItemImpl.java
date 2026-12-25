package com.android.systemui.statusbar.pipeline.shared.ui.model;

import androidx.car.app.hardware.common.CarZone$$ExternalSyntheticOutline0;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import com.android.systemui.headline.ui.viewmodel.HeadlineItem;
import com.android.systemui.headline.ui.viewmodel.HeadlineItemContent;
import com.android.systemui.headline.ui.viewmodel.HeadlineItemKey;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class HeadlineItemImpl implements HeadlineItem {
    private final List<HeadlineItemContent> endContents;
    private final Object key;
    private final List<HeadlineItemContent> startContents;

    public HeadlineItemImpl(Object obj, List list, List list2) {
        this.key = obj;
        this.startContents = list;
        this.endContents = list2;
    }

    /* renamed from: component1-ZHqxNPE, reason: not valid java name */
    public final Object m6844component1ZHqxNPE() {
        return this.key;
    }

    public final List<HeadlineItemContent> component2() {
        return this.startContents;
    }

    public final List<HeadlineItemContent> component3() {
        return this.endContents;
    }

    /* renamed from: copy-wyUvokQ, reason: not valid java name */
    public final HeadlineItemImpl m6845copywyUvokQ(Object obj, List<? extends HeadlineItemContent> list, List<? extends HeadlineItemContent> list2) {
        return new HeadlineItemImpl(obj, list, list2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HeadlineItemImpl)) {
            return false;
        }
        HeadlineItemImpl headlineItemImpl = (HeadlineItemImpl) obj;
        Object obj2 = this.key;
        Object obj3 = headlineItemImpl.key;
        HeadlineItemKey.Companion companion = HeadlineItemKey.Companion;
        return Intrinsics.areEqual(obj2, obj3) && Intrinsics.areEqual(this.startContents, headlineItemImpl.startContents) && Intrinsics.areEqual(this.endContents, headlineItemImpl.endContents);
    }

    @Override // com.android.systemui.headline.ui.viewmodel.HeadlineItem
    public List<HeadlineItemContent> getEndContents() {
        return this.endContents;
    }

    @Override // com.android.systemui.headline.ui.viewmodel.HeadlineItem
    /* renamed from: getKey-ZHqxNPE */
    public Object mo5799getKeyZHqxNPE() {
        return this.key;
    }

    @Override // com.android.systemui.headline.ui.viewmodel.HeadlineItem
    public List<HeadlineItemContent> getStartContents() {
        return this.startContents;
    }

    public final int hashCode() {
        Object obj = this.key;
        HeadlineItemKey.Companion companion = HeadlineItemKey.Companion;
        return this.endContents.hashCode() + PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(obj.hashCode() * 31, 31, this.startContents);
    }

    public String toString() {
        String strM5803toStringimpl = HeadlineItemKey.m5803toStringimpl(this.key);
        List<HeadlineItemContent> list = this.startContents;
        List<HeadlineItemContent> list2 = this.endContents;
        StringBuilder sb = new StringBuilder("HeadlineItemImpl(key=");
        sb.append(strM5803toStringimpl);
        sb.append(", startContents=");
        sb.append(list);
        sb.append(", endContents=");
        return CarZone$$ExternalSyntheticOutline0.m(sb, list2, ")");
    }
}
