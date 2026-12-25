package com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting;

import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import android.os.Trace;
import android.view.View;
import androidx.core.view.ViewKt$$ExternalSyntheticBUOutline0;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class ArcLayoutManager extends RecyclerView.LayoutManager {
    public KeyFrames mKeyFrames;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class KeyFrames {
        public final Path mPath;
        public float mPathLen;
        public final PosTan mTemp = new PosTan();
        public float[] mX;
        public float[] mY;

        public KeyFrames(Path path) {
            this.mPath = path;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class PosTan extends PointF {
        public int index;
    }

    private List<PosTan> getNeedLayoutItems() {
        ArrayList arrayList = new ArrayList();
        KeyFrames keyFrames = this.mKeyFrames;
        if (keyFrames != null) {
            int itemCount = getItemCount();
            if (itemCount > 5) {
                itemCount = 5;
            }
            Path path = keyFrames.mPath;
            if (path.isEmpty()) {
                ViewKt$$ExternalSyntheticBUOutline0.m("path is empty!");
                return null;
            }
            PathMeasure pathMeasure = new PathMeasure(path, false);
            keyFrames.mX = new float[0];
            keyFrames.mY = new float[0];
            do {
                keyFrames.mPathLen = pathMeasure.getLength();
                float[] fArr = new float[itemCount];
                float[] fArr2 = new float[itemCount];
                float[] fArr3 = new float[2];
                float[] fArr4 = new float[2];
                for (int i = 0; i < itemCount; i++) {
                    float f = keyFrames.mPathLen;
                    pathMeasure.getPosTan(itemCount == 1 ? f / 2.0f : itemCount == 2 ? (f / 4.0f) * ((i * 2) + 1) : (i * f) / (itemCount - 1), fArr3, fArr4);
                    fArr[i] = fArr3[0];
                    fArr2[i] = fArr3[1];
                }
                float[] fArr5 = keyFrames.mX;
                float[] fArr6 = new float[fArr5.length + itemCount];
                System.arraycopy(fArr5, 0, fArr6, 0, fArr5.length);
                System.arraycopy(fArr, 0, fArr6, keyFrames.mX.length, itemCount);
                keyFrames.mX = fArr6;
                float[] fArr7 = keyFrames.mY;
                float[] fArr8 = new float[fArr7.length + itemCount];
                System.arraycopy(fArr7, 0, fArr8, 0, fArr7.length);
                System.arraycopy(fArr2, 0, fArr8, keyFrames.mY.length, itemCount);
                keyFrames.mY = fArr8;
            } while (pathMeasure.nextContour());
            for (int i2 = 0; i2 < itemCount; i2++) {
                PosTan posTan = keyFrames.mTemp;
                posTan.set(keyFrames.mX[i2], keyFrames.mY[i2]);
                PosTan posTan2 = new PosTan(((PointF) posTan).x, ((PointF) posTan).y);
                posTan2.index = i2;
                arrayList.add(posTan2);
            }
        }
        return arrayList;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final boolean canScrollHorizontally() {
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final boolean canScrollVertically() {
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final RecyclerView.LayoutParams generateDefaultLayoutParams() {
        return new RecyclerView.LayoutParams(-2, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onLayoutChildren(RecyclerView.Recycler recycler, RecyclerView.State state) {
        Trace.traceBegin(8L, "ArcLayoutManager#onLayoutChildren");
        if (state.getItemCount() == 0) {
            removeAndRecycleAllViews(recycler);
            return;
        }
        detachAndScrapAttachedViews(recycler);
        List<PosTan> needLayoutItems = getNeedLayoutItems();
        if (needLayoutItems.isEmpty() || state.getItemCount() == 0) {
            removeAndRecycleAllViews(recycler);
            return;
        }
        for (PosTan posTan : needLayoutItems) {
            View viewForPosition = recycler.getViewForPosition(posTan.index);
            addView(viewForPosition);
            measureChild(viewForPosition, 0, 0);
            int decoratedMeasuredWidth = ((int) ((PointF) posTan).x) - (getDecoratedMeasuredWidth(viewForPosition) / 2);
            int decoratedMeasuredHeight = ((int) ((PointF) posTan).y) - (getDecoratedMeasuredHeight(viewForPosition) / 2);
            layoutDecorated(viewForPosition, decoratedMeasuredWidth, decoratedMeasuredHeight, getDecoratedMeasuredWidth(viewForPosition) + decoratedMeasuredWidth, getDecoratedMeasuredHeight(viewForPosition) + decoratedMeasuredHeight);
        }
        Trace.traceEnd(8L);
    }
}
