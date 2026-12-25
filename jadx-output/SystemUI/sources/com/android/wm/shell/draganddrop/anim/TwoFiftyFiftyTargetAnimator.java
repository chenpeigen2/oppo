package com.android.wm.shell.draganddrop.anim;

import android.content.res.Resources;
import android.graphics.Insets;
import android.graphics.Rect;
import com.android.wm.shell.R;
import com.android.wm.shell.common.DisplayLayout;
import com.android.wm.shell.draganddrop.SplitDragPolicy;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class TwoFiftyFiftyTargetAnimator implements DropTargetAnimSupplier {
    @Override // com.android.wm.shell.draganddrop.anim.DropTargetAnimSupplier
    public Pair<List<SplitDragPolicy.Target>, List<List<HoverAnimProps>>> getTargets(DisplayLayout displayLayout, Insets insets, boolean z, Resources resources) {
        ArrayList arrayList = new ArrayList();
        int iWidth = displayLayout.width();
        int iHeight = displayLayout.height();
        int i = insets.left;
        int i2 = (iWidth - i) - insets.right;
        int i3 = insets.top;
        Rect rect = new Rect(i, i3, i2 + i, ((iHeight - i3) - insets.bottom) + i3);
        Rect rect2 = new Rect(rect);
        float dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.split_divider_bar_width);
        Rect rect3 = new Rect();
        rect3.set(rect);
        Rect rect4 = new Rect();
        rect4.set(rect);
        Rect rect5 = new Rect();
        rect5.set(rect);
        Rect rect6 = new Rect();
        rect6.set(rect);
        int i4 = (int) dimensionPixelSize;
        int i5 = i4 / 2;
        int iRound = Math.round(rect.width() * 0.1f);
        int iRound2 = Math.round(rect.width() * 0.45f);
        rect3.left = -iRound;
        rect3.right = 0;
        rect4.left = i4;
        int i6 = i4 + iRound2;
        rect4.right = i6;
        int i7 = i6 + i4;
        rect5.left = i7;
        rect5.right = i7 + iRound2;
        int i8 = rect2.right;
        rect6.left = i8;
        rect6.right = i8 + iRound;
        arrayList.add(new SplitDragPolicy.Target(1, new Rect(rect3.left, rect3.top, rect3.right + i5, rect3.bottom), rect3, 0));
        arrayList.add(new SplitDragPolicy.Target(1, new Rect(rect4.left - i5, rect4.top, rect4.right + i5, rect4.bottom), rect4, 1));
        arrayList.add(new SplitDragPolicy.Target(1, new Rect(rect5.left - i5, rect5.top, rect5.right, rect5.bottom), rect5, 2));
        arrayList.add(new SplitDragPolicy.Target(1, new Rect(rect6.left - i5, rect6.top, rect6.right, rect6.bottom), rect6, 3));
        float f = iRound2;
        float f2 = iRound;
        float f3 = f / f2;
        float f4 = f / 2.0f;
        float f5 = f2 / f;
        SplitDragPolicy.Target target = (SplitDragPolicy.Target) arrayList.get(2);
        float f6 = rect5.top;
        int i9 = rect.right;
        List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new HoverAnimProps[]{new HoverAnimProps((SplitDragPolicy.Target) arrayList.get(0), (f / f3) + dimensionPixelSize, rect3.top, f3, 1.0f, new Rect(0, 0, (int) (f + dimensionPixelSize), rect3.bottom)), new HoverAnimProps((SplitDragPolicy.Target) arrayList.get(1), f, rect4.top, 1.0f, 1.0f, new Rect(iRound2, 0, (int) (f + f), rect3.bottom)), new HoverAnimProps(target, rect5.left + f4, f6, f5, 1.0f, new Rect(i9 - iRound, 0, i9, rect3.bottom)), new HoverAnimProps((SplitDragPolicy.Target) arrayList.get(3), rect6.right, rect6.top, 1.0f, 1.0f, null)});
        float f7 = f2 + dimensionPixelSize;
        List listListOf2 = CollectionsKt__CollectionsKt.listOf((Object[]) new HoverAnimProps[]{new HoverAnimProps((SplitDragPolicy.Target) arrayList.get(0), 0.0f, rect3.top, 1.0f, 1.0f, new Rect(0, 0, (int) (rect3.width() + dimensionPixelSize), rect3.bottom)), new HoverAnimProps((SplitDragPolicy.Target) arrayList.get(1), f7, rect4.top, 1.0f, 1.0f, new Rect((int) f7, 0, (int) (f7 + f), rect3.bottom)), new HoverAnimProps((SplitDragPolicy.Target) arrayList.get(2), rect3.width() + rect5.left, rect5.top, 1.0f, 1.0f, new Rect(rect3.width() + rect5.left, 0, rect3.width() + rect5.left + iRound2, rect3.bottom)), new HoverAnimProps((SplitDragPolicy.Target) arrayList.get(3), rect6.right, rect6.top, 1.0f, 1.0f, null)});
        HoverAnimProps hoverAnimProps = new HoverAnimProps((SplitDragPolicy.Target) arrayList.get(0), rect3.left, rect3.top, 1.0f, 1.0f, null);
        float f8 = rect4.left;
        SplitDragPolicy.Target target2 = (SplitDragPolicy.Target) arrayList.get(1);
        float f9 = rect4.top;
        int i10 = rect4.left;
        List listListOf3 = CollectionsKt__CollectionsKt.listOf((Object[]) new HoverAnimProps[]{hoverAnimProps, new HoverAnimProps(target2, f8, f9, 1.0f, 1.0f, new Rect(i10, 0, i10 + iRound2, rect3.bottom)), new HoverAnimProps((SplitDragPolicy.Target) arrayList.get(2), rect5.left, rect5.top, 1.0f, 1.0f, new Rect((int) (rect4.right + dimensionPixelSize), 0, rect5.left + iRound2, rect3.bottom)), new HoverAnimProps((SplitDragPolicy.Target) arrayList.get(3), rect6.left - rect6.width(), rect6.top, 1.0f, 1.0f, new Rect(rect5.right, 0, rect.right, rect3.bottom))});
        HoverAnimProps hoverAnimProps2 = new HoverAnimProps((SplitDragPolicy.Target) arrayList.get(0), rect3.left, rect3.top, 1.0f, 1.0f, null);
        HoverAnimProps hoverAnimProps3 = new HoverAnimProps((SplitDragPolicy.Target) arrayList.get(1), 0.0f - (f / (1.0f / f5)), rect4.top, f5, 1.0f, new Rect(0, 0, iRound, rect3.bottom));
        HoverAnimProps hoverAnimProps4 = new HoverAnimProps((SplitDragPolicy.Target) arrayList.get(2), f7, rect5.top, 1.0f, 1.0f, new Rect(iRound, 0, (int) (iRound + iRound2 + dimensionPixelSize), rect3.bottom));
        float f10 = rect5.right - f4;
        SplitDragPolicy.Target target3 = (SplitDragPolicy.Target) arrayList.get(3);
        float f11 = rect6.top;
        int i11 = rect.right;
        return new Pair<>(arrayList, CollectionsKt__CollectionsKt.listOf((Object[]) new List[]{listListOf, listListOf2, listListOf3, CollectionsKt__CollectionsKt.listOf((Object[]) new HoverAnimProps[]{hoverAnimProps2, hoverAnimProps3, hoverAnimProps4, new HoverAnimProps(target3, f10, f11, f3, 1.0f, new Rect(i11 - iRound2, 0, i11, rect3.bottom))})}));
    }
}
