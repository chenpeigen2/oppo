package com.oplus.systemui.statusbar.seeding.anim;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.Property;
import android.view.View;
import com.coui.appcompat.animation.COUIMoveEaseInterpolator;
import com.oplus.util.OplusPlatformLevelUtils;
import java.util.ArrayList;
import java.util.List;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class StatusBarCoordAnimator {
    private static final Companion Companion = new Companion();
    private static final String TAG = "StatusBarCoordAnimator";
    private final Context context;
    private final List<View> hiddenIconList;
    private final IStatusBarViewProvider statusBar;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    public StatusBarCoordAnimator(Context context, IStatusBarViewProvider iStatusBarViewProvider) {
        this.context = context;
        this.statusBar = iStatusBarViewProvider;
        OplusPlatformLevelUtils.getInstance(context).getPlatformAnimationLevel();
        this.hiddenIconList = new ArrayList();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Animator coordAnimator(Pair pair, List list) {
        ArrayList arrayList;
        int i;
        float fPow;
        list.size();
        ArrayList arrayList2 = new ArrayList();
        boolean zIsLayoutRtl = this.statusBar.getStatusBarContent().isLayoutRtl();
        IStatusBarViewProvider iStatusBarViewProvider = this.statusBar;
        List listListOf = CollectionsKt__CollectionsJVMKt.listOf(zIsLayoutRtl ? iStatusBarViewProvider.getEndAreaContent() : iStatusBarViewProvider.getStartAreaContent());
        IStatusBarViewProvider iStatusBarViewProvider2 = this.statusBar;
        List listListOf2 = CollectionsKt__CollectionsJVMKt.listOf(zIsLayoutRtl ? iStatusBarViewProvider2.getStartAreaContent() : iStatusBarViewProvider2.getEndAreaContent());
        float fMin = Math.min(1.0f * this.context.getResources().getDisplayMetrics().density * Math.max(listListOf.size(), listListOf2.size()), 12.0f);
        int size = listListOf.size();
        ArrayList arrayList3 = new ArrayList(size);
        int i2 = 0;
        while (i2 < size) {
            i2++;
            arrayList3.add(Float.valueOf((i2 * fMin) / listListOf.size()));
        }
        int size2 = listListOf2.size();
        ArrayList arrayList4 = new ArrayList(size2);
        for (int i3 = 0; i3 < size2; i3++) {
            arrayList4.add(Float.valueOf(((listListOf2.size() - i3) * fMin) / listListOf2.size()));
        }
        int size3 = listListOf2.size() + listListOf.size();
        ArrayList arrayList5 = new ArrayList(size3);
        int i4 = 0;
        while (i4 < size3) {
            boolean z = i4 < listListOf.size();
            View view = (View) (z ? listListOf.get(i4) : listListOf2.get(i4 - listListOf.size()));
            float fFloatValue = ((Number) (z ? arrayList3.get(i4) : arrayList4.get(i4 - listListOf.size()))).floatValue();
            Direction direction = (Direction) (z ? pair.getFirst() : pair.getSecond());
            boolean z2 = view instanceof CoordAnimIcon;
            float transXForCoord = z2 ? ((CoordAnimIcon) view).getTransXForCoord() : view.getTranslationX();
            List list2 = list;
            ArrayList arrayList6 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
            int i5 = 0;
            for (Object obj : list2) {
                int i6 = i5 + 1;
                if (i5 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                    throw null;
                }
                List list3 = listListOf2;
                List list4 = listListOf;
                long jLongValue = ((Number) obj).longValue();
                int i7 = size3;
                int value = direction.getValue() * (i5 % 2 == 0 ? 1 : -1);
                ArrayList arrayList7 = arrayList3;
                if (i5 == list.size() - 1) {
                    arrayList = arrayList4;
                    i = i4;
                    fPow = 0.0f;
                } else {
                    arrayList = arrayList4;
                    i = i4;
                    fPow = ((float) Math.pow(0.3333333432674408d, i5)) * value * fFloatValue;
                }
                float translationX = (z2 ? 0.0f : view.getTranslationX()) + fPow;
                COUIMoveEaseInterpolator cOUIMoveEaseInterpolator = new COUIMoveEaseInterpolator();
                ObjectAnimator objectAnimatorOfFloat = z2 ? ObjectAnimator.ofFloat(view, CoordAnimIcon.Companion.getTRANS_X_FOR_COORD(), transXForCoord, translationX) : ObjectAnimator.ofFloat(view, (Property<View, Float>) View.TRANSLATION_X, transXForCoord, translationX);
                objectAnimatorOfFloat.setDuration(jLongValue);
                objectAnimatorOfFloat.setInterpolator(cOUIMoveEaseInterpolator);
                arrayList6.add(objectAnimatorOfFloat);
                transXForCoord = translationX;
                i5 = i6;
                listListOf = list4;
                listListOf2 = list3;
                arrayList3 = arrayList7;
                size3 = i7;
                arrayList4 = arrayList;
                i4 = i;
            }
            List list5 = listListOf2;
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playSequentially(arrayList6);
            arrayList5.add(animatorSet);
            i4++;
            listListOf2 = list5;
        }
        arrayList2.addAll(arrayList5);
        AnimatorSet animatorSet2 = new AnimatorSet();
        animatorSet2.playTogether(arrayList2);
        return animatorSet2;
    }

    public final Animator createFromAnimationData(StatusBarAnimationData statusBarAnimationData) {
        int iOrdinal = statusBarAnimationData.getType().ordinal();
        if (iOrdinal == 0) {
            return shrinkIn(3.0f, statusBarAnimationData.getDurations()[0], statusBarAnimationData.getDurations()[1], Intervals.INSTANCE.getZERO());
        }
        if (iOrdinal == 1) {
            return expandOut(3.0f, statusBarAnimationData.getDurations()[0], statusBarAnimationData.getDurations()[1], Intervals.INSTANCE.getZERO());
        }
        if (iOrdinal == 2) {
            return shrinkInExpandOut(3.0f, statusBarAnimationData.getDurations()[0], statusBarAnimationData.getDurations()[1], statusBarAnimationData.getDurations()[2], Intervals.INSTANCE.getZERO());
        }
        if (iOrdinal == 3) {
            return moveLeft(3.0f, statusBarAnimationData.getDurations()[0], statusBarAnimationData.getDurations()[1], Intervals.INSTANCE.getZERO());
        }
        if (iOrdinal == 4) {
            return moveRight(3.0f, statusBarAnimationData.getDurations()[0], statusBarAnimationData.getDurations()[1], Intervals.INSTANCE.getZERO());
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
        return null;
    }

    public final Animator expandOut(float f, long j, long j2, Interval interval) {
        return coordAnimator(new Pair(Direction.BACKWARD, Direction.FORWARD), CollectionsKt__CollectionsKt.listOf((Object[]) new Long[]{Long.valueOf(j), Long.valueOf(j2)}));
    }

    public final Animator moveLeft(float f, long j, long j2, Interval interval) {
        List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new Long[]{Long.valueOf(j), Long.valueOf(j2)});
        Direction direction = Direction.BACKWARD;
        return coordAnimator(new Pair(direction, direction), listListOf);
    }

    public final Animator moveRight(float f, long j, long j2, Interval interval) {
        List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new Long[]{Long.valueOf(j), Long.valueOf(j2)});
        Direction direction = Direction.FORWARD;
        return coordAnimator(new Pair(direction, direction), listListOf);
    }

    public final Animator shrinkIn(float f, long j, long j2, Interval interval) {
        return coordAnimator(new Pair(Direction.FORWARD, Direction.BACKWARD), CollectionsKt__CollectionsKt.listOf((Object[]) new Long[]{Long.valueOf(j), Long.valueOf(j2)}));
    }

    public final Animator shrinkInExpandOut(float f, long j, long j2, long j3, Interval interval) {
        return coordAnimator(new Pair(Direction.FORWARD, Direction.BACKWARD), CollectionsKt__CollectionsKt.listOf((Object[]) new Long[]{Long.valueOf(j), Long.valueOf(j2), Long.valueOf(j3)}));
    }
}
