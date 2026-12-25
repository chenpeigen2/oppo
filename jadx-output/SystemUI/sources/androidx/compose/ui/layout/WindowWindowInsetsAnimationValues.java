package androidx.compose.ui.layout;

import androidx.compose.runtime.MutableFloatState;
import androidx.compose.runtime.MutableLongState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.PrimitiveSnapshotStateKt;
import androidx.compose.runtime.SnapshotLongStateKt;
import androidx.compose.runtime.SnapshotMutableFloatStateImpl;
import androidx.compose.runtime.SnapshotMutableLongStateImpl;
import androidx.compose.runtime.SnapshotStateKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class WindowWindowInsetsAnimationValues implements PlatformWindowInsetsAnimation {
    private final RectRulers source;
    private final RectRulers target;
    private final MutableState isVisible$delegate = SnapshotStateKt.mutableStateOf(Boolean.TRUE, SnapshotStateKt.structuralEqualityPolicy());
    private final MutableState isAnimating$delegate = SnapshotStateKt.mutableStateOf(Boolean.FALSE, SnapshotStateKt.structuralEqualityPolicy());
    private final MutableFloatState fraction$delegate = PrimitiveSnapshotStateKt.mutableFloatStateOf(0.0f);
    private final MutableLongState durationMillis$delegate = SnapshotLongStateKt.mutableLongStateOf(0);
    private final MutableFloatState alpha$delegate = PrimitiveSnapshotStateKt.mutableFloatStateOf(1.0f);
    public long current = ValueInsets_androidKt.getUnsetValueInsets();
    public long maximum = ValueInsets_androidKt.getUnsetValueInsets();
    public long sourceValueInsets = ValueInsets_androidKt.getUnsetValueInsets();
    public long targetValueInsets = ValueInsets_androidKt.getUnsetValueInsets();

    public WindowWindowInsetsAnimationValues(String str) {
        this.source = RectRulersKt.RectRulers(str + " source");
        this.target = RectRulersKt.RectRulers(str + " target");
    }

    @Override // androidx.compose.ui.layout.PlatformWindowInsetsAnimation, androidx.compose.ui.layout.WindowInsetsAnimation
    public float getAlpha() {
        return this.alpha$delegate.getFloatValue();
    }

    /* renamed from: getCurrent-hdzbrEE, reason: not valid java name */
    public final long m3890getCurrenthdzbrEE() {
        return this.current;
    }

    @Override // androidx.compose.ui.layout.PlatformWindowInsetsAnimation, androidx.compose.ui.layout.WindowInsetsAnimation
    public long getDurationMillis() {
        return ((SnapshotMutableLongStateImpl) this.durationMillis$delegate).getLongValue();
    }

    @Override // androidx.compose.ui.layout.PlatformWindowInsetsAnimation, androidx.compose.ui.layout.WindowInsetsAnimation
    public float getFraction() {
        return this.fraction$delegate.getFloatValue();
    }

    /* renamed from: getMaximum-hdzbrEE, reason: not valid java name */
    public final long m3891getMaximumhdzbrEE() {
        return this.maximum;
    }

    @Override // androidx.compose.ui.layout.PlatformWindowInsetsAnimation, androidx.compose.ui.layout.WindowInsetsAnimation
    public RectRulers getSource() {
        return this.source;
    }

    /* renamed from: getSourceValueInsets-hdzbrEE, reason: not valid java name */
    public final long m3892getSourceValueInsetshdzbrEE() {
        return this.sourceValueInsets;
    }

    @Override // androidx.compose.ui.layout.PlatformWindowInsetsAnimation, androidx.compose.ui.layout.WindowInsetsAnimation
    public RectRulers getTarget() {
        return this.target;
    }

    /* renamed from: getTargetValueInsets-hdzbrEE, reason: not valid java name */
    public final long m3893getTargetValueInsetshdzbrEE() {
        return this.targetValueInsets;
    }

    public final boolean isAnimating() {
        return ((Boolean) this.isAnimating$delegate.getValue()).booleanValue();
    }

    public void setAlpha(float f) {
        ((SnapshotMutableFloatStateImpl) this.alpha$delegate).setFloatValue(f);
    }

    public void setAnimating(boolean z) {
        this.isAnimating$delegate.setValue(Boolean.valueOf(z));
    }

    /* renamed from: setCurrent-Ynlvx88, reason: not valid java name */
    public final void m3894setCurrentYnlvx88(long j) {
        this.current = j;
    }

    public void setDurationMillis(long j) {
        ((SnapshotMutableLongStateImpl) this.durationMillis$delegate).setLongValue(j);
    }

    public void setFraction(float f) {
        ((SnapshotMutableFloatStateImpl) this.fraction$delegate).setFloatValue(f);
    }

    /* renamed from: setMaximum-Ynlvx88, reason: not valid java name */
    public final void m3895setMaximumYnlvx88(long j) {
        this.maximum = j;
    }

    /* renamed from: setSourceValueInsets-Ynlvx88, reason: not valid java name */
    public final void m3896setSourceValueInsetsYnlvx88(long j) {
        this.sourceValueInsets = j;
    }

    /* renamed from: setTargetValueInsets-Ynlvx88, reason: not valid java name */
    public final void m3897setTargetValueInsetsYnlvx88(long j) {
        this.targetValueInsets = j;
    }

    public void setVisible(boolean z) {
        this.isVisible$delegate.setValue(Boolean.valueOf(z));
    }
}
