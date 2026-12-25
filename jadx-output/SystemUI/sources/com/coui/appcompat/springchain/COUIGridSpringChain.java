package com.coui.appcompat.springchain;

import android.util.Log;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.window.area.WindowAreaControllerImpl$RearDisplayPresentationSessionConsumer$$ExternalSyntheticOutline0;
import com.coui.appcompat.springchain.api.IChainItem;
import com.coui.appcompat.springchain.api.ISpringUpdateListener;
import com.facebook.rebound.SimpleSpringListener;
import com.facebook.rebound.Spring;
import com.facebook.rebound.SpringSystem;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class COUIGridSpringChain {
    public static final Companion Companion = new Companion();
    public static final String TAG = "COUIGridSpringChain";
    private TransCalculator backToBottomTC;
    private TransCalculator backToLeftTC;
    private TransCalculator backToRightTC;
    private TransCalculator backToTopTC;
    public int currentMaxX;
    public int currentMaxY;
    public boolean enableAutoAcc;
    public int lastMoveDirection;
    public int lastReboundDirection;
    public final int maxXSize;
    public final int maxYSize;
    private COUISpringChain springChainX;
    private COUISpringChain springChainY;
    private SpringSystem springSystem;
    private ISpringUpdateListener springUpdateListener;
    public int xDirection = -1;
    public int yDirection = -1;
    private float[] curSpringYArray = new float[500];
    private float[] curSpringXArray = new float[500];
    private float[] lastSpringYArray = new float[500];
    private float[] lastSpringXArray = new float[500];
    private List<List<IChainItem>> allItems = new ArrayList();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public final class DefaultTransCalculator implements TransCalculator {
        @Override // com.coui.appcompat.springchain.COUIGridSpringChain.TransCalculator
        public final float getTrans(float f, int i, int i2) {
            return f * 0.1f;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class GridSpringListener extends SimpleSpringListener {
        public int direction;
        public int index;
        public /* synthetic */ COUIGridSpringChain this$0;

        public final int getDirection() {
            return this.direction;
        }

        public final int getIndex() {
            return this.index;
        }

        @Override // com.facebook.rebound.SimpleSpringListener, com.facebook.rebound.SpringListener
        public void onSpringUpdate(Spring spring) {
            COUIGridSpringChain cOUIGridSpringChain = this.this$0;
            if (cOUIGridSpringChain.yDirection != -1 && COUIGridSpringChain.isPortrait(this.direction)) {
                cOUIGridSpringChain.springUpdateTranslation((float) spring.getCurrentValue(), this.index, cOUIGridSpringChain.yDirection);
            } else {
                if (cOUIGridSpringChain.xDirection == -1 || COUIGridSpringChain.isPortrait(this.direction)) {
                    return;
                }
                cOUIGridSpringChain.springUpdateTranslation((float) spring.getCurrentValue(), this.index, cOUIGridSpringChain.xDirection);
            }
        }

        public final void setDirection(int i) {
            this.direction = i;
        }

        public final void setIndex(int i) {
            this.index = i;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface TransCalculator {
        float getTrans(float f, int i, int i2);
    }

    public COUIGridSpringChain(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        SpringSystem springSystemCreate = SpringSystem.create();
        this.springSystem = springSystemCreate;
        this.enableAutoAcc = true;
        this.springChainX = COUISpringChain.create(springSystemCreate, i5, i6, i7, i8);
        this.springChainY = COUISpringChain.create(this.springSystem, i, i2, i3, i4);
        this.maxXSize = 500;
        this.maxYSize = 500;
        this.lastMoveDirection = 2;
    }

    public static boolean isPortrait(int i) {
        if (i == 1 || i == 2) {
            return true;
        }
        if (i == 3 || i == 4) {
            return false;
        }
        Path$$ExternalSyntheticBUOutline0.m(ListPopupWindow$$ExternalSyntheticOutline0.m(i, "isPortrait: wrong dir="));
        return false;
    }

    public final void addItem(IChainItem iChainItem) {
        List<List<IChainItem>> list;
        IChainItem iChainItem2;
        int itemX = iChainItem.getItemX();
        int itemY = iChainItem.getItemY();
        int itemWidth = iChainItem.getItemWidth() + itemX;
        int itemHeight = iChainItem.getItemHeight() + itemY;
        if (itemHeight > this.maxYSize || itemWidth > this.maxXSize) {
            Log.d(TAG, "can not addItem for the gridSpringChain is full");
            return;
        }
        for (int i = itemY; i < itemHeight; i++) {
            for (int i2 = itemX; i2 < itemWidth; i2++) {
                if (checkItemsCount(i, i2) && (iChainItem2 = this.allItems.get(i).get(i2)) != null) {
                    removeItem(iChainItem2);
                }
            }
        }
        while (itemY < itemHeight) {
            for (int i3 = itemX; i3 < itemWidth; i3++) {
                while (this.allItems.size() <= itemY) {
                    this.allItems.add(new ArrayList());
                }
                while (true) {
                    int size = this.allItems.get(itemY).size();
                    list = this.allItems;
                    if (size <= i3) {
                        list.get(itemY).add(null);
                    }
                }
                list.get(itemY).set(i3, iChainItem);
            }
            itemY++;
        }
        if (itemWidth > this.currentMaxX) {
            this.currentMaxX = itemWidth;
        }
        if (itemHeight > this.currentMaxY) {
            this.currentMaxY = itemHeight;
        }
    }

    public final boolean checkItemsCount(int i, int i2) {
        return this.allItems.size() > i && this.allItems.get(i).size() > i2;
    }

    public final void clearAllItems() {
        IChainItem iChainItem;
        int i = this.currentMaxY;
        for (int i2 = 0; i2 < i; i2++) {
            int i3 = this.currentMaxX;
            for (int i4 = 0; i4 < i3; i4++) {
                if (checkItemsCount(i2, i4) && (iChainItem = this.allItems.get(i2).get(i4)) != null) {
                    removeItem(iChainItem);
                }
            }
        }
        this.currentMaxX = 0;
        this.currentMaxY = 0;
    }

    public final float getCurrentSpringY(int i) {
        if (i <= -1) {
            return -1.0f;
        }
        float[] fArr = this.curSpringYArray;
        if (i < fArr.length) {
            return fArr[i];
        }
        return -1.0f;
    }

    public final float getLastTranslationX() {
        int i = this.lastReboundDirection;
        float[] fArr = this.lastSpringXArray;
        return i == 4 ? fArr[this.currentMaxX - 1] : fArr[0];
    }

    public final float getLastTranslationY() {
        int i = this.lastReboundDirection;
        float[] fArr = this.lastSpringYArray;
        return i == 2 ? fArr[this.currentMaxY - 1] : fArr[0];
    }

    public final COUISpringChain getSpringChainX() {
        return this.springChainX;
    }

    public final COUISpringChain getSpringChainY() {
        return this.springChainY;
    }

    public final float getTrans(float f, int i, int i2) {
        if (i2 == 1) {
            TransCalculator transCalculator = this.backToTopTC;
            if (transCalculator != null) {
                return transCalculator.getTrans(f, i, i2);
            }
            return 0.0f;
        }
        if (i2 == 2) {
            TransCalculator transCalculator2 = this.backToBottomTC;
            if (transCalculator2 != null) {
                return transCalculator2.getTrans(f, i, i2);
            }
            return 0.0f;
        }
        if (i2 == 3) {
            TransCalculator transCalculator3 = this.backToLeftTC;
            if (transCalculator3 != null) {
                return transCalculator3.getTrans(f, i, i2);
            }
            return 0.0f;
        }
        if (i2 != 4) {
            WindowAreaControllerImpl$RearDisplayPresentationSessionConsumer$$ExternalSyntheticOutline0.m(i2, "getDelta: error direction=", TAG);
            return 0.0f;
        }
        TransCalculator transCalculator4 = this.backToRightTC;
        if (transCalculator4 != null) {
            return transCalculator4.getTrans(f, i, i2);
        }
        return 0.0f;
    }

    public final int isSpringSystemRunning() {
        if (this.springSystem.getIsIdle()) {
            return 0;
        }
        return this.lastReboundDirection;
    }

    public final void releaseSpring() {
        for (Spring spring : this.springChainY.getAllSprings()) {
            spring.setCurrentValue(spring.getCurrentValue());
            spring.setAtRest();
        }
        this.yDirection = -1;
        for (Spring spring2 : this.springChainX.getAllSprings()) {
            spring2.setCurrentValue(spring2.getCurrentValue());
            spring2.setAtRest();
        }
        this.xDirection = -1;
    }

    public final void releaseSpringAndLoc() {
        releaseSpringComplete();
        Arrays.fill(this.lastSpringXArray, 0.0f);
        Arrays.fill(this.lastSpringYArray, 0.0f);
        updateMoveTranslation(0.0f, 1);
        updateMoveTranslation(0.0f, 3);
    }

    public final void releaseSpringComplete() {
        for (Spring spring : this.springChainY.getAllSprings()) {
            spring.setCurrentValue(0.0d);
            spring.setAtRest();
        }
        this.yDirection = -1;
        for (Spring spring2 : this.springChainX.getAllSprings()) {
            spring2.setCurrentValue(0.0d);
            spring2.setAtRest();
        }
        this.xDirection = -1;
    }

    public final void removeItem(IChainItem iChainItem) {
        int itemX = iChainItem.getItemX();
        int itemY = iChainItem.getItemY();
        int itemWidth = iChainItem.getItemWidth() + itemX;
        int itemHeight = iChainItem.getItemHeight() + itemY;
        if (itemWidth > this.currentMaxX || itemHeight > this.currentMaxY) {
            Log.e(TAG, "can not remove a item that over gridSpringChain size");
            return;
        }
        while (itemY < itemHeight) {
            for (int i = itemX; i < itemWidth; i++) {
                if (checkItemsCount(itemY, i)) {
                    this.allItems.get(itemY).set(i, null);
                }
            }
            itemY++;
        }
        boolean z = itemWidth == this.currentMaxX;
        boolean z2 = itemHeight == this.currentMaxY;
        if (z) {
            while (z && this.currentMaxX > 0) {
                int i2 = this.currentMaxY;
                int i3 = 0;
                while (true) {
                    if (i3 >= i2) {
                        break;
                    }
                    if (checkItemsCount(i3, this.currentMaxX - 1) && this.allItems.get(i3).get(this.currentMaxX - 1) != null) {
                        z = false;
                        break;
                    }
                    i3++;
                }
                if (z) {
                    this.currentMaxX--;
                }
            }
        }
        if (z2) {
            while (z2 && this.currentMaxY > 0) {
                int i4 = this.currentMaxX;
                int i5 = 0;
                while (true) {
                    if (i5 >= i4) {
                        break;
                    }
                    if (checkItemsCount(this.currentMaxY - 1, i5) && this.allItems.get(this.currentMaxY - 1).get(i5) != null) {
                        z2 = false;
                        break;
                    }
                    i5++;
                }
                if (z2) {
                    this.currentMaxY--;
                }
            }
        }
    }

    public final void setEnableAutoAcc(boolean z) {
        this.enableAutoAcc = z;
    }

    public final void setSpringUpdateListener(ISpringUpdateListener iSpringUpdateListener) {
        this.springUpdateListener = iSpringUpdateListener;
    }

    public final void setTranCalculator(int i) {
        if (i == 1) {
            this.backToTopTC = new DefaultTransCalculator();
            return;
        }
        if (i == 2) {
            this.backToBottomTC = new DefaultTransCalculator();
            return;
        }
        if (i == 3) {
            this.backToLeftTC = new DefaultTransCalculator();
        } else if (i != 4) {
            Log.e(TAG, "the direction is not illegal!");
        } else {
            this.backToRightTC = new DefaultTransCalculator();
        }
    }

    public final void springUpdateTranslation(float f, int i, int i2) {
        IChainItem iChainItem;
        IChainItem iChainItem2;
        IChainItem iChainItem3;
        IChainItem iChainItem4;
        int i3 = 0;
        if (!isPortrait(i2)) {
            if (i2 == 4) {
                while (i3 < this.currentMaxY) {
                    if (checkItemsCount(i3, i) && (iChainItem2 = this.allItems.get(i3).get(i)) != null && iChainItem2.getItemY() == i3) {
                        if ((iChainItem2.getItemWidth() + iChainItem2.getItemX()) - 1 == i) {
                            ((COUIChainItem) iChainItem2).updateSpringX(f);
                        }
                    }
                    i3++;
                }
            } else {
                while (i3 < this.currentMaxY) {
                    if (checkItemsCount(i3, i) && (iChainItem = this.allItems.get(i3).get(i)) != null && iChainItem.getItemY() == i3 && iChainItem.getItemX() == i) {
                        ((COUIChainItem) iChainItem).updateSpringX(f);
                    }
                    i3++;
                }
            }
            this.curSpringXArray[i] = f;
            this.lastSpringXArray[i] = f;
            return;
        }
        if (i2 == 2) {
            while (i3 < this.currentMaxX) {
                if (checkItemsCount(i, i3) && (iChainItem4 = this.allItems.get(i).get(i3)) != null) {
                    if ((iChainItem4.getItemHeight() + iChainItem4.getItemY()) - 1 == i && iChainItem4.getItemX() == i3) {
                        ((COUIChainItem) iChainItem4).updateSpringY(f);
                        ISpringUpdateListener iSpringUpdateListener = this.springUpdateListener;
                        if (iSpringUpdateListener != null) {
                            iSpringUpdateListener.onUpdate(i, f, i2, iChainItem4);
                        }
                    }
                }
                i3++;
            }
        } else {
            while (i3 < this.currentMaxX) {
                if (checkItemsCount(i, i3) && (iChainItem3 = this.allItems.get(i).get(i3)) != null && iChainItem3.getItemY() == i && iChainItem3.getItemX() == i3) {
                    ((COUIChainItem) iChainItem3).updateSpringY(f);
                    ISpringUpdateListener iSpringUpdateListener2 = this.springUpdateListener;
                    if (iSpringUpdateListener2 != null) {
                        iSpringUpdateListener2.onUpdate(i, f, i2, iChainItem3);
                    }
                }
                i3++;
            }
        }
        this.curSpringYArray[i] = f;
        this.lastSpringYArray[i] = f;
    }

    public final void startRebound(int i) {
        if (i != 0) {
            this.lastReboundDirection = i;
        } else {
            i = this.lastReboundDirection;
            if (i == 0) {
                return;
            }
        }
        boolean zIsPortrait = isPortrait(i);
        updateSpringChain(4);
        updateSpringChain(2);
        COUISpringChain cOUISpringChain = zIsPortrait ? this.springChainY : this.springChainX;
        int i2 = zIsPortrait ? this.currentMaxY : this.currentMaxX;
        float[] fArr = zIsPortrait ? this.curSpringYArray : this.curSpringXArray;
        if (zIsPortrait) {
            this.yDirection = i;
        } else {
            this.xDirection = i;
        }
        List<Spring> allSprings = cOUISpringChain.getAllSprings();
        int i3 = -1;
        for (int i4 = 0; i4 < i2; i4++) {
            Spring spring = allSprings.get(i4);
            double d = fArr[i4];
            if ((d >= 0.0d || i4 == i2 - 1) && i3 == -1) {
                i3 = i4;
            }
            spring.setCurrentValue(d, false);
            spring.setVelocity(0.0d);
        }
        if (i3 == -1) {
            Log.d(TAG, "startRebound failed : chain is empty");
            return;
        }
        Log.d(TAG, "startRebound : ctrIndex=:" + i3 + " ,endValue=:0.0");
        cOUISpringChain.setControlSpringIndex(i3).getControlSpring().setEndValue(0.0d);
    }

    /* JADX WARN: Removed duplicated region for block: B:75:0x010f A[LOOP:2: B:44:0x0089->B:75:0x010f, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0118 A[EDGE_INSN: B:92:0x0118->B:77:0x0118 BREAK  A[LOOP:2: B:44:0x0089->B:75:0x010f], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void updateMoveTranslation(float r18, int r19) {
        /*
            Method dump skipped, instructions count: 334
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.coui.appcompat.springchain.COUIGridSpringChain.updateMoveTranslation(float, int):void");
    }

    public final void updateSpringChain(int i) {
        COUISpringChain cOUISpringChain = isPortrait(i) ? this.springChainY : this.springChainX;
        int i2 = isPortrait(i) ? this.currentMaxY : this.currentMaxX;
        for (int size = cOUISpringChain.getAllSprings().size(); size < i2; size++) {
            GridSpringListener gridSpringListener = new GridSpringListener();
            gridSpringListener.this$0 = this;
            gridSpringListener.index = size;
            gridSpringListener.direction = i;
            VarHandle.storeStoreFence();
            cOUISpringChain.addSpring(gridSpringListener);
        }
    }

    public final void setTranCalculator(TransCalculator transCalculator, int i) {
        if (i == 1) {
            this.backToTopTC = transCalculator;
            return;
        }
        if (i == 2) {
            this.backToBottomTC = transCalculator;
            return;
        }
        if (i == 3) {
            this.backToLeftTC = transCalculator;
        } else if (i != 4) {
            Log.e(TAG, "the direction is not illegal!");
        } else {
            this.backToRightTC = transCalculator;
        }
    }
}
