package androidx.compose.ui.text.platform.style;

import android.graphics.Shader;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.ShaderBrush;
import androidx.compose.ui.text.platform.AndroidTextPaint_androidKt;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class ShaderBrushSpan extends CharacterStyle implements UpdateAppearance {
    public final float alpha;
    private final ShaderBrush shaderBrush;
    private final State shaderState;
    private final MutableState size$delegate = SnapshotStateKt.mutableStateOf(Size.m2871boximpl(Size.Companion.m2878getUnspecifiedNHjbRc()), SnapshotStateKt.structuralEqualityPolicy());

    public static Shader $r8$lambda$KeMyxhuF3EYMhl9vgBGt4ME3jBA(ShaderBrushSpan shaderBrushSpan) {
        if (shaderBrushSpan.m4387getSizeNHjbRc() == 9205357640488583168L || Size.m2874isEmptyimpl(shaderBrushSpan.m4387getSizeNHjbRc())) {
            return null;
        }
        return shaderBrushSpan.shaderBrush.mo2987createShaderuvyYCjk(shaderBrushSpan.m4387getSizeNHjbRc());
    }

    public ShaderBrushSpan(ShaderBrush shaderBrush, float f) {
        this.shaderBrush = shaderBrush;
        this.alpha = f;
        ShaderBrushSpan$$ExternalSyntheticLambda0 shaderBrushSpan$$ExternalSyntheticLambda0 = new ShaderBrushSpan$$ExternalSyntheticLambda0();
        shaderBrushSpan$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.shaderState = SnapshotStateKt.derivedStateOf(shaderBrushSpan$$ExternalSyntheticLambda0);
    }

    public final float getAlpha() {
        return this.alpha;
    }

    public final ShaderBrush getShaderBrush() {
        return this.shaderBrush;
    }

    /* renamed from: getSize-NH-jbRc, reason: not valid java name */
    public final long m4387getSizeNHjbRc() {
        return ((Size) this.size$delegate.getValue()).packedValue;
    }

    /* renamed from: setSize-uvyYCjk, reason: not valid java name */
    public final void m4388setSizeuvyYCjk(long j) {
        this.size$delegate.setValue(Size.m2871boximpl(j));
    }

    @Override // android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        AndroidTextPaint_androidKt.setAlpha(textPaint, this.alpha);
        textPaint.setShader((Shader) this.shaderState.getValue());
    }
}
