package androidx.compose.foundation.layout;

import android.view.View;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.snapshots.Snapshot;
import androidx.compose.ui.graphics.AndroidPath_androidKt;
import androidx.compose.ui.graphics.Path;
import androidx.core.graphics.Insets;
import androidx.core.view.DisplayCutoutCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.android.systemui.R;
import java.util.WeakHashMap;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class WindowInsetsHolder {
    public static boolean testInsets;
    public int accessCount;
    private final AndroidWindowInsets captionBar;
    private final ValueInsets captionBarIgnoringVisibility;
    public final boolean consumes;
    private final MutableState cutoutPath$delegate;
    private final AndroidWindowInsets displayCutout;
    private final AndroidWindowInsets ime;
    private final ValueInsets imeAnimationSource;
    private final ValueInsets imeAnimationTarget;
    private final InsetsListener insetsListener;
    private final AndroidWindowInsets mandatorySystemGestures;
    private final AndroidWindowInsets navigationBars;
    private final ValueInsets navigationBarsIgnoringVisibility;
    private final WindowInsets safeContent;
    private final WindowInsets safeDrawing;
    private final WindowInsets safeGestures;
    private final AndroidWindowInsets statusBars;
    private final ValueInsets statusBarsIgnoringVisibility;
    private final AndroidWindowInsets systemBars;
    private final ValueInsets systemBarsIgnoringVisibility;
    private final AndroidWindowInsets systemGestures;
    private final AndroidWindowInsets tappableElement;
    private final ValueInsets tappableElementIgnoringVisibility;
    private final ValueInsets waterfall;
    public static final Companion Companion = new Companion();
    private static final WeakHashMap<View, WindowInsetsHolder> viewMap = new WeakHashMap<>();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        /* JADX WARN: Removed duplicated region for block: B:9:0x0034  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final androidx.compose.foundation.layout.WindowInsetsHolder current(androidx.compose.runtime.Composer r4, int r5) {
            /*
                r3 = this;
                boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
                if (r0 == 0) goto Lf
                r0 = -1
                java.lang.String r1 = "androidx.compose.foundation.layout.WindowInsetsHolder.Companion.current (WindowInsets.android.kt:576)"
                r2 = -1366542614(0xffffffffae8c36ea, float:-6.3762176E-11)
                androidx.compose.runtime.ComposerKt.traceEventStart(r2, r5, r0, r1)
            Lf:
                androidx.compose.runtime.ProvidableCompositionLocal r5 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.getLocalView()
                java.lang.Object r5 = r4.consume(r5)
                android.view.View r5 = (android.view.View) r5
                androidx.compose.foundation.layout.WindowInsetsHolder r3 = r3.getOrCreateFor(r5)
                boolean r0 = r4.changedInstance(r3)
                boolean r1 = r4.changedInstance(r5)
                r0 = r0 | r1
                java.lang.Object r1 = r4.rememberedValue()
                if (r0 != 0) goto L34
                androidx.compose.runtime.Composer$Companion r0 = androidx.compose.runtime.Composer.Companion
                java.lang.Object r0 = r0.getEmpty()
                if (r1 != r0) goto L43
            L34:
                androidx.compose.foundation.layout.WindowInsetsHolder$Companion$$ExternalSyntheticLambda0 r1 = new androidx.compose.foundation.layout.WindowInsetsHolder$Companion$$ExternalSyntheticLambda0
                r1.<init>()
                r1.f$0 = r3
                r1.f$1 = r5
                java.lang.invoke.VarHandle.storeStoreFence()
                r4.updateRememberedValue(r1)
            L43:
                kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
                r5 = 0
                androidx.compose.runtime.EffectsKt.DisposableEffect(r3, r1, r4, r5)
                boolean r4 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
                if (r4 == 0) goto L52
                androidx.compose.runtime.ComposerKt.traceEventEnd()
            L52:
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.layout.WindowInsetsHolder.Companion.current(androidx.compose.runtime.Composer, int):androidx.compose.foundation.layout.WindowInsetsHolder");
        }

        public final WindowInsetsHolder getOrCreateFor(View view) {
            WindowInsetsHolder windowInsetsHolder;
            synchronized (WindowInsetsHolder.viewMap) {
                try {
                    WeakHashMap weakHashMap = WindowInsetsHolder.viewMap;
                    Object windowInsetsHolder2 = weakHashMap.get(view);
                    if (windowInsetsHolder2 == null) {
                        windowInsetsHolder2 = new WindowInsetsHolder(view);
                        weakHashMap.put(view, windowInsetsHolder2);
                    }
                    windowInsetsHolder = (WindowInsetsHolder) windowInsetsHolder2;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return windowInsetsHolder;
        }

        public final void setUseTestInsets(boolean z) {
            WindowInsetsHolder.testInsets = z;
        }
    }

    public WindowInsetsHolder(View view) {
        Companion.getClass();
        AndroidWindowInsets androidWindowInsets = new AndroidWindowInsets(4, "captionBar");
        this.captionBar = androidWindowInsets;
        AndroidWindowInsets androidWindowInsets2 = new AndroidWindowInsets(128, "displayCutout");
        this.displayCutout = androidWindowInsets2;
        AndroidWindowInsets androidWindowInsets3 = new AndroidWindowInsets(8, "ime");
        this.ime = androidWindowInsets3;
        AndroidWindowInsets androidWindowInsets4 = new AndroidWindowInsets(32, "mandatorySystemGestures");
        this.mandatorySystemGestures = androidWindowInsets4;
        AndroidWindowInsets androidWindowInsets5 = new AndroidWindowInsets(2, "navigationBars");
        this.navigationBars = androidWindowInsets5;
        AndroidWindowInsets androidWindowInsets6 = new AndroidWindowInsets(1, "statusBars");
        this.statusBars = androidWindowInsets6;
        AndroidWindowInsets androidWindowInsets7 = new AndroidWindowInsets(519, "systemBars");
        this.systemBars = androidWindowInsets7;
        AndroidWindowInsets androidWindowInsets8 = new AndroidWindowInsets(16, "systemGestures");
        this.systemGestures = androidWindowInsets8;
        AndroidWindowInsets androidWindowInsets9 = new AndroidWindowInsets(64, "tappableElement");
        this.tappableElement = androidWindowInsets9;
        Insets insets = Insets.NONE;
        ValueInsets ValueInsets = WindowInsets_androidKt.ValueInsets(insets, "waterfall");
        this.waterfall = ValueInsets;
        this.cutoutPath$delegate = SnapshotStateKt.mutableStateOf(null, SnapshotStateKt.structuralEqualityPolicy());
        WindowInsets windowInsetsUnion = WindowInsetsKt.union(WindowInsetsKt.union(androidWindowInsets7, androidWindowInsets3), androidWindowInsets2);
        this.safeDrawing = windowInsetsUnion;
        WindowInsets windowInsetsUnion2 = WindowInsetsKt.union(WindowInsetsKt.union(WindowInsetsKt.union(androidWindowInsets9, androidWindowInsets4), androidWindowInsets8), ValueInsets);
        this.safeGestures = windowInsetsUnion2;
        this.safeContent = WindowInsetsKt.union(windowInsetsUnion, windowInsetsUnion2);
        this.captionBarIgnoringVisibility = WindowInsets_androidKt.ValueInsets(insets, "captionBarIgnoringVisibility");
        this.navigationBarsIgnoringVisibility = WindowInsets_androidKt.ValueInsets(insets, "navigationBarsIgnoringVisibility");
        this.statusBarsIgnoringVisibility = WindowInsets_androidKt.ValueInsets(insets, "statusBarsIgnoringVisibility");
        this.systemBarsIgnoringVisibility = WindowInsets_androidKt.ValueInsets(insets, "systemBarsIgnoringVisibility");
        this.tappableElementIgnoringVisibility = WindowInsets_androidKt.ValueInsets(insets, "tappableElementIgnoringVisibility");
        this.imeAnimationTarget = WindowInsets_androidKt.ValueInsets(insets, "imeAnimationTarget");
        this.imeAnimationSource = WindowInsets_androidKt.ValueInsets(insets, "imeAnimationSource");
        Object parent = view.getParent();
        View view2 = parent instanceof View ? (View) parent : null;
        Object tag = view2 != null ? view2.getTag(R.id.consume_window_insets_tag) : null;
        Boolean bool = tag instanceof Boolean ? (Boolean) tag : null;
        this.consumes = bool != null ? bool.booleanValue() : false;
        this.insetsListener = new InsetsListener(this);
        WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
        WindowInsetsCompat rootWindowInsets = ViewCompat.Api23Impl.getRootWindowInsets(view);
        if (rootWindowInsets != null) {
            WindowInsetsCompat.Impl impl = rootWindowInsets.mImpl;
            androidWindowInsets.setVisible(impl.isVisible(4));
            androidWindowInsets2.setVisible(impl.isVisible(128));
            androidWindowInsets3.setVisible(impl.isVisible(8));
            androidWindowInsets4.setVisible(impl.isVisible(32));
            androidWindowInsets5.setVisible(impl.isVisible(2));
            androidWindowInsets6.setVisible(impl.isVisible(1));
            androidWindowInsets7.setVisible(impl.isVisible(519));
            androidWindowInsets8.setVisible(impl.isVisible(16));
            androidWindowInsets9.setVisible(impl.isVisible(64));
        }
    }

    public static /* synthetic */ void getConsumes$annotations() {
    }

    private final void setCutoutPath(Path path) {
        this.cutoutPath$delegate.setValue(path);
    }

    public final void decrementAccessors(View view) {
        int i = this.accessCount - 1;
        this.accessCount = i;
        if (i == 0) {
            WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
            ViewCompat.Api21Impl.setOnApplyWindowInsetsListener(view, null);
            view.setWindowInsetsAnimationCallback(null);
            view.removeOnAttachStateChangeListener(this.insetsListener);
        }
    }

    public final AndroidWindowInsets getCaptionBar() {
        return this.captionBar;
    }

    public final ValueInsets getCaptionBarIgnoringVisibility() {
        return this.captionBarIgnoringVisibility;
    }

    public final boolean getConsumes() {
        return this.consumes;
    }

    public final Path getCutoutPath() {
        return (Path) this.cutoutPath$delegate.getValue();
    }

    public final AndroidWindowInsets getDisplayCutout() {
        return this.displayCutout;
    }

    public final AndroidWindowInsets getIme() {
        return this.ime;
    }

    public final ValueInsets getImeAnimationSource() {
        return this.imeAnimationSource;
    }

    public final ValueInsets getImeAnimationTarget() {
        return this.imeAnimationTarget;
    }

    public final AndroidWindowInsets getMandatorySystemGestures() {
        return this.mandatorySystemGestures;
    }

    public final AndroidWindowInsets getNavigationBars() {
        return this.navigationBars;
    }

    public final ValueInsets getNavigationBarsIgnoringVisibility() {
        return this.navigationBarsIgnoringVisibility;
    }

    public final WindowInsets getSafeContent() {
        return this.safeContent;
    }

    public final WindowInsets getSafeDrawing() {
        return this.safeDrawing;
    }

    public final WindowInsets getSafeGestures() {
        return this.safeGestures;
    }

    public final AndroidWindowInsets getStatusBars() {
        return this.statusBars;
    }

    public final ValueInsets getStatusBarsIgnoringVisibility() {
        return this.statusBarsIgnoringVisibility;
    }

    public final AndroidWindowInsets getSystemBars() {
        return this.systemBars;
    }

    public final ValueInsets getSystemBarsIgnoringVisibility() {
        return this.systemBarsIgnoringVisibility;
    }

    public final AndroidWindowInsets getSystemGestures() {
        return this.systemGestures;
    }

    public final AndroidWindowInsets getTappableElement() {
        return this.tappableElement;
    }

    public final ValueInsets getTappableElementIgnoringVisibility() {
        return this.tappableElementIgnoringVisibility;
    }

    public final ValueInsets getWaterfall() {
        return this.waterfall;
    }

    public final void incrementAccessors(View view) {
        if (this.accessCount == 0) {
            this.insetsListener.resetState$1();
            InsetsListener insetsListener = this.insetsListener;
            WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
            ViewCompat.Api21Impl.setOnApplyWindowInsetsListener(view, insetsListener);
            if (view.isAttachedToWindow()) {
                view.requestApplyInsets();
            }
            view.addOnAttachStateChangeListener(this.insetsListener);
            ViewCompat.setWindowInsetsAnimationCallback(view, this.insetsListener);
        }
        this.accessCount++;
    }

    public final void update(WindowInsetsCompat windowInsetsCompat, int i) {
        Insets waterfallInsets;
        android.graphics.Path cutoutPath;
        Path pathAsComposePath = null;
        if (testInsets) {
            android.view.WindowInsets windowInsets = windowInsetsCompat.toWindowInsets();
            windowInsets.getClass();
            windowInsetsCompat = WindowInsetsCompat.toWindowInsetsCompat(null, windowInsets);
        }
        this.captionBar.update$foundation_layout(windowInsetsCompat, i);
        this.ime.update$foundation_layout(windowInsetsCompat, i);
        this.displayCutout.update$foundation_layout(windowInsetsCompat, i);
        this.navigationBars.update$foundation_layout(windowInsetsCompat, i);
        this.statusBars.update$foundation_layout(windowInsetsCompat, i);
        this.systemBars.update$foundation_layout(windowInsetsCompat, i);
        this.systemGestures.update$foundation_layout(windowInsetsCompat, i);
        this.tappableElement.update$foundation_layout(windowInsetsCompat, i);
        this.mandatorySystemGestures.update$foundation_layout(windowInsetsCompat, i);
        if (i == 0) {
            ValueInsets valueInsets = this.captionBarIgnoringVisibility;
            WindowInsetsCompat.Impl impl = windowInsetsCompat.mImpl;
            valueInsets.setValue$foundation_layout(WindowInsets_androidKt.toInsetsValues(impl.getInsetsIgnoringVisibility(4)));
            this.navigationBarsIgnoringVisibility.setValue$foundation_layout(WindowInsets_androidKt.toInsetsValues(impl.getInsetsIgnoringVisibility(2)));
            this.statusBarsIgnoringVisibility.setValue$foundation_layout(WindowInsets_androidKt.toInsetsValues(impl.getInsetsIgnoringVisibility(1)));
            this.systemBarsIgnoringVisibility.setValue$foundation_layout(WindowInsets_androidKt.toInsetsValues(impl.getInsetsIgnoringVisibility(519)));
            this.tappableElementIgnoringVisibility.setValue$foundation_layout(WindowInsets_androidKt.toInsetsValues(impl.getInsetsIgnoringVisibility(64)));
            DisplayCutoutCompat displayCutout = windowInsetsCompat.getDisplayCutout();
            ValueInsets valueInsets2 = this.waterfall;
            if (displayCutout == null || (waterfallInsets = displayCutout.getWaterfallInsets()) == null) {
                waterfallInsets = Insets.NONE;
            }
            valueInsets2.setValue$foundation_layout(WindowInsets_androidKt.toInsetsValues(waterfallInsets));
            if (displayCutout != null && (cutoutPath = displayCutout.getCutoutPath()) != null) {
                pathAsComposePath = AndroidPath_androidKt.asComposePath(cutoutPath);
            }
            setCutoutPath(pathAsComposePath);
        }
        Snapshot.Companion.getClass();
        Snapshot.Companion.sendApplyNotifications();
    }

    public final void updateImeAnimationSource(WindowInsetsCompat windowInsetsCompat) {
        this.imeAnimationSource.setValue$foundation_layout(WindowInsets_androidKt.toInsetsValues(windowInsetsCompat.mImpl.getInsets(8)));
    }

    public final void updateImeAnimationTarget(WindowInsetsCompat windowInsetsCompat) {
        this.imeAnimationTarget.setValue$foundation_layout(WindowInsets_androidKt.toInsetsValues(windowInsetsCompat.mImpl.getInsets(8)));
    }
}
