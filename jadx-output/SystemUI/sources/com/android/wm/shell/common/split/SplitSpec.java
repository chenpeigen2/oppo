package com.android.wm.shell.common.split;

import android.graphics.Rect;
import android.graphics.RectF;
import android.util.Log;
import com.android.wm.shell.shared.split.SplitScreenConstants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class SplitSpec {
    private static final boolean DEBUG = false;
    public static final float MIDDLE_RATIO = 0.5f;
    public static final float OFFSCREEN_ASYMMETRIC_RATIO = 0.1f;
    public static final float ONSCREEN_ONLY_ASYMMETRIC_RATIO = 0.33f;
    private static final String TAG = "SplitSpec";
    private final Rect mDisplayBounds;
    private final float mHalfDiv;
    private final boolean mIsLeftRightSplit;
    private final Map<Integer, List<RectF>> mLayouts = new HashMap();
    private final RectF mUsableArea;
    public static final List<Integer> ONE_TARGET = List.of(1);
    public static final List<Integer> ONE_TARGET_MINIMIZED = List.of(13);
    public static final List<Integer> THREE_TARGETS_ONSCREEN = List.of(0, 1, 2);
    public static final List<Integer> THREE_TARGETS_OFFSCREEN = List.of(4, 1, 3);
    public static final List<Integer> FIVE_TARGETS = List.of(4, 0, 1, 2, 3);
    public static final List<Integer> DISMISS_TARGETS = List.of(11, 12);

    public SplitSpec(Rect rect, int i, boolean z, Rect rect2) {
        this.mIsLeftRightSplit = z;
        this.mDisplayBounds = new Rect(rect);
        RectF rectF = new RectF(rect);
        this.mUsableArea = rectF;
        float f = rectF.left + rect2.left;
        rectF.left = f;
        float f2 = rectF.top + rect2.top;
        rectF.top = f2;
        float f3 = rectF.right - rect2.right;
        rectF.right = f3;
        float f4 = rectF.bottom - rect2.bottom;
        rectF.bottom = f4;
        this.mHalfDiv = i / 2.0f;
        f = z ? f : f2;
        f3 = z ? f3 : f4;
        float f5 = f3 - f;
        float f6 = 0.1f * f5;
        float f7 = f + f6;
        createAppLayout(4, f7);
        float f8 = 0.33f * f5;
        float f9 = f + f8;
        createAppLayout(0, f9);
        createAppLayout(1, (0.5f * f5) + f);
        createAppLayout(2, (0.66999996f * f5) + f);
        float f10 = f5 * 0.9f;
        createAppLayout(3, f + f10);
        float f11 = f10 / 2.0f;
        createAppLayout(7, f7, f3 - f11);
        createAppLayout(5, f9, f3 - f8);
        createAppLayout(6, f + f11, f3 - f6);
    }

    private void createAppLayout(@SplitScreenConstants.SplitScreenState int i, float f, float f2) {
        ArrayList arrayList = new ArrayList();
        RectF rectF = new RectF(this.mUsableArea);
        RectF rectF2 = new RectF(this.mUsableArea);
        RectF rectF3 = new RectF(this.mUsableArea);
        boolean z = this.mIsLeftRightSplit;
        float f3 = this.mHalfDiv;
        if (z) {
            rectF.right = f - f3;
            rectF2.left = f + f3;
            rectF2.right = f2 - f3;
            rectF3.left = f2 + f3;
        } else {
            rectF.right = f - f3;
            rectF2.left = f + f3;
            rectF3.right = f2 - f3;
            rectF3.left = f2 + f3;
        }
        arrayList.add(rectF);
        arrayList.add(rectF2);
        arrayList.add(rectF3);
        this.mLayouts.put(Integer.valueOf(i), arrayList);
    }

    private void dump() {
        this.mLayouts.forEach(new SplitSpec$$ExternalSyntheticLambda1());
    }

    public static List<Integer> getSnapTargetLayout(int i, boolean z, boolean z2) {
        if (i == 0 || i == 1) {
            return z2 ? THREE_TARGETS_ONSCREEN : ONE_TARGET;
        }
        if (i == 2) {
            return ONE_TARGET;
        }
        if (i == 3) {
            return ONE_TARGET_MINIMIZED;
        }
        if (i == 5) {
            return z ? FIVE_TARGETS : THREE_TARGETS_ONSCREEN;
        }
        Path$$ExternalSyntheticBUOutline0.m$1("unrecognized snap mode");
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$dump$0(RectF rectF) {
        Log.d(TAG, " - " + rectF.toShortString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$dump$1(Integer num, List list) {
        Log.d(TAG, com.android.wm.shell.shared.split.SplitScreenConstants.stateToString(num.intValue()));
        list.forEach(new SplitSpec$$ExternalSyntheticLambda0());
    }

    public List<RectF> getSpec(@SplitScreenConstants.SplitScreenState int i) {
        return this.mLayouts.get(Integer.valueOf(i));
    }

    public boolean isOffscreen(Rect rect) {
        return !this.mDisplayBounds.contains(rect);
    }

    private void createAppLayout(@SplitScreenConstants.SplitScreenState int i, float f) {
        ArrayList arrayList = new ArrayList();
        RectF rectF = new RectF(this.mUsableArea);
        RectF rectF2 = new RectF(this.mUsableArea);
        boolean z = this.mIsLeftRightSplit;
        float f2 = this.mHalfDiv;
        if (z) {
            rectF.right = f - f2;
            rectF2.left = f + f2;
        } else {
            rectF.top = f - f2;
            rectF2.bottom = f + f2;
        }
        arrayList.add(rectF);
        arrayList.add(rectF2);
        this.mLayouts.put(Integer.valueOf(i), arrayList);
    }
}
