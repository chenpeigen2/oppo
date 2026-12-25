package com.android.wm.shell.windowdecor.common;

import android.app.ActivityManager;
import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.Region;
import android.view.InsetsBoundingRect;
import com.android.wm.shell.windowdecor.caption.OccludingElement;
import com.android.wm.shell.windowdecor.extension.ContextKt;
import com.android.wm.shell.windowdecor.extension.TaskInfoKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class CaptionRegionHelper {
    public static final CaptionRegionHelper INSTANCE = new CaptionRegionHelper();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[OccludingElement.Alignment.values().length];
            try {
                iArr[OccludingElement.Alignment.START.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[OccludingElement.Alignment.END.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private CaptionRegionHelper() {
    }

    private final Rect calculateBoundingRectLocal(OccludingElement occludingElement, Rect rect, Context context) {
        boolean zIsRtl = ContextKt.isRtl(context);
        int i = WhenMappings.$EnumSwitchMapping$0[occludingElement.getAlignment().ordinal()];
        if (i == 1) {
            return zIsRtl ? new Rect(rect.width() - occludingElement.getWidth(), 0, rect.width(), rect.height()) : new Rect(0, 0, occludingElement.getWidth(), rect.height());
        }
        if (i == 2) {
            return zIsRtl ? new Rect(0, 0, occludingElement.getWidth(), rect.height()) : new Rect(rect.width() - occludingElement.getWidth(), 0, rect.width(), rect.height());
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
        return null;
    }

    public static final List<Rect> calculateBoundingRectsInsets(Context context, Rect rect, List<OccludingElement> list) {
        ArrayList arrayList = new ArrayList();
        Iterator<OccludingElement> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(INSTANCE.calculateBoundingRectLocal(it.next(), rect, context));
        }
        return arrayList;
    }

    private final Region calculateBoundingRectsRegion(List<OccludingElement> list, Context context, Rect rect) {
        Region regionObtain = Region.obtain();
        if (list.isEmpty()) {
            regionObtain.set(rect);
            return regionObtain;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            Rect rectCalculateBoundingRectLocal = INSTANCE.calculateBoundingRectLocal((OccludingElement) it.next(), rect, context);
            rectCalculateBoundingRectLocal.offset(rect.left, rect.top);
            regionObtain.union(rectCalculateBoundingRectLocal);
        }
        return regionObtain;
    }

    public static final Region calculateCustomizableRegion(Context context, ActivityManager.RunningTaskInfo runningTaskInfo, List<OccludingElement> list, Rect rect) {
        if (!TaskInfoKt.isTransparentCaptionBarAppearance(runningTaskInfo)) {
            return Region.obtain();
        }
        Point point = runningTaskInfo.positionInParent;
        CaptionRegionHelper captionRegionHelper = INSTANCE;
        point.getClass();
        Rect rectLocalCaptionBoundsToDisplay = captionRegionHelper.localCaptionBoundsToDisplay(rect, point);
        return captionRegionHelper.calculateCustomizableRegion(rectLocalCaptionBoundsToDisplay, captionRegionHelper.calculateBoundingRectsRegion(list, context, rectLocalCaptionBoundsToDisplay));
    }

    private final Region calculateCustomizedRegion(Region region, Region region2) {
        Region regionObtain = Region.obtain();
        regionObtain.set(region);
        regionObtain.op(region2, Region.Op.INTERSECT);
        return regionObtain;
    }

    private final InsetsBoundingRect calculateInsetsBoundingRectLocal(OccludingElement occludingElement, Rect rect, Context context) {
        return new InsetsBoundingRect(ContextKt.isRtl(context) ^ (occludingElement.getAlignment() == OccludingElement.Alignment.START) ? 1 : 4, 0, 0, occludingElement.getWidth(), rect.height());
    }

    public static final List<InsetsBoundingRect> calculateInsetsBoundingRectsInsets(Context context, Rect rect, List<OccludingElement> list) {
        ArrayList arrayList = new ArrayList();
        Iterator<OccludingElement> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(INSTANCE.calculateInsetsBoundingRectLocal(it.next(), rect, context));
        }
        return arrayList;
    }

    public static final Region calculateLimitedTouchableRegion(Context context, ActivityManager.RunningTaskInfo runningTaskInfo, Region region, List<OccludingElement> list, Rect rect) {
        if (!TaskInfoKt.isTransparentCaptionBarAppearance(runningTaskInfo)) {
            return null;
        }
        Point point = runningTaskInfo.positionInParent;
        CaptionRegionHelper captionRegionHelper = INSTANCE;
        point.getClass();
        Rect rectLocalCaptionBoundsToDisplay = captionRegionHelper.localCaptionBoundsToDisplay(rect, point);
        Region regionCalculateBoundingRectsRegion = captionRegionHelper.calculateBoundingRectsRegion(list, context, rectLocalCaptionBoundsToDisplay);
        Region regionCalculateCustomizableRegion = captionRegionHelper.calculateCustomizableRegion(rectLocalCaptionBoundsToDisplay, regionCalculateBoundingRectsRegion);
        Region regionCalculateCustomizedRegion = captionRegionHelper.calculateCustomizedRegion(regionCalculateCustomizableRegion, region);
        Region regionObtain = Region.obtain();
        regionObtain.set(rectLocalCaptionBoundsToDisplay);
        regionObtain.op(regionCalculateCustomizedRegion, Region.Op.DIFFERENCE);
        regionObtain.translate(-point.x, -point.y);
        regionCalculateBoundingRectsRegion.recycle();
        regionCalculateCustomizableRegion.recycle();
        regionCalculateCustomizedRegion.recycle();
        return regionObtain;
    }

    private final Rect localCaptionBoundsToDisplay(Rect rect, Point point) {
        Rect rect2 = new Rect(rect);
        rect2.offsetTo(point.x, point.y);
        return rect2;
    }

    private final Region calculateCustomizableRegion(Rect rect, Region region) {
        Region regionObtain = Region.obtain();
        regionObtain.set(rect);
        regionObtain.op(region, Region.Op.DIFFERENCE);
        return regionObtain;
    }
}
