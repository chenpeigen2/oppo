package com.coui.appcompat.passworddial.gesture;

import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import androidx.fragment.app.Fragment$5$$ExternalSyntheticOutline0;
import androidx.recyclerview.widget.ChildHelper$$ExternalSyntheticOutline0;
import com.coui.animatekit.core.engine.OplusAnimator;
import com.coui.animatekit.core.property.SingleProperty;
import com.coui.animatekit.progressive.HorizontalProgressiveConfig;
import com.coui.animatekit.progressive.IProgressiveAnimHelper;
import com.coui.appcompat.passworddial.gesture.PasswordDialMatrixProgressiveAnimHelper;
import com.oplus.systemui.plugins.qs.customize.view.animation.drag.animator.MultiAnimViewDelegate;
import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class PasswordDialMatrixProgressiveAnimHelper implements IProgressiveAnimHelper {
    private static final Companion Companion = new Companion();
    private static final String TAG = "PwdDialMatrixProgAnim";
    private Integer collapsedOffsetY;
    private final HorizontalProgressiveConfig config;
    private Integer expandedOffsetY;
    public boolean hasSnapshot;
    public int lastDisplacementY;
    public boolean logEnabled;
    private Function2 onProgressChanged;
    private Function2 onTranslationChanged;
    public float releaseVelocityPxPerSecond;
    private final LinkedHashMap<View, Integer> progressiveOrder = new LinkedHashMap<>();
    private final ArrayList<MatrixProgressiveItem> matrixSnapshot = new ArrayList<>(10);
    private final LinkedHashMap<Integer, List<MatrixProgressiveItem>> matrixItemsByLogicIndexSnapshot = new LinkedHashMap<>();
    private final LinkedHashMap<Integer, MatrixAnimationTarget> matrixAnimationTargets = new LinkedHashMap<>();
    private final IdentityHashMap<View, Float> baseTranslationYByView = new IdentityHashMap<>();
    private final ArrayList<OplusAnimator> runningAnimators = new ArrayList<>();
    private final IdentityHashMap<View, View> memberToPrimary = new IdentityHashMap<>();
    private final PasswordDialMatrixProgressiveAnimHelper$translationYProperty$1 translationYProperty = new SingleProperty() { // from class: com.coui.appcompat.passworddial.gesture.PasswordDialMatrixProgressiveAnimHelper$translationYProperty$1
        {
            super(MultiAnimViewDelegate.PROPERTY_TRANSLATION_Y);
        }

        @Override // com.coui.animatekit.core.property.SingleProperty
        public void setValue(PasswordDialMatrixProgressiveAnimHelper.MatrixAnimationTarget matrixAnimationTarget, float f) {
            for (PasswordDialMatrixProgressiveAnimHelper.MatrixProgressiveItem matrixProgressiveItem : matrixAnimationTarget.getItems()) {
                float baseTranslationY = matrixProgressiveItem.getBaseTranslationY() + f;
                matrixProgressiveItem.getView().setTranslationY(baseTranslationY);
                PasswordDialMatrixProgressiveAnimHelper passwordDialMatrixProgressiveAnimHelper = this.this$0;
                Function2 function2 = passwordDialMatrixProgressiveAnimHelper.onTranslationChanged;
                if (function2 != null) {
                    function2.invoke(matrixProgressiveItem.getView(), Float.valueOf(baseTranslationY));
                }
                PasswordDialMatrixProgressiveAnimHelper.access$dispatchProgress(passwordDialMatrixProgressiveAnimHelper, matrixProgressiveItem, baseTranslationY);
            }
        }

        @Override // com.coui.animatekit.core.property.SingleProperty
        public float getValue(PasswordDialMatrixProgressiveAnimHelper.MatrixAnimationTarget matrixAnimationTarget) {
            return this.this$0.lastDisplacementY;
        }
    };

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class MatrixAnimationTarget {
        private List<MatrixProgressiveItem> items = CollectionsKt__CollectionsKt.emptyList();

        public final List<MatrixProgressiveItem> getItems() {
            return this.items;
        }

        public final void setItems(List<MatrixProgressiveItem> list) {
            this.items = list;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class MatrixProgressiveItem {
        public final float baseTranslationY;
        public final int index;
        public final int logicIndex;
        private final View view;

        public MatrixProgressiveItem(int i, View view, int i2, float f) {
            this.index = i;
            this.view = view;
            this.logicIndex = i2;
            this.baseTranslationY = f;
        }

        public final View component2() {
            return this.view;
        }

        public final MatrixProgressiveItem copy(int i, View view, int i2, float f) {
            return new MatrixProgressiveItem(i, view, i2, f);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof MatrixProgressiveItem)) {
                return false;
            }
            MatrixProgressiveItem matrixProgressiveItem = (MatrixProgressiveItem) obj;
            return this.index == matrixProgressiveItem.index && Intrinsics.areEqual(this.view, matrixProgressiveItem.view) && this.logicIndex == matrixProgressiveItem.logicIndex && Float.compare(this.baseTranslationY, matrixProgressiveItem.baseTranslationY) == 0;
        }

        public final float getBaseTranslationY() {
            return this.baseTranslationY;
        }

        public final int getIndex() {
            return this.index;
        }

        public final int getLogicIndex() {
            return this.logicIndex;
        }

        public final View getView() {
            return this.view;
        }

        public final int hashCode() {
            return Float.hashCode(this.baseTranslationY) + MonoSpline$$ExternalSyntheticOutline0.m(this.logicIndex, (this.view.hashCode() + (Integer.hashCode(this.index) * 31)) * 31, 31);
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("MatrixProgressiveItem(index=");
            sb.append(this.index);
            sb.append(", view=");
            sb.append(this.view);
            sb.append(", logicIndex=");
            sb.append(this.logicIndex);
            sb.append(", baseTranslationY=");
            return ChangeSize$$ExternalSyntheticOutline0.m(sb, this.baseTranslationY, ')');
        }
    }

    /* JADX WARN: Type inference failed for: r2v8, types: [com.coui.appcompat.passworddial.gesture.PasswordDialMatrixProgressiveAnimHelper$translationYProperty$1] */
    public PasswordDialMatrixProgressiveAnimHelper(HorizontalProgressiveConfig horizontalProgressiveConfig) {
        this.config = horizontalProgressiveConfig;
    }

    public static final void access$dispatchProgress(PasswordDialMatrixProgressiveAnimHelper passwordDialMatrixProgressiveAnimHelper, MatrixProgressiveItem matrixProgressiveItem, float f) {
        int iIntValue;
        Integer num = passwordDialMatrixProgressiveAnimHelper.collapsedOffsetY;
        if (num != null) {
            int iIntValue2 = num.intValue();
            Integer num2 = passwordDialMatrixProgressiveAnimHelper.expandedOffsetY;
            if (num2 == null || (iIntValue = iIntValue2 - num2.intValue()) == 0) {
                return;
            }
            float fCoerceIn = RangesKt___RangesKt.coerceIn((iIntValue2 - (f - matrixProgressiveItem.getBaseTranslationY())) / iIntValue, 0.0f, 1.0f);
            Function2 function2 = passwordDialMatrixProgressiveAnimHelper.onProgressChanged;
            if (function2 != null) {
                function2.invoke(matrixProgressiveItem.getView(), Float.valueOf(fCoerceIn));
            }
        }
    }

    @Override // com.coui.animatekit.progressive.IProgressiveAnimHelper
    public void addGroup(View view, View... viewArr) {
        if (viewArr.length == 0) {
            Path$$ExternalSyntheticBUOutline0.m("addGroup requires at least one member besides primary");
            return;
        }
        boolean z = false;
        for (View view2 : viewArr) {
            if (view2 != view && this.memberToPrimary.put(view2, view) != view) {
                z = true;
            }
        }
        if (z) {
            invalidateSnapshot(false);
            if (this.logEnabled) {
                StringBuilder sb = new StringBuilder("addGroup primary=");
                sb.append(view);
                sb.append(" members=");
                Fragment$5$$ExternalSyntheticOutline0.m(viewArr.length, TAG, sb);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x01b9 A[PHI: r11 r18 r23
  0x01b9: PHI (r11v7 long) = (r11v4 long), (r11v8 long) binds: [B:72:0x01c9, B:67:0x01b6] A[DONT_GENERATE, DONT_INLINE]
  0x01b9: PHI (r18v2 java.util.ArrayList) = (r18v0 java.util.ArrayList), (r18v3 java.util.ArrayList) binds: [B:72:0x01c9, B:67:0x01b6] A[DONT_GENERATE, DONT_INLINE]
  0x01b9: PHI (r23v3 int) = (r23v1 int), (r23v4 int) binds: [B:72:0x01c9, B:67:0x01b6] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void animInternal(int r20, int r21, boolean r22, final kotlin.jvm.functions.Function1 r23) {
        /*
            Method dump skipped, instructions count: 662
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.coui.appcompat.passworddial.gesture.PasswordDialMatrixProgressiveAnimHelper.animInternal(int, int, boolean, kotlin.jvm.functions.Function1):void");
    }

    public final void cancel() {
        cancelRunningAnimators();
        this.matrixAnimationTargets.clear();
        if (this.logEnabled) {
            Log.d(TAG, "cancel");
        }
    }

    public final void cancelRunningAnimators() {
        for (OplusAnimator oplusAnimator : CollectionsKt___CollectionsKt.toList(this.runningAnimators)) {
            if (oplusAnimator.isRunning()) {
                oplusAnimator.cancel(1);
            }
        }
        this.runningAnimators.clear();
    }

    public final void clearProgressiveOrder() {
        this.progressiveOrder.clear();
        invalidateSnapshot(true);
        if (this.logEnabled) {
            Log.d(TAG, "clearProgressiveOrder");
        }
    }

    @Override // com.coui.animatekit.progressive.IProgressiveAnimHelper
    public void downTo(MotionEvent motionEvent, int i) {
        this.lastDisplacementY = i;
        rebuildSnapshot();
        if (this.logEnabled) {
            StringBuilder sbM = ListPopupWindow$$ExternalSyntheticOutline0.m(i, "downTo displacement=", " order=");
            sbM.append(this.progressiveOrder.size());
            Log.d(TAG, sbM.toString());
        }
    }

    public final void flingTo(int i, float f, Function1 function1) {
        this.releaseVelocityPxPerSecond = Math.abs(f);
        performFling(i, function1);
    }

    @Override // com.coui.animatekit.progressive.IProgressiveAnimHelper
    public void flingToRubberband(Function1 function1) {
        IProgressiveAnimHelper.DefaultImpls.flingToRubberband(this, function1);
    }

    public final void invalidateSnapshot(boolean z) {
        this.matrixSnapshot.clear();
        this.matrixItemsByLogicIndexSnapshot.clear();
        this.hasSnapshot = false;
        if (z) {
            this.baseTranslationYByView.clear();
        }
    }

    public final boolean isRunning() {
        ArrayList<OplusAnimator> arrayList = this.runningAnimators;
        if (arrayList == null || !arrayList.isEmpty()) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                OplusAnimator oplusAnimator = arrayList.get(i);
                i++;
                if (oplusAnimator.isRunning()) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void moveTo(int i) {
        int i2 = this.lastDisplacementY;
        if (this.logEnabled) {
            ExifInterface$$ExternalSyntheticOutline1.m("moveTo old=", i2, i, " new=", TAG);
        }
        animInternal(i2, i, false, null);
        this.lastDisplacementY = i;
    }

    public final void performFling(int i, Function1 function1) {
        cancelRunningAnimators();
        this.matrixAnimationTargets.clear();
        int i2 = this.lastDisplacementY;
        if (this.logEnabled) {
            ChildHelper$$ExternalSyntheticOutline0.m(this.releaseVelocityPxPerSecond, TAG, FloatList$$ExternalSyntheticOutline0.m("flingTo old=", i2, i, " target=", " releaseVelocity="));
        }
        animInternal(i2, i, true, function1);
        this.lastDisplacementY = i;
        this.matrixSnapshot.clear();
        this.matrixItemsByLogicIndexSnapshot.clear();
        this.hasSnapshot = false;
    }

    public final void rebuildSnapshot() {
        this.matrixSnapshot.clear();
        this.matrixItemsByLogicIndexSnapshot.clear();
        int i = 0;
        for (Object obj : this.progressiveOrder.entrySet()) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
                throw null;
            }
            Map.Entry entry = (Map.Entry) obj;
            entry.getClass();
            View view = (View) entry.getKey();
            Integer num = (Integer) entry.getValue();
            if (view.getWidth() > 0 && view.getHeight() > 0) {
                IdentityHashMap<View, Float> identityHashMap = this.baseTranslationYByView;
                Float fValueOf = identityHashMap.get(view);
                if (fValueOf == null) {
                    fValueOf = Float.valueOf(view.getTranslationY() - this.lastDisplacementY);
                    identityHashMap.put(view, fValueOf);
                }
                num.getClass();
                MatrixProgressiveItem matrixProgressiveItem = new MatrixProgressiveItem(i, view, num.intValue(), fValueOf.floatValue());
                this.matrixSnapshot.add(matrixProgressiveItem);
                LinkedHashMap<Integer, List<MatrixProgressiveItem>> linkedHashMap = this.matrixItemsByLogicIndexSnapshot;
                List<MatrixProgressiveItem> arrayList = linkedHashMap.get(num);
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                    linkedHashMap.put(num, arrayList);
                }
                arrayList.add(matrixProgressiveItem);
            }
            i = i2;
        }
        this.hasSnapshot = !this.matrixSnapshot.isEmpty();
        if (this.logEnabled) {
            Log.d(TAG, "applyMatrixSnapshot order=" + this.progressiveOrder.size() + " items=" + this.matrixSnapshot.size() + " groups=" + this.matrixItemsByLogicIndexSnapshot.size());
        }
        if (this.logEnabled) {
            Log.d(TAG, "rebuildSnapshot order=" + this.progressiveOrder.size() + " items=" + this.matrixSnapshot.size());
        }
    }

    @Override // com.coui.animatekit.progressive.IProgressiveAnimHelper
    public void register(View... viewArr) {
        throw new UnsupportedOperationException("PasswordDialMatrixProgressiveAnimHelper does not support register(). Use setProgressiveOrder(...) to provide views with logicIndex.");
    }

    @Override // com.coui.animatekit.progressive.IProgressiveAnimHelper
    public void registerContainer(ViewGroup viewGroup, View view) {
        IProgressiveAnimHelper.DefaultImpls.registerContainer(this, viewGroup, view);
    }

    public final void release() {
        cancel();
        this.matrixSnapshot.clear();
        this.matrixItemsByLogicIndexSnapshot.clear();
        this.hasSnapshot = false;
        this.lastDisplacementY = 0;
        this.releaseVelocityPxPerSecond = 0.0f;
        if (this.logEnabled) {
            Log.d(TAG, "release");
        }
    }

    @Override // com.coui.animatekit.progressive.IProgressiveAnimHelper
    public void removeGroup(final View view) {
        if (CollectionsKt__MutableCollectionsKt.removeAll(this.memberToPrimary.entrySet(), new Function1() { // from class: com.coui.appcompat.passworddial.gesture.PasswordDialMatrixProgressiveAnimHelper$removeGroup$removed$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Boolean invoke(Map.Entry<View, View> entry) {
                return Boolean.valueOf(entry.getValue() == view);
            }
        })) {
            invalidateSnapshot(false);
            if (this.logEnabled) {
                Log.d(TAG, "removeGroup primary=" + view);
            }
        }
    }

    public final void setLogEnabled(boolean z) {
        this.logEnabled = z;
    }

    @Override // com.coui.animatekit.progressive.IProgressiveAnimHelper
    public void setOnProgressCallback(int i, int i2, Function1 function1) {
        IProgressiveAnimHelper.DefaultImpls.setOnProgressCallback(this, i, i2, function1);
    }

    public final void setOnProgressChangedCallback(Function2 function2) {
        this.onProgressChanged = function2;
    }

    @Override // com.coui.animatekit.progressive.IProgressiveAnimHelper
    public void setOnTranslationChangedCallback(Function2 function2) {
        this.onTranslationChanged = function2;
    }

    public final void setProgressRange(int i) {
        this.collapsedOffsetY = Integer.valueOf(i);
        this.expandedOffsetY = 0;
    }

    public final void setProgressiveOrder(Map<View, Integer> map) {
        this.progressiveOrder.clear();
        for (Map.Entry<View, Integer> entry : map.entrySet()) {
            View key = entry.getKey();
            int iIntValue = entry.getValue().intValue();
            LinkedHashMap<View, Integer> linkedHashMap = this.progressiveOrder;
            if (iIntValue < 1) {
                iIntValue = 1;
            }
            linkedHashMap.put(key, Integer.valueOf(iIntValue));
        }
        invalidateSnapshot(false);
        if (this.logEnabled) {
            Log.d(TAG, "setProgressiveOrder count=" + this.progressiveOrder.size());
        }
    }

    public final void syncOffset(int i) {
        this.lastDisplacementY = i;
        if (this.logEnabled) {
            ExifInterface$$ExternalSyntheticOutline1.m(i, "syncOffset displacement=", TAG);
        }
    }

    @Override // com.coui.animatekit.progressive.IProgressiveAnimHelper
    public void unregister(View... viewArr) {
        throw new UnsupportedOperationException("PasswordDialMatrixProgressiveAnimHelper does not support unregister(). Use clearProgressiveOrder() to clear registered matrix views.");
    }

    @Override // com.coui.animatekit.progressive.IProgressiveAnimHelper
    public void unregisterContainer(ViewGroup viewGroup) {
        IProgressiveAnimHelper.DefaultImpls.unregisterContainer(this, viewGroup);
    }

    @Override // com.coui.animatekit.progressive.IProgressiveAnimHelper
    public void flingTo(int i, Function1 function1) {
        this.releaseVelocityPxPerSecond = 0.0f;
        performFling(i, function1);
    }

    public final void setProgressiveOrder(Pair<? extends View, Integer>... pairArr) {
        this.progressiveOrder.clear();
        for (Pair<? extends View, Integer> pair : pairArr) {
            View view = (View) pair.component1();
            int iIntValue = ((Number) pair.component2()).intValue();
            LinkedHashMap<View, Integer> linkedHashMap = this.progressiveOrder;
            if (iIntValue < 1) {
                iIntValue = 1;
            }
            linkedHashMap.put(view, Integer.valueOf(iIntValue));
        }
        invalidateSnapshot(false);
        if (this.logEnabled) {
            Log.d(TAG, "setProgressiveOrder count=" + this.progressiveOrder.size());
        }
    }
}
