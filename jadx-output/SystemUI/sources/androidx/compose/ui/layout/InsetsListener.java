package androidx.compose.ui.layout;

import android.view.View;
import androidx.collection.MutableObjectList;
import androidx.collection.MutableScatterMap;
import androidx.collection.ScatterMap;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.SnapshotIntStateKt;
import androidx.compose.runtime.SnapshotMutableIntStateImpl;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.snapshots.Snapshot;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.ui.layout.WindowInsetsRulers;
import androidx.compose.ui.platform.AndroidComposeView;
import androidx.core.graphics.Insets;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsAnimationCompat;
import androidx.core.view.WindowInsetsCompat;
import java.util.List;
import java.util.WeakHashMap;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class InsetsListener extends WindowInsetsAnimationCompat.Callback implements Runnable, OnApplyWindowInsetsListener, View.OnAttachStateChangeListener {
    private final AndroidComposeView composeView;
    private final SnapshotStateList displayCutoutRulers;
    private final MutableObjectList displayCutouts;
    private final MutableIntState generation;
    private final ScatterMap insetsValues;
    public boolean prepared;
    public int runningAnimationMask;
    private WindowInsetsCompat savedInsets;

    public InsetsListener(AndroidComposeView androidComposeView) {
        super(1);
        this.composeView = androidComposeView;
        MutableScatterMap mutableScatterMap = new MutableScatterMap(9);
        WindowInsetsRulers.Companion companion = WindowInsetsRulers.Companion;
        mutableScatterMap.set(companion.getCaptionBar(), new WindowWindowInsetsAnimationValues("caption bar"));
        mutableScatterMap.set(companion.getDisplayCutout(), new WindowWindowInsetsAnimationValues("display cutout"));
        mutableScatterMap.set(companion.getIme(), new WindowWindowInsetsAnimationValues("ime"));
        mutableScatterMap.set(companion.getMandatorySystemGestures(), new WindowWindowInsetsAnimationValues("mandatory system gestures"));
        mutableScatterMap.set(companion.getNavigationBars(), new WindowWindowInsetsAnimationValues("navigation bars"));
        mutableScatterMap.set(companion.getStatusBars(), new WindowWindowInsetsAnimationValues("status bars"));
        mutableScatterMap.set(companion.getSystemGestures(), new WindowWindowInsetsAnimationValues("system gestures"));
        mutableScatterMap.set(companion.getTappableElement(), new WindowWindowInsetsAnimationValues("tappable element"));
        mutableScatterMap.set(companion.getWaterfall(), new WindowWindowInsetsAnimationValues("waterfall"));
        this.insetsValues = mutableScatterMap;
        this.generation = SnapshotIntStateKt.mutableIntStateOf(0);
        this.displayCutouts = new MutableObjectList(4);
        this.displayCutoutRulers = SnapshotStateKt.mutableStateListOf();
    }

    public final AndroidComposeView getComposeView() {
        return this.composeView;
    }

    public final SnapshotStateList getDisplayCutoutRulers() {
        return this.displayCutoutRulers;
    }

    public final MutableObjectList getDisplayCutouts() {
        return this.displayCutouts;
    }

    public final MutableIntState getGeneration() {
        return this.generation;
    }

    public final ScatterMap getInsetsValues() {
        return this.insetsValues;
    }

    @Override // androidx.core.view.OnApplyWindowInsetsListener
    public WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
        if (this.prepared) {
            this.savedInsets = windowInsetsCompat;
            return windowInsetsCompat;
        }
        if (this.runningAnimationMask == 0) {
            updateInsets(windowInsetsCompat);
        }
        return windowInsetsCompat;
    }

    @Override // androidx.core.view.WindowInsetsAnimationCompat.Callback
    public void onEnd(WindowInsetsAnimationCompat windowInsetsAnimationCompat) {
        this.prepared = false;
        int typeMask = windowInsetsAnimationCompat.getTypeMask();
        this.runningAnimationMask &= ~typeMask;
        this.savedInsets = null;
        WindowInsetsRulers windowInsetsRulers = (WindowInsetsRulers) WindowInsetsRulers_androidKt.WindowInsetsTypeMap.get(typeMask);
        if (windowInsetsRulers != null) {
            Object obj = this.insetsValues.get(windowInsetsRulers);
            obj.getClass();
            WindowWindowInsetsAnimationValues windowWindowInsetsAnimationValues = (WindowWindowInsetsAnimationValues) obj;
            windowWindowInsetsAnimationValues.setFraction(0.0f);
            windowWindowInsetsAnimationValues.setAlpha(1.0f);
            windowWindowInsetsAnimationValues.setDurationMillis(0L);
            windowWindowInsetsAnimationValues.setFraction(0.0f);
            windowWindowInsetsAnimationValues.setAnimating(false);
            windowWindowInsetsAnimationValues.m3896setSourceValueInsetsYnlvx88(ValueInsets_androidKt.getUnsetValueInsets());
            windowWindowInsetsAnimationValues.m3897setTargetValueInsetsYnlvx88(ValueInsets_androidKt.getUnsetValueInsets());
            SnapshotMutableIntStateImpl snapshotMutableIntStateImpl = (SnapshotMutableIntStateImpl) this.generation;
            snapshotMutableIntStateImpl.setIntValue(snapshotMutableIntStateImpl.getIntValue() + 1);
            Snapshot.Companion.getClass();
            Snapshot.Companion.sendApplyNotifications();
        }
    }

    @Override // androidx.core.view.WindowInsetsAnimationCompat.Callback
    public void onPrepare(WindowInsetsAnimationCompat windowInsetsAnimationCompat) {
        this.prepared = true;
    }

    @Override // androidx.core.view.WindowInsetsAnimationCompat.Callback
    public WindowInsetsCompat onProgress(WindowInsetsCompat windowInsetsCompat, List<WindowInsetsAnimationCompat> list) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            WindowInsetsAnimationCompat windowInsetsAnimationCompat = list.get(i);
            WindowInsetsRulers windowInsetsRulers = (WindowInsetsRulers) WindowInsetsRulers_androidKt.WindowInsetsTypeMap.get(windowInsetsAnimationCompat.getTypeMask());
            if (windowInsetsRulers != null) {
                Object obj = this.insetsValues.get(windowInsetsRulers);
                obj.getClass();
                WindowWindowInsetsAnimationValues windowWindowInsetsAnimationValues = (WindowWindowInsetsAnimationValues) obj;
                if (windowWindowInsetsAnimationValues.isAnimating()) {
                    windowWindowInsetsAnimationValues.setFraction(windowInsetsAnimationCompat.getInterpolatedFraction());
                    windowWindowInsetsAnimationValues.setAlpha(windowInsetsAnimationCompat.getAlpha());
                    windowWindowInsetsAnimationValues.setDurationMillis(windowInsetsAnimationCompat.getDurationMillis());
                }
            }
        }
        updateInsets(windowInsetsCompat);
        return windowInsetsCompat;
    }

    @Override // androidx.core.view.WindowInsetsAnimationCompat.Callback
    public WindowInsetsAnimationCompat.BoundsCompat onStart(WindowInsetsAnimationCompat windowInsetsAnimationCompat, WindowInsetsAnimationCompat.BoundsCompat boundsCompat) {
        WindowInsetsCompat windowInsetsCompat = this.savedInsets;
        this.prepared = false;
        this.savedInsets = null;
        if (windowInsetsAnimationCompat.getDurationMillis() > 0 && windowInsetsCompat != null) {
            int typeMask = windowInsetsAnimationCompat.getTypeMask();
            this.runningAnimationMask |= typeMask;
            WindowInsetsRulers windowInsetsRulers = (WindowInsetsRulers) WindowInsetsRulers_androidKt.WindowInsetsTypeMap.get(typeMask);
            if (windowInsetsRulers != null) {
                Object obj = this.insetsValues.get(windowInsetsRulers);
                obj.getClass();
                WindowWindowInsetsAnimationValues windowWindowInsetsAnimationValues = (WindowWindowInsetsAnimationValues) obj;
                Insets insets = windowInsetsCompat.mImpl.getInsets(typeMask);
                long j = insets.bottom | (insets.left << 48) | (insets.top << 32) | (insets.right << 16);
                long jM3890getCurrenthdzbrEE = windowWindowInsetsAnimationValues.m3890getCurrenthdzbrEE();
                if (!ValueInsets.m3887equalsimpl0(j, jM3890getCurrenthdzbrEE)) {
                    windowWindowInsetsAnimationValues.m3896setSourceValueInsetsYnlvx88(jM3890getCurrenthdzbrEE);
                    windowWindowInsetsAnimationValues.m3897setTargetValueInsetsYnlvx88(j);
                    windowWindowInsetsAnimationValues.setAnimating(true);
                    windowWindowInsetsAnimationValues.setFraction(windowInsetsAnimationCompat.getInterpolatedFraction());
                    windowWindowInsetsAnimationValues.setAlpha(windowInsetsAnimationCompat.getAlpha());
                    windowWindowInsetsAnimationValues.setDurationMillis(windowInsetsAnimationCompat.getDurationMillis());
                    SnapshotMutableIntStateImpl snapshotMutableIntStateImpl = (SnapshotMutableIntStateImpl) this.generation;
                    snapshotMutableIntStateImpl.setIntValue(snapshotMutableIntStateImpl.getIntValue() + 1);
                    Snapshot.Companion.getClass();
                    Snapshot.Companion.sendApplyNotifications();
                }
            }
        }
        return boundsCompat;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
        Object parent = view.getParent();
        View view2 = parent instanceof View ? (View) parent : null;
        if (view2 != null) {
            view = view2;
        }
        WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
        ViewCompat.Api21Impl.setOnApplyWindowInsetsListener(view, this);
        ViewCompat.setWindowInsetsAnimationCallback(view, this);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        Object parent = view.getParent();
        View view2 = parent instanceof View ? (View) parent : null;
        if (view2 != null) {
            view = view2;
        }
        WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
        ViewCompat.Api21Impl.setOnApplyWindowInsetsListener(view, null);
        view.setWindowInsetsAnimationCallback(null);
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.prepared) {
            this.runningAnimationMask = 0;
            this.prepared = false;
            WindowInsetsCompat windowInsetsCompat = this.savedInsets;
            if (windowInsetsCompat != null) {
                updateInsets(windowInsetsCompat);
                this.savedInsets = null;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00f1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void updateInsets(androidx.core.view.WindowInsetsCompat r29) {
        /*
            Method dump skipped, instructions count: 663
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.layout.InsetsListener.updateInsets(androidx.core.view.WindowInsetsCompat):void");
    }
}
