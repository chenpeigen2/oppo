package androidx.compose.ui.graphics.vector;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.runtime.Composition;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScope$drawContext$1;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScopeKt$asDrawTransform$1;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class VectorPainter extends Painter {
    private Composition composition;
    public float currentAlpha;
    private ColorFilter currentColorFilter;
    private final MutableState drawInvalidation$delegate;
    private final VectorComponent vector;
    private final MutableState size$delegate = SnapshotStateKt.mutableStateOf(Size.m2871boximpl(Size.Companion.m2879getZeroNHjbRc()), SnapshotStateKt.structuralEqualityPolicy());
    private final MutableState autoMirror$delegate = SnapshotStateKt.mutableStateOf(Boolean.FALSE, SnapshotStateKt.structuralEqualityPolicy());

    public VectorPainter(GroupComponent groupComponent) {
        VectorComponent vectorComponent = new VectorComponent(groupComponent);
        vectorComponent.setInvalidateCallback$ui(new Function0() { // from class: androidx.compose.ui.graphics.vector.VectorPainter$vector$1$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                VectorPainter vectorPainter = this.this$0;
                Unit unit = Unit.INSTANCE;
                vectorPainter.setDrawInvalidation(unit);
                return unit;
            }
        });
        this.vector = vectorComponent;
        this.drawInvalidation$delegate = SnapshotStateKt.mutableStateOf(Unit.INSTANCE, SnapshotStateKt.neverEqualPolicy());
        this.currentAlpha = 1.0f;
    }

    private final Unit getDrawInvalidation() {
        this.drawInvalidation$delegate.getValue();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setDrawInvalidation(Unit unit) {
        this.drawInvalidation$delegate.setValue(unit);
    }

    @Override // androidx.compose.ui.graphics.painter.Painter
    public final boolean applyAlpha(float f) {
        this.currentAlpha = f;
        return true;
    }

    @Override // androidx.compose.ui.graphics.painter.Painter
    public boolean applyColorFilter(ColorFilter colorFilter) {
        this.currentColorFilter = colorFilter;
        return true;
    }

    public final boolean getAutoMirror$ui() {
        return ((Boolean) this.autoMirror$delegate.getValue()).booleanValue();
    }

    /* renamed from: getBitmapConfig-_sVssgQ$ui, reason: not valid java name */
    public final int m3338getBitmapConfig_sVssgQ$ui() {
        return this.vector.m3334getCacheBitmapConfig_sVssgQ$ui();
    }

    public final Composition getComposition$ui() {
        return this.composition;
    }

    public final ColorFilter getIntrinsicColorFilter$ui() {
        return this.vector.getIntrinsicColorFilter$ui();
    }

    @Override // androidx.compose.ui.graphics.painter.Painter
    /* renamed from: getIntrinsicSize-NH-jbRc */
    public long mo3297getIntrinsicSizeNHjbRc() {
        return m3339getSizeNHjbRc$ui();
    }

    public final String getName$ui() {
        return this.vector.getName();
    }

    /* renamed from: getSize-NH-jbRc$ui, reason: not valid java name */
    public final long m3339getSizeNHjbRc$ui() {
        return ((Size) this.size$delegate.getValue()).packedValue;
    }

    public final VectorComponent getVector$ui() {
        return this.vector;
    }

    /* renamed from: getViewportSize-NH-jbRc$ui, reason: not valid java name */
    public final long m3340getViewportSizeNHjbRc$ui() {
        return this.vector.m3335getViewportSizeNHjbRc$ui();
    }

    @Override // androidx.compose.ui.graphics.painter.Painter
    public void onDraw(DrawScope drawScope) {
        VectorComponent vectorComponent = this.vector;
        ColorFilter intrinsicColorFilter$ui = this.currentColorFilter;
        if (intrinsicColorFilter$ui == null) {
            intrinsicColorFilter$ui = vectorComponent.getIntrinsicColorFilter$ui();
        }
        if (getAutoMirror$ui() && drawScope.getLayoutDirection() == LayoutDirection.Rtl) {
            long jMo3229getCenterF1C5BW0 = drawScope.mo3229getCenterF1C5BW0();
            CanvasDrawScope$drawContext$1 canvasDrawScope$drawContext$1 = (CanvasDrawScope$drawContext$1) drawScope.getDrawContext();
            long jMo3235getSizeNHjbRc = canvasDrawScope$drawContext$1.mo3235getSizeNHjbRc();
            canvasDrawScope$drawContext$1.getCanvas().save();
            try {
                ((CanvasDrawScopeKt$asDrawTransform$1) canvasDrawScope$drawContext$1.getTransform()).m3242scale0AR0LA0(-1.0f, 1.0f, jMo3229getCenterF1C5BW0);
                vectorComponent.draw(drawScope, this.currentAlpha, intrinsicColorFilter$ui);
            } finally {
                ChangeSize$$ExternalSyntheticOutline0.m(canvasDrawScope$drawContext$1, jMo3235getSizeNHjbRc);
            }
        } else {
            vectorComponent.draw(drawScope, this.currentAlpha, intrinsicColorFilter$ui);
        }
        getDrawInvalidation();
    }

    public final void setAutoMirror$ui(boolean z) {
        this.autoMirror$delegate.setValue(Boolean.valueOf(z));
    }

    public final void setComposition$ui(Composition composition) {
        this.composition = composition;
    }

    public final void setIntrinsicColorFilter$ui(ColorFilter colorFilter) {
        this.vector.setIntrinsicColorFilter$ui(colorFilter);
    }

    public final void setName$ui(String str) {
        this.vector.setName(str);
    }

    /* renamed from: setSize-uvyYCjk$ui, reason: not valid java name */
    public final void m3341setSizeuvyYCjk$ui(long j) {
        this.size$delegate.setValue(Size.m2871boximpl(j));
    }

    /* renamed from: setViewportSize-uvyYCjk$ui, reason: not valid java name */
    public final void m3342setViewportSizeuvyYCjk$ui(long j) {
        this.vector.m3336setViewportSizeuvyYCjk$ui(j);
    }
}
